package com.huawei.hms.scankit.p;

import java.util.HashMap;
import java.util.Map;

public enum g {
  A, a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z;
  
  private static final Map<Integer, g> B;
  
  private static final Map<String, g> C;
  
  private static final g[] F;
  
  private final int[] D;
  
  private final String[] E;
  
  static {
    g g8 = new g("Cp437", 0, new int[] { 0, 2 }, new String[0]);
    a = g8;
    g g11 = new g("ISO8859_1", 1, new int[] { 1, 3 }, new String[] { "ISO-8859-1" });
    b = g11;
    g g23 = new g("ISO8859_2", 2, 4, new String[] { "ISO-8859-2" });
    c = g23;
    g g3 = new g("ISO8859_3", 3, 5, new String[] { "ISO-8859-3" });
    d = g3;
    g1 = new g("ISO8859_4", 4, 6, new String[] { "ISO-8859-4" });
    e = g1;
    g g20 = new g("ISO8859_5", 5, 7, new String[] { "ISO-8859-5" });
    f = g20;
    g g18 = new g("ISO8859_6", 6, 8, new String[] { "ISO-8859-6" });
    g = g18;
    g g9 = new g("ISO8859_7", 7, 9, new String[] { "ISO-8859-7" });
    h = g9;
    g g25 = new g("ISO8859_8", 8, 10, new String[] { "ISO-8859-8" });
    i = g25;
    g g14 = new g("ISO8859_9", 9, 11, new String[] { "ISO-8859-9" });
    j = g14;
    g g7 = new g("ISO8859_10", 10, 12, new String[] { "ISO-8859-10" });
    k = g7;
    g g26 = new g("ISO8859_11", 11, 13, new String[] { "ISO-8859-11" });
    l = g26;
    g g15 = new g("ISO8859_13", 12, 15, new String[] { "ISO-8859-13" });
    m = g15;
    g g21 = new g("ISO8859_14", 13, 16, new String[] { "ISO-8859-14" });
    n = g21;
    g g19 = new g("ISO8859_15", 14, 17, new String[] { "ISO-8859-15" });
    o = g19;
    g g17 = new g("ISO8859_16", 15, 18, new String[] { "ISO-8859-16" });
    p = g17;
    g g16 = new g("SJIS", 16, 20, new String[] { "Shift_JIS" });
    q = g16;
    g g24 = new g("Cp1250", 17, 21, new String[] { "windows-1250" });
    r = g24;
    g g27 = new g("Cp1251", 18, 22, new String[] { "windows-1251" });
    s = g27;
    g g13 = new g("Cp1252", 19, 23, new String[] { "windows-1252" });
    t = g13;
    g g10 = new g("Cp1256", 20, 24, new String[] { "windows-1256" });
    u = g10;
    g g5 = new g("UnicodeBigUnmarked", 21, 25, new String[] { "UTF-16BE", "UnicodeBig" });
    v = g5;
    g g12 = new g("UTF8", 22, 26, new String[] { "UTF-8" });
    w = g12;
    g g22 = new g("ASCII", 23, new int[] { 27, 170 }, new String[] { "US-ASCII" });
    x = g22;
    g g2 = new g("Big5", 24, 28);
    y = g2;
    g g6 = new g("GB18030", 25, 29, new String[] { "GB2312", "EUC_CN", "GBK" });
    z = g6;
    g g4 = new g("EUC_KR", 26, 30, new String[] { "EUC-KR" });
    A = g4;
    F = new g[] { 
        g8, g11, g23, g3, g1, g20, g18, g9, g25, g14, 
        g7, g26, g15, g21, g19, g17, g16, g24, g27, g13, 
        g10, g5, g12, g22, g2, g6, g4 };
    B = new HashMap<Integer, g>();
    C = new HashMap<String, g>();
    for (g g1 : values()) {
      for (int i : g1.D)
        B.put(Integer.valueOf(i), g1); 
      C.put(g1.name(), g1);
      for (String str : g1.E)
        C.put(str, g1); 
    } 
  }
  
  g(int paramInt1, String... paramVarArgs) {
    this.D = new int[] { paramInt1 };
    this.E = paramVarArgs;
  }
  
  g(int[] paramArrayOfint, String... paramVarArgs) {
    this.D = paramArrayOfint;
    this.E = paramVarArgs;
  }
  
  public static g a(int paramInt) throws e {
    if (paramInt >= 0 && paramInt < 900)
      return B.get(Integer.valueOf(paramInt)); 
    throw e.a();
  }
  
  public static g a(String paramString) {
    return C.get(paramString);
  }
  
  public int a() {
    return this.D[0];
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\g.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */