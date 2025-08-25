package com.huawei.hms.framework.common;

import android.content.Context;
import android.content.pm.PackageManager;

public class PackageUtils {
  private static final String TAG = "PackageUtils";
  
  private static String USER_AGENT;
  
  private static final String VERSION = "4.0.2.300";
  
  public static String getVersionName(Context paramContext) {
    if (paramContext == null)
      return ""; 
    PackageManager packageManager = paramContext.getPackageManager();
    try {
      return (packageManager.getPackageInfo(paramContext.getPackageName(), 16384)).versionName;
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      Logger.w("PackageUtils", "", (Throwable)nameNotFoundException);
      return "";
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\common\PackageUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */