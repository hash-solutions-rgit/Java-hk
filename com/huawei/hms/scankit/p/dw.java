package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class dw extends dt {
  private static final Pattern b = Pattern.compile("(?:uri|url):([\\s\\S]*)", 2);
  
  private static final Pattern c = Pattern.compile("(?:http:/?(?!/)|http//)([\\s\\S]+)", 2);
  
  public HmsScan a(z paramz) {
    String str1 = b(paramz);
    if (TextUtils.isEmpty(str1))
      return null; 
    if (!b.matcher(str1).matches())
      return null; 
    String str2 = str1.substring(4);
    Matcher matcher = c.matcher(str2);
    str1 = str2;
    if (matcher.matches()) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(str2.substring(0, 4));
      stringBuilder.append("://");
      stringBuilder.append(matcher.group(1));
      str1 = stringBuilder.toString();
    } 
    str2 = c(str1);
    HmsScan.LinkUrl linkUrl = new HmsScan.LinkUrl("", "");
    return new HmsScan(paramz.d(), a(paramz.g()), str2, HmsScan.URL_FORM, paramz.e(), a(paramz.f()), null, new t(linkUrl));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dw.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */