package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class dj extends dt {
  private static final Pattern b = Pattern.compile("(?:BIZCARD:)([\\s\\S]+)", 2);
  
  private static HmsScan.PeopleName a(String paramString1, String paramString2, String paramString3) {
    HmsScan.PeopleName peopleName = new HmsScan.PeopleName("", "", "", "", "", "", "");
    peopleName.givenName = paramString1;
    peopleName.familyName = paramString2;
    peopleName.fullName = paramString3;
    return peopleName;
  }
  
  private static String a(String[] paramArrayOfString, String paramString) {
    int i = paramArrayOfString.length;
    for (byte b = 0; b < i; b++) {
      String str = paramArrayOfString[b];
      if (str.startsWith(paramString))
        return b(str.substring(paramString.length())); 
    } 
    return "";
  }
  
  private static HmsScan.AddressInfo[] a(String paramString) {
    if (paramString != null && !paramString.isEmpty()) {
      int i = HmsScan.AddressInfo.OTHER_USE_TYPE;
      return new HmsScan.AddressInfo[] { new HmsScan.AddressInfo(new String[] { paramString }, i) };
    } 
    return new HmsScan.AddressInfo[0];
  }
  
  private static HmsScan.TelPhoneNumber[] b(String paramString1, String paramString2, String paramString3) {
    ArrayList<HmsScan.TelPhoneNumber> arrayList = new ArrayList(3);
    if (paramString1 != null && !paramString1.isEmpty())
      arrayList.add(new HmsScan.TelPhoneNumber(HmsScan.TelPhoneNumber.OFFICE_USE_TYPE, paramString1)); 
    if (paramString2 != null && !paramString2.isEmpty())
      arrayList.add(new HmsScan.TelPhoneNumber(HmsScan.TelPhoneNumber.FAX_USE_TYPE, paramString2)); 
    if (paramString3 != null && !paramString3.isEmpty())
      arrayList.add(new HmsScan.TelPhoneNumber(HmsScan.TelPhoneNumber.CELLPHONE_NUMBER_USE_TYPE, paramString3)); 
    return arrayList.<HmsScan.TelPhoneNumber>toArray(new HmsScan.TelPhoneNumber[0]);
  }
  
  private static HmsScan.EmailContent[] d(String paramString) {
    return (paramString != null && !paramString.isEmpty()) ? new HmsScan.EmailContent[] { new HmsScan.EmailContent(paramString, "", "", HmsScan.EmailContent.OTHER_USE_TYPE) } : new HmsScan.EmailContent[0];
  }
  
  public HmsScan a(z paramz) {
    String str2 = b(paramz);
    if (TextUtils.isEmpty(str2))
      return null; 
    Matcher matcher = b.matcher(str2);
    if (!matcher.matches())
      return null; 
    String[] arrayOfString = matcher.group(1).split("(?<=(?<!\\\\)(?:\\\\\\\\){0,100});");
    String str1 = a(arrayOfString, "N:");
    String str3 = a(arrayOfString, "X:");
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(str1);
    stringBuilder.append(" ");
    stringBuilder.append(str3);
    String str4 = stringBuilder.toString().trim();
    String str9 = a(arrayOfString, "T:");
    String str5 = a(arrayOfString, "C:");
    String str8 = a(arrayOfString, "A:");
    String str6 = a(arrayOfString, "B:");
    String str7 = a(arrayOfString, "M:");
    String str11 = a(arrayOfString, "F:");
    String str10 = a(arrayOfString, "E:");
    HmsScan.ContactDetail contactDetail = new HmsScan.ContactDetail(a(str1, str3, str4), str9, str5, b(str6, str11, str7), d(str10), a(str8), new String[0]);
    return new HmsScan(paramz.d(), a(paramz.g()), str4, HmsScan.CONTACT_DETAIL_FORM, paramz.e(), a(paramz.f()), null, new t(contactDetail));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dj.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */