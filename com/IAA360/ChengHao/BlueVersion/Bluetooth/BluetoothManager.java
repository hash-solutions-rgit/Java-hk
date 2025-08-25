package com.IAA360.ChengHao.BlueVersion.Bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.IAA360.ChengHao.Device.Data.BtDataModel;
import com.IAA360.ChengHao.Device.Data.PasswordModel;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.Other.HexConver;
import com.IAA360.ChengHao.Service.MyService;

public class BluetoothManager {
  private static final String TAG = "Scent";
  
  private static BluetoothManager instance;
  
  private BluetoothInterface.BindService bindService;
  
  private MyService.BluetoothBinder bluetoothBinder;
  
  private BluetoothInterface.BluetoothConnect bluetoothConnect;
  
  private BluetoothInterface.ChangePassword changePassword;
  
  private final ServiceConnection connection = new ServiceConnection() {
      final BluetoothManager this$0;
      
      public void onServiceConnected(ComponentName param1ComponentName, IBinder param1IBinder) {
        Log.d("Scent", "绑定服务");
        BluetoothManager.access$002(BluetoothManager.this, (MyService.BluetoothBinder)param1IBinder);
        if (BluetoothManager.this.bindService != null)
          BluetoothManager.this.bindService.bindService(true); 
      }
      
      public void onServiceDisconnected(ComponentName param1ComponentName) {
        Log.d("Scent", "解绑服务");
        BluetoothManager.access$002(BluetoothManager.this, null);
        if (BluetoothManager.this.bindService != null)
          BluetoothManager.this.bindService.bindService(false); 
      }
    };
  
  private BluetoothInterface.DeviceControl deviceControl;
  
  private BluetoothInterface.DeviceNameData deviceNameData;
  
  private BluetoothInterface.DeviceNetworkState deviceNetworkState;
  
  private BluetoothInterface.DeviceTokenInfo deviceTokenInfo;
  
  private BluetoothInterface.DeviceType deviceType;
  
  private BluetoothInterface.EssentialOilInfo essentialOilInfo;
  
  private BluetoothInterface.LampData lampData;
  
  private BluetoothInterface.LoginData loginData;
  
  public BluetoothInterface.OilCalculate oilCalculate;
  
  private BluetoothInterface.TotalControl totalControl;
  
  private BluetoothInterface.VersionCodeData versionCodeData;
  
  public static BluetoothManager getInstance() {
    // Byte code:
    //   0: getstatic com/IAA360/ChengHao/BlueVersion/Bluetooth/BluetoothManager.instance : Lcom/IAA360/ChengHao/BlueVersion/Bluetooth/BluetoothManager;
    //   3: ifnonnull -> 33
    //   6: ldc com/IAA360/ChengHao/BlueVersion/Bluetooth/BluetoothManager
    //   8: monitorenter
    //   9: new com/IAA360/ChengHao/BlueVersion/Bluetooth/BluetoothManager
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/IAA360/ChengHao/BlueVersion/Bluetooth/BluetoothManager.instance : Lcom/IAA360/ChengHao/BlueVersion/Bluetooth/BluetoothManager;
    //   21: ldc com/IAA360/ChengHao/BlueVersion/Bluetooth/BluetoothManager
    //   23: monitorexit
    //   24: goto -> 33
    //   27: astore_0
    //   28: ldc com/IAA360/ChengHao/BlueVersion/Bluetooth/BluetoothManager
    //   30: monitorexit
    //   31: aload_0
    //   32: athrow
    //   33: getstatic com/IAA360/ChengHao/BlueVersion/Bluetooth/BluetoothManager.instance : Lcom/IAA360/ChengHao/BlueVersion/Bluetooth/BluetoothManager;
    //   36: areturn
    // Exception table:
    //   from	to	target	type
    //   9	24	27	finally
    //   28	31	27	finally
  }
  
  public void bindBluetoothService(Context paramContext, BluetoothInterface.BindService paramBindService) {
    this.bindService = paramBindService;
    paramContext.bindService(new Intent(paramContext, MyService.class), this.connection, 1);
  }
  
  public void connectDevice(BluetoothDevice paramBluetoothDevice) {
    MyService.BluetoothBinder bluetoothBinder = this.bluetoothBinder;
    if (bluetoothBinder != null)
      bluetoothBinder.connectDevice(paramBluetoothDevice); 
  }
  
  public void connectionState(boolean paramBoolean) {
    BluetoothInterface.BluetoothConnect bluetoothConnect = this.bluetoothConnect;
    if (bluetoothConnect != null)
      bluetoothConnect.connectionState(paramBoolean); 
  }
  
  public void deviceBackDevice(byte[] paramArrayOfbyte) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("返回：");
    stringBuilder.append(HexConver.bytesToString(paramArrayOfbyte));
    Log.d("Scent", stringBuilder.toString());
    byte b = paramArrayOfbyte[0];
    BtDataModel.readBluetoothData(paramArrayOfbyte);
    if (b != 64) {
      BluetoothInterface.EssentialOilInfo essentialOilInfo;
      if (b == -127 || b == 66) {
        BluetoothInterface.DeviceNameData deviceNameData = this.deviceNameData;
        if (deviceNameData != null)
          deviceNameData.deviceNameData(paramArrayOfbyte); 
        return;
      } 
      if (b == -125 || b == 74) {
        BluetoothInterface.DeviceControl deviceControl = this.deviceControl;
        if (deviceControl != null)
          deviceControl.deviceControl(paramArrayOfbyte); 
        return;
      } 
      if (b == -123 || b == 67) {
        BluetoothInterface.DeviceNameData deviceNameData = this.deviceNameData;
        if (deviceNameData != null)
          deviceNameData.deviceLabelData(paramArrayOfbyte); 
        return;
      } 
      if (b == -122 || b == -120 || b == 68) {
        BluetoothInterface.VersionCodeData versionCodeData = this.versionCodeData;
        if (versionCodeData != null)
          versionCodeData.versionData(paramArrayOfbyte); 
        return;
      } 
      if (b == -119 || b == 69) {
        BluetoothInterface.DeviceType deviceType = this.deviceType;
        if (deviceType != null)
          deviceType.deviceType(paramArrayOfbyte); 
        return;
      } 
      if (b == -115 || b == 75 || b == 72) {
        essentialOilInfo = this.essentialOilInfo;
        if (essentialOilInfo != null)
          essentialOilInfo.essentialOilInfo(); 
        return;
      } 
      if (b == 77) {
        BluetoothInterface.TotalControl totalControl = this.totalControl;
        if (totalControl != null)
          totalControl.totalControl((byte[])essentialOilInfo); 
      } else if (b == 80) {
        BluetoothInterface.OilCalculate oilCalculate = this.oilCalculate;
        if (oilCalculate != null)
          oilCalculate.oilCalculate((byte[])essentialOilInfo); 
      } else if (b == 81) {
        BluetoothInterface.LampData lampData = this.lampData;
        if (lampData != null)
          lampData.lampData((byte[])essentialOilInfo); 
      } else if (b == 82) {
        if (this.deviceTokenInfo != null && (Global.getInstance()).version == 3)
          this.deviceTokenInfo.deviceTokenInfo((byte[])essentialOilInfo); 
      } else if (b == 83) {
        BluetoothInterface.DeviceNetworkState deviceNetworkState = this.deviceNetworkState;
        if (deviceNetworkState != null)
          deviceNetworkState.deviceNetworkState((byte[])essentialOilInfo); 
      } else if (b == 15) {
        BluetoothInterface.ChangePassword changePassword = this.changePassword;
        if (changePassword != null)
          changePassword.changePassword((byte[])essentialOilInfo); 
      } else if (b == -113 && this.loginData != null) {
        PasswordModel passwordModel = new PasswordModel((byte[])essentialOilInfo);
        this.loginData.loginData(passwordModel);
      } 
    } 
  }
  
  public void disconnect() {
    MyService.BluetoothBinder bluetoothBinder = this.bluetoothBinder;
    if (bluetoothBinder != null)
      bluetoothBinder.disconnect(); 
  }
  
  public BluetoothInterface.EssentialOilInfo getEssentialOilInfo() {
    return this.essentialOilInfo;
  }
  
  public void initBluetoothService(Context paramContext) {
    if (this.bluetoothBinder == null) {
      paramContext.startService(new Intent(paramContext, MyService.class));
      bindBluetoothService(paramContext, this.bindService);
    } 
  }
  
  public void searchDevice(AppCompatActivity paramAppCompatActivity, ScanCallback paramScanCallback) {
    MyService.BluetoothBinder bluetoothBinder = this.bluetoothBinder;
    if (bluetoothBinder != null)
      bluetoothBinder.searchDevice(paramScanCallback); 
  }
  
  public void setBluetoothConnect(BluetoothInterface.BluetoothConnect paramBluetoothConnect) {
    this.bluetoothConnect = paramBluetoothConnect;
  }
  
  public void setChangePassword(BluetoothInterface.ChangePassword paramChangePassword) {
    this.changePassword = paramChangePassword;
  }
  
  public void setDeviceControl(BluetoothInterface.DeviceControl paramDeviceControl) {
    this.deviceControl = paramDeviceControl;
  }
  
  public void setDeviceNameData(BluetoothInterface.DeviceNameData paramDeviceNameData) {
    this.deviceNameData = paramDeviceNameData;
  }
  
  public void setDeviceNetworkState(BluetoothInterface.DeviceNetworkState paramDeviceNetworkState) {
    this.deviceNetworkState = paramDeviceNetworkState;
  }
  
  public void setDeviceTokenInfo(BluetoothInterface.DeviceTokenInfo paramDeviceTokenInfo) {
    this.deviceTokenInfo = paramDeviceTokenInfo;
  }
  
  public void setDeviceType(BluetoothInterface.DeviceType paramDeviceType) {
    this.deviceType = paramDeviceType;
  }
  
  public void setEssentialOilInfo(BluetoothInterface.EssentialOilInfo paramEssentialOilInfo) {
    this.essentialOilInfo = paramEssentialOilInfo;
  }
  
  public void setLampData(BluetoothInterface.LampData paramLampData) {
    this.lampData = paramLampData;
  }
  
  public void setLoginData(BluetoothInterface.LoginData paramLoginData) {
    this.loginData = paramLoginData;
  }
  
  public void setOilCalculate(BluetoothInterface.OilCalculate paramOilCalculate) {
    this.oilCalculate = paramOilCalculate;
  }
  
  public void setTotalControl(BluetoothInterface.TotalControl paramTotalControl) {
    this.totalControl = paramTotalControl;
  }
  
  public void setVersionCodeData(BluetoothInterface.VersionCodeData paramVersionCodeData) {
    this.versionCodeData = paramVersionCodeData;
  }
  
  public void stopSearch(ScanCallback paramScanCallback) {
    MyService.BluetoothBinder bluetoothBinder = this.bluetoothBinder;
    if (bluetoothBinder != null)
      bluetoothBinder.stopSearch(paramScanCallback); 
  }
  
  public void writeData(byte[] paramArrayOfbyte) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("发送：");
    stringBuilder.append(HexConver.bytesToString(paramArrayOfbyte));
    Log.d("Scent", stringBuilder.toString());
    MyService.BluetoothBinder bluetoothBinder = this.bluetoothBinder;
    if (bluetoothBinder != null) {
      if (paramArrayOfbyte[0] == -113) {
        this.deviceNameData = null;
        this.deviceControl = null;
        this.versionCodeData = null;
      } 
      bluetoothBinder.writeData(paramArrayOfbyte);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\BlueVersion\Bluetooth\BluetoothManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */