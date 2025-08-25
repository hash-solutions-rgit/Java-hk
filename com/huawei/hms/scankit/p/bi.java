package com.huawei.hms.scankit.p;

final class bi {
  private final int[] a = new int[4];
  
  private final StringBuilder b = new StringBuilder();
  
  private int a(ai paramai, int[] paramArrayOfint, StringBuilder paramStringBuilder) throws e {
    int[] arrayOfInt = this.a;
    arrayOfInt[0] = 0;
    arrayOfInt[1] = 0;
    arrayOfInt[2] = 0;
    arrayOfInt[3] = 0;
    int k = paramai.a();
    int i = paramArrayOfint[1];
    byte b = 0;
    int j = 0;
    while (b < 2 && i < k) {
      int i1 = bl.a(paramai, arrayOfInt, i, bl.f);
      paramStringBuilder.append((char)(i1 % 10 + 48));
      int n = arrayOfInt.length;
      int m;
      for (m = 0; m < n; m++)
        i += arrayOfInt[m]; 
      n = j;
      if (i1 >= 10)
        n = j | 1 << 1 - b; 
      m = i;
      if (b != 1)
        m = paramai.e(paramai.d(i)); 
      b++;
      j = n;
      i = m;
    } 
    if (paramStringBuilder.length() == 2)
      try {
        if (Integer.parseInt(paramStringBuilder.toString()) % 4 == j)
          return i; 
        throw e.a();
      } catch (NumberFormatException numberFormatException) {
        throw e.a();
      }  
    throw e.a();
  }
  
  z a(int paramInt, ai paramai, int[] paramArrayOfint) throws e {
    StringBuilder stringBuilder = this.b;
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


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bi.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */