package com.huawei.hmf.tasks;

public interface SuccessContinuation<TResult, TContinuationResult> {
  Task<TContinuationResult> then(TResult paramTResult) throws Exception;
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\SuccessContinuation.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */