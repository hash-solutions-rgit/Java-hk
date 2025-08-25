package com.huawei.hms.scankit.p;

import android.graphics.Point;
import android.util.SparseArray;
import com.huawei.hms.ml.scan.HmsScan;
import java.util.ArrayList;
import java.util.regex.Pattern;

public abstract class dt {
  static final String[] a;
  
  private static final dt[] b = new dt[] { 
      new dm(), new dq(), new dv(), new du(), new dz(), new dk(), new dx(), new dy(), new do(), new dw(), 
      new dr(), new dj(), new di(), new dp(), new ds(), new dl() };
  
  private static final SparseArray<Integer> c;
  
  private static final Pattern d = Pattern.compile("\\d+");
  
  private static final Pattern e = Pattern.compile("&");
  
  private static final Pattern f = Pattern.compile("=");
  
  static {
    a = new String[0];
  }
  
  protected static int a(char paramChar) {
    if (paramChar >= '0' && paramChar <= '9')
      return paramChar - 48; 
    byte b = 97;
    if (paramChar < 'a' || paramChar > 'f') {
      b = 65;
      if (paramChar < 'A' || paramChar > 'F')
        return -1; 
    } 
    return paramChar - b + 10;
  }
  
  protected static int a(f paramf) {
    int i;
    if (paramf == null)
      return HmsScan.FORMAT_UNKNOWN; 
    Integer integer = (Integer)c.get(paramf.ordinal());
    if (integer == null) {
      i = HmsScan.FORMAT_UNKNOWN;
    } else {
      i = integer.intValue();
    } 
    return i;
  }
  
  protected static boolean a(CharSequence paramCharSequence, int paramInt) {
    boolean bool;
    if (paramCharSequence != null && paramInt > 0 && paramInt == paramCharSequence.length() && d.matcher(paramCharSequence).matches()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  protected static Point[] a(aa[] paramArrayOfaa) {
    byte b = 0;
    if (paramArrayOfaa == null || paramArrayOfaa.length <= 0)
      return new Point[0]; 
    Point[] arrayOfPoint = new Point[paramArrayOfaa.length];
    while (b < paramArrayOfaa.length) {
      if (paramArrayOfaa[b] != null)
        arrayOfPoint[b] = new Point((int)paramArrayOfaa[b].a(), (int)paramArrayOfaa[b].b()); 
      b++;
    } 
    return arrayOfPoint;
  }
  
  public static HmsScan[] a(z[] paramArrayOfz) {
    byte b = 0;
    if (paramArrayOfz == null || paramArrayOfz.length <= 0)
      return new HmsScan[0]; 
    HmsScan[] arrayOfHmsScan = new HmsScan[paramArrayOfz.length];
    while (b < paramArrayOfz.length) {
      if (paramArrayOfz[b] == null) {
        arrayOfHmsScan[b] = null;
      } else {
        arrayOfHmsScan[b] = c(paramArrayOfz[b]);
      } 
      b++;
    } 
    return arrayOfHmsScan;
  }
  
  static String[] a(String paramString1, String paramString2, char paramChar, boolean paramBoolean) {
    String[] arrayOfString;
    int j = paramString2.length();
    String str = null;
    ArrayList<String> arrayList = null;
    int i = 0;
    while (i < j) {
      i = paramString2.indexOf(paramString1, i);
      if (i < 0)
        break; 
      int k = i + paramString1.length();
      boolean bool = true;
      i = k;
      while (bool) {
        i = paramString2.indexOf(paramChar, i);
        if (i < 0) {
          i = paramString2.length();
        } else {
          if (b(paramString2, i) % 2 != 0) {
            i++;
            continue;
          } 
          ArrayList<String> arrayList1 = arrayList;
          if (arrayList == null)
            arrayList1 = new ArrayList(3); 
          String str2 = b(paramString2.substring(k, i));
          String str1 = str2;
          if (paramBoolean)
            str1 = str2.trim(); 
          arrayList1.add(str1);
          i++;
          arrayList = arrayList1;
        } 
        bool = false;
      } 
    } 
    if (arrayList == null) {
      paramString1 = str;
    } else {
      arrayOfString = arrayList.<String>toArray(a);
    } 
    return arrayOfString;
  }
  
  private static int b(CharSequence paramCharSequence, int paramInt) {
    paramInt--;
    byte b = 0;
    while (paramInt >= 0 && paramCharSequence.charAt(paramInt) == '\\') {
      b++;
      paramInt--;
    } 
    return b;
  }
  
  protected static String b(z paramz) {
    String str2 = paramz.d();
    if (str2 == null)
      return ""; 
    String str1 = str2;
    if (str2.startsWith("﻿"))
      str1 = str2.substring(1); 
    return str1;
  }
  
  protected static String b(String paramString) {
    int i = paramString.indexOf('\\');
    if (i < 0)
      return paramString; 
    int j = paramString.length();
    StringBuilder stringBuilder = new StringBuilder(j - 1);
    stringBuilder.append(paramString.toCharArray(), 0, i);
    boolean bool = false;
    while (i < j) {
      char c = paramString.charAt(i);
      if (bool || c != '\\') {
        stringBuilder.append(c);
        bool = false;
      } else {
        bool = true;
      } 
      i++;
    } 
    return stringBuilder.toString();
  }
  
  static String b(String paramString1, String paramString2, char paramChar, boolean paramBoolean) {
    String[] arrayOfString = a(paramString1, paramString2, paramChar, paramBoolean);
    return (arrayOfString == null || arrayOfString.length == 0 || arrayOfString[0] == null) ? "" : arrayOfString[0];
  }
  
  public static HmsScan c(z paramz) {
    if (paramz == null)
      return null; 
    dt[] arrayOfDt = b;
    int i = arrayOfDt.length;
    for (byte b = 0; b < i; b++) {
      HmsScan hmsScan = arrayOfDt[b].a(paramz);
      if (hmsScan != null)
        return hmsScan; 
    } 
    return (new HmsScan(paramz.d(), a(paramz.g()), paramz.d(), HmsScan.PURE_TEXT_FORM, paramz.e(), a(paramz.f()), null, null)).setZoomValue(paramz.a());
  }
  
  protected static String c(String paramString) {
    if (paramString == null)
      return paramString; 
    int i;
    for (i = paramString.length(); i > 0 && paramString.charAt(i - 1) <= ' '; i--);
    String str = paramString;
    if (i < paramString.length())
      str = paramString.substring(0, i); 
    return str;
  }
  
  public abstract HmsScan a(z paramz);
  
  static {
    SparseArray<Integer> sparseArray = new SparseArray();
    c = sparseArray;
    sparseArray.put(f.a.ordinal(), Integer.valueOf(HmsScan.AZTEC_SCAN_TYPE));
    sparseArray.put(f.b.ordinal(), Integer.valueOf(HmsScan.CODABAR_SCAN_TYPE));
    sparseArray.put(f.c.ordinal(), Integer.valueOf(HmsScan.CODE39_SCAN_TYPE));
    sparseArray.put(f.d.ordinal(), Integer.valueOf(HmsScan.CODE93_SCAN_TYPE));
    sparseArray.put(f.e.ordinal(), Integer.valueOf(HmsScan.CODE128_SCAN_TYPE));
    sparseArray.put(f.f.ordinal(), Integer.valueOf(HmsScan.DATAMATRIX_SCAN_TYPE));
    sparseArray.put(f.g.ordinal(), Integer.valueOf(HmsScan.EAN8_SCAN_TYPE));
    sparseArray.put(f.h.ordinal(), Integer.valueOf(HmsScan.EAN13_SCAN_TYPE));
    sparseArray.put(f.i.ordinal(), Integer.valueOf(HmsScan.ITF14_SCAN_TYPE));
    sparseArray.put(f.j.ordinal(), Integer.valueOf(HmsScan.PDF417_SCAN_TYPE));
    sparseArray.put(f.k.ordinal(), Integer.valueOf(HmsScan.QRCODE_SCAN_TYPE));
    sparseArray.put(f.l.ordinal(), Integer.valueOf(HmsScan.UPCCODE_A_SCAN_TYPE));
    sparseArray.put(f.m.ordinal(), Integer.valueOf(HmsScan.UPCCODE_E_SCAN_TYPE));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dt.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */