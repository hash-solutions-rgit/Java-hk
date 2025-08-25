package com.IAA360.ChengHao.Device.Data;

import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;

public class LampModel {
  public boolean show;
  
  public int state;
  
  public int ui;
  
  public void writeLamp() {
    byte[] arrayOfByte = new byte[4];
    arrayOfByte[0] = 49;
    arrayOfByte[1] = (byte)this.ui;
    arrayOfByte[3] = (byte)this.state;
    BluetoothManager.getInstance().writeData(arrayOfByte);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Data\LampModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */