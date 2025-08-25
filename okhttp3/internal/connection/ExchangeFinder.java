package okhttp3.internal.connection;

import java.io.IOException;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.http.ExchangeCodec;

final class ExchangeFinder {
  static final boolean $assertionsDisabled = false;
  
  private final Address address;
  
  private final Call call;
  
  private RealConnection connectingConnection;
  
  private final RealConnectionPool connectionPool;
  
  private final EventListener eventListener;
  
  private boolean hasStreamFailure;
  
  private Route nextRouteToTry;
  
  private RouteSelector.Selection routeSelection;
  
  private final RouteSelector routeSelector;
  
  private final Transmitter transmitter;
  
  ExchangeFinder(Transmitter paramTransmitter, RealConnectionPool paramRealConnectionPool, Address paramAddress, Call paramCall, EventListener paramEventListener) {
    this.transmitter = paramTransmitter;
    this.connectionPool = paramRealConnectionPool;
    this.address = paramAddress;
    this.call = paramCall;
    this.eventListener = paramEventListener;
    this.routeSelector = new RouteSelector(paramAddress, paramRealConnectionPool.routeDatabase, paramCall, paramEventListener);
  }
  
  private RealConnection findConnection(int paramInt1, int paramInt2, int paramInt3, int paramInt4, boolean paramBoolean) throws IOException {
    // Byte code:
    //   0: aload_0
    //   1: getfield connectionPool : Lokhttp3/internal/connection/RealConnectionPool;
    //   4: astore #13
    //   6: aload #13
    //   8: monitorenter
    //   9: aload_0
    //   10: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   13: invokevirtual isCanceled : ()Z
    //   16: ifne -> 634
    //   19: aload_0
    //   20: iconst_0
    //   21: putfield hasStreamFailure : Z
    //   24: aload_0
    //   25: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   28: getfield connection : Lokhttp3/internal/connection/RealConnection;
    //   31: astore #11
    //   33: aload_0
    //   34: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   37: getfield connection : Lokhttp3/internal/connection/RealConnection;
    //   40: astore #8
    //   42: aconst_null
    //   43: astore #12
    //   45: aload #8
    //   47: ifnull -> 75
    //   50: aload_0
    //   51: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   54: getfield connection : Lokhttp3/internal/connection/RealConnection;
    //   57: getfield noNewExchanges : Z
    //   60: ifeq -> 75
    //   63: aload_0
    //   64: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   67: invokevirtual releaseConnectionNoEvents : ()Ljava/net/Socket;
    //   70: astore #10
    //   72: goto -> 78
    //   75: aconst_null
    //   76: astore #10
    //   78: aload_0
    //   79: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   82: getfield connection : Lokhttp3/internal/connection/RealConnection;
    //   85: ifnull -> 103
    //   88: aload_0
    //   89: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   92: getfield connection : Lokhttp3/internal/connection/RealConnection;
    //   95: astore #9
    //   97: aconst_null
    //   98: astore #11
    //   100: goto -> 106
    //   103: aconst_null
    //   104: astore #9
    //   106: aload #9
    //   108: ifnonnull -> 193
    //   111: aload_0
    //   112: getfield connectionPool : Lokhttp3/internal/connection/RealConnectionPool;
    //   115: aload_0
    //   116: getfield address : Lokhttp3/Address;
    //   119: aload_0
    //   120: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   123: aconst_null
    //   124: iconst_0
    //   125: invokevirtual transmitterAcquirePooledConnection : (Lokhttp3/Address;Lokhttp3/internal/connection/Transmitter;Ljava/util/List;Z)Z
    //   128: ifeq -> 149
    //   131: aload_0
    //   132: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   135: getfield connection : Lokhttp3/internal/connection/RealConnection;
    //   138: astore #9
    //   140: aconst_null
    //   141: astore #8
    //   143: iconst_1
    //   144: istore #6
    //   146: goto -> 199
    //   149: aload_0
    //   150: getfield nextRouteToTry : Lokhttp3/Route;
    //   153: astore #8
    //   155: aload #8
    //   157: ifnull -> 171
    //   160: aload_0
    //   161: aconst_null
    //   162: putfield nextRouteToTry : Lokhttp3/Route;
    //   165: iconst_0
    //   166: istore #6
    //   168: goto -> 199
    //   171: aload_0
    //   172: invokespecial retryCurrentRoute : ()Z
    //   175: ifeq -> 193
    //   178: aload_0
    //   179: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   182: getfield connection : Lokhttp3/internal/connection/RealConnection;
    //   185: invokevirtual route : ()Lokhttp3/Route;
    //   188: astore #8
    //   190: goto -> 165
    //   193: iconst_0
    //   194: istore #6
    //   196: aconst_null
    //   197: astore #8
    //   199: aload #13
    //   201: monitorexit
    //   202: aload #10
    //   204: invokestatic closeQuietly : (Ljava/net/Socket;)V
    //   207: aload #11
    //   209: ifnull -> 225
    //   212: aload_0
    //   213: getfield eventListener : Lokhttp3/EventListener;
    //   216: aload_0
    //   217: getfield call : Lokhttp3/Call;
    //   220: aload #11
    //   222: invokevirtual connectionReleased : (Lokhttp3/Call;Lokhttp3/Connection;)V
    //   225: iload #6
    //   227: ifeq -> 243
    //   230: aload_0
    //   231: getfield eventListener : Lokhttp3/EventListener;
    //   234: aload_0
    //   235: getfield call : Lokhttp3/Call;
    //   238: aload #9
    //   240: invokevirtual connectionAcquired : (Lokhttp3/Call;Lokhttp3/Connection;)V
    //   243: aload #9
    //   245: ifnull -> 251
    //   248: aload #9
    //   250: areturn
    //   251: aload #8
    //   253: ifnonnull -> 292
    //   256: aload_0
    //   257: getfield routeSelection : Lokhttp3/internal/connection/RouteSelector$Selection;
    //   260: astore #10
    //   262: aload #10
    //   264: ifnull -> 275
    //   267: aload #10
    //   269: invokevirtual hasNext : ()Z
    //   272: ifne -> 292
    //   275: aload_0
    //   276: aload_0
    //   277: getfield routeSelector : Lokhttp3/internal/connection/RouteSelector;
    //   280: invokevirtual next : ()Lokhttp3/internal/connection/RouteSelector$Selection;
    //   283: putfield routeSelection : Lokhttp3/internal/connection/RouteSelector$Selection;
    //   286: iconst_1
    //   287: istore #7
    //   289: goto -> 295
    //   292: iconst_0
    //   293: istore #7
    //   295: aload_0
    //   296: getfield connectionPool : Lokhttp3/internal/connection/RealConnectionPool;
    //   299: astore #13
    //   301: aload #13
    //   303: monitorenter
    //   304: aload_0
    //   305: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   308: invokevirtual isCanceled : ()Z
    //   311: ifne -> 611
    //   314: iload #7
    //   316: ifeq -> 372
    //   319: aload_0
    //   320: getfield routeSelection : Lokhttp3/internal/connection/RouteSelector$Selection;
    //   323: invokevirtual getAll : ()Ljava/util/List;
    //   326: astore #11
    //   328: aload #11
    //   330: astore #10
    //   332: aload_0
    //   333: getfield connectionPool : Lokhttp3/internal/connection/RealConnectionPool;
    //   336: aload_0
    //   337: getfield address : Lokhttp3/Address;
    //   340: aload_0
    //   341: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   344: aload #11
    //   346: iconst_0
    //   347: invokevirtual transmitterAcquirePooledConnection : (Lokhttp3/Address;Lokhttp3/internal/connection/Transmitter;Ljava/util/List;Z)Z
    //   350: ifeq -> 375
    //   353: aload_0
    //   354: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   357: getfield connection : Lokhttp3/internal/connection/RealConnection;
    //   360: astore #9
    //   362: iconst_1
    //   363: istore #6
    //   365: aload #11
    //   367: astore #10
    //   369: goto -> 375
    //   372: aconst_null
    //   373: astore #10
    //   375: aload #8
    //   377: astore #11
    //   379: iload #6
    //   381: ifne -> 432
    //   384: aload #8
    //   386: astore #9
    //   388: aload #8
    //   390: ifnonnull -> 402
    //   393: aload_0
    //   394: getfield routeSelection : Lokhttp3/internal/connection/RouteSelector$Selection;
    //   397: invokevirtual next : ()Lokhttp3/Route;
    //   400: astore #9
    //   402: new okhttp3/internal/connection/RealConnection
    //   405: astore #8
    //   407: aload #8
    //   409: aload_0
    //   410: getfield connectionPool : Lokhttp3/internal/connection/RealConnectionPool;
    //   413: aload #9
    //   415: invokespecial <init> : (Lokhttp3/internal/connection/RealConnectionPool;Lokhttp3/Route;)V
    //   418: aload_0
    //   419: aload #8
    //   421: putfield connectingConnection : Lokhttp3/internal/connection/RealConnection;
    //   424: aload #9
    //   426: astore #11
    //   428: aload #8
    //   430: astore #9
    //   432: aload #13
    //   434: monitorexit
    //   435: iload #6
    //   437: ifeq -> 456
    //   440: aload_0
    //   441: getfield eventListener : Lokhttp3/EventListener;
    //   444: aload_0
    //   445: getfield call : Lokhttp3/Call;
    //   448: aload #9
    //   450: invokevirtual connectionAcquired : (Lokhttp3/Call;Lokhttp3/Connection;)V
    //   453: aload #9
    //   455: areturn
    //   456: aload #9
    //   458: iload_1
    //   459: iload_2
    //   460: iload_3
    //   461: iload #4
    //   463: iload #5
    //   465: aload_0
    //   466: getfield call : Lokhttp3/Call;
    //   469: aload_0
    //   470: getfield eventListener : Lokhttp3/EventListener;
    //   473: invokevirtual connect : (IIIIZLokhttp3/Call;Lokhttp3/EventListener;)V
    //   476: aload_0
    //   477: getfield connectionPool : Lokhttp3/internal/connection/RealConnectionPool;
    //   480: getfield routeDatabase : Lokhttp3/internal/connection/RouteDatabase;
    //   483: aload #9
    //   485: invokevirtual route : ()Lokhttp3/Route;
    //   488: invokevirtual connected : (Lokhttp3/Route;)V
    //   491: aload_0
    //   492: getfield connectionPool : Lokhttp3/internal/connection/RealConnectionPool;
    //   495: astore #13
    //   497: aload #13
    //   499: monitorenter
    //   500: aload_0
    //   501: aconst_null
    //   502: putfield connectingConnection : Lokhttp3/internal/connection/RealConnection;
    //   505: aload_0
    //   506: getfield connectionPool : Lokhttp3/internal/connection/RealConnectionPool;
    //   509: aload_0
    //   510: getfield address : Lokhttp3/Address;
    //   513: aload_0
    //   514: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   517: aload #10
    //   519: iconst_1
    //   520: invokevirtual transmitterAcquirePooledConnection : (Lokhttp3/Address;Lokhttp3/internal/connection/Transmitter;Ljava/util/List;Z)Z
    //   523: ifeq -> 557
    //   526: aload #9
    //   528: iconst_1
    //   529: putfield noNewExchanges : Z
    //   532: aload #9
    //   534: invokevirtual socket : ()Ljava/net/Socket;
    //   537: astore #8
    //   539: aload_0
    //   540: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   543: getfield connection : Lokhttp3/internal/connection/RealConnection;
    //   546: astore #9
    //   548: aload_0
    //   549: aload #11
    //   551: putfield nextRouteToTry : Lokhttp3/Route;
    //   554: goto -> 579
    //   557: aload_0
    //   558: getfield connectionPool : Lokhttp3/internal/connection/RealConnectionPool;
    //   561: aload #9
    //   563: invokevirtual put : (Lokhttp3/internal/connection/RealConnection;)V
    //   566: aload_0
    //   567: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   570: aload #9
    //   572: invokevirtual acquireConnectionNoEvents : (Lokhttp3/internal/connection/RealConnection;)V
    //   575: aload #12
    //   577: astore #8
    //   579: aload #13
    //   581: monitorexit
    //   582: aload #8
    //   584: invokestatic closeQuietly : (Ljava/net/Socket;)V
    //   587: aload_0
    //   588: getfield eventListener : Lokhttp3/EventListener;
    //   591: aload_0
    //   592: getfield call : Lokhttp3/Call;
    //   595: aload #9
    //   597: invokevirtual connectionAcquired : (Lokhttp3/Call;Lokhttp3/Connection;)V
    //   600: aload #9
    //   602: areturn
    //   603: astore #8
    //   605: aload #13
    //   607: monitorexit
    //   608: aload #8
    //   610: athrow
    //   611: new java/io/IOException
    //   614: astore #8
    //   616: aload #8
    //   618: ldc 'Canceled'
    //   620: invokespecial <init> : (Ljava/lang/String;)V
    //   623: aload #8
    //   625: athrow
    //   626: astore #8
    //   628: aload #13
    //   630: monitorexit
    //   631: aload #8
    //   633: athrow
    //   634: new java/io/IOException
    //   637: astore #8
    //   639: aload #8
    //   641: ldc 'Canceled'
    //   643: invokespecial <init> : (Ljava/lang/String;)V
    //   646: aload #8
    //   648: athrow
    //   649: astore #8
    //   651: aload #13
    //   653: monitorexit
    //   654: aload #8
    //   656: athrow
    // Exception table:
    //   from	to	target	type
    //   9	42	649	finally
    //   50	72	649	finally
    //   78	97	649	finally
    //   111	140	649	finally
    //   149	155	649	finally
    //   160	165	649	finally
    //   171	190	649	finally
    //   199	202	649	finally
    //   304	314	626	finally
    //   319	328	626	finally
    //   332	362	626	finally
    //   393	402	626	finally
    //   402	424	626	finally
    //   432	435	626	finally
    //   500	554	603	finally
    //   557	575	603	finally
    //   579	582	603	finally
    //   605	608	603	finally
    //   611	626	626	finally
    //   628	631	626	finally
    //   634	649	649	finally
    //   651	654	649	finally
  }
  
  private RealConnection findHealthyConnection(int paramInt1, int paramInt2, int paramInt3, int paramInt4, boolean paramBoolean1, boolean paramBoolean2) throws IOException {
    while (true) {
      null = findConnection(paramInt1, paramInt2, paramInt3, paramInt4, paramBoolean1);
      synchronized (this.connectionPool) {
        if (null.successCount == 0 && !null.isMultiplexed())
          return null; 
        if (!null.isHealthy(paramBoolean2)) {
          null.noNewExchanges();
          continue;
        } 
        return null;
      } 
    } 
  }
  
  private boolean retryCurrentRoute() {
    boolean bool;
    if (this.transmitter.connection != null && this.transmitter.connection.routeFailureCount == 0 && Util.sameConnection(this.transmitter.connection.route().address().url(), this.address.url())) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  RealConnection connectingConnection() {
    return this.connectingConnection;
  }
  
  public ExchangeCodec find(OkHttpClient paramOkHttpClient, Interceptor.Chain paramChain, boolean paramBoolean) {
    int k = paramChain.connectTimeoutMillis();
    int m = paramChain.readTimeoutMillis();
    int i = paramChain.writeTimeoutMillis();
    int j = paramOkHttpClient.pingIntervalMillis();
    boolean bool = paramOkHttpClient.retryOnConnectionFailure();
    try {
      return findHealthyConnection(k, m, i, j, bool, paramBoolean).newCodec(paramOkHttpClient, paramChain);
    } catch (RouteException routeException) {
      trackFailure();
      throw routeException;
    } catch (IOException iOException) {
      trackFailure();
      throw new RouteException(iOException);
    } 
  }
  
  boolean hasRouteToTry() {
    // Byte code:
    //   0: aload_0
    //   1: getfield connectionPool : Lokhttp3/internal/connection/RealConnectionPool;
    //   4: astore_3
    //   5: aload_3
    //   6: monitorenter
    //   7: aload_0
    //   8: getfield nextRouteToTry : Lokhttp3/Route;
    //   11: astore #4
    //   13: iconst_1
    //   14: istore_2
    //   15: aload #4
    //   17: ifnull -> 24
    //   20: aload_3
    //   21: monitorexit
    //   22: iconst_1
    //   23: ireturn
    //   24: aload_0
    //   25: invokespecial retryCurrentRoute : ()Z
    //   28: ifeq -> 49
    //   31: aload_0
    //   32: aload_0
    //   33: getfield transmitter : Lokhttp3/internal/connection/Transmitter;
    //   36: getfield connection : Lokhttp3/internal/connection/RealConnection;
    //   39: invokevirtual route : ()Lokhttp3/Route;
    //   42: putfield nextRouteToTry : Lokhttp3/Route;
    //   45: aload_3
    //   46: monitorexit
    //   47: iconst_1
    //   48: ireturn
    //   49: aload_0
    //   50: getfield routeSelection : Lokhttp3/internal/connection/RouteSelector$Selection;
    //   53: astore #4
    //   55: aload #4
    //   57: ifnull -> 70
    //   60: iload_2
    //   61: istore_1
    //   62: aload #4
    //   64: invokevirtual hasNext : ()Z
    //   67: ifne -> 87
    //   70: aload_0
    //   71: getfield routeSelector : Lokhttp3/internal/connection/RouteSelector;
    //   74: invokevirtual hasNext : ()Z
    //   77: ifeq -> 85
    //   80: iload_2
    //   81: istore_1
    //   82: goto -> 87
    //   85: iconst_0
    //   86: istore_1
    //   87: aload_3
    //   88: monitorexit
    //   89: iload_1
    //   90: ireturn
    //   91: astore #4
    //   93: aload_3
    //   94: monitorexit
    //   95: aload #4
    //   97: athrow
    // Exception table:
    //   from	to	target	type
    //   7	13	91	finally
    //   20	22	91	finally
    //   24	47	91	finally
    //   49	55	91	finally
    //   62	70	91	finally
    //   70	80	91	finally
    //   87	89	91	finally
    //   93	95	91	finally
  }
  
  boolean hasStreamFailure() {
    synchronized (this.connectionPool) {
      return this.hasStreamFailure;
    } 
  }
  
  void trackFailure() {
    synchronized (this.connectionPool) {
      this.hasStreamFailure = true;
      return;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\internal\connection\ExchangeFinder.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */