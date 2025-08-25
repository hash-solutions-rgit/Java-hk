package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import java.util.Map;

public final class fe extends fj {
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) throws WriterException {
    if (paramf == f.h)
      return super.a(paramString, paramf, paramInt1, paramInt2, paramMap); 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Can only encode EAN_13, but got ");
    stringBuilder.append(paramf);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public boolean[] a(String paramString) {
    // Byte code:
    //   0: aload_1
    //   1: invokevirtual length : ()I
    //   4: istore_2
    //   5: iload_2
    //   6: bipush #12
    //   8: if_icmpeq -> 83
    //   11: iload_2
    //   12: bipush #13
    //   14: if_icmpne -> 50
    //   17: aload_1
    //   18: invokestatic a : (Ljava/lang/CharSequence;)Z
    //   21: ifeq -> 27
    //   24: goto -> 117
    //   27: new java/lang/IllegalArgumentException
    //   30: astore_1
    //   31: aload_1
    //   32: ldc 'Contents do not pass checksum'
    //   34: invokespecial <init> : (Ljava/lang/String;)V
    //   37: aload_1
    //   38: athrow
    //   39: astore_1
    //   40: new java/lang/IllegalArgumentException
    //   43: dup
    //   44: ldc 'Illegal contents'
    //   46: invokespecial <init> : (Ljava/lang/String;)V
    //   49: athrow
    //   50: new java/lang/StringBuilder
    //   53: dup
    //   54: invokespecial <init> : ()V
    //   57: astore_1
    //   58: aload_1
    //   59: ldc 'Requested contents should be 12 or 13 digits long, but got '
    //   61: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   64: pop
    //   65: aload_1
    //   66: iload_2
    //   67: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   70: pop
    //   71: new java/lang/IllegalArgumentException
    //   74: dup
    //   75: aload_1
    //   76: invokevirtual toString : ()Ljava/lang/String;
    //   79: invokespecial <init> : (Ljava/lang/String;)V
    //   82: athrow
    //   83: aload_1
    //   84: invokestatic b : (Ljava/lang/CharSequence;)I
    //   87: istore_2
    //   88: new java/lang/StringBuilder
    //   91: dup
    //   92: invokespecial <init> : ()V
    //   95: astore #7
    //   97: aload #7
    //   99: aload_1
    //   100: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   103: pop
    //   104: aload #7
    //   106: iload_2
    //   107: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   110: pop
    //   111: aload #7
    //   113: invokevirtual toString : ()Ljava/lang/String;
    //   116: astore_1
    //   117: aload_1
    //   118: iconst_0
    //   119: invokevirtual charAt : (I)C
    //   122: bipush #10
    //   124: invokestatic digit : (CI)I
    //   127: istore_2
    //   128: getstatic com/huawei/hms/scankit/p/bb.a : [I
    //   131: iload_2
    //   132: iaload
    //   133: istore #6
    //   135: bipush #95
    //   137: newarray boolean
    //   139: astore #7
    //   141: aload #7
    //   143: iconst_0
    //   144: getstatic com/huawei/hms/scankit/p/bl.b : [I
    //   147: iconst_1
    //   148: invokestatic a : ([ZI[IZ)I
    //   151: iconst_0
    //   152: iadd
    //   153: istore_3
    //   154: iconst_1
    //   155: istore_2
    //   156: iload_2
    //   157: bipush #6
    //   159: if_icmpgt -> 220
    //   162: aload_1
    //   163: iload_2
    //   164: invokevirtual charAt : (I)C
    //   167: bipush #10
    //   169: invokestatic digit : (CI)I
    //   172: istore #5
    //   174: iload #5
    //   176: istore #4
    //   178: iload #6
    //   180: bipush #6
    //   182: iload_2
    //   183: isub
    //   184: ishr
    //   185: iconst_1
    //   186: iand
    //   187: iconst_1
    //   188: if_icmpne -> 198
    //   191: iload #5
    //   193: bipush #10
    //   195: iadd
    //   196: istore #4
    //   198: iload_3
    //   199: aload #7
    //   201: iload_3
    //   202: getstatic com/huawei/hms/scankit/p/bl.f : [[I
    //   205: iload #4
    //   207: aaload
    //   208: iconst_0
    //   209: invokestatic a : ([ZI[IZ)I
    //   212: iadd
    //   213: istore_3
    //   214: iinc #2, 1
    //   217: goto -> 156
    //   220: iload_3
    //   221: aload #7
    //   223: iload_3
    //   224: getstatic com/huawei/hms/scankit/p/bl.c : [I
    //   227: iconst_0
    //   228: invokestatic a : ([ZI[IZ)I
    //   231: iadd
    //   232: istore_2
    //   233: bipush #7
    //   235: istore_3
    //   236: iload_3
    //   237: bipush #12
    //   239: if_icmpgt -> 276
    //   242: aload_1
    //   243: iload_3
    //   244: invokevirtual charAt : (I)C
    //   247: bipush #10
    //   249: invokestatic digit : (CI)I
    //   252: istore #4
    //   254: iload_2
    //   255: aload #7
    //   257: iload_2
    //   258: getstatic com/huawei/hms/scankit/p/bl.e : [[I
    //   261: iload #4
    //   263: aaload
    //   264: iconst_1
    //   265: invokestatic a : ([ZI[IZ)I
    //   268: iadd
    //   269: istore_2
    //   270: iinc #3, 1
    //   273: goto -> 236
    //   276: aload #7
    //   278: iload_2
    //   279: getstatic com/huawei/hms/scankit/p/bl.b : [I
    //   282: iconst_1
    //   283: invokestatic a : ([ZI[IZ)I
    //   286: pop
    //   287: aload #7
    //   289: areturn
    //   290: astore_1
    //   291: new java/lang/IllegalArgumentException
    //   294: dup
    //   295: aload_1
    //   296: invokespecial <init> : (Ljava/lang/Throwable;)V
    //   299: athrow
    // Exception table:
    //   from	to	target	type
    //   17	24	39	com/huawei/hms/scankit/p/e
    //   27	39	39	com/huawei/hms/scankit/p/e
    //   83	88	290	com/huawei/hms/scankit/p/e
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fe.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */