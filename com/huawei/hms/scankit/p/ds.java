package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;

public final class ds extends dt {
  public HmsScan a(z paramz) {
    int i = a(paramz.g());
    if (i != HmsScan.EAN13_SCAN_TYPE && i != HmsScan.EAN8_SCAN_TYPE && i != HmsScan.UPCCODE_A_SCAN_TYPE && i != HmsScan.UPCCODE_E_SCAN_TYPE)
      return null; 
    String str = b(paramz);
    return !a(str, str.length()) ? null : new HmsScan(str, a(paramz.g()), str, HmsScan.ARTICLE_NUMBER_FORM, paramz.e(), a(paramz.f()), null, null);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ds.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */