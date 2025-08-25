package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.util.regex.Pattern;

public final class du extends dt {
  private static final Pattern b = Pattern.compile("(?:mmsto|smsto):([\\s\\S]+)", 2);
  
  public HmsScan a(z paramz) {
    String str3;
    String str1 = b(paramz);
    if (TextUtils.isEmpty(str1))
      return null; 
    if (!b.matcher(str1).matches())
      return null; 
    String str2 = str1.substring(6);
    int i = str2.indexOf(':');
    if (i >= 0) {
      str1 = str2.substring(0, i);
      str2 = str2.substring(i + 1);
    } else {
      str1 = str2;
      str2 = "";
    } 
    if (str2.isEmpty()) {
      str3 = str1;
    } else {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(str1);
      stringBuilder.append("\n");
      stringBuilder.append(str2);
      str3 = stringBuilder.toString();
    } 
    HmsScan.SmsContent smsContent = new HmsScan.SmsContent(str2, str1);
    return new HmsScan(paramz.d(), a(paramz.g()), str3, HmsScan.SMS_FORM, paramz.e(), a(paramz.f()), null, new t(smsContent));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\du.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */