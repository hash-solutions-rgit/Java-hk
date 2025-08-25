package com.huawei.hms.scankit;

import android.graphics.Point;
import android.graphics.Rect;
import com.huawei.hms.ml.camera.CameraManager;
import com.huawei.hms.scankit.p.u;
import com.huawei.hms.scankit.util.a;

public class f {
  private CameraManager a;
  
  private Point b;
  
  private Rect c;
  
  public f(CameraManager paramCameraManager, Point paramPoint, Rect paramRect) {
    this.a = paramCameraManager;
    this.b = paramPoint;
    this.c = paramRect;
  }
  
  public Rect a() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield a : Lcom/huawei/hms/ml/camera/CameraManager;
    //   6: invokevirtual getCameraSize : ()Landroid/graphics/Point;
    //   9: astore #4
    //   11: aload #4
    //   13: ifnonnull -> 20
    //   16: aload_0
    //   17: monitorexit
    //   18: aconst_null
    //   19: areturn
    //   20: aload #4
    //   22: getfield x : I
    //   25: istore_2
    //   26: aload #4
    //   28: getfield y : I
    //   31: istore_3
    //   32: iload_2
    //   33: iload_3
    //   34: invokestatic min : (II)I
    //   37: istore_1
    //   38: iload_2
    //   39: iload_1
    //   40: isub
    //   41: iconst_2
    //   42: idiv
    //   43: istore_2
    //   44: iload_3
    //   45: iload_1
    //   46: isub
    //   47: iconst_2
    //   48: idiv
    //   49: istore_3
    //   50: new android/graphics/Rect
    //   53: dup
    //   54: iload_2
    //   55: iload_3
    //   56: iload_2
    //   57: iload_1
    //   58: iadd
    //   59: iload_1
    //   60: iload_3
    //   61: iadd
    //   62: invokespecial <init> : (IIII)V
    //   65: astore #4
    //   67: aload_0
    //   68: monitorexit
    //   69: aload #4
    //   71: areturn
    //   72: astore #4
    //   74: aload_0
    //   75: monitorexit
    //   76: aload #4
    //   78: athrow
    // Exception table:
    //   from	to	target	type
    //   2	11	72	finally
    //   20	67	72	finally
  }
  
  public u a(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
    if (b() == null)
      return null; 
    int m = (int)(Math.min(paramInt1, paramInt2) * 0.75D);
    int k = (paramInt1 - m) / 2;
    int j = (paramInt2 - m) / 2;
    if (this.c != null) {
      Rect rect = new Rect(this.c.left, this.c.top, this.c.right, this.c.bottom);
      int i1 = Math.max(paramInt1, paramInt2);
      int n = Math.max(this.b.x, this.b.y);
      float f1 = i1 / n;
      rect.top = (int)(this.c.top * f1);
      rect.bottom = (int)(this.c.bottom * f1);
      i1 = rect.top;
      float f2 = i1;
      f1 = paramInt2 / 14.0F;
      n = i1;
      if (f2 > f1)
        n = i1 - (int)f1; 
      i1 = n;
      if (n < 0)
        i1 = 0; 
      if (i1 + m > paramInt2) {
        n = j;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("top:");
        stringBuilder2.append(n);
        stringBuilder2.append("scanSizeHeight");
        stringBuilder2.append(m);
        stringBuilder2.append("height:");
        stringBuilder2.append(paramInt2);
        a.a("ScanSize", stringBuilder2.toString());
        return new u(paramArrayOfbyte, paramInt1, paramInt2, k, n, m, m, false);
      } 
      n = i1;
      StringBuilder stringBuilder1 = new StringBuilder();
      stringBuilder1.append("top:");
      stringBuilder1.append(n);
      stringBuilder1.append("scanSizeHeight");
      stringBuilder1.append(m);
      stringBuilder1.append("height:");
      stringBuilder1.append(paramInt2);
      a.a("ScanSize", stringBuilder1.toString());
      return new u(paramArrayOfbyte, paramInt1, paramInt2, k, n, m, m, false);
    } 
    int i = j;
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("top:");
    stringBuilder.append(i);
    stringBuilder.append("scanSizeHeight");
    stringBuilder.append(m);
    stringBuilder.append("height:");
    stringBuilder.append(paramInt2);
    a.a("ScanSize", stringBuilder.toString());
    return new u(paramArrayOfbyte, paramInt1, paramInt2, k, i, m, m, false);
  }
  
  public Rect b() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: invokevirtual a : ()Landroid/graphics/Rect;
    //   6: astore_2
    //   7: aload_2
    //   8: ifnonnull -> 15
    //   11: aload_0
    //   12: monitorexit
    //   13: aconst_null
    //   14: areturn
    //   15: new android/graphics/Rect
    //   18: astore_1
    //   19: aload_1
    //   20: aload_2
    //   21: invokespecial <init> : (Landroid/graphics/Rect;)V
    //   24: aload_0
    //   25: getfield a : Lcom/huawei/hms/ml/camera/CameraManager;
    //   28: invokevirtual getCameraSize : ()Landroid/graphics/Point;
    //   31: astore_2
    //   32: aload_0
    //   33: getfield b : Landroid/graphics/Point;
    //   36: astore_3
    //   37: aload_2
    //   38: ifnull -> 210
    //   41: aload_3
    //   42: ifnonnull -> 48
    //   45: goto -> 210
    //   48: aload_3
    //   49: getfield x : I
    //   52: aload_3
    //   53: getfield y : I
    //   56: if_icmpge -> 134
    //   59: aload_1
    //   60: aload_1
    //   61: getfield left : I
    //   64: aload_2
    //   65: getfield y : I
    //   68: imul
    //   69: aload_3
    //   70: getfield x : I
    //   73: idiv
    //   74: putfield left : I
    //   77: aload_1
    //   78: aload_1
    //   79: getfield right : I
    //   82: aload_2
    //   83: getfield y : I
    //   86: imul
    //   87: aload_3
    //   88: getfield x : I
    //   91: idiv
    //   92: putfield right : I
    //   95: aload_1
    //   96: aload_1
    //   97: getfield top : I
    //   100: aload_2
    //   101: getfield x : I
    //   104: imul
    //   105: aload_3
    //   106: getfield y : I
    //   109: idiv
    //   110: putfield top : I
    //   113: aload_1
    //   114: aload_1
    //   115: getfield bottom : I
    //   118: aload_2
    //   119: getfield x : I
    //   122: imul
    //   123: aload_3
    //   124: getfield y : I
    //   127: idiv
    //   128: putfield bottom : I
    //   131: goto -> 206
    //   134: aload_1
    //   135: aload_1
    //   136: getfield left : I
    //   139: aload_2
    //   140: getfield x : I
    //   143: imul
    //   144: aload_3
    //   145: getfield x : I
    //   148: idiv
    //   149: putfield left : I
    //   152: aload_1
    //   153: aload_1
    //   154: getfield right : I
    //   157: aload_2
    //   158: getfield x : I
    //   161: imul
    //   162: aload_3
    //   163: getfield x : I
    //   166: idiv
    //   167: putfield right : I
    //   170: aload_1
    //   171: aload_1
    //   172: getfield top : I
    //   175: aload_2
    //   176: getfield y : I
    //   179: imul
    //   180: aload_3
    //   181: getfield y : I
    //   184: idiv
    //   185: putfield top : I
    //   188: aload_1
    //   189: aload_1
    //   190: getfield bottom : I
    //   193: aload_2
    //   194: getfield y : I
    //   197: imul
    //   198: aload_3
    //   199: getfield y : I
    //   202: idiv
    //   203: putfield bottom : I
    //   206: aload_0
    //   207: monitorexit
    //   208: aload_1
    //   209: areturn
    //   210: aload_0
    //   211: monitorexit
    //   212: aconst_null
    //   213: areturn
    //   214: astore_1
    //   215: aload_0
    //   216: monitorexit
    //   217: aload_1
    //   218: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	214	finally
    //   15	37	214	finally
    //   48	131	214	finally
    //   134	206	214	finally
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\f.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */