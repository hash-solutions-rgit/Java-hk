package com.huawei.hms.scankit.p;

import java.util.Map;

public final class bh extends bl {
  private final bl a = new bb();
  
  private static z a(z paramz) throws e {
    String str = paramz.d();
    if (str.charAt(0) == '0')
      return new z(str.substring(1), null, paramz.f(), f.l); 
    throw e.a();
  }
  
  protected int a(ai paramai, int[] paramArrayOfint, StringBuilder paramStringBuilder) throws e {
    return this.a.a(paramai, paramArrayOfint, paramStringBuilder);
  }
  
  f a() {
    return f.l;
  }
  
  public z a(int paramInt, ai paramai, Map<h, ?> paramMap) throws e {
    return a(this.a.a(paramInt, paramai, paramMap));
  }
  
  public z a(int paramInt, ai paramai, int[] paramArrayOfint, Map<h, ?> paramMap) throws e {
    return a(this.a.a(paramInt, paramai, paramArrayOfint, paramMap));
  }
  
  public z a(ah paramah, Map<h, ?> paramMap) throws e {
    return a(this.a.a(paramah, paramMap));
  }
  
  public boolean a(int paramInt1, int paramInt2, ai paramai) {
    return paramai.a(paramInt2, paramInt2 - paramInt1 + paramInt2, false, false);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bh.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */