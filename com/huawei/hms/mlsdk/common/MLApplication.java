package com.huawei.hms.mlsdk.common;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.hms.api.HuaweiMobileServicesUtil;
import com.huawei.hms.mlsdk.common.internal.client.CountryCodeBean;
import com.huawei.hms.support.common.ActivityMgr;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class MLApplication {
  public static final String DEFAULT_APP_NAME = "_DEFAULT_";
  
  static final Map<String, MLApplication> a;
  
  private static final Object b = new Object();
  
  private final Context c;
  
  private final String d;
  
  private final MLApplicationSetting e;
  
  static {
    a = new HashMap<String, MLApplication>();
  }
  
  protected MLApplication(Context paramContext, String paramString, MLApplicationSetting paramMLApplicationSetting) {
    this.c = paramContext;
    this.d = paramString;
    this.e = paramMLApplicationSetting;
  }
  
  private static List<String> a() {
    ArrayList<String> arrayList = new ArrayList();
    synchronized (b) {
      Iterator<MLApplication> iterator = a.values().iterator();
      while (iterator.hasNext())
        arrayList.add(((MLApplication)iterator.next()).getAppName()); 
      Collections.sort(arrayList);
      return arrayList;
    } 
  }
  
  private static void a(Context paramContext) {
    if (AGConnectInstance.getInstance() == null)
      AGConnectInstance.initialize(paramContext); 
  }
  
  private static String b(Context paramContext) {
    String str;
    try {
      PackageManager packageManager = paramContext.getPackageManager();
      str = (packageManager.getPackageInfo(paramContext.getPackageName(), 0)).applicationInfo.loadLabel(packageManager).toString();
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      str = "";
    } 
    return str;
  }
  
  public static List<MLApplication> getAppList(Context paramContext) {
    synchronized (b) {
      ArrayList<MLApplication> arrayList = new ArrayList();
      this((Collection)a.values());
      return arrayList;
    } 
  }
  
  public static MLApplication getInstance() {
    synchronized (b) {
      IllegalStateException illegalStateException;
      MLApplication mLApplication2 = a.get("_DEFAULT_");
      MLApplication mLApplication1 = mLApplication2;
      if (mLApplication2 == null) {
        mLApplication1 = initialize(AGConnectInstance.getInstance().getContext());
        if (mLApplication1 == null) {
          illegalStateException = new IllegalStateException();
          this("Please call MLApplication.initialize(Context) to initialize application first.");
          throw illegalStateException;
        } 
      } 
      return (MLApplication)illegalStateException;
    } 
  }
  
  public static MLApplication getInstance(String paramString) {
    synchronized (b) {
      MLApplication mLApplication = a.get(paramString);
      if (mLApplication != null)
        return mLApplication; 
      List<String> list = a();
      if (list.isEmpty()) {
        str = "";
      } else {
        StringBuilder stringBuilder = new StringBuilder();
        this("Available app names: ");
        stringBuilder.append(TextUtils.join(", ", (Iterable)str));
        str = stringBuilder.toString();
      } 
      String str = String.format("application doesn't exist. current available application names:%s", new Object[] { str });
      IllegalStateException illegalStateException = new IllegalStateException();
      this(str);
      throw illegalStateException;
    } 
  }
  
  public static String getUniqueKey(String paramString, MLApplicationSetting paramMLApplicationSetting) {
    String str2 = null;
    if (paramString != null) {
      paramString = Base64.encodeToString(paramString.getBytes(Charset.defaultCharset()), 11);
    } else {
      paramString = null;
    } 
    String str1 = str2;
    if (paramMLApplicationSetting != null) {
      str1 = str2;
      if (paramMLApplicationSetting.getAppId() != null)
        str1 = Base64.encodeToString(paramMLApplicationSetting.getAppId().getBytes(Charset.defaultCharset()), 11); 
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(paramString);
    stringBuilder.append("+");
    stringBuilder.append(str1);
    return stringBuilder.toString();
  }
  
  public static MLApplication initialize(Context paramContext) {
    synchronized (b) {
      a(paramContext);
      if (a.containsKey("_DEFAULT_"))
        getInstance(); 
      MLApplicationSetting.Factory factory = new MLApplicationSetting.Factory();
      this();
      factory.create();
      return initialize(paramContext, MLApplicationSetting.fromResource(paramContext));
    } 
  }
  
  public static MLApplication initialize(Context paramContext, MLApplicationSetting paramMLApplicationSetting) {
    return initialize(paramContext, paramMLApplicationSetting, "_DEFAULT_");
  }
  
  public static MLApplication initialize(Context paramContext, MLApplicationSetting paramMLApplicationSetting, String paramString) {
    Context context;
    if (paramContext.getApplicationContext() == null) {
      context = paramContext;
    } else {
      context = paramContext.getApplicationContext();
    } 
    synchronized (b) {
      a(context);
      MLApplicationSetting mLApplicationSetting = paramMLApplicationSetting;
      if (paramMLApplicationSetting == null) {
        MLApplicationSetting.Factory factory = new MLApplicationSetting.Factory();
        this();
        factory.create();
        mLApplicationSetting = MLApplicationSetting.fromResource(paramContext);
      } 
      MLApplication mLApplication = new MLApplication();
      this(context, paramString, mLApplicationSetting);
      a.put(paramString, mLApplication);
      if (ActivityMgr.INST.getCurrentActivity() == null && context instanceof Application)
        HuaweiMobileServicesUtil.setApplication((Application)context); 
      return mLApplication;
    } 
  }
  
  public <T> T get(Class<T> paramClass) {
    return null;
  }
  
  public Context getAppContext() {
    return this.c;
  }
  
  public String getAppName() {
    return this.d;
  }
  
  public MLApplicationSetting getAppSetting() {
    return this.e;
  }
  
  public String getUniqueKey() {
    return getUniqueKey(getAppName(), getAppSetting());
  }
  
  public boolean isDefault() {
    return "_DEFAULT_".equals(getAppName());
  }
  
  public Bundle toBundle() {
    Bundle bundle = new Bundle();
    if (getAppSetting() != null) {
      bundle.putString("appid", getAppSetting().getAppId());
      bundle.putString("appName", b(getAppContext()));
      bundle.putString("packageName", getAppSetting().getPackageName());
      bundle.putString("com.huawei.hms.client.service.name:ml-computer-vision", getAppSetting().getMLSdkVersion());
      bundle.putBoolean("openHa", getAppSetting().getAcceptHa().booleanValue());
      bundle.putString("countryCode", (new CountryCodeBean(this.c, false)).getCountryCode());
    } 
    return bundle;
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder("appName=");
    stringBuilder.append(this.d);
    stringBuilder.append(", appSetting=");
    stringBuilder.append(this.e);
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\MLApplication.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */