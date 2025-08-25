package com.huawei.hms.scankit.p;

import java.util.Map;

public final class el implements ec {
  private static aj a(eq parameq, ew paramew, int paramInt1, int paramInt2, int paramInt3) {
    int k = paramew.b();
    int j = paramew.c();
    fv fv = new fv(paramew.d(), paramew.e());
    byte b = 0;
    int i = 0;
    while (b < j) {
      int m = i;
      if (b % paramew.c == 0) {
        byte b1 = 0;
        m = 0;
        while (b1 < paramew.d()) {
          boolean bool;
          if (b1 % 2 == 0) {
            bool = true;
          } else {
            bool = false;
          } 
          fv.a(m, i, bool);
          m++;
          b1++;
        } 
        m = i + 1;
      } 
      int n = 0;
      i = 0;
      while (n < k) {
        int i1 = i;
        if (n % paramew.b == 0) {
          fv.a(i, m, true);
          i1 = i + 1;
        } 
        fv.a(i1, m, parameq.a(n, b));
        i = ++i1;
        if (n % paramew.b == paramew.b - 1) {
          boolean bool;
          if (b % 2 == 0) {
            bool = true;
          } else {
            bool = false;
          } 
          fv.a(i1, m, bool);
          i = i1 + 1;
        } 
        n++;
      } 
      n = m + 1;
      i = n;
      if (b % paramew.c == paramew.c - 1) {
        m = 0;
        i = 0;
        while (m < paramew.d()) {
          fv.a(i, n, true);
          i++;
          m++;
        } 
        i = n + 1;
      } 
      b++;
    } 
    return a(fv, paramInt1, paramInt2, paramInt3);
  }
  
  private static aj a(fv paramfv, int paramInt1, int paramInt2, int paramInt3) {
    aj aj;
    int k = paramfv.b();
    int m = paramfv.a();
    paramInt3 *= 2;
    int j = k + paramInt3;
    int n = paramInt3 + m;
    paramInt3 = Math.max(paramInt1, j);
    int i = Math.max(paramInt2, n);
    n = Math.min(paramInt3 / j, i / n);
    paramInt3 = (paramInt3 - k * n) / 2;
    i = (i - m * n) / 2;
    if (paramInt2 < m || paramInt1 < k) {
      aj = new aj(k, m);
      paramInt1 = 0;
      paramInt2 = 0;
    } else {
      aj = new aj(paramInt1, paramInt2);
      paramInt1 = paramInt3;
      paramInt2 = i;
    } 
    aj.a();
    paramInt3 = 0;
    while (paramInt3 < m) {
      i = 0;
      for (j = paramInt1; i < k; j += n) {
        if (paramfv.a(i, paramInt3) == 1)
          aj.a(j, paramInt2, n, n); 
        i++;
      } 
      paramInt3++;
      paramInt2 += n;
    } 
    return aj;
  }
  
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) {
    if (!paramString.isEmpty()) {
      StringBuilder stringBuilder;
      if (paramf == f.f) {
        if (paramInt1 >= 0 && paramInt2 >= 0) {
          ea ea1;
          ex ex1 = ex.b;
          int i = 4;
          ex ex2 = null;
          ea ea2 = null;
          if (paramMap != null) {
            ex2 = (ex)paramMap.get(fw.c);
            if (ex2 != null)
              ex1 = ex2; 
            ea1 = (ea)paramMap.get(fw.d);
            if (ea1 == null)
              ea1 = null; 
            ea ea4 = (ea)paramMap.get(fw.e);
            if (ea4 != null)
              ea2 = ea4; 
            if (paramMap.containsKey(fw.f))
              try {
                i = Integer.parseInt(paramMap.get(fw.f).toString());
              } catch (Exception exception) {
                throw exception;
              }  
            ea ea3 = ea2;
          } else {
            paramMap = null;
          } 
          String str = ev.a((String)exception, ex1, ea1, (ea)paramMap);
          ew ew = ew.a(str.length(), ex1, ea1, (ea)paramMap, true);
          eq eq = new eq(eu.a(str, ew), ew.b(), ew.c());
          eq.a();
          return a(eq, ew, paramInt1, paramInt2, i);
        } 
        try {
          IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
          stringBuilder = new StringBuilder();
          this();
          stringBuilder.append("Requested dimensions can't be negative: ");
          stringBuilder.append(paramInt1);
          stringBuilder.append('x');
          stringBuilder.append(paramInt2);
          this(stringBuilder.toString());
          throw illegalArgumentException;
        } catch (Exception exception) {
          throw exception;
        } 
      } 
      try {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
        StringBuilder stringBuilder1 = new StringBuilder();
        this();
        stringBuilder1.append("Can only encode DATA_MATRIX, but got ");
        stringBuilder1.append(stringBuilder);
        this(stringBuilder1.toString());
        throw illegalArgumentException;
      } catch (Exception exception) {
        throw exception;
      } 
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("Found empty contents");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\el.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */