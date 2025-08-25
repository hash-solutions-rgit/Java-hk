package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import java.util.Map;

public final class fi implements ec {
  private final fe a = new fe();
  
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) throws WriterException {
    fe fe1;
    if (paramf == f.l) {
      fe1 = this.a;
      StringBuilder stringBuilder1 = new StringBuilder();
      stringBuilder1.append('0');
      stringBuilder1.append(paramString);
      return fe1.a(stringBuilder1.toString(), f.h, paramInt1, paramInt2, paramMap);
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Can only encode UPC-A, but got ");
    stringBuilder.append(fe1);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fi.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */