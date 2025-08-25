package com.huawei.hms.scankit.p;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.SystemPropUtils;
import java.util.Locale;

public class da {
  private static final String a = "da";
  
  private String b = "UNKNOWN";
  
  private String c = "UNKNOWN";
  
  public da(Context paramContext, boolean paramBoolean) {
    a(paramContext, paramBoolean);
    this.c = this.c.toUpperCase(Locale.ENGLISH);
  }
  
  private void a(Context paramContext, boolean paramBoolean) {
    if (paramContext != null)
      try {
        d();
        boolean bool = b();
        if (bool) {
          Logger.v(a, "getCountryCode get country code from {%s}", new Object[] { "VENDOR_COUNTRY" });
          return;
        } 
        b(paramContext, paramBoolean);
        if (b()) {
          Logger.v(a, "getCountryCode get country code from {%s}", new Object[] { "SIM_COUNTRY" });
          return;
        } 
        e();
        if (b())
          Logger.v(a, "getCountryCode get country code from {%s}", new Object[] { "LOCALE_INFO" }); 
      } catch (NullPointerException nullPointerException) {
        Logger.w(a, "get CountryCode error");
      } catch (Exception exception) {
        Logger.w(a, "get CountryCode error");
      }  
  }
  
  private void b(Context paramContext, boolean paramBoolean) {
    try {
      TelephonyManager telephonyManager = (TelephonyManager)paramContext.getApplicationContext().getSystemService("phone");
      if (telephonyManager != null)
        if (paramBoolean && telephonyManager.getPhoneType() != 2) {
          this.c = telephonyManager.getNetworkCountryIso();
          this.b = "NETWORK_COUNTRY";
        } else {
          this.c = telephonyManager.getSimCountryIso();
          this.b = "SIM_COUNTRY";
        }  
      c();
    } catch (NullPointerException nullPointerException) {
      Logger.w(a, "get getSimCountryCode error");
    } catch (Exception exception) {
      Logger.w(a, "get getSimCountryCode error");
    } 
  }
  
  private boolean b() {
    return "UNKNOWN".equals(this.c) ^ true;
  }
  
  private void c() {
    String str = this.c;
    if (str == null || str.length() != 2) {
      this.c = "UNKNOWN";
      this.b = "UNKNOWN";
    } 
  }
  
  private void d() {
    try {
      this.b = "VENDOR_COUNTRY";
      String str = SystemPropUtils.getProperty("get", "ro.hw.country", "android.os.SystemProperties", "UNKNOWN");
      this.c = str;
      if ("eu".equalsIgnoreCase(str) || "la".equalsIgnoreCase(this.c)) {
        this.c = "UNKNOWN";
        this.b = "UNKNOWN";
        return;
      } 
      c();
    } catch (NullPointerException nullPointerException) {
      Logger.w(a, "get getVendorCountryCode error");
    } catch (Exception exception) {
      Logger.w(a, "get getVendorCountryCode error");
    } 
  }
  
  private void e() {
    try {
      String str = SystemPropUtils.getProperty("get", "ro.product.locale.region", "android.os.SystemProperties", "UNKNOWN");
      this.c = str;
      this.b = "LOCALE_INFO";
      if (!"cn".equalsIgnoreCase(str)) {
        Logger.w(a, "countryCode from system language is not reliable.");
        this.c = "UNKNOWN";
        this.b = "UNKNOWN";
      } 
    } catch (NullPointerException nullPointerException) {
      Logger.w(a, "get getLocaleCountryCode error");
    } catch (Exception exception) {
      Logger.w(a, "get getLocaleCountryCode error");
    } 
  }
  
  public String a() {
    return this.c;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\da.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */