package com.huawei.hms.scankit.p;

public enum ex {
  a, b, c;
  
  private static final ex[] d;
  
  static {
    ex ex2 = new ex("FORCE_NONE", 0);
    a = ex2;
    ex ex1 = new ex("FORCE_SQUARE", 1);
    b = ex1;
    ex ex3 = new ex("FORCE_RECTANGLE", 2);
    c = ex3;
    d = new ex[] { ex2, ex1, ex3 };
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ex.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */