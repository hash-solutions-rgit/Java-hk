package com.huawei.hms.scankit;

import android.graphics.Bitmap;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.dd;
import com.huawei.hms.scankit.p.dt;
import java.nio.ByteBuffer;

public class q {
  private static volatile q a;
  
  public static q a() {
    // Byte code:
    //   0: getstatic com/huawei/hms/scankit/q.a : Lcom/huawei/hms/scankit/q;
    //   3: ifnonnull -> 39
    //   6: ldc com/huawei/hms/scankit/q
    //   8: monitorenter
    //   9: getstatic com/huawei/hms/scankit/q.a : Lcom/huawei/hms/scankit/q;
    //   12: ifnonnull -> 27
    //   15: new com/huawei/hms/scankit/q
    //   18: astore_0
    //   19: aload_0
    //   20: invokespecial <init> : ()V
    //   23: aload_0
    //   24: putstatic com/huawei/hms/scankit/q.a : Lcom/huawei/hms/scankit/q;
    //   27: ldc com/huawei/hms/scankit/q
    //   29: monitorexit
    //   30: goto -> 39
    //   33: astore_0
    //   34: ldc com/huawei/hms/scankit/q
    //   36: monitorexit
    //   37: aload_0
    //   38: athrow
    //   39: getstatic com/huawei/hms/scankit/q.a : Lcom/huawei/hms/scankit/q;
    //   42: areturn
    // Exception table:
    //   from	to	target	type
    //   9	27	33	finally
    //   27	30	33	finally
    //   34	37	33	finally
  }
  
  public HmsScan[] a(Bitmap paramBitmap, int paramInt, boolean paramBoolean, dd paramdd) {
    // Byte code:
    //   0: aload #4
    //   2: ifnull -> 67
    //   5: aload #4
    //   7: ldc 'single'
    //   9: invokevirtual a : (Ljava/lang/String;)V
    //   12: aload #4
    //   14: iload_3
    //   15: aload_1
    //   16: invokevirtual getHeight : ()I
    //   19: aload_1
    //   20: invokevirtual getWidth : ()I
    //   23: imul
    //   24: invokevirtual a : (ZI)Lcom/huawei/hms/scankit/p/dd$a;
    //   27: astore #6
    //   29: aload_1
    //   30: invokevirtual getHeight : ()I
    //   33: bipush #30
    //   35: if_icmplt -> 51
    //   38: aload #6
    //   40: astore #5
    //   42: aload_1
    //   43: invokevirtual getWidth : ()I
    //   46: bipush #30
    //   48: if_icmpge -> 70
    //   51: aload #6
    //   53: sipush #-1005
    //   56: invokevirtual a : (I)Lcom/huawei/hms/scankit/p/dd$a;
    //   59: pop
    //   60: aload #6
    //   62: astore #5
    //   64: goto -> 70
    //   67: aconst_null
    //   68: astore #5
    //   70: aload_1
    //   71: new com/huawei/hms/scankit/s
    //   74: dup
    //   75: iload_2
    //   76: iload_3
    //   77: invokespecial <init> : (IZ)V
    //   80: invokestatic a : (Landroid/graphics/Bitmap;Lcom/huawei/hms/scankit/s;)[Lcom/huawei/hms/scankit/p/z;
    //   83: invokestatic a : ([Lcom/huawei/hms/scankit/p/z;)[Lcom/huawei/hms/ml/scan/HmsScan;
    //   86: astore_1
    //   87: aload #4
    //   89: ifnull -> 100
    //   92: aload #4
    //   94: aload_1
    //   95: aload #5
    //   97: invokevirtual a : ([Lcom/huawei/hms/ml/scan/HmsScan;Lcom/huawei/hms/scankit/p/dd$a;)V
    //   100: aload_1
    //   101: areturn
  }
  
  public HmsScan[] a(ByteBuffer paramByteBuffer, int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, dd paramdd) {
    dd.a a;
    if (paramdd != null) {
      paramdd.a("multi");
      int i = paramInt2 * paramInt1;
      dd.a a1 = paramdd.a(paramBoolean, i);
      if (paramInt1 < 30 || paramInt2 < 30) {
        a1.a(-1007);
        a = a1;
      } else {
        a = a1;
        if ((paramByteBuffer.array()).length < i) {
          a1.a(-1008);
          a = a1;
        } 
      } 
    } else {
      a = null;
    } 
    HmsScan[] arrayOfHmsScan = dt.a(g.a(paramByteBuffer, new s(paramInt1, paramInt2, paramInt3, true, paramBoolean)));
    if (paramdd != null)
      paramdd.a(arrayOfHmsScan, a); 
    return arrayOfHmsScan;
  }
  
  public HmsScan[] b(Bitmap paramBitmap, int paramInt, boolean paramBoolean, dd paramdd) {
    // Byte code:
    //   0: aload #4
    //   2: ifnull -> 67
    //   5: aload #4
    //   7: ldc 'multi'
    //   9: invokevirtual a : (Ljava/lang/String;)V
    //   12: aload #4
    //   14: iload_3
    //   15: aload_1
    //   16: invokevirtual getHeight : ()I
    //   19: aload_1
    //   20: invokevirtual getWidth : ()I
    //   23: imul
    //   24: invokevirtual a : (ZI)Lcom/huawei/hms/scankit/p/dd$a;
    //   27: astore #6
    //   29: aload_1
    //   30: invokevirtual getHeight : ()I
    //   33: bipush #30
    //   35: if_icmplt -> 51
    //   38: aload #6
    //   40: astore #5
    //   42: aload_1
    //   43: invokevirtual getWidth : ()I
    //   46: bipush #30
    //   48: if_icmpge -> 70
    //   51: aload #6
    //   53: sipush #-1005
    //   56: invokevirtual a : (I)Lcom/huawei/hms/scankit/p/dd$a;
    //   59: pop
    //   60: aload #6
    //   62: astore #5
    //   64: goto -> 70
    //   67: aconst_null
    //   68: astore #5
    //   70: aload_1
    //   71: new com/huawei/hms/scankit/s
    //   74: dup
    //   75: iload_2
    //   76: iload_3
    //   77: invokespecial <init> : (IZ)V
    //   80: invokestatic b : (Landroid/graphics/Bitmap;Lcom/huawei/hms/scankit/s;)[Lcom/huawei/hms/scankit/p/z;
    //   83: invokestatic a : ([Lcom/huawei/hms/scankit/p/z;)[Lcom/huawei/hms/ml/scan/HmsScan;
    //   86: astore_1
    //   87: aload #4
    //   89: ifnull -> 100
    //   92: aload #4
    //   94: aload_1
    //   95: aload #5
    //   97: invokevirtual a : ([Lcom/huawei/hms/ml/scan/HmsScan;Lcom/huawei/hms/scankit/p/dd$a;)V
    //   100: aload_1
    //   101: areturn
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\q.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */