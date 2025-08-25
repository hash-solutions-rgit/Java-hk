package com.huawei.hms.scankit.p;

import java.util.Map;

public class cu implements w {
  private static final aa[] a = new aa[0];
  
  private final cl b = new cl();
  
  private boolean a(aj paramaj, int paramInt1, int paramInt2) {
    if (paramaj == null)
      return false; 
    if (paramaj.d() >= 21 && paramaj.c() >= 21) {
      boolean bool2 = paramaj.a(paramInt1, paramInt2);
      boolean bool1 = bool2;
      if (paramaj.a(paramInt1 + 1, paramInt2))
        i = bool2 + 1; 
      int j = i;
      if (!paramaj.a(paramInt1 + 2, paramInt2))
        j = i + 1; 
      int i = j;
      if (paramaj.a(paramInt1 + 3, paramInt2))
        i = j + 1; 
      j = i;
      if (paramaj.a(paramInt1 - 1, paramInt2))
        j = i + 1; 
      i = j;
      if (!paramaj.a(paramInt1 - 2, paramInt2))
        i = j + 1; 
      j = i;
      if (paramaj.a(paramInt1 - 3, paramInt2))
        j = i + 1; 
      int k = j;
      if (paramaj.a(paramInt1, paramInt2 + 1))
        k = j + 1; 
      i = k;
      if (!paramaj.a(paramInt1, paramInt2 + 2))
        i = k + 1; 
      j = i;
      if (paramaj.a(paramInt1, paramInt2 + 3))
        j = i + 1; 
      i = j;
      if (paramaj.a(paramInt1, paramInt2 - 1))
        i = j + 1; 
      j = i;
      if (!paramaj.a(paramInt1, paramInt2 - 2))
        j = i + 1; 
      i = j;
      if (paramaj.a(paramInt1, paramInt2 - 3))
        i = j + 1; 
      if (i > 10)
        return true; 
    } 
    return false;
  }
  
  public final z a(ah paramah, Map<h, ?> paramMap) throws e {
    int i = cz.f;
    boolean bool = true;
    cz.f = i + 1;
    try {
      boolean bool1;
      cm cm = new cm();
      this(paramah.c());
      k k1 = cm.a(paramMap);
      cz.e = k1.e();
      aj aj = k1.f();
      int j = aj.c();
      int k = aj.d();
      byte b = 0;
      for (i = 0; b < 3; i = bool1) {
        bool1 = i;
        (new int[3])[0] = 3;
        (new int[3])[1] = j - 4;
        (new int[3])[2] = 3;
        (new int[3])[0] = 3;
        (new int[3])[1] = 3;
        (new int[3])[2] = k - 4;
        if (a(aj, (new int[3])[b], (new int[3])[b]))
          bool1 = i + 1; 
        b++;
      } 
      if (i > 0) {
        b = 1;
      } else {
        b = 0;
      } 
      try {
        i i1 = this.b.a(k1.f(), paramMap);
        bool1 = false;
      } catch (Exception exception) {
        exception = null;
        bool1 = bool;
      } 
      if (cz.c) {
        if (bool1 && i >= 2)
          return new z(null, null, k1.d(), f.k); 
      } else if (bool1 && b != 0) {
        return new z(null, null, k1.d(), f.k);
      } 
      if (!bool1) {
        if (exception == null)
          return null; 
        aa[] arrayOfAa = k1.g();
        if (exception.d() instanceof ct)
          ((ct)exception.d()).a(arrayOfAa); 
        z z = new z(exception.c(), exception.a(), arrayOfAa, f.k);
        if (k1 != null)
          z.b(k1.d()); 
        return z;
      } 
      throw e.a();
    } catch (e e) {
      throw e.a();
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cu.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */