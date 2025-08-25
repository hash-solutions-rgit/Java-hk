package androidx.transition;

import android.graphics.Canvas;
import java.lang.reflect.Method;

class CanvasUtils {
  private static Method sInorderBarrierMethod;
  
  private static boolean sOrderMethodsFetched;
  
  private static Method sReorderBarrierMethod;
  
  static void enableZ(Canvas paramCanvas, boolean paramBoolean) {
    // Byte code:
    //   0: getstatic android/os/Build$VERSION.SDK_INT : I
    //   3: bipush #21
    //   5: if_icmpge -> 11
    //   8: goto -> 163
    //   11: getstatic android/os/Build$VERSION.SDK_INT : I
    //   14: bipush #29
    //   16: if_icmplt -> 37
    //   19: iload_1
    //   20: ifeq -> 30
    //   23: aload_0
    //   24: invokevirtual enableZ : ()V
    //   27: goto -> 163
    //   30: aload_0
    //   31: invokevirtual disableZ : ()V
    //   34: goto -> 163
    //   37: getstatic android/os/Build$VERSION.SDK_INT : I
    //   40: bipush #28
    //   42: if_icmpeq -> 164
    //   45: getstatic androidx/transition/CanvasUtils.sOrderMethodsFetched : Z
    //   48: ifne -> 97
    //   51: ldc android/graphics/Canvas
    //   53: ldc 'insertReorderBarrier'
    //   55: iconst_0
    //   56: anewarray java/lang/Class
    //   59: invokevirtual getDeclaredMethod : (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    //   62: astore_2
    //   63: aload_2
    //   64: putstatic androidx/transition/CanvasUtils.sReorderBarrierMethod : Ljava/lang/reflect/Method;
    //   67: aload_2
    //   68: iconst_1
    //   69: invokevirtual setAccessible : (Z)V
    //   72: ldc android/graphics/Canvas
    //   74: ldc 'insertInorderBarrier'
    //   76: iconst_0
    //   77: anewarray java/lang/Class
    //   80: invokevirtual getDeclaredMethod : (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    //   83: astore_2
    //   84: aload_2
    //   85: putstatic androidx/transition/CanvasUtils.sInorderBarrierMethod : Ljava/lang/reflect/Method;
    //   88: aload_2
    //   89: iconst_1
    //   90: invokevirtual setAccessible : (Z)V
    //   93: iconst_1
    //   94: putstatic androidx/transition/CanvasUtils.sOrderMethodsFetched : Z
    //   97: iload_1
    //   98: ifeq -> 126
    //   101: getstatic androidx/transition/CanvasUtils.sReorderBarrierMethod : Ljava/lang/reflect/Method;
    //   104: astore_2
    //   105: aload_2
    //   106: ifnull -> 126
    //   109: aload_2
    //   110: aload_0
    //   111: iconst_0
    //   112: anewarray java/lang/Object
    //   115: invokevirtual invoke : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    //   118: pop
    //   119: goto -> 126
    //   122: astore_0
    //   123: goto -> 151
    //   126: iload_1
    //   127: ifne -> 163
    //   130: getstatic androidx/transition/CanvasUtils.sInorderBarrierMethod : Ljava/lang/reflect/Method;
    //   133: astore_2
    //   134: aload_2
    //   135: ifnull -> 163
    //   138: aload_2
    //   139: aload_0
    //   140: iconst_0
    //   141: anewarray java/lang/Object
    //   144: invokevirtual invoke : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    //   147: pop
    //   148: goto -> 163
    //   151: new java/lang/RuntimeException
    //   154: dup
    //   155: aload_0
    //   156: invokevirtual getCause : ()Ljava/lang/Throwable;
    //   159: invokespecial <init> : (Ljava/lang/Throwable;)V
    //   162: athrow
    //   163: return
    //   164: new java/lang/IllegalStateException
    //   167: dup
    //   168: ldc 'This method doesn't work on Pie!'
    //   170: invokespecial <init> : (Ljava/lang/String;)V
    //   173: athrow
    //   174: astore_2
    //   175: goto -> 93
    //   178: astore_0
    //   179: goto -> 163
    // Exception table:
    //   from	to	target	type
    //   51	93	174	java/lang/NoSuchMethodException
    //   101	105	178	java/lang/IllegalAccessException
    //   101	105	122	java/lang/reflect/InvocationTargetException
    //   109	119	178	java/lang/IllegalAccessException
    //   109	119	122	java/lang/reflect/InvocationTargetException
    //   130	134	178	java/lang/IllegalAccessException
    //   130	134	122	java/lang/reflect/InvocationTargetException
    //   138	148	178	java/lang/IllegalAccessException
    //   138	148	122	java/lang/reflect/InvocationTargetException
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\transition\CanvasUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */