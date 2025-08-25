package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class dk extends dt {
  private static final Pattern b = Pattern.compile("(?:MEBKM:)([\\s\\S]+)", 2);
  
  private static final Pattern c = Pattern.compile("(?:http:/?(?!/)|http//)([\\s\\S]+)", 2);
  
  private static String a(String[] paramArrayOfString, String paramString) {
    int i = paramArrayOfString.length;
    for (byte b = 0; b < i; b++) {
      String str = paramArrayOfString[b];
      if (str.startsWith(paramString))
        return b(str.substring(paramString.length())); 
    } 
    return "";
  }
  
  public HmsScan a(z paramz) {
    String str2 = b(paramz);
    if (TextUtils.isEmpty(str2))
      return null; 
    Matcher matcher1 = b.matcher(str2);
    if (!matcher1.matches())
      return null; 
    String[] arrayOfString = matcher1.group(1).split("(?<=(?<!\\\\)(?:\\\\\\\\){0,100});");
    String str4 = a(arrayOfString, "TITLE:");
    String str3 = c(a(arrayOfString, "URL:"));
    if (str3.length() == 0)
      return null; 
    Matcher matcher2 = c.matcher(str3);
    String str1 = str3;
    if (matcher2.matches()) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(str3.substring(0, 4));
      stringBuilder.append("://");
      stringBuilder.append(matcher2.group(1));
      str1 = stringBuilder.toString();
    } 
    HmsScan.LinkUrl linkUrl = new HmsScan.LinkUrl(str4, str1);
    return new HmsScan(paramz.d(), a(paramz.g()), str1, HmsScan.URL_FORM, paramz.e(), a(paramz.f()), null, new t(linkUrl));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dk.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */