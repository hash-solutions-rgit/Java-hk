package com.huawei.hms.scankit.p;

import java.util.List;

public enum h {
  a, b, c, d, e, f, g, h, i;
  
  private static final h[] k;
  
  private final Class<?> j;
  
  static {
    h h2 = new h("OTHER", 0, Object.class);
    a = h2;
    h h4 = new h("POSSIBLE_FORMATS", 1, List.class);
    b = h4;
    h h3 = new h("PHOTO_MODE", 2, void.class);
    c = h3;
    h h6 = new h("PHOTO_MODE_NUM", 3, int.class);
    d = h6;
    h h7 = new h("NEED_JNI", 4, void.class);
    e = h7;
    h h9 = new h("CHARACTER_SET", 5, String.class);
    f = h9;
    h h1 = new h("RETURN_CODABAR_START_END", 6, Void.class);
    g = h1;
    h h8 = new h("NEED_RESULT_POINT_CALLBACK", 7, ab.class);
    h = h8;
    h h5 = new h("ALLOWED_EAN_EXTENSIONS", 8, int[].class);
    i = h5;
    k = new h[] { h2, h4, h3, h6, h7, h9, h1, h8, h5 };
  }
  
  h(Class<?> paramClass) {
    this.j = paramClass;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\h.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */