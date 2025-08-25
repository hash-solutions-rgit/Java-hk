package com.huawei.hms.scankit.p;

public enum f {
  a, b, c, d, e, f, g, h, i, j, k, l, m, n, o;
  
  private static final f[] p;
  
  static {
    f f4 = new f("AZTEC", 0);
    a = f4;
    f f15 = new f("CODABAR", 1);
    b = f15;
    f f5 = new f("CODE_39", 2);
    c = f5;
    f f12 = new f("CODE_93", 3);
    d = f12;
    f f1 = new f("CODE_128", 4);
    e = f1;
    f f6 = new f("DATA_MATRIX", 5);
    f = f6;
    f f13 = new f("EAN_8", 6);
    g = f13;
    f f7 = new f("EAN_13", 7);
    h = f7;
    f f3 = new f("ITF", 8);
    i = f3;
    f f8 = new f("PDF_417", 9);
    j = f8;
    f f9 = new f("QR_CODE", 10);
    k = f9;
    f f2 = new f("UPC_A", 11);
    l = f2;
    f f14 = new f("UPC_E", 12);
    m = f14;
    f f11 = new f("UPC_EAN_EXTENSION", 13);
    n = f11;
    f f10 = new f("NONE", 14);
    o = f10;
    p = new f[] { 
        f4, f15, f5, f12, f1, f6, f13, f7, f3, f8, 
        f9, f2, f14, f11, f10 };
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\f.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */