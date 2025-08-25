package com.huawei.hms.framework.common;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.Locale;

public class StringUtils {
  private static final int INIT_CAPACITY = 1024;
  
  private static final String TAG = "StringUtils";
  
  public static String anonymizeMessage(String paramString) {
    if (TextUtils.isEmpty(paramString))
      return paramString; 
    char[] arrayOfChar = paramString.toCharArray();
    for (byte b = 0; b < arrayOfChar.length; b++) {
      if (b % 2 == 1)
        arrayOfChar[b] = '*'; 
    } 
    return new String(arrayOfChar);
  }
  
  public static String byte2Str(byte[] paramArrayOfbyte) {
    if (paramArrayOfbyte == null)
      return ""; 
    try {
      return new String(paramArrayOfbyte, "UTF-8");
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      Logger.w("StringUtils.byte2str error: UnsupportedEncodingException", unsupportedEncodingException);
      return "";
    } 
  }
  
  public static String format(String paramString, Object... paramVarArgs) {
    return (paramString == null) ? "" : String.format(Locale.ROOT, paramString, paramVarArgs);
  }
  
  public static byte[] getBytes(long paramLong) {
    return getBytes(String.valueOf(paramLong));
  }
  
  public static byte[] getBytes(String paramString) {
    byte[] arrayOfByte1;
    byte[] arrayOfByte2 = new byte[0];
    if (paramString == null)
      return arrayOfByte2; 
    try {
      arrayOfByte1 = paramString.getBytes("utf-8");
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      Logger.w("StringUtils", "the content has error while it is converted to bytes");
      arrayOfByte1 = arrayOfByte2;
    } 
    return arrayOfByte1;
  }
  
  public static String getTraceInfo(Throwable paramThrowable) {
    StackTraceElement[] arrayOfStackTraceElement = paramThrowable.getStackTrace();
    StringBuilder stringBuilder = new StringBuilder(1024);
    int i = arrayOfStackTraceElement.length;
    for (byte b = 0; b < i; b++) {
      StackTraceElement stackTraceElement = arrayOfStackTraceElement[b];
      stringBuilder.append("at ");
      stringBuilder.append(stackTraceElement.toString());
      stringBuilder.append(";");
    } 
    return stringBuilder.toString();
  }
  
  public static byte[] str2Byte(String paramString) {
    if (TextUtils.isEmpty(paramString))
      return new byte[0]; 
    try {
      return paramString.getBytes("UTF-8");
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      Logger.w("StringUtils.str2Byte error: UnsupportedEncodingException", unsupportedEncodingException);
      return new byte[0];
    } 
  }
  
  public static boolean strEquals(String paramString1, String paramString2) {
    return (paramString1 == paramString2 || (paramString1 != null && paramString1.equals(paramString2)));
  }
  
  public static String toLowerCase(String paramString) {
    return (paramString == null) ? paramString : paramString.toLowerCase(Locale.ROOT);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\common\StringUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */