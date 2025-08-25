package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.Address;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;

public final class RealConnectionPool {
  static final boolean $assertionsDisabled = false;
  
  private static final Executor executor = new ThreadPoolExecutor(0, 2147483647, 60L, TimeUnit.SECONDS, new SynchronousQueue<Runnable>(), Util.threadFactory("OkHttp ConnectionPool", true));
  
  private final Runnable cleanupRunnable = new _$$Lambda$RealConnectionPool$IlX_zHTDM1o4DMNAF0yuZyL86PI(this);
  
  boolean cleanupRunning;
  
  private final Deque<RealConnection> connections = new ArrayDeque<RealConnection>();
  
  private final long keepAliveDurationNs;
  
  private final int maxIdleConnections;
  
  final RouteDatabase routeDatabase = new RouteDatabase();
  
  public RealConnectionPool(int paramInt, long paramLong, TimeUnit paramTimeUnit) {
    this.maxIdleConnections = paramInt;
    this.keepAliveDurationNs = paramTimeUnit.toNanos(paramLong);
    if (paramLong > 0L)
      return; 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("keepAliveDuration <= 0: ");
    stringBuilder.append(paramLong);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  private int pruneAndGetAllocationCount(RealConnection paramRealConnection, long paramLong) {
    List<Reference<Transmitter>> list = paramRealConnection.transmitters;
    byte b = 0;
    while (b < list.size()) {
      Reference reference = list.get(b);
      if (reference.get() != null) {
        b++;
        continue;
      } 
      reference = reference;
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("A connection to ");
      stringBuilder.append(paramRealConnection.route().address().url());
      stringBuilder.append(" was leaked. Did you forget to close a response body?");
      String str = stringBuilder.toString();
      Platform.get().logCloseableLeak(str, ((Transmitter.TransmitterReference)reference).callStackTrace);
      list.remove(b);
      paramRealConnection.noNewExchanges = true;
      if (list.isEmpty()) {
        paramRealConnection.idleAtNanos = paramLong - this.keepAliveDurationNs;
        return 0;
      } 
    } 
    return list.size();
  }
  
  long cleanup(long paramLong) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield connections : Ljava/util/Deque;
    //   6: invokeinterface iterator : ()Ljava/util/Iterator;
    //   11: astore #12
    //   13: aconst_null
    //   14: astore #10
    //   16: ldc2_w -9223372036854775808
    //   19: lstore #6
    //   21: iconst_0
    //   22: istore_3
    //   23: iconst_0
    //   24: istore #4
    //   26: aload #12
    //   28: invokeinterface hasNext : ()Z
    //   33: ifeq -> 103
    //   36: aload #12
    //   38: invokeinterface next : ()Ljava/lang/Object;
    //   43: checkcast okhttp3/internal/connection/RealConnection
    //   46: astore #11
    //   48: aload_0
    //   49: aload #11
    //   51: lload_1
    //   52: invokespecial pruneAndGetAllocationCount : (Lokhttp3/internal/connection/RealConnection;J)I
    //   55: ifle -> 64
    //   58: iinc #4, 1
    //   61: goto -> 26
    //   64: iload_3
    //   65: iconst_1
    //   66: iadd
    //   67: istore #5
    //   69: lload_1
    //   70: aload #11
    //   72: getfield idleAtNanos : J
    //   75: lsub
    //   76: lstore #8
    //   78: iload #5
    //   80: istore_3
    //   81: lload #8
    //   83: lload #6
    //   85: lcmp
    //   86: ifle -> 26
    //   89: aload #11
    //   91: astore #10
    //   93: lload #8
    //   95: lstore #6
    //   97: iload #5
    //   99: istore_3
    //   100: goto -> 26
    //   103: aload_0
    //   104: getfield keepAliveDurationNs : J
    //   107: lstore_1
    //   108: lload #6
    //   110: lload_1
    //   111: lcmp
    //   112: ifge -> 157
    //   115: iload_3
    //   116: aload_0
    //   117: getfield maxIdleConnections : I
    //   120: if_icmple -> 126
    //   123: goto -> 157
    //   126: iload_3
    //   127: ifle -> 137
    //   130: aload_0
    //   131: monitorexit
    //   132: lload_1
    //   133: lload #6
    //   135: lsub
    //   136: lreturn
    //   137: iload #4
    //   139: ifle -> 146
    //   142: aload_0
    //   143: monitorexit
    //   144: lload_1
    //   145: lreturn
    //   146: aload_0
    //   147: iconst_0
    //   148: putfield cleanupRunning : Z
    //   151: aload_0
    //   152: monitorexit
    //   153: ldc2_w -1
    //   156: lreturn
    //   157: aload_0
    //   158: getfield connections : Ljava/util/Deque;
    //   161: aload #10
    //   163: invokeinterface remove : (Ljava/lang/Object;)Z
    //   168: pop
    //   169: aload_0
    //   170: monitorexit
    //   171: aload #10
    //   173: invokevirtual socket : ()Ljava/net/Socket;
    //   176: invokestatic closeQuietly : (Ljava/net/Socket;)V
    //   179: lconst_0
    //   180: lreturn
    //   181: astore #10
    //   183: aload_0
    //   184: monitorexit
    //   185: aload #10
    //   187: athrow
    // Exception table:
    //   from	to	target	type
    //   2	13	181	finally
    //   26	58	181	finally
    //   69	78	181	finally
    //   103	108	181	finally
    //   115	123	181	finally
    //   130	132	181	finally
    //   142	144	181	finally
    //   146	153	181	finally
    //   157	171	181	finally
    //   183	185	181	finally
  }
  
  public void connectFailed(Route paramRoute, IOException paramIOException) {
    if (paramRoute.proxy().type() != Proxy.Type.DIRECT) {
      Address address = paramRoute.address();
      address.proxySelector().connectFailed(address.url().uri(), paramRoute.proxy().address(), paramIOException);
    } 
    this.routeDatabase.failed(paramRoute);
  }
  
  boolean connectionBecameIdle(RealConnection paramRealConnection) {
    if (paramRealConnection.noNewExchanges || this.maxIdleConnections == 0) {
      this.connections.remove(paramRealConnection);
      return true;
    } 
    notifyAll();
    return false;
  }
  
  public int connectionCount() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield connections : Ljava/util/Deque;
    //   6: invokeinterface size : ()I
    //   11: istore_1
    //   12: aload_0
    //   13: monitorexit
    //   14: iload_1
    //   15: ireturn
    //   16: astore_2
    //   17: aload_0
    //   18: monitorexit
    //   19: aload_2
    //   20: athrow
    // Exception table:
    //   from	to	target	type
    //   2	12	16	finally
  }
  
  public void evictAll() {
    // Byte code:
    //   0: new java/util/ArrayList
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: astore_3
    //   8: aload_0
    //   9: monitorenter
    //   10: aload_0
    //   11: getfield connections : Ljava/util/Deque;
    //   14: invokeinterface iterator : ()Ljava/util/Iterator;
    //   19: astore_1
    //   20: aload_1
    //   21: invokeinterface hasNext : ()Z
    //   26: ifeq -> 73
    //   29: aload_1
    //   30: invokeinterface next : ()Ljava/lang/Object;
    //   35: checkcast okhttp3/internal/connection/RealConnection
    //   38: astore_2
    //   39: aload_2
    //   40: getfield transmitters : Ljava/util/List;
    //   43: invokeinterface isEmpty : ()Z
    //   48: ifeq -> 20
    //   51: aload_2
    //   52: iconst_1
    //   53: putfield noNewExchanges : Z
    //   56: aload_3
    //   57: aload_2
    //   58: invokeinterface add : (Ljava/lang/Object;)Z
    //   63: pop
    //   64: aload_1
    //   65: invokeinterface remove : ()V
    //   70: goto -> 20
    //   73: aload_0
    //   74: monitorexit
    //   75: aload_3
    //   76: invokeinterface iterator : ()Ljava/util/Iterator;
    //   81: astore_1
    //   82: aload_1
    //   83: invokeinterface hasNext : ()Z
    //   88: ifeq -> 109
    //   91: aload_1
    //   92: invokeinterface next : ()Ljava/lang/Object;
    //   97: checkcast okhttp3/internal/connection/RealConnection
    //   100: invokevirtual socket : ()Ljava/net/Socket;
    //   103: invokestatic closeQuietly : (Ljava/net/Socket;)V
    //   106: goto -> 82
    //   109: return
    //   110: astore_1
    //   111: aload_0
    //   112: monitorexit
    //   113: aload_1
    //   114: athrow
    // Exception table:
    //   from	to	target	type
    //   10	20	110	finally
    //   20	70	110	finally
    //   73	75	110	finally
    //   111	113	110	finally
  }
  
  public int idleConnectionCount() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: iconst_0
    //   3: istore_1
    //   4: aload_0
    //   5: getfield connections : Ljava/util/Deque;
    //   8: invokeinterface iterator : ()Ljava/util/Iterator;
    //   13: astore_3
    //   14: aload_3
    //   15: invokeinterface hasNext : ()Z
    //   20: ifeq -> 51
    //   23: aload_3
    //   24: invokeinterface next : ()Ljava/lang/Object;
    //   29: checkcast okhttp3/internal/connection/RealConnection
    //   32: getfield transmitters : Ljava/util/List;
    //   35: invokeinterface isEmpty : ()Z
    //   40: istore_2
    //   41: iload_2
    //   42: ifeq -> 14
    //   45: iinc #1, 1
    //   48: goto -> 14
    //   51: aload_0
    //   52: monitorexit
    //   53: iload_1
    //   54: ireturn
    //   55: astore_3
    //   56: aload_0
    //   57: monitorexit
    //   58: aload_3
    //   59: athrow
    // Exception table:
    //   from	to	target	type
    //   4	14	55	finally
    //   14	41	55	finally
  }
  
  void put(RealConnection paramRealConnection) {
    if (!this.cleanupRunning) {
      this.cleanupRunning = true;
      executor.execute(this.cleanupRunnable);
    } 
    this.connections.add(paramRealConnection);
  }
  
  boolean transmitterAcquirePooledConnection(Address paramAddress, Transmitter paramTransmitter, @Nullable List<Route> paramList, boolean paramBoolean) {
    for (RealConnection realConnection : this.connections) {
      if ((paramBoolean && !realConnection.isMultiplexed()) || !realConnection.isEligible(paramAddress, paramList))
        continue; 
      paramTransmitter.acquireConnectionNoEvents(realConnection);
      return true;
    } 
    return false;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\internal\connection\RealConnectionPool.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */