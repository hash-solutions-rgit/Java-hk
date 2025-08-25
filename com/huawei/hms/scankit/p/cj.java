package com.huawei.hms.scankit.p;

enum cj {
  a, b, c, d, e, f, g, h;
  
  private static final cj[] i;
  
  static {
    null 7 = new null("DATA_MASK_000", 0);
    a = 7;
    null 1 = new null("DATA_MASK_001", 1);
    b = 1;
    null 6 = new null("DATA_MASK_010", 2);
    c = 6;
    null 4 = new null("DATA_MASK_011", 3);
    d = 4;
    null  = new null("DATA_MASK_100", 4);
    e = ;
    null 3 = new null("DATA_MASK_101", 5);
    f = 3;
    null 2 = new null("DATA_MASK_110", 6);
    g = 2;
    null 5 = new null("DATA_MASK_111", 7);
    h = 5;
    i = new cj[] { 7, 1, 6, 4, , 3, 2, 5 };
  }
  
  final void a(aj paramaj, int paramInt) {
    for (byte b = 0; b < paramInt; b++) {
      for (byte b1 = 0; b1 < paramInt; b1++) {
        if (a(b, b1))
          paramaj.c(b1, b); 
      } 
    } 
  }
  
  abstract boolean a(int paramInt1, int paramInt2);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cj.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */