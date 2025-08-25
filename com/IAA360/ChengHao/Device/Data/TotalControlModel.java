package com.IAA360.ChengHao.Device.Data;

import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;

public class TotalControlModel {
  public boolean demo;
  
  public boolean fan;
  
  public boolean lamp;
  
  public boolean onOff;
  
  public boolean show;
  
  public void writeTotalControl() {
    StringBuffer stringBuffer = new StringBuffer();
    stringBuffer.append(this.lamp);
    stringBuffer.append(1);
    stringBuffer.append(this.demo);
    stringBuffer.append(this.fan);
    stringBuffer.append(this.onOff);
    byte b = (byte)Integer.parseInt(stringBuffer.toString(), 2);
    BluetoothManager.getInstance().writeData(new byte[] { 45, b });
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Data\TotalControlModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */