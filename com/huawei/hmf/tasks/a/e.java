package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

public final class e<TResult> implements ExecuteResult<TResult> {
  private OnFailureListener a;
  
  private Executor b;
  
  e(Executor paramExecutor, OnFailureListener paramOnFailureListener) {
    this.a = paramOnFailureListener;
    this.b = paramExecutor;
  }
  
  public final void onComplete(Task<TResult> paramTask) {
    if (!paramTask.isSuccessful() && !paramTask.isCanceled())
      this.b.execute(new Runnable(this, paramTask) {
            final Task a;
            
            final e b;
            
            public final void run() {
              e.a(this.b).onFailure(this.a.getException());
            }
          }); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\a\e.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */