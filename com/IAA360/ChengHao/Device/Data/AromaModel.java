package com.IAA360.ChengHao.Device.Data;

import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import java.util.ArrayList;
import java.util.List;

public class AromaModel {
  public List<DeviceTimeModel> allTimeList = new ArrayList<DeviceTimeModel>();
  
  public int day;
  
  public float fogAmount;
  
  public int index;
  
  public String name = "";
  
  public int oldOilAmount;
  
  public int remainder;
  
  public boolean save;
  
  public List<DeviceTimeModel> showTimeList = new ArrayList<DeviceTimeModel>();
  
  public float time;
  
  public int total;
  
  public boolean totalFan;
  
  public boolean totalFog;
  
  public int workTime;
  
  public void writeTotalOnOff() {
    StringBuilder stringBuilder = new StringBuilder();
    boolean bool = this.totalFan;
    String str2 = "1";
    if (bool) {
      str1 = "1";
    } else {
      str1 = "0";
    } 
    stringBuilder.append(str1);
    if (this.totalFog) {
      str1 = str2;
    } else {
      str1 = "0";
    } 
    stringBuilder.append(str1);
    String str1 = stringBuilder.toString();
    byte[] arrayOfByte = new byte[5];
    arrayOfByte[0] = 42;
    arrayOfByte[1] = (byte)this.index;
    arrayOfByte[2] = 2;
    arrayOfByte[3] = (byte)Integer.parseInt(str1, 2);
    BluetoothManager.getInstance().writeData(arrayOfByte);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Data\AromaModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */