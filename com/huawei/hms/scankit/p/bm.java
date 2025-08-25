package com.huawei.hms.scankit.p;

public final class bm extends bl {
  public static final int[][] a;
  
  private static final int[] g = new int[] { 1, 1, 1, 1, 1, 1 };
  
  private final int[] h = new int[4];
  
  static {
    a = new int[][] { { 56, 52, 50, 49, 44, 38, 35, 42, 41, 37 }, { 7, 11, 13, 14, 19, 25, 28, 21, 22, 26 } };
  }
  
  private static void a(StringBuilder paramStringBuilder, int paramInt) throws e {
    for (byte b = 0; b <= 1; b++) {
      for (byte b1 = 0; b1 < 10; b1++) {
        if (paramInt == a[b][b1]) {
          paramStringBuilder.insert(0, (char)(b + 48));
          paramStringBuilder.append((char)(b1 + 48));
          return;
        } 
      } 
    } 
    throw e.a();
  }
  
  private int b(ai paramai, int[] paramArrayOfint, int paramInt, int[][] paramArrayOfint1) throws e {
    a(paramai, paramInt, paramArrayOfint);
    int j = paramArrayOfint1.length;
    float f = 0.43F;
    int i = -1;
    paramInt = 0;
    while (paramInt < j) {
      float f2 = a(paramArrayOfint, paramArrayOfint1[paramInt], 0.7F);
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
  
  public static String b(String paramString) {
    char[] arrayOfChar = new char[6];
    paramString.getChars(1, 7, arrayOfChar, 0);
    StringBuilder stringBuilder = new StringBuilder(12);
    stringBuilder.append(paramString.charAt(0));
    char c = arrayOfChar[5];
    switch (c) {
      default:
        stringBuilder.append(arrayOfChar, 0, 5);
        stringBuilder.append("0000");
        stringBuilder.append(c);
        break;
      case '4':
        stringBuilder.append(arrayOfChar, 0, 4);
        stringBuilder.append("00000");
        stringBuilder.append(arrayOfChar[4]);
        break;
      case '3':
        stringBuilder.append(arrayOfChar, 0, 3);
        stringBuilder.append("00000");
        stringBuilder.append(arrayOfChar, 3, 2);
        break;
      case '0':
      case '1':
      case '2':
        stringBuilder.append(arrayOfChar, 0, 2);
        stringBuilder.append(c);
        stringBuilder.append("0000");
        stringBuilder.append(arrayOfChar, 2, 3);
        break;
    } 
    if (paramString.length() >= 8)
      stringBuilder.append(paramString.charAt(7)); 
    return stringBuilder.toString();
  }
  
  protected int a(ai paramai, int[] paramArrayOfint, StringBuilder paramStringBuilder) throws e {
    int[] arrayOfInt = this.h;
    arrayOfInt[0] = 0;
    arrayOfInt[1] = 0;
    arrayOfInt[2] = 0;
    arrayOfInt[3] = 0;
    int k = paramai.a();
    int j = paramArrayOfint[1];
    float f1 = 10000.0F;
    byte b = 0;
    int i = 0;
    float f2 = 0.0F;
    while (true) {
      byte b1 = 0;
      if (b < 6 && j < k) {
        int n = b(paramai, arrayOfInt, j, f);
        paramStringBuilder.append((char)(n % 10 + 48));
        int m = 0;
        float f3 = 0.0F;
        while (m < (f[n]).length) {
          f3 += f[n][m];
          m++;
        } 
        float f4 = (arrayOfInt[0] + arrayOfInt[1] + arrayOfInt[2] + arrayOfInt[3]) / f3;
        f3 = f2;
        if (f4 > f2)
          f3 = f4; 
        f2 = f1;
        if (f4 < f1)
          f2 = f4; 
        int i1 = arrayOfInt.length;
        for (m = b1; m < i1; m++)
          j += arrayOfInt[m]; 
        m = i;
        if (n >= 10)
          m = i | 1 << 5 - b; 
        b++;
        f1 = f2;
        i = m;
        f2 = f3;
        continue;
      } 
      break;
    } 
    if ((f2 / f1) <= 2.89D) {
      a(paramStringBuilder, i);
      return j;
    } 
    throw e.a();
  }
  
  f a() {
    return f.m;
  }
  
  public boolean a(int paramInt1, int paramInt2, ai paramai) {
    return paramai.a(paramInt2, paramInt2 - paramInt1 + paramInt2, false, true);
  }
  
  protected boolean a(String paramString) throws e {
    return super.a(b(paramString));
  }
  
  protected int[] a(ai paramai, int paramInt) throws e {
    return a(paramai, paramInt, true, g);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bm.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */