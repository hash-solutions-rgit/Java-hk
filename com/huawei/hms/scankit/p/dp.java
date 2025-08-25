package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;

public final class dp extends dt {
  public HmsScan a(z paramz) {
    if (a(paramz.g()) != HmsScan.EAN13_SCAN_TYPE)
      return null; 
    String str = b(paramz);
    return (str.length() != 13) ? null : ((!str.startsWith("978") && !str.startsWith("979")) ? null : new HmsScan(paramz.d(), a(paramz.g()), str, HmsScan.ISBN_NUMBER_FORM, paramz.e(), a(paramz.f()), null, null));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dp.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */