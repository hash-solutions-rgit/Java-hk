package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.a.c;

public class CancellationTokenSource {
  private c impl = new c();
  
  public void cancel() {
    this.impl.a.a(null);
  }
  
  public CancellationToken getToken() {
    return (CancellationToken)this.impl;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\CancellationTokenSource.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */