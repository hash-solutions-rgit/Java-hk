package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

public final class h {
  public static <TResult> TResult a(Task<TResult> paramTask) throws ExecutionException {
    if (paramTask.isSuccessful())
      return (TResult)paramTask.getResult(); 
    throw new ExecutionException(paramTask.getException());
  }
  
  public final <TResult> Task<TResult> a(Executor paramExecutor, Callable<TResult> paramCallable) {
    TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
    try {
      Runnable runnable = new Runnable() {
          final TaskCompletionSource a;
          
          final Callable b;
          
          final h c;
          
          public final void run() {
            try {
              this.a.setResult(this.b.call());
              return;
            } catch (Exception exception) {
              this.a.setException(exception);
              return;
            } 
          }
        };
      super(this, taskCompletionSource, paramCallable);
      paramExecutor.execute(runnable);
    } catch (Exception exception) {
      taskCompletionSource.setException(exception);
    } 
    return taskCompletionSource.getTask();
  }
  
  private static final class a<TResult> implements OnFailureListener, OnSuccessListener<TResult> {
    public final CountDownLatch a = new CountDownLatch(1);
    
    public final void onFailure(Exception param1Exception) {
      this.a.countDown();
    }
    
    public final void onSuccess(TResult param1TResult) {
      this.a.countDown();
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\a\h.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */