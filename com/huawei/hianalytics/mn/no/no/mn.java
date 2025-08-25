package com.huawei.hianalytics.mn.no.no;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.op.no.op;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class mn {
  private static Object mn(Class paramClass, String paramString, Class[] paramArrayOfClass, Object[] paramArrayOfObject) {
    if (paramClass != null) {
      StringBuilder stringBuilder;
      if (paramArrayOfClass == null) {
        if (paramArrayOfObject != null)
          throw new mn("paramsType is null, but params is not null"); 
      } else if (paramArrayOfObject != null) {
        if (paramArrayOfClass.length != paramArrayOfObject.length) {
          stringBuilder = new StringBuilder("paramsType len:");
          stringBuilder.append(paramArrayOfClass.length);
          stringBuilder.append(" should equal params.len:");
          stringBuilder.append(paramArrayOfObject.length);
          throw new mn(stringBuilder.toString());
        } 
      } else {
        throw new mn("paramsType or params should be same");
      } 
      try {
        String str;
        Method method = stringBuilder.getMethod(paramString, paramArrayOfClass);
        try {
          return method.invoke(null, paramArrayOfObject);
        } catch (IllegalAccessException illegalAccessException) {
          str = "invokeStaticFun(): method invoke Exception!";
        } catch (IllegalArgumentException illegalArgumentException) {
          str = "invokeStaticFun(): Illegal Argument!";
        } catch (InvocationTargetException invocationTargetException) {
          str = "invokeStaticFun(): Invocation Target Exception!";
        } 
        com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", str);
      } catch (NoSuchMethodException noSuchMethodException) {
        com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "invokeStaticFun(): cls.getMethod(),No Such Method !");
      } 
      return null;
    } 
    throw new mn("class is null in invokeStaticFun");
  }
  
  private static Object mn(String paramString1, String paramString2, Class[] paramArrayOfClass, Object[] paramArrayOfObject) {
    String str;
    try {
      return mn(Class.forName(paramString1), paramString2, paramArrayOfClass, paramArrayOfObject);
    } catch (ClassNotFoundException classNotFoundException) {
      str = "invokeStaticFun() Not found class!";
    } catch (mn mn1) {
      str = "invokeStaticFun(): Static function call Exception ";
    } 
    com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", str);
    return null;
  }
  
  public static String mn() {
    return op.mn("ro.build.version.emui", "");
  }
  
  public static String mn(Context paramContext) {
    return (paramContext == null) ? "" : paramContext.getPackageName();
  }
  
  public static String mn(String paramString1, String paramString2) {
    if (TextUtils.isEmpty(paramString1))
      return paramString2; 
    String str2 = mn("android.os.SystemProperties", paramString1, paramString2);
    String str1 = str2;
    if (TextUtils.isEmpty(str2))
      str1 = mn("com.huawei.android.os.SystemPropertiesEx", paramString1, paramString2); 
    return str1;
  }
  
  private static String mn(String paramString1, String paramString2, String paramString3) {
    Object object = mn(paramString1, "get", new Class[] { String.class, String.class }, new Object[] { paramString2, paramString3 });
    if (object != null)
      paramString3 = (String)object; 
    return paramString3;
  }
  
  public static String no() {
    String str2 = mn("com.huawei.android.os.SystemPropertiesEx", "ro.huawei.build.display.id", "");
    com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "SystemPropertiesEx: get rom_ver: ".concat(String.valueOf(str2)));
    String str1 = str2;
    if (TextUtils.isEmpty(str2)) {
      str1 = Build.DISPLAY;
      com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "SystemProperties: get rom_ver: ".concat(String.valueOf(str1)));
    } 
    return str1;
  }
  
  public static String no(Context paramContext) {
    String str1;
    String str2 = "";
    if (paramContext == null)
      return ""; 
    try {
      str1 = (paramContext.getPackageManager().getPackageInfo(mn(paramContext), 0)).versionName;
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "getVersion(): The package name is not correct!");
      str1 = str2;
    } 
    return str1;
  }
  
  public static String op(Context paramContext) {
    return (paramContext == null) ? "" : Settings.Secure.getString(paramContext.getContentResolver(), "android_id");
  }
  
  public static String pq(Context paramContext) {
    String str1;
    String str2 = "Unknown";
    try {
      ApplicationInfo applicationInfo = paramContext.getPackageManager().getApplicationInfo(paramContext.getPackageName(), 128);
      str1 = str2;
      if (applicationInfo != null) {
        str1 = str2;
        if (applicationInfo.metaData != null) {
          Object object = applicationInfo.metaData.get("CHANNEL");
          str1 = str2;
          if (object != null) {
            str1 = object.toString();
            int i = str1.length();
            if (i > 256)
              str1 = str2; 
          } 
        } 
      } 
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "getChannel(): The packageName is not correct!");
      str1 = str2;
    } 
    return str1;
  }
  
  static class mn extends Exception {
    mn(String param1String) {
      super(param1String);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\no\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */