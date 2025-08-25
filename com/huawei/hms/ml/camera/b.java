package com.huawei.hms.ml.camera;

import android.graphics.Point;
import android.hardware.Camera;
import android.util.Log;
import java.util.Iterator;
import java.util.List;

public final class b {
  CameraConfig a;
  
  Point b;
  
  Point c;
  
  static Point a(Camera.Parameters paramParameters, Point paramPoint, boolean paramBoolean) {
    List<Camera.Size> list;
    if (!paramBoolean) {
      list = paramParameters.getSupportedPreviewSizes();
    } else {
      list = list.getSupportedPictureSizes();
    } 
    if (list == null || list.isEmpty()) {
      Log.e("CameraManager", "CameraConfigImpl::findCameraResolution camera not support");
      return new Point(0, 0);
    } 
    return a(list, paramPoint);
  }
  
  private static Point a(List<Camera.Size> paramList, Point paramPoint) {
    double d2 = paramPoint.x / paramPoint.y;
    Iterator<Camera.Size> iterator = paramList.iterator();
    int j = 0;
    double d1 = Double.MAX_VALUE;
    int i = 0;
    while (iterator.hasNext()) {
      Camera.Size size = iterator.next();
      int k = size.width;
      int m = size.height;
      if (k == paramPoint.x && m == paramPoint.y)
        return new Point(k, m); 
      if ((k * m) >= 153600.0D) {
        double d = k / m - d2;
        if (Math.abs(d) < d1) {
          d1 = Math.abs(d);
          i = m;
          j = k;
        } 
      } 
    } 
    return new Point(j, i);
  }
  
  static void a(Camera.Parameters paramParameters) {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual getSupportedFocusModes : ()Ljava/util/List;
    //   4: astore_3
    //   5: aload_3
    //   6: ifnonnull -> 18
    //   9: ldc 'CameraManager'
    //   11: ldc 'setFocusMode failed, use default'
    //   13: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   16: pop
    //   17: return
    //   18: iconst_0
    //   19: istore_1
    //   20: iload_1
    //   21: iconst_3
    //   22: if_icmpge -> 66
    //   25: iconst_3
    //   26: anewarray java/lang/String
    //   29: dup
    //   30: iconst_0
    //   31: ldc 'continuous-picture'
    //   33: aastore
    //   34: dup
    //   35: iconst_1
    //   36: ldc 'continuous-video'
    //   38: aastore
    //   39: dup
    //   40: iconst_2
    //   41: ldc 'auto'
    //   43: aastore
    //   44: iload_1
    //   45: aaload
    //   46: astore_2
    //   47: aload_3
    //   48: aload_2
    //   49: invokeinterface contains : (Ljava/lang/Object;)Z
    //   54: ifeq -> 60
    //   57: goto -> 68
    //   60: iinc #1, 1
    //   63: goto -> 20
    //   66: aconst_null
    //   67: astore_2
    //   68: aload_2
    //   69: ifnull -> 92
    //   72: ldc 'CameraManager'
    //   74: ldc 'setFocusMode: '
    //   76: aload_2
    //   77: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
    //   80: invokevirtual concat : (Ljava/lang/String;)Ljava/lang/String;
    //   83: invokestatic i : (Ljava/lang/String;Ljava/lang/String;)I
    //   86: pop
    //   87: aload_0
    //   88: aload_2
    //   89: invokevirtual setFocusMode : (Ljava/lang/String;)V
    //   92: return
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */