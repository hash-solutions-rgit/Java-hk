package com.huawei.hianalytics.mn.no.no;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.huawei.hianalytics.mn.no.qr.mn;

public class op {
  private static String mn(int paramInt, String paramString) {
    switch (paramInt) {
      default:
        if (!paramString.equalsIgnoreCase("TD-SCDMA") && !paramString.equalsIgnoreCase("WCDMA")) {
          String str = paramString;
          if (paramString.equalsIgnoreCase("CDMA2000"));
          return str;
        } 
      case 13:
        return "4G";
      case 3:
      case 5:
      case 6:
      case 8:
      case 9:
      case 10:
      case 12:
      case 14:
      case 15:
        return "3G";
      case 1:
      case 2:
      case 4:
      case 7:
      case 11:
        break;
    } 
    return "2G";
  }
  
  public static String mn(Context paramContext) {
    String str2 = "";
    if (paramContext == null || paramContext.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", paramContext.getPackageName()) != 0) {
      mn.op("hmsSdk", "not have network state phone permission!");
      return "";
    } 
    ConnectivityManager connectivityManager = (ConnectivityManager)paramContext.getSystemService("connectivity");
    String str1 = str2;
    if (connectivityManager != null) {
      NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
      str1 = str2;
      if (networkInfo != null) {
        str1 = str2;
        if (networkInfo.isConnected())
          if (networkInfo.getType() == 1) {
            str1 = "WIFI";
          } else if (networkInfo.getType() == 0) {
            str1 = networkInfo.getSubtypeName();
            mn.no("hmsSdk", "Network getSubtypeName : ".concat(String.valueOf(str1)));
            str1 = mn(networkInfo.getSubtype(), str1);
          } else {
            str1 = str2;
            if (networkInfo.getType() == 16) {
              str1 = "COMPANION_PROXY";
              mn.op("hmsSdk", "type name = ".concat("COMPANION_PROXY"));
            } 
          }  
      } 
    } 
    return str1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\no\op.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */