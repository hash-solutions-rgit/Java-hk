package com.huawei.hms.ml.camera;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import java.util.Objects;

public class g {
  private static final String b = "g";
  
  String a = "UNKNOWN";
  
  private String c = "UNKNOWN";
  
  public g(Context paramContext) {
    Objects.requireNonNull(paramContext, "context must be not null.Please provide app's Context");
    try {
      this.c = "VENDOR_COUNTRY";
      this.a = a("get", "ro.hw.country", "android.os.SystemProperties", "UNKNOWN");
      String str = b;
      StringBuilder stringBuilder = new StringBuilder();
      this("getVendorCountry=");
      stringBuilder.append(this.a);
      Log.e(str, stringBuilder.toString());
      if ("eu".equalsIgnoreCase(this.a) || "la".equalsIgnoreCase(this.a)) {
        Log.e(str, "getVendorCountry equals eu or la ,not reliable");
        this.a = "UNKNOWN";
        this.c = "UNKNOWN";
      } else {
        b();
      } 
      if (a()) {
        Log.d(str, "getCountryCode get country code from {%s}VENDOR_COUNTRY");
      } else {
        TelephonyManager telephonyManager = (TelephonyManager)paramContext.getApplicationContext().getSystemService("phone");
        if (telephonyManager != null) {
          this.a = telephonyManager.getSimCountryIso();
          this.c = "SIM_COUNTRY";
          StringBuilder stringBuilder1 = new StringBuilder();
          this("getSimCountryCode by not enableNetwork, countryCode=");
          stringBuilder1.append(this.a);
          Log.e(str, stringBuilder1.toString());
        } 
        b();
        if (a()) {
          Log.d(str, "getCountryCode get country code from {%s}SIM_COUNTRY");
        } else {
          this.a = a("get", "ro.product.locale.region", "android.os.SystemProperties", "UNKNOWN");
          this.c = "LOCALE_INFO";
          StringBuilder stringBuilder1 = new StringBuilder();
          this("getLocaleCountryCode=");
          stringBuilder1.append(this.a);
          Log.d(str, stringBuilder1.toString());
          if (!"cn".equalsIgnoreCase(this.a)) {
            Log.e(str, "getLocaleCountryCode from system language is not reliable.");
            this.a = "UNKNOWN";
            this.c = "UNKNOWN";
          } 
          if (a())
            Log.d(str, "getCountryCode get country code from {%s}LOCALE_INFO"); 
        } 
      } 
    } catch (Exception exception) {
      Log.w(b, "get CountryCode error");
    } 
    this.a = this.a.toUpperCase(Locale.ENGLISH);
  }
  
  private static String a(String paramString1, String paramString2, String paramString3, String paramString4) {
    if (!TextUtils.isEmpty(paramString1) && !TextUtils.isEmpty(paramString2) && !TextUtils.isEmpty(paramString3))
      try {
        Class<?> clazz = Class.forName(paramString3);
        return (String)clazz.getMethod(paramString1, new Class[] { String.class, String.class }).invoke(clazz, new Object[] { paramString2, paramString4 });
      } catch (RuntimeException runtimeException) {
        throw runtimeException;
      } catch (Exception exception) {
        Log.e(b, "getProperty catch exception: ", exception);
        return paramString4;
      }  
    Log.w(b, "reflect class for method has exception.");
    return paramString4;
  }
  
  private boolean a() {
    return !"UNKNOWN".equals(this.a);
  }
  
  private void b() {
    String str = this.a;
    if (str == null || str.length() != 2) {
      this.a = "UNKNOWN";
      this.c = "UNKNOWN";
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\g.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */