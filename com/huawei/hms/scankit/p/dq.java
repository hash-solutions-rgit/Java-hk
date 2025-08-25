package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class dq extends dt {
  private static final Pattern b = Pattern.compile("geo:([\\s\\-0-9.]+),([\\s\\-0-9.]+)(?:[,?].*)?", 2);
  
  public HmsScan a(z paramz) {
    String str = b(paramz);
    Matcher matcher = b.matcher(str);
    if (!matcher.matches())
      return null; 
    try {
      double d2 = Double.parseDouble(matcher.group(1));
      double d1 = Double.parseDouble(matcher.group(2));
      HmsScan.LocationCoordinate locationCoordinate = new HmsScan.LocationCoordinate(d2, d1);
      return new HmsScan(paramz.d(), a(paramz.g()), str, HmsScan.LOCATION_COORDINATE_FORM, paramz.e(), a(paramz.f()), null, new t(locationCoordinate));
    } catch (NumberFormatException numberFormatException) {
      return null;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dq.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */