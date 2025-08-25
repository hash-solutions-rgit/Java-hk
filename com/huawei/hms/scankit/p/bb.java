package com.huawei.hms.scankit.p;

public final class bb extends bl {
  public static final int[] a = new int[] { 0, 11, 13, 14, 19, 25, 28, 21, 22, 26 };
  
  private final int[] g = new int[4];
  
  private static void a(StringBuilder paramStringBuilder, int paramInt) throws e {
    for (byte b = 0; b < 10; b++) {
      if (paramInt == a[b]) {
        paramStringBuilder.insert(0, (char)(b + 48));
        return;
      } 
    } 
    throw e.a();
  }
  
  protected int a(ai paramai, int[] paramArrayOfint, StringBuilder paramStringBuilder) throws e {
    int[] arrayOfInt = this.g;
    arrayOfInt[0] = 0;
    arrayOfInt[1] = 0;
    arrayOfInt[2] = 0;
    arrayOfInt[3] = 0;
    int m = paramai.a();
    int k = paramArrayOfint[1];
    int j = 0;
    int i;
    for (i = 0; j < 6 && k < m; i = n) {
      int i1 = a(paramai, arrayOfInt, k, f);
      paramStringBuilder.append((char)(i1 % 10 + 48));
      int i2 = arrayOfInt.length;
      int n;
      for (n = 0; n < i2; n++)
        k += arrayOfInt[n]; 
      n = i;
      if (i1 >= 10)
        n = i | 1 << 5 - j; 
      j++;
    } 
    a(paramStringBuilder, i);
    j = a(paramai, k, true, c)[1];
    for (i = 0; i < 6 && j < m; i++) {
      paramStringBuilder.append((char)(a(paramai, arrayOfInt, j, e) + 48));
      int n = arrayOfInt.length;
      for (k = 0; k < n; k++)
        j += arrayOfInt[k]; 
    } 
    return j;
  }
  
  f a() {
    return f.h;
  }
  
  boolean a(int paramInt1, int paramInt2, ai paramai) {
    return paramai.a(paramInt2, paramInt2 - paramInt1 + paramInt2, false, false);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bb.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */