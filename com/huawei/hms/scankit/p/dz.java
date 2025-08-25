package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class dz extends dt {
  private static final Pattern b = Pattern.compile("WIFI:[^:]", 2);
  
  private static int a(String paramString) {
    return (paramString == null) ? HmsScan.WiFiConnectionInfo.NO_PASSWORD_MODE_TYPE : (paramString.equalsIgnoreCase("WEP") ? HmsScan.WiFiConnectionInfo.WPA_MODE_TYPE : (paramString.equalsIgnoreCase("WPA") ? HmsScan.WiFiConnectionInfo.WEP_MODE_TYPE : HmsScan.WiFiConnectionInfo.NO_PASSWORD_MODE_TYPE));
  }
  
  public HmsScan a(z paramz) {
    String str3 = b(paramz);
    if (TextUtils.isEmpty(str3))
      return null; 
    Matcher matcher = b.matcher(str3);
    if (!matcher.find() || matcher.start() != 0)
      return null; 
    str3 = str3.substring(5);
    String str2 = str3;
    if (!str3.endsWith(";")) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(str3);
      stringBuilder.append(";");
      str2 = stringBuilder.toString();
    } 
    str3 = b("S:", str2, ';', false);
    if (str3 == null || str3.isEmpty())
      return null; 
    String str4 = b("P:", str2, ';', false);
    String str5 = b("T:", str2, ';', false);
    StringBuilder stringBuilder2 = new StringBuilder();
    stringBuilder2.append(str3);
    if (str4 == null || str4.isEmpty()) {
      str2 = "";
      stringBuilder2.append(str2);
      str2 = stringBuilder2.toString();
      wiFiConnectionInfo = new HmsScan.WiFiConnectionInfo(str3, str4, a(str5));
      return new HmsScan(paramz.d(), a(paramz.g()), str2, HmsScan.WIFI_CONNECT_INFO_FORM, paramz.e(), a(paramz.f()), null, new t(wiFiConnectionInfo));
    } 
    StringBuilder stringBuilder1 = new StringBuilder();
    stringBuilder1.append(" ");
    stringBuilder1.append(str4);
    String str1 = stringBuilder1.toString();
    stringBuilder2.append(str1);
    str1 = stringBuilder2.toString();
    HmsScan.WiFiConnectionInfo wiFiConnectionInfo = new HmsScan.WiFiConnectionInfo((String)wiFiConnectionInfo, str4, a(str5));
    return new HmsScan(paramz.d(), a(paramz.g()), str1, HmsScan.WIFI_CONNECT_INFO_FORM, paramz.e(), a(paramz.f()), null, new t(wiFiConnectionInfo));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dz.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */