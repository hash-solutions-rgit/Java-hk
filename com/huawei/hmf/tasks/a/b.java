package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

public final class b<TResult> implements ExecuteResult<TResult> {
  private OnCanceledListener a;
  
  private Executor b;
  
  b(Executor paramExecutor, OnCanceledListener paramOnCanceledListener) {
    this.a = paramOnCanceledListener;
    this.b = paramExecutor;
  }
  
  public final void onComplete(Task<TResult> paramTask) {
    if (paramTask.isCanceled())
      this.b.execute(new Runnable(this) {
            final b a;
            
            public final void run() {
              b.a(this.a).onCanceled();
            }
          }); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\a\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */