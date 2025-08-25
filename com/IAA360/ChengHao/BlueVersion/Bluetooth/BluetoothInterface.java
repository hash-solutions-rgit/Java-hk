package com.IAA360.ChengHao.BlueVersion.Bluetooth;

import com.IAA360.ChengHao.Device.Data.PasswordModel;

public class BluetoothInterface {
  public static interface BindService {
    void bindService(boolean param1Boolean);
  }
  
  public static interface BluetoothConnect {
    void connectionState(boolean param1Boolean);
  }
  
  public static interface ChangePassword {
    void changePassword(byte[] param1ArrayOfbyte);
  }
  
  public static interface DeviceControl {
    void deviceControl(byte[] param1ArrayOfbyte);
  }
  
  public static interface DeviceNameData {
    void deviceLabelData(byte[] param1ArrayOfbyte);
    
    void deviceNameData(byte[] param1ArrayOfbyte);
  }
  
  public static interface DeviceNetworkState {
    void deviceNetworkState(byte[] param1ArrayOfbyte);
  }
  
  public static interface DeviceTokenInfo {
    void deviceTokenInfo(byte[] param1ArrayOfbyte);
  }
  
  public static interface DeviceType {
    void deviceType(byte[] param1ArrayOfbyte);
  }
  
  public static interface EssentialOilInfo {
    void essentialOilInfo();
  }
  
  public static interface LampData {
    void lampData(byte[] param1ArrayOfbyte);
  }
  
  public static interface LoginData {
    void loginData(PasswordModel param1PasswordModel);
  }
  
  public static interface OilCalculate {
    void oilCalculate(byte[] param1ArrayOfbyte);
  }
  
  public static interface TotalControl {
    void totalControl(byte[] param1ArrayOfbyte);
  }
  
  public static interface VersionCodeData {
    void versionData(byte[] param1ArrayOfbyte);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\BlueVersion\Bluetooth\BluetoothInterface.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */