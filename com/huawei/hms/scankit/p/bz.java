package com.huawei.hms.scankit.p;

final class bz {
  private static final float[][] a = new float[ca.a.length][8];
  
  static {
    for (byte b = 0; b < ca.a.length; b++) {
      int j = ca.a[b];
      int i = j & 0x1;
      byte b1 = 0;
      while (b1 < 8) {
        float f = 0.0F;
        while (true) {
          int k = j & 0x1;
          if (k == i) {
            f++;
            j >>= 1;
            continue;
          } 
          a[b][8 - b1 - 1] = f / 17.0F;
          b1++;
          i = k;
        } 
      } 
    } 
  }
  
  static int a(int[] paramArrayOfint) {
    int i = c(b(paramArrayOfint));
    return (i != -1) ? i : e(paramArrayOfint);
  }
  
  private static int[] b(int[] paramArrayOfint) {
    float f = r.a(paramArrayOfint);
    int[] arrayOfInt = new int[8];
    byte b = 0;
    int j = 0;
    int i;
    for (i = 0; b < 17; i = k) {
      float f1 = f / 34.0F;
      float f2 = b * f / 17.0F;
      int m = j;
      int k = i;
      if ((paramArrayOfint[i] + j) <= f1 + f2) {
        m = j + paramArrayOfint[i];
        k = i + 1;
      } 
      arrayOfInt[k] = arrayOfInt[k] + 1;
      b++;
      j = m;
    } 
    return arrayOfInt;
  }
  
  private static int c(int[] paramArrayOfint) {
    int j = d(paramArrayOfint);
    int i = j;
    if (ca.a(j) == -1)
      i = -1; 
    return i;
  }
  
  private static int d(int[] paramArrayOfint) {
    long l = 0L;
    for (byte b = 0; b < paramArrayOfint.length; b++) {
      for (byte b1 = 0; b1 < paramArrayOfint[b]; b1++) {
        boolean bool = true;
        if (b % 2 != 0)
          bool = false; 
        l = l << 1L | bool;
      } 
    } 
    return (int)l;
  }
  
  private static int e(int[] paramArrayOfint) {
    int i = r.a(paramArrayOfint);
    float[] arrayOfFloat = new float[8];
    if (i > 1)
      for (byte b1 = 0; b1 < 8; b1++)
        arrayOfFloat[b1] = paramArrayOfint[b1] / i;  
    float f = Float.MAX_VALUE;
    i = -1;
    byte b = 0;
    while (true) {
      float[][] arrayOfFloat1 = a;
      if (b < arrayOfFloat1.length) {
        float f2;
        float f1 = 0.0F;
        float[] arrayOfFloat2 = arrayOfFloat1[b];
        byte b1 = 0;
        while (true) {
          f2 = f1;
          if (b1 < 8) {
            f2 = arrayOfFloat2[b1] - arrayOfFloat[b1];
            f1 += f2 * f2;
            if (f1 >= f) {
              f2 = f1;
              break;
            } 
            b1++;
            continue;
          } 
          break;
        } 
        f1 = f;
        if (f2 < f) {
          i = ca.a[b];
          f1 = f2;
        } 
        b++;
        f = f1;
        continue;
      } 
      return i;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bz.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */