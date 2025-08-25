package okhttp3;

import java.util.concurrent.TimeUnit;
import okhttp3.internal.connection.RealConnectionPool;

public final class ConnectionPool {
  final RealConnectionPool delegate;
  
  public ConnectionPool() {
    this(5, 5L, TimeUnit.MINUTES);
  }
  
  public ConnectionPool(int paramInt, long paramLong, TimeUnit paramTimeUnit) {
    this.delegate = new RealConnectionPool(paramInt, paramLong, paramTimeUnit);
  }
  
  public int connectionCount() {
    return this.delegate.connectionCount();
  }
  
  public void evictAll() {
    this.delegate.evictAll();
  }
  
  public int idleConnectionCount() {
    return this.delegate.idleConnectionCount();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\ConnectionPool.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */