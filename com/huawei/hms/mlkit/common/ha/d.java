package com.huawei.hms.mlkit.common.ha;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

public class d {
  public static final String a = "d";
  
  public static a a(Context paramContext, Bundle paramBundle) {
    if (paramBundle == null)
      return new a(); 
    String str4 = paramBundle.getString("packageName");
    if (str4 != null) {
      String str6 = str4;
      if (str4.equals("")) {
        b.b(a, "packageName from bundle is null.");
        str6 = paramContext.getPackageName();
        str4 = paramBundle.getString("appid");
        String str8 = paramBundle.getString("com.huawei.hms.client.service.name:ml-computer-vision");
        String str9 = paramBundle.getString("appName");
        boolean bool2 = paramBundle.getBoolean("openHa");
        str2 = paramBundle.getString("countryCode");
        return new a(str6, str4, str8, str9, Boolean.valueOf(bool2).booleanValue(), str2);
      } 
      str4 = str2.getString("appid");
      str1 = str2.getString("com.huawei.hms.client.service.name:ml-computer-vision");
      String str7 = str2.getString("appName");
      boolean bool1 = str2.getBoolean("openHa");
      str2 = str2.getString("countryCode");
      return new a(str6, str4, str1, str7, Boolean.valueOf(bool1).booleanValue(), str2);
    } 
    b.b(a, "packageName from bundle is null.");
    String str3 = str1.getPackageName();
    str4 = str2.getString("appid");
    String str1 = str2.getString("com.huawei.hms.client.service.name:ml-computer-vision");
    String str5 = str2.getString("appName");
    boolean bool = str2.getBoolean("openHa");
    String str2 = str2.getString("countryCode");
    return new a(str3, str4, str1, str5, Boolean.valueOf(bool).booleanValue(), str2);
  }
  
  public static String a() {
    return Build.MODEL;
  }
  
  public static String a(Context paramContext) {
    return ((TelephonyManager)paramContext.getSystemService("phone")).getNetworkOperator();
  }
  
  public static LinkedHashMap<String, String> a(HianalyticsLog paramHianalyticsLog) {
    LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
    linkedHashMap.put("package", paramHianalyticsLog.a);
    linkedHashMap.put("appid", paramHianalyticsLog.b);
    linkedHashMap.put("version", paramHianalyticsLog.c);
    linkedHashMap.put("service", paramHianalyticsLog.d);
    linkedHashMap.put("apiName", paramHianalyticsLog.e);
    linkedHashMap.put("result", paramHianalyticsLog.f);
    linkedHashMap.put("costTime", paramHianalyticsLog.g);
    linkedHashMap.put("callTime", paramHianalyticsLog.h);
    linkedHashMap.put("transId", paramHianalyticsLog.i);
    linkedHashMap.put("operator", paramHianalyticsLog.j);
    linkedHashMap.put("networkType", paramHianalyticsLog.k);
    linkedHashMap.put("apkVersion", paramHianalyticsLog.l);
    linkedHashMap.put("appName", paramHianalyticsLog.m);
    linkedHashMap.put("countryCode", paramHianalyticsLog.n);
    linkedHashMap.put("deviceType", paramHianalyticsLog.o);
    linkedHashMap.put("emuiVersion", paramHianalyticsLog.p);
    linkedHashMap.put("androidVersion", paramHianalyticsLog.q);
    if (!"MLKitCamera".equals(paramHianalyticsLog.r)) {
      linkedHashMap.put("moduleName", paramHianalyticsLog.r);
      linkedHashMap.put("moduleVersion", paramHianalyticsLog.s);
    } 
    linkedHashMap.put("deviceCategory", paramHianalyticsLog.t);
    return (LinkedHashMap)linkedHashMap;
  }
  
  public static String b() {
    try {
      Class<?> clazz = Class.forName("android.os.SystemProperties");
      return (String)clazz.getDeclaredMethod("get", new Class[] { String.class }).invoke(clazz, new Object[] { "ro.build.version.emui" });
    } catch (ClassNotFoundException|NoSuchMethodException classNotFoundException) {
      return null;
    } catch (InvocationTargetException|Exception invocationTargetException) {
      return "";
    } 
  }
  
  public static String b(Context paramContext) {
    String str1;
    NetworkInfo networkInfo = ((ConnectivityManager)paramContext.getSystemService("connectivity")).getActiveNetworkInfo();
    String str2 = "3G";
    if (networkInfo != null && networkInfo.getType() == 1) {
      str1 = "wifi";
    } else if (str1 != null && str1.getType() == 0) {
      String str = str1.getSubtypeName();
      str1 = str2;
      switch (((TelephonyManager)paramContext.getSystemService("phone")).getNetworkType()) {
        default:
          str1 = str2;
          if (!str.equalsIgnoreCase("TD-SCDMA")) {
            str1 = str2;
            if (!str.equalsIgnoreCase("WCDMA")) {
              if (str.equalsIgnoreCase("CDMA2000")) {
                str1 = str2;
                break;
              } 
              str1 = str;
            } 
          } 
          break;
        case 13:
          str1 = "4G";
          break;
        case 1:
        case 2:
        case 4:
        case 7:
        case 11:
          str1 = "2G";
          break;
        case 3:
        case 5:
        case 6:
        case 8:
        case 9:
        case 10:
        case 12:
        case 14:
        case 15:
          break;
      } 
    } else {
      str1 = "Unknown";
    } 
    return str1;
  }
  
  public static String c() {
    return Build.VERSION.RELEASE;
  }
  
  public static String d() {
    return "";
  }
  
  public static String e() {
    return "MLKit";
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlkit\common\ha\d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */