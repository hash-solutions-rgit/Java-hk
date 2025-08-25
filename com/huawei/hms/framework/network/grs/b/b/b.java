package com.huawei.hms.framework.network.grs.b.b;

import android.os.SystemClock;
import com.huawei.hms.framework.network.grs.b.d;
import java.util.concurrent.Future;

public class b {
  private Future<d> a;
  
  private long b;
  
  public b(Future<d> paramFuture) {
    this.a = paramFuture;
    this.b = SystemClock.elapsedRealtime();
  }
  
  public Future<d> a() {
    return this.a;
  }
  
  public boolean b() {
    boolean bool;
    if (SystemClock.elapsedRealtime() - this.b <= 300000L) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\b\b\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */