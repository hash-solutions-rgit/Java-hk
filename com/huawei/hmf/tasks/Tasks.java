package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.a.h;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Tasks {
  private static h IMPL = new h();
  
  public static <TResult> TResult await(Task<TResult> paramTask) throws ExecutionException, InterruptedException {
    if (paramTask.isComplete())
      return (TResult)h.a(paramTask); 
    h.a a = new h.a();
    paramTask.addOnSuccessListener((OnSuccessListener<TResult>)a).addOnFailureListener((OnFailureListener)a);
    a.a.await();
    return (TResult)h.a(paramTask);
  }
  
  public static <TResult> TResult await(Task<TResult> paramTask, long paramLong, TimeUnit paramTimeUnit) throws ExecutionException, InterruptedException, TimeoutException {
    if (!paramTask.isComplete()) {
      h.a a = new h.a();
      paramTask.addOnSuccessListener((OnSuccessListener<TResult>)a).addOnFailureListener((OnFailureListener)a);
      if (!a.a.await(paramLong, paramTimeUnit))
        throw new TimeoutException("Timed out waiting for Task"); 
    } 
    return (TResult)h.a(paramTask);
  }
  
  public static <TResult> Task<TResult> call(Callable<TResult> paramCallable) {
    return IMPL.a(TaskExecutors.immediate(), paramCallable);
  }
  
  public static <TResult> Task<TResult> callInBackground(Callable<TResult> paramCallable) {
    return IMPL.a(TaskExecutors.background(), paramCallable);
  }
  
  public static <TResult> Task<TResult> callInBackground(Executor paramExecutor, Callable<TResult> paramCallable) {
    return IMPL.a(paramExecutor, paramCallable);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\Tasks.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */