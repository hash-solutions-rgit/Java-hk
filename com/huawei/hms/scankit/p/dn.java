package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.util.a;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class dn {
  private static final Pattern a = Pattern.compile("(\\d{4})(\\d{2})(\\d{2})T(\\d{2})(\\d{2})(\\d{2})Z");
  
  private static final Pattern b = Pattern.compile("(\\d{4})(\\d{2})(\\d{2})T(\\d{2})(\\d{2})(\\d{2})");
  
  private static final Pattern c = Pattern.compile("(\\d{4})(\\d{2})(\\d{2})");
  
  private static final Pattern d = Pattern.compile("(\\d{4})(\\d{2})(\\d{2})\\d{6}Z");
  
  private static void a(HmsScan.EventTime paramEventTime, int paramInt1, int paramInt2, int paramInt3) {
    paramEventTime.year = paramInt1;
    paramEventTime.month = paramInt2;
    paramEventTime.day = paramInt3;
  }
  
  static void a(String paramString, HmsScan.EventTime paramEventTime) {
    Matcher matcher3 = a.matcher(paramString);
    Matcher matcher4 = b.matcher(paramString);
    Matcher matcher1 = c.matcher(paramString);
    Matcher matcher2 = d.matcher(paramString);
    try {
      if (matcher3.matches()) {
        a(paramEventTime, Integer.parseInt(matcher3.group(1)), Integer.parseInt(matcher3.group(2)), Integer.parseInt(matcher3.group(3)));
        b(paramEventTime, Integer.parseInt(matcher3.group(4)), Integer.parseInt(matcher3.group(5)), Integer.parseInt(matcher3.group(6)));
        paramEventTime.isUTCTime = true;
        paramEventTime.originalValue = paramString;
      } else if (matcher4.matches()) {
        a(paramEventTime, Integer.parseInt(matcher4.group(1)), Integer.parseInt(matcher4.group(2)), Integer.parseInt(matcher4.group(3)));
        b(paramEventTime, Integer.parseInt(matcher4.group(4)), Integer.parseInt(matcher4.group(5)), Integer.parseInt(matcher4.group(6)));
        paramEventTime.originalValue = paramString;
      } else if (matcher1.matches()) {
        a(paramEventTime, Integer.parseInt(matcher1.group(1)), Integer.parseInt(matcher1.group(2)), Integer.parseInt(matcher1.group(3)));
        paramEventTime.originalValue = paramString;
      } else if (matcher2.matches()) {
        a(paramEventTime, Integer.parseInt(matcher2.group(1)), Integer.parseInt(matcher2.group(2)), Integer.parseInt(matcher2.group(3)));
      } 
    } catch (NullPointerException nullPointerException) {
      a.d("exception", "NullPointerException");
    } 
  }
  
  private static void b(HmsScan.EventTime paramEventTime, int paramInt1, int paramInt2, int paramInt3) {
    paramEventTime.hours = paramInt1;
    paramEventTime.minutes = paramInt2;
    paramEventTime.seconds = paramInt3;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */