package com.huawei.hms.scankit;

import com.huawei.hms.scankit.p.f;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public final class d {
  public static final Set<f> a;
  
  public static final Set<f> b;
  
  public static final Set<f> c;
  
  public static final Set<f> d;
  
  public static final Set<f> e;
  
  public static final Set<f> f;
  
  public static final Set<f> g;
  
  private static final Map<String, Set<f>> h;
  
  static {
    EnumSet<f> enumSet4 = EnumSet.of(f.k);
    d = enumSet4;
    EnumSet<f> enumSet5 = EnumSet.of(f.f);
    e = enumSet5;
    EnumSet<f> enumSet2 = EnumSet.of(f.a);
    f = enumSet2;
    EnumSet<f> enumSet3 = EnumSet.of(f.j);
    g = enumSet3;
    EnumSet<f> enumSet1 = EnumSet.of(f.l, f.m, f.h, f.g);
    a = enumSet1;
    EnumSet<f> enumSet7 = EnumSet.of(f.c, f.d, f.e, f.i, f.b);
    b = enumSet7;
    EnumSet<f> enumSet6 = EnumSet.copyOf(enumSet1);
    c = enumSet6;
    enumSet6.addAll(enumSet7);
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    h = (Map)hashMap;
    hashMap.put("ONE_D_MODE", enumSet6);
    hashMap.put("PRODUCT_MODE", enumSet1);
    hashMap.put("QR_CODE_MODE", enumSet4);
    hashMap.put("DATA_MATRIX_MODE", enumSet5);
    hashMap.put("AZTEC_MODE", enumSet2);
    hashMap.put("PDF417_MODE", enumSet3);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */