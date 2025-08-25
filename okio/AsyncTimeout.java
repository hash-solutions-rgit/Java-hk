package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

public class AsyncTimeout extends Timeout {
  private static final long IDLE_TIMEOUT_MILLIS;
  
  private static final long IDLE_TIMEOUT_NANOS;
  
  private static final int TIMEOUT_WRITE_SIZE = 65536;
  
  @Nullable
  static AsyncTimeout head;
  
  private boolean inQueue;
  
  @Nullable
  private AsyncTimeout next;
  
  private long timeoutAt;
  
  static {
    long l = TimeUnit.SECONDS.toMillis(60L);
    IDLE_TIMEOUT_MILLIS = l;
    IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(l);
  }
  
  @Nullable
  static AsyncTimeout awaitTimeout() throws InterruptedException {
    AsyncTimeout asyncTimeout1 = head.next;
    AsyncTimeout asyncTimeout2 = null;
    if (asyncTimeout1 == null) {
      long l1 = System.nanoTime();
      AsyncTimeout.class.wait(IDLE_TIMEOUT_MILLIS);
      asyncTimeout1 = asyncTimeout2;
      if (head.next == null) {
        asyncTimeout1 = asyncTimeout2;
        if (System.nanoTime() - l1 >= IDLE_TIMEOUT_NANOS)
          asyncTimeout1 = head; 
      } 
      return asyncTimeout1;
    } 
    long l = asyncTimeout1.remainingNanos(System.nanoTime());
    if (l > 0L) {
      long l1 = l / 1000000L;
      AsyncTimeout.class.wait(l1, (int)(l - 1000000L * l1));
      return null;
    } 
    head.next = asyncTimeout1.next;
    asyncTimeout1.next = null;
    return asyncTimeout1;
  }
  
  private static boolean cancelScheduledTimeout(AsyncTimeout paramAsyncTimeout) {
    // Byte code:
    //   0: ldc okio/AsyncTimeout
    //   2: monitorenter
    //   3: getstatic okio/AsyncTimeout.head : Lokio/AsyncTimeout;
    //   6: astore_1
    //   7: aload_1
    //   8: ifnull -> 44
    //   11: aload_1
    //   12: getfield next : Lokio/AsyncTimeout;
    //   15: astore_2
    //   16: aload_2
    //   17: aload_0
    //   18: if_acmpne -> 39
    //   21: aload_1
    //   22: aload_0
    //   23: getfield next : Lokio/AsyncTimeout;
    //   26: putfield next : Lokio/AsyncTimeout;
    //   29: aload_0
    //   30: aconst_null
    //   31: putfield next : Lokio/AsyncTimeout;
    //   34: ldc okio/AsyncTimeout
    //   36: monitorexit
    //   37: iconst_0
    //   38: ireturn
    //   39: aload_2
    //   40: astore_1
    //   41: goto -> 7
    //   44: ldc okio/AsyncTimeout
    //   46: monitorexit
    //   47: iconst_1
    //   48: ireturn
    //   49: astore_0
    //   50: ldc okio/AsyncTimeout
    //   52: monitorexit
    //   53: aload_0
    //   54: athrow
    // Exception table:
    //   from	to	target	type
    //   3	7	49	finally
    //   11	16	49	finally
    //   21	34	49	finally
  }
  
  private long remainingNanos(long paramLong) {
    return this.timeoutAt - paramLong;
  }
  
  private static void scheduleTimeout(AsyncTimeout paramAsyncTimeout, long paramLong, boolean paramBoolean) {
    // Byte code:
    //   0: ldc okio/AsyncTimeout
    //   2: monitorenter
    //   3: getstatic okio/AsyncTimeout.head : Lokio/AsyncTimeout;
    //   6: ifnonnull -> 39
    //   9: new okio/AsyncTimeout
    //   12: astore #7
    //   14: aload #7
    //   16: invokespecial <init> : ()V
    //   19: aload #7
    //   21: putstatic okio/AsyncTimeout.head : Lokio/AsyncTimeout;
    //   24: new okio/AsyncTimeout$Watchdog
    //   27: astore #7
    //   29: aload #7
    //   31: invokespecial <init> : ()V
    //   34: aload #7
    //   36: invokevirtual start : ()V
    //   39: invokestatic nanoTime : ()J
    //   42: lstore #5
    //   44: lload_1
    //   45: lconst_0
    //   46: lcmp
    //   47: istore #4
    //   49: iload #4
    //   51: ifeq -> 79
    //   54: iload_3
    //   55: ifeq -> 79
    //   58: aload_0
    //   59: lload_1
    //   60: aload_0
    //   61: invokevirtual deadlineNanoTime : ()J
    //   64: lload #5
    //   66: lsub
    //   67: invokestatic min : (JJ)J
    //   70: lload #5
    //   72: ladd
    //   73: putfield timeoutAt : J
    //   76: goto -> 107
    //   79: iload #4
    //   81: ifeq -> 95
    //   84: aload_0
    //   85: lload_1
    //   86: lload #5
    //   88: ladd
    //   89: putfield timeoutAt : J
    //   92: goto -> 107
    //   95: iload_3
    //   96: ifeq -> 188
    //   99: aload_0
    //   100: aload_0
    //   101: invokevirtual deadlineNanoTime : ()J
    //   104: putfield timeoutAt : J
    //   107: aload_0
    //   108: lload #5
    //   110: invokespecial remainingNanos : (J)J
    //   113: lstore_1
    //   114: getstatic okio/AsyncTimeout.head : Lokio/AsyncTimeout;
    //   117: astore #7
    //   119: aload #7
    //   121: getfield next : Lokio/AsyncTimeout;
    //   124: astore #8
    //   126: aload #8
    //   128: ifnull -> 156
    //   131: lload_1
    //   132: aload #8
    //   134: lload #5
    //   136: invokespecial remainingNanos : (J)J
    //   139: lcmp
    //   140: ifge -> 146
    //   143: goto -> 156
    //   146: aload #7
    //   148: getfield next : Lokio/AsyncTimeout;
    //   151: astore #7
    //   153: goto -> 119
    //   156: aload_0
    //   157: aload #7
    //   159: getfield next : Lokio/AsyncTimeout;
    //   162: putfield next : Lokio/AsyncTimeout;
    //   165: aload #7
    //   167: aload_0
    //   168: putfield next : Lokio/AsyncTimeout;
    //   171: aload #7
    //   173: getstatic okio/AsyncTimeout.head : Lokio/AsyncTimeout;
    //   176: if_acmpne -> 184
    //   179: ldc okio/AsyncTimeout
    //   181: invokevirtual notify : ()V
    //   184: ldc okio/AsyncTimeout
    //   186: monitorexit
    //   187: return
    //   188: new java/lang/AssertionError
    //   191: astore_0
    //   192: aload_0
    //   193: invokespecial <init> : ()V
    //   196: aload_0
    //   197: athrow
    //   198: astore_0
    //   199: ldc okio/AsyncTimeout
    //   201: monitorexit
    //   202: aload_0
    //   203: athrow
    // Exception table:
    //   from	to	target	type
    //   3	39	198	finally
    //   39	44	198	finally
    //   58	76	198	finally
    //   84	92	198	finally
    //   99	107	198	finally
    //   107	119	198	finally
    //   119	126	198	finally
    //   131	143	198	finally
    //   146	153	198	finally
    //   156	184	198	finally
    //   188	198	198	finally
  }
  
  public final void enter() {
    if (!this.inQueue) {
      long l = timeoutNanos();
      boolean bool = hasDeadline();
      if (l == 0L && !bool)
        return; 
      this.inQueue = true;
      scheduleTimeout(this, l, bool);
      return;
    } 
    throw new IllegalStateException("Unbalanced enter/exit");
  }
  
  final IOException exit(IOException paramIOException) throws IOException {
    return !exit() ? paramIOException : newTimeoutException(paramIOException);
  }
  
  final void exit(boolean paramBoolean) throws IOException {
    if (!exit() || !paramBoolean)
      return; 
    throw newTimeoutException(null);
  }
  
  public final boolean exit() {
    if (!this.inQueue)
      return false; 
    this.inQueue = false;
    return cancelScheduledTimeout(this);
  }
  
  protected IOException newTimeoutException(@Nullable IOException paramIOException) {
    InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
    if (paramIOException != null)
      interruptedIOException.initCause(paramIOException); 
    return interruptedIOException;
  }
  
  public final Sink sink(final Sink sink) {
    return new Sink() {
        final AsyncTimeout this$0;
        
        final Sink val$sink;
        
        public void close() throws IOException {
          Exception exception;
          AsyncTimeout.this.enter();
          try {
            sink.close();
            AsyncTimeout.this.exit(true);
            return;
          } catch (IOException null) {
            throw AsyncTimeout.this.exit(exception);
          } finally {}
          AsyncTimeout.this.exit(false);
          throw exception;
        }
        
        public void flush() throws IOException {
          Exception exception;
          AsyncTimeout.this.enter();
          try {
            sink.flush();
            AsyncTimeout.this.exit(true);
            return;
          } catch (IOException null) {
            throw AsyncTimeout.this.exit(exception);
          } finally {}
          AsyncTimeout.this.exit(false);
          throw exception;
        }
        
        public Timeout timeout() {
          return AsyncTimeout.this;
        }
        
        public String toString() {
          StringBuilder stringBuilder = new StringBuilder();
          stringBuilder.append("AsyncTimeout.sink(");
          stringBuilder.append(sink);
          stringBuilder.append(")");
          return stringBuilder.toString();
        }
        
        public void write(Buffer param1Buffer, long param1Long) throws IOException {
          Util.checkOffsetAndCount(param1Buffer.size, 0L, param1Long);
          while (true) {
            long l = 0L;
            if (param1Long > 0L) {
              long l1;
              Segment segment = param1Buffer.head;
              while (true) {
                l1 = l;
                if (l < 65536L) {
                  l += (segment.limit - segment.pos);
                  if (l >= param1Long) {
                    l1 = param1Long;
                    break;
                  } 
                  segment = segment.next;
                  continue;
                } 
                break;
              } 
              AsyncTimeout.this.enter();
              try {
                sink.write(param1Buffer, l1);
                param1Long -= l1;
                AsyncTimeout.this.exit(true);
                continue;
              } catch (IOException iOException) {
                throw AsyncTimeout.this.exit(iOException);
              } finally {}
              AsyncTimeout.this.exit(false);
              throw param1Buffer;
            } 
            break;
          } 
        }
      };
  }
  
  public final Source source(final Source source) {
    return new Source() {
        final AsyncTimeout this$0;
        
        final Source val$source;
        
        public void close() throws IOException {
          Exception exception;
          AsyncTimeout.this.enter();
          try {
            source.close();
            AsyncTimeout.this.exit(true);
            return;
          } catch (IOException null) {
            throw AsyncTimeout.this.exit(exception);
          } finally {}
          AsyncTimeout.this.exit(false);
          throw exception;
        }
        
        public long read(Buffer param1Buffer, long param1Long) throws IOException {
          AsyncTimeout.this.enter();
          try {
            param1Long = source.read(param1Buffer, param1Long);
            AsyncTimeout.this.exit(true);
            return param1Long;
          } catch (IOException iOException) {
            throw AsyncTimeout.this.exit(iOException);
          } finally {}
          AsyncTimeout.this.exit(false);
          throw param1Buffer;
        }
        
        public Timeout timeout() {
          return AsyncTimeout.this;
        }
        
        public String toString() {
          StringBuilder stringBuilder = new StringBuilder();
          stringBuilder.append("AsyncTimeout.source(");
          stringBuilder.append(source);
          stringBuilder.append(")");
          return stringBuilder.toString();
        }
      };
  }
  
  protected void timedOut() {}
  
  private static final class Watchdog extends Thread {
    Watchdog() {
      super("Okio Watchdog");
      setDaemon(true);
    }
    
    public void run() {
      // Byte code:
      //   0: ldc okio/AsyncTimeout
      //   2: monitorenter
      //   3: invokestatic awaitTimeout : ()Lokio/AsyncTimeout;
      //   6: astore_1
      //   7: aload_1
      //   8: ifnonnull -> 17
      //   11: ldc okio/AsyncTimeout
      //   13: monitorexit
      //   14: goto -> 0
      //   17: aload_1
      //   18: getstatic okio/AsyncTimeout.head : Lokio/AsyncTimeout;
      //   21: if_acmpne -> 32
      //   24: aconst_null
      //   25: putstatic okio/AsyncTimeout.head : Lokio/AsyncTimeout;
      //   28: ldc okio/AsyncTimeout
      //   30: monitorexit
      //   31: return
      //   32: ldc okio/AsyncTimeout
      //   34: monitorexit
      //   35: aload_1
      //   36: invokevirtual timedOut : ()V
      //   39: goto -> 0
      //   42: astore_1
      //   43: ldc okio/AsyncTimeout
      //   45: monitorexit
      //   46: aload_1
      //   47: athrow
      //   48: astore_1
      //   49: goto -> 0
      // Exception table:
      //   from	to	target	type
      //   0	3	48	java/lang/InterruptedException
      //   3	7	42	finally
      //   11	14	42	finally
      //   17	31	42	finally
      //   32	35	42	finally
      //   35	39	48	java/lang/InterruptedException
      //   43	46	42	finally
      //   46	48	48	java/lang/InterruptedException
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okio\AsyncTimeout.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */