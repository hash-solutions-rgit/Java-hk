package com.huawei.hms.framework.network.grs.local;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class e {
  public static final Set<String> a = Collections.unmodifiableSet(new HashSet<String>(16) {
      
      });
  
  private static final String b = "e";
  
  public static String a(String paramString, GrsBaseInfo paramGrsBaseInfo) {
    if (TextUtils.isEmpty(paramString)) {
      Logger.w(b, "routeBy must be not empty string or null.");
      return null;
    } 
    if ("no_route".equals(paramString) || "unconditional".equals(paramString)) {
      Logger.v(b, "routeBy equals NO_ROUTE_POLICY");
      return "no_route_country";
    } 
    return b(paramString, paramGrsBaseInfo);
  }
  
  private static String b(String paramString, GrsBaseInfo paramGrsBaseInfo) {
    String str1;
    String str3 = paramGrsBaseInfo.getSerCountry();
    String str4 = paramGrsBaseInfo.getRegCountry();
    String str2 = paramGrsBaseInfo.getIssueCountry();
    String[] arrayOfString = paramString.split(">");
    int i = arrayOfString.length;
    byte b = 0;
    while (true) {
      if (b < i) {
        String str = arrayOfString[b];
        if (a.contains(str.trim())) {
          if ("ser_country".equals(str.trim()) && !TextUtils.isEmpty(str3)) {
            String str5 = str3;
            break;
          } 
          if ("reg_country".equals(str.trim()) && !TextUtils.isEmpty(str4)) {
            String str5 = str4;
            break;
          } 
          if ("issue_country".equals(str.trim()) && !TextUtils.isEmpty(str2)) {
            String str5 = str2;
            break;
          } 
        } 
        b++;
        continue;
      } 
      str1 = "";
      break;
    } 
    return str1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\local\e.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */