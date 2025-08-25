package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class dv extends dt {
  private static final Pattern b = Pattern.compile("tel:([\\s\\S]+)", 2);
  
  public HmsScan a(z paramz) {
    String str1 = b(paramz);
    if (TextUtils.isEmpty(str1))
      return null; 
    Matcher matcher = b.matcher(str1);
    if (!matcher.matches())
      return null; 
    String str2 = matcher.group(1);
    HmsScan.TelPhoneNumber telPhoneNumber = new HmsScan.TelPhoneNumber(HmsScan.TelPhoneNumber.OTHER_USE_TYPE, str2);
    return new HmsScan(paramz.d(), a(paramz.g()), str2, HmsScan.TEL_PHONE_NUMBER_FORM, paramz.e(), a(paramz.f()), null, new t(telPhoneNumber));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dv.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */