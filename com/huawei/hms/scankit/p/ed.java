package com.huawei.hms.scankit.p;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public final class ed implements ec {
  private static aj a(ee paramee, int paramInt1, int paramInt2, int paramInt3) {
    aj aj = paramee.a();
    if (aj != null) {
      int k = aj.c();
      int m = aj.d();
      paramInt3 *= 2;
      int i = k + paramInt3;
      int j = paramInt3 + m;
      paramInt1 = Math.max(paramInt1, i);
      paramInt3 = Math.max(paramInt2, j);
      int n = Math.min(paramInt1 / i, paramInt3 / j);
      j = (paramInt1 - k * n) / 2;
      paramInt2 = (paramInt3 - m * n) / 2;
      aj aj1 = new aj(paramInt1, paramInt3);
      paramInt1 = 0;
      while (paramInt1 < m) {
        i = 0;
        for (paramInt3 = j; i < k; paramInt3 += n) {
          if (aj.a(i, paramInt1))
            aj1.a(paramInt3, paramInt2, n, n); 
          i++;
        } 
        paramInt1++;
        paramInt2 += n;
      } 
      return aj1;
    } 
    throw new IllegalStateException();
  }
  
  private static aj a(String paramString, f paramf, int paramInt1, int paramInt2, Charset paramCharset, int paramInt3, int paramInt4, int paramInt5) {
    if (paramf == f.a)
      return a(eg.a(paramString.getBytes(paramCharset), paramInt3, paramInt4), paramInt1, paramInt2, paramInt5); 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      StringBuilder stringBuilder = new StringBuilder();
      this();
      stringBuilder.append("Can only encode AZTEC, but got ");
      stringBuilder.append(paramf);
      this(stringBuilder.toString());
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) {
    Charset charset1 = StandardCharsets.ISO_8859_1;
    int i = 33;
    int m = 0;
    int j = 0;
    byte b = 4;
    Charset charset2 = charset1;
    int k = i;
    int n = b;
    if (paramMap != null) {
      if (paramMap.containsKey(fw.b))
        charset1 = Charset.forName(paramMap.get(fw.b).toString()); 
      if (paramMap.containsKey(fw.a))
        try {
          i = Integer.parseInt(paramMap.get(fw.a).toString());
        } catch (Exception null) {
          throw exception;
        }  
      if (paramMap.containsKey(fw.j))
        try {
          j = Integer.parseInt(paramMap.get(fw.j).toString());
        } catch (Exception null) {
          throw exception;
        }  
      charset2 = charset1;
      k = i;
      m = j;
      n = b;
      if (paramMap.containsKey(fw.f))
        try {
          n = Integer.parseInt(paramMap.get(fw.f).toString());
          charset2 = charset1;
          k = i;
          m = j;
        } catch (Exception exception) {
          throw exception;
        }  
    } 
    return a((String)exception, paramf, paramInt1, paramInt2, charset2, k, m, n);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ed.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */