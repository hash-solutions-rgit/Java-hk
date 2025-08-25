package com.IAA360.ChengHao.Device.Data;

import android.bluetooth.BluetoothDevice;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import java.io.Serializable;

public class DeviceModel implements Serializable {
  public String address;
  
  public BluetoothDevice device;
  
  public String image;
  
  public String name;
  
  public DeviceModel(BluetoothDevice paramBluetoothDevice) {
    this.device = paramBluetoothDevice;
    this.address = paramBluetoothDevice.getAddress();
    this.image = "";
    setName(paramBluetoothDevice.getName());
  }
  
  public void setImage(String paramString) {
    int i = Integer.parseInt(paramString.substring(2, 8), 16);
    if (i > 0) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(NetworkManager.MAIN_HOST());
      stringBuilder.append("/productImage/");
      stringBuilder.append(i);
      stringBuilder.append("bt.png");
      this.image = stringBuilder.toString();
    } 
  }
  
  public void setName(String paramString) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'SA_'
    //   3: invokevirtual startsWith : (Ljava/lang/String;)Z
    //   6: ifne -> 20
    //   9: aload_1
    //   10: astore_2
    //   11: aload_1
    //   12: ldc 'SE_'
    //   14: invokevirtual startsWith : (Ljava/lang/String;)Z
    //   17: ifeq -> 26
    //   20: aload_1
    //   21: iconst_3
    //   22: invokevirtual substring : (I)Ljava/lang/String;
    //   25: astore_2
    //   26: aload_0
    //   27: aload_2
    //   28: putfield name : Ljava/lang/String;
    //   31: return
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Data\DeviceModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */