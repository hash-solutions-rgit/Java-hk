package com.huawei.hms.scankit.p;

import java.util.Arrays;
import java.util.Map;

public final class bd extends bg {
  public static final int[][] a;
  
  private static final int[] b = new int[] { 6, 8, 10, 12, 14 };
  
  private static final int[] e = new int[] { 1, 1, 1, 1 };
  
  private static final int[][] f = new int[][] { { 1, 1, 2 }, { 1, 1, 3 } };
  
  private int c = -1;
  
  private int d = -1;
  
  static {
    a = new int[][] { 
        { 1, 1, 2, 2, 1 }, { 2, 1, 1, 1, 2 }, { 1, 2, 1, 1, 2 }, { 2, 2, 1, 1, 1 }, { 1, 1, 2, 1, 2 }, { 2, 1, 2, 1, 1 }, { 1, 2, 2, 1, 1 }, { 1, 1, 1, 2, 2 }, { 2, 1, 1, 2, 1 }, { 1, 2, 1, 2, 1 }, 
        { 1, 1, 3, 3, 1 }, { 3, 1, 1, 1, 3 }, { 1, 3, 1, 1, 3 }, { 3, 3, 1, 1, 1 }, { 1, 1, 3, 1, 3 }, { 3, 1, 3, 1, 1 }, { 1, 3, 3, 1, 1 }, { 1, 1, 1, 3, 3 }, { 3, 1, 1, 3, 1 }, { 1, 3, 1, 3, 1 } };
  }
  
  private static int a(int[] paramArrayOfint) throws e {
    int i = a.length;
    float f = 0.3F;
    byte b = 0;
    byte b1 = -1;
    while (b < i) {
      float f1;
      float f2 = a(paramArrayOfint, a[b], 0.75F);
      if (f2 < f) {
        b1 = b;
        f1 = f2;
      } else {
        f1 = f;
        if (Math.abs(f2 - f) < 1.0E-7D) {
          b1 = -1;
          f1 = f;
        } 
      } 
      b++;
      f = f1;
    } 
    if (b1 >= 0)
      return b1 % 10; 
    throw e.a();
  }
  
  private static void a(ai paramai, int paramInt1, int paramInt2, StringBuilder paramStringBuilder) throws e {
    int[] arrayOfInt2 = new int[10];
    int[] arrayOfInt3 = new int[5];
    int[] arrayOfInt1 = new int[5];
    label31: while (paramInt1 < paramInt2) {
      a(paramai, paramInt1, arrayOfInt2);
      int j = -1;
      int i = 10000;
      boolean bool = false;
      byte b;
      for (b = 0; b < 10; b++) {
        if (j <= arrayOfInt2[b])
          j = arrayOfInt2[b]; 
        if (i >= arrayOfInt2[b])
          i = arrayOfInt2[b]; 
      } 
      if (j / i <= 8) {
        for (b = 0; b < 5; b++) {
          i = b * 2;
          arrayOfInt3[b] = arrayOfInt2[i];
          arrayOfInt1[b] = arrayOfInt2[i + 1];
        } 
        paramStringBuilder.append((char)(a(arrayOfInt3) + 48));
        paramStringBuilder.append((char)(a(arrayOfInt1) + 48));
        i = paramInt1;
        b = bool;
        while (true) {
          paramInt1 = i;
          if (b < 10) {
            i += arrayOfInt2[b];
            b++;
            continue;
          } 
          continue label31;
        } 
      } 
      throw e.a();
    } 
    if (paramInt1 == paramInt2)
      return; 
    throw e.a();
  }
  
  private boolean a(ai paramai, int paramInt) {
    int j = this.c * 10;
    int k = (int)(this.d * 1.5D);
    int i = j;
    if (j < k)
      i = k; 
    while (i > 0 && --paramInt >= 0 && !paramai.a(paramInt)) {
      i--;
      paramInt--;
    } 
    return !(i != 0);
  }
  
  private int[] a(ai paramai) throws e {
    for (int i = b(paramai);; i = arrayOfInt[2]) {
      int[] arrayOfInt = b(paramai, i, e);
      this.c = (arrayOfInt[1] - arrayOfInt[0]) / 4;
      if (a(paramai, arrayOfInt[0]))
        return arrayOfInt; 
    } 
  }
  
  private static int b(ai paramai) throws e {
    int i = paramai.a();
    int j = paramai.d(0);
    if (j != i)
      return j; 
    throw e.a();
  }
  
  private int[] b(ai paramai, int paramInt, int[] paramArrayOfint) throws e {
    int n = paramArrayOfint.length;
    paramArrayOfint = new int[n];
    int k = paramai.a();
    int m = 0;
    int i = paramInt;
    boolean bool = false;
    byte b = 0;
    int j = paramInt;
    paramInt = m;
    while (j < k) {
      if (paramai.a(j) != bool) {
        if (b && b < n) {
          paramArrayOfint[b] = paramArrayOfint[b] + 1;
        } else {
          throw e.a();
        } 
      } else {
        if (b == n - 1) {
          int[] arrayOfInt = (int[])paramArrayOfint.clone();
          Arrays.sort(arrayOfInt);
          double d = (arrayOfInt[paramInt] + arrayOfInt[1]);
          if ((arrayOfInt[2] + arrayOfInt[3]) * 0.5D / d * 0.5D < 4.0D && arrayOfInt[3] * 1.0D / arrayOfInt[0] <= 3.0D) {
            arrayOfInt = new int[10];
            a(paramai, j, arrayOfInt);
            this.d = -1;
            for (paramInt = 0; paramInt < 10; paramInt++) {
              if (arrayOfInt[paramInt] > this.d)
                this.d = arrayOfInt[paramInt]; 
            } 
            return new int[] { i, j, i + paramArrayOfint[0] + paramArrayOfint[1] };
          } 
          paramInt = 0;
          i += paramArrayOfint[0] + paramArrayOfint[1];
          m = b - 1;
          System.arraycopy(paramArrayOfint, 2, paramArrayOfint, 0, m);
          paramArrayOfint[m] = 0;
          paramArrayOfint[b] = 0;
          b--;
        } else {
          b++;
        } 
        paramArrayOfint[b] = 1;
        int i1 = bool ^ true;
      } 
      j++;
    } 
    throw e.a();
  }
  
  private int[] c(ai paramai) throws e {
    try {
      paramai.i();
    } finally {
      paramai.i();
    } 
  }
  
  private int[] c(ai paramai, int paramInt, int[] paramArrayOfint) throws e {
    int n = paramArrayOfint.length;
    paramArrayOfint = new int[n];
    int m = paramai.a();
    int i = paramInt;
    paramInt = i;
    boolean bool = false;
    int k = 0;
    int j = i;
    while (j < m) {
      if (paramai.a(j) != bool) {
        if (k && k < n) {
          paramArrayOfint[k] = paramArrayOfint[k] + 1;
          i = k;
        } else {
          throw e.a();
        } 
      } else {
        if (k == n - 1) {
          if (Math.min(paramArrayOfint[0], paramArrayOfint[1]) != 0 && Math.max(paramArrayOfint[0], paramArrayOfint[1]) != 0) {
            float f1 = Math.max(paramArrayOfint[0], paramArrayOfint[1]) / Math.min(paramArrayOfint[0], paramArrayOfint[1]);
            float f2 = paramArrayOfint[2] / Math.max(paramArrayOfint[0], paramArrayOfint[1]);
            if (f1 <= 3.0F && f2 > 1.5D) {
              i = 1;
            } else {
              i = 0;
            } 
            if (i != 0)
              return new int[] { paramInt, j, paramInt + paramArrayOfint[0] + paramArrayOfint[1] }; 
            paramInt += paramArrayOfint[0] + paramArrayOfint[1];
            i = k - 1;
            System.arraycopy(paramArrayOfint, 2, paramArrayOfint, 0, i);
            paramArrayOfint[i] = 0;
            paramArrayOfint[k] = 0;
            i = k - 1;
          } else {
            throw e.a();
          } 
        } else {
          i = k + 1;
        } 
        paramArrayOfint[i] = 1;
        int i1 = bool ^ true;
      } 
      j++;
      k = i;
    } 
    throw e.a();
  }
  
  public z a(int paramInt, ai paramai, Map<h, ?> paramMap) throws e, e {
    boolean bool;
    int[] arrayOfInt2 = a(paramai);
    int[] arrayOfInt1 = c(paramai);
    StringBuilder stringBuilder = new StringBuilder(20);
    a(paramai, arrayOfInt2[1], arrayOfInt1[0], stringBuilder);
    String str = stringBuilder.toString();
    int[] arrayOfInt3 = b;
    int j = str.length();
    int k = arrayOfInt3.length;
    byte b = 0;
    int i = 0;
    while (true) {
      if (b < k) {
        int n = arrayOfInt3[b];
        if (j == n) {
          boolean bool1 = true;
          break;
        } 
        int m = i;
        if (n > i)
          m = n; 
        b++;
        i = m;
        continue;
      } 
      bool = false;
      break;
    } 
    b = bool;
    if (!bool) {
      b = bool;
      if (j > i)
        b = 1; 
    } 
    if (b != 0) {
      float f1 = arrayOfInt2[0];
      float f2 = paramInt;
      aa aa1 = new aa(f1, f2);
      aa aa2 = new aa(arrayOfInt1[1], f2);
      f f = f.i;
      return new z(str, null, new aa[] { aa1, aa2 }, f);
    } 
    throw e.a();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bd.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */