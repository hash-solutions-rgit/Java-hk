package com.huawei.hms.framework.network.grs.local.model;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.SystemPropUtils;
import java.util.Locale;
import java.util.Objects;

public class CountryCodeBean {
  private static final String ANDRIOD_SYSTEMPROP = "android.os.SystemProperties";
  
  private static final int COUNTRYCODE_SIZE = 2;
  
  private static final String LOCALE_COUNTRYSYSTEMPROP = "ro.product.locale.region";
  
  private static final String SPECIAL_COUNTRYCODE_CN = "cn";
  
  private static final String SPECIAL_COUNTRYCODE_EU = "eu";
  
  private static final String SPECIAL_COUNTRYCODE_LA = "la";
  
  private static final String TAG = "CountryCodeBean";
  
  private static final String VENDORCOUNTRY_SYSTEMPROP = "ro.hw.country";
  
  private String countryCode = "UNKNOWN";
  
  private String countrySource = "UNKNOWN";
  
  public CountryCodeBean(Context paramContext, boolean paramBoolean) {
    init(paramContext, paramBoolean);
    this.countryCode = this.countryCode.toUpperCase(Locale.ENGLISH);
  }
  
  private void checkCodeLenth() {
    String str = this.countryCode;
    if (str == null || str.length() != 2) {
      this.countryCode = "UNKNOWN";
      this.countrySource = "UNKNOWN";
    } 
  }
  
  private void getLocaleCountryCode() {
    String str = SystemPropUtils.getProperty("get", "ro.product.locale.region", "android.os.SystemProperties", "UNKNOWN");
    this.countryCode = str;
    this.countrySource = "LOCALE_INFO";
    if (!"cn".equalsIgnoreCase(str)) {
      Logger.w(TAG, "countryCode from system language is not reliable.");
      this.countryCode = "UNKNOWN";
      this.countrySource = "UNKNOWN";
    } 
  }
  
  private void getSimCountryCode(Context paramContext, boolean paramBoolean) {
    TelephonyManager telephonyManager = (TelephonyManager)paramContext.getApplicationContext().getSystemService("phone");
    if (telephonyManager != null) {
      String str1;
      String str2;
      if (paramBoolean && telephonyManager.getPhoneType() != 2) {
        String str = TAG;
        str1 = "NETWORK_COUNTRY";
        Logger.v(str, "getCountryCode get country code from {%s}", new Object[] { "NETWORK_COUNTRY" });
        str2 = telephonyManager.getNetworkCountryIso();
      } else {
        String str = TAG;
        str1 = "SIM_COUNTRY";
        Logger.v(str, "getCountryCode get country code from {%s}", new Object[] { "SIM_COUNTRY" });
        str2 = str2.getSimCountryIso();
      } 
      this.countryCode = str2;
      this.countrySource = str1;
    } 
    checkCodeLenth();
  }
  
  private void getVendorCountryCode() {
    this.countrySource = "VENDOR_COUNTRY";
    String str = SystemPropUtils.getProperty("get", "ro.hw.country", "android.os.SystemProperties", "UNKNOWN");
    this.countryCode = str;
    if ("eu".equalsIgnoreCase(str) || "la".equalsIgnoreCase(this.countryCode)) {
      this.countryCode = "UNKNOWN";
      this.countrySource = "UNKNOWN";
      return;
    } 
    checkCodeLenth();
  }
  
  private void init(Context paramContext, boolean paramBoolean) {
    Objects.requireNonNull(paramContext, "context must be not null.Please provide app's Context");
    try {
      getVendorCountryCode();
      boolean bool = isCodeValidate();
      if (bool) {
        Logger.v(TAG, "getCountryCode get country code from {%s}", new Object[] { "VENDOR_COUNTRY" });
        return;
      } 
      getSimCountryCode(paramContext, paramBoolean);
      if (isCodeValidate()) {
        Logger.v(TAG, "getCountryCode get country code from {%s}", new Object[] { "SIM_COUNTRY" });
        return;
      } 
      getLocaleCountryCode();
      if (isCodeValidate())
        Logger.v(TAG, "getCountryCode get country code from {%s}", new Object[] { "LOCALE_INFO" }); 
    } catch (Exception exception) {
      Logger.w(TAG, "get CountryCode error");
    } 
  }
  
  private boolean isCodeValidate() {
    return "UNKNOWN".equals(this.countryCode) ^ true;
  }
  
  public String getCountryCode() {
    return this.countryCode;
  }
  
  public String getCountrySource() {
    return this.countrySource;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\local\model\CountryCodeBean.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */