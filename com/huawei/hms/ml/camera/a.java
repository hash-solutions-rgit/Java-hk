package com.huawei.hms.ml.camera;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import java.lang.ref.WeakReference;

public class a {
  private static final String a = "a";
  
  private WeakReference<Context> b;
  
  public a(Context paramContext) {
    this.b = new WeakReference<Context>(paramContext);
  }
  
  private static String a(Context paramContext) {
    String str;
    try {
      PackageManager packageManager = paramContext.getPackageManager();
      str = (packageManager.getPackageInfo(paramContext.getPackageName(), 0)).applicationInfo.loadLabel(packageManager).toString();
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      Log.e(a, "readManifest failed ");
      str = "";
    } 
    return str;
  }
  
  public final Bundle a() {
    String str;
    if (this.b.get() == null)
      return null; 
    Bundle bundle = new Bundle();
    if (((Context)this.b.get()).getPackageName() == null) {
      str = "camera.cannot.get.package.name";
    } else {
      str = ((Context)this.b.get()).getPackageName();
    } 
    bundle.putString("packageName", str);
    bundle.putString("appid", "com.huawei.hms.ml.camera");
    bundle.putString("com.huawei.hms.client.service.name:ml-computer-vision", "ml-computer-vision:".concat("1.0.3.340"));
    bundle.putString("appName", a(this.b.get()));
    ContentResolver contentResolver = ((Context)this.b.get()).getContentResolver();
    boolean bool = false;
    if (Settings.Secure.getInt(contentResolver, "hw_app_analytics_state", 0) == 1)
      bool = true; 
    bundle.putBoolean("openHa", bool);
    bundle.putString("countryCode", (new g((Context)this.b.get())).a);
    return bundle;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\a.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */