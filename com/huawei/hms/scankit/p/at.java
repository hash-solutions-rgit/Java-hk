package com.huawei.hms.scankit.p;

public final class at {
  private static final at[] a = h();
  
  private final int b;
  
  private final int c;
  
  private final int d;
  
  private final int e;
  
  private final int f;
  
  private final b g;
  
  private final int h;
  
  private at(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, b paramb) {
    this.b = paramInt1;
    this.c = paramInt2;
    this.d = paramInt3;
    this.e = paramInt4;
    this.f = paramInt5;
    this.g = paramb;
    paramInt4 = paramb.a();
    a[] arrayOfA = paramb.b();
    paramInt3 = arrayOfA.length;
    paramInt2 = 0;
    paramInt1 = 0;
    while (paramInt2 < paramInt3) {
      a a = arrayOfA[paramInt2];
      paramInt1 += a.a() * (a.b() + paramInt4);
      paramInt2++;
    } 
    this.h = paramInt1;
  }
  
  public static at a(int paramInt1, int paramInt2) throws e {
    if ((paramInt1 & 0x1) == 0 && (paramInt2 & 0x1) == 0) {
      for (at at1 : a) {
        if (at1.c == paramInt1 && at1.d == paramInt2)
          return at1; 
      } 
      throw e.a();
    } 
    throw e.a();
  }
  
  private static at[] h() {
    return new at[] { 
        new at(1, 10, 10, 8, 8, new b(5, new a(1, 3))), new at(2, 12, 12, 10, 10, new b(7, new a(1, 5))), new at(3, 14, 14, 12, 12, new b(10, new a(1, 8))), new at(4, 16, 16, 14, 14, new b(12, new a(1, 12))), new at(5, 18, 18, 16, 16, new b(14, new a(1, 18))), new at(6, 20, 20, 18, 18, new b(18, new a(1, 22))), new at(7, 22, 22, 20, 20, new b(20, new a(1, 30))), new at(8, 24, 24, 22, 22, new b(24, new a(1, 36))), new at(9, 26, 26, 24, 24, new b(28, new a(1, 44))), new at(10, 32, 32, 14, 14, new b(36, new a(1, 62))), 
        new at(11, 36, 36, 16, 16, new b(42, new a(1, 86))), new at(12, 40, 40, 18, 18, new b(48, new a(1, 114))), new at(13, 44, 44, 20, 20, new b(56, new a(1, 144))), new at(14, 48, 48, 22, 22, new b(68, new a(1, 174))), new at(15, 52, 52, 24, 24, new b(42, new a(2, 102))), new at(16, 64, 64, 14, 14, new b(56, new a(2, 140))), new at(17, 72, 72, 16, 16, new b(36, new a(4, 92))), new at(18, 80, 80, 18, 18, new b(48, new a(4, 114))), new at(19, 88, 88, 20, 20, new b(56, new a(4, 144))), new at(20, 96, 96, 22, 22, new b(68, new a(4, 174))), 
        new at(21, 104, 104, 24, 24, new b(56, new a(6, 136))), new at(22, 120, 120, 18, 18, new b(68, new a(6, 175))), new at(23, 132, 132, 20, 20, new b(62, new a(8, 163))), new at(24, 144, 144, 22, 22, new b(62, new a(8, 156), new a(2, 155))), new at(25, 8, 18, 6, 16, new b(7, new a(1, 5))), new at(26, 8, 32, 6, 14, new b(11, new a(1, 10))), new at(27, 12, 26, 10, 24, new b(14, new a(1, 16))), new at(28, 12, 36, 10, 16, new b(18, new a(1, 22))), new at(29, 16, 36, 14, 16, new b(24, new a(1, 32))), new at(30, 16, 48, 14, 22, new b(28, new a(1, 49))) };
  }
  
  public int a() {
    return this.b;
  }
  
  public int b() {
    return this.c;
  }
  
  public int c() {
    return this.d;
  }
  
  public int d() {
    return this.e;
  }
  
  public int e() {
    return this.f;
  }
  
  public int f() {
    return this.h;
  }
  
  b g() {
    return this.g;
  }
  
  public String toString() {
    return String.valueOf(this.b);
  }
  
  static final class a {
    private final int a;
    
    private final int b;
    
    private a(int param1Int1, int param1Int2) {
      this.a = param1Int1;
      this.b = param1Int2;
    }
    
    int a() {
      return this.a;
    }
    
    int b() {
      return this.b;
    }
  }
  
  static final class b {
    private final int a;
    
    private final at.a[] b;
    
    private b(int param1Int, at.a param1a) {
      this.a = param1Int;
      this.b = new at.a[] { param1a };
    }
    
    private b(int param1Int, at.a param1a1, at.a param1a2) {
      this.a = param1Int;
      this.b = new at.a[] { param1a1, param1a2 };
    }
    
    int a() {
      return this.a;
    }
    
    at.a[] b() {
      return this.b;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\at.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */