package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.util.List;

public final class dy extends dt {
  private static String a(CharSequence paramCharSequence, String paramString, boolean paramBoolean) {
    List<List<String>> list = dx.a(paramCharSequence, paramString, paramBoolean, false);
    return (list == null || list.isEmpty()) ? "" : ((List<String>)list.get(list.size() - 1)).get(0);
  }
  
  private static void a(String[] paramArrayOfString, HmsScan.EventTime paramEventTime) {
    if (paramArrayOfString != null && paramArrayOfString.length != 0) {
      int i = paramArrayOfString.length;
      for (byte b = 0; b < i; b++)
        dn.a(paramArrayOfString[b], paramEventTime); 
    } 
  }
  
  private static String[] b(CharSequence paramCharSequence, String paramString, boolean paramBoolean) {
    List<List<String>> list = dx.a(paramCharSequence, paramString, paramBoolean, false);
    if (list == null || list.isEmpty())
      return new String[0]; 
    int i = list.size();
    String[] arrayOfString = new String[i];
    for (byte b = 0; b < i; b++)
      arrayOfString[b] = ((List<String>)list.get(b)).get(0); 
    return arrayOfString;
  }
  
  public HmsScan a(z paramz) {
    String str2 = b(paramz);
    if (!str2.startsWith("BEGIN:VEVENT"))
      return null; 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(str2);
    stringBuilder.append("\n");
    String str6 = stringBuilder.toString();
    String str1 = a("SUMMARY", str6, true);
    str2 = a("LOCATION", str6, true);
    String str4 = a("ORGANIZER", str6, true);
    String str3 = a("DESCRIPTION", str6, true);
    String str5 = a("STATUS", str6, true);
    String[] arrayOfString1 = b("DTSTART", str6, true);
    String[] arrayOfString2 = b("DTEND", str6, true);
    HmsScan.EventTime eventTime1 = new HmsScan.EventTime(-1, -1, -1, -1, -1, -1, false, "");
    HmsScan.EventTime eventTime2 = new HmsScan.EventTime(-1, -1, -1, -1, -1, -1, false, "");
    a(arrayOfString1, eventTime1);
    a(arrayOfString2, eventTime2);
    HmsScan.EventInfo eventInfo = new HmsScan.EventInfo(str1, eventTime1, eventTime2, str2, str3, str4, str5);
    return new HmsScan(paramz.d(), a(paramz.g()), str1, HmsScan.EVENT_INFO_FORM, paramz.e(), a(paramz.f()), null, new t(eventInfo));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */