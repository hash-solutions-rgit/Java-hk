package com.IAA360.ChengHao.WifiVersion.Activity.Device;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothInterface;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Device.Data.DeviceModel;
import com.IAA360.ChengHao.Other.HexConver;
import com.IAA360.ChengHao.Other.Permissions;
import com.IAA360.ChengHao.WifiVersion.Adapter.WifiDeviceAdapter;
import java.util.ArrayList;
import java.util.List;

public class WifiDeviceActivity extends BaseActivity {
  private List<String> addressList;
  
  private final ScanCallback callback = new ScanCallback() {
      final WifiDeviceActivity this$0;
      
      public void onScanResult(int param1Int, ScanResult param1ScanResult) {
        super.onScanResult(param1Int, param1ScanResult);
        BluetoothDevice bluetoothDevice = param1ScanResult.getDevice();
        if (bluetoothDevice.getName() != null && bluetoothDevice.getAddress() != null) {
          byte[] arrayOfByte = param1ScanResult.getScanRecord().getManufacturerSpecificData(22851);
          if (arrayOfByte != null && arrayOfByte.length > 4 && HexConver.intToBinary(arrayOfByte[4], 8).startsWith("01")) {
            DeviceModel deviceModel = new DeviceModel(bluetoothDevice);
            if (!WifiDeviceActivity.this.addressList.contains(deviceModel.address)) {
              WifiDeviceActivity.this.dismissLoading();
              WifiDeviceActivity.this.emptyText.setVisibility(8);
              WifiDeviceActivity.this.addressList.add(deviceModel.address);
              deviceModel.setImage(HexConver.bytesToString(arrayOfByte));
              WifiDeviceActivity.this.deviceAdapter.dataSourceList.add(deviceModel);
              WifiDeviceActivity.this.deviceAdapter.notifyDataSetChanged();
            } 
          } 
        } 
      }
    };
  
  private WifiDeviceAdapter deviceAdapter;
  
  private TextView emptyText;
  
  private void initializeAppearance() {
    this.deviceAdapter = new WifiDeviceAdapter((Context)this);
    ((ListView)findViewById(2131231038)).setAdapter((ListAdapter)this.deviceAdapter);
    this.deviceAdapter.onClickListener = new WifiDeviceAdapter.OnClickListener() {
        final WifiDeviceActivity this$0;
        
        public void onClick(DeviceModel param1DeviceModel) {
          Intent intent = new Intent((Context)WifiDeviceActivity.this, BTAddDeviceActivity.class);
          intent.putExtra("device", (Parcelable)param1DeviceModel.device);
          WifiDeviceActivity.this.startActivity(intent);
        }
      };
  }
  
  private void initializeDataSource() {
    this.titleView.setRightImage(2131165388);
    this.titleView.setTitleText(2131624008);
    this.emptyText = (TextView)findViewById(2131230896);
    this.addressList = new ArrayList<String>();
    this.bluetoothManager.bindBluetoothService((Context)this, new BluetoothInterface.BindService() {
          final WifiDeviceActivity this$0;
          
          public void bindService(boolean param1Boolean) {
            if (param1Boolean && Permissions.SearchDeviceRelatedPermissions((Context)WifiDeviceActivity.this, 200)) {
              BluetoothManager bluetoothManager = WifiDeviceActivity.this.bluetoothManager;
              WifiDeviceActivity wifiDeviceActivity = WifiDeviceActivity.this;
              bluetoothManager.searchDevice((AppCompatActivity)wifiDeviceActivity, wifiDeviceActivity.callback);
            } 
          }
        });
    this.bluetoothManager.initBluetoothService((Context)this);
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427384);
    initializeAppearance();
    initializeDataSource();
    showLoading();
  }
  
  public void onRequestPermissionsResult(int paramInt, String[] paramArrayOfString, int[] paramArrayOfint) {
    super.onRequestPermissionsResult(paramInt, paramArrayOfString, paramArrayOfint);
    if (paramInt == 200 && paramArrayOfint[0] == 0 && Permissions.SearchDeviceRelatedPermissions((Context)this, 200))
      this.bluetoothManager.searchDevice((AppCompatActivity)this, this.callback); 
  }
  
  protected void onRestart() {
    super.onRestart();
    this.bluetoothManager.searchDevice((AppCompatActivity)this, this.callback);
  }
  
  protected void onStop() {
    super.onStop();
    this.bluetoothManager.stopSearch(this.callback);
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


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Device\WifiDeviceActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */