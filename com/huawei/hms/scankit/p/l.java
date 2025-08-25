package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;

public final class l {
  public static final l a = new l(4201, 4096, 1);
  
  public static final l b = new l(1033, 1024, 1);
  
  public static final l c;
  
  public static final l d = new l(19, 16, 1);
  
  public static final l e = new l(285, 256, 0);
  
  public static final l f;
  
  public static final l g;
  
  public static final l h;
  
  private final int[] i;
  
  private final int[] j;
  
  private final m k;
  
  private final m l;
  
  private final int m;
  
  private final int n;
  
  private final int o;
  
  static {
    l l1 = new l(301, 256, 1);
    f = l1;
    g = l1;
    h = l2;
  }
  
  public l(int paramInt1, int paramInt2, int paramInt3) {
    this.n = paramInt1;
    this.m = paramInt2;
    this.o = paramInt3;
    this.i = new int[paramInt2];
    this.j = new int[paramInt2];
    byte b = 0;
    paramInt3 = 1;
    while (b < paramInt2) {
      this.i[b] = paramInt3;
      int i = paramInt3 * 2;
      paramInt3 = i;
      if (i >= paramInt2)
        paramInt3 = (i ^ paramInt1) & paramInt2 - 1; 
      b++;
    } 
    for (paramInt1 = 0; paramInt1 < paramInt2 - 1; paramInt1++)
      this.j[this.i[paramInt1]] = paramInt1; 
    this.k = new m(this, new int[] { 0 });
    this.l = new m(this, new int[] { 1 });
  }
  
  static int b(int paramInt1, int paramInt2) {
    return paramInt1 ^ paramInt2;
  }
  
  int a(int paramInt) {
    return b.a(this.i, paramInt) ? this.i[paramInt] : -1;
  }
  
  m a() {
    return this.k;
  }
  
  m a(int paramInt1, int paramInt2) {
    if (paramInt1 >= 0) {
      if (paramInt2 == 0)
        return this.k; 
      int[] arrayOfInt = new int[paramInt1 + 1];
      arrayOfInt[0] = paramInt2;
      return new m(this, arrayOfInt);
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this();
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  int b(int paramInt) {
    if (paramInt != 0)
      return this.j[paramInt]; 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this();
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  m b() {
    return this.l;
  }
  
  public int c() {
    return this.m;
  }
  
  int c(int paramInt) {
    if (paramInt != 0)
      return this.i[this.m - this.j[paramInt] - 1]; 
    try {
      ArithmeticException arithmeticException = new ArithmeticException();
      this();
      throw arithmeticException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  int c(int paramInt1, int paramInt2) {
    if (paramInt1 == 0 || paramInt2 == 0)
      return 0; 
    int[] arrayOfInt1 = this.i;
    int[] arrayOfInt2 = this.j;
    return arrayOfInt1[(arrayOfInt2[paramInt1] + arrayOfInt2[paramInt2]) % (this.m - 1)];
  }
  
  public int d() {
    return this.o;
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("GF(0x");
    stringBuilder.append(Integer.toHexString(this.n));
    stringBuilder.append(',');
    stringBuilder.append(this.m);
    stringBuilder.append(')');
    return stringBuilder.toString();
  }
  
  static {
    l l2 = new l(67, 64, 1);
    c = l2;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\l.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */