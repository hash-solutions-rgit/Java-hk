package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.a.g;

public class TaskCompletionSource<TResult> {
  private final g<TResult> task = new g();
  
  public TaskCompletionSource() {}
  
  public TaskCompletionSource(CancellationToken paramCancellationToken) {
    paramCancellationToken.onCanceledRequested(new OnTokenCanceledListener() {
          final TaskCompletionSource this$0;
          
          public void onCanceled() {
            TaskCompletionSource.this.task.a();
          }
        });
  }
  
  public Task<TResult> getTask() {
    return (Task<TResult>)this.task;
  }
  
  public void setException(Exception paramException) {
    this.task.a(paramException);
  }
  
  public void setResult(TResult paramTResult) {
    this.task.a(paramTResult);
  }
  
  public boolean trySetException(Exception paramException) {
    return true;
  }
  
  public boolean trySetResult(TResult paramTResult) {
    return true;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\TaskCompletionSource.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */