package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

public final class d<TResult> implements ExecuteResult<TResult> {
  Executor a;
  
  private OnCompleteListener<TResult> b;
  
  d(Executor paramExecutor, OnCompleteListener<TResult> paramOnCompleteListener) {
    this.b = paramOnCompleteListener;
    this.a = paramExecutor;
  }
  
  public final void onComplete(Task<TResult> paramTask) {
    this.a.execute(new Runnable(this, paramTask) {
          final Task a;
          
          final d b;
          
          public final void run() {
            d.a(this.b).onComplete(this.a);
          }
        });
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\a\d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */