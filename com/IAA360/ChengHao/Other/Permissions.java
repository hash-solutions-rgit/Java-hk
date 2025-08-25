package com.IAA360.ChengHao.Other;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;

public class Permissions {
  public static boolean SearchDeviceRelatedPermissions(Context paramContext, int paramInt) {
    AppCompatActivity appCompatActivity = (Global.getInstance()).activities.get((Global.getInstance()).activities.size() - 1);
    if (locationPermissions(paramInt)) {
      if (Build.VERSION.SDK_INT >= 31 && (paramContext.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") != 0 || paramContext.checkSelfPermission("android.permission.BLUETOOTH_SCAN") != 0)) {
        appCompatActivity.requestPermissions(new String[] { "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_SCAN" }, paramInt);
        return false;
      } 
      return true;
    } 
    return false;
  }
  
  public static boolean locationPermissions(int paramInt) {
    AppCompatActivity appCompatActivity = (Global.getInstance()).activities.get((Global.getInstance()).activities.size() - 1);
    if (Global.getInstance().isGPS()) {
      if (appCompatActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0 || appCompatActivity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
        appCompatActivity.requestPermissions(new String[] { "android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION" }, paramInt);
        return false;
      } 
      return true;
    } 
    return false;
  }
  
  public static boolean requestCameraPermissions(Context paramContext, int paramInt) {
    AppCompatActivity appCompatActivity = (Global.getInstance()).activities.get((Global.getInstance()).activities.size() - 1);
    if (paramContext.checkSelfPermission("android.permission.CAMERA") != 0) {
      appCompatActivity.requestPermissions(new String[] { "android.permission.CAMERA" }, paramInt);
      return false;
    } 
    return (((ConnectivityManager)appCompatActivity.getSystemService("connectivity")).getActiveNetworkInfo().getType() == 0) ? requestReadPhonePermissions(paramInt) : true;
  }
  
  public static boolean requestReadPhonePermissions(int paramInt) {
    AppCompatActivity appCompatActivity = (Global.getInstance()).activities.get((Global.getInstance()).activities.size() - 1);
    if (appCompatActivity.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
      appCompatActivity.requestPermissions(new String[] { "android.permission.READ_PHONE_STATE" }, paramInt);
      return false;
    } 
    return true;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Other\Permissions.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */