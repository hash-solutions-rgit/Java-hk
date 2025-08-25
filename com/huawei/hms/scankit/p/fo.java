package com.huawei.hms.scankit.p;

public enum fo {
  a, b, c, d;
  
  private static final fo[] e;
  
  static {
    fo fo3 = new fo("AUTO", 0);
    a = fo3;
    fo fo4 = new fo("TEXT", 1);
    b = fo4;
    fo fo1 = new fo("BYTE", 2);
    c = fo1;
    fo fo2 = new fo("NUMERIC", 3);
    d = fo2;
    e = new fo[] { fo3, fo4, fo1, fo2 };
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fo.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */