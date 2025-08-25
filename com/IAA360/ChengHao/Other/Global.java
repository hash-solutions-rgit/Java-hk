package com.IAA360.ChengHao.Other;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.IAA360.ChengHao.CustomView.MessageDialog;
import com.IAA360.ChengHao.WifiVersion.Model.LanguageModel;
import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Global {
  private static Global instance;
  
  public List<AppCompatActivity> activities = new ArrayList<AppCompatActivity>();
  
  public String areaCode = "";
  
  public String country = "";
  
  public LanguageModel languageModel;
  
  private Location location;
  
  private LocationManager locationManager;
  
  public int version;
  
  public static String getAccountType(String paramString) {
    String str = paramString;
    if (Pattern.compile("^[-\\+]?[\\d]*$").matcher(paramString).matches())
      if (paramString.startsWith("+")) {
        str = paramString;
      } else {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((getInstance()).areaCode);
        stringBuilder.append(paramString);
        str = stringBuilder.toString();
      }  
    return str;
  }
  
  public static String getAppVersion(Context paramContext) {
    String str;
    PackageManager packageManager = paramContext.getPackageManager();
    try {
      PackageInfo packageInfo = packageManager.getPackageInfo(paramContext.getPackageName(), 16384);
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      nameNotFoundException.printStackTrace();
      nameNotFoundException = null;
    } 
    if (nameNotFoundException != null) {
      str = ((PackageInfo)nameNotFoundException).versionName;
    } else {
      str = "";
    } 
    return str;
  }
  
  public static Global getInstance() {
    // Byte code:
    //   0: getstatic com/IAA360/ChengHao/Other/Global.instance : Lcom/IAA360/ChengHao/Other/Global;
    //   3: ifnonnull -> 33
    //   6: ldc com/IAA360/ChengHao/Other/Global
    //   8: monitorenter
    //   9: new com/IAA360/ChengHao/Other/Global
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/IAA360/ChengHao/Other/Global.instance : Lcom/IAA360/ChengHao/Other/Global;
    //   21: ldc com/IAA360/ChengHao/Other/Global
    //   23: monitorexit
    //   24: goto -> 33
    //   27: astore_0
    //   28: ldc com/IAA360/ChengHao/Other/Global
    //   30: monitorexit
    //   31: aload_0
    //   32: athrow
    //   33: getstatic com/IAA360/ChengHao/Other/Global.instance : Lcom/IAA360/ChengHao/Other/Global;
    //   36: areturn
    // Exception table:
    //   from	to	target	type
    //   9	24	27	finally
    //   28	31	27	finally
  }
  
  public void addActivities(AppCompatActivity paramAppCompatActivity) {
    this.activities.add(paramAppCompatActivity);
    if (this.locationManager == null)
      this.locationManager = (LocationManager)paramAppCompatActivity.getSystemService("location"); 
  }
  
  public JSONObject getLocation() {
    double d1;
    JSONObject jSONObject = new JSONObject();
    Location location = this.location;
    double d2 = 0.0D;
    if (location == null) {
      d1 = 0.0D;
    } else {
      d1 = location.getLongitude();
    } 
    jSONObject.put("longitude", Double.valueOf(d1));
    location = this.location;
    if (location == null) {
      d1 = d2;
    } else {
      d1 = location.getLatitude();
    } 
    jSONObject.put("latitude", Double.valueOf(d1));
    return jSONObject;
  }
  
  public boolean isGPS() {
    if (!this.locationManager.isProviderEnabled("gps")) {
      List<AppCompatActivity> list = this.activities;
      final AppCompatActivity activity = list.get(list.size() - 1);
      MessageDialog messageDialog = new MessageDialog((Context)appCompatActivity);
      messageDialog.show();
      messageDialog.imageView.setImageResource(2131165389);
      messageDialog.textView.setText(2131624125);
      messageDialog.listener = new MessageDialog.OnClickListener() {
          final Global this$0;
          
          final AppCompatActivity val$activity;
          
          public void onClick(View param1View) {
            Intent intent = new Intent();
            intent.setAction("android.settings.LOCATION_SOURCE_SETTINGS");
            intent.addFlags(268435456);
            activity.startActivity(intent);
          }
        };
      return false;
    } 
    return true;
  }
  
  public void removeForActivity(int paramInt) {
    if (paramInt < this.activities.size()) {
      int i = this.activities.size();
      for (byte b = 0; b < i - paramInt; b++) {
        int j = this.activities.size() - 1;
        ((AppCompatActivity)this.activities.get(j)).finish();
        this.activities.remove(j);
      } 
    } 
  }
  
  public void requestLocationUpdates() {
    if (Permissions.locationPermissions(200)) {
      this.location = this.locationManager.getLastKnownLocation("gps");
      List<String> list = this.locationManager.getProviders(true);
      if (list.size() > 0)
        this.locationManager.requestLocationUpdates(list.get(0), 200L, 10.0F, new LocationListener() {
              final Global this$0;
              
              public void onLocationChanged(Location param1Location) {
                Global.access$102(Global.instance, param1Location);
              }
            }); 
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Other\Global.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */