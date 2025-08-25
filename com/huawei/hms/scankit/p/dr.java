package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.util.regex.Pattern;

public final class dr extends dt {
  private static final Pattern b = Pattern.compile("market://[\\s\\S]*", 2);
  
  public HmsScan a(z paramz) {
    String str = b(paramz);
    if (TextUtils.isEmpty(str))
      return null; 
    if (!b.matcher(str).matches())
      return null; 
    HmsScan.LinkUrl linkUrl = new HmsScan.LinkUrl("", "");
    return new HmsScan(paramz.d(), a(paramz.g()), str, HmsScan.URL_FORM, paramz.e(), a(paramz.f()), null, new t(linkUrl));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dr.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */