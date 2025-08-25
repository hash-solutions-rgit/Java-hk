package com.huawei.hms.ml.camera;

import android.hardware.Camera;

public final class c {
  private Camera a;
  
  public final CameraExposureData a() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: new com/huawei/hms/ml/camera/CameraExposureData
    //   5: dup
    //   6: aload_0
    //   7: getfield a : Landroid/hardware/Camera;
    //   10: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   13: invokevirtual getMaxExposureCompensation : ()I
    //   16: aload_0
    //   17: getfield a : Landroid/hardware/Camera;
    //   20: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   23: invokevirtual getMinExposureCompensation : ()I
    //   26: aload_0
    //   27: getfield a : Landroid/hardware/Camera;
    //   30: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   33: invokevirtual getExposureCompensation : ()I
    //   36: aload_0
    //   37: getfield a : Landroid/hardware/Camera;
    //   40: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   43: invokevirtual getExposureCompensationStep : ()F
    //   46: invokespecial <init> : (IIIF)V
    //   49: astore_1
    //   50: aload_0
    //   51: monitorexit
    //   52: aload_1
    //   53: areturn
    //   54: astore_1
    //   55: aload_0
    //   56: monitorexit
    //   57: aload_1
    //   58: athrow
    // Exception table:
    //   from	to	target	type
    //   2	50	54	finally
  }
  
  public final void a(int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield a : Landroid/hardware/Camera;
    //   6: astore_2
    //   7: aload_2
    //   8: ifnonnull -> 14
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: aload_2
    //   15: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   18: astore_2
    //   19: aload_2
    //   20: iload_1
    //   21: invokevirtual setExposureCompensation : (I)V
    //   24: aload_0
    //   25: getfield a : Landroid/hardware/Camera;
    //   28: aload_2
    //   29: invokevirtual setParameters : (Landroid/hardware/Camera$Parameters;)V
    //   32: aload_0
    //   33: monitorexit
    //   34: return
    //   35: astore_2
    //   36: ldc 'CameraManager'
    //   38: ldc 'CameraExposureManager::setCompensation failed'
    //   40: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   43: pop
    //   44: aload_0
    //   45: monitorexit
    //   46: return
    //   47: astore_2
    //   48: aload_0
    //   49: monitorexit
    //   50: aload_2
    //   51: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	47	finally
    //   14	19	47	finally
    //   19	32	35	java/lang/RuntimeException
    //   19	32	47	finally
    //   36	44	47	finally
  }
  
  public final void a(Camera paramCamera) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: aload_1
    //   4: putfield a : Landroid/hardware/Camera;
    //   7: aload_0
    //   8: monitorexit
    //   9: return
    //   10: astore_1
    //   11: aload_0
    //   12: monitorexit
    //   13: aload_1
    //   14: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	10	finally
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */