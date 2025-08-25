package com.huawei.hms.scankit.p;

import java.util.Map;

public final class b implements w {
  public z a(ah paramah, Map<h, ?> paramMap) throws e {
    aa[] arrayOfAa;
    d d = new d(paramah.c());
    byte b1 = 0;
    i i1 = null;
    try {
      a a = d.a(false);
      aa[] arrayOfAa1 = a.g();
      try {
        c c = new c();
        this();
        i i = c.a(a, paramMap);
        c = null;
        i1 = i;
      } catch (e null) {}
    } catch (e e) {
      paramah = null;
    } 
    i i2 = i1;
    ah ah1 = paramah;
    if (i1 == null) {
      aa[] arrayOfAa1;
      ah ah2 = paramah;
      try {
        a a = d.a(true);
        ah2 = paramah;
        aa[] arrayOfAa2 = a.g();
        arrayOfAa1 = arrayOfAa2;
        c c = new c();
        arrayOfAa1 = arrayOfAa2;
        this();
        arrayOfAa1 = arrayOfAa2;
        i2 = c.a(a, paramMap);
        arrayOfAa = arrayOfAa2;
      } catch (e e1) {
        if (arrayOfAa1 == null || cz.c) {
          if (e != null)
            throw e; 
          throw e1;
        } 
        return new z(null, null, 0, (aa[])arrayOfAa1.clone(), f.a, System.currentTimeMillis());
      } 
    } 
    if (paramMap != null) {
      ab ab = (ab)paramMap.get(h.h);
      if (ab != null && arrayOfAa != null) {
        int i = arrayOfAa.length;
        while (b1 < i) {
          ab.a(arrayOfAa[b1]);
          b1++;
        } 
      } 
    } 
    return new z(i2.c(), i2.a(), i2.b(), arrayOfAa, f.a, System.currentTimeMillis());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */