package com.bumptech.glide.signature;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.bumptech.glide.load.Key;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class ApplicationVersionSignature {
  private static final ConcurrentMap<String, Key> PACKAGE_NAME_TO_KEY = new ConcurrentHashMap<String, Key>();
  
  private static final String TAG = "AppVersionSignature";
  
  private static PackageInfo getPackageInfo(Context paramContext) {
    try {
      return paramContext.getPackageManager().getPackageInfo(paramContext.getPackageName(), 0);
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("Cannot resolve info for");
      stringBuilder.append(paramContext.getPackageName());
      Log.e("AppVersionSignature", stringBuilder.toString(), (Throwable)nameNotFoundException);
      return null;
    } 
  }
  
  private static String getVersionCode(PackageInfo paramPackageInfo) {
    String str;
    if (paramPackageInfo != null) {
      str = String.valueOf(paramPackageInfo.versionCode);
    } else {
      str = UUID.randomUUID().toString();
    } 
    return str;
  }
  
  public static Key obtain(Context paramContext) {
    String str = paramContext.getPackageName();
    ConcurrentMap<String, Key> concurrentMap = PACKAGE_NAME_TO_KEY;
    Key key2 = concurrentMap.get(str);
    Key key1 = key2;
    if (key2 == null) {
      key1 = obtainVersionSignature(paramContext);
      Key key = concurrentMap.putIfAbsent(str, key1);
      if (key != null)
        key1 = key; 
    } 
    return key1;
  }
  
  private static Key obtainVersionSignature(Context paramContext) {
    return new ObjectKey(getVersionCode(getPackageInfo(paramContext)));
  }
  
  static void reset() {
    PACKAGE_NAME_TO_KEY.clear();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\signature\ApplicationVersionSignature.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */