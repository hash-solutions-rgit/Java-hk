package com.huawei.hianalytics.mn.op.no;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.Pair;
import com.huawei.hianalytics.mn.no.b.no;
import com.huawei.hianalytics.mn.no.no.mn;
import com.huawei.hianalytics.mn.no.qr.mn;
import java.lang.reflect.InvocationTargetException;

public class op extends mn {
  public static String op() {
    String str1;
    String str2 = "";
    try {
      String str = (String)Class.forName("com.huawei.android.os.BuildEx").getMethod("getUDID", new Class[0]).invoke(null, new Object[0]);
      try {
        mn.no("hmsSdk", "getUDID success");
      } catch (ClassNotFoundException classNotFoundException) {
        str1 = "getUDID method invoke failed";
      } catch (AndroidRuntimeException androidRuntimeException) {
      
      } catch (NoSuchMethodException noSuchMethodException) {
      
      } catch (IllegalAccessException illegalAccessException) {
      
      } catch (IllegalArgumentException illegalArgumentException) {
      
      } catch (InvocationTargetException invocationTargetException) {}
      return str;
    } catch (ClassNotFoundException classNotFoundException) {
      InvocationTargetException invocationTargetException1 = invocationTargetException;
      str1 = "getUDID method invoke failed";
    } catch (AndroidRuntimeException androidRuntimeException) {
      String str = str1;
      str1 = "getUDID getudid failed, RuntimeException is AndroidRuntimeException";
    } catch (NoSuchMethodException noSuchMethodException) {
      String str = str1;
      str1 = "getUDID method invoke failed : NoSuchMethodException";
    } catch (IllegalAccessException illegalAccessException) {
      String str = str1;
      str1 = "getUDID method invoke failed : Illegal AccessException";
    } catch (IllegalArgumentException illegalArgumentException) {
      String str = str1;
      str1 = "getUDID method invoke failed : Illegal ArgumentException";
    } catch (InvocationTargetException invocationTargetException1) {
      String str = str1;
      str1 = "getUDID method invoke failed : InvocationTargetException";
    } 
    mn.op("hmsSdk", str1);
  }
  
  public static String qr(Context paramContext) {
    String str1;
    boolean bool = no.mn(paramContext, "android.permission.READ_PHONE_STATE");
    String str2 = "";
    if (bool)
      return ""; 
    try {
      TelephonyManager telephonyManager = (TelephonyManager)paramContext.getSystemService("phone");
      str1 = str2;
      if (telephonyManager != null)
        str1 = telephonyManager.getDeviceId(); 
    } catch (SecurityException securityException) {
      mn.pq("hmsSdk", "getDeviceID Incorrect permissions!");
      str1 = str2;
    } 
    return str1;
  }
  
  public static String rs(Context paramContext) {
    String str = Build.SERIAL;
    return (TextUtils.isEmpty(str) || str.equalsIgnoreCase("unknown")) ? tu(paramContext) : str;
  }
  
  public static Pair<String, String> st(Context paramContext) {
    if (no.mn(paramContext, "android.permission.READ_PHONE_STATE")) {
      mn.op("hmsSdk", "getMccAndMnc() Pair value is empty");
      return new Pair("", "");
    } 
    TelephonyManager telephonyManager = (TelephonyManager)paramContext.getSystemService("phone");
    if (telephonyManager == null)
      return new Pair("", ""); 
    if (telephonyManager.getSimState() != 5)
      return new Pair("", ""); 
    String str = telephonyManager.getNetworkOperator();
    return (TextUtils.isEmpty(str) || TextUtils.equals(str, "null")) ? new Pair("", "") : ((str.length() > 3) ? new Pair(str.substring(0, 3), str.substring(3)) : new Pair("", ""));
  }
  
  private static String tu(Context paramContext) {
    mn.mn("hmsSdk", "getSerial : is executed.");
    String str2 = "";
    if (paramContext == null)
      return ""; 
    if (no.mn(paramContext, "android.permission.READ_PHONE_STATE"))
      return ""; 
    String str1 = str2;
    try {
      if (Build.VERSION.SDK_INT >= 26)
        str1 = Build.getSerial(); 
    } catch (SecurityException securityException) {
      mn.op("hmsSdk", "getSerial() Incorrect permissions!");
      str1 = str2;
    } 
    return str1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\op\no\op.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */