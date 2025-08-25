package com.huawei.hms.mlsdk.common.internal.client;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

public class SmartLog {
  private static final int LEN_CONST = 2;
  
  private static final Pattern M_PATTERN = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");
  
  private static final char STAR = '*';
  
  public static void d(String paramString1, String paramString2) {}
  
  public static void d(String paramString1, String paramString2, String paramString3) {}
  
  public static void d(String paramString1, String paramString2, String paramString3, Throwable paramThrowable) {}
  
  public static void d(String paramString1, String paramString2, Throwable paramThrowable) {}
  
  public static void d(String paramString1, String paramString2, Throwable paramThrowable, boolean paramBoolean) {}
  
  public static void d(String paramString1, String paramString2, boolean paramBoolean) {}
  
  public static void e(String paramString1, String paramString2) {
    if (!TextUtils.isEmpty(paramString2))
      Log.e(paramString1, getLogMsg(paramString2, false)); 
  }
  
  public static void e(String paramString1, String paramString2, String paramString3) {
    if (!TextUtils.isEmpty(paramString2) || !TextUtils.isEmpty(paramString3))
      Log.e(paramString1, getLogMsg(paramString2, paramString3)); 
  }
  
  public static void e(String paramString1, String paramString2, String paramString3, Throwable paramThrowable) {
    if (!TextUtils.isEmpty(paramString2) || !TextUtils.isEmpty(paramString3))
      Log.e(paramString1, getLogMsg(paramString2, paramString3), getNewThrowable(paramThrowable)); 
  }
  
  public static void e(String paramString1, String paramString2, Throwable paramThrowable) {
    if (!TextUtils.isEmpty(paramString2) || paramThrowable != null)
      Log.e(paramString1, getLogMsg(paramString2, false), getNewThrowable(paramThrowable)); 
  }
  
  public static void e(String paramString1, String paramString2, Throwable paramThrowable, boolean paramBoolean) {
    if (!TextUtils.isEmpty(paramString2) || paramThrowable != null)
      Log.e(paramString1, getLogMsg(paramString2, paramBoolean), getNewThrowable(paramThrowable)); 
  }
  
  public static void e(String paramString1, String paramString2, boolean paramBoolean) {
    if (!TextUtils.isEmpty(paramString2))
      Log.e(paramString1, getLogMsg(paramString2, paramBoolean)); 
  }
  
  private static String formatLogWithStar(String paramString) {
    if (TextUtils.isEmpty(paramString))
      return paramString; 
    int j = paramString.length();
    int i = 1;
    if (1 == j)
      return "*"; 
    StringBuilder stringBuilder = new StringBuilder(j);
    byte b = 0;
    while (b < j) {
      char c1 = paramString.charAt(b);
      int k = i;
      char c = c1;
      if (M_PATTERN.matcher(String.valueOf(c1)).matches()) {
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
  
  private static String getLogMsg(String paramString1, String paramString2) {
    StringBuilder stringBuilder = new StringBuilder(512);
    if (!TextUtils.isEmpty(paramString1))
      stringBuilder.append(paramString1); 
    if (!TextUtils.isEmpty(paramString2))
      stringBuilder.append(formatLogWithStar(paramString2)); 
    return stringBuilder.toString();
  }
  
  private static String getLogMsg(String paramString, boolean paramBoolean) {
    StringBuilder stringBuilder = new StringBuilder(512);
    if (!TextUtils.isEmpty(paramString))
      if (paramBoolean) {
        stringBuilder.append(formatLogWithStar(paramString));
      } else {
        stringBuilder.append(paramString);
      }  
    return stringBuilder.toString();
  }
  
  private static Throwable getNewThrowable(Throwable paramThrowable) {
    if (paramThrowable == null)
      return null; 
    a a2 = new a(paramThrowable);
    a2.setStackTrace(paramThrowable.getStackTrace());
    a2.a = modifyExceptionMessage(paramThrowable.getMessage());
    paramThrowable = paramThrowable.getCause();
    for (a a1 = a2; paramThrowable != null; a1 = a) {
      a a = new a(paramThrowable);
      a.setStackTrace(paramThrowable.getStackTrace());
      a.a = modifyExceptionMessage(paramThrowable.getMessage());
      a1.b = a;
      paramThrowable = paramThrowable.getCause();
    } 
    return a2;
  }
  
  public static void i(String paramString1, String paramString2) {}
  
  public static void i(String paramString1, String paramString2, String paramString3) {}
  
  public static void i(String paramString1, String paramString2, String paramString3, Throwable paramThrowable) {}
  
  public static void i(String paramString1, String paramString2, Throwable paramThrowable) {}
  
  public static void i(String paramString1, String paramString2, Throwable paramThrowable, boolean paramBoolean) {}
  
  public static void i(String paramString1, String paramString2, boolean paramBoolean) {}
  
  private static String modifyExceptionMessage(String paramString) {
    if (TextUtils.isEmpty(paramString))
      return paramString; 
    char[] arrayOfChar = paramString.toCharArray();
    for (byte b = 0; b < arrayOfChar.length; b++) {
      if (b % 2 == 0)
        arrayOfChar[b] = '*'; 
    } 
    return new String(arrayOfChar);
  }
  
  public static void w(String paramString1, String paramString2) {}
  
  public static void w(String paramString1, String paramString2, String paramString3) {}
  
  public static void w(String paramString1, String paramString2, String paramString3, Throwable paramThrowable) {}
  
  public static void w(String paramString1, String paramString2, Throwable paramThrowable) {}
  
  public static void w(String paramString1, String paramString2, Throwable paramThrowable, boolean paramBoolean) {}
  
  public static void w(String paramString1, String paramString2, boolean paramBoolean) {}
  
  static final class a extends Throwable {
    String a;
    
    Throwable b;
    
    private Throwable c;
    
    public a(Throwable param1Throwable) {
      this.c = param1Throwable;
    }
    
    public final Throwable getCause() {
      Throwable throwable2 = this.b;
      Throwable throwable1 = throwable2;
      if (throwable2 == this)
        throwable1 = null; 
      return throwable1;
    }
    
    public final String getMessage() {
      return this.a;
    }
    
    public final String toString() {
      Throwable throwable = this.c;
      if (throwable == null)
        return ""; 
      String str2 = throwable.getClass().getName();
      String str1 = str2;
      if (this.a != null) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(": ");
        str2 = stringBuilder.toString();
        if (this.a.startsWith(str2))
          return this.a; 
        stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(this.a);
        str1 = stringBuilder.toString();
      } 
      return str1;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\internal\client\SmartLog.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */