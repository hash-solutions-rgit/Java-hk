package com.huawei.hms.scankit.p;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import com.huawei.hms.framework.common.SystemPropUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.util.a;
import java.util.LinkedHashMap;

abstract class db {
  static String b = "FORMAT_UNKNOWN";
  
  static String c = "OTHER";
  
  static SparseArray<String> f = new SparseArray<String>() {
    
    };
  
  static SparseArray<String> g = new SparseArray<String>() {
    
    };
  
  Context a;
  
  LinkedHashMap<String, String> d = new LinkedHashMap<String, String>();
  
  volatile long e;
  
  db(Bundle paramBundle, Context paramContext) {
    this.a = paramContext;
    a(paramBundle);
  }
  
  static String a(int paramInt) {
    return (String)f.get(paramInt, b);
  }
  
  private void a(Bundle paramBundle) {
    try {
      String str = this.a.getPackageName();
      this.d.put("package", str);
      if (paramBundle != null && paramBundle.containsKey("appid")) {
        this.d.put("appid", paramBundle.getString("appid"));
      } else {
        this.d.put("appid", str);
      } 
      PackageManager packageManager = this.a.getPackageManager();
      ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
      this.d.put("appName", applicationInfo.loadLabel(packageManager).toString());
      this.d.put("version", b(applicationInfo.metaData));
      this.d.put("hmscoreVersion", e());
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      a.d("HaLog", "PackageManager.NameNotFoundException");
    } catch (Exception exception) {
      a.d("HaLog", "initValue Exception");
    } 
    try {
      this.d.put("algopt", d());
      boolean bool = b();
      if (bool) {
        this.d.put("apkVersion", "unknown");
      } else {
        this.d.put("apkVersion", "1.0");
      } 
      this.d.put("service", "com.huawei.hms.scankit");
      this.d.put("operator", dh.a(this.a));
      this.d.put("networkType", dh.b(this.a));
      this.d.put("countryCode", dh.a(this.a, false));
      this.d.put("deviceType", dh.a());
      this.d.put("emuiVersion", dh.b());
      this.d.put("androidVersion", dh.c());
      this.d.put("deviceCategory", dh.d());
    } catch (RuntimeException runtimeException) {
      a.d("HaLog", "initValue RuntimeException");
    } catch (Exception exception) {
      a.d("HaLog", "initValue Exception");
    } 
  }
  
  static String b(int paramInt) {
    return (String)g.get(paramInt, c);
  }
  
  private String b(Bundle paramBundle) {
    if (paramBundle != null)
      for (byte b = 0; b < 4; b++) {
        (new String[4])[0] = "huawei_module_scankit_sdk_version";
        (new String[4])[1] = "com.huawei.hms.client.service.name:scan";
        (new String[4])[2] = "com.huawei.hms.client.service.name:scanplus";
        (new String[4])[3] = "com.huawei.hms.client.service.name:scankit";
        String str = (new String[4])[b];
        if (paramBundle.getString(str) != null)
          return paramBundle.getString(str); 
      }  
    return "scankit:1.0.2.300";
  }
  
  private boolean b() {
    return true;
  }
  
  private boolean c() {
    boolean bool1;
    boolean bool2 = false;
    try {
      String str2 = SystemPropUtils.getProperty("get", "ro.hw.country", "android.os.SystemProperties", "UNKNOWN");
      TelephonyManager telephonyManager = (TelephonyManager)this.a.getApplicationContext().getSystemService("phone");
      String str1 = telephonyManager.getNetworkCountryIso();
      String str3 = telephonyManager.getSimCountryIso();
      bool1 = bool2;
      if ("CN".equalsIgnoreCase(str2)) {
        bool1 = bool2;
        if ("CN".equalsIgnoreCase(str1)) {
          boolean bool = "CN".equalsIgnoreCase(str3);
          bool1 = bool2;
          if (bool)
            bool1 = true; 
        } 
      } 
    } catch (RuntimeException|Exception runtimeException) {
      bool1 = bool2;
    } 
    return bool1;
  }
  
  private String d() {
    return (Build.VERSION.SDK_INT == 24) ? "lite-noso" : "lite";
  }
  
  private String e() {
    String str = "unknown";
    try {
      String str1 = (this.a.getPackageManager().getPackageInfo("com.huawei.hwid", 0)).versionName;
      str = str1;
    } catch (android.content.pm.PackageManager.NameNotFoundException|Exception nameNotFoundException) {}
    return str;
  }
  
  boolean a() {
    boolean bool = false;
    try {
      if (!b() && !c()) {
        int i = Settings.Secure.getInt(this.a.getContentResolver(), "hw_app_analytics_state", 0);
        if (i == 1)
          bool = true; 
        return bool;
      } 
      bool = true;
    } catch (RuntimeException|Exception runtimeException) {}
    return bool;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\db.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */