package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.a.a;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public final class TaskExecutors {
  private static final TaskExecutors INSTANCE = new TaskExecutors();
  
  private final ExecutorService mBackground = a.a();
  
  private final Executor mImmediate = new ImmediateExecutor();
  
  private final Executor mUiThread = a.b();
  
  static ExecutorService background() {
    return INSTANCE.mBackground;
  }
  
  public static Executor immediate() {
    return INSTANCE.mImmediate;
  }
  
  public static Executor uiThread() {
    return INSTANCE.mUiThread;
  }
  
  static final class ImmediateExecutor implements Executor {
    public final void execute(Runnable param1Runnable) {
      param1Runnable.run();
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\TaskExecutors.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */