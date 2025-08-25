package com.huawei.hms.scankit.p;

public final class co extends aa {
  private final float a;
  
  private final int b;
  
  co(float paramFloat1, float paramFloat2, float paramFloat3) {
    this(paramFloat1, paramFloat2, paramFloat3, 1);
  }
  
  public co(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt) {
    super(paramFloat1, paramFloat2, paramInt);
    this.a = paramFloat3;
    this.b = paramInt;
  }
  
  boolean a(float paramFloat1, float paramFloat2, float paramFloat3) {
    paramFloat2 = Math.abs(paramFloat2 - b());
    boolean bool = false;
    null = bool;
    if (paramFloat2 <= paramFloat1) {
      null = bool;
      if (Math.abs(paramFloat3 - a()) <= paramFloat1) {
        paramFloat1 = Math.abs(paramFloat1 - this.a);
        if (paramFloat1 > 1.0F) {
          null = bool;
          return (paramFloat1 <= this.a) ? true : null;
        } 
      } else {
        return null;
      } 
    } else {
      return null;
    } 
    return true;
  }
  
  co b(float paramFloat1, float paramFloat2, float paramFloat3) {
    int j = this.b;
    int i = j + 1;
    float f3 = j;
    float f2 = a();
    float f1 = i;
    return new co((f3 * f2 + paramFloat2) / f1, (this.b * b() + paramFloat1) / f1, (this.b * this.a + paramFloat3) / f1, i);
  }
  
  public float d() {
    return this.a;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\co.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */