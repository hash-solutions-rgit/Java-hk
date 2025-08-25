package com.huawei.hms.scankit.p;

public final class cf extends aa {
  private final float a;
  
  cf(float paramFloat1, float paramFloat2, float paramFloat3) {
    super(paramFloat1, paramFloat2);
    this.a = paramFloat3;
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
  
  cf b(float paramFloat1, float paramFloat2, float paramFloat3) {
    return new cf((a() + paramFloat2) / 2.0F, (b() + paramFloat1) / 2.0F, (this.a + paramFloat3) / 2.0F);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cf.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */