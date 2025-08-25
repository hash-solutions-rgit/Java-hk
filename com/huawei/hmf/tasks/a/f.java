package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

public final class f<TResult> implements ExecuteResult<TResult> {
  private OnSuccessListener<TResult> a;
  
  private Executor b;
  
  f(Executor paramExecutor, OnSuccessListener<TResult> paramOnSuccessListener) {
    this.a = paramOnSuccessListener;
    this.b = paramExecutor;
  }
  
  public final void onComplete(Task<TResult> paramTask) {
    if (paramTask.isSuccessful() && !paramTask.isCanceled())
      this.b.execute(new Runnable(this, paramTask) {
            final Task a;
            
            final f b;
            
            public final void run() {
              f.a(this.b).onSuccess(this.a.getResult());
            }
          }); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\a\f.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */