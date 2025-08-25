package com.huawei.hms.scankit.p;

import java.util.Arrays;
import java.util.Map;

public final class az extends bg {
  public static final int[] a = new int[] { 
      52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 
      265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 
      259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 
      385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 
      162, 138, 42 };
  
  private final boolean b;
  
  private final boolean c;
  
  private final StringBuilder d;
  
  private final int[] e;
  
  public az() {
    this(false);
  }
  
  public az(boolean paramBoolean) {
    this(paramBoolean, false);
  }
  
  public az(boolean paramBoolean1, boolean paramBoolean2) {
    this.b = paramBoolean1;
    this.c = paramBoolean2;
    this.d = new StringBuilder(20);
    this.e = new int[9];
  }
  
  private static char a(int paramInt) throws e {
    byte b = 0;
    while (true) {
      int[] arrayOfInt = a;
      if (b < arrayOfInt.length) {
        if (arrayOfInt[b] == paramInt)
          return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(b); 
        b++;
        continue;
      } 
      if (paramInt == 148)
        return '*'; 
      throw e.a();
    } 
  }
  
  private static int a(int[] paramArrayOfint) {
    int m = paramArrayOfint.length;
    boolean bool = false;
    int k = Integer.MAX_VALUE;
    int i = 0;
    int j = 0;
    while (i < m) {
      int i1 = paramArrayOfint[i];
      int n = k;
      if (i1 < k)
        n = i1; 
      k = j;
      if (i1 > j)
        k = i1; 
      i++;
      j = k;
      k = n;
    } 
    if (j / k > 6)
      return -1; 
    for (j = 0;; j = i) {
      int i2 = paramArrayOfint.length;
      i = Integer.MAX_VALUE;
      int i1 = 0;
      while (i1 < i2) {
        k = paramArrayOfint[i1];
        int i3 = i;
        if (k < i) {
          i3 = i;
          if (k > j)
            i3 = k; 
        } 
        i1++;
        i = i3;
      } 
      i2 = 0;
      k = 0;
      j = k;
      int n = j;
      i1 = j;
      j = k;
      k = i2;
      while (k < m) {
        int i5 = paramArrayOfint[k];
        int i4 = j;
        int i3 = i1;
        i2 = n;
        if (i5 > i) {
          i3 = i1 | 1 << m - 1 - k;
          i4 = j + 1;
          i2 = n + i5;
        } 
        k++;
        j = i4;
        i1 = i3;
        n = i2;
      } 
      if (j == 3) {
        k = j;
        i2 = bool;
        while (i2 < m && k > 0) {
          int i3 = paramArrayOfint[i2];
          j = k;
          if (i3 > i) {
            j = k - 1;
            if (i3 * 2 >= n)
              return -1; 
          } 
          i2++;
          k = j;
        } 
        return i1;
      } 
      if (j <= 3)
        return -1; 
    } 
  }
  
  private static String a(CharSequence paramCharSequence) throws e {
    // Byte code:
    //   0: aload_0
    //   1: invokeinterface length : ()I
    //   6: istore #4
    //   8: new java/lang/StringBuilder
    //   11: dup
    //   12: iload #4
    //   14: invokespecial <init> : (I)V
    //   17: astore #5
    //   19: iconst_0
    //   20: istore_2
    //   21: iload_2
    //   22: iload #4
    //   24: if_icmpge -> 342
    //   27: aload_0
    //   28: iload_2
    //   29: invokeinterface charAt : (I)C
    //   34: istore_1
    //   35: iload_1
    //   36: bipush #43
    //   38: if_icmpeq -> 72
    //   41: iload_1
    //   42: bipush #36
    //   44: if_icmpeq -> 72
    //   47: iload_1
    //   48: bipush #37
    //   50: if_icmpeq -> 72
    //   53: iload_1
    //   54: bipush #47
    //   56: if_icmpne -> 62
    //   59: goto -> 72
    //   62: aload #5
    //   64: iload_1
    //   65: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   68: pop
    //   69: goto -> 332
    //   72: iload_2
    //   73: iconst_1
    //   74: iadd
    //   75: istore_3
    //   76: aload_0
    //   77: iload_3
    //   78: invokeinterface charAt : (I)C
    //   83: istore_2
    //   84: iload_1
    //   85: bipush #36
    //   87: if_icmpeq -> 305
    //   90: iload_1
    //   91: bipush #37
    //   93: if_icmpeq -> 169
    //   96: iload_1
    //   97: bipush #43
    //   99: if_icmpeq -> 147
    //   102: iload_1
    //   103: bipush #47
    //   105: if_icmpeq -> 113
    //   108: iconst_0
    //   109: istore_1
    //   110: goto -> 323
    //   113: iload_2
    //   114: bipush #65
    //   116: if_icmplt -> 131
    //   119: iload_2
    //   120: bipush #79
    //   122: if_icmpgt -> 131
    //   125: iinc #2, -32
    //   128: goto -> 320
    //   131: iload_2
    //   132: bipush #90
    //   134: if_icmpne -> 143
    //   137: bipush #58
    //   139: istore_1
    //   140: goto -> 323
    //   143: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   146: athrow
    //   147: iload_2
    //   148: bipush #65
    //   150: if_icmplt -> 165
    //   153: iload_2
    //   154: bipush #90
    //   156: if_icmpgt -> 165
    //   159: iinc #2, 32
    //   162: goto -> 320
    //   165: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   168: athrow
    //   169: iload_2
    //   170: bipush #65
    //   172: if_icmplt -> 187
    //   175: iload_2
    //   176: bipush #69
    //   178: if_icmpgt -> 187
    //   181: iinc #2, -38
    //   184: goto -> 320
    //   187: iload_2
    //   188: bipush #70
    //   190: if_icmplt -> 205
    //   193: iload_2
    //   194: bipush #74
    //   196: if_icmpgt -> 205
    //   199: iinc #2, -11
    //   202: goto -> 320
    //   205: iload_2
    //   206: bipush #75
    //   208: if_icmplt -> 223
    //   211: iload_2
    //   212: bipush #79
    //   214: if_icmpgt -> 223
    //   217: iinc #2, 16
    //   220: goto -> 320
    //   223: iload_2
    //   224: bipush #80
    //   226: if_icmplt -> 241
    //   229: iload_2
    //   230: bipush #84
    //   232: if_icmpgt -> 241
    //   235: iinc #2, 43
    //   238: goto -> 320
    //   241: iload_2
    //   242: bipush #85
    //   244: if_icmpne -> 250
    //   247: goto -> 108
    //   250: iload_2
    //   251: bipush #86
    //   253: if_icmpne -> 262
    //   256: bipush #64
    //   258: istore_1
    //   259: goto -> 323
    //   262: iload_2
    //   263: bipush #87
    //   265: if_icmpne -> 274
    //   268: bipush #96
    //   270: istore_1
    //   271: goto -> 323
    //   274: iload_2
    //   275: bipush #88
    //   277: if_icmpeq -> 299
    //   280: iload_2
    //   281: bipush #89
    //   283: if_icmpeq -> 299
    //   286: iload_2
    //   287: bipush #90
    //   289: if_icmpne -> 295
    //   292: goto -> 299
    //   295: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   298: athrow
    //   299: bipush #127
    //   301: istore_1
    //   302: goto -> 323
    //   305: iload_2
    //   306: bipush #65
    //   308: if_icmplt -> 338
    //   311: iload_2
    //   312: bipush #90
    //   314: if_icmpgt -> 338
    //   317: iinc #2, -64
    //   320: iload_2
    //   321: i2c
    //   322: istore_1
    //   323: aload #5
    //   325: iload_1
    //   326: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   329: pop
    //   330: iload_3
    //   331: istore_2
    //   332: iinc #2, 1
    //   335: goto -> 21
    //   338: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   341: athrow
    //   342: aload #5
    //   344: invokevirtual toString : ()Ljava/lang/String;
    //   347: areturn
  }
  
  private static int[] a(ai paramai, int[] paramArrayOfint) throws e {
    int k = paramai.a();
    int j = paramai.d(0);
    int m = paramArrayOfint.length;
    boolean bool = false;
    byte b = 0;
    int i = j;
    while (j < k) {
      if (paramai.a(j) != bool) {
        if (b && b < paramArrayOfint.length) {
          paramArrayOfint[b] = paramArrayOfint[b] + 1;
        } else {
          throw e.a();
        } 
      } else {
        if (b == m - 1) {
          if (a(paramArrayOfint) == 148 && paramai.a(Math.max(0, i - (j - i) / 5), i, false, true))
            return new int[] { i, j }; 
          i += paramArrayOfint[0] + paramArrayOfint[1];
          int i1 = b - 1;
          System.arraycopy(paramArrayOfint, 2, paramArrayOfint, 0, i1);
          paramArrayOfint[i1] = 0;
          paramArrayOfint[b] = 0;
          b--;
        } else {
          b++;
        } 
        paramArrayOfint[b] = 1;
        int n = bool ^ true;
      } 
      j++;
    } 
    throw e.a();
  }
  
  public z a(int paramInt, ai paramai, Map<h, ?> paramMap) throws e, e, e {
    int[] arrayOfInt2 = this.e;
    Arrays.fill(arrayOfInt2, 0);
    StringBuilder stringBuilder = this.d;
    stringBuilder.setLength(0);
    int[] arrayOfInt1 = a(paramai, arrayOfInt2);
    int i = paramai.d(arrayOfInt1[1]);
    int j = paramai.a();
    while (true) {
      a(paramai, i, arrayOfInt2);
      int k = a(arrayOfInt2);
      if (k >= 0) {
        char c = a(k);
        stringBuilder.append(c);
        int n = arrayOfInt2.length;
        k = 0;
        int m = i;
        while (k < n) {
          m += arrayOfInt2[k];
          k++;
        } 
        n = paramai.d(m);
        if (c == '*') {
          stringBuilder.setLength(stringBuilder.length() - 1);
          int i1 = arrayOfInt2.length;
          m = 0;
          k = 0;
          while (m < i1) {
            k += arrayOfInt2[m];
            m++;
          } 
          if (n == j || (n - i - k) * 5 >= k) {
            if (this.b) {
              j = stringBuilder.length() - 1;
              m = 0;
              n = 0;
              while (m < j) {
                n += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.d.charAt(m));
                m++;
              } 
              if (stringBuilder.charAt(j) == "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(n % 43)) {
                stringBuilder.setLength(j);
              } else {
                throw e.a();
              } 
            } 
            if (stringBuilder.length() != 0) {
              String str;
              if (this.c) {
                str = a(stringBuilder);
              } else {
                str = stringBuilder.toString();
              } 
              float f2 = arrayOfInt1[0];
              float f1 = (i + k);
              float f3 = paramInt;
              aa aa2 = new aa(f2, f3);
              aa aa1 = new aa(f1, f3);
              f f = f.c;
              return new z(str, null, new aa[] { aa2, aa1 }, f);
            } 
            throw e.a();
          } 
          throw e.a();
        } 
        i = n;
        continue;
      } 
      throw e.a();
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\az.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */