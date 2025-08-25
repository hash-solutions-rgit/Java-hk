package com.huawei.hms.mlsdk.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hms.mlsdk.common.internal.client.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class MLApplicationSetting {
  private final String a;
  
  private final String b;
  
  private final String c;
  
  private final String d;
  
  private final String e;
  
  private final Boolean f;
  
  private final String g;
  
  private final List<String> h;
  
  private final List<String> i;
  
  private final Map<String, Object> j;
  
  private MLApplicationSetting(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, Boolean paramBoolean, String paramString6, List<String> paramList1, List<String> paramList2, Map<String, Object> paramMap) {
    this.a = paramString1;
    this.b = paramString2;
    this.c = paramString3;
    this.d = paramString4;
    this.e = paramString5;
    this.f = paramBoolean;
    this.g = paramString6;
    this.h = paramList1;
    this.i = paramList2;
    this.j = paramMap;
  }
  
  private static String a(Context paramContext, String paramString1, String paramString2) {
    try {
      ApplicationInfo applicationInfo = paramContext.getPackageManager().getApplicationInfo(paramContext.getPackageName(), 128);
      if (applicationInfo.metaData != null)
        return applicationInfo.metaData.getString(paramString1, paramString2); 
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {}
    return paramString2;
  }
  
  private static boolean a(Object paramObject1, Object paramObject2) {
    return (paramObject1 == paramObject2 || (paramObject1 != null && paramObject1.equals(paramObject2)));
  }
  
  public static MLApplicationSetting fromResource(Context paramContext) {
    Boolean bool1;
    a a = new a(paramContext);
    String str2 = a(paramContext, "com.huawei.hms.client.service.name:ml-computer-vision", "");
    String str1 = str2;
    if (TextUtils.isEmpty(str2)) {
      str2 = "UNKNOWN";
      PackageInfo packageInfo = paramContext.getPackageManager().getPackageArchiveInfo((paramContext.getApplicationInfo()).sourceDir, 128);
      str1 = str2;
      if (packageInfo != null) {
        str1 = str2;
        if (packageInfo.applicationInfo.metaData != null)
          str1 = packageInfo.applicationInfo.metaData.getString("com.huawei.hms.client.service.name:ml-computer-vision", "UNKNOWN"); 
      } 
    } 
    Boolean bool2 = Boolean.FALSE;
    if (Settings.Secure.getInt(paramContext.getContentResolver(), "hw_app_analytics_state", 0) == 1) {
      bool1 = Boolean.TRUE;
    } else {
      bool1 = bool2;
    } 
    return new MLApplicationSetting(a.b, a.d, a.c, a.e, str1, bool1, a.a, a.f, a.g, new HashMap<String, Object>());
  }
  
  public final boolean equals(Object paramObject) {
    if (!(paramObject instanceof MLApplicationSetting))
      return false; 
    paramObject = paramObject;
    return (a(this.a, ((MLApplicationSetting)paramObject).a) && a(this.b, ((MLApplicationSetting)paramObject).b));
  }
  
  public final Boolean getAcceptHa() {
    return this.f;
  }
  
  public final String getApiKey() {
    return this.b;
  }
  
  public final String getAppId() {
    return this.a;
  }
  
  public final String getCertFingerprint() {
    return this.d;
  }
  
  public final Map<String, Object> getExtProperties() {
    return this.j;
  }
  
  public final List<String> getHaConnectorUrls() {
    return this.i;
  }
  
  public final String getMLSdkVersion() {
    return this.e;
  }
  
  public final List<String> getMLServiceUrls() {
    return this.h;
  }
  
  public final String getPackageName() {
    return this.c;
  }
  
  public final String getRegion() {
    return this.g;
  }
  
  public final int hashCode() {
    return Arrays.hashCode(new Object[] { this.a, this.b });
  }
  
  public final String toString() {
    StringBuilder stringBuilder = new StringBuilder("appId=");
    stringBuilder.append(this.a);
    stringBuilder.append(",apiKey=");
    stringBuilder.append(this.b);
    stringBuilder.append(",packageName=");
    stringBuilder.append(this.c);
    stringBuilder.append(",certFingerprint=");
    stringBuilder.append(this.d);
    stringBuilder.append(",mlSdkVersion=");
    stringBuilder.append(this.e);
    stringBuilder.append(",acceptHa=");
    stringBuilder.append(this.f);
    stringBuilder.append(",region=");
    stringBuilder.append(this.g);
    stringBuilder.append(",mlServiceUrls=");
    stringBuilder.append(this.h);
    stringBuilder.append(",haCollectorUrls=");
    stringBuilder.append(this.i);
    return stringBuilder.toString();
  }
  
  public static class BundleKeyConstants {
    public static final class AppInfo {
      public static final String appName = "appName";
      
      public static final String appid = "appid";
      
      public static final String countryCode = "countryCode";
      
      public static final String mlSdkVersion = "com.huawei.hms.client.service.name:ml-computer-vision";
      
      public static final String openHa = "openHa";
      
      public static final String packageName = "packageName";
    }
  }
  
  public static final class AppInfo {
    public static final String appName = "appName";
    
    public static final String appid = "appid";
    
    public static final String countryCode = "countryCode";
    
    public static final String mlSdkVersion = "com.huawei.hms.client.service.name:ml-computer-vision";
    
    public static final String openHa = "openHa";
    
    public static final String packageName = "packageName";
  }
  
  public static final class Factory {
    private String a;
    
    private String b;
    
    private String c;
    
    private String d;
    
    private String e;
    
    private String f;
    
    private Boolean g;
    
    private List<String> h = new ArrayList<String>();
    
    private List<String> i = new ArrayList<String>();
    
    private Map<String, Object> j = new HashMap<String, Object>();
    
    public Factory() {}
    
    public Factory(MLApplicationSetting param1MLApplicationSetting) {
      this.b = MLApplicationSetting.a(param1MLApplicationSetting);
      this.a = MLApplicationSetting.b(param1MLApplicationSetting);
      this.c = MLApplicationSetting.c(param1MLApplicationSetting);
      this.d = MLApplicationSetting.d(param1MLApplicationSetting);
      this.e = MLApplicationSetting.e(param1MLApplicationSetting);
      this.f = MLApplicationSetting.f(param1MLApplicationSetting);
      this.g = MLApplicationSetting.g(param1MLApplicationSetting);
      this.h = MLApplicationSetting.h(param1MLApplicationSetting);
      this.i = MLApplicationSetting.i(param1MLApplicationSetting);
      this.j = MLApplicationSetting.j(param1MLApplicationSetting);
    }
    
    public final MLApplicationSetting create() {
      return new MLApplicationSetting(this.b, this.a, this.c, this.d, this.f, this.g, this.e, this.h, this.i, this.j, (byte)0);
    }
    
    public final Factory setAcceptHa(Boolean param1Boolean) {
      this.g = param1Boolean;
      return this;
    }
    
    public final Factory setApiKey(String param1String) {
      this.a = param1String;
      return this;
    }
    
    public final Factory setApplicationId(String param1String) {
      this.b = param1String;
      return this;
    }
    
    public final Factory setCertFingerprint(String param1String) {
      this.d = param1String;
      return this;
    }
    
    public final Factory setExtProperties(String param1String, Object param1Object) {
      if (this.j == null)
        this.j = new HashMap<String, Object>(); 
      this.j.put(param1String, param1Object);
      return this;
    }
    
    public final Factory setHaCollectorUrls(List<String> param1List) {
      List<String> list = param1List;
      if (param1List == null)
        list = new ArrayList<String>(); 
      this.i = list;
      return this;
    }
    
    public final Factory setMLSdkVersion(String param1String) {
      this.f = param1String;
      return this;
    }
    
    public final Factory setMLServiceUrls(List<String> param1List) {
      List<String> list = param1List;
      if (param1List == null)
        list = new ArrayList<String>(); 
      this.h = list;
      return this;
    }
    
    public final Factory setPackageName(String param1String) {
      this.c = param1String;
      return this;
    }
    
    public final Factory setRegion(String param1String) {
      this.e = param1String;
      return this;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\MLApplicationSetting.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */