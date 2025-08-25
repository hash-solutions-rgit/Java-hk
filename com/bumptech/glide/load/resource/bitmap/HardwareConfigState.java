package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import com.bumptech.glide.load.DecodeFormat;
import java.io.File;

final class HardwareConfigState {
  private static final File FD_SIZE_LIST = new File("/proc/self/fd");
  
  private static final int MAXIMUM_FDS_FOR_HARDWARE_CONFIGS = 700;
  
  private static final int MINIMUM_DECODES_BETWEEN_FD_CHECKS = 50;
  
  private static final int MIN_HARDWARE_DIMENSION = 128;
  
  private static volatile HardwareConfigState instance;
  
  private volatile int decodesSinceLastFdCheck;
  
  private volatile boolean isHardwareConfigAllowed = true;
  
  static HardwareConfigState getInstance() {
    // Byte code:
    //   0: getstatic com/bumptech/glide/load/resource/bitmap/HardwareConfigState.instance : Lcom/bumptech/glide/load/resource/bitmap/HardwareConfigState;
    //   3: ifnonnull -> 39
    //   6: ldc com/bumptech/glide/load/resource/bitmap/HardwareConfigState
    //   8: monitorenter
    //   9: getstatic com/bumptech/glide/load/resource/bitmap/HardwareConfigState.instance : Lcom/bumptech/glide/load/resource/bitmap/HardwareConfigState;
    //   12: ifnonnull -> 27
    //   15: new com/bumptech/glide/load/resource/bitmap/HardwareConfigState
    //   18: astore_0
    //   19: aload_0
    //   20: invokespecial <init> : ()V
    //   23: aload_0
    //   24: putstatic com/bumptech/glide/load/resource/bitmap/HardwareConfigState.instance : Lcom/bumptech/glide/load/resource/bitmap/HardwareConfigState;
    //   27: ldc com/bumptech/glide/load/resource/bitmap/HardwareConfigState
    //   29: monitorexit
    //   30: goto -> 39
    //   33: astore_0
    //   34: ldc com/bumptech/glide/load/resource/bitmap/HardwareConfigState
    //   36: monitorexit
    //   37: aload_0
    //   38: athrow
    //   39: getstatic com/bumptech/glide/load/resource/bitmap/HardwareConfigState.instance : Lcom/bumptech/glide/load/resource/bitmap/HardwareConfigState;
    //   42: areturn
    // Exception table:
    //   from	to	target	type
    //   9	27	33	finally
    //   27	30	33	finally
    //   34	37	33	finally
  }
  
  private boolean isFdSizeBelowHardwareLimit() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield decodesSinceLastFdCheck : I
    //   6: istore_1
    //   7: iconst_1
    //   8: istore_2
    //   9: iinc #1, 1
    //   12: aload_0
    //   13: iload_1
    //   14: putfield decodesSinceLastFdCheck : I
    //   17: iload_1
    //   18: bipush #50
    //   20: if_icmplt -> 115
    //   23: aload_0
    //   24: iconst_0
    //   25: putfield decodesSinceLastFdCheck : I
    //   28: getstatic com/bumptech/glide/load/resource/bitmap/HardwareConfigState.FD_SIZE_LIST : Ljava/io/File;
    //   31: invokevirtual list : ()[Ljava/lang/String;
    //   34: arraylength
    //   35: istore_1
    //   36: iload_1
    //   37: sipush #700
    //   40: if_icmpge -> 46
    //   43: goto -> 48
    //   46: iconst_0
    //   47: istore_2
    //   48: aload_0
    //   49: iload_2
    //   50: putfield isHardwareConfigAllowed : Z
    //   53: aload_0
    //   54: getfield isHardwareConfigAllowed : Z
    //   57: ifne -> 115
    //   60: ldc 'Downsampler'
    //   62: iconst_5
    //   63: invokestatic isLoggable : (Ljava/lang/String;I)Z
    //   66: ifeq -> 115
    //   69: new java/lang/StringBuilder
    //   72: astore_3
    //   73: aload_3
    //   74: invokespecial <init> : ()V
    //   77: aload_3
    //   78: ldc 'Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors '
    //   80: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   83: pop
    //   84: aload_3
    //   85: iload_1
    //   86: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   89: pop
    //   90: aload_3
    //   91: ldc ', limit '
    //   93: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   96: pop
    //   97: aload_3
    //   98: sipush #700
    //   101: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   104: pop
    //   105: ldc 'Downsampler'
    //   107: aload_3
    //   108: invokevirtual toString : ()Ljava/lang/String;
    //   111: invokestatic w : (Ljava/lang/String;Ljava/lang/String;)I
    //   114: pop
    //   115: aload_0
    //   116: getfield isHardwareConfigAllowed : Z
    //   119: istore_2
    //   120: aload_0
    //   121: monitorexit
    //   122: iload_2
    //   123: ireturn
    //   124: astore_3
    //   125: aload_0
    //   126: monitorexit
    //   127: aload_3
    //   128: athrow
    // Exception table:
    //   from	to	target	type
    //   2	7	124	finally
    //   12	17	124	finally
    //   23	36	124	finally
    //   48	115	124	finally
    //   115	120	124	finally
  }
  
  boolean setHardwareConfigIfAllowed(int paramInt1, int paramInt2, BitmapFactory.Options paramOptions, DecodeFormat paramDecodeFormat, boolean paramBoolean1, boolean paramBoolean2) {
    if (!paramBoolean1 || Build.VERSION.SDK_INT < 26 || paramBoolean2)
      return false; 
    if (paramInt1 >= 128 && paramInt2 >= 128 && isFdSizeBelowHardwareLimit()) {
      paramBoolean1 = true;
    } else {
      paramBoolean1 = false;
    } 
    if (paramBoolean1) {
      paramOptions.inPreferredConfig = Bitmap.Config.HARDWARE;
      paramOptions.inMutable = false;
    } 
    return paramBoolean1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\resource\bitmap\HardwareConfigState.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */