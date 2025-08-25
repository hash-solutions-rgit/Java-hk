package com.huawei.hms.ml.camera;

import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import java.util.List;

public final class e {
  private Camera a;
  
  public final CameraMeteringData a() {
    /* monitor enter ThisExpression{ObjectType{com/huawei/hms/ml/camera/e}} */
    try {
      int i = this.a.getParameters().getMaxNumMeteringAreas();
      try {
        Rect rect = ((Camera.Area)this.a.getParameters().getMeteringAreas().get(0)).rect;
      } catch (RuntimeException null) {}
    } catch (RuntimeException null) {
      boolean bool = false;
    } finally {}
    StringBuilder stringBuilder = new StringBuilder();
    this("CameraMeteringManager::getCameraMeteringData failed: ");
    stringBuilder.append(exception.getMessage());
    Log.w("CameraManager", stringBuilder.toString());
    Exception exception = null;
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
  
  public final void a(List<CameraMeteringData.Area> paramList) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield a : Landroid/hardware/Camera;
    //   6: astore_3
    //   7: aload_3
    //   8: ifnonnull -> 14
    //   11: aload_0
    //   12: monitorexit
    //   13: return
    //   14: aload_3
    //   15: invokevirtual getParameters : ()Landroid/hardware/Camera$Parameters;
    //   18: astore_3
    //   19: new java/util/ArrayList
    //   22: astore #4
    //   24: aload #4
    //   26: invokespecial <init> : ()V
    //   29: iconst_0
    //   30: istore_2
    //   31: iload_2
    //   32: aload_1
    //   33: invokeinterface size : ()I
    //   38: if_icmpge -> 93
    //   41: new android/hardware/Camera$Area
    //   44: astore #5
    //   46: aload #5
    //   48: aload_1
    //   49: iload_2
    //   50: invokeinterface get : (I)Ljava/lang/Object;
    //   55: checkcast com/huawei/hms/ml/camera/CameraMeteringData$Area
    //   58: getfield rect : Landroid/graphics/Rect;
    //   61: aload_1
    //   62: iload_2
    //   63: invokeinterface get : (I)Ljava/lang/Object;
    //   68: checkcast com/huawei/hms/ml/camera/CameraMeteringData$Area
    //   71: getfield weight : I
    //   74: invokespecial <init> : (Landroid/graphics/Rect;I)V
    //   77: aload #4
    //   79: aload #5
    //   81: invokeinterface add : (Ljava/lang/Object;)Z
    //   86: pop
    //   87: iinc #2, 1
    //   90: goto -> 31
    //   93: aload_3
    //   94: aload #4
    //   96: invokevirtual setMeteringAreas : (Ljava/util/List;)V
    //   99: aload_0
    //   100: getfield a : Landroid/hardware/Camera;
    //   103: aload_3
    //   104: invokevirtual setParameters : (Landroid/hardware/Camera$Parameters;)V
    //   107: aload_0
    //   108: monitorexit
    //   109: return
    //   110: astore_1
    //   111: aload_0
    //   112: monitorexit
    //   113: aload_1
    //   114: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	110	finally
    //   14	29	110	finally
    //   31	87	110	finally
    //   93	107	110	finally
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\e.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */