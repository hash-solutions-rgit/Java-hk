package com.huawei.hms.scankit.p;

import java.io.UnsupportedEncodingException;
import java.util.Map;

public final class c {
  private static final String[] a = new String[] { 
      "CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", 
      "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", 
      "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", 
      "CTRL_DL", "CTRL_BS" };
  
  private static final String[] b = new String[] { 
      "CTRL_PS", " ", "a", "b", "c", "d", "e", "f", "g", "h", 
      "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", 
      "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", 
      "CTRL_DL", "CTRL_BS" };
  
  private static final String[] c = new String[] { 
      "CTRL_PS", " ", "\001", "\002", "\003", "\004", "\005", "\006", "\007", "\b", 
      "\t", "\n", "\013", "\f", "\r", "\033", "\034", "\035", "\036", "\037", 
      "@", "\\", "^", "_", "`", "|", "~", "", "CTRL_LL", "CTRL_UL", 
      "CTRL_PL", "CTRL_BS" };
  
  private static final String[] d = new String[] { 
      "", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", 
      "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", 
      "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", 
      "}", "CTRL_UL" };
  
  private static final String[] e = new String[] { 
      "CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", 
      "8", "9", ",", ".", "CTRL_UL", "CTRL_US" };
  
  private a f;
  
  private static byte a(boolean[] paramArrayOfboolean, int paramInt) {
    int i = paramArrayOfboolean.length - paramInt;
    if (i >= 8) {
      paramInt = a(paramArrayOfboolean, paramInt, 8);
      return (byte)paramInt;
    } 
    paramInt = a(paramArrayOfboolean, paramInt, i) << 8 - i;
    return (byte)paramInt;
  }
  
  private static int a(int paramInt, boolean paramBoolean) {
    byte b;
    if (paramBoolean) {
      b = 88;
    } else {
      b = 112;
    } 
    return (b + paramInt * 16) * paramInt;
  }
  
  private static int a(boolean[] paramArrayOfboolean, int paramInt1, int paramInt2) {
    int i = 0;
    for (int j = paramInt1; j < paramInt1 + paramInt2; j++) {
      int k = i << 1;
      i = k;
      if (paramArrayOfboolean[j])
        i = k | 0x1; 
    } 
    return i;
  }
  
  private static a a(char paramChar) {
    return (paramChar != 'B') ? ((paramChar != 'D') ? ((paramChar != 'P') ? ((paramChar != 'L') ? ((paramChar != 'M') ? a.a : a.c) : a.b) : a.e) : a.d) : a.f;
  }
  
  private static String a(a parama, int paramInt) {
    int i = null.a[parama.ordinal()];
    if (i != 1) {
      if (i != 2) {
        if (i != 3) {
          if (i != 4) {
            if (i == 5)
              return e[paramInt]; 
            throw new IllegalStateException("Bad table");
          } 
          return d[paramInt];
        } 
        return c[paramInt];
      } 
      return b[paramInt];
    } 
    return a[paramInt];
  }
  
  private static String a(boolean[] paramArrayOfboolean, Map<h, ?> paramMap) throws e {
    int k = paramArrayOfboolean.length;
    a a2 = a.a;
    a a1 = a.a;
    StringBuilder stringBuilder = new StringBuilder(20);
    boolean bool = false;
    int i = 0;
    while (i < k) {
      if (a1 == a.f) {
        if (k - i < 5)
          break; 
        int m = a(paramArrayOfboolean, i, 5);
        int i1 = i + 5;
        int n = m;
        i = i1;
        if (m == 0) {
          if (k - i1 < 11)
            break; 
          n = a(paramArrayOfboolean, i1, 11) + 31;
          i = i1 + 11;
        } 
        i1 = 0;
        m = i;
        while (true) {
          a1 = a2;
          i = m;
          if (i1 < n) {
            if (k - m < 8) {
              i = k;
              a1 = a2;
              break;
            } 
            stringBuilder.append((char)a(paramArrayOfboolean, m, 8));
            m += 8;
            i1++;
            continue;
          } 
          break;
        } 
      } else {
        byte b;
        if (a1 == a.d) {
          b = 4;
        } else {
          b = 5;
        } 
        if (k - i < b)
          break; 
        int m = a(paramArrayOfboolean, i, b);
        i += b;
        String str1 = a(a1, m);
        if (str1.startsWith("CTRL_")) {
          a a4 = a(str1.charAt(5));
          if (str1.charAt(6) == 'L') {
            a1 = a4;
          } else {
            a2 = a1;
            a1 = a4;
            continue;
          } 
        } else {
          stringBuilder.append(str1);
          a1 = a2;
        } 
      } 
      a a3 = a1;
      a2 = a1;
      a1 = a3;
    } 
    int j = stringBuilder.length();
    byte[] arrayOfByte = new byte[j];
    for (i = bool; i < j; i++)
      arrayOfByte[i] = (byte)stringBuilder.charAt(i); 
    String str = ac.a(arrayOfByte, paramMap);
    try {
      return new String(arrayOfByte, str);
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      throw e.a();
    } 
  }
  
  static byte[] a(boolean[] paramArrayOfboolean) {
    int i = (paramArrayOfboolean.length + 7) / 8;
    byte[] arrayOfByte = new byte[i];
    for (byte b = 0; b < i; b++)
      arrayOfByte[b] = a(paramArrayOfboolean, b * 8); 
    return arrayOfByte;
  }
  
  private boolean[] a(aj paramaj) {
    byte b1;
    boolean bool;
    a a1 = this.f;
    if (a1 != null && a1.c()) {
      bool = true;
    } else {
      bool = false;
    } 
    a1 = this.f;
    if (a1 != null) {
      b1 = a1.a();
    } else {
      b1 = 0;
    } 
    if (bool) {
      b2 = 11;
    } else {
      b2 = 14;
    } 
    int j = b2 + b1 * 4;
    int[] arrayOfInt = new int[j];
    boolean[] arrayOfBoolean = new boolean[a(b1, bool)];
    if (bool) {
      for (b2 = 0; b2 < j; b2++)
        arrayOfInt[b2] = b2; 
    } else {
      int m = j / 2;
      int k = (j + 1 + (m - 1) / 15 * 2) / 2;
      for (b2 = 0; b2 < m; b2++) {
        int n = b2 / 15 + b2;
        arrayOfInt[m - b2 - 1] = k - n - 1;
        arrayOfInt[m + b2] = n + k + 1;
      } 
    } 
    byte b2 = 0;
    int i = 0;
    while (b2 < b1) {
      if (bool) {
        b = 9;
      } else {
        b = 12;
      } 
      int m = (b1 - b2) * 4 + b;
      int k = b2 * 2;
      int n = j - 1 - k;
      for (byte b = 0; b < m; b++) {
        int i1 = b * 2;
        for (byte b3 = 0; b3 < 2; b3++) {
          int i2 = k + b3;
          int i4 = arrayOfInt[i2];
          int i3 = k + b;
          arrayOfBoolean[i + i1 + b3] = paramaj.a(i4, arrayOfInt[i3]);
          i3 = arrayOfInt[i3];
          i4 = n - b3;
          arrayOfBoolean[m * 2 + i + i1 + b3] = paramaj.a(i3, arrayOfInt[i4]);
          i3 = arrayOfInt[i4];
          i4 = n - b;
          arrayOfBoolean[m * 4 + i + i1 + b3] = paramaj.a(i3, arrayOfInt[i4]);
          arrayOfBoolean[m * 6 + i + i1 + b3] = paramaj.a(arrayOfInt[i4], arrayOfInt[i2]);
        } 
      } 
      i += m * 8;
      b2++;
    } 
    return arrayOfBoolean;
  }
  
  private boolean[] b(boolean[] paramArrayOfboolean) throws e {
    // Byte code:
    //   0: aload_0
    //   1: getfield f : Lcom/huawei/hms/scankit/p/a;
    //   4: astore #11
    //   6: aload #11
    //   8: ifnull -> 399
    //   11: aload #11
    //   13: invokevirtual a : ()I
    //   16: istore_3
    //   17: bipush #8
    //   19: istore_2
    //   20: iload_3
    //   21: iconst_2
    //   22: if_icmpgt -> 36
    //   25: bipush #6
    //   27: istore_2
    //   28: getstatic com/huawei/hms/scankit/p/l.c : Lcom/huawei/hms/scankit/p/l;
    //   31: astore #11
    //   33: goto -> 87
    //   36: aload_0
    //   37: getfield f : Lcom/huawei/hms/scankit/p/a;
    //   40: invokevirtual a : ()I
    //   43: bipush #8
    //   45: if_icmpgt -> 56
    //   48: getstatic com/huawei/hms/scankit/p/l.g : Lcom/huawei/hms/scankit/p/l;
    //   51: astore #11
    //   53: goto -> 87
    //   56: aload_0
    //   57: getfield f : Lcom/huawei/hms/scankit/p/a;
    //   60: invokevirtual a : ()I
    //   63: bipush #22
    //   65: if_icmpgt -> 79
    //   68: bipush #10
    //   70: istore_2
    //   71: getstatic com/huawei/hms/scankit/p/l.b : Lcom/huawei/hms/scankit/p/l;
    //   74: astore #11
    //   76: goto -> 87
    //   79: bipush #12
    //   81: istore_2
    //   82: getstatic com/huawei/hms/scankit/p/l.a : Lcom/huawei/hms/scankit/p/l;
    //   85: astore #11
    //   87: aload_0
    //   88: getfield f : Lcom/huawei/hms/scankit/p/a;
    //   91: invokevirtual b : ()I
    //   94: istore #7
    //   96: aload_1
    //   97: arraylength
    //   98: iload_2
    //   99: idiv
    //   100: istore #5
    //   102: iload #5
    //   104: iload #7
    //   106: if_icmplt -> 395
    //   109: aload_1
    //   110: arraylength
    //   111: iload_2
    //   112: irem
    //   113: istore #4
    //   115: iload #5
    //   117: newarray int
    //   119: astore #12
    //   121: iconst_0
    //   122: istore_3
    //   123: iload_3
    //   124: iload #5
    //   126: if_icmpge -> 152
    //   129: aload #12
    //   131: iload_3
    //   132: aload_1
    //   133: iload #4
    //   135: iload_2
    //   136: invokestatic a : ([ZII)I
    //   139: iastore
    //   140: iinc #3, 1
    //   143: iload #4
    //   145: iload_2
    //   146: iadd
    //   147: istore #4
    //   149: goto -> 123
    //   152: new com/huawei/hms/scankit/p/x
    //   155: astore_1
    //   156: aload_1
    //   157: aload #11
    //   159: invokespecial <init> : (Lcom/huawei/hms/scankit/p/l;)V
    //   162: aload_1
    //   163: aload #12
    //   165: iload #5
    //   167: iload #7
    //   169: isub
    //   170: invokevirtual a : ([II)V
    //   173: iconst_1
    //   174: iload_2
    //   175: ishl
    //   176: iconst_1
    //   177: isub
    //   178: istore #8
    //   180: iconst_0
    //   181: istore_3
    //   182: iconst_0
    //   183: istore #5
    //   185: iload_3
    //   186: iload #7
    //   188: if_icmpge -> 248
    //   191: aload #12
    //   193: iload_3
    //   194: iaload
    //   195: istore #6
    //   197: iload #6
    //   199: ifeq -> 244
    //   202: iload #6
    //   204: iload #8
    //   206: if_icmpeq -> 244
    //   209: iload #6
    //   211: iconst_1
    //   212: if_icmpeq -> 228
    //   215: iload #5
    //   217: istore #4
    //   219: iload #6
    //   221: iload #8
    //   223: iconst_1
    //   224: isub
    //   225: if_icmpne -> 234
    //   228: iload #5
    //   230: iconst_1
    //   231: iadd
    //   232: istore #4
    //   234: iinc #3, 1
    //   237: iload #4
    //   239: istore #5
    //   241: goto -> 185
    //   244: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   247: athrow
    //   248: iload #7
    //   250: iload_2
    //   251: imul
    //   252: iload #5
    //   254: isub
    //   255: newarray boolean
    //   257: astore_1
    //   258: iconst_0
    //   259: istore #5
    //   261: iconst_0
    //   262: istore_3
    //   263: iload #5
    //   265: iload #7
    //   267: if_icmpge -> 384
    //   270: aload #12
    //   272: iload #5
    //   274: iaload
    //   275: istore #9
    //   277: iload #9
    //   279: iconst_1
    //   280: if_icmpeq -> 345
    //   283: iload #9
    //   285: iload #8
    //   287: iconst_1
    //   288: isub
    //   289: if_icmpne -> 295
    //   292: goto -> 345
    //   295: iload_2
    //   296: iconst_1
    //   297: isub
    //   298: istore #6
    //   300: iload_3
    //   301: istore #4
    //   303: iload #4
    //   305: istore_3
    //   306: iload #6
    //   308: iflt -> 378
    //   311: iconst_1
    //   312: iload #6
    //   314: ishl
    //   315: iload #9
    //   317: iand
    //   318: ifeq -> 327
    //   321: iconst_1
    //   322: istore #10
    //   324: goto -> 330
    //   327: iconst_0
    //   328: istore #10
    //   330: aload_1
    //   331: iload #4
    //   333: iload #10
    //   335: bastore
    //   336: iinc #6, -1
    //   339: iinc #4, 1
    //   342: goto -> 303
    //   345: iload #9
    //   347: iconst_1
    //   348: if_icmple -> 357
    //   351: iconst_1
    //   352: istore #10
    //   354: goto -> 360
    //   357: iconst_0
    //   358: istore #10
    //   360: aload_1
    //   361: iload_3
    //   362: iload_3
    //   363: iload_2
    //   364: iadd
    //   365: iconst_1
    //   366: isub
    //   367: iload #10
    //   369: invokestatic fill : ([ZIIZ)V
    //   372: iload_3
    //   373: iload_2
    //   374: iconst_1
    //   375: isub
    //   376: iadd
    //   377: istore_3
    //   378: iinc #5, 1
    //   381: goto -> 263
    //   384: aload_1
    //   385: areturn
    //   386: astore_1
    //   387: aload_1
    //   388: invokevirtual getMessage : ()Ljava/lang/String;
    //   391: invokestatic a : (Ljava/lang/String;)Lcom/huawei/hms/scankit/p/e;
    //   394: athrow
    //   395: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   398: athrow
    //   399: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   402: athrow
    // Exception table:
    //   from	to	target	type
    //   152	173	386	com/huawei/hms/scankit/p/e
  }
  
  public i a(a parama, Map<h, ?> paramMap) throws e {
    this.f = parama;
    boolean[] arrayOfBoolean = b(a(parama.f()));
    i i = new i(a(arrayOfBoolean), a(arrayOfBoolean, paramMap), null, null);
    i.a(arrayOfBoolean.length);
    return i;
  }
  
  private enum a {
    a, b, c, d, e, f;
    
    private static final a[] g;
    
    static {
      a a4 = new a("UPPER", 0);
      a = a4;
      a a5 = new a("LOWER", 1);
      b = a5;
      a a6 = new a("MIXED", 2);
      c = a6;
      a a2 = new a("DIGIT", 3);
      d = a2;
      a a3 = new a("PUNCT", 4);
      e = a3;
      a a1 = new a("BINARY", 5);
      f = a1;
      g = new a[] { a4, a5, a6, a2, a3, a1 };
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */