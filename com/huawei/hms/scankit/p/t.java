package com.huawei.hms.scankit.p;

public final class t {
  private final float a;
  
  private final float b;
  
  private final float c;
  
  private final float d;
  
  private final float e;
  
  private final float f;
  
  private final float g;
  
  private final float h;
  
  private final float i;
  
  private t(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9) {
    this.a = paramFloat1;
    this.b = paramFloat4;
    this.c = paramFloat7;
    this.d = paramFloat2;
    this.e = paramFloat5;
    this.f = paramFloat8;
    this.g = paramFloat3;
    this.h = paramFloat6;
    this.i = paramFloat9;
  }
  
  public static t a(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8) {
    float f1 = paramFloat1 - paramFloat3 + paramFloat5 - paramFloat7;
    float f2 = paramFloat2 - paramFloat4 + paramFloat6 - paramFloat8;
    if (f1 == 0.0F && f2 == 0.0F)
      return new t(paramFloat3 - paramFloat1, paramFloat5 - paramFloat3, paramFloat1, paramFloat4 - paramFloat2, paramFloat6 - paramFloat4, paramFloat2, 0.0F, 0.0F, 1.0F); 
    float f3 = paramFloat3 - paramFloat5;
    float f4 = paramFloat7 - paramFloat5;
    paramFloat5 = paramFloat4 - paramFloat6;
    float f5 = paramFloat8 - paramFloat6;
    paramFloat6 = f3 * f5 - f4 * paramFloat5;
    f4 = (f5 * f1 - f4 * f2) / paramFloat6;
    paramFloat5 = (f3 * f2 - f1 * paramFloat5) / paramFloat6;
    return new t(f4 * paramFloat3 + paramFloat3 - paramFloat1, paramFloat5 * paramFloat7 + paramFloat7 - paramFloat1, paramFloat1, paramFloat4 - paramFloat2 + f4 * paramFloat4, paramFloat8 - paramFloat2 + paramFloat5 * paramFloat8, paramFloat2, f4, paramFloat5, 1.0F);
  }
  
  public static t a(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14, float paramFloat15, float paramFloat16) {
    t t1 = b(paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramFloat8);
    return a(paramFloat9, paramFloat10, paramFloat11, paramFloat12, paramFloat13, paramFloat14, paramFloat15, paramFloat16).a(t1);
  }
  
  public static t b(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8) {
    return a(paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramFloat8).a();
  }
  
  t a() {
    float f5 = this.e;
    float f8 = this.i;
    float f2 = this.f;
    float f6 = this.h;
    float f7 = this.g;
    float f3 = this.d;
    float f4 = this.c;
    float f1 = this.b;
    float f9 = this.a;
    return new t(f5 * f8 - f2 * f6, f2 * f7 - f3 * f8, f3 * f6 - f5 * f7, f4 * f6 - f1 * f8, f8 * f9 - f4 * f7, f7 * f1 - f6 * f9, f1 * f2 - f4 * f5, f4 * f3 - f2 * f9, f9 * f5 - f1 * f3);
  }
  
  t a(t paramt) {
    float f9 = this.a;
    float f4 = paramt.a;
    float f13 = this.d;
    float f2 = paramt.b;
    float f3 = this.g;
    float f11 = paramt.c;
    float f17 = paramt.d;
    float f6 = paramt.e;
    float f12 = paramt.f;
    float f18 = paramt.g;
    float f16 = paramt.h;
    float f8 = paramt.i;
    float f10 = this.b;
    float f1 = this.e;
    float f14 = this.h;
    float f7 = this.c;
    float f5 = this.f;
    float f15 = this.i;
    return new t(f9 * f4 + f13 * f2 + f3 * f11, f9 * f17 + f13 * f6 + f3 * f12, f9 * f18 + f13 * f16 + f3 * f8, f10 * f4 + f1 * f2 + f14 * f11, f10 * f17 + f1 * f6 + f14 * f12, f14 * f8 + f10 * f18 + f1 * f16, f11 * f15 + f4 * f7 + f2 * f5, f17 * f7 + f6 * f5 + f12 * f15, f7 * f18 + f5 * f16 + f15 * f8);
  }
  
  public void a(float[] paramArrayOffloat) {
    int i = paramArrayOffloat.length;
    float f2 = this.a;
    float f3 = this.b;
    float f9 = this.c;
    float f5 = this.d;
    float f8 = this.e;
    float f6 = this.f;
    float f7 = this.g;
    float f1 = this.h;
    float f4 = this.i;
    for (byte b = 0; b < i; b += 2) {
      float f11 = paramArrayOffloat[b];
      int j = b + 1;
      float f10 = paramArrayOffloat[j];
      float f12 = f9 * f11 + f6 * f10 + f4;
      paramArrayOffloat[b] = (f2 * f11 + f5 * f10 + f7) / f12;
      paramArrayOffloat[j] = (f11 * f3 + f10 * f8 + f1) / f12;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\t.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */