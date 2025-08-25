package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.t;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class dx extends dt {
  private static final Pattern b = Pattern.compile("\r?\n[ \t]");
  
  private static final Pattern c = Pattern.compile("=");
  
  private static final Pattern d = Pattern.compile(";");
  
  private static final Pattern e = Pattern.compile("(?<!\\\\);+");
  
  private static HmsScan.PeopleName a(String paramString1, String paramString2) {
    HmsScan.PeopleName peopleName = new HmsScan.PeopleName("", "", "", "", "", "", "");
    if (paramString1 != null) {
      String[] arrayOfString = paramString1.split(";");
      if (arrayOfString.length > 0)
        peopleName.familyName = arrayOfString[0]; 
      if (arrayOfString.length > 1)
        peopleName.givenName = arrayOfString[1]; 
      if (arrayOfString.length > 2)
        peopleName.middleName = arrayOfString[2]; 
      if (arrayOfString.length > 3)
        peopleName.namePrefix = arrayOfString[3]; 
      if (arrayOfString.length > 4)
        peopleName.nameSuffix = arrayOfString[4]; 
    } 
    if (paramString2 != null)
      peopleName.fullName = paramString2; 
    return peopleName;
  }
  
  private static String a(CharSequence paramCharSequence, String paramString) {
    int j = paramCharSequence.length();
    StringBuilder stringBuilder = new StringBuilder(j);
    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
    int i;
    for (i = 0; i < j; i = k + 1) {
      char c = paramCharSequence.charAt(i);
      int k = i;
      if (c != '\n') {
        k = i;
        if (c != '\r')
          if (c != '=') {
            a(byteArrayOutputStream, paramString, stringBuilder);
            stringBuilder.append(c);
            k = i;
          } else {
            k = i;
            if (i < j - 2) {
              c = paramCharSequence.charAt(i + 1);
              k = i;
              if (c != '\r') {
                k = i;
                if (c != '\n') {
                  i += 2;
                  char c1 = paramCharSequence.charAt(i);
                  int n = a(c);
                  int m = a(c1);
                  k = i;
                  if (n >= 0) {
                    k = i;
                    if (m >= 0) {
                      byteArrayOutputStream.write((n << 4) + m);
                      k = i;
                    } 
                  } 
                } 
              } 
            } 
          }  
      } 
    } 
    a(byteArrayOutputStream, paramString, stringBuilder);
    return stringBuilder.toString();
  }
  
  private static String a(String paramString) {
    if (paramString != null && !paramString.isEmpty()) {
      String[] arrayOfString = new String[5];
      byte b = 0;
      int i = 0;
      while (b < 4) {
        int j = paramString.indexOf(';', i);
        if (j >= 0) {
          arrayOfString[b] = paramString.substring(i, j);
          b++;
          i = j + 1;
        } 
      } 
      arrayOfString[b] = paramString.substring(i);
      StringBuilder stringBuilder = new StringBuilder(100);
      a(arrayOfString, 3, stringBuilder);
      a(arrayOfString, 1, stringBuilder);
      a(arrayOfString, 2, stringBuilder);
      a(arrayOfString, 0, stringBuilder);
      a(arrayOfString, 4, stringBuilder);
      return stringBuilder.toString().trim();
    } 
    return null;
  }
  
  static List<List<String>> a(CharSequence paramCharSequence, String paramString, boolean paramBoolean1, boolean paramBoolean2) {
    ArrayList<ArrayList<String>> arrayList;
    int j = paramString.length();
    int i = 0;
    String str = null;
    while (i < j) {
      int m;
      ArrayList<ArrayList<String>> arrayList1;
      List<String> list;
      String str2;
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("(?:^|\n)");
      stringBuilder.append(paramCharSequence);
      stringBuilder.append("(?:;([^:\n(?![ |\t])]*))?:");
      Matcher matcher = Pattern.compile(stringBuilder.toString()).matcher(paramString);
      int k = i;
      if (i > 0)
        k = i - 1; 
      if (!matcher.find(k))
        break; 
      int n = matcher.end(0);
      String str1 = matcher.group(1);
      if (str1 != null) {
        String[] arrayOfString = d.split(str1);
        int i1 = arrayOfString.length;
        m = 0;
        i = m;
        ArrayList<String> arrayList2 = null;
        str1 = null;
        while (true) {
          list = arrayList2;
          k = i;
          str2 = str1;
          if (m < i1) {
            str2 = arrayOfString[m];
            list = arrayList2;
            if (arrayList2 == null)
              list = new ArrayList(1); 
            list.add(str2);
            String[] arrayOfString1 = c.split(str2, 2);
            k = i;
            str2 = str1;
            if (arrayOfString1.length > 1) {
              String str3 = arrayOfString1[0];
              str2 = arrayOfString1[1];
              if ("ENCODING".equalsIgnoreCase(str3) && "QUOTED-PRINTABLE".equalsIgnoreCase(str2)) {
                k = 1;
                str2 = str1;
              } else if ("CHARSET".equalsIgnoreCase(str3)) {
                k = i;
              } else {
                "VALUE".equalsIgnoreCase(str3);
                str2 = str1;
                k = i;
              } 
            } 
            m++;
            ArrayList<String> arrayList3 = (ArrayList<String>)list;
            i = k;
            str1 = str2;
            continue;
          } 
          break;
        } 
      } else {
        list = null;
        k = 0;
        str2 = null;
      } 
      i = n;
      while (true) {
        m = paramString.indexOf('\n', i);
        if (m >= 0) {
          if (m < paramString.length() - 1) {
            i = m + 1;
            if (paramString.charAt(i) == ' ' || paramString.charAt(i) == '\t') {
              i = m + 2;
              continue;
            } 
          } 
          if (k != 0 && ((m >= 1 && paramString.charAt(m - 1) == '=') || (m >= 2 && paramString.charAt(m - 2) == '='))) {
            i = m + 1;
            continue;
          } 
        } 
        break;
      } 
      if (m < 0) {
        i = j;
        continue;
      } 
      i = m;
      str1 = str;
      if (m > n) {
        str1 = str;
        if (str == null)
          arrayList1 = new ArrayList(1); 
        i = m;
        if (m >= 1) {
          i = m;
          if (paramString.charAt(m - 1) == '\r')
            i = m - 1; 
        } 
        String str3 = paramString.substring(n, i);
        str = str3;
        if (paramBoolean1)
          str = str3.trim(); 
        if (k != 0) {
          str3 = a(str, str2);
          str = str3;
          if (paramBoolean2)
            str = e.matcher(str3).replaceAll(" ").trim(); 
        } else {
          str3 = str;
          if (paramBoolean2)
            str3 = e.matcher(str).replaceAll(" ").trim(); 
          str = b.matcher(str3).replaceAll("");
        } 
        if (list == null) {
          ArrayList<String> arrayList2 = new ArrayList(1);
          arrayList2.add(str);
          arrayList1.add(arrayList2);
        } else {
          list.add(0, str);
          arrayList1.add(list);
        } 
      } 
      i++;
      arrayList = arrayList1;
    } 
    return (List)arrayList;
  }
  
  private static void a(ByteArrayOutputStream paramByteArrayOutputStream, String paramString, StringBuilder paramStringBuilder) {
    if (paramByteArrayOutputStream.size() > 0) {
      String str;
      byte[] arrayOfByte = paramByteArrayOutputStream.toByteArray();
      if (paramString == null) {
        paramString = new String(arrayOfByte, StandardCharsets.UTF_8);
      } else {
        try {
          String str1 = new String();
          this(arrayOfByte, paramString);
          paramString = str1;
        } catch (UnsupportedEncodingException unsupportedEncodingException) {
          str = new String(arrayOfByte, StandardCharsets.UTF_8);
        } 
      } 
      paramByteArrayOutputStream.reset();
      paramStringBuilder.append(str);
    } 
  }
  
  private static void a(String[] paramArrayOfString, int paramInt, StringBuilder paramStringBuilder) {
    if (paramArrayOfString[paramInt] != null && !paramArrayOfString[paramInt].isEmpty()) {
      if (paramStringBuilder.length() > 0)
        paramStringBuilder.append(' '); 
      paramStringBuilder.append(paramArrayOfString[paramInt]);
    } 
  }
  
  private static HmsScan.TelPhoneNumber[] a(String[] paramArrayOfString1, String[] paramArrayOfString2) {
    int j = paramArrayOfString1.length;
    int i = paramArrayOfString2.length;
    byte b = 0;
    if (j != i)
      return new HmsScan.TelPhoneNumber[0]; 
    HmsScan.TelPhoneNumber[] arrayOfTelPhoneNumber = new HmsScan.TelPhoneNumber[paramArrayOfString1.length];
    while (b < paramArrayOfString1.length) {
      HmsScan.TelPhoneNumber telPhoneNumber = new HmsScan.TelPhoneNumber(HmsScan.TelPhoneNumber.OTHER_USE_TYPE, paramArrayOfString2[b]);
      if (paramArrayOfString1[b] != null)
        if (paramArrayOfString1[b].equals("WORK")) {
          telPhoneNumber.useType = HmsScan.TelPhoneNumber.OFFICE_USE_TYPE;
        } else if (paramArrayOfString1[b].equals("HOME")) {
          telPhoneNumber.useType = HmsScan.TelPhoneNumber.RESIDENTIAL_USE_TYPE;
        } else if (paramArrayOfString1[b].equals("CELL")) {
          telPhoneNumber.useType = HmsScan.TelPhoneNumber.CELLPHONE_NUMBER_USE_TYPE;
        } else if (paramArrayOfString1[b].equals("FAX")) {
          telPhoneNumber.useType = HmsScan.TelPhoneNumber.FAX_USE_TYPE;
        } else {
          telPhoneNumber.useType = HmsScan.TelPhoneNumber.OTHER_USE_TYPE;
        }  
      arrayOfTelPhoneNumber[b] = telPhoneNumber;
      b++;
    } 
    return arrayOfTelPhoneNumber;
  }
  
  private static String[] a(Collection<List<String>> paramCollection) {
    if (paramCollection == null || paramCollection.isEmpty())
      return new String[0]; 
    ArrayList<String> arrayList = new ArrayList(paramCollection.size());
    Iterator<List<String>> iterator = paramCollection.iterator();
    while (iterator.hasNext()) {
      String str = ((List<String>)iterator.next()).get(0);
      if (str != null && !str.isEmpty())
        arrayList.add(str); 
    } 
    return arrayList.<String>toArray(a);
  }
  
  private static String b(CharSequence paramCharSequence, String paramString, boolean paramBoolean1, boolean paramBoolean2) {
    List<String> list;
    List<List<String>> list1 = a(paramCharSequence, paramString, paramBoolean1, paramBoolean2);
    paramCharSequence = "";
    CharSequence charSequence = paramCharSequence;
    if (list1 != null) {
      charSequence = paramCharSequence;
      if (!list1.isEmpty()) {
        Iterator<List<String>> iterator = list1.iterator();
        while (true) {
          charSequence = paramCharSequence;
          if (iterator.hasNext()) {
            list = iterator.next();
            if (list.get(0) != null && !((String)list.get(0)).isEmpty())
              paramCharSequence = list.get(0); 
            continue;
          } 
          break;
        } 
      } 
    } 
    return (String)list;
  }
  
  private static HmsScan.EmailContent[] b(String[] paramArrayOfString1, String[] paramArrayOfString2) {
    int i = paramArrayOfString1.length;
    int j = paramArrayOfString2.length;
    byte b = 0;
    if (i != j)
      return new HmsScan.EmailContent[0]; 
    HmsScan.EmailContent[] arrayOfEmailContent = new HmsScan.EmailContent[paramArrayOfString1.length];
    while (b < paramArrayOfString1.length) {
      HmsScan.EmailContent emailContent = new HmsScan.EmailContent(paramArrayOfString2[b], "", "", HmsScan.EmailContent.OTHER_USE_TYPE);
      if (paramArrayOfString1[b] != null)
        if (paramArrayOfString1[b].equals("WORK")) {
          emailContent.addressType = HmsScan.EmailContent.OFFICE_USE_TYPE;
        } else if (paramArrayOfString1[b].equals("HOME")) {
          emailContent.addressType = HmsScan.TelPhoneNumber.RESIDENTIAL_USE_TYPE;
        }  
      arrayOfEmailContent[b] = emailContent;
      b++;
    } 
    return arrayOfEmailContent;
  }
  
  private static String[] b(Collection<List<String>> paramCollection) {
    if (paramCollection == null || paramCollection.isEmpty())
      return new String[0]; 
    ArrayList<String> arrayList = new ArrayList(paramCollection.size());
    for (List<String> list : paramCollection) {
      String str = list.get(0);
      if (str != null && !str.isEmpty()) {
        String str1 = null;
        byte b = 1;
        while (true) {
          str = str1;
          if (b < list.size()) {
            str = list.get(b);
            int i = str.indexOf('=');
            if (i < 0)
              break; 
            if ("TYPE".equals(str.substring(0, i))) {
              str = str.substring(i + 1);
              break;
            } 
            b++;
            continue;
          } 
          break;
        } 
        arrayList.add(str);
      } 
    } 
    return arrayList.<String>toArray(a);
  }
  
  private static HmsScan.AddressInfo[] c(String[] paramArrayOfString1, String[] paramArrayOfString2) {
    if (paramArrayOfString1.length != paramArrayOfString2.length)
      return new HmsScan.AddressInfo[0]; 
    HmsScan.AddressInfo[] arrayOfAddressInfo = new HmsScan.AddressInfo[paramArrayOfString1.length];
    for (byte b = 0; b < paramArrayOfString1.length; b++) {
      String str = paramArrayOfString2[b];
      int i = HmsScan.AddressInfo.OTHER_USE_TYPE;
      HmsScan.AddressInfo addressInfo = new HmsScan.AddressInfo(new String[] { str }, i);
      if (paramArrayOfString1[b] != null)
        if (paramArrayOfString1[b].equals("WORK")) {
          addressInfo.addressType = HmsScan.AddressInfo.OFFICE_TYPE;
        } else if (paramArrayOfString1[b].equals("HOME")) {
          addressInfo.addressType = HmsScan.AddressInfo.RESIDENTIAL_USE_TYPE;
        }  
      arrayOfAddressInfo[b] = addressInfo;
    } 
    return arrayOfAddressInfo;
  }
  
  public HmsScan a(z paramz) {
    String str2 = b(paramz);
    if (!str2.startsWith("BEGIN:VCARD"))
      return null; 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(str2);
    stringBuilder.append("\n");
    String str4 = stringBuilder.toString();
    String str3 = b("N", str4, true, false);
    if (str3 == null || str3.isEmpty() || (str3.split(";")).length == 0)
      return null; 
    str2 = b("FN", str4, true, false);
    if (str2 != null) {
      String str7 = str2;
      if (str2.isEmpty()) {
        str7 = a(str3);
        List<List<String>> list9 = a("TEL", str4, true, false);
        List<List<String>> list10 = a("EMAIL", str4, true, false);
        List<List<String>> list8 = a("ADR", str4, true, true);
        String str10 = b("ORG", str4, true, true);
        String str11 = b("TITLE", str4, true, false);
        list2 = a("URL", str4, true, false);
        HmsScan.ContactDetail contactDetail2 = new HmsScan.ContactDetail(a(str3, str7), str11, str10, a(b(list9), a(list9)), b(b(list10), a(list10)), c(b(list8), a(list8)), a(list2));
        return new HmsScan(paramz.d(), a(paramz.g()), str7, HmsScan.CONTACT_DETAIL_FORM, paramz.e(), a(paramz.f()), null, new t(contactDetail2));
      } 
      List<List<String>> list6 = a("TEL", (String)list2, true, false);
      List<List<String>> list7 = a("EMAIL", (String)list2, true, false);
      List<List<String>> list5 = a("ADR", (String)list2, true, true);
      String str8 = b("ORG", (String)list2, true, true);
      String str9 = b("TITLE", (String)list2, true, false);
      list2 = a("URL", (String)list2, true, false);
      HmsScan.ContactDetail contactDetail1 = new HmsScan.ContactDetail(a(str3, str7), str9, str8, a(b(list6), a(list6)), b(b(list7), a(list7)), c(b(list5), a(list5)), a(list2));
      return new HmsScan(paramz.d(), a(paramz.g()), str7, HmsScan.CONTACT_DETAIL_FORM, paramz.e(), a(paramz.f()), null, new t(contactDetail1));
    } 
    String str1 = a(str3);
    List<List<String>> list3 = a("TEL", (String)list2, true, false);
    List<List<String>> list4 = a("EMAIL", (String)list2, true, false);
    List<List<String>> list1 = a("ADR", (String)list2, true, true);
    String str5 = b("ORG", (String)list2, true, true);
    String str6 = b("TITLE", (String)list2, true, false);
    List<List<String>> list2 = a("URL", (String)list2, true, false);
    HmsScan.ContactDetail contactDetail = new HmsScan.ContactDetail(a(str3, str1), str6, str5, a(b(list3), a(list3)), b(b(list4), a(list4)), c(b(list1), a(list1)), a(list2));
    return new HmsScan(paramz.d(), a(paramz.g()), str1, HmsScan.CONTACT_DETAIL_FORM, paramz.e(), a(paramz.f()), null, new t(contactDetail));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dx.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */