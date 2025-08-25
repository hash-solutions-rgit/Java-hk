package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class dm extends dt {
  private static final Pattern b = Pattern.compile("mailto:([\\s\\S]+)", 2);
  
  private static final Pattern c = Pattern.compile("&");
  
  private static final Pattern d = Pattern.compile("subject=([\\s\\S]+)", 2);
  
  private static final Pattern e = Pattern.compile("body=([\\s\\S]+)", 2);
  
  static String a(String paramString) {
    try {
      String str = URLDecoder.decode(paramString, "UTF-8");
      paramString = str;
    } catch (UnsupportedEncodingException unsupportedEncodingException) {}
    return paramString;
  }
  
  public HmsScan a(z paramz) {
    String str2;
    String str1 = b(paramz);
    if (TextUtils.isEmpty(str1))
      return null; 
    if (!b.matcher(str1).matches())
      return null; 
    String str3 = str1.substring(7);
    int i = str3.indexOf('?');
    if (i == 0)
      return null; 
    str1 = "";
    if (i < 0) {
      str2 = "";
    } else {
      String str = str3.substring(0, i);
      String[] arrayOfString = c.split(str3.substring(i + 1));
      int j = arrayOfString.length;
      i = 0;
      str2 = "";
      while (i < j) {
        String str4;
        String str5 = arrayOfString[i];
        Matcher matcher1 = d.matcher(str5);
        Matcher matcher2 = e.matcher(str5);
        if (matcher1.matches()) {
          str4 = matcher1.group(1);
        } else {
          str4 = str1;
          if (matcher2.matches()) {
            str2 = matcher2.group(1);
            str4 = str1;
          } 
        } 
        i++;
        str1 = str4;
      } 
      str3 = str;
    } 
    HmsScan.EmailContent emailContent = new HmsScan.EmailContent(str3, a(str1), a(str2), HmsScan.EmailContent.OTHER_USE_TYPE);
    return new HmsScan(paramz.d(), a(paramz.g()), str3, HmsScan.EMAIL_CONTENT_FORM, paramz.e(), a(paramz.f()), null, new t(emailContent));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dm.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */