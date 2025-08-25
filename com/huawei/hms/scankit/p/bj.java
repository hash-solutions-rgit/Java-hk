package com.huawei.hms.scankit.p;

final class bj {
  private static final int[] a = new int[] { 24, 20, 18, 17, 12, 6, 3, 10, 9, 5 };
  
  private final int[] b = new int[4];
  
  private final StringBuilder c = new StringBuilder();
  
  private static int a(int paramInt) throws e {
    for (byte b = 0; b < 10; b++) {
      if (paramInt == a[b])
        return b; 
    } 
    throw e.a();
  }
  
  private int a(ai paramai, int[] paramArrayOfint, StringBuilder paramStringBuilder) throws e {
    int[] arrayOfInt = this.b;
    arrayOfInt[0] = 0;
    arrayOfInt[1] = 0;
    arrayOfInt[2] = 0;
    arrayOfInt[3] = 0;
    int k = paramai.a();
    int i = paramArrayOfint[1];
    byte b = 0;
    int j = 0;
    while (b < 5 && i < k) {
      int i1 = bl.a(paramai, arrayOfInt, i, bl.f);
      paramStringBuilder.append((char)(i1 % 10 + 48));
      int n = arrayOfInt.length;
      int m;
      for (m = 0; m < n; m++)
        i += arrayOfInt[m]; 
      n = j;
      if (i1 >= 10)
        n = j | 1 << 4 - b; 
      m = i;
      if (b != 4)
        m = paramai.e(paramai.d(i)); 
      b++;
      j = n;
      i = m;
    } 
    if (paramStringBuilder.length() == 5) {
      int m = a(j);
      if (a(paramStringBuilder.toString()) == m)
        return i; 
      throw e.a();
    } 
    throw e.a();
  }
  
  private static int a(CharSequence paramCharSequence) {
    int k = paramCharSequence.length();
    int j = k - 2;
    int i = 0;
    while (j >= 0) {
      i += paramCharSequence.charAt(j) - 48;
      j -= 2;
    } 
    i *= 3;
    for (j = k - 1; j >= 0; j -= 2)
      i += paramCharSequence.charAt(j) - 48; 
    return i * 3 % 10;
  }
  
  z a(int paramInt, ai paramai, int[] paramArrayOfint) throws e {
    StringBuilder stringBuilder = this.c;
    stringBuilder.setLength(0);
    int i = a(paramai, paramArrayOfint, stringBuilder);
    String str = stringBuilder.toString();
    float f1 = (paramArrayOfint[0] + paramArrayOfint[1]) / 2.0F;
    float f2 = paramInt;
    aa aa2 = new aa(f1, f2);
    aa aa1 = new aa(i, f2);
    f f = f.n;
    return new z(str, null, new aa[] { aa2, aa1 }, f);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bj.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */