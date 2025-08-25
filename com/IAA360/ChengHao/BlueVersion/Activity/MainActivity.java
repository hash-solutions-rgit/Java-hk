package com.IAA360.ChengHao.BlueVersion.Activity;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.BlueVersion.Adapter.DeviceAdapter;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothInterface;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Device.Data.DeviceModel;
import com.IAA360.ChengHao.Other.HexConver;
import com.IAA360.ChengHao.Other.Permissions;
import java.util.ArrayList;

public class MainActivity extends BaseActivity {
  private final ScanCallback callback = new ScanCallback() {
      final MainActivity this$0;
      
      public void onScanResult(int param1Int, ScanResult param1ScanResult) {
        super.onScanResult(param1Int, param1ScanResult);
        BluetoothDevice bluetoothDevice = param1ScanResult.getDevice();
        if (bluetoothDevice.getName() != null && bluetoothDevice.getAddress() != null) {
          byte[] arrayOfByte = param1ScanResult.getScanRecord().getManufacturerSpecificData(22851);
          if (arrayOfByte != null || bluetoothDevice.getName().startsWith("SA_") || bluetoothDevice.getName().startsWith("SE_")) {
            MainActivity.this.dismissLoading();
            MainActivity.this.emptyText.setVisibility(8);
            DeviceModel deviceModel = new DeviceModel(bluetoothDevice);
            if (arrayOfByte != null && arrayOfByte.length > 3)
              deviceModel.setImage(HexConver.bytesToString(arrayOfByte)); 
            MainActivity.this.deviceAdapter.addDevice(deviceModel);
          } 
        } 
      }
    };
  
  private DeviceAdapter deviceAdapter;
  
  private TextView emptyText;
  
  private void initializeAppearance() {
    this.emptyText = (TextView)findViewById(2131230896);
    ListView listView = (ListView)findViewById(2131231038);
    DeviceAdapter deviceAdapter = new DeviceAdapter((Context)this, new ArrayList());
    this.deviceAdapter = deviceAdapter;
    listView.setAdapter((ListAdapter)deviceAdapter);
    listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
          final MainActivity this$0;
          
          public void onItemClick(AdapterView<?> param1AdapterView, View param1View, int param1Int, long param1Long) {
            DeviceModel deviceModel = MainActivity.this.deviceAdapter.selectItem(param1Int);
            Intent intent = new Intent((Context)MainActivity.this, CheckPasswordActivity.class);
            intent.putExtra("device", (Parcelable)deviceModel.device);
            intent.putExtra("name", deviceModel.name);
            MainActivity.this.startActivity(intent);
          }
        });
  }
  
  private void initializeDataSource() {
    this.titleView.setRightImage(2131165388);
    this.titleView.setTitleText(2131624008);
    this.bluetoothManager.bindBluetoothService((Context)this, new BluetoothInterface.BindService() {
          final MainActivity this$0;
          
          public void bindService(boolean param1Boolean) {
            if (param1Boolean && Permissions.SearchDeviceRelatedPermissions((Context)MainActivity.this, 200)) {
              BluetoothManager bluetoothManager = MainActivity.this.bluetoothManager;
              MainActivity mainActivity = MainActivity.this;
              bluetoothManager.searchDevice((AppCompatActivity)mainActivity, mainActivity.callback);
            } 
          }
        });
    this.bluetoothManager.initBluetoothService((Context)this);
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427370);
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
    this.bluetoothManager.disconnect();
    if (Permissions.SearchDeviceRelatedPermissions((Context)this, 200))
      this.bluetoothManager.searchDevice((AppCompatActivity)this, this.callback); 
  }
  
  protected void onStop() {
    super.onStop();
    this.bluetoothManager.stopSearch(this.callback);
  }
  
  public void rightButtonClick() {
    this.deviceAdapter.clearDevice();
    showLoading();
    if (Permissions.SearchDeviceRelatedPermissions((Context)this, 200))
      this.bluetoothManager.searchDevice((AppCompatActivity)this, this.callback); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\BlueVersion\Activity\MainActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */