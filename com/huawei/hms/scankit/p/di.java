package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class di extends dt {
  private static final Pattern b = Pattern.compile("(?:MECARD:)([\\s\\S]+)", 2);
  
  private static HmsScan.PeopleName a(String paramString1, String paramString2) {
    String[] arrayOfString;
    HmsScan.PeopleName peopleName = new HmsScan.PeopleName("", "", "", "", "", "", "");
    peopleName.spelling = paramString2;
    int i = paramString1.indexOf(",");
    if (i < 0) {
      peopleName.fullName = paramString1;
      arrayOfString = paramString1.split(" ");
      if (arrayOfString.length > 0)
        peopleName.givenName = arrayOfString[0]; 
      if (arrayOfString.length > 1)
        peopleName.familyName = arrayOfString[1]; 
    } else {
      peopleName.familyName = arrayOfString.substring(0, i);
      int j = i + 1;
      i = arrayOfString.indexOf(",", j);
      if (i < 0) {
        peopleName.givenName = arrayOfString.substring(j);
      } else {
        peopleName.givenName = arrayOfString.substring(j, i);
      } 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(peopleName.givenName);
      stringBuilder.append(" ");
      stringBuilder.append(peopleName.familyName);
      peopleName.fullName = stringBuilder.toString();
    } 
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
  
  private static HmsScan.AddressInfo[] a(String[] paramArrayOfString) {
    if (paramArrayOfString != null && paramArrayOfString.length != 0) {
      HmsScan.AddressInfo[] arrayOfAddressInfo = new HmsScan.AddressInfo[paramArrayOfString.length];
      for (byte b = 0; b < paramArrayOfString.length; b++) {
        String str = paramArrayOfString[b];
        int i = HmsScan.AddressInfo.OTHER_USE_TYPE;
        arrayOfAddressInfo[b] = new HmsScan.AddressInfo(new String[] { str }, i);
      } 
      return arrayOfAddressInfo;
    } 
    return new HmsScan.AddressInfo[0];
  }
  
  private static HmsScan.EmailContent[] b(String[] paramArrayOfString) {
    byte b = 0;
    if (paramArrayOfString != null && paramArrayOfString.length != 0) {
      HmsScan.EmailContent[] arrayOfEmailContent = new HmsScan.EmailContent[paramArrayOfString.length];
      while (b < paramArrayOfString.length) {
        arrayOfEmailContent[b] = new HmsScan.EmailContent(paramArrayOfString[b], "", "", HmsScan.EmailContent.OTHER_USE_TYPE);
        b++;
      } 
      return arrayOfEmailContent;
    } 
    return new HmsScan.EmailContent[0];
  }
  
  private static String[] b(String[] paramArrayOfString, String paramString) {
    ArrayList<String> arrayList = new ArrayList(5);
    int i = paramArrayOfString.length;
    for (byte b = 0; b < i; b++) {
      String str = paramArrayOfString[b];
      if (str.startsWith(paramString))
        arrayList.add(b(str.substring(paramString.length()))); 
    } 
    return arrayList.<String>toArray(a);
  }
  
  private static HmsScan.TelPhoneNumber[] c(String[] paramArrayOfString) {
    byte b = 0;
    if (paramArrayOfString != null && paramArrayOfString.length != 0) {
      HmsScan.TelPhoneNumber[] arrayOfTelPhoneNumber = new HmsScan.TelPhoneNumber[paramArrayOfString.length];
      while (b < paramArrayOfString.length) {
        arrayOfTelPhoneNumber[b] = new HmsScan.TelPhoneNumber(HmsScan.TelPhoneNumber.OTHER_USE_TYPE, paramArrayOfString[b]);
        b++;
      } 
      return arrayOfTelPhoneNumber;
    } 
    return new HmsScan.TelPhoneNumber[0];
  }
  
  public HmsScan a(z paramz) {
    String str1 = b(paramz);
    if (TextUtils.isEmpty(str1))
      return null; 
    Matcher matcher = b.matcher(str1);
    if (!matcher.matches())
      return null; 
    String[] arrayOfString5 = matcher.group(1).split("(?<=(?<!\\\\)(?:\\\\\\\\){0,100});");
    String str3 = a(arrayOfString5, "N:");
    if (str3.length() == 0)
      return null; 
    String[] arrayOfString3 = b(arrayOfString5, "TEL:");
    String[] arrayOfString4 = b(arrayOfString5, "EMAIL:");
    String[] arrayOfString2 = b(arrayOfString5, "ADR:");
    String[] arrayOfString1 = b(arrayOfString5, "URL:");
    String str2 = a(arrayOfString5, "SOUND:");
    String str4 = a(arrayOfString5, "ORG:");
    HmsScan.ContactDetail contactDetail = new HmsScan.ContactDetail(a(str3, str2), "", str4, c(arrayOfString3), b(arrayOfString4), a(arrayOfString2), arrayOfString1);
    return new HmsScan(paramz.d(), a(paramz.g()), contactDetail.peopleName.fullName, HmsScan.CONTACT_DETAIL_FORM, paramz.e(), a(paramz.f()), null, new t(contactDetail));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\di.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */