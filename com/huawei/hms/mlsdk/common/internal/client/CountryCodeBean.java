package com.huawei.hms.mlsdk.common.internal.client;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Locale;
import java.util.Objects;

public class CountryCodeBean {
  private static final String ANDRIOD_SYSTEMPROP = "android.os.SystemProperties";
  
  private static final int COUNTRYCODE_SIZE = 2;
  
  private static final String LOCALE_COUNTRYSYSTEMPROP = "ro.product.locale.region";
  
  private static final String LOCALE_INFO = "LOCALE_INFO";
  
  private static final String NETWORK_COUNTRY = "NETWORK_COUNTRY";
  
  private static final String SIM_COUNTRY = "SIM_COUNTRY";
  
  private static final String SPECIAL_COUNTRYCODE_CN = "cn";
  
  private static final String SPECIAL_COUNTRYCODE_EU = "eu";
  
  private static final String SPECIAL_COUNTRYCODE_LA = "la";
  
  private static final String TAG = "CountryCodeBean";
  
  private static final String UNKNOWN = "UNKNOWN";
  
  private static final String VENDORCOUNTRY_SYSTEMPROP = "ro.hw.country";
  
  private static final String VENDOR_COUNTRY = "VENDOR_COUNTRY";
  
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
    this.countryCode = getProperty("get", "ro.product.locale.region", "android.os.SystemProperties", "UNKNOWN");
    this.countrySource = "LOCALE_INFO";
    String str = TAG;
    StringBuilder stringBuilder = new StringBuilder("getLocaleCountryCode=");
    stringBuilder.append(this.countryCode);
    SmartLog.e(str, stringBuilder.toString());
    if (!"cn".equalsIgnoreCase(this.countryCode)) {
      SmartLog.e(str, "getLocaleCountryCode from system language is not reliable.");
      this.countryCode = "UNKNOWN";
      this.countrySource = "UNKNOWN";
    } 
  }
  
  private static String getProperty(String paramString1, String paramString2, String paramString3, String paramString4) {
    if (!TextUtils.isEmpty(paramString1) && !TextUtils.isEmpty(paramString2) && !TextUtils.isEmpty(paramString3))
      try {
        Class<?> clazz = Class.forName(paramString3);
        return (String)clazz.getMethod(paramString1, new Class[] { String.class, String.class }).invoke(clazz, new Object[] { paramString2, paramString4 });
      } catch (RuntimeException runtimeException) {
        throw runtimeException;
      } catch (Exception exception) {
        SmartLog.e(TAG, "getProperty catch exception: ", exception);
        return paramString4;
      }  
    SmartLog.w(TAG, "reflect class for method has exception.");
    return paramString4;
  }
  
  private void getSimCountryCode(Context paramContext, boolean paramBoolean) {
    TelephonyManager telephonyManager = (TelephonyManager)paramContext.getApplicationContext().getSystemService("phone");
    if (telephonyManager != null) {
      String str;
      if (paramBoolean && telephonyManager.getPhoneType() != 2) {
        this.countryCode = telephonyManager.getNetworkCountryIso();
        this.countrySource = "NETWORK_COUNTRY";
        str = TAG;
        StringBuilder stringBuilder = new StringBuilder("getSimCountryCode by enableNetwork, countryCode=");
        stringBuilder.append(this.countryCode);
        SmartLog.e(str, stringBuilder.toString());
      } else {
        this.countryCode = str.getSimCountryIso();
        this.countrySource = "SIM_COUNTRY";
        String str1 = TAG;
        StringBuilder stringBuilder = new StringBuilder("getSimCountryCode by not enableNetwork, countryCode=");
        stringBuilder.append(this.countryCode);
        SmartLog.e(str1, stringBuilder.toString());
      } 
    } 
    checkCodeLenth();
  }
  
  private void getVendorCountryCode() {
    this.countrySource = "VENDOR_COUNTRY";
    this.countryCode = getProperty("get", "ro.hw.country", "android.os.SystemProperties", "UNKNOWN");
    String str = TAG;
    StringBuilder stringBuilder = new StringBuilder("getVendorCountry=");
    stringBuilder.append(this.countryCode);
    SmartLog.e(str, stringBuilder.toString());
    if ("eu".equalsIgnoreCase(this.countryCode) || "la".equalsIgnoreCase(this.countryCode)) {
      SmartLog.e(str, "getVendorCountry equals eu or la ,not reliable");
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
        SmartLog.d(TAG, "getCountryCode get country code from {%s}", "VENDOR_COUNTRY");
        return;
      } 
      getSimCountryCode(paramContext, paramBoolean);
      if (isCodeValidate()) {
        SmartLog.d(TAG, "getCountryCode get country code from {%s}", "SIM_COUNTRY");
        return;
      } 
      getLocaleCountryCode();
      if (isCodeValidate())
        SmartLog.d(TAG, "getCountryCode get country code from {%s}", "LOCALE_INFO"); 
      return;
    } catch (Exception exception) {
      SmartLog.w(TAG, "get CountryCode error");
      return;
    } 
  }
  
  private boolean isCodeValidate() {
    return !"UNKNOWN".equals(this.countryCode);
  }
  
  public String getCountryCode() {
    return this.countryCode;
  }
  
  public String getCountrySource() {
    return this.countrySource;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\internal\client\CountryCodeBean.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */