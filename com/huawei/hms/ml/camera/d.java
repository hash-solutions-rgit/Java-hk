package com.huawei.hms.ml.camera;

import android.hardware.Camera;
import android.os.AsyncTask;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;

public final class d implements Camera.AutoFocusCallback {
  private static final Set<String> a;
  
  private final boolean b;
  
  private Camera c;
  
  private AsyncTask<?, ?, ?> d;
  
  private boolean e = false;
  
  private boolean f = false;
  
  private int g = -1;
  
  static {
    HashSet<String> hashSet = new HashSet();
    a = hashSet;
    hashSet.add("auto");
    hashSet.add("macro");
  }
  
  d(Camera paramCamera) {
    this.c = paramCamera;
    String str = paramCamera.getParameters().getFocusMode();
    boolean bool = a.contains(str);
    this.b = bool;
    StringBuilder stringBuilder = new StringBuilder("CameraFocusManager useAutoFocus： ");
    stringBuilder.append(bool);
    Log.i("CameraManager", stringBuilder.toString());
  }
  
  private int c() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield g : I
    //   6: istore_1
    //   7: aload_0
    //   8: monitorexit
    //   9: iload_1
    //   10: ireturn
    //   11: astore_2
    //   12: aload_0
    //   13: monitorexit
    //   14: aload_2
    //   15: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	11	finally
  }
  
  private void d() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield d : Landroid/os/AsyncTask;
    //   6: astore_1
    //   7: aload_1
    //   8: ifnull -> 35
    //   11: aload_1
    //   12: invokevirtual getStatus : ()Landroid/os/AsyncTask$Status;
    //   15: getstatic android/os/AsyncTask$Status.FINISHED : Landroid/os/AsyncTask$Status;
    //   18: if_acmpeq -> 30
    //   21: aload_0
    //   22: getfield d : Landroid/os/AsyncTask;
    //   25: iconst_1
    //   26: invokevirtual cancel : (Z)Z
    //   29: pop
    //   30: aload_0
    //   31: aconst_null
    //   32: putfield d : Landroid/os/AsyncTask;
    //   35: aload_0
    //   36: monitorexit
    //   37: return
    //   38: astore_1
    //   39: aload_0
    //   40: monitorexit
    //   41: aload_1
    //   42: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	38	finally
    //   11	30	38	finally
    //   30	35	38	finally
  }
  
  private void e() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield e : Z
    //   6: ifne -> 75
    //   9: aload_0
    //   10: getfield d : Landroid/os/AsyncTask;
    //   13: ifnonnull -> 75
    //   16: new com/huawei/hms/ml/camera/d$a
    //   19: astore_1
    //   20: aload_1
    //   21: aload_0
    //   22: invokespecial <init> : (Lcom/huawei/hms/ml/camera/d;)V
    //   25: aload_1
    //   26: getstatic android/os/AsyncTask.THREAD_POOL_EXECUTOR : Ljava/util/concurrent/Executor;
    //   29: iconst_0
    //   30: anewarray java/lang/Object
    //   33: invokevirtual executeOnExecutor : (Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;
    //   36: pop
    //   37: aload_0
    //   38: aload_1
    //   39: putfield d : Landroid/os/AsyncTask;
    //   42: aload_0
    //   43: monitorexit
    //   44: return
    //   45: astore_2
    //   46: new java/lang/StringBuilder
    //   49: astore_1
    //   50: aload_1
    //   51: ldc 'CameraFocusManager::autoFocusAgainLater RejectedExecutionException: '
    //   53: invokespecial <init> : (Ljava/lang/String;)V
    //   56: aload_1
    //   57: aload_2
    //   58: invokevirtual getMessage : ()Ljava/lang/String;
    //   61: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   64: pop
    //   65: ldc 'CameraManager'
    //   67: aload_1
    //   68: invokevirtual toString : ()Ljava/lang/String;
    //   71: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   74: pop
    //   75: aload_0
    //   76: monitorexit
    //   77: return
    //   78: astore_1
    //   79: aload_0
    //   80: monitorexit
    //   81: aload_1
    //   82: athrow
    // Exception table:
    //   from	to	target	type
    //   2	25	78	finally
    //   25	42	45	java/util/concurrent/RejectedExecutionException
    //   25	42	78	finally
    //   46	75	78	finally
  }
  
  public final void a() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield b : Z
    //   6: istore_1
    //   7: iload_1
    //   8: ifne -> 14
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: aload_0
    //   15: aconst_null
    //   16: putfield d : Landroid/os/AsyncTask;
    //   19: aload_0
    //   20: getfield e : Z
    //   23: ifne -> 85
    //   26: aload_0
    //   27: getfield f : Z
    //   30: istore_1
    //   31: iload_1
    //   32: ifne -> 85
    //   35: aload_0
    //   36: getfield c : Landroid/hardware/Camera;
    //   39: aload_0
    //   40: invokevirtual autoFocus : (Landroid/hardware/Camera$AutoFocusCallback;)V
    //   43: aload_0
    //   44: iconst_1
    //   45: putfield f : Z
    //   48: aload_0
    //   49: monitorexit
    //   50: return
    //   51: astore_2
    //   52: new java/lang/StringBuilder
    //   55: astore_3
    //   56: aload_3
    //   57: ldc 'Unexpected exception while focusing'
    //   59: invokespecial <init> : (Ljava/lang/String;)V
    //   62: aload_3
    //   63: aload_2
    //   64: invokevirtual getMessage : ()Ljava/lang/String;
    //   67: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   70: pop
    //   71: ldc 'CameraManager'
    //   73: aload_3
    //   74: invokevirtual toString : ()Ljava/lang/String;
    //   77: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   80: pop
    //   81: aload_0
    //   82: invokespecial e : ()V
    //   85: aload_0
    //   86: monitorexit
    //   87: return
    //   88: astore_2
    //   89: aload_0
    //   90: monitorexit
    //   91: aload_2
    //   92: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	88	finally
    //   14	31	88	finally
    //   35	48	51	java/lang/RuntimeException
    //   35	48	88	finally
    //   52	85	88	finally
  }
  
  final void a(int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: iload_1
    //   4: putfield g : I
    //   7: aload_0
    //   8: monitorexit
    //   9: return
    //   10: astore_2
    //   11: aload_0
    //   12: monitorexit
    //   13: aload_2
    //   14: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	10	finally
  }
  
  final void b() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: iconst_1
    //   4: putfield e : Z
    //   7: aload_0
    //   8: getfield b : Z
    //   11: istore_1
    //   12: iload_1
    //   13: ifne -> 19
    //   16: aload_0
    //   17: monitorexit
    //   18: return
    //   19: aload_0
    //   20: invokespecial d : ()V
    //   23: aload_0
    //   24: getfield c : Landroid/hardware/Camera;
    //   27: invokevirtual cancelAutoFocus : ()V
    //   30: aload_0
    //   31: monitorexit
    //   32: return
    //   33: astore_3
    //   34: new java/lang/StringBuilder
    //   37: astore_2
    //   38: aload_2
    //   39: ldc 'Unexpected exception while cancelling focusing'
    //   41: invokespecial <init> : (Ljava/lang/String;)V
    //   44: aload_2
    //   45: aload_3
    //   46: invokevirtual getMessage : ()Ljava/lang/String;
    //   49: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   52: pop
    //   53: ldc 'CameraManager'
    //   55: aload_2
    //   56: invokevirtual toString : ()Ljava/lang/String;
    //   59: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   62: pop
    //   63: aload_0
    //   64: monitorexit
    //   65: return
    //   66: astore_2
    //   67: aload_0
    //   68: monitorexit
    //   69: aload_2
    //   70: athrow
    // Exception table:
    //   from	to	target	type
    //   2	12	66	finally
    //   19	23	66	finally
    //   23	30	33	java/lang/RuntimeException
    //   23	30	66	finally
    //   34	63	66	finally
  }
  
  public final void onAutoFocus(boolean paramBoolean, Camera paramCamera) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: iconst_0
    //   4: putfield f : Z
    //   7: aload_0
    //   8: invokespecial e : ()V
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: astore_2
    //   15: aload_0
    //   16: monitorexit
    //   17: aload_2
    //   18: athrow
    // Exception table:
    //   from	to	target	type
    //   2	11	14	finally
  }
  
  static final class a extends AsyncTask<Object, Object, Object> {
    private WeakReference<d> a;
    
    a(d param1d) {
      this.a = new WeakReference<d>(param1d);
    }
    
    protected final Object doInBackground(Object... param1VarArgs) {
      d d = this.a.get();
      if (d == null)
        return null; 
      d.a();
      try {
        Thread.sleep(d.a(d));
      } catch (InterruptedException interruptedException) {
        Log.e("CameraManager", "CameraFocusManager::doInBackground InterruptedException");
      } 
      return null;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */