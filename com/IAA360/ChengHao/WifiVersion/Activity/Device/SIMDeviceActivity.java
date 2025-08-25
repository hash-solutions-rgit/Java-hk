package com.IAA360.ChengHao.WifiVersion.Activity.Device;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothInterface;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.CustomView.MessageDialog;
import com.IAA360.ChengHao.Device.Data.DeviceModel;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.Other.HexConver;
import com.IAA360.ChengHao.Other.Permissions;
import com.IAA360.ChengHao.WifiVersion.Adapter.WifiDeviceAdapter;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SIMDeviceActivity extends BaseActivity {
  private String IMEI;
  
  private List<String> addressList;
  
  private final ScanCallback callback = new ScanCallback() {
      final SIMDeviceActivity this$0;
      
      public void onScanResult(int param1Int, ScanResult param1ScanResult) {
        super.onScanResult(param1Int, param1ScanResult);
        BluetoothDevice bluetoothDevice = param1ScanResult.getDevice();
        if (bluetoothDevice.getName() != null && bluetoothDevice.getAddress() != null) {
          byte[] arrayOfByte = param1ScanResult.getScanRecord().getManufacturerSpecificData(22851);
          if (arrayOfByte != null && arrayOfByte.length > 4 && HexConver.intToBinary(arrayOfByte[4], 8).startsWith("10")) {
            DeviceModel deviceModel = new DeviceModel(bluetoothDevice);
            if (!SIMDeviceActivity.this.addressList.contains(deviceModel.address)) {
              SIMDeviceActivity.this.dismissLoading();
              SIMDeviceActivity.this.emptyText.setVisibility(8);
              SIMDeviceActivity.this.addressList.add(deviceModel.address);
              deviceModel.setImage(HexConver.bytesToString(arrayOfByte));
              SIMDeviceActivity.this.deviceAdapter.dataSourceList.add(deviceModel);
              SIMDeviceActivity.this.deviceAdapter.notifyDataSetChanged();
            } 
          } 
        } 
      }
    };
  
  private WifiDeviceAdapter deviceAdapter;
  
  private TextView emptyText;
  
  private final Callback<BackDataModel> netCallback = new Callback<BackDataModel>() {
      final SIMDeviceActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        SIMDeviceActivity.this.bluetoothManager.disconnect();
        if (param1Response.body() != null && ((BackDataModel)param1Response.body()).code == 200) {
          Intent intent = new Intent((Context)SIMDeviceActivity.this, AddSuccessActivity.class);
          intent.putExtra("sno", ((BackDataModel)param1Response.body()).getJSONData().getString("sno"));
          SIMDeviceActivity.this.startActivity(intent);
        } else {
          String str;
          SIMDeviceActivity sIMDeviceActivity = SIMDeviceActivity.this;
          if (param1Response.body() != null) {
            str = ((BackDataModel)param1Response.body()).message;
          } else {
            str = "";
          } 
          sIMDeviceActivity.addFailure(str);
        } 
      }
    };
  
  private void addFailure(String paramString) {
    MessageDialog messageDialog = new MessageDialog((Context)this);
    messageDialog.show();
    messageDialog.imageView.setImageResource(2131165382);
    messageDialog.textView.setText(paramString);
  }
  
  private void initializeAppearance() {
    this.titleView.setRightImage(2131165388);
    this.titleView.setTitleText(2131624008);
    this.emptyText = (TextView)findViewById(2131230896);
    this.deviceAdapter = new WifiDeviceAdapter((Context)this);
    ((ListView)findViewById(2131231208)).setAdapter((ListAdapter)this.deviceAdapter);
    this.deviceAdapter.onClickListener = new WifiDeviceAdapter.OnClickListener() {
        final SIMDeviceActivity this$0;
        
        public void onClick(DeviceModel param1DeviceModel) {
          SIMDeviceActivity.this.showLoading();
          SIMDeviceActivity.this.bluetoothManager.connectDevice(param1DeviceModel.device);
        }
      };
  }
  
  private void initializeDataSource() {
    Global.getInstance().requestLocationUpdates();
    this.IMEI = "";
    this.addressList = new ArrayList<String>();
    this.bluetoothManager.bindBluetoothService((Context)this, new BluetoothInterface.BindService() {
          final SIMDeviceActivity this$0;
          
          public void bindService(boolean param1Boolean) {
            if (param1Boolean && Permissions.SearchDeviceRelatedPermissions((Context)SIMDeviceActivity.this, 200)) {
              BluetoothManager bluetoothManager = SIMDeviceActivity.this.bluetoothManager;
              SIMDeviceActivity sIMDeviceActivity = SIMDeviceActivity.this;
              bluetoothManager.searchDevice((AppCompatActivity)sIMDeviceActivity, sIMDeviceActivity.callback);
            } 
          }
        });
    this.bluetoothManager.initBluetoothService((Context)this);
    this.bluetoothManager.setDeviceTokenInfo(new BluetoothInterface.DeviceTokenInfo() {
          final SIMDeviceActivity this$0;
          
          public void deviceTokenInfo(byte[] param1ArrayOfbyte) {
            if (param1ArrayOfbyte.length > 1) {
              SIMDeviceActivity.access$302(SIMDeviceActivity.this, new String(Arrays.copyOfRange(param1ArrayOfbyte, 1, param1ArrayOfbyte.length), StandardCharsets.UTF_8));
              Body body = new Body();
              body.add("mac", SIMDeviceActivity.this.IMEI);
              body.addAll(Global.getInstance().getLocation());
              (NetworkManager.getInstance()).requestApi.bindDevice((JSONObject)body, Body.headerObject()).enqueue(SIMDeviceActivity.this.netCallback);
            } else {
              SIMDeviceActivity sIMDeviceActivity = SIMDeviceActivity.this;
              sIMDeviceActivity.addFailure(sIMDeviceActivity.getString(2131624010));
            } 
          }
        });
  }
  
  public void bluetoothConnectSuccess() {
    this.bluetoothManager.writeData(new byte[] { 82 });
  }
  
  public void bluetoothDisconnect() {
    dismissLoading();
    if (this.IMEI.isEmpty()) {
      Toast.makeText((Context)this, 2131624189, 1).show();
    } else {
      this.IMEI = "";
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427380);
    initializeAppearance();
    initializeDataSource();
    showLoading();
  }
  
  protected void onDestroy() {
    super.onDestroy();
    this.bluetoothManager.stopSearch(this.callback);
  }
  
  public void onRequestPermissionsResult(int paramInt, String[] paramArrayOfString, int[] paramArrayOfint) {
    super.onRequestPermissionsResult(paramInt, paramArrayOfString, paramArrayOfint);
    if (paramInt == 200 && paramArrayOfint[0] == 0 && Permissions.SearchDeviceRelatedPermissions((Context)this, 200))
      this.bluetoothManager.searchDevice((AppCompatActivity)this, this.callback); 
  }
  
  public void rightButtonClick() {
    this.addressList.clear();
    this.deviceAdapter.dataSourceList.clear();
    this.deviceAdapter.notifyDataSetChanged();
    showLoading();
    if (Permissions.SearchDeviceRelatedPermissions((Context)this, 200))
      this.bluetoothManager.searchDevice((AppCompatActivity)this, this.callback); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Device\SIMDeviceActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */