package com.huawei.hmf.tasks;

public abstract class CancellationToken {
  public abstract boolean isCancellationRequested();
  
  public abstract CancellationToken onCanceledRequested(OnTokenCanceledListener paramOnTokenCanceledListener);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\CancellationToken.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */