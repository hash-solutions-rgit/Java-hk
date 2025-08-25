package com.huawei.hms.scankit.p;

final class cr {
  private static final int[][] a;
  
  private final cn b;
  
  private final byte c;
  
  static {
    int[] arrayOfInt11 = { 21522, 0 };
    int[] arrayOfInt7 = { 20773, 1 };
    int[] arrayOfInt17 = { 24188, 2 };
    int[] arrayOfInt10 = { 23371, 3 };
    int[] arrayOfInt18 = { 17913, 4 };
    int[] arrayOfInt12 = { 16590, 5 };
    int[] arrayOfInt9 = { 20375, 6 };
    int[] arrayOfInt2 = { 19104, 7 };
    int[] arrayOfInt13 = { 29427, 9 };
    int[] arrayOfInt4 = { 30877, 11 };
    int[] arrayOfInt6 = { 26159, 12 };
    int[] arrayOfInt1 = { 26998, 15 };
    int[] arrayOfInt16 = { 7399, 18 };
    int[] arrayOfInt3 = { 1890, 20 };
    int[] arrayOfInt14 = { 597, 21 };
    int[] arrayOfInt8 = { 3340, 22 };
    int[] arrayOfInt19 = { 2107, 23 };
    int[] arrayOfInt5 = { 12392, 25 };
    int[] arrayOfInt21 = { 16177, 26 };
    int[] arrayOfInt20 = { 9396, 28 };
    int[] arrayOfInt15 = { 8579, 29 };
    a = new int[][] { 
        arrayOfInt11, arrayOfInt7, arrayOfInt17, arrayOfInt10, arrayOfInt18, arrayOfInt12, arrayOfInt9, arrayOfInt2, { 30660, 8 }, arrayOfInt13, 
        { 32170, 10 }, arrayOfInt4, arrayOfInt6, { 25368, 13 }, { 27713, 14 }, arrayOfInt1, { 5769, 16 }, { 5054, 17 }, arrayOfInt16, { 6608, 19 }, 
        arrayOfInt3, arrayOfInt14, arrayOfInt8, arrayOfInt19, { 13663, 24 }, arrayOfInt5, arrayOfInt21, { 14854, 27 }, arrayOfInt20, arrayOfInt15, 
        { 11994, 30 }, { 11245, 31 } };
  }
  
  private cr(int paramInt) {
    this.b = cn.a(paramInt >> 3 & 0x3);
    this.c = (byte)(paramInt & 0x7);
  }
  
  static int a(int paramInt1, int paramInt2) {
    return Integer.bitCount(paramInt1 ^ paramInt2);
  }
  
  static cr b(int paramInt1, int paramInt2) {
    cr cr1 = c(paramInt1, paramInt2);
    return (cr1 != null) ? cr1 : c(paramInt1 ^ 0x5412, paramInt2 ^ 0x5412);
  }
  
  private static cr c(int paramInt1, int paramInt2) {
    int[][] arrayOfInt = a;
    int k = arrayOfInt.length;
    int j = Integer.MAX_VALUE;
    byte b = 0;
    int i;
    for (i = 0; b < k; i = n) {
      int[] arrayOfInt1 = arrayOfInt[b];
      int i1 = arrayOfInt1[0];
      if (i1 == paramInt1 || i1 == paramInt2)
        return new cr(arrayOfInt1[1]); 
      int n = a(paramInt1, i1);
      int m = j;
      if (n < j) {
        i = arrayOfInt1[1];
        m = n;
      } 
      j = m;
      n = i;
      if (paramInt1 != paramInt2) {
        i1 = a(paramInt2, i1);
        j = m;
        n = i;
        if (i1 < m) {
          n = arrayOfInt1[1];
          j = i1;
        } 
      } 
      b++;
    } 
    return (j <= 3) ? new cr(i) : null;
  }
  
  cn a() {
    return this.b;
  }
  
  byte b() {
    return this.c;
  }
  
  public boolean equals(Object paramObject) {
    boolean bool = paramObject instanceof cr;
    boolean bool1 = false;
    if (!bool)
      return false; 
    paramObject = paramObject;
    bool = bool1;
    if (this.b == ((cr)paramObject).b) {
      bool = bool1;
      if (this.c == ((cr)paramObject).c)
        bool = true; 
    } 
    return bool;
  }
  
  public int hashCode() {
    return this.b.ordinal() << 3 | this.c;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cr.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */