package com.huawei.hmf.tasks;

public interface Continuation<TResult, TContinuationResult> {
  TContinuationResult then(Task<TResult> paramTask) throws Exception;
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\Continuation.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */