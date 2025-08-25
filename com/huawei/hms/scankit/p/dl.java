package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.util.ArrayList;
import java.util.List;

public class dl extends dt {
  private static final List<String> c = new ArrayList<String>() {
    
    };
  
  private String b = "";
  
  public HmsScan.DriverInfo a(String[] paramArrayOfString, String paramString) {
    String[] arrayOfString = new String[14];
    arrayOfString[0] = "";
    arrayOfString[1] = "";
    arrayOfString[2] = "";
    arrayOfString[3] = "";
    arrayOfString[4] = "";
    arrayOfString[5] = "";
    arrayOfString[6] = "";
    arrayOfString[7] = "";
    arrayOfString[8] = "";
    arrayOfString[9] = "";
    arrayOfString[10] = "";
    arrayOfString[11] = "";
    arrayOfString[12] = "";
    arrayOfString[13] = "";
    arrayOfString[0] = paramString;
    int i = paramArrayOfString.length;
    byte b = 0;
    boolean bool = false;
    while (b < i) {
      paramString = paramArrayOfString[b];
      if (paramString.length() <= 3)
        return null; 
      int j = c.indexOf(paramString.substring(0, 3));
      if (j != -1) {
        arrayOfString[j] = paramString.substring(3).trim();
        bool = true;
      } 
      b++;
    } 
    if (bool) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(arrayOfString[0]);
      stringBuilder.append(" ");
      stringBuilder.append(arrayOfString[3]);
      stringBuilder.append(" ");
      stringBuilder.append(arrayOfString[1]);
      this.b = stringBuilder.toString();
      return new HmsScan.DriverInfo(arrayOfString[0], arrayOfString[1], arrayOfString[2], arrayOfString[3], arrayOfString[4], arrayOfString[5], arrayOfString[6], arrayOfString[7], arrayOfString[8], arrayOfString[9], arrayOfString[10], arrayOfString[11], arrayOfString[12], arrayOfString[13], null, null, null, null);
    } 
    return null;
  }
  
  public HmsScan a(z paramz) {
    String str = b(paramz);
    if (TextUtils.isEmpty(str))
      return null; 
    if (str.startsWith("@") && str.length() > 34 && str.substring(4, 8).equals("ANSI")) {
      char c2 = str.charAt(1);
      char c1 = str.charAt(3);
      String str1 = str.substring(21, 23);
      HmsScan.DriverInfo driverInfo = a(str.substring(str.indexOf(str1, 23) + 2).split(String.valueOf(c1))[0].split(String.valueOf(c2)), str1);
      if (driverInfo != null)
        return new HmsScan(paramz.d(), a(paramz.g()), this.b, HmsScan.DRIVER_INFO_FORM, paramz.e(), a(paramz.f()), null, new t(driverInfo)); 
    } 
    return null;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dl.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */