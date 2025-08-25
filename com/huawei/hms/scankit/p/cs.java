package com.huawei.hms.scankit.p;

public enum cs {
  a, b, c, d, e, f, g, h, i, j;
  
  private static final cs[] m;
  
  private final int[] k;
  
  private final int l;
  
  static {
    cs cs1 = new cs("TERMINATOR", 0, new int[] { 0, 0, 0 }, 0);
    a = cs1;
    cs cs7 = new cs("NUMERIC", 1, new int[] { 10, 12, 14 }, 1);
    b = cs7;
    cs cs8 = new cs("ALPHANUMERIC", 2, new int[] { 9, 11, 13 }, 2);
    c = cs8;
    cs cs9 = new cs("STRUCTURED_APPEND", 3, new int[] { 0, 0, 0 }, 3);
    d = cs9;
    cs cs10 = new cs("BYTE", 4, new int[] { 8, 16, 16 }, 4);
    e = cs10;
    cs cs2 = new cs("ECI", 5, new int[] { 0, 0, 0 }, 7);
    f = cs2;
    cs cs4 = new cs("KANJI", 6, new int[] { 8, 10, 12 }, 8);
    g = cs4;
    cs cs6 = new cs("FNC1_FIRST_POSITION", 7, new int[] { 0, 0, 0 }, 5);
    h = cs6;
    cs cs3 = new cs("FNC1_SECOND_POSITION", 8, new int[] { 0, 0, 0 }, 9);
    i = cs3;
    cs cs5 = new cs("HANZI", 9, new int[] { 8, 10, 12 }, 13);
    j = cs5;
    m = new cs[] { cs1, cs7, cs8, cs9, cs10, cs2, cs4, cs6, cs3, cs5 };
  }
  
  cs(int[] paramArrayOfint, int paramInt1) {
    this.k = paramArrayOfint;
    this.l = paramInt1;
  }
  
  public static cs a(int paramInt) {
    if (paramInt != 0) {
      if (paramInt != 1) {
        if (paramInt != 2) {
          if (paramInt != 3) {
            if (paramInt != 4) {
              if (paramInt != 5) {
                if (paramInt != 7) {
                  if (paramInt != 8) {
                    if (paramInt != 9) {
                      if (paramInt == 13)
                        return j; 
                      try {
                        IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
                        this();
                        throw illegalArgumentException;
                      } catch (Exception exception) {
                        throw exception;
                      } 
                    } 
                    return i;
                  } 
                  return g;
                } 
                return f;
              } 
              return h;
            } 
            return e;
          } 
          return d;
        } 
        return c;
      } 
      return b;
    } 
    return a;
  }
  
  public int a() {
    return this.l;
  }
  
  public int a(cv paramcv) {
    int i = paramcv.a();
    if (i <= 9) {
      i = 0;
    } else if (i <= 26) {
      i = 1;
    } else {
      i = 2;
    } 
    return this.k[i];
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cs.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */