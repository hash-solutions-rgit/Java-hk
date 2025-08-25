package com.huawei.hms.ml.camera;

import android.hardware.Camera;

public final class f {
  private Camera a;
  
  public final CameraZoomData a() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: new com/huawei/hms/ml/camera/CameraZoomData
    //   5: dup
    //   6: aload_0
    //   7: getfield a : Landroid/hardware/Camera;
    //   10: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   13: invokevirtual getMaxZoom : ()I
    //   16: aload_0
    //   17: getfield a : Landroid/hardware/Camera;
    //   20: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   23: invokevirtual getZoom : ()I
    //   26: aload_0
    //   27: getfield a : Landroid/hardware/Camera;
    //   30: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   33: invokevirtual getZoomRatios : ()Ljava/util/List;
    //   36: invokespecial <init> : (IILjava/util/List;)V
    //   39: astore_1
    //   40: aload_0
    //   41: monitorexit
    //   42: aload_1
    //   43: areturn
    //   44: astore_1
    //   45: aload_0
    //   46: monitorexit
    //   47: aload_1
    //   48: athrow
    // Exception table:
    //   from	to	target	type
    //   2	40	44	finally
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
    //   21: invokevirtual setZoom : (I)V
    //   24: aload_0
    //   25: getfield a : Landroid/hardware/Camera;
    //   28: aload_2
    //   29: invokevirtual setParameters : (Landroid/hardware/Camera$Parameters;)V
    //   32: aload_0
    //   33: monitorexit
    //   34: return
    //   35: astore_2
    //   36: aload_0
    //   37: monitorexit
    //   38: aload_2
    //   39: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	35	finally
    //   14	32	35	finally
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
  
  public final boolean b() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield a : Landroid/hardware/Camera;
    //   6: astore_2
    //   7: aload_2
    //   8: ifnonnull -> 15
    //   11: aload_0
    //   12: monitorexit
    //   13: iconst_0
    //   14: ireturn
    //   15: aload_2
    //   16: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   19: invokevirtual isZoomSupported : ()Z
    //   22: istore_1
    //   23: aload_0
    //   24: monitorexit
    //   25: iload_1
    //   26: ireturn
    //   27: astore_2
    //   28: aload_0
    //   29: monitorexit
    //   30: aload_2
    //   31: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	27	finally
    //   15	23	27	finally
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\f.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */