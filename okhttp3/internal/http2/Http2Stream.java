package okhttp3.internal.http2;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;

public final class Http2Stream {
  static final boolean $assertionsDisabled = false;
  
  long bytesLeftInWriteWindow;
  
  final Http2Connection connection;
  
  @Nullable
  ErrorCode errorCode;
  
  @Nullable
  IOException errorException;
  
  private boolean hasResponseHeaders;
  
  private final Deque<Headers> headersQueue;
  
  final int id;
  
  final StreamTimeout readTimeout;
  
  final FramingSink sink;
  
  private final FramingSource source;
  
  long unacknowledgedBytesRead = 0L;
  
  final StreamTimeout writeTimeout;
  
  Http2Stream(int paramInt, Http2Connection paramHttp2Connection, boolean paramBoolean1, boolean paramBoolean2, @Nullable Headers paramHeaders) {
    ArrayDeque<Headers> arrayDeque = new ArrayDeque();
    this.headersQueue = arrayDeque;
    this.readTimeout = new StreamTimeout();
    this.writeTimeout = new StreamTimeout();
    Objects.requireNonNull(paramHttp2Connection, "connection == null");
    this.id = paramInt;
    this.connection = paramHttp2Connection;
    this.bytesLeftInWriteWindow = paramHttp2Connection.peerSettings.getInitialWindowSize();
    FramingSource framingSource = new FramingSource(paramHttp2Connection.okHttpSettings.getInitialWindowSize());
    this.source = framingSource;
    FramingSink framingSink = new FramingSink();
    this.sink = framingSink;
    framingSource.finished = paramBoolean2;
    framingSink.finished = paramBoolean1;
    if (paramHeaders != null)
      arrayDeque.add(paramHeaders); 
    if (!isLocallyInitiated() || paramHeaders == null) {
      if (isLocallyInitiated() || paramHeaders != null)
        return; 
      throw new IllegalStateException("remotely-initiated streams should have headers");
    } 
    throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
  }
  
  private boolean closeInternal(ErrorCode paramErrorCode, @Nullable IOException paramIOException) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield errorCode : Lokhttp3/internal/http2/ErrorCode;
    //   6: ifnull -> 13
    //   9: aload_0
    //   10: monitorexit
    //   11: iconst_0
    //   12: ireturn
    //   13: aload_0
    //   14: getfield source : Lokhttp3/internal/http2/Http2Stream$FramingSource;
    //   17: getfield finished : Z
    //   20: ifeq -> 37
    //   23: aload_0
    //   24: getfield sink : Lokhttp3/internal/http2/Http2Stream$FramingSink;
    //   27: getfield finished : Z
    //   30: ifeq -> 37
    //   33: aload_0
    //   34: monitorexit
    //   35: iconst_0
    //   36: ireturn
    //   37: aload_0
    //   38: aload_1
    //   39: putfield errorCode : Lokhttp3/internal/http2/ErrorCode;
    //   42: aload_0
    //   43: aload_2
    //   44: putfield errorException : Ljava/io/IOException;
    //   47: aload_0
    //   48: invokevirtual notifyAll : ()V
    //   51: aload_0
    //   52: monitorexit
    //   53: aload_0
    //   54: getfield connection : Lokhttp3/internal/http2/Http2Connection;
    //   57: aload_0
    //   58: getfield id : I
    //   61: invokevirtual removeStream : (I)Lokhttp3/internal/http2/Http2Stream;
    //   64: pop
    //   65: iconst_1
    //   66: ireturn
    //   67: astore_1
    //   68: aload_0
    //   69: monitorexit
    //   70: aload_1
    //   71: athrow
    // Exception table:
    //   from	to	target	type
    //   2	11	67	finally
    //   13	35	67	finally
    //   37	53	67	finally
    //   68	70	67	finally
  }
  
  void addBytesToWriteWindow(long paramLong) {
    this.bytesLeftInWriteWindow += paramLong;
    if (paramLong > 0L)
      notifyAll(); 
  }
  
  void cancelStreamIfNecessary() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield source : Lokhttp3/internal/http2/Http2Stream$FramingSource;
    //   6: getfield finished : Z
    //   9: ifne -> 47
    //   12: aload_0
    //   13: getfield source : Lokhttp3/internal/http2/Http2Stream$FramingSource;
    //   16: getfield closed : Z
    //   19: ifeq -> 47
    //   22: aload_0
    //   23: getfield sink : Lokhttp3/internal/http2/Http2Stream$FramingSink;
    //   26: getfield finished : Z
    //   29: ifne -> 42
    //   32: aload_0
    //   33: getfield sink : Lokhttp3/internal/http2/Http2Stream$FramingSink;
    //   36: getfield closed : Z
    //   39: ifeq -> 47
    //   42: iconst_1
    //   43: istore_1
    //   44: goto -> 49
    //   47: iconst_0
    //   48: istore_1
    //   49: aload_0
    //   50: invokevirtual isOpen : ()Z
    //   53: istore_2
    //   54: aload_0
    //   55: monitorexit
    //   56: iload_1
    //   57: ifeq -> 71
    //   60: aload_0
    //   61: getstatic okhttp3/internal/http2/ErrorCode.CANCEL : Lokhttp3/internal/http2/ErrorCode;
    //   64: aconst_null
    //   65: invokevirtual close : (Lokhttp3/internal/http2/ErrorCode;Ljava/io/IOException;)V
    //   68: goto -> 87
    //   71: iload_2
    //   72: ifne -> 87
    //   75: aload_0
    //   76: getfield connection : Lokhttp3/internal/http2/Http2Connection;
    //   79: aload_0
    //   80: getfield id : I
    //   83: invokevirtual removeStream : (I)Lokhttp3/internal/http2/Http2Stream;
    //   86: pop
    //   87: return
    //   88: astore_3
    //   89: aload_0
    //   90: monitorexit
    //   91: aload_3
    //   92: athrow
    // Exception table:
    //   from	to	target	type
    //   2	42	88	finally
    //   49	56	88	finally
    //   89	91	88	finally
  }
  
  void checkOutNotClosed() throws IOException {
    if (!this.sink.closed) {
      if (!this.sink.finished) {
        if (this.errorCode != null) {
          IOException iOException = this.errorException;
          if (iOException == null)
            iOException = new StreamResetException(this.errorCode); 
          throw iOException;
        } 
        return;
      } 
      throw new IOException("stream finished");
    } 
    throw new IOException("stream closed");
  }
  
  public void close(ErrorCode paramErrorCode, @Nullable IOException paramIOException) throws IOException {
    if (!closeInternal(paramErrorCode, paramIOException))
      return; 
    this.connection.writeSynReset(this.id, paramErrorCode);
  }
  
  public void closeLater(ErrorCode paramErrorCode) {
    if (!closeInternal(paramErrorCode, null))
      return; 
    this.connection.writeSynResetLater(this.id, paramErrorCode);
  }
  
  public void enqueueTrailers(Headers paramHeaders) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield sink : Lokhttp3/internal/http2/Http2Stream$FramingSink;
    //   6: getfield finished : Z
    //   9: ifne -> 43
    //   12: aload_1
    //   13: invokevirtual size : ()I
    //   16: ifeq -> 31
    //   19: aload_0
    //   20: getfield sink : Lokhttp3/internal/http2/Http2Stream$FramingSink;
    //   23: aload_1
    //   24: invokestatic access$302 : (Lokhttp3/internal/http2/Http2Stream$FramingSink;Lokhttp3/Headers;)Lokhttp3/Headers;
    //   27: pop
    //   28: aload_0
    //   29: monitorexit
    //   30: return
    //   31: new java/lang/IllegalArgumentException
    //   34: astore_1
    //   35: aload_1
    //   36: ldc 'trailers.size() == 0'
    //   38: invokespecial <init> : (Ljava/lang/String;)V
    //   41: aload_1
    //   42: athrow
    //   43: new java/lang/IllegalStateException
    //   46: astore_1
    //   47: aload_1
    //   48: ldc 'already finished'
    //   50: invokespecial <init> : (Ljava/lang/String;)V
    //   53: aload_1
    //   54: athrow
    //   55: astore_1
    //   56: aload_0
    //   57: monitorexit
    //   58: aload_1
    //   59: athrow
    // Exception table:
    //   from	to	target	type
    //   2	30	55	finally
    //   31	43	55	finally
    //   43	55	55	finally
    //   56	58	55	finally
  }
  
  public Http2Connection getConnection() {
    return this.connection;
  }
  
  public ErrorCode getErrorCode() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield errorCode : Lokhttp3/internal/http2/ErrorCode;
    //   6: astore_1
    //   7: aload_0
    //   8: monitorexit
    //   9: aload_1
    //   10: areturn
    //   11: astore_1
    //   12: aload_0
    //   13: monitorexit
    //   14: aload_1
    //   15: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	11	finally
  }
  
  public int getId() {
    return this.id;
  }
  
  public Sink getSink() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield hasResponseHeaders : Z
    //   6: ifne -> 31
    //   9: aload_0
    //   10: invokevirtual isLocallyInitiated : ()Z
    //   13: ifeq -> 19
    //   16: goto -> 31
    //   19: new java/lang/IllegalStateException
    //   22: astore_1
    //   23: aload_1
    //   24: ldc 'reply before requesting the sink'
    //   26: invokespecial <init> : (Ljava/lang/String;)V
    //   29: aload_1
    //   30: athrow
    //   31: aload_0
    //   32: monitorexit
    //   33: aload_0
    //   34: getfield sink : Lokhttp3/internal/http2/Http2Stream$FramingSink;
    //   37: areturn
    //   38: astore_1
    //   39: aload_0
    //   40: monitorexit
    //   41: aload_1
    //   42: athrow
    // Exception table:
    //   from	to	target	type
    //   2	16	38	finally
    //   19	31	38	finally
    //   31	33	38	finally
    //   39	41	38	finally
  }
  
  public Source getSource() {
    return this.source;
  }
  
  public boolean isLocallyInitiated() {
    boolean bool;
    int i = this.id;
    boolean bool1 = true;
    if ((i & 0x1) == 1) {
      bool = true;
    } else {
      bool = false;
    } 
    if (this.connection.client == bool) {
      bool = bool1;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isOpen() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield errorCode : Lokhttp3/internal/http2/ErrorCode;
    //   6: astore_2
    //   7: aload_2
    //   8: ifnull -> 15
    //   11: aload_0
    //   12: monitorexit
    //   13: iconst_0
    //   14: ireturn
    //   15: aload_0
    //   16: getfield source : Lokhttp3/internal/http2/Http2Stream$FramingSource;
    //   19: getfield finished : Z
    //   22: ifne -> 35
    //   25: aload_0
    //   26: getfield source : Lokhttp3/internal/http2/Http2Stream$FramingSource;
    //   29: getfield closed : Z
    //   32: ifeq -> 68
    //   35: aload_0
    //   36: getfield sink : Lokhttp3/internal/http2/Http2Stream$FramingSink;
    //   39: getfield finished : Z
    //   42: ifne -> 55
    //   45: aload_0
    //   46: getfield sink : Lokhttp3/internal/http2/Http2Stream$FramingSink;
    //   49: getfield closed : Z
    //   52: ifeq -> 68
    //   55: aload_0
    //   56: getfield hasResponseHeaders : Z
    //   59: istore_1
    //   60: iload_1
    //   61: ifeq -> 68
    //   64: aload_0
    //   65: monitorexit
    //   66: iconst_0
    //   67: ireturn
    //   68: aload_0
    //   69: monitorexit
    //   70: iconst_1
    //   71: ireturn
    //   72: astore_2
    //   73: aload_0
    //   74: monitorexit
    //   75: aload_2
    //   76: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	72	finally
    //   15	35	72	finally
    //   35	55	72	finally
    //   55	60	72	finally
  }
  
  public Timeout readTimeout() {
    return (Timeout)this.readTimeout;
  }
  
  void receiveData(BufferedSource paramBufferedSource, int paramInt) throws IOException {
    this.source.receive(paramBufferedSource, paramInt);
  }
  
  void receiveHeaders(Headers paramHeaders, boolean paramBoolean) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield hasResponseHeaders : Z
    //   6: ifeq -> 28
    //   9: iload_2
    //   10: ifne -> 16
    //   13: goto -> 28
    //   16: aload_0
    //   17: getfield source : Lokhttp3/internal/http2/Http2Stream$FramingSource;
    //   20: aload_1
    //   21: invokestatic access$202 : (Lokhttp3/internal/http2/Http2Stream$FramingSource;Lokhttp3/Headers;)Lokhttp3/Headers;
    //   24: pop
    //   25: goto -> 44
    //   28: aload_0
    //   29: iconst_1
    //   30: putfield hasResponseHeaders : Z
    //   33: aload_0
    //   34: getfield headersQueue : Ljava/util/Deque;
    //   37: aload_1
    //   38: invokeinterface add : (Ljava/lang/Object;)Z
    //   43: pop
    //   44: iload_2
    //   45: ifeq -> 56
    //   48: aload_0
    //   49: getfield source : Lokhttp3/internal/http2/Http2Stream$FramingSource;
    //   52: iconst_1
    //   53: putfield finished : Z
    //   56: aload_0
    //   57: invokevirtual isOpen : ()Z
    //   60: istore_2
    //   61: aload_0
    //   62: invokevirtual notifyAll : ()V
    //   65: aload_0
    //   66: monitorexit
    //   67: iload_2
    //   68: ifne -> 83
    //   71: aload_0
    //   72: getfield connection : Lokhttp3/internal/http2/Http2Connection;
    //   75: aload_0
    //   76: getfield id : I
    //   79: invokevirtual removeStream : (I)Lokhttp3/internal/http2/Http2Stream;
    //   82: pop
    //   83: return
    //   84: astore_1
    //   85: aload_0
    //   86: monitorexit
    //   87: aload_1
    //   88: athrow
    // Exception table:
    //   from	to	target	type
    //   2	9	84	finally
    //   16	25	84	finally
    //   28	44	84	finally
    //   48	56	84	finally
    //   56	67	84	finally
    //   85	87	84	finally
  }
  
  void receiveRstStream(ErrorCode paramErrorCode) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield errorCode : Lokhttp3/internal/http2/ErrorCode;
    //   6: ifnonnull -> 18
    //   9: aload_0
    //   10: aload_1
    //   11: putfield errorCode : Lokhttp3/internal/http2/ErrorCode;
    //   14: aload_0
    //   15: invokevirtual notifyAll : ()V
    //   18: aload_0
    //   19: monitorexit
    //   20: return
    //   21: astore_1
    //   22: aload_0
    //   23: monitorexit
    //   24: aload_1
    //   25: athrow
    // Exception table:
    //   from	to	target	type
    //   2	18	21	finally
  }
  
  public Headers takeHeaders() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield readTimeout : Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
    //   6: invokevirtual enter : ()V
    //   9: aload_0
    //   10: getfield headersQueue : Ljava/util/Deque;
    //   13: invokeinterface isEmpty : ()Z
    //   18: ifeq -> 35
    //   21: aload_0
    //   22: getfield errorCode : Lokhttp3/internal/http2/ErrorCode;
    //   25: ifnonnull -> 35
    //   28: aload_0
    //   29: invokevirtual waitForIo : ()V
    //   32: goto -> 9
    //   35: aload_0
    //   36: getfield readTimeout : Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
    //   39: invokevirtual exitAndThrowIfTimedOut : ()V
    //   42: aload_0
    //   43: getfield headersQueue : Ljava/util/Deque;
    //   46: invokeinterface isEmpty : ()Z
    //   51: ifne -> 71
    //   54: aload_0
    //   55: getfield headersQueue : Ljava/util/Deque;
    //   58: invokeinterface removeFirst : ()Ljava/lang/Object;
    //   63: checkcast okhttp3/Headers
    //   66: astore_1
    //   67: aload_0
    //   68: monitorexit
    //   69: aload_1
    //   70: areturn
    //   71: aload_0
    //   72: getfield errorException : Ljava/io/IOException;
    //   75: astore_1
    //   76: aload_1
    //   77: ifnull -> 83
    //   80: goto -> 95
    //   83: new okhttp3/internal/http2/StreamResetException
    //   86: dup
    //   87: aload_0
    //   88: getfield errorCode : Lokhttp3/internal/http2/ErrorCode;
    //   91: invokespecial <init> : (Lokhttp3/internal/http2/ErrorCode;)V
    //   94: astore_1
    //   95: aload_1
    //   96: athrow
    //   97: astore_1
    //   98: aload_0
    //   99: getfield readTimeout : Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
    //   102: invokevirtual exitAndThrowIfTimedOut : ()V
    //   105: aload_1
    //   106: athrow
    //   107: astore_1
    //   108: aload_0
    //   109: monitorexit
    //   110: aload_1
    //   111: athrow
    // Exception table:
    //   from	to	target	type
    //   2	9	107	finally
    //   9	32	97	finally
    //   35	67	107	finally
    //   71	76	107	finally
    //   83	95	107	finally
    //   95	97	107	finally
    //   98	107	107	finally
  }
  
  public Headers trailers() throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield errorCode : Lokhttp3/internal/http2/ErrorCode;
    //   6: ifnull -> 35
    //   9: aload_0
    //   10: getfield errorException : Ljava/io/IOException;
    //   13: astore_1
    //   14: aload_1
    //   15: ifnull -> 21
    //   18: goto -> 33
    //   21: new okhttp3/internal/http2/StreamResetException
    //   24: dup
    //   25: aload_0
    //   26: getfield errorCode : Lokhttp3/internal/http2/ErrorCode;
    //   29: invokespecial <init> : (Lokhttp3/internal/http2/ErrorCode;)V
    //   32: astore_1
    //   33: aload_1
    //   34: athrow
    //   35: aload_0
    //   36: getfield source : Lokhttp3/internal/http2/Http2Stream$FramingSource;
    //   39: getfield finished : Z
    //   42: ifeq -> 100
    //   45: aload_0
    //   46: getfield source : Lokhttp3/internal/http2/Http2Stream$FramingSource;
    //   49: invokestatic access$000 : (Lokhttp3/internal/http2/Http2Stream$FramingSource;)Lokio/Buffer;
    //   52: invokevirtual exhausted : ()Z
    //   55: ifeq -> 100
    //   58: aload_0
    //   59: getfield source : Lokhttp3/internal/http2/Http2Stream$FramingSource;
    //   62: invokestatic access$100 : (Lokhttp3/internal/http2/Http2Stream$FramingSource;)Lokio/Buffer;
    //   65: invokevirtual exhausted : ()Z
    //   68: ifeq -> 100
    //   71: aload_0
    //   72: getfield source : Lokhttp3/internal/http2/Http2Stream$FramingSource;
    //   75: invokestatic access$200 : (Lokhttp3/internal/http2/Http2Stream$FramingSource;)Lokhttp3/Headers;
    //   78: ifnull -> 92
    //   81: aload_0
    //   82: getfield source : Lokhttp3/internal/http2/Http2Stream$FramingSource;
    //   85: invokestatic access$200 : (Lokhttp3/internal/http2/Http2Stream$FramingSource;)Lokhttp3/Headers;
    //   88: astore_1
    //   89: goto -> 96
    //   92: getstatic okhttp3/internal/Util.EMPTY_HEADERS : Lokhttp3/Headers;
    //   95: astore_1
    //   96: aload_0
    //   97: monitorexit
    //   98: aload_1
    //   99: areturn
    //   100: new java/lang/IllegalStateException
    //   103: astore_1
    //   104: aload_1
    //   105: ldc_w 'too early; can't read the trailers yet'
    //   108: invokespecial <init> : (Ljava/lang/String;)V
    //   111: aload_1
    //   112: athrow
    //   113: astore_1
    //   114: aload_0
    //   115: monitorexit
    //   116: aload_1
    //   117: athrow
    // Exception table:
    //   from	to	target	type
    //   2	14	113	finally
    //   21	33	113	finally
    //   33	35	113	finally
    //   35	89	113	finally
    //   92	96	113	finally
    //   100	113	113	finally
  }
  
  void waitForIo() throws InterruptedIOException {
    try {
      wait();
      return;
    } catch (InterruptedException interruptedException) {
      Thread.currentThread().interrupt();
      throw new InterruptedIOException();
    } 
  }
  
  public void writeHeaders(List<Header> paramList, boolean paramBoolean1, boolean paramBoolean2) throws IOException {
    // Byte code:
    //   0: aload_1
    //   1: ldc_w 'headers == null'
    //   4: invokestatic requireNonNull : (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    //   7: pop
    //   8: aload_0
    //   9: monitorenter
    //   10: aload_0
    //   11: iconst_1
    //   12: putfield hasResponseHeaders : Z
    //   15: iload_2
    //   16: ifeq -> 27
    //   19: aload_0
    //   20: getfield sink : Lokhttp3/internal/http2/Http2Stream$FramingSink;
    //   23: iconst_1
    //   24: putfield finished : Z
    //   27: aload_0
    //   28: monitorexit
    //   29: iload_3
    //   30: istore #4
    //   32: iload_3
    //   33: ifne -> 79
    //   36: aload_0
    //   37: getfield connection : Lokhttp3/internal/http2/Http2Connection;
    //   40: astore #5
    //   42: aload #5
    //   44: monitorenter
    //   45: aload_0
    //   46: getfield connection : Lokhttp3/internal/http2/Http2Connection;
    //   49: getfield bytesLeftInWriteWindow : J
    //   52: lconst_0
    //   53: lcmp
    //   54: ifne -> 62
    //   57: iconst_1
    //   58: istore_3
    //   59: goto -> 64
    //   62: iconst_0
    //   63: istore_3
    //   64: aload #5
    //   66: monitorexit
    //   67: iload_3
    //   68: istore #4
    //   70: goto -> 79
    //   73: astore_1
    //   74: aload #5
    //   76: monitorexit
    //   77: aload_1
    //   78: athrow
    //   79: aload_0
    //   80: getfield connection : Lokhttp3/internal/http2/Http2Connection;
    //   83: aload_0
    //   84: getfield id : I
    //   87: iload_2
    //   88: aload_1
    //   89: invokevirtual writeHeaders : (IZLjava/util/List;)V
    //   92: iload #4
    //   94: ifeq -> 104
    //   97: aload_0
    //   98: getfield connection : Lokhttp3/internal/http2/Http2Connection;
    //   101: invokevirtual flush : ()V
    //   104: return
    //   105: astore_1
    //   106: aload_0
    //   107: monitorexit
    //   108: aload_1
    //   109: athrow
    // Exception table:
    //   from	to	target	type
    //   10	15	105	finally
    //   19	27	105	finally
    //   27	29	105	finally
    //   45	57	73	finally
    //   64	67	73	finally
    //   74	77	73	finally
    //   106	108	105	finally
  }
  
  public Timeout writeTimeout() {
    return (Timeout)this.writeTimeout;
  }
  
  final class FramingSink implements Sink {
    static final boolean $assertionsDisabled = false;
    
    private static final long EMIT_BUFFER_SIZE = 16384L;
    
    boolean closed;
    
    boolean finished;
    
    private final Buffer sendBuffer = new Buffer();
    
    final Http2Stream this$0;
    
    private Headers trailers;
    
    private void emitFrame(boolean param1Boolean) throws IOException {
      // Byte code:
      //   0: aload_0
      //   1: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   4: astore #4
      //   6: aload #4
      //   8: monitorenter
      //   9: aload_0
      //   10: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   13: getfield writeTimeout : Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
      //   16: invokevirtual enter : ()V
      //   19: aload_0
      //   20: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   23: getfield bytesLeftInWriteWindow : J
      //   26: lconst_0
      //   27: lcmp
      //   28: ifgt -> 65
      //   31: aload_0
      //   32: getfield finished : Z
      //   35: ifne -> 65
      //   38: aload_0
      //   39: getfield closed : Z
      //   42: ifne -> 65
      //   45: aload_0
      //   46: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   49: getfield errorCode : Lokhttp3/internal/http2/ErrorCode;
      //   52: ifnonnull -> 65
      //   55: aload_0
      //   56: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   59: invokevirtual waitForIo : ()V
      //   62: goto -> 19
      //   65: aload_0
      //   66: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   69: getfield writeTimeout : Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
      //   72: invokevirtual exitAndThrowIfTimedOut : ()V
      //   75: aload_0
      //   76: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   79: invokevirtual checkOutNotClosed : ()V
      //   82: aload_0
      //   83: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   86: getfield bytesLeftInWriteWindow : J
      //   89: aload_0
      //   90: getfield sendBuffer : Lokio/Buffer;
      //   93: invokevirtual size : ()J
      //   96: invokestatic min : (JJ)J
      //   99: lstore_2
      //   100: aload_0
      //   101: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   104: astore #5
      //   106: aload #5
      //   108: aload #5
      //   110: getfield bytesLeftInWriteWindow : J
      //   113: lload_2
      //   114: lsub
      //   115: putfield bytesLeftInWriteWindow : J
      //   118: aload #4
      //   120: monitorexit
      //   121: aload_0
      //   122: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   125: getfield writeTimeout : Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
      //   128: invokevirtual enter : ()V
      //   131: iload_1
      //   132: ifeq -> 157
      //   135: lload_2
      //   136: aload_0
      //   137: getfield sendBuffer : Lokio/Buffer;
      //   140: invokevirtual size : ()J
      //   143: lcmp
      //   144: ifne -> 157
      //   147: iconst_1
      //   148: istore_1
      //   149: goto -> 159
      //   152: astore #4
      //   154: goto -> 193
      //   157: iconst_0
      //   158: istore_1
      //   159: aload_0
      //   160: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   163: getfield connection : Lokhttp3/internal/http2/Http2Connection;
      //   166: aload_0
      //   167: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   170: getfield id : I
      //   173: iload_1
      //   174: aload_0
      //   175: getfield sendBuffer : Lokio/Buffer;
      //   178: lload_2
      //   179: invokevirtual writeData : (IZLokio/Buffer;J)V
      //   182: aload_0
      //   183: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   186: getfield writeTimeout : Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
      //   189: invokevirtual exitAndThrowIfTimedOut : ()V
      //   192: return
      //   193: aload_0
      //   194: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   197: getfield writeTimeout : Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
      //   200: invokevirtual exitAndThrowIfTimedOut : ()V
      //   203: aload #4
      //   205: athrow
      //   206: astore #5
      //   208: aload_0
      //   209: getfield this$0 : Lokhttp3/internal/http2/Http2Stream;
      //   212: getfield writeTimeout : Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
      //   215: invokevirtual exitAndThrowIfTimedOut : ()V
      //   218: aload #5
      //   220: athrow
      //   221: astore #5
      //   223: aload #4
      //   225: monitorexit
      //   226: aload #5
      //   228: athrow
      // Exception table:
      //   from	to	target	type
      //   9	19	221	finally
      //   19	62	206	finally
      //   65	121	221	finally
      //   135	147	152	finally
      //   159	182	152	finally
      //   208	221	221	finally
      //   223	226	221	finally
    }
    
    public void close() throws IOException {
      synchronized (Http2Stream.this) {
        if (this.closed)
          return; 
        if (!Http2Stream.this.sink.finished) {
          boolean bool1;
          boolean bool2;
          if (this.sendBuffer.size() > 0L) {
            bool1 = true;
          } else {
            bool1 = false;
          } 
          if (this.trailers != null) {
            bool2 = true;
          } else {
            bool2 = false;
          } 
          if (bool2) {
            while (this.sendBuffer.size() > 0L)
              emitFrame(false); 
            Http2Stream.this.connection.writeHeaders(Http2Stream.this.id, true, Util.toHeaderBlock(this.trailers));
          } else if (bool1) {
            while (this.sendBuffer.size() > 0L)
              emitFrame(true); 
          } else {
            Http2Stream.this.connection.writeData(Http2Stream.this.id, true, null, 0L);
          } 
        } 
        synchronized (Http2Stream.this) {
          this.closed = true;
          Http2Stream.this.connection.flush();
          Http2Stream.this.cancelStreamIfNecessary();
          return;
        } 
      } 
    }
    
    public void flush() throws IOException {
      synchronized (Http2Stream.this) {
        Http2Stream.this.checkOutNotClosed();
        while (this.sendBuffer.size() > 0L) {
          emitFrame(false);
          Http2Stream.this.connection.flush();
        } 
        return;
      } 
    }
    
    public Timeout timeout() {
      return (Timeout)Http2Stream.this.writeTimeout;
    }
    
    public void write(Buffer param1Buffer, long param1Long) throws IOException {
      this.sendBuffer.write(param1Buffer, param1Long);
      while (this.sendBuffer.size() >= 16384L)
        emitFrame(false); 
    }
  }
  
  private final class FramingSource implements Source {
    static final boolean $assertionsDisabled = false;
    
    boolean closed;
    
    boolean finished;
    
    private final long maxByteCount;
    
    private final Buffer readBuffer = new Buffer();
    
    private final Buffer receiveBuffer = new Buffer();
    
    final Http2Stream this$0;
    
    private Headers trailers;
    
    FramingSource(long param1Long) {
      this.maxByteCount = param1Long;
    }
    
    private void updateConnectionFlowControl(long param1Long) {
      Http2Stream.this.connection.updateConnectionFlowControl(param1Long);
    }
    
    public void close() throws IOException {
      synchronized (Http2Stream.this) {
        this.closed = true;
        long l = this.readBuffer.size();
        this.readBuffer.clear();
        Http2Stream.this.notifyAll();
        if (l > 0L)
          updateConnectionFlowControl(l); 
        Http2Stream.this.cancelStreamIfNecessary();
        return;
      } 
    }
    
    public long read(Buffer param1Buffer, long param1Long) throws IOException {
      if (param1Long >= 0L)
        while (true) {
          IOException iOException = null;
          synchronized (Http2Stream.this) {
            Http2Stream.this.readTimeout.enter();
            try {
              if (Http2Stream.this.errorCode != null)
                if (Http2Stream.this.errorException != null) {
                  iOException = Http2Stream.this.errorException;
                } else {
                  iOException = new StreamResetException(Http2Stream.this.errorCode);
                }  
              if (!this.closed) {
                if (this.readBuffer.size() > 0L) {
                  Buffer buffer = this.readBuffer;
                  long l = buffer.read(param1Buffer, Math.min(param1Long, buffer.size()));
                  Http2Stream http2Stream = Http2Stream.this;
                  http2Stream.unacknowledgedBytesRead += l;
                  param1Long = l;
                  if (iOException == null) {
                    param1Long = l;
                    if (Http2Stream.this.unacknowledgedBytesRead >= (Http2Stream.this.connection.okHttpSettings.getInitialWindowSize() / 2)) {
                      Http2Stream.this.connection.writeWindowUpdateLater(Http2Stream.this.id, Http2Stream.this.unacknowledgedBytesRead);
                      Http2Stream.this.unacknowledgedBytesRead = 0L;
                      param1Long = l;
                    } 
                  } 
                } else {
                  if (!this.finished && iOException == null) {
                    Http2Stream.this.waitForIo();
                    Http2Stream.this.readTimeout.exitAndThrowIfTimedOut();
                    continue;
                  } 
                  param1Long = -1L;
                } 
                Http2Stream.this.readTimeout.exitAndThrowIfTimedOut();
                if (param1Long != -1L)
                  return param1Long; 
                if (iOException == null)
                  return -1L; 
                throw iOException;
              } 
              IOException iOException1 = new IOException();
              this("stream closed");
              throw iOException1;
            } finally {
              Http2Stream.this.readTimeout.exitAndThrowIfTimedOut();
            } 
          } 
        }  
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("byteCount < 0: ");
      stringBuilder.append(param1Long);
      throw new IllegalArgumentException(stringBuilder.toString());
    }
    
    void receive(BufferedSource param1BufferedSource, long param1Long) throws IOException {
      while (param1Long > 0L) {
        synchronized (Http2Stream.this) {
          boolean bool1;
          boolean bool = this.finished;
          long l2 = this.readBuffer.size();
          long l1 = this.maxByteCount;
          boolean bool2 = true;
          if (l2 + param1Long > l1) {
            bool1 = true;
          } else {
            bool1 = false;
          } 
          if (bool1) {
            param1BufferedSource.skip(param1Long);
            Http2Stream.this.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
            return;
          } 
          if (bool) {
            param1BufferedSource.skip(param1Long);
            return;
          } 
          l1 = param1BufferedSource.read(this.receiveBuffer, param1Long);
          if (l1 != -1L) {
            l2 = param1Long - l1;
            synchronized (Http2Stream.this) {
              if (this.closed) {
                l1 = this.receiveBuffer.size();
                this.receiveBuffer.clear();
              } else {
                if (this.readBuffer.size() == 0L) {
                  bool1 = bool2;
                } else {
                  bool1 = false;
                } 
                this.readBuffer.writeAll((Source)this.receiveBuffer);
                if (bool1)
                  Http2Stream.this.notifyAll(); 
                l1 = 0L;
              } 
              param1Long = l2;
              if (l1 > 0L) {
                updateConnectionFlowControl(l1);
                param1Long = l2;
              } 
            } 
            continue;
          } 
          throw new EOFException();
        } 
      } 
    }
    
    public Timeout timeout() {
      return (Timeout)Http2Stream.this.readTimeout;
    }
  }
  
  class StreamTimeout extends AsyncTimeout {
    final Http2Stream this$0;
    
    public void exitAndThrowIfTimedOut() throws IOException {
      if (!exit())
        return; 
      throw newTimeoutException(null);
    }
    
    protected IOException newTimeoutException(IOException param1IOException) {
      SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
      if (param1IOException != null)
        socketTimeoutException.initCause(param1IOException); 
      return socketTimeoutException;
    }
    
    protected void timedOut() {
      Http2Stream.this.closeLater(ErrorCode.CANCEL);
      Http2Stream.this.connection.sendDegradedPingLater();
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\internal\http2\Http2Stream.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */