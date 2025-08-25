package com.huawei.hms.scankit.p;

import java.util.Map;

public final class ap implements w {
  private static final aa[] a = new aa[0];
  
  private final ar b = new ar();
  
  public z a(ah paramah, Map<h, ?> paramMap) throws e {
    aa[] arrayOfAa;
    k k = (new as(paramah.c())).a();
    try {
      i i = this.b.a(k.f(), paramMap);
      arrayOfAa = k.g();
      return new z(i.c(), i.a(), arrayOfAa, f.f);
    } catch (e e) {
      if (arrayOfAa.g() != null && !cz.c) {
        double d1 = Math.sqrt(Math.pow((arrayOfAa.g()[0].a() - arrayOfAa.g()[1].a()), 2.0D) + Math.pow((arrayOfAa.g()[0].b() - arrayOfAa.g()[1].b()), 2.0D));
        double d2 = Math.sqrt(Math.pow((arrayOfAa.g()[0].a() - arrayOfAa.g()[3].a()), 2.0D) + Math.pow((arrayOfAa.g()[0].b() - arrayOfAa.g()[3].b()), 2.0D));
        if (this.b.a() != null && Math.abs(d1 - d2) / d1 < 0.1D)
          return new z(null, null, arrayOfAa.g(), f.f); 
        throw e;
      } 
      throw e;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ap.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */