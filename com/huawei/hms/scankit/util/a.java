package com.huawei.hms.scankit.util;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

public class a {
  private static final Pattern a = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");
  
  private static String a(String paramString) {
    if (TextUtils.isEmpty(paramString))
      return paramString; 
    int j = paramString.length();
    int i = 1;
    if (1 == j)
      return String.valueOf('*'); 
    StringBuilder stringBuilder = new StringBuilder(j);
    byte b = 0;
    while (b < j) {
      char c1 = paramString.charAt(b);
      int k = i;
      char c = c1;
      if (a.matcher(String.valueOf(c1)).matches()) {
        c = c1;
        if (i % 2 == 0)
          c = '*'; 
        k = i + 1;
      } 
      stringBuilder.append(c);
      b++;
      i = k;
    } 
    return stringBuilder.toString();
  }
  
  private static String a(String paramString, boolean paramBoolean) {
    StringBuilder stringBuilder = new StringBuilder(512);
    if (!TextUtils.isEmpty(paramString))
      if (paramBoolean) {
        stringBuilder.append(a(paramString));
      } else {
        stringBuilder.append(paramString);
      }  
    return stringBuilder.toString();
  }
  
  private static Throwable a(Throwable paramThrowable) {
    return paramThrowable;
  }
  
  public static void a(String paramString1, String paramString2) {
    if (TextUtils.isEmpty(paramString2))
      return; 
    Log.d(paramString1, a(paramString2, false));
  }
  
  public static void a(String paramString1, String paramString2, Throwable paramThrowable) {
    if (TextUtils.isEmpty(paramString2) && paramThrowable == null)
      return; 
    Log.w(paramString1, a(paramString2, false), a(paramThrowable));
  }
  
  public static void b(String paramString1, String paramString2) {
    if (TextUtils.isEmpty(paramString2))
      return; 
    Log.i(paramString1, a(paramString2, false));
  }
  
  public static void c(String paramString1, String paramString2) {
    if (TextUtils.isEmpty(paramString2))
      return; 
    Log.w(paramString1, a(paramString2, false));
  }
  
  public static void d(String paramString1, String paramString2) {
    if (TextUtils.isEmpty(paramString2))
      return; 
    Log.e(paramString1, a(paramString2, false));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scanki\\util\a.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */