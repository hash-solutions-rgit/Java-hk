package com.IAA360.ChengHao.WifiVersion.Activity.Device;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothInterface;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.CustomView.NoScrollViewPager;
import com.IAA360.ChengHao.Device.Adapter.ControlAdapter;
import com.IAA360.ChengHao.Device.Data.BtDataModel;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Fragments.Next2Fragment;
import com.IAA360.ChengHao.WifiVersion.Fragments.Next3Fragment;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BTAddDeviceActivity extends BaseActivity implements ViewPager.OnPageChangeListener {
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final BTAddDeviceActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        Intent intent = new Intent((Context)BTAddDeviceActivity.this, AddSuccessActivity.class);
        if (param1Response.body() != null && ((BackDataModel)param1Response.body()).code == 200) {
          intent.putExtra("sno", ((BackDataModel)param1Response.body()).getJSONData().getString("sno"));
        } else {
          String str;
          if (param1Response.body() != null) {
            str = ((BackDataModel)param1Response.body()).message;
          } else {
            str = BTAddDeviceActivity.this.getString(2131624189);
          } 
          intent.putExtra("message", str);
        } 
        BTAddDeviceActivity.this.startActivity(intent);
      }
    };
  
  private Next2Fragment fragment1;
  
  private Next3Fragment fragment2;
  
  private boolean isConnect;
  
  private TextView next1Text;
  
  private TextView next2Text;
  
  private Button nextButton;
  
  private int state;
  
  private boolean timeOut;
  
  private NoScrollViewPager viewPager;
  
  private void initializeAppearance() {
    this.next1Text = (TextView)findViewById(2131231287);
    this.next2Text = (TextView)findViewById(2131231288);
    this.viewPager = (NoScrollViewPager)findViewById(2131231344);
    this.nextButton = (Button)findViewById(2131230835);
    this.fragment1 = new Next2Fragment();
    this.fragment2 = new Next3Fragment();
    this.viewPager.addOnPageChangeListener(this);
    this.next1Text.setSelected(true);
    this.nextButton.setOnClickListener(new View.OnClickListener() {
          final BTAddDeviceActivity this$0;
          
          public void onClick(View param1View) {
            if (BTAddDeviceActivity.this.nextButton.getText().toString().equals(BTAddDeviceActivity.this.getString(2131624116))) {
              if (BTAddDeviceActivity.this.fragment1.getWifiName().length() > 0) {
                BTAddDeviceActivity.this.viewPager.setCurrentItem(1);
              } else {
                Toast.makeText((Context)BTAddDeviceActivity.this, 2131624129, 1).show();
              } 
            } else if (BTAddDeviceActivity.this.nextButton.getText().toString().equals(BTAddDeviceActivity.this.getString(2131623985))) {
              BTAddDeviceActivity.this.leftButtonClick();
            } 
          }
        });
  }
  
  private void initializeDatasource() {
    Global.getInstance().requestLocationUpdates();
    this.titleView.setTitleText(2131623967);
    this.next1Text.setText(String.valueOf(1));
    this.next2Text.setText(String.valueOf(2));
    ArrayList<Next2Fragment> arrayList = new ArrayList();
    arrayList.add(this.fragment1);
    arrayList.add(this.fragment2);
    ControlAdapter controlAdapter = new ControlAdapter(getSupportFragmentManager(), 1, arrayList);
    this.viewPager.setAdapter((PagerAdapter)controlAdapter);
    this.bluetoothManager.setDeviceNetworkState(new BluetoothInterface.DeviceNetworkState() {
          final BTAddDeviceActivity this$0;
          
          public void deviceNetworkState(byte[] param1ArrayOfbyte) {
            BTAddDeviceActivity.access$302(BTAddDeviceActivity.this, param1ArrayOfbyte[1]);
            if (BTAddDeviceActivity.this.state == 4) {
              BTAddDeviceActivity.this.bluetoothManager.disconnect();
              SharedPreferences.Editor editor = BTAddDeviceActivity.this.getSharedPreferences("appData", 0).edit();
              editor.putString(BTAddDeviceActivity.this.fragment1.getWifiName(), BTAddDeviceActivity.this.fragment1.getWifiPassword());
              editor.apply();
              Body body = new Body();
              body.add("mac", BTAddDeviceActivity.this.deviceInfo.mac);
              body.addAll(Global.getInstance().getLocation());
              (NetworkManager.getInstance()).requestApi.bindDevice((JSONObject)body, Body.headerObject()).enqueue(BTAddDeviceActivity.this.callback);
            } 
          }
        });
  }
  
  public void bluetoothConnectSuccess() {
    this.isConnect = true;
    JSONObject jSONObject = new JSONObject();
    jSONObject.put("ssid", this.fragment1.getWifiName());
    if (this.fragment1.getWifiPassword().length() > 0)
      jSONObject.put("pwd", this.fragment1.getWifiPassword()); 
    BtDataModel.writeWiFiInfo(jSONObject.toJSONString());
  }
  
  public void bluetoothDisconnect() {
    if (this.state != 4 && !this.timeOut)
      super.leftButtonClick(); 
  }
  
  public void leftButtonClick() {
    if (this.isConnect) {
      this.bluetoothManager.disconnect();
    } else {
      super.leftButtonClick();
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427357);
    initializeAppearance();
    initializeDatasource();
  }
  
  public void onPageScrollStateChanged(int paramInt) {}
  
  public void onPageScrolled(int paramInt1, float paramFloat, int paramInt2) {}
  
  public void onPageSelected(int paramInt) {
    TextView textView = this.next2Text;
    boolean bool2 = false;
    if (paramInt == 1) {
      bool1 = true;
    } else {
      bool1 = false;
    } 
    textView.setSelected(bool1);
    textView = this.next1Text;
    boolean bool1 = bool2;
    if (paramInt == 0)
      bool1 = true; 
    textView.setSelected(bool1);
    if (paramInt == 1) {
      this.nextButton.setText(2131623985);
      this.fragment2.startTime(new Next3Fragment.TimeCallback() {
            final BTAddDeviceActivity this$0;
            
            public void timeCallback(int param1Int) {
              if (param1Int == 60 && BTAddDeviceActivity.this.state != 4) {
                BTAddDeviceActivity.access$702(BTAddDeviceActivity.this, true);
                BTAddDeviceActivity.this.bluetoothManager.disconnect();
                Intent intent = new Intent((Context)BTAddDeviceActivity.this, AddSuccessActivity.class);
                intent.putExtra("message", BTAddDeviceActivity.this.getString(2131624189));
                BTAddDeviceActivity.this.startActivity(intent);
              } 
            }
          });
      this.fragment2.setSteps(1);
      this.bluetoothManager.connectDevice((BluetoothDevice)getIntent().getParcelableExtra("device"));
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Device\BTAddDeviceActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */