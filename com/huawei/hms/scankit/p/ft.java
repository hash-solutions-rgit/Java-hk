package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import java.util.Map;

public final class ft implements ec {
  private static aj a(ga paramga, int paramInt1, int paramInt2, int paramInt3) {
    fv fv = paramga.a();
    if (fv != null) {
      int k = fv.b();
      int m = fv.a();
      paramInt3 *= 2;
      int i = k + paramInt3;
      int j = paramInt3 + m;
      paramInt1 = Math.max(paramInt1, i);
      paramInt3 = Math.max(paramInt2, j);
      int n = Math.min(paramInt1 / i, paramInt3 / j);
      j = (paramInt1 - k * n) / 2;
      paramInt2 = (paramInt3 - m * n) / 2;
      aj aj = new aj(paramInt1, paramInt3);
      paramInt1 = 0;
      while (paramInt1 < m) {
        i = 0;
        for (paramInt3 = j; i < k; paramInt3 += n) {
          if (fv.a(i, paramInt1) == 1)
            aj.a(paramInt3, paramInt2, n, n); 
          i++;
        } 
        paramInt1++;
        paramInt2 += n;
      } 
      return aj;
    } 
    throw new IllegalStateException();
  }
  
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) throws WriterException {
    if (!paramString.isEmpty()) {
      cn cn;
      if (paramf == f.k) {
        if (paramInt1 >= 0 && paramInt2 >= 0) {
          cn = cn.a;
          byte b = 4;
          int i = b;
          cn cn1 = cn;
          if (paramMap != null) {
            if (paramMap.containsKey(fw.a))
              cn = cn.valueOf(paramMap.get(fw.a).toString()); 
            i = b;
            cn1 = cn;
            if (paramMap.containsKey(fw.f))
              try {
                i = Integer.parseInt(paramMap.get(fw.f).toString());
                cn1 = cn;
              } catch (Exception exception) {
                throw exception;
              }  
          } 
          return a(fx.a((String)exception, cn1, paramMap), paramInt1, paramInt2, i);
        } 
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append("Requested dimensions are too small: ");
        stringBuilder1.append(paramInt1);
        stringBuilder1.append('x');
        stringBuilder1.append(paramInt2);
        throw new IllegalArgumentException(stringBuilder1.toString());
      } 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("Can only encode QR_CODE, but got ");
      stringBuilder.append(cn);
      throw new IllegalArgumentException(stringBuilder.toString());
    } 
    throw new IllegalArgumentException("Found empty contents");
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ft.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */