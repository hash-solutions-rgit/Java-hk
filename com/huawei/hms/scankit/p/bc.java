package com.huawei.hms.scankit.p;

public final class bc extends bl {
  private final int[] a = new int[4];
  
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
  
  protected int a(ai paramai, int[] paramArrayOfint, StringBuilder paramStringBuilder) throws e {
    int[] arrayOfInt = this.a;
    arrayOfInt[0] = 0;
    arrayOfInt[1] = 0;
    arrayOfInt[2] = 0;
    arrayOfInt[3] = 0;
    int j = paramai.a();
    int i = paramArrayOfint[1];
    byte b;
    for (b = 0; b < 4 && i < j; b++) {
      paramStringBuilder.append((char)(b(paramai, arrayOfInt, i, e) + 48));
      int k = arrayOfInt.length;
      for (byte b1 = 0; b1 < k; b1++)
        i += arrayOfInt[b1]; 
    } 
    i = a(paramai, i, true, c)[1];
    for (b = 0; b < 4 && i < j; b++) {
      paramStringBuilder.append((char)(b(paramai, arrayOfInt, i, e) + 48));
      int k = arrayOfInt.length;
      for (byte b1 = 0; b1 < k; b1++)
        i += arrayOfInt[b1]; 
    } 
    return i;
  }
  
  f a() {
    return f.g;
  }
  
  public boolean a(int paramInt1, int paramInt2, ai paramai) {
    return paramai.a(paramInt2, (int)((paramInt2 - paramInt1) * 1.5D) + paramInt2, false, true);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bc.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */