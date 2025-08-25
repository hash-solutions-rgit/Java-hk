package com.bumptech.glide.disklrucache;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class DiskLruCache implements Closeable {
  static final long ANY_SEQUENCE_NUMBER = -1L;
  
  private static final String CLEAN = "CLEAN";
  
  private static final String DIRTY = "DIRTY";
  
  static final String JOURNAL_FILE = "journal";
  
  static final String JOURNAL_FILE_BACKUP = "journal.bkp";
  
  static final String JOURNAL_FILE_TEMP = "journal.tmp";
  
  static final String MAGIC = "libcore.io.DiskLruCache";
  
  private static final String READ = "READ";
  
  private static final String REMOVE = "REMOVE";
  
  static final String VERSION_1 = "1";
  
  private final int appVersion;
  
  private final Callable<Void> cleanupCallable = new Callable<Void>() {
      final DiskLruCache this$0;
      
      public Void call() throws Exception {
        synchronized (DiskLruCache.this) {
          if (DiskLruCache.this.journalWriter == null)
            return null; 
          DiskLruCache.this.trimToSize();
          if (DiskLruCache.this.journalRebuildRequired()) {
            DiskLruCache.this.rebuildJournal();
            DiskLruCache.access$502(DiskLruCache.this, 0);
          } 
          return null;
        } 
      }
    };
  
  private final File directory;
  
  final ThreadPoolExecutor executorService = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>(), new DiskLruCacheThreadFactory());
  
  private final File journalFile;
  
  private final File journalFileBackup;
  
  private final File journalFileTmp;
  
  private Writer journalWriter;
  
  private final LinkedHashMap<String, Entry> lruEntries = new LinkedHashMap<String, Entry>(0, 0.75F, true);
  
  private long maxSize;
  
  private long nextSequenceNumber = 0L;
  
  private int redundantOpCount;
  
  private long size = 0L;
  
  private final int valueCount;
  
  private DiskLruCache(File paramFile, int paramInt1, int paramInt2, long paramLong) {
    this.directory = paramFile;
    this.appVersion = paramInt1;
    this.journalFile = new File(paramFile, "journal");
    this.journalFileTmp = new File(paramFile, "journal.tmp");
    this.journalFileBackup = new File(paramFile, "journal.bkp");
    this.valueCount = paramInt2;
    this.maxSize = paramLong;
  }
  
  private void checkNotClosed() {
    if (this.journalWriter != null)
      return; 
    throw new IllegalStateException("cache is closed");
  }
  
  private void completeEdit(Editor paramEditor, boolean paramBoolean) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_1
    //   3: invokestatic access$1500 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;)Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;
    //   6: astore #10
    //   8: aload #10
    //   10: invokestatic access$800 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;
    //   13: aload_1
    //   14: if_acmpne -> 444
    //   17: iconst_0
    //   18: istore #5
    //   20: iload #5
    //   22: istore #4
    //   24: iload_2
    //   25: ifeq -> 130
    //   28: iload #5
    //   30: istore #4
    //   32: aload #10
    //   34: invokestatic access$700 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Z
    //   37: ifne -> 130
    //   40: iconst_0
    //   41: istore_3
    //   42: iload #5
    //   44: istore #4
    //   46: iload_3
    //   47: aload_0
    //   48: getfield valueCount : I
    //   51: if_icmpge -> 130
    //   54: aload_1
    //   55: invokestatic access$1600 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;)[Z
    //   58: iload_3
    //   59: baload
    //   60: ifeq -> 88
    //   63: aload #10
    //   65: iload_3
    //   66: invokevirtual getDirtyFile : (I)Ljava/io/File;
    //   69: invokevirtual exists : ()Z
    //   72: ifne -> 82
    //   75: aload_1
    //   76: invokevirtual abort : ()V
    //   79: aload_0
    //   80: monitorexit
    //   81: return
    //   82: iinc #3, 1
    //   85: goto -> 42
    //   88: aload_1
    //   89: invokevirtual abort : ()V
    //   92: new java/lang/IllegalStateException
    //   95: astore #10
    //   97: new java/lang/StringBuilder
    //   100: astore_1
    //   101: aload_1
    //   102: invokespecial <init> : ()V
    //   105: aload_1
    //   106: ldc 'Newly created entry didn't create value for index '
    //   108: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   111: pop
    //   112: aload_1
    //   113: iload_3
    //   114: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   117: pop
    //   118: aload #10
    //   120: aload_1
    //   121: invokevirtual toString : ()Ljava/lang/String;
    //   124: invokespecial <init> : (Ljava/lang/String;)V
    //   127: aload #10
    //   129: athrow
    //   130: iload #4
    //   132: aload_0
    //   133: getfield valueCount : I
    //   136: if_icmpge -> 228
    //   139: aload #10
    //   141: iload #4
    //   143: invokevirtual getDirtyFile : (I)Ljava/io/File;
    //   146: astore_1
    //   147: iload_2
    //   148: ifeq -> 218
    //   151: aload_1
    //   152: invokevirtual exists : ()Z
    //   155: ifeq -> 222
    //   158: aload #10
    //   160: iload #4
    //   162: invokevirtual getCleanFile : (I)Ljava/io/File;
    //   165: astore #11
    //   167: aload_1
    //   168: aload #11
    //   170: invokevirtual renameTo : (Ljava/io/File;)Z
    //   173: pop
    //   174: aload #10
    //   176: invokestatic access$1100 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)[J
    //   179: iload #4
    //   181: laload
    //   182: lstore #8
    //   184: aload #11
    //   186: invokevirtual length : ()J
    //   189: lstore #6
    //   191: aload #10
    //   193: invokestatic access$1100 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)[J
    //   196: iload #4
    //   198: lload #6
    //   200: lastore
    //   201: aload_0
    //   202: aload_0
    //   203: getfield size : J
    //   206: lload #8
    //   208: lsub
    //   209: lload #6
    //   211: ladd
    //   212: putfield size : J
    //   215: goto -> 222
    //   218: aload_1
    //   219: invokestatic deleteIfExists : (Ljava/io/File;)V
    //   222: iinc #4, 1
    //   225: goto -> 130
    //   228: aload_0
    //   229: aload_0
    //   230: getfield redundantOpCount : I
    //   233: iconst_1
    //   234: iadd
    //   235: putfield redundantOpCount : I
    //   238: aload #10
    //   240: aconst_null
    //   241: invokestatic access$802 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;)Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;
    //   244: pop
    //   245: aload #10
    //   247: invokestatic access$700 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Z
    //   250: iload_2
    //   251: ior
    //   252: ifeq -> 347
    //   255: aload #10
    //   257: iconst_1
    //   258: invokestatic access$702 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;Z)Z
    //   261: pop
    //   262: aload_0
    //   263: getfield journalWriter : Ljava/io/Writer;
    //   266: ldc 'CLEAN'
    //   268: invokevirtual append : (Ljava/lang/CharSequence;)Ljava/io/Writer;
    //   271: pop
    //   272: aload_0
    //   273: getfield journalWriter : Ljava/io/Writer;
    //   276: bipush #32
    //   278: invokevirtual append : (C)Ljava/io/Writer;
    //   281: pop
    //   282: aload_0
    //   283: getfield journalWriter : Ljava/io/Writer;
    //   286: aload #10
    //   288: invokestatic access$1200 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Ljava/lang/String;
    //   291: invokevirtual append : (Ljava/lang/CharSequence;)Ljava/io/Writer;
    //   294: pop
    //   295: aload_0
    //   296: getfield journalWriter : Ljava/io/Writer;
    //   299: aload #10
    //   301: invokevirtual getLengths : ()Ljava/lang/String;
    //   304: invokevirtual append : (Ljava/lang/CharSequence;)Ljava/io/Writer;
    //   307: pop
    //   308: aload_0
    //   309: getfield journalWriter : Ljava/io/Writer;
    //   312: bipush #10
    //   314: invokevirtual append : (C)Ljava/io/Writer;
    //   317: pop
    //   318: iload_2
    //   319: ifeq -> 403
    //   322: aload_0
    //   323: getfield nextSequenceNumber : J
    //   326: lstore #6
    //   328: aload_0
    //   329: lconst_1
    //   330: lload #6
    //   332: ladd
    //   333: putfield nextSequenceNumber : J
    //   336: aload #10
    //   338: lload #6
    //   340: invokestatic access$1302 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;J)J
    //   343: pop2
    //   344: goto -> 403
    //   347: aload_0
    //   348: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   351: aload #10
    //   353: invokestatic access$1200 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Ljava/lang/String;
    //   356: invokevirtual remove : (Ljava/lang/Object;)Ljava/lang/Object;
    //   359: pop
    //   360: aload_0
    //   361: getfield journalWriter : Ljava/io/Writer;
    //   364: ldc 'REMOVE'
    //   366: invokevirtual append : (Ljava/lang/CharSequence;)Ljava/io/Writer;
    //   369: pop
    //   370: aload_0
    //   371: getfield journalWriter : Ljava/io/Writer;
    //   374: bipush #32
    //   376: invokevirtual append : (C)Ljava/io/Writer;
    //   379: pop
    //   380: aload_0
    //   381: getfield journalWriter : Ljava/io/Writer;
    //   384: aload #10
    //   386: invokestatic access$1200 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Ljava/lang/String;
    //   389: invokevirtual append : (Ljava/lang/CharSequence;)Ljava/io/Writer;
    //   392: pop
    //   393: aload_0
    //   394: getfield journalWriter : Ljava/io/Writer;
    //   397: bipush #10
    //   399: invokevirtual append : (C)Ljava/io/Writer;
    //   402: pop
    //   403: aload_0
    //   404: getfield journalWriter : Ljava/io/Writer;
    //   407: invokevirtual flush : ()V
    //   410: aload_0
    //   411: getfield size : J
    //   414: aload_0
    //   415: getfield maxSize : J
    //   418: lcmp
    //   419: ifgt -> 429
    //   422: aload_0
    //   423: invokespecial journalRebuildRequired : ()Z
    //   426: ifeq -> 441
    //   429: aload_0
    //   430: getfield executorService : Ljava/util/concurrent/ThreadPoolExecutor;
    //   433: aload_0
    //   434: getfield cleanupCallable : Ljava/util/concurrent/Callable;
    //   437: invokevirtual submit : (Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;
    //   440: pop
    //   441: aload_0
    //   442: monitorexit
    //   443: return
    //   444: new java/lang/IllegalStateException
    //   447: astore_1
    //   448: aload_1
    //   449: invokespecial <init> : ()V
    //   452: aload_1
    //   453: athrow
    //   454: astore_1
    //   455: aload_0
    //   456: monitorexit
    //   457: aload_1
    //   458: athrow
    // Exception table:
    //   from	to	target	type
    //   2	17	454	finally
    //   32	40	454	finally
    //   46	79	454	finally
    //   88	130	454	finally
    //   130	147	454	finally
    //   151	215	454	finally
    //   218	222	454	finally
    //   228	318	454	finally
    //   322	344	454	finally
    //   347	403	454	finally
    //   403	429	454	finally
    //   429	441	454	finally
    //   444	454	454	finally
  }
  
  private static void deleteIfExists(File paramFile) throws IOException {
    if (!paramFile.exists() || paramFile.delete())
      return; 
    throw new IOException();
  }
  
  private Editor edit(String paramString, long paramLong) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokespecial checkNotClosed : ()V
    //   6: aload_0
    //   7: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   10: aload_1
    //   11: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   14: checkcast com/bumptech/glide/disklrucache/DiskLruCache$Entry
    //   17: astore #6
    //   19: lload_2
    //   20: ldc2_w -1
    //   23: lcmp
    //   24: ifeq -> 50
    //   27: aload #6
    //   29: ifnull -> 46
    //   32: aload #6
    //   34: invokestatic access$1300 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)J
    //   37: lstore #4
    //   39: lload #4
    //   41: lload_2
    //   42: lcmp
    //   43: ifeq -> 50
    //   46: aload_0
    //   47: monitorexit
    //   48: aconst_null
    //   49: areturn
    //   50: aload #6
    //   52: ifnonnull -> 82
    //   55: new com/bumptech/glide/disklrucache/DiskLruCache$Entry
    //   58: astore #6
    //   60: aload #6
    //   62: aload_0
    //   63: aload_1
    //   64: aconst_null
    //   65: invokespecial <init> : (Lcom/bumptech/glide/disklrucache/DiskLruCache;Ljava/lang/String;Lcom/bumptech/glide/disklrucache/DiskLruCache$1;)V
    //   68: aload_0
    //   69: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   72: aload_1
    //   73: aload #6
    //   75: invokevirtual put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   78: pop
    //   79: goto -> 98
    //   82: aload #6
    //   84: invokestatic access$800 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;
    //   87: astore #7
    //   89: aload #7
    //   91: ifnull -> 98
    //   94: aload_0
    //   95: monitorexit
    //   96: aconst_null
    //   97: areturn
    //   98: new com/bumptech/glide/disklrucache/DiskLruCache$Editor
    //   101: astore #7
    //   103: aload #7
    //   105: aload_0
    //   106: aload #6
    //   108: aconst_null
    //   109: invokespecial <init> : (Lcom/bumptech/glide/disklrucache/DiskLruCache;Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;Lcom/bumptech/glide/disklrucache/DiskLruCache$1;)V
    //   112: aload #6
    //   114: aload #7
    //   116: invokestatic access$802 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;)Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;
    //   119: pop
    //   120: aload_0
    //   121: getfield journalWriter : Ljava/io/Writer;
    //   124: ldc 'DIRTY'
    //   126: invokevirtual append : (Ljava/lang/CharSequence;)Ljava/io/Writer;
    //   129: pop
    //   130: aload_0
    //   131: getfield journalWriter : Ljava/io/Writer;
    //   134: bipush #32
    //   136: invokevirtual append : (C)Ljava/io/Writer;
    //   139: pop
    //   140: aload_0
    //   141: getfield journalWriter : Ljava/io/Writer;
    //   144: aload_1
    //   145: invokevirtual append : (Ljava/lang/CharSequence;)Ljava/io/Writer;
    //   148: pop
    //   149: aload_0
    //   150: getfield journalWriter : Ljava/io/Writer;
    //   153: bipush #10
    //   155: invokevirtual append : (C)Ljava/io/Writer;
    //   158: pop
    //   159: aload_0
    //   160: getfield journalWriter : Ljava/io/Writer;
    //   163: invokevirtual flush : ()V
    //   166: aload_0
    //   167: monitorexit
    //   168: aload #7
    //   170: areturn
    //   171: astore_1
    //   172: aload_0
    //   173: monitorexit
    //   174: aload_1
    //   175: athrow
    // Exception table:
    //   from	to	target	type
    //   2	19	171	finally
    //   32	39	171	finally
    //   55	79	171	finally
    //   82	89	171	finally
    //   98	166	171	finally
  }
  
  private static String inputStreamToString(InputStream paramInputStream) throws IOException {
    return Util.readFully(new InputStreamReader(paramInputStream, Util.UTF_8));
  }
  
  private boolean journalRebuildRequired() {
    boolean bool;
    int i = this.redundantOpCount;
    if (i >= 2000 && i >= this.lruEntries.size()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public static DiskLruCache open(File paramFile, int paramInt1, int paramInt2, long paramLong) throws IOException {
    if (paramLong > 0L) {
      if (paramInt2 > 0) {
        File file = new File(paramFile, "journal.bkp");
        if (file.exists()) {
          File file1 = new File(paramFile, "journal");
          if (file1.exists()) {
            file.delete();
          } else {
            renameTo(file, file1, false);
          } 
        } 
        DiskLruCache diskLruCache2 = new DiskLruCache(paramFile, paramInt1, paramInt2, paramLong);
        if (diskLruCache2.journalFile.exists())
          try {
            diskLruCache2.readJournal();
            diskLruCache2.processJournal();
            return diskLruCache2;
          } catch (IOException iOException) {
            PrintStream printStream = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DiskLruCache ");
            stringBuilder.append(paramFile);
            stringBuilder.append(" is corrupt: ");
            stringBuilder.append(iOException.getMessage());
            stringBuilder.append(", removing");
            printStream.println(stringBuilder.toString());
            diskLruCache2.delete();
          }  
        paramFile.mkdirs();
        DiskLruCache diskLruCache1 = new DiskLruCache(paramFile, paramInt1, paramInt2, paramLong);
        diskLruCache1.rebuildJournal();
        return diskLruCache1;
      } 
      throw new IllegalArgumentException("valueCount <= 0");
    } 
    throw new IllegalArgumentException("maxSize <= 0");
  }
  
  private void processJournal() throws IOException {
    deleteIfExists(this.journalFileTmp);
    Iterator<Entry> iterator = this.lruEntries.values().iterator();
    while (iterator.hasNext()) {
      Entry entry = iterator.next();
      Editor editor = entry.currentEditor;
      byte b1 = 0;
      byte b2 = 0;
      if (editor == null) {
        for (b1 = b2; b1 < this.valueCount; b1++)
          this.size += entry.lengths[b1]; 
        continue;
      } 
      Entry.access$802(entry, null);
      while (b1 < this.valueCount) {
        deleteIfExists(entry.getCleanFile(b1));
        deleteIfExists(entry.getDirtyFile(b1));
        b1++;
      } 
      iterator.remove();
    } 
  }
  
  private void readJournal() throws IOException {
    StrictLineReader strictLineReader = new StrictLineReader(new FileInputStream(this.journalFile), Util.US_ASCII);
    try {
      OutputStreamWriter outputStreamWriter;
      BufferedWriter bufferedWriter;
      FileOutputStream fileOutputStream;
      String str3 = strictLineReader.readLine();
      String str1 = strictLineReader.readLine();
      String str5 = strictLineReader.readLine();
      String str4 = strictLineReader.readLine();
      String str2 = strictLineReader.readLine();
      if ("libcore.io.DiskLruCache".equals(str3) && "1".equals(str1) && Integer.toString(this.appVersion).equals(str5) && Integer.toString(this.valueCount).equals(str4)) {
        boolean bool = "".equals(str2);
        if (bool) {
          byte b = 0;
          try {
            while (true) {
              readJournalLine(strictLineReader.readLine());
              b++;
            } 
          } catch (EOFException eOFException) {
            this.redundantOpCount = b - this.lruEntries.size();
            if (strictLineReader.hasUnterminatedLine()) {
              rebuildJournal();
            } else {
              bufferedWriter = new BufferedWriter();
              outputStreamWriter = new OutputStreamWriter();
              fileOutputStream = new FileOutputStream();
              this(this.journalFile, true);
              this(fileOutputStream, Util.US_ASCII);
              this(outputStreamWriter);
              this.journalWriter = bufferedWriter;
            } 
            return;
          } 
        } 
      } 
      IOException iOException = new IOException();
      StringBuilder stringBuilder = new StringBuilder();
      this();
      stringBuilder.append("unexpected journal header: [");
      stringBuilder.append((String)fileOutputStream);
      stringBuilder.append(", ");
      stringBuilder.append((String)outputStreamWriter);
      stringBuilder.append(", ");
      stringBuilder.append(str4);
      stringBuilder.append(", ");
      stringBuilder.append((String)bufferedWriter);
      stringBuilder.append("]");
      this(stringBuilder.toString());
      throw iOException;
    } finally {
      Util.closeQuietly(strictLineReader);
    } 
  }
  
  private void readJournalLine(String paramString) throws IOException {
    String[] arrayOfString;
    int i = paramString.indexOf(' ');
    if (i != -1) {
      String str;
      int j = i + 1;
      int k = paramString.indexOf(' ', j);
      if (k == -1) {
        String str1 = paramString.substring(j);
        str = str1;
        if (i == 6) {
          str = str1;
          if (paramString.startsWith("REMOVE")) {
            this.lruEntries.remove(str1);
            return;
          } 
        } 
      } else {
        str = paramString.substring(j, k);
      } 
      Entry entry2 = this.lruEntries.get(str);
      Entry entry1 = entry2;
      if (entry2 == null) {
        entry1 = new Entry(str);
        this.lruEntries.put(str, entry1);
      } 
      if (k != -1 && i == 5 && paramString.startsWith("CLEAN")) {
        arrayOfString = paramString.substring(k + 1).split(" ");
        Entry.access$702(entry1, true);
        Entry.access$802(entry1, null);
        entry1.setLengths(arrayOfString);
      } else if (k == -1 && i == 5 && arrayOfString.startsWith("DIRTY")) {
        Entry.access$802(entry1, new Editor(entry1));
      } else if (k != -1 || i != 4 || !arrayOfString.startsWith("READ")) {
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append("unexpected journal line: ");
        stringBuilder1.append((String)arrayOfString);
        throw new IOException(stringBuilder1.toString());
      } 
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("unexpected journal line: ");
    stringBuilder.append((String)arrayOfString);
    throw new IOException(stringBuilder.toString());
  }
  
  private void rebuildJournal() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield journalWriter : Ljava/io/Writer;
    //   6: astore_1
    //   7: aload_1
    //   8: ifnull -> 15
    //   11: aload_1
    //   12: invokevirtual close : ()V
    //   15: new java/io/BufferedWriter
    //   18: astore_1
    //   19: new java/io/OutputStreamWriter
    //   22: astore_3
    //   23: new java/io/FileOutputStream
    //   26: astore_2
    //   27: aload_2
    //   28: aload_0
    //   29: getfield journalFileTmp : Ljava/io/File;
    //   32: invokespecial <init> : (Ljava/io/File;)V
    //   35: aload_3
    //   36: aload_2
    //   37: getstatic com/bumptech/glide/disklrucache/Util.US_ASCII : Ljava/nio/charset/Charset;
    //   40: invokespecial <init> : (Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V
    //   43: aload_1
    //   44: aload_3
    //   45: invokespecial <init> : (Ljava/io/Writer;)V
    //   48: aload_1
    //   49: ldc 'libcore.io.DiskLruCache'
    //   51: invokevirtual write : (Ljava/lang/String;)V
    //   54: aload_1
    //   55: ldc_w '\\n'
    //   58: invokevirtual write : (Ljava/lang/String;)V
    //   61: aload_1
    //   62: ldc '1'
    //   64: invokevirtual write : (Ljava/lang/String;)V
    //   67: aload_1
    //   68: ldc_w '\\n'
    //   71: invokevirtual write : (Ljava/lang/String;)V
    //   74: aload_1
    //   75: aload_0
    //   76: getfield appVersion : I
    //   79: invokestatic toString : (I)Ljava/lang/String;
    //   82: invokevirtual write : (Ljava/lang/String;)V
    //   85: aload_1
    //   86: ldc_w '\\n'
    //   89: invokevirtual write : (Ljava/lang/String;)V
    //   92: aload_1
    //   93: aload_0
    //   94: getfield valueCount : I
    //   97: invokestatic toString : (I)Ljava/lang/String;
    //   100: invokevirtual write : (Ljava/lang/String;)V
    //   103: aload_1
    //   104: ldc_w '\\n'
    //   107: invokevirtual write : (Ljava/lang/String;)V
    //   110: aload_1
    //   111: ldc_w '\\n'
    //   114: invokevirtual write : (Ljava/lang/String;)V
    //   117: aload_0
    //   118: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   121: invokevirtual values : ()Ljava/util/Collection;
    //   124: invokeinterface iterator : ()Ljava/util/Iterator;
    //   129: astore_3
    //   130: aload_3
    //   131: invokeinterface hasNext : ()Z
    //   136: ifeq -> 264
    //   139: aload_3
    //   140: invokeinterface next : ()Ljava/lang/Object;
    //   145: checkcast com/bumptech/glide/disklrucache/DiskLruCache$Entry
    //   148: astore_2
    //   149: aload_2
    //   150: invokestatic access$800 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;
    //   153: ifnull -> 205
    //   156: new java/lang/StringBuilder
    //   159: astore #4
    //   161: aload #4
    //   163: invokespecial <init> : ()V
    //   166: aload #4
    //   168: ldc_w 'DIRTY '
    //   171: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   174: pop
    //   175: aload #4
    //   177: aload_2
    //   178: invokestatic access$1200 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Ljava/lang/String;
    //   181: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   184: pop
    //   185: aload #4
    //   187: bipush #10
    //   189: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   192: pop
    //   193: aload_1
    //   194: aload #4
    //   196: invokevirtual toString : ()Ljava/lang/String;
    //   199: invokevirtual write : (Ljava/lang/String;)V
    //   202: goto -> 130
    //   205: new java/lang/StringBuilder
    //   208: astore #4
    //   210: aload #4
    //   212: invokespecial <init> : ()V
    //   215: aload #4
    //   217: ldc_w 'CLEAN '
    //   220: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   223: pop
    //   224: aload #4
    //   226: aload_2
    //   227: invokestatic access$1200 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Ljava/lang/String;
    //   230: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   233: pop
    //   234: aload #4
    //   236: aload_2
    //   237: invokevirtual getLengths : ()Ljava/lang/String;
    //   240: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   243: pop
    //   244: aload #4
    //   246: bipush #10
    //   248: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   251: pop
    //   252: aload_1
    //   253: aload #4
    //   255: invokevirtual toString : ()Ljava/lang/String;
    //   258: invokevirtual write : (Ljava/lang/String;)V
    //   261: goto -> 130
    //   264: aload_1
    //   265: invokevirtual close : ()V
    //   268: aload_0
    //   269: getfield journalFile : Ljava/io/File;
    //   272: invokevirtual exists : ()Z
    //   275: ifeq -> 290
    //   278: aload_0
    //   279: getfield journalFile : Ljava/io/File;
    //   282: aload_0
    //   283: getfield journalFileBackup : Ljava/io/File;
    //   286: iconst_1
    //   287: invokestatic renameTo : (Ljava/io/File;Ljava/io/File;Z)V
    //   290: aload_0
    //   291: getfield journalFileTmp : Ljava/io/File;
    //   294: aload_0
    //   295: getfield journalFile : Ljava/io/File;
    //   298: iconst_0
    //   299: invokestatic renameTo : (Ljava/io/File;Ljava/io/File;Z)V
    //   302: aload_0
    //   303: getfield journalFileBackup : Ljava/io/File;
    //   306: invokevirtual delete : ()Z
    //   309: pop
    //   310: new java/io/BufferedWriter
    //   313: astore_1
    //   314: new java/io/OutputStreamWriter
    //   317: astore_2
    //   318: new java/io/FileOutputStream
    //   321: astore_3
    //   322: aload_3
    //   323: aload_0
    //   324: getfield journalFile : Ljava/io/File;
    //   327: iconst_1
    //   328: invokespecial <init> : (Ljava/io/File;Z)V
    //   331: aload_2
    //   332: aload_3
    //   333: getstatic com/bumptech/glide/disklrucache/Util.US_ASCII : Ljava/nio/charset/Charset;
    //   336: invokespecial <init> : (Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V
    //   339: aload_1
    //   340: aload_2
    //   341: invokespecial <init> : (Ljava/io/Writer;)V
    //   344: aload_0
    //   345: aload_1
    //   346: putfield journalWriter : Ljava/io/Writer;
    //   349: aload_0
    //   350: monitorexit
    //   351: return
    //   352: astore_2
    //   353: aload_1
    //   354: invokevirtual close : ()V
    //   357: aload_2
    //   358: athrow
    //   359: astore_1
    //   360: aload_0
    //   361: monitorexit
    //   362: aload_1
    //   363: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	359	finally
    //   11	15	359	finally
    //   15	48	359	finally
    //   48	130	352	finally
    //   130	202	352	finally
    //   205	261	352	finally
    //   264	290	359	finally
    //   290	349	359	finally
    //   353	359	359	finally
  }
  
  private static void renameTo(File paramFile1, File paramFile2, boolean paramBoolean) throws IOException {
    if (paramBoolean)
      deleteIfExists(paramFile2); 
    if (paramFile1.renameTo(paramFile2))
      return; 
    throw new IOException();
  }
  
  private void trimToSize() throws IOException {
    while (this.size > this.maxSize)
      remove((String)((Map.Entry)this.lruEntries.entrySet().iterator().next()).getKey()); 
  }
  
  public void close() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield journalWriter : Ljava/io/Writer;
    //   6: astore_1
    //   7: aload_1
    //   8: ifnonnull -> 14
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: new java/util/ArrayList
    //   17: astore_1
    //   18: aload_1
    //   19: aload_0
    //   20: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   23: invokevirtual values : ()Ljava/util/Collection;
    //   26: invokespecial <init> : (Ljava/util/Collection;)V
    //   29: aload_1
    //   30: invokevirtual iterator : ()Ljava/util/Iterator;
    //   33: astore_1
    //   34: aload_1
    //   35: invokeinterface hasNext : ()Z
    //   40: ifeq -> 70
    //   43: aload_1
    //   44: invokeinterface next : ()Ljava/lang/Object;
    //   49: checkcast com/bumptech/glide/disklrucache/DiskLruCache$Entry
    //   52: astore_2
    //   53: aload_2
    //   54: invokestatic access$800 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;
    //   57: ifnull -> 34
    //   60: aload_2
    //   61: invokestatic access$800 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;
    //   64: invokevirtual abort : ()V
    //   67: goto -> 34
    //   70: aload_0
    //   71: invokespecial trimToSize : ()V
    //   74: aload_0
    //   75: getfield journalWriter : Ljava/io/Writer;
    //   78: invokevirtual close : ()V
    //   81: aload_0
    //   82: aconst_null
    //   83: putfield journalWriter : Ljava/io/Writer;
    //   86: aload_0
    //   87: monitorexit
    //   88: return
    //   89: astore_1
    //   90: aload_0
    //   91: monitorexit
    //   92: aload_1
    //   93: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	89	finally
    //   14	34	89	finally
    //   34	67	89	finally
    //   70	86	89	finally
  }
  
  public void delete() throws IOException {
    close();
    Util.deleteContents(this.directory);
  }
  
  public Editor edit(String paramString) throws IOException {
    return edit(paramString, -1L);
  }
  
  public void flush() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokespecial checkNotClosed : ()V
    //   6: aload_0
    //   7: invokespecial trimToSize : ()V
    //   10: aload_0
    //   11: getfield journalWriter : Ljava/io/Writer;
    //   14: invokevirtual flush : ()V
    //   17: aload_0
    //   18: monitorexit
    //   19: return
    //   20: astore_1
    //   21: aload_0
    //   22: monitorexit
    //   23: aload_1
    //   24: athrow
    // Exception table:
    //   from	to	target	type
    //   2	17	20	finally
  }
  
  public Value get(String paramString) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokespecial checkNotClosed : ()V
    //   6: aload_0
    //   7: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   10: aload_1
    //   11: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   14: checkcast com/bumptech/glide/disklrucache/DiskLruCache$Entry
    //   17: astore #5
    //   19: aload #5
    //   21: ifnonnull -> 28
    //   24: aload_0
    //   25: monitorexit
    //   26: aconst_null
    //   27: areturn
    //   28: aload #5
    //   30: invokestatic access$700 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Z
    //   33: istore #4
    //   35: iload #4
    //   37: ifne -> 44
    //   40: aload_0
    //   41: monitorexit
    //   42: aconst_null
    //   43: areturn
    //   44: aload #5
    //   46: getfield cleanFiles : [Ljava/io/File;
    //   49: astore #6
    //   51: aload #6
    //   53: arraylength
    //   54: istore_3
    //   55: iconst_0
    //   56: istore_2
    //   57: iload_2
    //   58: iload_3
    //   59: if_icmpge -> 86
    //   62: aload #6
    //   64: iload_2
    //   65: aaload
    //   66: invokevirtual exists : ()Z
    //   69: istore #4
    //   71: iload #4
    //   73: ifne -> 80
    //   76: aload_0
    //   77: monitorexit
    //   78: aconst_null
    //   79: areturn
    //   80: iinc #2, 1
    //   83: goto -> 57
    //   86: aload_0
    //   87: aload_0
    //   88: getfield redundantOpCount : I
    //   91: iconst_1
    //   92: iadd
    //   93: putfield redundantOpCount : I
    //   96: aload_0
    //   97: getfield journalWriter : Ljava/io/Writer;
    //   100: ldc 'READ'
    //   102: invokevirtual append : (Ljava/lang/CharSequence;)Ljava/io/Writer;
    //   105: pop
    //   106: aload_0
    //   107: getfield journalWriter : Ljava/io/Writer;
    //   110: bipush #32
    //   112: invokevirtual append : (C)Ljava/io/Writer;
    //   115: pop
    //   116: aload_0
    //   117: getfield journalWriter : Ljava/io/Writer;
    //   120: aload_1
    //   121: invokevirtual append : (Ljava/lang/CharSequence;)Ljava/io/Writer;
    //   124: pop
    //   125: aload_0
    //   126: getfield journalWriter : Ljava/io/Writer;
    //   129: bipush #10
    //   131: invokevirtual append : (C)Ljava/io/Writer;
    //   134: pop
    //   135: aload_0
    //   136: invokespecial journalRebuildRequired : ()Z
    //   139: ifeq -> 154
    //   142: aload_0
    //   143: getfield executorService : Ljava/util/concurrent/ThreadPoolExecutor;
    //   146: aload_0
    //   147: getfield cleanupCallable : Ljava/util/concurrent/Callable;
    //   150: invokevirtual submit : (Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;
    //   153: pop
    //   154: new com/bumptech/glide/disklrucache/DiskLruCache$Value
    //   157: dup
    //   158: aload_0
    //   159: aload_1
    //   160: aload #5
    //   162: invokestatic access$1300 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)J
    //   165: aload #5
    //   167: getfield cleanFiles : [Ljava/io/File;
    //   170: aload #5
    //   172: invokestatic access$1100 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)[J
    //   175: aconst_null
    //   176: invokespecial <init> : (Lcom/bumptech/glide/disklrucache/DiskLruCache;Ljava/lang/String;J[Ljava/io/File;[JLcom/bumptech/glide/disklrucache/DiskLruCache$1;)V
    //   179: astore_1
    //   180: aload_0
    //   181: monitorexit
    //   182: aload_1
    //   183: areturn
    //   184: astore_1
    //   185: aload_0
    //   186: monitorexit
    //   187: aload_1
    //   188: athrow
    // Exception table:
    //   from	to	target	type
    //   2	19	184	finally
    //   28	35	184	finally
    //   44	55	184	finally
    //   62	71	184	finally
    //   86	154	184	finally
    //   154	180	184	finally
  }
  
  public File getDirectory() {
    return this.directory;
  }
  
  public long getMaxSize() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield maxSize : J
    //   6: lstore_1
    //   7: aload_0
    //   8: monitorexit
    //   9: lload_1
    //   10: lreturn
    //   11: astore_3
    //   12: aload_0
    //   13: monitorexit
    //   14: aload_3
    //   15: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	11	finally
  }
  
  public boolean isClosed() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield journalWriter : Ljava/io/Writer;
    //   6: astore_2
    //   7: aload_2
    //   8: ifnonnull -> 16
    //   11: iconst_1
    //   12: istore_1
    //   13: goto -> 18
    //   16: iconst_0
    //   17: istore_1
    //   18: aload_0
    //   19: monitorexit
    //   20: iload_1
    //   21: ireturn
    //   22: astore_2
    //   23: aload_0
    //   24: monitorexit
    //   25: aload_2
    //   26: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	22	finally
  }
  
  public boolean remove(String paramString) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokespecial checkNotClosed : ()V
    //   6: aload_0
    //   7: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   10: aload_1
    //   11: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   14: checkcast com/bumptech/glide/disklrucache/DiskLruCache$Entry
    //   17: astore #4
    //   19: iconst_0
    //   20: istore_2
    //   21: aload #4
    //   23: ifnull -> 221
    //   26: aload #4
    //   28: invokestatic access$800 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;
    //   31: ifnull -> 37
    //   34: goto -> 221
    //   37: iload_2
    //   38: aload_0
    //   39: getfield valueCount : I
    //   42: if_icmpge -> 140
    //   45: aload #4
    //   47: iload_2
    //   48: invokevirtual getCleanFile : (I)Ljava/io/File;
    //   51: astore_3
    //   52: aload_3
    //   53: invokevirtual exists : ()Z
    //   56: ifeq -> 110
    //   59: aload_3
    //   60: invokevirtual delete : ()Z
    //   63: ifeq -> 69
    //   66: goto -> 110
    //   69: new java/io/IOException
    //   72: astore_1
    //   73: new java/lang/StringBuilder
    //   76: astore #4
    //   78: aload #4
    //   80: invokespecial <init> : ()V
    //   83: aload #4
    //   85: ldc_w 'failed to delete '
    //   88: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   91: pop
    //   92: aload #4
    //   94: aload_3
    //   95: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   98: pop
    //   99: aload_1
    //   100: aload #4
    //   102: invokevirtual toString : ()Ljava/lang/String;
    //   105: invokespecial <init> : (Ljava/lang/String;)V
    //   108: aload_1
    //   109: athrow
    //   110: aload_0
    //   111: aload_0
    //   112: getfield size : J
    //   115: aload #4
    //   117: invokestatic access$1100 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)[J
    //   120: iload_2
    //   121: laload
    //   122: lsub
    //   123: putfield size : J
    //   126: aload #4
    //   128: invokestatic access$1100 : (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)[J
    //   131: iload_2
    //   132: lconst_0
    //   133: lastore
    //   134: iinc #2, 1
    //   137: goto -> 37
    //   140: aload_0
    //   141: aload_0
    //   142: getfield redundantOpCount : I
    //   145: iconst_1
    //   146: iadd
    //   147: putfield redundantOpCount : I
    //   150: aload_0
    //   151: getfield journalWriter : Ljava/io/Writer;
    //   154: ldc 'REMOVE'
    //   156: invokevirtual append : (Ljava/lang/CharSequence;)Ljava/io/Writer;
    //   159: pop
    //   160: aload_0
    //   161: getfield journalWriter : Ljava/io/Writer;
    //   164: bipush #32
    //   166: invokevirtual append : (C)Ljava/io/Writer;
    //   169: pop
    //   170: aload_0
    //   171: getfield journalWriter : Ljava/io/Writer;
    //   174: aload_1
    //   175: invokevirtual append : (Ljava/lang/CharSequence;)Ljava/io/Writer;
    //   178: pop
    //   179: aload_0
    //   180: getfield journalWriter : Ljava/io/Writer;
    //   183: bipush #10
    //   185: invokevirtual append : (C)Ljava/io/Writer;
    //   188: pop
    //   189: aload_0
    //   190: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   193: aload_1
    //   194: invokevirtual remove : (Ljava/lang/Object;)Ljava/lang/Object;
    //   197: pop
    //   198: aload_0
    //   199: invokespecial journalRebuildRequired : ()Z
    //   202: ifeq -> 217
    //   205: aload_0
    //   206: getfield executorService : Ljava/util/concurrent/ThreadPoolExecutor;
    //   209: aload_0
    //   210: getfield cleanupCallable : Ljava/util/concurrent/Callable;
    //   213: invokevirtual submit : (Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;
    //   216: pop
    //   217: aload_0
    //   218: monitorexit
    //   219: iconst_1
    //   220: ireturn
    //   221: aload_0
    //   222: monitorexit
    //   223: iconst_0
    //   224: ireturn
    //   225: astore_1
    //   226: aload_0
    //   227: monitorexit
    //   228: aload_1
    //   229: athrow
    // Exception table:
    //   from	to	target	type
    //   2	19	225	finally
    //   26	34	225	finally
    //   37	66	225	finally
    //   69	110	225	finally
    //   110	134	225	finally
    //   140	217	225	finally
  }
  
  public void setMaxSize(long paramLong) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: lload_1
    //   4: putfield maxSize : J
    //   7: aload_0
    //   8: getfield executorService : Ljava/util/concurrent/ThreadPoolExecutor;
    //   11: aload_0
    //   12: getfield cleanupCallable : Ljava/util/concurrent/Callable;
    //   15: invokevirtual submit : (Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;
    //   18: pop
    //   19: aload_0
    //   20: monitorexit
    //   21: return
    //   22: astore_3
    //   23: aload_0
    //   24: monitorexit
    //   25: aload_3
    //   26: athrow
    // Exception table:
    //   from	to	target	type
    //   2	19	22	finally
  }
  
  public long size() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield size : J
    //   6: lstore_1
    //   7: aload_0
    //   8: monitorexit
    //   9: lload_1
    //   10: lreturn
    //   11: astore_3
    //   12: aload_0
    //   13: monitorexit
    //   14: aload_3
    //   15: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	11	finally
  }
  
  private static final class DiskLruCacheThreadFactory implements ThreadFactory {
    private DiskLruCacheThreadFactory() {}
    
    public Thread newThread(Runnable param1Runnable) {
      // Byte code:
      //   0: aload_0
      //   1: monitorenter
      //   2: new java/lang/Thread
      //   5: astore_2
      //   6: aload_2
      //   7: aload_1
      //   8: ldc 'glide-disk-lru-cache-thread'
      //   10: invokespecial <init> : (Ljava/lang/Runnable;Ljava/lang/String;)V
      //   13: aload_2
      //   14: iconst_1
      //   15: invokevirtual setPriority : (I)V
      //   18: aload_0
      //   19: monitorexit
      //   20: aload_2
      //   21: areturn
      //   22: astore_1
      //   23: aload_0
      //   24: monitorexit
      //   25: aload_1
      //   26: athrow
      // Exception table:
      //   from	to	target	type
      //   2	18	22	finally
    }
  }
  
  public final class Editor {
    private boolean committed;
    
    private final DiskLruCache.Entry entry;
    
    final DiskLruCache this$0;
    
    private final boolean[] written;
    
    private Editor(DiskLruCache.Entry param1Entry) {
      boolean[] arrayOfBoolean;
      this.entry = param1Entry;
      if (param1Entry.readable) {
        DiskLruCache.this = null;
      } else {
        arrayOfBoolean = new boolean[DiskLruCache.this.valueCount];
      } 
      this.written = arrayOfBoolean;
    }
    
    private InputStream newInputStream(int param1Int) throws IOException {
      synchronized (DiskLruCache.this) {
        if (this.entry.currentEditor == this) {
          if (!this.entry.readable)
            return null; 
          try {
            FileInputStream fileInputStream = new FileInputStream();
            this(this.entry.getCleanFile(param1Int));
            return fileInputStream;
          } catch (FileNotFoundException fileNotFoundException) {
            return null;
          } 
        } 
        IllegalStateException illegalStateException = new IllegalStateException();
        this();
        throw illegalStateException;
      } 
    }
    
    public void abort() throws IOException {
      DiskLruCache.this.completeEdit(this, false);
    }
    
    public void abortUnlessCommitted() {
      if (!this.committed)
        try {
          abort();
        } catch (IOException iOException) {} 
    }
    
    public void commit() throws IOException {
      DiskLruCache.this.completeEdit(this, true);
      this.committed = true;
    }
    
    public File getFile(int param1Int) throws IOException {
      synchronized (DiskLruCache.this) {
        if (this.entry.currentEditor == this) {
          if (!this.entry.readable)
            this.written[param1Int] = true; 
          File file = this.entry.getDirtyFile(param1Int);
          if (!DiskLruCache.this.directory.exists())
            DiskLruCache.this.directory.mkdirs(); 
          return file;
        } 
        IllegalStateException illegalStateException = new IllegalStateException();
        this();
        throw illegalStateException;
      } 
    }
    
    public String getString(int param1Int) throws IOException {
      InputStream inputStream = newInputStream(param1Int);
      if (inputStream != null) {
        String str = DiskLruCache.inputStreamToString(inputStream);
      } else {
        inputStream = null;
      } 
      return (String)inputStream;
    }
    
    public void set(int param1Int, String param1String) throws IOException {
      OutputStreamWriter outputStreamWriter = null;
      try {
        FileOutputStream fileOutputStream = new FileOutputStream();
        this(getFile(param1Int));
        OutputStreamWriter outputStreamWriter1 = new OutputStreamWriter();
        this(fileOutputStream, Util.UTF_8);
        try {
          outputStreamWriter1.write(param1String);
          return;
        } finally {
          param1String = null;
        } 
      } finally {}
      Util.closeQuietly(outputStreamWriter);
      throw param1String;
    }
  }
  
  private final class Entry {
    File[] cleanFiles;
    
    private DiskLruCache.Editor currentEditor;
    
    File[] dirtyFiles;
    
    private final String key;
    
    private final long[] lengths;
    
    private boolean readable;
    
    private long sequenceNumber;
    
    final DiskLruCache this$0;
    
    private Entry(String param1String) {
      this.key = param1String;
      this.lengths = new long[DiskLruCache.this.valueCount];
      this.cleanFiles = new File[DiskLruCache.this.valueCount];
      this.dirtyFiles = new File[DiskLruCache.this.valueCount];
      StringBuilder stringBuilder = new StringBuilder(param1String);
      stringBuilder.append('.');
      int i = stringBuilder.length();
      for (byte b = 0; b < DiskLruCache.this.valueCount; b++) {
        stringBuilder.append(b);
        this.cleanFiles[b] = new File(DiskLruCache.this.directory, stringBuilder.toString());
        stringBuilder.append(".tmp");
        this.dirtyFiles[b] = new File(DiskLruCache.this.directory, stringBuilder.toString());
        stringBuilder.setLength(i);
      } 
    }
    
    private IOException invalidLengths(String[] param1ArrayOfString) throws IOException {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("unexpected journal line: ");
      stringBuilder.append(Arrays.toString((Object[])param1ArrayOfString));
      throw new IOException(stringBuilder.toString());
    }
    
    private void setLengths(String[] param1ArrayOfString) throws IOException {
      if (param1ArrayOfString.length == DiskLruCache.this.valueCount) {
        byte b = 0;
        try {
          while (b < param1ArrayOfString.length) {
            this.lengths[b] = Long.parseLong(param1ArrayOfString[b]);
            b++;
          } 
          return;
        } catch (NumberFormatException numberFormatException) {
          throw invalidLengths(param1ArrayOfString);
        } 
      } 
      throw invalidLengths(param1ArrayOfString);
    }
    
    public File getCleanFile(int param1Int) {
      return this.cleanFiles[param1Int];
    }
    
    public File getDirtyFile(int param1Int) {
      return this.dirtyFiles[param1Int];
    }
    
    public String getLengths() throws IOException {
      StringBuilder stringBuilder = new StringBuilder();
      for (long l : this.lengths) {
        stringBuilder.append(' ');
        stringBuilder.append(l);
      } 
      return stringBuilder.toString();
    }
  }
  
  public final class Value {
    private final File[] files;
    
    private final String key;
    
    private final long[] lengths;
    
    private final long sequenceNumber;
    
    final DiskLruCache this$0;
    
    private Value(String param1String, long param1Long, File[] param1ArrayOfFile, long[] param1ArrayOflong) {
      this.key = param1String;
      this.sequenceNumber = param1Long;
      this.files = param1ArrayOfFile;
      this.lengths = param1ArrayOflong;
    }
    
    public DiskLruCache.Editor edit() throws IOException {
      return DiskLruCache.this.edit(this.key, this.sequenceNumber);
    }
    
    public File getFile(int param1Int) {
      return this.files[param1Int];
    }
    
    public long getLength(int param1Int) {
      return this.lengths[param1Int];
    }
    
    public String getString(int param1Int) throws IOException {
      return DiskLruCache.inputStreamToString(new FileInputStream(this.files[param1Int]));
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\disklrucache\DiskLruCache.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */