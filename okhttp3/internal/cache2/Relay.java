package okhttp3.internal.cache2;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

final class Relay {
  private static final long FILE_HEADER_SIZE = 32L;
  
  static final ByteString PREFIX_CLEAN = ByteString.encodeUtf8("OkHttp cache v1\n");
  
  static final ByteString PREFIX_DIRTY = ByteString.encodeUtf8("OkHttp DIRTY :(\n");
  
  private static final int SOURCE_FILE = 2;
  
  private static final int SOURCE_UPSTREAM = 1;
  
  final Buffer buffer;
  
  final long bufferMaxSize;
  
  boolean complete;
  
  RandomAccessFile file;
  
  private final ByteString metadata;
  
  int sourceCount;
  
  Source upstream;
  
  final Buffer upstreamBuffer;
  
  long upstreamPos;
  
  Thread upstreamReader;
  
  private Relay(RandomAccessFile paramRandomAccessFile, Source paramSource, long paramLong1, ByteString paramByteString, long paramLong2) {
    boolean bool;
    this.upstreamBuffer = new Buffer();
    this.buffer = new Buffer();
    this.file = paramRandomAccessFile;
    this.upstream = paramSource;
    if (paramSource == null) {
      bool = true;
    } else {
      bool = false;
    } 
    this.complete = bool;
    this.upstreamPos = paramLong1;
    this.metadata = paramByteString;
    this.bufferMaxSize = paramLong2;
  }
  
  public static Relay edit(File paramFile, Source paramSource, ByteString paramByteString, long paramLong) throws IOException {
    RandomAccessFile randomAccessFile = new RandomAccessFile(paramFile, "rw");
    Relay relay = new Relay(randomAccessFile, paramSource, 0L, paramByteString, paramLong);
    randomAccessFile.setLength(0L);
    relay.writeHeader(PREFIX_DIRTY, -1L, -1L);
    return relay;
  }
  
  public static Relay read(File paramFile) throws IOException {
    RandomAccessFile randomAccessFile = new RandomAccessFile(paramFile, "rw");
    FileOperator fileOperator = new FileOperator(randomAccessFile.getChannel());
    Buffer buffer = new Buffer();
    fileOperator.read(0L, buffer, 32L);
    ByteString byteString = PREFIX_CLEAN;
    if (buffer.readByteString(byteString.size()).equals(byteString)) {
      long l2 = buffer.readLong();
      long l1 = buffer.readLong();
      Buffer buffer1 = new Buffer();
      fileOperator.read(l2 + 32L, buffer1, l1);
      return new Relay(randomAccessFile, null, l2, buffer1.readByteString(), 0L);
    } 
    throw new IOException("unreadable cache file");
  }
  
  private void writeHeader(ByteString paramByteString, long paramLong1, long paramLong2) throws IOException {
    Buffer buffer = new Buffer();
    buffer.write(paramByteString);
    buffer.writeLong(paramLong1);
    buffer.writeLong(paramLong2);
    if (buffer.size() == 32L) {
      (new FileOperator(this.file.getChannel())).write(0L, buffer, 32L);
      return;
    } 
    throw new IllegalArgumentException();
  }
  
  private void writeMetadata(long paramLong) throws IOException {
    Buffer buffer = new Buffer();
    buffer.write(this.metadata);
    (new FileOperator(this.file.getChannel())).write(32L + paramLong, buffer, this.metadata.size());
  }
  
  void commit(long paramLong) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: lload_1
    //   2: invokespecial writeMetadata : (J)V
    //   5: aload_0
    //   6: getfield file : Ljava/io/RandomAccessFile;
    //   9: invokevirtual getChannel : ()Ljava/nio/channels/FileChannel;
    //   12: iconst_0
    //   13: invokevirtual force : (Z)V
    //   16: aload_0
    //   17: getstatic okhttp3/internal/cache2/Relay.PREFIX_CLEAN : Lokio/ByteString;
    //   20: lload_1
    //   21: aload_0
    //   22: getfield metadata : Lokio/ByteString;
    //   25: invokevirtual size : ()I
    //   28: i2l
    //   29: invokespecial writeHeader : (Lokio/ByteString;JJ)V
    //   32: aload_0
    //   33: getfield file : Ljava/io/RandomAccessFile;
    //   36: invokevirtual getChannel : ()Ljava/nio/channels/FileChannel;
    //   39: iconst_0
    //   40: invokevirtual force : (Z)V
    //   43: aload_0
    //   44: monitorenter
    //   45: aload_0
    //   46: iconst_1
    //   47: putfield complete : Z
    //   50: aload_0
    //   51: monitorexit
    //   52: aload_0
    //   53: getfield upstream : Lokio/Source;
    //   56: invokestatic closeQuietly : (Ljava/io/Closeable;)V
    //   59: aload_0
    //   60: aconst_null
    //   61: putfield upstream : Lokio/Source;
    //   64: return
    //   65: astore_3
    //   66: aload_0
    //   67: monitorexit
    //   68: aload_3
    //   69: athrow
    // Exception table:
    //   from	to	target	type
    //   45	52	65	finally
    //   66	68	65	finally
  }
  
  boolean isClosed() {
    boolean bool;
    if (this.file == null) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public ByteString metadata() {
    return this.metadata;
  }
  
  public Source newSource() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield file : Ljava/io/RandomAccessFile;
    //   6: ifnonnull -> 13
    //   9: aload_0
    //   10: monitorexit
    //   11: aconst_null
    //   12: areturn
    //   13: aload_0
    //   14: aload_0
    //   15: getfield sourceCount : I
    //   18: iconst_1
    //   19: iadd
    //   20: putfield sourceCount : I
    //   23: aload_0
    //   24: monitorexit
    //   25: new okhttp3/internal/cache2/Relay$RelaySource
    //   28: dup
    //   29: aload_0
    //   30: invokespecial <init> : (Lokhttp3/internal/cache2/Relay;)V
    //   33: areturn
    //   34: astore_1
    //   35: aload_0
    //   36: monitorexit
    //   37: aload_1
    //   38: athrow
    // Exception table:
    //   from	to	target	type
    //   2	11	34	finally
    //   13	25	34	finally
    //   35	37	34	finally
  }
  
  class RelaySource implements Source {
    private FileOperator fileOperator = new FileOperator(Relay.this.file.getChannel());
    
    private long sourcePos;
    
    final Relay this$0;
    
    private final Timeout timeout = new Timeout();
    
    public void close() throws IOException {
      if (this.fileOperator == null)
        return; 
      null = null;
      this.fileOperator = null;
      synchronized (Relay.this) {
        Relay relay = Relay.this;
        relay.sourceCount--;
        if (Relay.this.sourceCount == 0) {
          null = Relay.this.file;
          Relay.this.file = null;
        } 
        if (null != null)
          Util.closeQuietly(null); 
        return;
      } 
    }
    
    public long read(Buffer param1Buffer, long param1Long) throws IOException {
      // Byte code:
      //   0: aload_0
      //   1: getfield fileOperator : Lokhttp3/internal/cache2/FileOperator;
      //   4: ifnull -> 543
      //   7: aload_0
      //   8: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   11: astore #11
      //   13: aload #11
      //   15: monitorenter
      //   16: aload_0
      //   17: getfield sourcePos : J
      //   20: lstore #7
      //   22: aload_0
      //   23: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   26: getfield upstreamPos : J
      //   29: lstore #5
      //   31: lload #7
      //   33: lload #5
      //   35: lcmp
      //   36: ifne -> 99
      //   39: aload_0
      //   40: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   43: getfield complete : Z
      //   46: ifeq -> 56
      //   49: aload #11
      //   51: monitorexit
      //   52: ldc2_w -1
      //   55: lreturn
      //   56: aload_0
      //   57: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   60: getfield upstreamReader : Ljava/lang/Thread;
      //   63: ifnull -> 80
      //   66: aload_0
      //   67: getfield timeout : Lokio/Timeout;
      //   70: aload_0
      //   71: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   74: invokevirtual waitUntilNotified : (Ljava/lang/Object;)V
      //   77: goto -> 16
      //   80: aload_0
      //   81: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   84: invokestatic currentThread : ()Ljava/lang/Thread;
      //   87: putfield upstreamReader : Ljava/lang/Thread;
      //   90: iconst_1
      //   91: istore #4
      //   93: aload #11
      //   95: monitorexit
      //   96: goto -> 134
      //   99: lload #5
      //   101: aload_0
      //   102: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   105: getfield buffer : Lokio/Buffer;
      //   108: invokevirtual size : ()J
      //   111: lsub
      //   112: lstore #7
      //   114: aload_0
      //   115: getfield sourcePos : J
      //   118: lstore #9
      //   120: lload #9
      //   122: lload #7
      //   124: lcmp
      //   125: ifge -> 492
      //   128: aload #11
      //   130: monitorexit
      //   131: iconst_2
      //   132: istore #4
      //   134: iload #4
      //   136: iconst_2
      //   137: if_icmpne -> 181
      //   140: lload_2
      //   141: lload #5
      //   143: aload_0
      //   144: getfield sourcePos : J
      //   147: lsub
      //   148: invokestatic min : (JJ)J
      //   151: lstore_2
      //   152: aload_0
      //   153: getfield fileOperator : Lokhttp3/internal/cache2/FileOperator;
      //   156: aload_0
      //   157: getfield sourcePos : J
      //   160: ldc2_w 32
      //   163: ladd
      //   164: aload_1
      //   165: lload_2
      //   166: invokevirtual read : (JLokio/Buffer;J)V
      //   169: aload_0
      //   170: aload_0
      //   171: getfield sourcePos : J
      //   174: lload_2
      //   175: ladd
      //   176: putfield sourcePos : J
      //   179: lload_2
      //   180: lreturn
      //   181: aload_0
      //   182: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   185: getfield upstream : Lokio/Source;
      //   188: aload_0
      //   189: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   192: getfield upstreamBuffer : Lokio/Buffer;
      //   195: aload_0
      //   196: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   199: getfield bufferMaxSize : J
      //   202: invokeinterface read : (Lokio/Buffer;J)J
      //   207: lstore #7
      //   209: lload #7
      //   211: ldc2_w -1
      //   214: lcmp
      //   215: ifne -> 262
      //   218: aload_0
      //   219: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   222: lload #5
      //   224: invokevirtual commit : (J)V
      //   227: aload_0
      //   228: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   231: astore_1
      //   232: aload_1
      //   233: monitorenter
      //   234: aload_0
      //   235: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   238: aconst_null
      //   239: putfield upstreamReader : Ljava/lang/Thread;
      //   242: aload_0
      //   243: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   246: invokevirtual notifyAll : ()V
      //   249: aload_1
      //   250: monitorexit
      //   251: ldc2_w -1
      //   254: lreturn
      //   255: astore #11
      //   257: aload_1
      //   258: monitorexit
      //   259: aload #11
      //   261: athrow
      //   262: lload #7
      //   264: lload_2
      //   265: invokestatic min : (JJ)J
      //   268: lstore_2
      //   269: aload_0
      //   270: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   273: getfield upstreamBuffer : Lokio/Buffer;
      //   276: aload_1
      //   277: lconst_0
      //   278: lload_2
      //   279: invokevirtual copyTo : (Lokio/Buffer;JJ)Lokio/Buffer;
      //   282: pop
      //   283: aload_0
      //   284: aload_0
      //   285: getfield sourcePos : J
      //   288: lload_2
      //   289: ladd
      //   290: putfield sourcePos : J
      //   293: aload_0
      //   294: getfield fileOperator : Lokhttp3/internal/cache2/FileOperator;
      //   297: lload #5
      //   299: ldc2_w 32
      //   302: ladd
      //   303: aload_0
      //   304: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   307: getfield upstreamBuffer : Lokio/Buffer;
      //   310: invokevirtual clone : ()Lokio/Buffer;
      //   313: lload #7
      //   315: invokevirtual write : (JLokio/Buffer;J)V
      //   318: aload_0
      //   319: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   322: astore_1
      //   323: aload_1
      //   324: monitorenter
      //   325: aload_0
      //   326: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   329: getfield buffer : Lokio/Buffer;
      //   332: aload_0
      //   333: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   336: getfield upstreamBuffer : Lokio/Buffer;
      //   339: lload #7
      //   341: invokevirtual write : (Lokio/Buffer;J)V
      //   344: aload_0
      //   345: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   348: getfield buffer : Lokio/Buffer;
      //   351: invokevirtual size : ()J
      //   354: aload_0
      //   355: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   358: getfield bufferMaxSize : J
      //   361: lcmp
      //   362: ifle -> 393
      //   365: aload_0
      //   366: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   369: getfield buffer : Lokio/Buffer;
      //   372: aload_0
      //   373: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   376: getfield buffer : Lokio/Buffer;
      //   379: invokevirtual size : ()J
      //   382: aload_0
      //   383: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   386: getfield bufferMaxSize : J
      //   389: lsub
      //   390: invokevirtual skip : (J)V
      //   393: aload_0
      //   394: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   397: astore #11
      //   399: aload #11
      //   401: aload #11
      //   403: getfield upstreamPos : J
      //   406: lload #7
      //   408: ladd
      //   409: putfield upstreamPos : J
      //   412: aload_1
      //   413: monitorexit
      //   414: aload_0
      //   415: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   418: astore #11
      //   420: aload #11
      //   422: monitorenter
      //   423: aload_0
      //   424: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   427: aconst_null
      //   428: putfield upstreamReader : Ljava/lang/Thread;
      //   431: aload_0
      //   432: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   435: invokevirtual notifyAll : ()V
      //   438: aload #11
      //   440: monitorexit
      //   441: lload_2
      //   442: lreturn
      //   443: astore_1
      //   444: aload #11
      //   446: monitorexit
      //   447: aload_1
      //   448: athrow
      //   449: astore #11
      //   451: aload_1
      //   452: monitorexit
      //   453: aload #11
      //   455: athrow
      //   456: astore #11
      //   458: aload_0
      //   459: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   462: astore_1
      //   463: aload_1
      //   464: monitorenter
      //   465: aload_0
      //   466: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   469: aconst_null
      //   470: putfield upstreamReader : Ljava/lang/Thread;
      //   473: aload_0
      //   474: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   477: invokevirtual notifyAll : ()V
      //   480: aload_1
      //   481: monitorexit
      //   482: aload #11
      //   484: athrow
      //   485: astore #11
      //   487: aload_1
      //   488: monitorexit
      //   489: aload #11
      //   491: athrow
      //   492: lload_2
      //   493: lload #5
      //   495: lload #9
      //   497: lsub
      //   498: invokestatic min : (JJ)J
      //   501: lstore_2
      //   502: aload_0
      //   503: getfield this$0 : Lokhttp3/internal/cache2/Relay;
      //   506: getfield buffer : Lokio/Buffer;
      //   509: aload_1
      //   510: aload_0
      //   511: getfield sourcePos : J
      //   514: lload #7
      //   516: lsub
      //   517: lload_2
      //   518: invokevirtual copyTo : (Lokio/Buffer;JJ)Lokio/Buffer;
      //   521: pop
      //   522: aload_0
      //   523: aload_0
      //   524: getfield sourcePos : J
      //   527: lload_2
      //   528: ladd
      //   529: putfield sourcePos : J
      //   532: aload #11
      //   534: monitorexit
      //   535: lload_2
      //   536: lreturn
      //   537: astore_1
      //   538: aload #11
      //   540: monitorexit
      //   541: aload_1
      //   542: athrow
      //   543: new java/lang/IllegalStateException
      //   546: dup
      //   547: ldc 'closed'
      //   549: invokespecial <init> : (Ljava/lang/String;)V
      //   552: athrow
      // Exception table:
      //   from	to	target	type
      //   16	31	537	finally
      //   39	52	537	finally
      //   56	77	537	finally
      //   80	90	537	finally
      //   93	96	537	finally
      //   99	120	537	finally
      //   128	131	537	finally
      //   181	209	456	finally
      //   218	227	456	finally
      //   234	251	255	finally
      //   257	259	255	finally
      //   262	325	456	finally
      //   325	393	449	finally
      //   393	414	449	finally
      //   423	441	443	finally
      //   444	447	443	finally
      //   451	453	449	finally
      //   453	456	456	finally
      //   465	482	485	finally
      //   487	489	485	finally
      //   492	535	537	finally
      //   538	541	537	finally
    }
    
    public Timeout timeout() {
      return this.timeout;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\internal\cache2\Relay.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */