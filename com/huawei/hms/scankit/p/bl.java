package com.huawei.hms.scankit.p;

import java.util.Arrays;
import java.util.Map;

public abstract class bl extends bg {
  public static final int[] b = new int[] { 1, 1, 1 };
  
  public static final int[] c = new int[] { 1, 1, 1, 1, 1 };
  
  public static final int[] d = new int[] { 1, 1, 1, 1, 1, 1 };
  
  public static final int[][] e;
  
  public static final int[][] f;
  
  private final StringBuilder a = new StringBuilder(20);
  
  private final bk g = new bk();
  
  static {
    byte b = 10;
    int[][] arrayOfInt2 = new int[10][];
    (new int[4])[0] = 3;
    (new int[4])[1] = 2;
    (new int[4])[2] = 1;
    (new int[4])[3] = 1;
    arrayOfInt2[0] = new int[4];
    (new int[4])[0] = 2;
    (new int[4])[1] = 2;
    (new int[4])[2] = 2;
    (new int[4])[3] = 1;
    arrayOfInt2[1] = new int[4];
    (new int[4])[0] = 2;
    (new int[4])[1] = 1;
    (new int[4])[2] = 2;
    (new int[4])[3] = 2;
    arrayOfInt2[2] = new int[4];
    (new int[4])[0] = 1;
    (new int[4])[1] = 4;
    (new int[4])[2] = 1;
    (new int[4])[3] = 1;
    arrayOfInt2[3] = new int[4];
    (new int[4])[0] = 1;
    (new int[4])[1] = 1;
    (new int[4])[2] = 3;
    (new int[4])[3] = 2;
    arrayOfInt2[4] = new int[4];
    (new int[4])[0] = 1;
    (new int[4])[1] = 2;
    (new int[4])[2] = 3;
    (new int[4])[3] = 1;
    arrayOfInt2[5] = new int[4];
    (new int[4])[0] = 1;
    (new int[4])[1] = 1;
    (new int[4])[2] = 1;
    (new int[4])[3] = 4;
    arrayOfInt2[6] = new int[4];
    (new int[4])[0] = 1;
    (new int[4])[1] = 3;
    (new int[4])[2] = 1;
    (new int[4])[3] = 2;
    arrayOfInt2[7] = new int[4];
    (new int[4])[0] = 1;
    (new int[4])[1] = 2;
    (new int[4])[2] = 1;
    (new int[4])[3] = 3;
    arrayOfInt2[8] = new int[4];
    (new int[4])[0] = 3;
    (new int[4])[1] = 1;
    (new int[4])[2] = 1;
    (new int[4])[3] = 2;
    arrayOfInt2[9] = new int[4];
    e = arrayOfInt2;
    int[][] arrayOfInt1 = new int[20][];
    f = arrayOfInt1;
    System.arraycopy(arrayOfInt2, 0, arrayOfInt1, 0, 10);
    while (b < 20) {
      int[] arrayOfInt4 = e[b - 10];
      int[] arrayOfInt3 = new int[arrayOfInt4.length];
      for (byte b1 = 0; b1 < arrayOfInt4.length; b1++)
        arrayOfInt3[b1] = arrayOfInt4[arrayOfInt4.length - b1 - 1]; 
      f[b] = arrayOfInt3;
      b++;
    } 
  }
  
  static int a(ai paramai, int[] paramArrayOfint, int paramInt, int[][] paramArrayOfint1) throws e {
    a(paramai, paramInt, paramArrayOfint);
    int j = paramArrayOfint1.length;
    float f = 0.46F;
    int i = -1;
    paramInt = 0;
    while (paramInt < j) {
      float f2 = a(paramArrayOfint, paramArrayOfint1[paramInt], 0.8F);
      float f1 = f;
      if (f2 < f) {
        i = paramInt;
        f1 = f2;
      } 
      paramInt++;
      f = f1;
    } 
    if (i >= 0)
      return i; 
    throw e.a();
  }
  
  public static boolean a(CharSequence paramCharSequence) throws e {
    int i = paramCharSequence.length();
    boolean bool = false;
    if (i == 0)
      return false; 
    int j = i - 1;
    i = Character.digit(paramCharSequence.charAt(j), 10);
    if (b(paramCharSequence.subSequence(0, j)) == i)
      bool = true; 
    return bool;
  }
  
  static int[] a(ai paramai) throws e {
    int[] arrayOfInt2 = new int[b.length];
    int[] arrayOfInt1 = null;
    boolean bool = false;
    int i = 0;
    while (!bool) {
      arrayOfInt1 = b;
      Arrays.fill(arrayOfInt2, 0, arrayOfInt1.length, 0);
      arrayOfInt1 = a(paramai, i, false, arrayOfInt1, arrayOfInt2);
      int k = arrayOfInt1[0];
      i = arrayOfInt1[1];
      int j = k - i - k;
      if (j >= 0)
        bool = paramai.a(j, k, false, true); 
    } 
    return arrayOfInt1;
  }
  
  static int[] a(ai paramai, int paramInt, boolean paramBoolean, int[] paramArrayOfint) throws e {
    return a(paramai, paramInt, paramBoolean, paramArrayOfint, new int[paramArrayOfint.length]);
  }
  
  private static int[] a(ai paramai, int paramInt, boolean paramBoolean, int[] paramArrayOfint1, int[] paramArrayOfint2) throws e {
    int m = paramai.a();
    if (paramBoolean) {
      paramInt = paramai.e(paramInt);
    } else {
      paramInt = paramai.d(paramInt);
    } 
    int n = paramArrayOfint1.length;
    int k = 0;
    int i = paramInt;
    int j = paramInt;
    paramInt = k;
    while (j < m) {
      if (paramai.a(j) != paramBoolean) {
        if (paramInt >= 0 && paramInt < paramArrayOfint2.length) {
          paramArrayOfint2[paramInt] = paramArrayOfint2[paramInt] + 1;
        } else {
          throw e.a();
        } 
      } else {
        if (paramInt == n - 1) {
          if (a(paramArrayOfint2, paramArrayOfint1, 0.8F) < 0.46F)
            return new int[] { i, j }; 
          i += paramArrayOfint2[0] + paramArrayOfint2[1];
          k = paramInt - 1;
          System.arraycopy(paramArrayOfint2, 2, paramArrayOfint2, 0, k);
          paramArrayOfint2[k] = 0;
          paramArrayOfint2[paramInt] = 0;
          paramInt--;
        } else {
          paramInt++;
        } 
        paramArrayOfint2[paramInt] = 1;
        int i1 = paramBoolean ^ true;
      } 
      j++;
    } 
    throw e.a();
  }
  
  public static int b(CharSequence paramCharSequence) throws e {
    int k = paramCharSequence.length();
    int j = k - 1;
    int i = 0;
    while (j >= 0) {
      int m = paramCharSequence.charAt(j) - 48;
      if (m >= 0 && m <= 9) {
        i += m;
        j -= 2;
        continue;
      } 
      throw e.a();
    } 
    j = i * 3;
    i = k - 2;
    while (i >= 0) {
      k = paramCharSequence.charAt(i) - 48;
      if (k >= 0 && k <= 9) {
        j += k;
        i -= 2;
        continue;
      } 
      throw e.a();
    } 
    return (1000 - j) % 10;
  }
  
  protected abstract int a(ai paramai, int[] paramArrayOfint, StringBuilder paramStringBuilder) throws e;
  
  abstract f a();
  
  public z a(int paramInt, ai paramai, Map<h, ?> paramMap) throws e {
    return a(paramInt, paramai, a(paramai), paramMap);
  }
  
  public z a(int paramInt, ai paramai, int[] paramArrayOfint, Map<h, ?> paramMap) throws e {
    ab ab;
    ai ai1 = null;
    if (paramMap == null) {
      ab = null;
    } else {
      ab = (ab)paramMap.get(h.h);
    } 
    boolean bool = true;
    if (ab != null)
      ab.a(new aa((paramArrayOfint[0] + paramArrayOfint[1]) / 2.0F, paramInt)); 
    StringBuilder stringBuilder = this.a;
    stringBuilder.setLength(0);
    int i = a(paramai, paramArrayOfint, stringBuilder);
    if (ab != null)
      ab.a(new aa(i, paramInt)); 
    int[] arrayOfInt = a(paramai, i);
    if (ab != null)
      ab.a(new aa((arrayOfInt[0] + arrayOfInt[1]) / 2.0F, paramInt)); 
    i = arrayOfInt[1];
    if (i - arrayOfInt[0] + i < paramai.a() && a(arrayOfInt[0], i, paramai)) {
      String str = stringBuilder.toString();
      if (str.length() >= 8) {
        if (a(str)) {
          int[] arrayOfInt1;
          float f2 = paramArrayOfint[0];
          float f1 = arrayOfInt[1];
          f f = a();
          float f3 = paramInt;
          z z = new z(str, null, new aa[] { new aa(f2, f3), new aa(f1, f3) }f);
          try {
            z z1 = this.g.a(paramInt, paramai, arrayOfInt[1]);
            z.a(z1.f());
            paramInt = z1.d().length();
          } catch (e e) {
            paramInt = 0;
          } 
          if (paramMap == null) {
            paramai = ai1;
          } else {
            arrayOfInt1 = (int[])paramMap.get(h.i);
          } 
          if (arrayOfInt1 != null) {
            int j = arrayOfInt1.length;
            i = 0;
            while (true) {
              if (i < j) {
                if (paramInt == arrayOfInt1[i]) {
                  paramInt = bool;
                  break;
                } 
                i++;
                continue;
              } 
              paramInt = 0;
              break;
            } 
            if (paramInt == 0)
              throw e.a(); 
          } 
          return z;
        } 
        throw e.a();
      } 
      throw e.a();
    } 
    throw e.a();
  }
  
  abstract boolean a(int paramInt1, int paramInt2, ai paramai);
  
  boolean a(String paramString) throws e {
    return a(paramString);
  }
  
  int[] a(ai paramai, int paramInt) throws e {
    return a(paramai, paramInt, false, b);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bl.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */