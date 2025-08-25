package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import java.util.Map;

public final class ff extends fj {
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) throws WriterException {
    if (paramf == f.g)
      return super.a(paramString, paramf, paramInt1, paramInt2, paramMap); 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Can only encode EAN_8, but got ");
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
    //   84: invokestatic b : (Ljava/lang/CharSequence;)I
    //   87: istore_2
    //   88: new java/lang/StringBuilder
    //   91: dup
    //   92: invokespecial <init> : ()V
    //   95: astore #5
    //   97: aload #5
    //   99: aload_1
    //   100: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   103: pop
    //   104: aload #5
    //   106: iload_2
    //   107: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   110: pop
    //   111: aload #5
    //   113: invokevirtual toString : ()Ljava/lang/String;
    //   116: astore_1
    //   117: bipush #67
    //   119: newarray boolean
    //   121: astore #5
    //   123: aload #5
    //   125: iconst_0
    //   126: getstatic com/huawei/hms/scankit/p/bl.b : [I
    //   129: iconst_1
    //   130: invokestatic a : ([ZI[IZ)I
    //   133: iconst_0
    //   134: iadd
    //   135: istore_3
    //   136: iconst_0
    //   137: istore_2
    //   138: iload_2
    //   139: iconst_3
    //   140: if_icmpgt -> 177
    //   143: aload_1
    //   144: iload_2
    //   145: invokevirtual charAt : (I)C
    //   148: bipush #10
    //   150: invokestatic digit : (CI)I
    //   153: istore #4
    //   155: iload_3
    //   156: aload #5
    //   158: iload_3
    //   159: getstatic com/huawei/hms/scankit/p/bl.e : [[I
    //   162: iload #4
    //   164: aaload
    //   165: iconst_0
    //   166: invokestatic a : ([ZI[IZ)I
    //   169: iadd
    //   170: istore_3
    //   171: iinc #2, 1
    //   174: goto -> 138
    //   177: iload_3
    //   178: aload #5
    //   180: iload_3
    //   181: getstatic com/huawei/hms/scankit/p/bl.c : [I
    //   184: iconst_0
    //   185: invokestatic a : ([ZI[IZ)I
    //   188: iadd
    //   189: istore_3
    //   190: iconst_4
    //   191: istore_2
    //   192: iload_2
    //   193: bipush #7
    //   195: if_icmpgt -> 232
    //   198: aload_1
    //   199: iload_2
    //   200: invokevirtual charAt : (I)C
    //   203: bipush #10
    //   205: invokestatic digit : (CI)I
    //   208: istore #4
    //   210: iload_3
    //   211: aload #5
    //   213: iload_3
    //   214: getstatic com/huawei/hms/scankit/p/bl.e : [[I
    //   217: iload #4
    //   219: aaload
    //   220: iconst_1
    //   221: invokestatic a : ([ZI[IZ)I
    //   224: iadd
    //   225: istore_3
    //   226: iinc #2, 1
    //   229: goto -> 192
    //   232: aload #5
    //   234: iload_3
    //   235: getstatic com/huawei/hms/scankit/p/bl.b : [I
    //   238: iconst_1
    //   239: invokestatic a : ([ZI[IZ)I
    //   242: pop
    //   243: aload #5
    //   245: areturn
    //   246: astore_1
    //   247: new java/lang/IllegalArgumentException
    //   250: dup
    //   251: aload_1
    //   252: invokespecial <init> : (Ljava/lang/Throwable;)V
    //   255: athrow
    // Exception table:
    //   from	to	target	type
    //   17	24	39	com/huawei/hms/scankit/p/e
    //   27	39	39	com/huawei/hms/scankit/p/e
    //   83	88	246	com/huawei/hms/scankit/p/e
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ff.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */