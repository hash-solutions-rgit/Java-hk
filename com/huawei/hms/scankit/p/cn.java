package com.huawei.hms.scankit.p;

public enum cn {
  a, b, c, d;
  
  private static final cn[] e;
  
  private static final cn[] g;
  
  private final int f;
  
  static {
    cn cn3 = new cn("L", 0, 1);
    a = cn3;
    cn cn1 = new cn("M", 1, 0);
    b = cn1;
    cn cn2 = new cn("Q", 2, 3);
    c = cn2;
    cn cn4 = new cn("H", 3, 2);
    d = cn4;
    g = new cn[] { cn3, cn1, cn2, cn4 };
    e = new cn[] { cn1, cn3, cn4, cn2 };
  }
  
  cn(int paramInt1) {
    this.f = paramInt1;
  }
  
  public static cn a(int paramInt) {
    if (paramInt >= 0) {
      cn[] arrayOfCn = e;
      if (paramInt < arrayOfCn.length)
        return arrayOfCn[paramInt]; 
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this();
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public int a() {
    return this.f;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */