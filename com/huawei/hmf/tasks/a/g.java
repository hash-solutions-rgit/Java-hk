package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.Continuation;
import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.SuccessContinuation;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskExecutors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

public final class g<TResult> extends Task<TResult> {
  private final Object a = new Object();
  
  private boolean b;
  
  private volatile boolean c;
  
  private TResult d;
  
  private Exception e;
  
  private List<ExecuteResult<TResult>> f = new ArrayList<ExecuteResult<TResult>>();
  
  private Task<TResult> a(ExecuteResult<TResult> paramExecuteResult) {
    synchronized (this.a) {
      boolean bool = isComplete();
      if (!bool)
        this.f.add(paramExecuteResult); 
      if (bool)
        paramExecuteResult.onComplete(this); 
      return this;
    } 
  }
  
  private void b() {
    synchronized (this.a) {
      Iterator<ExecuteResult<TResult>> iterator = this.f.iterator();
      while (iterator.hasNext()) {
        ExecuteResult executeResult = iterator.next();
        try {
          executeResult.onComplete(this);
        } catch (RuntimeException runtimeException) {
          throw runtimeException;
        } catch (Exception exception) {
          RuntimeException runtimeException = new RuntimeException();
          this(exception);
          throw runtimeException;
        } 
      } 
      this.f = null;
      return;
    } 
  }
  
  public final void a(Exception paramException) {
    synchronized (this.a) {
      if (this.b)
        return; 
      this.b = true;
      this.e = paramException;
      this.a.notifyAll();
      b();
      return;
    } 
  }
  
  public final void a(TResult paramTResult) {
    synchronized (this.a) {
      if (this.b)
        return; 
      this.b = true;
      this.d = paramTResult;
      this.a.notifyAll();
      b();
      return;
    } 
  }
  
  public final boolean a() {
    synchronized (this.a) {
      if (this.b)
        return false; 
      this.b = true;
      this.c = true;
      this.a.notifyAll();
      b();
      return true;
    } 
  }
  
  public final Task<TResult> addOnCanceledListener(OnCanceledListener paramOnCanceledListener) {
    return addOnCanceledListener(TaskExecutors.uiThread(), paramOnCanceledListener);
  }
  
  public final Task<TResult> addOnCanceledListener(Executor paramExecutor, OnCanceledListener paramOnCanceledListener) {
    return a(new b<TResult>(paramExecutor, paramOnCanceledListener));
  }
  
  public final Task<TResult> addOnCompleteListener(OnCompleteListener<TResult> paramOnCompleteListener) {
    return addOnCompleteListener(TaskExecutors.uiThread(), paramOnCompleteListener);
  }
  
  public final Task<TResult> addOnCompleteListener(Executor paramExecutor, OnCompleteListener<TResult> paramOnCompleteListener) {
    return a(new d<TResult>(paramExecutor, paramOnCompleteListener));
  }
  
  public final Task<TResult> addOnFailureListener(OnFailureListener paramOnFailureListener) {
    return addOnFailureListener(TaskExecutors.uiThread(), paramOnFailureListener);
  }
  
  public final Task<TResult> addOnFailureListener(Executor paramExecutor, OnFailureListener paramOnFailureListener) {
    return a(new e<TResult>(paramExecutor, paramOnFailureListener));
  }
  
  public final Task<TResult> addOnSuccessListener(OnSuccessListener<TResult> paramOnSuccessListener) {
    return addOnSuccessListener(TaskExecutors.uiThread(), paramOnSuccessListener);
  }
  
  public final Task<TResult> addOnSuccessListener(Executor paramExecutor, OnSuccessListener<TResult> paramOnSuccessListener) {
    return a(new f<TResult>(paramExecutor, paramOnSuccessListener));
  }
  
  public final <TContinuationResult> Task<TContinuationResult> continueWith(Continuation<TResult, TContinuationResult> paramContinuation) {
    return continueWith(TaskExecutors.uiThread(), paramContinuation);
  }
  
  public final <TContinuationResult> Task<TContinuationResult> continueWith(Executor paramExecutor, Continuation<TResult, TContinuationResult> paramContinuation) {
    g<TContinuationResult> g1 = new g();
    addOnCompleteListener(paramExecutor, new OnCompleteListener<TResult>(this, g1, paramContinuation) {
          final g a;
          
          final Continuation b;
          
          final g c;
          
          public final void onComplete(Task<TResult> param1Task) {
            if (param1Task.isCanceled()) {
              this.a.a();
              return;
            } 
            try {
              Object object = this.b.then(param1Task);
              this.a.a(object);
              return;
            } catch (Exception exception) {
              this.a.a(exception);
              return;
            } 
          }
        });
    return g1;
  }
  
  public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> paramContinuation) {
    return continueWithTask(TaskExecutors.uiThread(), paramContinuation);
  }
  
  public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Executor paramExecutor, Continuation<TResult, Task<TContinuationResult>> paramContinuation) {
    g<TContinuationResult> g1 = new g();
    addOnCompleteListener(paramExecutor, new OnCompleteListener<TResult>(this, paramContinuation, g1) {
          final Continuation a;
          
          final g b;
          
          final g c;
          
          public final void onComplete(Task<TResult> param1Task) {
            try {
              param1Task = (Task<TResult>)this.a.then(param1Task);
              if (param1Task == null) {
                this.b.a(new NullPointerException("Continuation returned null"));
                return;
              } 
              param1Task.addOnCompleteListener(new OnCompleteListener<TContinuationResult>(this) {
                    final g.null a;
                    
                    public final void onComplete(Task<TContinuationResult> param2Task) {
                      if (param2Task.isSuccessful()) {
                        this.a.b.a(param2Task.getResult());
                        return;
                      } 
                      if (param2Task.isCanceled()) {
                        this.a.b.a();
                        return;
                      } 
                      this.a.b.a(param2Task.getException());
                    }
                  });
              return;
            } catch (Exception exception) {
              this.b.a(exception);
              return;
            } 
          }
        });
    return g1;
  }
  
  public final Exception getException() {
    synchronized (this.a) {
      return this.e;
    } 
  }
  
  public final TResult getResult() {
    synchronized (this.a) {
      return this.d;
    } 
  }
  
  public final <E extends Throwable> TResult getResult(Class<E> paramClass) throws E {
    // Byte code:
    //   0: aload_0
    //   1: getfield a : Ljava/lang/Object;
    //   4: astore_2
    //   5: aload_2
    //   6: monitorenter
    //   7: aload_1
    //   8: ifnull -> 37
    //   11: aload_1
    //   12: aload_0
    //   13: getfield e : Ljava/lang/Exception;
    //   16: invokevirtual isInstance : (Ljava/lang/Object;)Z
    //   19: ifne -> 25
    //   22: goto -> 37
    //   25: aload_1
    //   26: aload_0
    //   27: getfield e : Ljava/lang/Exception;
    //   30: invokevirtual cast : (Ljava/lang/Object;)Ljava/lang/Object;
    //   33: checkcast java/lang/Throwable
    //   36: athrow
    //   37: aload_0
    //   38: getfield e : Ljava/lang/Exception;
    //   41: ifnonnull -> 53
    //   44: aload_0
    //   45: getfield d : Ljava/lang/Object;
    //   48: astore_1
    //   49: aload_2
    //   50: monitorexit
    //   51: aload_1
    //   52: areturn
    //   53: new java/lang/RuntimeException
    //   56: astore_1
    //   57: aload_1
    //   58: aload_0
    //   59: getfield e : Ljava/lang/Exception;
    //   62: invokespecial <init> : (Ljava/lang/Throwable;)V
    //   65: aload_1
    //   66: athrow
    //   67: astore_1
    //   68: aload_2
    //   69: monitorexit
    //   70: aload_1
    //   71: athrow
    // Exception table:
    //   from	to	target	type
    //   11	22	67	finally
    //   25	37	67	finally
    //   37	51	67	finally
    //   53	67	67	finally
    //   68	70	67	finally
  }
  
  public final boolean isCanceled() {
    return this.c;
  }
  
  public final boolean isComplete() {
    synchronized (this.a) {
      return this.b;
    } 
  }
  
  public final boolean isSuccessful() {
    synchronized (this.a) {
      boolean bool;
      if (this.b && !isCanceled() && this.e == null) {
        bool = true;
      } else {
        bool = false;
      } 
      return bool;
    } 
  }
  
  public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(SuccessContinuation<TResult, TContinuationResult> paramSuccessContinuation) {
    return onSuccessTask(TaskExecutors.uiThread(), paramSuccessContinuation);
  }
  
  public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(Executor paramExecutor, SuccessContinuation<TResult, TContinuationResult> paramSuccessContinuation) {
    g<TContinuationResult> g1 = new g();
    addOnSuccessListener(paramExecutor, new OnSuccessListener<TResult>(this, paramSuccessContinuation, g1) {
          final SuccessContinuation a;
          
          final g b;
          
          final g c;
          
          public final void onSuccess(TResult param1TResult) {
            try {
              Task task = this.a.then(param1TResult);
              if (task == null) {
                this.b.a(new NullPointerException("SuccessContinuation returned null"));
                return;
              } 
              task.addOnCompleteListener(new OnCompleteListener<TContinuationResult>(this) {
                    final g.null a;
                    
                    public final void onComplete(Task<TContinuationResult> param2Task) {
                      if (param2Task.isSuccessful()) {
                        this.a.b.a(param2Task.getResult());
                        return;
                      } 
                      if (param2Task.isCanceled()) {
                        this.a.b.a();
                        return;
                      } 
                      this.a.b.a(param2Task.getException());
                    }
                  });
              return;
            } catch (Exception exception) {
              this.b.a(exception);
              return;
            } 
          }
        });
    addOnFailureListener(new OnFailureListener(this, g1) {
          final g a;
          
          final g b;
          
          public final void onFailure(Exception param1Exception) {
            this.a.a(param1Exception);
          }
        });
    addOnCanceledListener(new OnCanceledListener(this, g1) {
          final g a;
          
          final g b;
          
          public final void onCanceled() {
            this.a.a();
          }
        });
    return g1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hmf\tasks\a\g.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */