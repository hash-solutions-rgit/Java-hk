package com.huawei.hms.common.util;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Locale;

public class Logger {
  private static final boolean a = false;
  
  private static final String b = "Logger";
  
  private static final String c = "|";
  
  private static final int d = 8;
  
  private static final int e = 20;
  
  private static final String f = "dynamic-api_";
  
  private static int a(int paramInt, String paramString1, String paramString2) {
    return Log.println(paramInt, a(paramString1), a(paramString2, 7));
  }
  
  private static String a(int paramInt) {
    StackTraceElement[] arrayOfStackTraceElement = Thread.currentThread().getStackTrace();
    if (arrayOfStackTraceElement.length > paramInt) {
      StackTraceElement stackTraceElement = arrayOfStackTraceElement[paramInt];
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(Process.myPid());
      stringBuilder.append("-");
      stringBuilder.append(Process.myTid());
      stringBuilder.append("|");
      stringBuilder.append(stackTraceElement.getFileName());
      stringBuilder.append("|");
      stringBuilder.append(stackTraceElement.getClassName());
      stringBuilder.append("|");
      stringBuilder.append(stackTraceElement.getMethodName());
      stringBuilder.append("|");
      stringBuilder.append(stackTraceElement.getLineNumber());
      return stringBuilder.toString();
    } 
    return "";
  }
  
  private static String a(String paramString) {
    return "dynamic-api_".concat(String.valueOf(paramString));
  }
  
  private static String a(String paramString, int paramInt) {
    if (!TextUtils.isEmpty(paramString)) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(a(paramInt));
      stringBuilder.append("|");
      stringBuilder.append(paramString);
      return stringBuilder.toString();
    } 
    return a(paramInt);
  }
  
  private static Throwable a(Throwable paramThrowable) {
    if (isLoggable(3))
      return paramThrowable; 
    if (paramThrowable == null)
      return null; 
    byte b = 20;
    if (paramThrowable instanceof java.io.IOException || paramThrowable instanceof org.json.JSONException)
      b = 8; 
    a a = new a(paramThrowable, (byte)0);
    StackTraceElement[] arrayOfStackTraceElement = a.getStackTrace();
    if (arrayOfStackTraceElement.length > b) {
      a.setStackTrace(Arrays.<StackTraceElement>copyOf(arrayOfStackTraceElement, b));
    } else {
      a.setStackTrace(arrayOfStackTraceElement);
    } 
    a.a = anonymizeMessage(paramThrowable.getMessage());
    Throwable throwable = paramThrowable.getCause();
    for (paramThrowable = a; throwable != null; paramThrowable = a1) {
      a a1 = new a(throwable, (byte)0);
      a1.a = anonymizeMessage(throwable.getMessage());
      a.a((a)paramThrowable, a1);
      throwable = throwable.getCause();
    } 
    return a;
  }
  
  public static String anonymizeMessage(String paramString) {
    if (paramString == null || paramString.length() == 0)
      return paramString; 
    char[] arrayOfChar = paramString.toCharArray();
    for (byte b = 0; b < arrayOfChar.length; b++) {
      if (b % 2 == 1)
        arrayOfChar[b] = '*'; 
    } 
    return new String(arrayOfChar);
  }
  
  public static void d(String paramString, Object paramObject) {
    println(3, paramString, paramObject);
  }
  
  public static void d(String paramString1, String paramString2, Object... paramVarArgs) {
    println(3, paramString1, paramString2, paramVarArgs);
  }
  
  public static void e(String paramString, Object paramObject) {
    println(6, paramString, paramObject);
  }
  
  public static void e(String paramString1, String paramString2, Throwable paramThrowable) {
    Log.e(a(paramString1), a(paramString2, 5), a(paramThrowable));
  }
  
  public static void e(String paramString1, String paramString2, Object... paramVarArgs) {
    println(6, paramString1, paramString2, paramVarArgs);
  }
  
  public static String format(String paramString, Object... paramVarArgs) {
    return (paramString == null) ? "" : String.format(Locale.ROOT, paramString, paramVarArgs);
  }
  
  public static void i(String paramString, Object paramObject) {
    println(4, paramString, paramObject);
  }
  
  public static void i(String paramString1, String paramString2, Object... paramVarArgs) {
    println(4, paramString1, paramString2, paramVarArgs);
  }
  
  public static boolean isLoggable(int paramInt) {
    return Log.isLoggable("dynamic-api_", paramInt);
  }
  
  public static void println(int paramInt, String paramString, Object paramObject) {
    if (paramInt < 3)
      return; 
    if (isLoggable(paramInt)) {
      if (paramObject == null) {
        paramObject = "null";
      } else {
        paramObject = paramObject.toString();
      } 
      a(paramInt, paramString, (String)paramObject);
    } 
  }
  
  public static void println(int paramInt, String paramString1, String paramString2, Object... paramVarArgs) {
    if (paramInt < 3)
      return; 
    if (paramString2 == null) {
      Log.w("Logger", "format is null, not log");
      return;
    } 
    try {
      if (isLoggable(paramInt))
        a(paramInt, paramString1, format(paramString2, paramVarArgs)); 
      return;
    } catch (IllegalFormatException illegalFormatException) {
      w("Logger", "log format error".concat(String.valueOf(paramString2)), illegalFormatException);
      return;
    } 
  }
  
  public static void v(String paramString, Object paramObject) {
    println(2, paramString, paramObject);
  }
  
  public static void v(String paramString1, String paramString2, Object... paramVarArgs) {
    println(2, paramString1, paramString2, paramVarArgs);
  }
  
  public static void w(String paramString, Object paramObject) {
    println(5, paramString, paramObject);
  }
  
  public static void w(String paramString1, String paramString2, Throwable paramThrowable) {
    Log.w(a(paramString1), a(paramString2, 5), a(paramThrowable));
  }
  
  public static void w(String paramString1, String paramString2, Object... paramVarArgs) {
    println(5, paramString1, paramString2, paramVarArgs);
  }
  
  static final class a extends Throwable {
    private static final long b = 7129050843360571879L;
    
    String a;
    
    private Throwable c;
    
    private Throwable d;
    
    private a(Throwable param1Throwable) {
      this.d = param1Throwable;
    }
    
    private void a(String param1String) {
      this.a = param1String;
    }
    
    private void a(Throwable param1Throwable) {
      this.c = param1Throwable;
    }
    
    public final Throwable getCause() {
      Throwable throwable2 = this.c;
      Throwable throwable1 = throwable2;
      if (throwable2 == this)
        throwable1 = null; 
      return throwable1;
    }
    
    public final String getMessage() {
      return this.a;
    }
    
    public final String toString() {
      Throwable throwable = this.d;
      if (throwable == null)
        return ""; 
      String str2 = throwable.getClass().getName();
      String str1 = str2;
      if (this.a != null) {
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append(str2);
        stringBuilder1.append(": ");
        str1 = stringBuilder1.toString();
        if (this.a.startsWith(str1))
          return this.a; 
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str1);
        stringBuilder2.append(this.a);
        str1 = stringBuilder2.toString();
      } 
      return str1;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\commo\\util\Logger.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */