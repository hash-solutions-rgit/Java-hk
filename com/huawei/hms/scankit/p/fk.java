package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import java.util.Map;

public final class fk extends fj {
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) throws WriterException {
    if (paramf == f.m)
      return super.a(paramString, paramf, paramInt1, paramInt2, paramMap); 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Can only encode UPC_E, but got ");
    stringBuilder.append(paramf);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public boolean[] a(String paramString) {
    // Byte code:
    //   0: aload_1
    //   1: invokevirtual length : ()I
    //   4: istore_2
    //   5: iload_2
    //   6: bipush #7
    //   8: if_icmpeq -> 83
    //   11: iload_2
    //   12: bipush #8
    //   14: if_icmpne -> 50
    //   17: aload_1
    //   18: invokestatic a : (Ljava/lang/CharSequence;)Z
    //   21: ifeq -> 27
    //   24: goto -> 120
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
    //   59: ldc 'Requested contents should be 8 digits long, but got '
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
    //   84: invokestatic b : (Ljava/lang/String;)Ljava/lang/String;
    //   87: invokestatic b : (Ljava/lang/CharSequence;)I
    //   90: istore_2
    //   91: new java/lang/StringBuilder
    //   94: dup
    //   95: invokespecial <init> : ()V
    //   98: astore #7
    //   100: aload #7
    //   102: aload_1
    //   103: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   106: pop
    //   107: aload #7
    //   109: iload_2
    //   110: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   113: pop
    //   114: aload #7
    //   116: invokevirtual toString : ()Ljava/lang/String;
    //   119: astore_1
    //   120: aload_1
    //   121: iconst_0
    //   122: invokevirtual charAt : (I)C
    //   125: bipush #10
    //   127: invokestatic digit : (CI)I
    //   130: istore_3
    //   131: iload_3
    //   132: ifeq -> 153
    //   135: iload_3
    //   136: iconst_1
    //   137: if_icmpne -> 143
    //   140: goto -> 153
    //   143: new java/lang/IllegalArgumentException
    //   146: dup
    //   147: ldc 'Number system must be 0 or 1'
    //   149: invokespecial <init> : (Ljava/lang/String;)V
    //   152: athrow
    //   153: aload_1
    //   154: bipush #7
    //   156: invokevirtual charAt : (I)C
    //   159: bipush #10
    //   161: invokestatic digit : (CI)I
    //   164: istore_2
    //   165: getstatic com/huawei/hms/scankit/p/bm.a : [[I
    //   168: iload_3
    //   169: aaload
    //   170: iload_2
    //   171: iaload
    //   172: istore #6
    //   174: bipush #51
    //   176: newarray boolean
    //   178: astore #7
    //   180: aload #7
    //   182: iconst_0
    //   183: getstatic com/huawei/hms/scankit/p/bl.b : [I
    //   186: iconst_1
    //   187: invokestatic a : ([ZI[IZ)I
    //   190: iconst_0
    //   191: iadd
    //   192: istore_3
    //   193: iconst_1
    //   194: istore_2
    //   195: iload_2
    //   196: bipush #6
    //   198: if_icmpgt -> 259
    //   201: aload_1
    //   202: iload_2
    //   203: invokevirtual charAt : (I)C
    //   206: bipush #10
    //   208: invokestatic digit : (CI)I
    //   211: istore #5
    //   213: iload #5
    //   215: istore #4
    //   217: iload #6
    //   219: bipush #6
    //   221: iload_2
    //   222: isub
    //   223: ishr
    //   224: iconst_1
    //   225: iand
    //   226: iconst_1
    //   227: if_icmpne -> 237
    //   230: iload #5
    //   232: bipush #10
    //   234: iadd
    //   235: istore #4
    //   237: iload_3
    //   238: aload #7
    //   240: iload_3
    //   241: getstatic com/huawei/hms/scankit/p/bl.f : [[I
    //   244: iload #4
    //   246: aaload
    //   247: iconst_0
    //   248: invokestatic a : ([ZI[IZ)I
    //   251: iadd
    //   252: istore_3
    //   253: iinc #2, 1
    //   256: goto -> 195
    //   259: aload #7
    //   261: iload_3
    //   262: getstatic com/huawei/hms/scankit/p/bl.d : [I
    //   265: iconst_0
    //   266: invokestatic a : ([ZI[IZ)I
    //   269: pop
    //   270: aload #7
    //   272: areturn
    //   273: astore_1
    //   274: new java/lang/IllegalArgumentException
    //   277: dup
    //   278: aload_1
    //   279: invokespecial <init> : (Ljava/lang/Throwable;)V
    //   282: athrow
    // Exception table:
    //   from	to	target	type
    //   17	24	39	com/huawei/hms/scankit/p/e
    //   27	39	39	com/huawei/hms/scankit/p/e
    //   83	91	273	com/huawei/hms/scankit/p/e
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fk.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */