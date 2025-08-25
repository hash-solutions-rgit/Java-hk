package com.IAA360.ChengHao.Device.Data;

import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class DeviceInfoModel {
  private static DeviceInfoModel instance;
  
  public static String pairCode = "HK01";
  
  public String PCBVersion = "";
  
  public String appendName = "";
  
  public List<AromaModel> aromaModelList = new ArrayList<AromaModel>();
  
  public boolean battery;
  
  public int batteryAmount;
  
  public double blueVersion;
  
  public TotalControlModel controlModel;
  
  public boolean custom;
  
  public int customOffMax;
  
  public int customOffMin;
  
  public int customOnMax;
  
  public int customOnMin;
  
  public String deviceImage;
  
  public String deviceLabel = "";
  
  public String deviceName = "";
  
  public String deviceType = "";
  
  public String equipmentVersion = "";
  
  public boolean fan;
  
  public List<GradeModel> gradeModelList = new ArrayList<GradeModel>();
  
  public boolean hidVersion;
  
  public String iotId;
  
  public LampModel lampModel;
  
  public String mac;
  
  public boolean manyAroma;
  
  public int maxGrade;
  
  public boolean oil;
  
  public String oilUI;
  
  public String productKey;
  
  public String productName;
  
  public boolean reply;
  
  public boolean roundBattery;
  
  public boolean state;
  
  public static DeviceInfoModel getInstance() {
    // Byte code:
    //   0: getstatic com/IAA360/ChengHao/Device/Data/DeviceInfoModel.instance : Lcom/IAA360/ChengHao/Device/Data/DeviceInfoModel;
    //   3: ifnonnull -> 33
    //   6: ldc com/IAA360/ChengHao/Device/Data/DeviceInfoModel
    //   8: monitorenter
    //   9: new com/IAA360/ChengHao/Device/Data/DeviceInfoModel
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/IAA360/ChengHao/Device/Data/DeviceInfoModel.instance : Lcom/IAA360/ChengHao/Device/Data/DeviceInfoModel;
    //   21: ldc com/IAA360/ChengHao/Device/Data/DeviceInfoModel
    //   23: monitorexit
    //   24: goto -> 33
    //   27: astore_0
    //   28: ldc com/IAA360/ChengHao/Device/Data/DeviceInfoModel
    //   30: monitorexit
    //   31: aload_0
    //   32: athrow
    //   33: getstatic com/IAA360/ChengHao/Device/Data/DeviceInfoModel.instance : Lcom/IAA360/ChengHao/Device/Data/DeviceInfoModel;
    //   36: areturn
    // Exception table:
    //   from	to	target	type
    //   9	24	27	finally
    //   28	31	27	finally
  }
  
  public AromaModel getAromaModel(int paramInt) {
    while (this.aromaModelList.size() <= paramInt) {
      AromaModel aromaModel = new AromaModel();
      this.aromaModelList.add(aromaModel);
      aromaModel.index = this.aromaModelList.size();
    } 
    return this.aromaModelList.get(paramInt);
  }
  
  public byte[] getTime() {
    byte b;
    String str = (new SimpleDateFormat("yyMMddHHmmss")).format(new Date(System.currentTimeMillis()));
    if (this.blueVersion == 2.0D) {
      b = 2;
    } else {
      b = 33;
    } 
    return new byte[] { (byte)b, (byte)(Calendar.getInstance().get(7) - 1), (byte)Integer.parseInt(str.substring(0, 2)), (byte)Integer.parseInt(str.substring(2, 4)), (byte)Integer.parseInt(str.substring(4, 6)), (byte)Integer.parseInt(str.substring(6, 8)), (byte)Integer.parseInt(str.substring(8, 10)), (byte)Integer.parseInt(str.substring(10, 12)) };
  }
  
  public void setDeviceImage(String paramString) {
    if (paramString != null && !paramString.equals("0")) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(NetworkManager.MAIN_HOST());
      stringBuilder.append("/productImage/");
      stringBuilder.append(paramString);
      stringBuilder.append(".png");
      this.deviceImage = stringBuilder.toString();
    } else {
      this.deviceImage = "";
    } 
  }
  
  public void setDeviceName(String paramString) {
    if (paramString.startsWith("SA_") || paramString.startsWith("SE_")) {
      this.appendName = paramString.substring(0, 3);
      this.deviceName = paramString.substring(3);
      return;
    } 
    this.appendName = "";
    this.deviceName = paramString;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Data\DeviceInfoModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */