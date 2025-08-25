package com.huawei.hms.scankit.p;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.lang.reflect.InvocationTargetException;

public class dh {
  public static String a() {
    return Build.MODEL;
  }
  
  public static String a(Context paramContext) {
    return ((TelephonyManager)paramContext.getSystemService("phone")).getNetworkOperator();
  }
  
  public static String a(Context paramContext, boolean paramBoolean) {
    return (new da(paramContext, paramBoolean)).a();
  }
  
  public static String b() {
    try {
      Class<?> clazz = Class.forName("android.os.SystemProperties");
      return (String)clazz.getDeclaredMethod("get", new Class[] { String.class }).invoke(clazz, new Object[] { "ro.build.version.emui" });
    } catch (ClassNotFoundException|NoSuchMethodException classNotFoundException) {
      return null;
    } catch (InvocationTargetException|RuntimeException|Exception invocationTargetException) {
      return "";
    } 
  }
  
  public static String b(Context paramContext) {
    String str;
    NetworkInfo networkInfo = ((ConnectivityManager)paramContext.getSystemService("connectivity")).getActiveNetworkInfo();
    if (networkInfo != null && networkInfo.getType() == 1) {
      str = "wifi";
    } else {
      if (networkInfo != null && networkInfo.getType() == 0) {
        String str1 = networkInfo.getSubtypeName();
        switch (((TelephonyManager)str.getSystemService("phone")).getNetworkType()) {
          default:
            if (str1.equalsIgnoreCase("TD-SCDMA") || str1.equalsIgnoreCase("WCDMA") || str1.equalsIgnoreCase("CDMA2000"));
            break;
          case 13:
            return "4G";
          case 3:
          case 5:
          case 6:
          case 8:
          case 9:
          case 10:
          case 12:
          case 14:
          case 15:
            return "3G";
          case 1:
          case 2:
          case 4:
          case 7:
          case 11:
            return "2G";
        } 
        return str1;
      } 
      return "Unknown";
    } 
    return str;
  }
  
  public static String c() {
    return Build.VERSION.RELEASE;
  }
  
  public static String d() {
    return "";
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dh.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */