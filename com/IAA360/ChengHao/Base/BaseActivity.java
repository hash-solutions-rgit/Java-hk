package com.IAA360.ChengHao.Base;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.IAA360.ChengHao.Activity.StartActivity;
import com.IAA360.ChengHao.BlueVersion.Activity.MainActivity;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothInterface;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.CustomView.TitleBarView;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Activity.Device.SIMDeviceActivity;
import com.IAA360.ChengHao.WifiVersion.Activity.Device.WifiDeviceActivity;
import com.IAA360.ChengHao.WifiVersion.Model.LanguageModel;
import java.util.Locale;

public class BaseActivity extends AppCompatActivity {
  protected BluetoothManager bluetoothManager;
  
  protected DeviceInfoModel deviceInfo;
  
  private ProgressBar progressBar;
  
  public TitleBarView titleView;
  
  private void initLanguage() {
    Global global = Global.getInstance();
    SharedPreferences sharedPreferences = getSharedPreferences("appData", 0);
    Locale locale = (getResources().getConfiguration()).locale;
    String str3 = sharedPreferences.getString("language", locale.getLanguage());
    boolean bool = locale.getCountry().equals("TW");
    String str2 = "HK";
    String str1 = str2;
    if (!bool)
      if (locale.getCountry().equals("HK")) {
        str1 = str2;
      } else {
        str1 = "";
      }  
    str1 = sharedPreferences.getString("country", str1);
    global.areaCode = sharedPreferences.getString("AreaCode", "");
    if (global.country.isEmpty())
      global.country = sharedPreferences.getString("isoCode", locale.getCountry()); 
    for (LanguageModel languageModel : LanguageModel.getLanguageList()) {
      if (languageModel.fileName.equals(str3) && languageModel.country.equals(str1)) {
        global.languageModel = languageModel;
        break;
      } 
    } 
    if (global.languageModel == null) {
      LanguageModel languageModel = new LanguageModel();
      languageModel.name = "English";
      languageModel.fileName = "en";
      languageModel.iotName = "en-US";
      global.languageModel = languageModel;
    } 
    Resources resources = getResources();
    Configuration configuration = resources.getConfiguration();
    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
    configuration.setLocale(new Locale(global.languageModel.fileName, str1));
    resources.updateConfiguration(configuration, displayMetrics);
  }
  
  public void bluetoothConnectSuccess() {}
  
  public void bluetoothDisconnect() {
    if ((Global.getInstance()).version == 1)
      Global.getInstance().removeForActivity(1); 
  }
  
  public void dismissLoading() {
    this.progressBar.setVisibility(8);
  }
  
  public void leftButtonClick() {
    if ((Global.getInstance()).activities.size() > 1) {
      Global.getInstance().removeForActivity((Global.getInstance()).activities.size() - 1);
    } else {
      startActivity(new Intent((Context)this, StartActivity.class));
    } 
  }
  
  public void onBackPressed() {
    leftButtonClick();
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    supportRequestWindowFeature(1);
    initLanguage();
    Global.getInstance().addActivities(this);
    this.bluetoothManager = BluetoothManager.getInstance();
    this.deviceInfo = DeviceInfoModel.getInstance();
    this.bluetoothManager.setBluetoothConnect(new BluetoothInterface.BluetoothConnect() {
          final BaseActivity this$0;
          
          public void connectionState(boolean param1Boolean) {
            if (param1Boolean) {
              BaseActivity.this.bluetoothConnectSuccess();
            } else {
              BaseActivity.this.bluetoothDisconnect();
            } 
          }
        });
  }
  
  public void rightButtonClick() {}
  
  public void setContentView(int paramInt) {
    super.setContentView(paramInt);
    RelativeLayout relativeLayout = new RelativeLayout((Context)this);
    relativeLayout.setBackgroundColor(-1);
    LayoutInflater layoutInflater = (LayoutInflater)getSystemService("layout_inflater");
    ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
    TitleBarView titleBarView = new TitleBarView((Context)this);
    this.titleView = titleBarView;
    titleBarView.setClickListener(new TitleBarView.TitleBarButtonClickListener() {
          final BaseActivity this$0;
          
          public void leftButtonClick() {
            BaseActivity.this.leftButtonClick();
          }
          
          public void rightButtonClick() {
            BaseActivity.this.rightButtonClick();
          }
        });
    relativeLayout.addView((View)this.titleView, layoutParams2);
    View view = layoutInflater.inflate(paramInt, null);
    LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(-1, -1);
    layoutParams1.setMargins(0, Math.round((getResources().getDisplayMetrics()).density * 50.0F), 0, 0);
    relativeLayout.addView(view, (ViewGroup.LayoutParams)layoutParams1);
    ProgressBar progressBar = new ProgressBar((Context)this);
    this.progressBar = progressBar;
    progressBar.setProgressTintMode(PorterDuff.Mode.MULTIPLY);
    this.progressBar.getIndeterminateDrawable().setColorFilter(ContextCompat.getColor((Context)this, 2131034210), PorterDuff.Mode.SRC_IN);
    this.progressBar.setVisibility(8);
    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
    layoutParams.addRule(13);
    relativeLayout.addView((View)this.progressBar, (ViewGroup.LayoutParams)layoutParams);
    setContentView((View)relativeLayout);
  }
  
  public void showLoading() {
    this.progressBar.setVisibility(0);
    if (getClass().equals(MainActivity.class) || getClass().equals(WifiDeviceActivity.class) || getClass().equals(SIMDeviceActivity.class))
      (new Handler()).postDelayed(new Runnable() {
            final BaseActivity this$0;
            
            public void run() {
              if (BaseActivity.this.progressBar.getVisibility() != 8)
                BaseActivity.this.dismissLoading(); 
            }
          },  10000L); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Base\BaseActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */