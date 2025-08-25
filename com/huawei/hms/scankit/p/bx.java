package com.huawei.hms.scankit.p;

public final class bx {
  public static final bx a = new bx(929, 3);
  
  private final int[] b;
  
  private final int[] c;
  
  private final by d;
  
  private final by e;
  
  private final int f;
  
  private bx(int paramInt1, int paramInt2) {
    this.f = paramInt1;
    this.b = new int[paramInt1];
    this.c = new int[paramInt1];
    byte b = 0;
    int i = 1;
    while (b < paramInt1) {
      this.b[b] = i;
      i = i * paramInt2 % paramInt1;
      b++;
    } 
    for (paramInt2 = 0; paramInt2 < paramInt1 - 1; paramInt2++)
      this.c[this.b[paramInt2]] = paramInt2; 
    this.d = new by(this, new int[] { 0 });
    this.e = new by(this, new int[] { 1 });
  }
  
  int a(int paramInt) {
    return this.b[paramInt];
  }
  
  by a() {
    return this.d;
  }
  
  by a(int paramInt1, int paramInt2) {
    if (paramInt1 >= 0) {
      if (paramInt2 == 0)
        return this.d; 
      int[] arrayOfInt = new int[paramInt1 + 1];
      arrayOfInt[0] = paramInt2;
      return new by(this, arrayOfInt);
    } 
    throw new IllegalArgumentException();
  }
  
  int b(int paramInt) {
    if (paramInt != 0)
      return this.c[paramInt]; 
    throw new IllegalArgumentException();
  }
  
  int b(int paramInt1, int paramInt2) {
    return (paramInt1 + paramInt2) % this.f;
  }
  
  by b() {
    return this.e;
  }
  
  int c() {
    return this.f;
  }
  
  int c(int paramInt) {
    if (paramInt != 0)
      return this.b[this.f - this.c[paramInt] - 1]; 
    throw new ArithmeticException();
  }
  
  int c(int paramInt1, int paramInt2) {
    int i = this.f;
    return (paramInt1 + i - paramInt2) % i;
  }
  
  int d(int paramInt1, int paramInt2) {
    if (paramInt1 <= 0 || paramInt2 <= 0)
      return 0; 
    int[] arrayOfInt1 = this.b;
    int[] arrayOfInt2 = this.c;
    return arrayOfInt1[(arrayOfInt2[paramInt1] + arrayOfInt2[paramInt2]) % (this.f - 1)];
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bx.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */