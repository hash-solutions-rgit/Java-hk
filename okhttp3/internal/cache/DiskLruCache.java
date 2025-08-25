package okhttp3.internal.cache;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.internal.Util;
import okhttp3.internal.io.FileSystem;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

public final class DiskLruCache implements Closeable, Flushable {
  static final boolean $assertionsDisabled = false;
  
  static final long ANY_SEQUENCE_NUMBER = -1L;
  
  private static final String CLEAN = "CLEAN";
  
  private static final String DIRTY = "DIRTY";
  
  static final String JOURNAL_FILE = "journal";
  
  static final String JOURNAL_FILE_BACKUP = "journal.bkp";
  
  static final String JOURNAL_FILE_TEMP = "journal.tmp";
  
  static final Pattern LEGAL_KEY_PATTERN = Pattern.compile("[a-z0-9_-]{1,120}");
  
  static final String MAGIC = "libcore.io.DiskLruCache";
  
  private static final String READ = "READ";
  
  private static final String REMOVE = "REMOVE";
  
  static final String VERSION_1 = "1";
  
  private final int appVersion;
  
  private final Runnable cleanupRunnable = new Runnable() {
      final DiskLruCache this$0;
      
      public void run() {
        synchronized (DiskLruCache.this) {
          boolean bool;
          if (!DiskLruCache.this.initialized) {
            bool = true;
          } else {
            bool = false;
          } 
          if (bool | DiskLruCache.this.closed)
            return; 
          try {
            DiskLruCache.this.trimToSize();
          } catch (IOException iOException) {
            DiskLruCache.this.mostRecentTrimFailed = true;
          } 
          try {
            if (DiskLruCache.this.journalRebuildRequired()) {
              DiskLruCache.this.rebuildJournal();
              DiskLruCache.this.redundantOpCount = 0;
            } 
          } catch (IOException iOException) {
            DiskLruCache.this.mostRecentRebuildFailed = true;
            DiskLruCache.this.journalWriter = Okio.buffer(Okio.blackhole());
          } 
          return;
        } 
      }
    };
  
  boolean closed;
  
  final File directory;
  
  private final Executor executor;
  
  final FileSystem fileSystem;
  
  boolean hasJournalErrors;
  
  boolean initialized;
  
  private final File journalFile;
  
  private final File journalFileBackup;
  
  private final File journalFileTmp;
  
  BufferedSink journalWriter;
  
  final LinkedHashMap<String, Entry> lruEntries = new LinkedHashMap<String, Entry>(0, 0.75F, true);
  
  private long maxSize;
  
  boolean mostRecentRebuildFailed;
  
  boolean mostRecentTrimFailed;
  
  private long nextSequenceNumber = 0L;
  
  int redundantOpCount;
  
  private long size = 0L;
  
  final int valueCount;
  
  DiskLruCache(FileSystem paramFileSystem, File paramFile, int paramInt1, int paramInt2, long paramLong, Executor paramExecutor) {
    this.fileSystem = paramFileSystem;
    this.directory = paramFile;
    this.appVersion = paramInt1;
    this.journalFile = new File(paramFile, "journal");
    this.journalFileTmp = new File(paramFile, "journal.tmp");
    this.journalFileBackup = new File(paramFile, "journal.bkp");
    this.valueCount = paramInt2;
    this.maxSize = paramLong;
    this.executor = paramExecutor;
  }
  
  private void checkNotClosed() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokevirtual isClosed : ()Z
    //   6: istore_1
    //   7: iload_1
    //   8: ifne -> 14
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: new java/lang/IllegalStateException
    //   17: astore_2
    //   18: aload_2
    //   19: ldc 'cache is closed'
    //   21: invokespecial <init> : (Ljava/lang/String;)V
    //   24: aload_2
    //   25: athrow
    //   26: astore_2
    //   27: aload_0
    //   28: monitorexit
    //   29: aload_2
    //   30: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	26	finally
    //   14	26	26	finally
  }
  
  public static DiskLruCache create(FileSystem paramFileSystem, File paramFile, int paramInt1, int paramInt2, long paramLong) {
    if (paramLong > 0L) {
      if (paramInt2 > 0)
        return new DiskLruCache(paramFileSystem, paramFile, paramInt1, paramInt2, paramLong, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>(), Util.threadFactory("OkHttp DiskLruCache", true))); 
      throw new IllegalArgumentException("valueCount <= 0");
    } 
    throw new IllegalArgumentException("maxSize <= 0");
  }
  
  private BufferedSink newJournalWriter() throws FileNotFoundException {
    return Okio.buffer((Sink)new FaultHidingSink(this.fileSystem.appendingSink(this.journalFile)) {
          static final boolean $assertionsDisabled = false;
          
          final DiskLruCache this$0;
          
          protected void onException(IOException param1IOException) {
            DiskLruCache.this.hasJournalErrors = true;
          }
        });
  }
  
  private void processJournal() throws IOException {
    this.fileSystem.delete(this.journalFileTmp);
    Iterator<Entry> iterator = this.lruEntries.values().iterator();
    while (iterator.hasNext()) {
      Entry entry = iterator.next();
      Editor editor = entry.currentEditor;
      boolean bool = false;
      byte b = 0;
      if (editor == null) {
        while (b < this.valueCount) {
          this.size += entry.lengths[b];
          b++;
        } 
        continue;
      } 
      entry.currentEditor = null;
      for (b = bool; b < this.valueCount; b++) {
        this.fileSystem.delete(entry.cleanFiles[b]);
        this.fileSystem.delete(entry.dirtyFiles[b]);
      } 
      iterator.remove();
    } 
  }
  
  private void readJournal() throws IOException {
    BufferedSource bufferedSource = Okio.buffer(this.fileSystem.source(this.journalFile));
    try {
      String str3 = bufferedSource.readUtf8LineStrict();
      String str1 = bufferedSource.readUtf8LineStrict();
      String str5 = bufferedSource.readUtf8LineStrict();
      String str2 = bufferedSource.readUtf8LineStrict();
      String str4 = bufferedSource.readUtf8LineStrict();
      if ("libcore.io.DiskLruCache".equals(str3) && "1".equals(str1) && Integer.toString(this.appVersion).equals(str5) && Integer.toString(this.valueCount).equals(str2)) {
        boolean bool = "".equals(str4);
        if (bool) {
          byte b = 0;
          try {
            while (true) {
              readJournalLine(bufferedSource.readUtf8LineStrict());
              b++;
            } 
          } catch (EOFException eOFException) {
            this.redundantOpCount = b - this.lruEntries.size();
            if (!bufferedSource.exhausted()) {
              rebuildJournal();
            } else {
              this.journalWriter = newJournalWriter();
            } 
            return;
          } 
        } 
      } 
      IOException iOException = new IOException();
      StringBuilder stringBuilder = new StringBuilder();
      this();
      stringBuilder.append("unexpected journal header: [");
      stringBuilder.append(str3);
      stringBuilder.append(", ");
      stringBuilder.append((String)eOFException);
      stringBuilder.append(", ");
      stringBuilder.append(str2);
      stringBuilder.append(", ");
      stringBuilder.append(str4);
      stringBuilder.append("]");
      this(stringBuilder.toString());
      throw iOException;
    } finally {
      Exception exception = null;
    } 
  }
  
  private void readJournalLine(String paramString) throws IOException {
    String[] arrayOfString;
    int i = paramString.indexOf(' ');
    if (i != -1) {
      String str;
      int k = i + 1;
      int j = paramString.indexOf(' ', k);
      if (j == -1) {
        String str1 = paramString.substring(k);
        str = str1;
        if (i == 6) {
          str = str1;
          if (paramString.startsWith("REMOVE")) {
            this.lruEntries.remove(str1);
            return;
          } 
        } 
      } else {
        str = paramString.substring(k, j);
      } 
      Entry entry2 = this.lruEntries.get(str);
      Entry entry1 = entry2;
      if (entry2 == null) {
        entry1 = new Entry(str);
        this.lruEntries.put(str, entry1);
      } 
      if (j != -1 && i == 5 && paramString.startsWith("CLEAN")) {
        arrayOfString = paramString.substring(j + 1).split(" ");
        entry1.readable = true;
        entry1.currentEditor = null;
        entry1.setLengths(arrayOfString);
      } else if (j == -1 && i == 5 && arrayOfString.startsWith("DIRTY")) {
        entry1.currentEditor = new Editor(entry1);
      } else if (j != -1 || i != 4 || !arrayOfString.startsWith("READ")) {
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
  
  private void validateKey(String paramString) {
    if (LEGAL_KEY_PATTERN.matcher(paramString).matches())
      return; 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("keys must match regex [a-z0-9_-]{1,120}: \"");
    stringBuilder.append(paramString);
    stringBuilder.append("\"");
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public void close() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield initialized : Z
    //   6: ifeq -> 108
    //   9: aload_0
    //   10: getfield closed : Z
    //   13: ifeq -> 19
    //   16: goto -> 108
    //   19: aload_0
    //   20: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   23: invokevirtual values : ()Ljava/util/Collection;
    //   26: aload_0
    //   27: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   30: invokevirtual size : ()I
    //   33: anewarray okhttp3/internal/cache/DiskLruCache$Entry
    //   36: invokeinterface toArray : ([Ljava/lang/Object;)[Ljava/lang/Object;
    //   41: checkcast [Lokhttp3/internal/cache/DiskLruCache$Entry;
    //   44: astore #4
    //   46: aload #4
    //   48: arraylength
    //   49: istore_2
    //   50: iconst_0
    //   51: istore_1
    //   52: iload_1
    //   53: iload_2
    //   54: if_icmpge -> 82
    //   57: aload #4
    //   59: iload_1
    //   60: aaload
    //   61: astore_3
    //   62: aload_3
    //   63: getfield currentEditor : Lokhttp3/internal/cache/DiskLruCache$Editor;
    //   66: ifnull -> 76
    //   69: aload_3
    //   70: getfield currentEditor : Lokhttp3/internal/cache/DiskLruCache$Editor;
    //   73: invokevirtual abort : ()V
    //   76: iinc #1, 1
    //   79: goto -> 52
    //   82: aload_0
    //   83: invokevirtual trimToSize : ()V
    //   86: aload_0
    //   87: getfield journalWriter : Lokio/BufferedSink;
    //   90: invokeinterface close : ()V
    //   95: aload_0
    //   96: aconst_null
    //   97: putfield journalWriter : Lokio/BufferedSink;
    //   100: aload_0
    //   101: iconst_1
    //   102: putfield closed : Z
    //   105: aload_0
    //   106: monitorexit
    //   107: return
    //   108: aload_0
    //   109: iconst_1
    //   110: putfield closed : Z
    //   113: aload_0
    //   114: monitorexit
    //   115: return
    //   116: astore_3
    //   117: aload_0
    //   118: monitorexit
    //   119: aload_3
    //   120: athrow
    // Exception table:
    //   from	to	target	type
    //   2	16	116	finally
    //   19	50	116	finally
    //   62	76	116	finally
    //   82	105	116	finally
    //   108	113	116	finally
  }
  
  void completeEdit(Editor paramEditor, boolean paramBoolean) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_1
    //   3: getfield entry : Lokhttp3/internal/cache/DiskLruCache$Entry;
    //   6: astore #10
    //   8: aload #10
    //   10: getfield currentEditor : Lokhttp3/internal/cache/DiskLruCache$Editor;
    //   13: aload_1
    //   14: if_acmpne -> 480
    //   17: iconst_0
    //   18: istore #5
    //   20: iload #5
    //   22: istore #4
    //   24: iload_2
    //   25: ifeq -> 138
    //   28: iload #5
    //   30: istore #4
    //   32: aload #10
    //   34: getfield readable : Z
    //   37: ifne -> 138
    //   40: iconst_0
    //   41: istore_3
    //   42: iload #5
    //   44: istore #4
    //   46: iload_3
    //   47: aload_0
    //   48: getfield valueCount : I
    //   51: if_icmpge -> 138
    //   54: aload_1
    //   55: getfield written : [Z
    //   58: iload_3
    //   59: baload
    //   60: ifeq -> 95
    //   63: aload_0
    //   64: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   67: aload #10
    //   69: getfield dirtyFiles : [Ljava/io/File;
    //   72: iload_3
    //   73: aaload
    //   74: invokeinterface exists : (Ljava/io/File;)Z
    //   79: ifne -> 89
    //   82: aload_1
    //   83: invokevirtual abort : ()V
    //   86: aload_0
    //   87: monitorexit
    //   88: return
    //   89: iinc #3, 1
    //   92: goto -> 42
    //   95: aload_1
    //   96: invokevirtual abort : ()V
    //   99: new java/lang/IllegalStateException
    //   102: astore #10
    //   104: new java/lang/StringBuilder
    //   107: astore_1
    //   108: aload_1
    //   109: invokespecial <init> : ()V
    //   112: aload_1
    //   113: ldc_w 'Newly created entry didn't create value for index '
    //   116: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   119: pop
    //   120: aload_1
    //   121: iload_3
    //   122: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   125: pop
    //   126: aload #10
    //   128: aload_1
    //   129: invokevirtual toString : ()Ljava/lang/String;
    //   132: invokespecial <init> : (Ljava/lang/String;)V
    //   135: aload #10
    //   137: athrow
    //   138: iload #4
    //   140: aload_0
    //   141: getfield valueCount : I
    //   144: if_icmpge -> 262
    //   147: aload #10
    //   149: getfield dirtyFiles : [Ljava/io/File;
    //   152: iload #4
    //   154: aaload
    //   155: astore #11
    //   157: iload_2
    //   158: ifeq -> 245
    //   161: aload_0
    //   162: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   165: aload #11
    //   167: invokeinterface exists : (Ljava/io/File;)Z
    //   172: ifeq -> 256
    //   175: aload #10
    //   177: getfield cleanFiles : [Ljava/io/File;
    //   180: iload #4
    //   182: aaload
    //   183: astore_1
    //   184: aload_0
    //   185: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   188: aload #11
    //   190: aload_1
    //   191: invokeinterface rename : (Ljava/io/File;Ljava/io/File;)V
    //   196: aload #10
    //   198: getfield lengths : [J
    //   201: iload #4
    //   203: laload
    //   204: lstore #6
    //   206: aload_0
    //   207: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   210: aload_1
    //   211: invokeinterface size : (Ljava/io/File;)J
    //   216: lstore #8
    //   218: aload #10
    //   220: getfield lengths : [J
    //   223: iload #4
    //   225: lload #8
    //   227: lastore
    //   228: aload_0
    //   229: aload_0
    //   230: getfield size : J
    //   233: lload #6
    //   235: lsub
    //   236: lload #8
    //   238: ladd
    //   239: putfield size : J
    //   242: goto -> 256
    //   245: aload_0
    //   246: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   249: aload #11
    //   251: invokeinterface delete : (Ljava/io/File;)V
    //   256: iinc #4, 1
    //   259: goto -> 138
    //   262: aload_0
    //   263: aload_0
    //   264: getfield redundantOpCount : I
    //   267: iconst_1
    //   268: iadd
    //   269: putfield redundantOpCount : I
    //   272: aload #10
    //   274: aconst_null
    //   275: putfield currentEditor : Lokhttp3/internal/cache/DiskLruCache$Editor;
    //   278: aload #10
    //   280: getfield readable : Z
    //   283: iload_2
    //   284: ior
    //   285: ifeq -> 377
    //   288: aload #10
    //   290: iconst_1
    //   291: putfield readable : Z
    //   294: aload_0
    //   295: getfield journalWriter : Lokio/BufferedSink;
    //   298: ldc 'CLEAN'
    //   300: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   305: bipush #32
    //   307: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   312: pop
    //   313: aload_0
    //   314: getfield journalWriter : Lokio/BufferedSink;
    //   317: aload #10
    //   319: getfield key : Ljava/lang/String;
    //   322: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   327: pop
    //   328: aload #10
    //   330: aload_0
    //   331: getfield journalWriter : Lokio/BufferedSink;
    //   334: invokevirtual writeLengths : (Lokio/BufferedSink;)V
    //   337: aload_0
    //   338: getfield journalWriter : Lokio/BufferedSink;
    //   341: bipush #10
    //   343: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   348: pop
    //   349: iload_2
    //   350: ifeq -> 436
    //   353: aload_0
    //   354: getfield nextSequenceNumber : J
    //   357: lstore #6
    //   359: aload_0
    //   360: lconst_1
    //   361: lload #6
    //   363: ladd
    //   364: putfield nextSequenceNumber : J
    //   367: aload #10
    //   369: lload #6
    //   371: putfield sequenceNumber : J
    //   374: goto -> 436
    //   377: aload_0
    //   378: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   381: aload #10
    //   383: getfield key : Ljava/lang/String;
    //   386: invokevirtual remove : (Ljava/lang/Object;)Ljava/lang/Object;
    //   389: pop
    //   390: aload_0
    //   391: getfield journalWriter : Lokio/BufferedSink;
    //   394: ldc 'REMOVE'
    //   396: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   401: bipush #32
    //   403: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   408: pop
    //   409: aload_0
    //   410: getfield journalWriter : Lokio/BufferedSink;
    //   413: aload #10
    //   415: getfield key : Ljava/lang/String;
    //   418: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   423: pop
    //   424: aload_0
    //   425: getfield journalWriter : Lokio/BufferedSink;
    //   428: bipush #10
    //   430: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   435: pop
    //   436: aload_0
    //   437: getfield journalWriter : Lokio/BufferedSink;
    //   440: invokeinterface flush : ()V
    //   445: aload_0
    //   446: getfield size : J
    //   449: aload_0
    //   450: getfield maxSize : J
    //   453: lcmp
    //   454: ifgt -> 464
    //   457: aload_0
    //   458: invokevirtual journalRebuildRequired : ()Z
    //   461: ifeq -> 477
    //   464: aload_0
    //   465: getfield executor : Ljava/util/concurrent/Executor;
    //   468: aload_0
    //   469: getfield cleanupRunnable : Ljava/lang/Runnable;
    //   472: invokeinterface execute : (Ljava/lang/Runnable;)V
    //   477: aload_0
    //   478: monitorexit
    //   479: return
    //   480: new java/lang/IllegalStateException
    //   483: astore_1
    //   484: aload_1
    //   485: invokespecial <init> : ()V
    //   488: aload_1
    //   489: athrow
    //   490: astore_1
    //   491: aload_0
    //   492: monitorexit
    //   493: aload_1
    //   494: athrow
    // Exception table:
    //   from	to	target	type
    //   2	17	490	finally
    //   32	40	490	finally
    //   46	86	490	finally
    //   95	138	490	finally
    //   138	157	490	finally
    //   161	242	490	finally
    //   245	256	490	finally
    //   262	349	490	finally
    //   353	374	490	finally
    //   377	436	490	finally
    //   436	464	490	finally
    //   464	477	490	finally
    //   480	490	490	finally
  }
  
  public void delete() throws IOException {
    close();
    this.fileSystem.deleteContents(this.directory);
  }
  
  @Nullable
  public Editor edit(String paramString) throws IOException {
    return edit(paramString, -1L);
  }
  
  Editor edit(String paramString, long paramLong) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokevirtual initialize : ()V
    //   6: aload_0
    //   7: invokespecial checkNotClosed : ()V
    //   10: aload_0
    //   11: aload_1
    //   12: invokespecial validateKey : (Ljava/lang/String;)V
    //   15: aload_0
    //   16: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   19: aload_1
    //   20: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   23: checkcast okhttp3/internal/cache/DiskLruCache$Entry
    //   26: astore #8
    //   28: lload_2
    //   29: ldc2_w -1
    //   32: lcmp
    //   33: ifeq -> 59
    //   36: aload #8
    //   38: ifnull -> 55
    //   41: aload #8
    //   43: getfield sequenceNumber : J
    //   46: lstore #4
    //   48: lload #4
    //   50: lload_2
    //   51: lcmp
    //   52: ifeq -> 59
    //   55: aload_0
    //   56: monitorexit
    //   57: aconst_null
    //   58: areturn
    //   59: aload #8
    //   61: ifnull -> 80
    //   64: aload #8
    //   66: getfield currentEditor : Lokhttp3/internal/cache/DiskLruCache$Editor;
    //   69: astore #7
    //   71: aload #7
    //   73: ifnull -> 80
    //   76: aload_0
    //   77: monitorexit
    //   78: aconst_null
    //   79: areturn
    //   80: aload_0
    //   81: getfield mostRecentTrimFailed : Z
    //   84: ifne -> 206
    //   87: aload_0
    //   88: getfield mostRecentRebuildFailed : Z
    //   91: ifeq -> 97
    //   94: goto -> 206
    //   97: aload_0
    //   98: getfield journalWriter : Lokio/BufferedSink;
    //   101: ldc 'DIRTY'
    //   103: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   108: bipush #32
    //   110: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   115: aload_1
    //   116: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   121: bipush #10
    //   123: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   128: pop
    //   129: aload_0
    //   130: getfield journalWriter : Lokio/BufferedSink;
    //   133: invokeinterface flush : ()V
    //   138: aload_0
    //   139: getfield hasJournalErrors : Z
    //   142: istore #6
    //   144: iload #6
    //   146: ifeq -> 153
    //   149: aload_0
    //   150: monitorexit
    //   151: aconst_null
    //   152: areturn
    //   153: aload #8
    //   155: astore #7
    //   157: aload #8
    //   159: ifnonnull -> 185
    //   162: new okhttp3/internal/cache/DiskLruCache$Entry
    //   165: astore #7
    //   167: aload #7
    //   169: aload_0
    //   170: aload_1
    //   171: invokespecial <init> : (Lokhttp3/internal/cache/DiskLruCache;Ljava/lang/String;)V
    //   174: aload_0
    //   175: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   178: aload_1
    //   179: aload #7
    //   181: invokevirtual put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   184: pop
    //   185: new okhttp3/internal/cache/DiskLruCache$Editor
    //   188: astore_1
    //   189: aload_1
    //   190: aload_0
    //   191: aload #7
    //   193: invokespecial <init> : (Lokhttp3/internal/cache/DiskLruCache;Lokhttp3/internal/cache/DiskLruCache$Entry;)V
    //   196: aload #7
    //   198: aload_1
    //   199: putfield currentEditor : Lokhttp3/internal/cache/DiskLruCache$Editor;
    //   202: aload_0
    //   203: monitorexit
    //   204: aload_1
    //   205: areturn
    //   206: aload_0
    //   207: getfield executor : Ljava/util/concurrent/Executor;
    //   210: aload_0
    //   211: getfield cleanupRunnable : Ljava/lang/Runnable;
    //   214: invokeinterface execute : (Ljava/lang/Runnable;)V
    //   219: aload_0
    //   220: monitorexit
    //   221: aconst_null
    //   222: areturn
    //   223: astore_1
    //   224: aload_0
    //   225: monitorexit
    //   226: aload_1
    //   227: athrow
    // Exception table:
    //   from	to	target	type
    //   2	28	223	finally
    //   41	48	223	finally
    //   64	71	223	finally
    //   80	94	223	finally
    //   97	144	223	finally
    //   162	185	223	finally
    //   185	202	223	finally
    //   206	219	223	finally
  }
  
  public void evictAll() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokevirtual initialize : ()V
    //   6: aload_0
    //   7: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   10: invokevirtual values : ()Ljava/util/Collection;
    //   13: aload_0
    //   14: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   17: invokevirtual size : ()I
    //   20: anewarray okhttp3/internal/cache/DiskLruCache$Entry
    //   23: invokeinterface toArray : ([Ljava/lang/Object;)[Ljava/lang/Object;
    //   28: checkcast [Lokhttp3/internal/cache/DiskLruCache$Entry;
    //   31: astore_3
    //   32: aload_3
    //   33: arraylength
    //   34: istore_2
    //   35: iconst_0
    //   36: istore_1
    //   37: iload_1
    //   38: iload_2
    //   39: if_icmpge -> 56
    //   42: aload_0
    //   43: aload_3
    //   44: iload_1
    //   45: aaload
    //   46: invokevirtual removeEntry : (Lokhttp3/internal/cache/DiskLruCache$Entry;)Z
    //   49: pop
    //   50: iinc #1, 1
    //   53: goto -> 37
    //   56: aload_0
    //   57: iconst_0
    //   58: putfield mostRecentTrimFailed : Z
    //   61: aload_0
    //   62: monitorexit
    //   63: return
    //   64: astore_3
    //   65: aload_0
    //   66: monitorexit
    //   67: aload_3
    //   68: athrow
    // Exception table:
    //   from	to	target	type
    //   2	35	64	finally
    //   42	50	64	finally
    //   56	61	64	finally
  }
  
  public void flush() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield initialized : Z
    //   6: istore_1
    //   7: iload_1
    //   8: ifne -> 14
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: aload_0
    //   15: invokespecial checkNotClosed : ()V
    //   18: aload_0
    //   19: invokevirtual trimToSize : ()V
    //   22: aload_0
    //   23: getfield journalWriter : Lokio/BufferedSink;
    //   26: invokeinterface flush : ()V
    //   31: aload_0
    //   32: monitorexit
    //   33: return
    //   34: astore_2
    //   35: aload_0
    //   36: monitorexit
    //   37: aload_2
    //   38: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	34	finally
    //   14	31	34	finally
  }
  
  public Snapshot get(String paramString) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokevirtual initialize : ()V
    //   6: aload_0
    //   7: invokespecial checkNotClosed : ()V
    //   10: aload_0
    //   11: aload_1
    //   12: invokespecial validateKey : (Ljava/lang/String;)V
    //   15: aload_0
    //   16: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   19: aload_1
    //   20: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   23: checkcast okhttp3/internal/cache/DiskLruCache$Entry
    //   26: astore_2
    //   27: aload_2
    //   28: ifnull -> 120
    //   31: aload_2
    //   32: getfield readable : Z
    //   35: ifne -> 41
    //   38: goto -> 120
    //   41: aload_2
    //   42: invokevirtual snapshot : ()Lokhttp3/internal/cache/DiskLruCache$Snapshot;
    //   45: astore_2
    //   46: aload_2
    //   47: ifnonnull -> 54
    //   50: aload_0
    //   51: monitorexit
    //   52: aconst_null
    //   53: areturn
    //   54: aload_0
    //   55: aload_0
    //   56: getfield redundantOpCount : I
    //   59: iconst_1
    //   60: iadd
    //   61: putfield redundantOpCount : I
    //   64: aload_0
    //   65: getfield journalWriter : Lokio/BufferedSink;
    //   68: ldc 'READ'
    //   70: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   75: bipush #32
    //   77: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   82: aload_1
    //   83: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   88: bipush #10
    //   90: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   95: pop
    //   96: aload_0
    //   97: invokevirtual journalRebuildRequired : ()Z
    //   100: ifeq -> 116
    //   103: aload_0
    //   104: getfield executor : Ljava/util/concurrent/Executor;
    //   107: aload_0
    //   108: getfield cleanupRunnable : Ljava/lang/Runnable;
    //   111: invokeinterface execute : (Ljava/lang/Runnable;)V
    //   116: aload_0
    //   117: monitorexit
    //   118: aload_2
    //   119: areturn
    //   120: aload_0
    //   121: monitorexit
    //   122: aconst_null
    //   123: areturn
    //   124: astore_1
    //   125: aload_0
    //   126: monitorexit
    //   127: aload_1
    //   128: athrow
    // Exception table:
    //   from	to	target	type
    //   2	27	124	finally
    //   31	38	124	finally
    //   41	46	124	finally
    //   54	116	124	finally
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
  
  public void initialize() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield initialized : Z
    //   6: istore_1
    //   7: iload_1
    //   8: ifeq -> 14
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: aload_0
    //   15: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   18: aload_0
    //   19: getfield journalFileBackup : Ljava/io/File;
    //   22: invokeinterface exists : (Ljava/io/File;)Z
    //   27: ifeq -> 79
    //   30: aload_0
    //   31: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   34: aload_0
    //   35: getfield journalFile : Ljava/io/File;
    //   38: invokeinterface exists : (Ljava/io/File;)Z
    //   43: ifeq -> 62
    //   46: aload_0
    //   47: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   50: aload_0
    //   51: getfield journalFileBackup : Ljava/io/File;
    //   54: invokeinterface delete : (Ljava/io/File;)V
    //   59: goto -> 79
    //   62: aload_0
    //   63: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   66: aload_0
    //   67: getfield journalFileBackup : Ljava/io/File;
    //   70: aload_0
    //   71: getfield journalFile : Ljava/io/File;
    //   74: invokeinterface rename : (Ljava/io/File;Ljava/io/File;)V
    //   79: aload_0
    //   80: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   83: aload_0
    //   84: getfield journalFile : Ljava/io/File;
    //   87: invokeinterface exists : (Ljava/io/File;)Z
    //   92: istore_1
    //   93: iload_1
    //   94: ifeq -> 201
    //   97: aload_0
    //   98: invokespecial readJournal : ()V
    //   101: aload_0
    //   102: invokespecial processJournal : ()V
    //   105: aload_0
    //   106: iconst_1
    //   107: putfield initialized : Z
    //   110: aload_0
    //   111: monitorexit
    //   112: return
    //   113: astore #4
    //   115: invokestatic get : ()Lokhttp3/internal/platform/Platform;
    //   118: astore_3
    //   119: new java/lang/StringBuilder
    //   122: astore_2
    //   123: aload_2
    //   124: invokespecial <init> : ()V
    //   127: aload_2
    //   128: ldc_w 'DiskLruCache '
    //   131: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   134: pop
    //   135: aload_2
    //   136: aload_0
    //   137: getfield directory : Ljava/io/File;
    //   140: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   143: pop
    //   144: aload_2
    //   145: ldc_w ' is corrupt: '
    //   148: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   151: pop
    //   152: aload_2
    //   153: aload #4
    //   155: invokevirtual getMessage : ()Ljava/lang/String;
    //   158: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   161: pop
    //   162: aload_2
    //   163: ldc_w ', removing'
    //   166: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   169: pop
    //   170: aload_3
    //   171: iconst_5
    //   172: aload_2
    //   173: invokevirtual toString : ()Ljava/lang/String;
    //   176: aload #4
    //   178: invokevirtual log : (ILjava/lang/String;Ljava/lang/Throwable;)V
    //   181: aload_0
    //   182: invokevirtual delete : ()V
    //   185: aload_0
    //   186: iconst_0
    //   187: putfield closed : Z
    //   190: goto -> 201
    //   193: astore_2
    //   194: aload_0
    //   195: iconst_0
    //   196: putfield closed : Z
    //   199: aload_2
    //   200: athrow
    //   201: aload_0
    //   202: invokevirtual rebuildJournal : ()V
    //   205: aload_0
    //   206: iconst_1
    //   207: putfield initialized : Z
    //   210: aload_0
    //   211: monitorexit
    //   212: return
    //   213: astore_2
    //   214: aload_0
    //   215: monitorexit
    //   216: aload_2
    //   217: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	213	finally
    //   14	59	213	finally
    //   62	79	213	finally
    //   79	93	213	finally
    //   97	110	113	java/io/IOException
    //   97	110	213	finally
    //   115	181	213	finally
    //   181	185	193	finally
    //   185	190	213	finally
    //   194	201	213	finally
    //   201	210	213	finally
  }
  
  public boolean isClosed() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield closed : Z
    //   6: istore_1
    //   7: aload_0
    //   8: monitorexit
    //   9: iload_1
    //   10: ireturn
    //   11: astore_2
    //   12: aload_0
    //   13: monitorexit
    //   14: aload_2
    //   15: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	11	finally
  }
  
  boolean journalRebuildRequired() {
    boolean bool;
    int i = this.redundantOpCount;
    if (i >= 2000 && i >= this.lruEntries.size()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  void rebuildJournal() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield journalWriter : Lokio/BufferedSink;
    //   6: astore_1
    //   7: aload_1
    //   8: ifnull -> 17
    //   11: aload_1
    //   12: invokeinterface close : ()V
    //   17: aload_0
    //   18: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   21: aload_0
    //   22: getfield journalFileTmp : Ljava/io/File;
    //   25: invokeinterface sink : (Ljava/io/File;)Lokio/Sink;
    //   30: invokestatic buffer : (Lokio/Sink;)Lokio/BufferedSink;
    //   33: astore_1
    //   34: aload_1
    //   35: ldc 'libcore.io.DiskLruCache'
    //   37: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   42: bipush #10
    //   44: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   49: pop
    //   50: aload_1
    //   51: ldc '1'
    //   53: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   58: bipush #10
    //   60: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   65: pop
    //   66: aload_1
    //   67: aload_0
    //   68: getfield appVersion : I
    //   71: i2l
    //   72: invokeinterface writeDecimalLong : (J)Lokio/BufferedSink;
    //   77: bipush #10
    //   79: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   84: pop
    //   85: aload_1
    //   86: aload_0
    //   87: getfield valueCount : I
    //   90: i2l
    //   91: invokeinterface writeDecimalLong : (J)Lokio/BufferedSink;
    //   96: bipush #10
    //   98: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   103: pop
    //   104: aload_1
    //   105: bipush #10
    //   107: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   112: pop
    //   113: aload_0
    //   114: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   117: invokevirtual values : ()Ljava/util/Collection;
    //   120: invokeinterface iterator : ()Ljava/util/Iterator;
    //   125: astore_2
    //   126: aload_2
    //   127: invokeinterface hasNext : ()Z
    //   132: ifeq -> 235
    //   135: aload_2
    //   136: invokeinterface next : ()Ljava/lang/Object;
    //   141: checkcast okhttp3/internal/cache/DiskLruCache$Entry
    //   144: astore_3
    //   145: aload_3
    //   146: getfield currentEditor : Lokhttp3/internal/cache/DiskLruCache$Editor;
    //   149: ifnull -> 191
    //   152: aload_1
    //   153: ldc 'DIRTY'
    //   155: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   160: bipush #32
    //   162: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   167: pop
    //   168: aload_1
    //   169: aload_3
    //   170: getfield key : Ljava/lang/String;
    //   173: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   178: pop
    //   179: aload_1
    //   180: bipush #10
    //   182: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   187: pop
    //   188: goto -> 126
    //   191: aload_1
    //   192: ldc 'CLEAN'
    //   194: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   199: bipush #32
    //   201: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   206: pop
    //   207: aload_1
    //   208: aload_3
    //   209: getfield key : Ljava/lang/String;
    //   212: invokeinterface writeUtf8 : (Ljava/lang/String;)Lokio/BufferedSink;
    //   217: pop
    //   218: aload_3
    //   219: aload_1
    //   220: invokevirtual writeLengths : (Lokio/BufferedSink;)V
    //   223: aload_1
    //   224: bipush #10
    //   226: invokeinterface writeByte : (I)Lokio/BufferedSink;
    //   231: pop
    //   232: goto -> 126
    //   235: aload_1
    //   236: ifnull -> 244
    //   239: aconst_null
    //   240: aload_1
    //   241: invokestatic $closeResource : (Ljava/lang/Throwable;Ljava/lang/AutoCloseable;)V
    //   244: aload_0
    //   245: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   248: aload_0
    //   249: getfield journalFile : Ljava/io/File;
    //   252: invokeinterface exists : (Ljava/io/File;)Z
    //   257: ifeq -> 277
    //   260: aload_0
    //   261: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   264: aload_0
    //   265: getfield journalFile : Ljava/io/File;
    //   268: aload_0
    //   269: getfield journalFileBackup : Ljava/io/File;
    //   272: invokeinterface rename : (Ljava/io/File;Ljava/io/File;)V
    //   277: aload_0
    //   278: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   281: aload_0
    //   282: getfield journalFileTmp : Ljava/io/File;
    //   285: aload_0
    //   286: getfield journalFile : Ljava/io/File;
    //   289: invokeinterface rename : (Ljava/io/File;Ljava/io/File;)V
    //   294: aload_0
    //   295: getfield fileSystem : Lokhttp3/internal/io/FileSystem;
    //   298: aload_0
    //   299: getfield journalFileBackup : Ljava/io/File;
    //   302: invokeinterface delete : (Ljava/io/File;)V
    //   307: aload_0
    //   308: aload_0
    //   309: invokespecial newJournalWriter : ()Lokio/BufferedSink;
    //   312: putfield journalWriter : Lokio/BufferedSink;
    //   315: aload_0
    //   316: iconst_0
    //   317: putfield hasJournalErrors : Z
    //   320: aload_0
    //   321: iconst_0
    //   322: putfield mostRecentRebuildFailed : Z
    //   325: aload_0
    //   326: monitorexit
    //   327: return
    //   328: astore_2
    //   329: aload_2
    //   330: athrow
    //   331: astore_3
    //   332: aload_1
    //   333: ifnull -> 341
    //   336: aload_2
    //   337: aload_1
    //   338: invokestatic $closeResource : (Ljava/lang/Throwable;Ljava/lang/AutoCloseable;)V
    //   341: aload_3
    //   342: athrow
    //   343: astore_1
    //   344: aload_0
    //   345: monitorexit
    //   346: aload_1
    //   347: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	343	finally
    //   11	17	343	finally
    //   17	34	343	finally
    //   34	126	328	finally
    //   126	188	328	finally
    //   191	232	328	finally
    //   239	244	343	finally
    //   244	277	343	finally
    //   277	325	343	finally
    //   329	331	331	finally
    //   336	341	343	finally
    //   341	343	343	finally
  }
  
  public boolean remove(String paramString) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokevirtual initialize : ()V
    //   6: aload_0
    //   7: invokespecial checkNotClosed : ()V
    //   10: aload_0
    //   11: aload_1
    //   12: invokespecial validateKey : (Ljava/lang/String;)V
    //   15: aload_0
    //   16: getfield lruEntries : Ljava/util/LinkedHashMap;
    //   19: aload_1
    //   20: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   23: checkcast okhttp3/internal/cache/DiskLruCache$Entry
    //   26: astore_1
    //   27: aload_1
    //   28: ifnonnull -> 35
    //   31: aload_0
    //   32: monitorexit
    //   33: iconst_0
    //   34: ireturn
    //   35: aload_0
    //   36: aload_1
    //   37: invokevirtual removeEntry : (Lokhttp3/internal/cache/DiskLruCache$Entry;)Z
    //   40: istore_2
    //   41: iload_2
    //   42: ifeq -> 62
    //   45: aload_0
    //   46: getfield size : J
    //   49: aload_0
    //   50: getfield maxSize : J
    //   53: lcmp
    //   54: ifgt -> 62
    //   57: aload_0
    //   58: iconst_0
    //   59: putfield mostRecentTrimFailed : Z
    //   62: aload_0
    //   63: monitorexit
    //   64: iload_2
    //   65: ireturn
    //   66: astore_1
    //   67: aload_0
    //   68: monitorexit
    //   69: aload_1
    //   70: athrow
    // Exception table:
    //   from	to	target	type
    //   2	27	66	finally
    //   35	41	66	finally
    //   45	62	66	finally
  }
  
  boolean removeEntry(Entry paramEntry) throws IOException {
    if (paramEntry.currentEditor != null)
      paramEntry.currentEditor.detach(); 
    for (byte b = 0; b < this.valueCount; b++) {
      this.fileSystem.delete(paramEntry.cleanFiles[b]);
      this.size -= paramEntry.lengths[b];
      paramEntry.lengths[b] = 0L;
    } 
    this.redundantOpCount++;
    this.journalWriter.writeUtf8("REMOVE").writeByte(32).writeUtf8(paramEntry.key).writeByte(10);
    this.lruEntries.remove(paramEntry.key);
    if (journalRebuildRequired())
      this.executor.execute(this.cleanupRunnable); 
    return true;
  }
  
  public void setMaxSize(long paramLong) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: lload_1
    //   4: putfield maxSize : J
    //   7: aload_0
    //   8: getfield initialized : Z
    //   11: ifeq -> 27
    //   14: aload_0
    //   15: getfield executor : Ljava/util/concurrent/Executor;
    //   18: aload_0
    //   19: getfield cleanupRunnable : Ljava/lang/Runnable;
    //   22: invokeinterface execute : (Ljava/lang/Runnable;)V
    //   27: aload_0
    //   28: monitorexit
    //   29: return
    //   30: astore_3
    //   31: aload_0
    //   32: monitorexit
    //   33: aload_3
    //   34: athrow
    // Exception table:
    //   from	to	target	type
    //   2	27	30	finally
  }
  
  public long size() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokevirtual initialize : ()V
    //   6: aload_0
    //   7: getfield size : J
    //   10: lstore_1
    //   11: aload_0
    //   12: monitorexit
    //   13: lload_1
    //   14: lreturn
    //   15: astore_3
    //   16: aload_0
    //   17: monitorexit
    //   18: aload_3
    //   19: athrow
    // Exception table:
    //   from	to	target	type
    //   2	11	15	finally
  }
  
  public Iterator<Snapshot> snapshots() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokevirtual initialize : ()V
    //   6: new okhttp3/internal/cache/DiskLruCache$3
    //   9: dup
    //   10: aload_0
    //   11: invokespecial <init> : (Lokhttp3/internal/cache/DiskLruCache;)V
    //   14: astore_1
    //   15: aload_0
    //   16: monitorexit
    //   17: aload_1
    //   18: areturn
    //   19: astore_1
    //   20: aload_0
    //   21: monitorexit
    //   22: aload_1
    //   23: athrow
    // Exception table:
    //   from	to	target	type
    //   2	15	19	finally
  }
  
  void trimToSize() throws IOException {
    while (this.size > this.maxSize)
      removeEntry(this.lruEntries.values().iterator().next()); 
    this.mostRecentTrimFailed = false;
  }
  
  public final class Editor {
    private boolean done;
    
    final DiskLruCache.Entry entry;
    
    final DiskLruCache this$0;
    
    final boolean[] written;
    
    Editor(DiskLruCache.Entry param1Entry) {
      boolean[] arrayOfBoolean;
      this.entry = param1Entry;
      if (param1Entry.readable) {
        DiskLruCache.this = null;
      } else {
        arrayOfBoolean = new boolean[DiskLruCache.this.valueCount];
      } 
      this.written = arrayOfBoolean;
    }
    
    public void abort() throws IOException {
      synchronized (DiskLruCache.this) {
        if (!this.done) {
          if (this.entry.currentEditor == this)
            DiskLruCache.this.completeEdit(this, false); 
          this.done = true;
          return;
        } 
        IllegalStateException illegalStateException = new IllegalStateException();
        this();
        throw illegalStateException;
      } 
    }
    
    public void abortUnlessCommitted() {
      synchronized (DiskLruCache.this) {
        if (!this.done) {
          Editor editor = this.entry.currentEditor;
          if (editor == this)
            try {
              DiskLruCache.this.completeEdit(this, false);
            } catch (IOException iOException) {} 
        } 
        return;
      } 
    }
    
    public void commit() throws IOException {
      synchronized (DiskLruCache.this) {
        if (!this.done) {
          if (this.entry.currentEditor == this)
            DiskLruCache.this.completeEdit(this, true); 
          this.done = true;
          return;
        } 
        IllegalStateException illegalStateException = new IllegalStateException();
        this();
        throw illegalStateException;
      } 
    }
    
    void detach() {
      if (this.entry.currentEditor == this) {
        byte b = 0;
        while (true) {
          if (b < DiskLruCache.this.valueCount) {
            try {
              DiskLruCache.this.fileSystem.delete(this.entry.dirtyFiles[b]);
            } catch (IOException iOException) {}
            b++;
            continue;
          } 
          this.entry.currentEditor = null;
          return;
        } 
      } 
    }
    
    public Sink newSink(int param1Int) {
      synchronized (DiskLruCache.this) {
        if (!this.done) {
          if (this.entry.currentEditor != this)
            return Okio.blackhole(); 
          if (!this.entry.readable)
            this.written[param1Int] = true; 
          File file = this.entry.dirtyFiles[param1Int];
          try {
            Sink sink = DiskLruCache.this.fileSystem.sink(file);
            FaultHidingSink faultHidingSink = new FaultHidingSink() {
                final DiskLruCache.Editor this$1;
                
                protected void onException(IOException param2IOException) {
                  synchronized (DiskLruCache.this) {
                    DiskLruCache.Editor.this.detach();
                    return;
                  } 
                }
              };
            super(this, sink);
            return (Sink)faultHidingSink;
          } catch (FileNotFoundException fileNotFoundException) {
            return Okio.blackhole();
          } 
        } 
        IllegalStateException illegalStateException = new IllegalStateException();
        this();
        throw illegalStateException;
      } 
    }
    
    public Source newSource(int param1Int) {
      synchronized (DiskLruCache.this) {
        if (!this.done) {
          if (this.entry.readable) {
            Editor editor = this.entry.currentEditor;
            if (editor == this)
              try {
                return DiskLruCache.this.fileSystem.source(this.entry.cleanFiles[param1Int]);
              } catch (FileNotFoundException fileNotFoundException) {
                return null;
              }  
          } 
          return null;
        } 
        IllegalStateException illegalStateException = new IllegalStateException();
        this();
        throw illegalStateException;
      } 
    }
  }
  
  class null extends FaultHidingSink {
    final DiskLruCache.Editor this$1;
    
    null(Sink param1Sink) {
      super(param1Sink);
    }
    
    protected void onException(IOException param1IOException) {
      synchronized (DiskLruCache.this) {
        this.this$1.detach();
        return;
      } 
    }
  }
  
  private final class Entry {
    final File[] cleanFiles;
    
    DiskLruCache.Editor currentEditor;
    
    final File[] dirtyFiles;
    
    final String key;
    
    final long[] lengths;
    
    boolean readable;
    
    long sequenceNumber;
    
    final DiskLruCache this$0;
    
    Entry(String param1String) {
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
    
    void setLengths(String[] param1ArrayOfString) throws IOException {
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
    
    DiskLruCache.Snapshot snapshot() {
      if (Thread.holdsLock(DiskLruCache.this)) {
        Source[] arrayOfSource = new Source[DiskLruCache.this.valueCount];
        long[] arrayOfLong = (long[])this.lengths.clone();
        boolean bool = false;
        byte b = 0;
        try {
          while (b < DiskLruCache.this.valueCount) {
            arrayOfSource[b] = DiskLruCache.this.fileSystem.source(this.cleanFiles[b]);
            b++;
          } 
          return new DiskLruCache.Snapshot(this.key, this.sequenceNumber, arrayOfSource, arrayOfLong);
        } catch (FileNotFoundException fileNotFoundException) {
          for (b = bool; b < DiskLruCache.this.valueCount && arrayOfSource[b] != null; b++)
            Util.closeQuietly((Closeable)arrayOfSource[b]); 
          try {
            DiskLruCache.this.removeEntry(this);
          } catch (IOException iOException) {}
          return null;
        } 
      } 
      throw new AssertionError();
    }
    
    void writeLengths(BufferedSink param1BufferedSink) throws IOException {
      for (long l : this.lengths)
        param1BufferedSink.writeByte(32).writeDecimalLong(l); 
    }
  }
  
  public final class Snapshot implements Closeable {
    private final String key;
    
    private final long[] lengths;
    
    private final long sequenceNumber;
    
    private final Source[] sources;
    
    final DiskLruCache this$0;
    
    Snapshot(String param1String, long param1Long, Source[] param1ArrayOfSource, long[] param1ArrayOflong) {
      this.key = param1String;
      this.sequenceNumber = param1Long;
      this.sources = param1ArrayOfSource;
      this.lengths = param1ArrayOflong;
    }
    
    public void close() {
      Source[] arrayOfSource = this.sources;
      int i = arrayOfSource.length;
      for (byte b = 0; b < i; b++)
        Util.closeQuietly((Closeable)arrayOfSource[b]); 
    }
    
    @Nullable
    public DiskLruCache.Editor edit() throws IOException {
      return DiskLruCache.this.edit(this.key, this.sequenceNumber);
    }
    
    public long getLength(int param1Int) {
      return this.lengths[param1Int];
    }
    
    public Source getSource(int param1Int) {
      return this.sources[param1Int];
    }
    
    public String key() {
      return this.key;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\internal\cache\DiskLruCache.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */