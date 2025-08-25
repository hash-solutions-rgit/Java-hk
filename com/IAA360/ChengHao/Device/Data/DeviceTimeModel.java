package com.IAA360.ChengHao.Device.Data;

import android.content.Context;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.Other.HexConver;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class DeviceTimeModel implements Serializable {
  public int aroma;
  
  public boolean customGrade;
  
  public int customStop;
  
  public int customWork;
  
  public boolean fan;
  
  public int grade;
  
  public int hourOff;
  
  public int hourOn;
  
  public int index;
  
  public int minuteOff;
  
  public int minuteOn;
  
  public String repeat;
  
  public boolean show;
  
  public boolean timeOnOff;
  
  public DeviceTimeModel() {}
  
  public DeviceTimeModel(String paramString) {
    int i = Integer.parseInt(paramString.substring(2, 6), 16);
    int j = Integer.parseInt(paramString.substring(6, 10), 16);
    boolean bool2 = false;
    if (paramString.charAt(0) == '1') {
      bool1 = true;
    } else {
      bool1 = false;
    } 
    this.show = bool1;
    if (paramString.charAt(1) == '1') {
      bool1 = true;
    } else {
      bool1 = false;
    } 
    this.timeOnOff = bool1;
    this.hourOn = i / 60;
    this.minuteOn = i % 60;
    this.hourOff = j / 60;
    this.minuteOff = j % 60;
    this.repeat = HexConver.hexadecimalToBinary(paramString.substring(10, 12), 7);
    if (paramString.charAt(12) == '1') {
      bool1 = true;
    } else {
      bool1 = false;
    } 
    this.fan = bool1;
    boolean bool1 = bool2;
    if (paramString.charAt(13) == '1')
      bool1 = true; 
    this.customGrade = bool1;
    this.grade = Integer.parseInt(paramString.substring(14, 16), 16);
    this.customWork = Integer.parseInt(paramString.substring(16, 20), 16);
    this.customStop = Integer.parseInt(paramString.substring(20, 24), 16);
  }
  
  public DeviceTimeModel(byte[] paramArrayOfbyte) {
    AromaModel aromaModel;
    String str2;
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    String str1 = HexConver.bytesToString(paramArrayOfbyte);
    boolean bool = false;
    byte b = paramArrayOfbyte[0];
    if (b != -125) {
      if (b == 74) {
        str2 = HexConver.hexadecimalToBinary(str1.substring(12, 14), 3);
        this.aroma = paramArrayOfbyte[1];
        this.index = paramArrayOfbyte[5];
        if (str2.charAt(0) == '1') {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        this.fan = bool1;
        if (str2.charAt(1) == '1') {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        this.timeOnOff = bool1;
        if (str2.charAt(2) == '1') {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        this.show = bool1;
        this.hourOn = paramArrayOfbyte[7];
        this.minuteOn = paramArrayOfbyte[8];
        this.hourOff = paramArrayOfbyte[9];
        this.minuteOff = paramArrayOfbyte[10];
        this.repeat = HexConver.hexadecimalToBinary(str1.substring(22, 24), 7);
        if (paramArrayOfbyte[12] == 1) {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        this.customGrade = bool1;
        this.grade = Math.max(paramArrayOfbyte[13], 1);
        if (paramArrayOfbyte.length > 14) {
          this.customWork = HexConver.byteToInt(paramArrayOfbyte[14], paramArrayOfbyte[15]);
          this.customStop = HexConver.byteToInt(paramArrayOfbyte[16], paramArrayOfbyte[17]);
        } 
        str2 = HexConver.hexadecimalToBinary(str1.substring(6, 8), 2);
        aromaModel = DeviceInfoModel.getInstance().getAromaModel(this.aroma - 1);
        if (str2.charAt(0) == '1') {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        aromaModel.totalFan = bool1;
        boolean bool1 = bool;
        if (str2.charAt(1) == '1')
          bool1 = true; 
        aromaModel.totalFog = bool1;
        aromaModel.workTime = paramArrayOfbyte[4];
      } 
    } else {
      boolean bool1;
      String str4 = HexConver.hexadecimalToBinary(aromaModel.substring(2, 4), 5);
      String str3 = HexConver.hexadecimalToBinary(aromaModel.substring(18, 20), 8);
      this.aroma = 1;
      if (str4.charAt(0) == '1') {
        bool1 = true;
      } else {
        bool1 = false;
      } 
      this.timeOnOff = bool1;
      this.index = Integer.parseInt(str4.substring(1), 2);
      this.hourOn = paramArrayOfbyte[2];
      this.minuteOn = paramArrayOfbyte[3];
      this.hourOff = paramArrayOfbyte[4];
      this.minuteOff = paramArrayOfbyte[5];
      this.repeat = HexConver.hexadecimalToBinary(aromaModel.substring(12, 14), 7);
      b = paramArrayOfbyte[7];
      this.grade = b;
      if (b == 0) {
        bool1 = true;
      } else {
        bool1 = false;
      } 
      this.customGrade = bool1;
      if (this.hourOn != 0 || this.minuteOn != 0 || this.hourOff != 0 || this.minuteOff != 0) {
        bool1 = true;
      } else {
        bool1 = false;
      } 
      this.show = bool1;
      if (paramArrayOfbyte.length > 15) {
        this.customWork = HexConver.byteToInt(paramArrayOfbyte[15], paramArrayOfbyte[16]);
        this.customStop = HexConver.byteToInt(paramArrayOfbyte[17], paramArrayOfbyte[18]);
      } 
      if (this.index == 1) {
        ((DeviceInfoModel)str2).maxGrade = paramArrayOfbyte[8];
        if (str3.charAt(6) == '1') {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        ((DeviceInfoModel)str2).oil = bool1;
        if (str3.charAt(5) == '1') {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        ((DeviceInfoModel)str2).battery = bool1;
        if (str3.charAt(4) == '1') {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        ((DeviceInfoModel)str2).custom = bool1;
        if (str3.charAt(3) == '1') {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        ((DeviceInfoModel)str2).roundBattery = bool1;
        ((DeviceInfoModel)str2).batteryAmount = paramArrayOfbyte[14];
        AromaModel aromaModel1 = str2.getAromaModel(0);
        aromaModel1.remainder = Integer.parseInt(aromaModel.substring(20, 24), 16);
        aromaModel1.total = Integer.parseInt(aromaModel.substring(24, 28), 16);
      } 
      int i = this.index;
      if (i < 5) {
        if (i == 1) {
          BluetoothManager.getInstance().writeData(new byte[] { -119 });
        } else {
          byte b1 = (byte)(i + 1);
          BluetoothManager.getInstance().writeData(new byte[] { -125, b1 });
        } 
      } else if (i == 5) {
        if (((DeviceInfoModel)str2).hidVersion) {
          if (((DeviceInfoModel)str2).custom)
            BluetoothManager.getInstance().writeData(new byte[] { -124 }); 
        } else {
          BluetoothManager.getInstance().writeData(new byte[] { -122 });
        } 
      } 
    } 
  }
  
  public static List<DeviceTimeModel> deviceWorkTime(JSONObject paramJSONObject) {
    ArrayList<DeviceTimeModel> arrayList = new ArrayList();
    for (String str : paramJSONObject.keySet()) {
      boolean bool4 = true;
      boolean bool2 = true;
      boolean bool3 = true;
      boolean bool1 = true;
      int i = Integer.parseInt(str.substring(1, 2));
      while (arrayList.size() < i) {
        DeviceTimeModel deviceTimeModel1 = new DeviceTimeModel();
        deviceTimeModel1.index = arrayList.size() + 1;
        arrayList.add(deviceTimeModel1);
      } 
      DeviceTimeModel deviceTimeModel = arrayList.get(i - 1);
      i = paramJSONObject.getIntValue(str);
      if (str.endsWith("Display")) {
        if (i != 1)
          bool1 = false; 
        deviceTimeModel.show = bool1;
        continue;
      } 
      if (str.endsWith("OnOff")) {
        if (i == 1) {
          bool1 = bool4;
        } else {
          bool1 = false;
        } 
        deviceTimeModel.timeOnOff = bool1;
        continue;
      } 
      if (str.endsWith("Start")) {
        deviceTimeModel.hourOn = i / 60;
        deviceTimeModel.minuteOn = i % 60;
        continue;
      } 
      if (str.endsWith("Stop")) {
        deviceTimeModel.hourOff = i / 60;
        deviceTimeModel.minuteOff = i % 60;
        continue;
      } 
      if (str.endsWith("Week")) {
        deviceTimeModel.repeat = HexConver.intToBinary(i, 7);
        continue;
      } 
      if (str.endsWith("Fan")) {
        if (i == 1) {
          bool1 = bool2;
        } else {
          bool1 = false;
        } 
        deviceTimeModel.fan = bool1;
        continue;
      } 
      if (str.endsWith("GradeMode")) {
        if (i == 1) {
          bool1 = bool3;
        } else {
          bool1 = false;
        } 
        deviceTimeModel.customGrade = bool1;
        continue;
      } 
      if (str.endsWith("Grade")) {
        deviceTimeModel.grade = i;
        continue;
      } 
      if (str.endsWith("CustomWorking")) {
        deviceTimeModel.customWork = i;
        continue;
      } 
      if (str.endsWith("CustomPause"))
        deviceTimeModel.customStop = i; 
    } 
    return arrayList;
  }
  
  public void deleteTime() {
    this.timeOnOff = false;
    this.show = false;
    this.hourOn = 0;
    this.minuteOn = 0;
    this.hourOff = 0;
    this.minuteOff = 0;
    this.repeat = "0000000";
    if ((Global.getInstance()).version == 1) {
      writeData();
    } else {
      WifiDataModel.writeWifiData(WifiDataModel.aromaKey[this.aroma - 1]);
    } 
    if ((DeviceInfoModel.getInstance()).oilUI.equals("010"))
      CalculateModel.dayCalculate(this.aroma - 1); 
  }
  
  public String getRepeatString(Context paramContext) {
    StringBuilder stringBuilder = new StringBuilder();
    for (byte b = 0; b < this.repeat.length(); b++) {
      String str = this.repeat;
      if (str.charAt(str.length() - 1 - b) == '1') {
        (new int[7])[0] = 2131624185;
        (new int[7])[1] = 2131624069;
        (new int[7])[2] = 2131624193;
        (new int[7])[3] = 2131624199;
        (new int[7])[4] = 2131624188;
        (new int[7])[5] = 2131624029;
        (new int[7])[6] = 2131624155;
        stringBuilder.append(paramContext.getText((new int[7])[b]));
        if (b < this.repeat.length() - 1)
          stringBuilder.append(" "); 
      } 
    } 
    return stringBuilder.toString();
  }
  
  public String getTimeString() {
    StringBuilder stringBuilder = new StringBuilder();
    DecimalFormat decimalFormat = new DecimalFormat("00");
    stringBuilder.append(decimalFormat.format(this.hourOn));
    stringBuilder.append(":");
    stringBuilder.append(decimalFormat.format(this.minuteOn));
    stringBuilder.append(" - ");
    stringBuilder.append(decimalFormat.format(this.hourOff));
    stringBuilder.append(":");
    stringBuilder.append(decimalFormat.format(this.minuteOff));
    return stringBuilder.toString();
  }
  
  public void writeData() {
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    double d = deviceInfoModel.blueVersion;
    int i = 0;
    String str = "1";
    if (d == 2.0D) {
      byte[] arrayOfByte;
      StringBuilder stringBuilder = new StringBuilder();
      if (!this.timeOnOff)
        str = "0"; 
      stringBuilder.append(str);
      stringBuilder.append(HexConver.intToBinary(this.index, 4));
      String str1 = stringBuilder.toString();
      if (deviceInfoModel.custom) {
        arrayOfByte = new byte[19];
        int j = this.customWork;
        arrayOfByte[15] = (byte)(j / 256);
        arrayOfByte[16] = (byte)(j % 256);
        j = this.customStop;
        arrayOfByte[17] = (byte)(j / 256);
        arrayOfByte[18] = (byte)(j % 256);
      } else {
        arrayOfByte = new byte[15];
      } 
      arrayOfByte[0] = 3;
      arrayOfByte[1] = (byte)Integer.parseInt(str1, 2);
      arrayOfByte[2] = (byte)this.hourOn;
      arrayOfByte[3] = (byte)this.minuteOn;
      arrayOfByte[4] = (byte)this.hourOff;
      arrayOfByte[5] = (byte)this.minuteOff;
      arrayOfByte[6] = (byte)Integer.parseInt(this.repeat, 2);
      if (!this.customGrade)
        i = this.grade; 
      arrayOfByte[7] = (byte)i;
      BluetoothManager.getInstance().writeData(arrayOfByte);
    } else if ((DeviceInfoModel.getInstance()).blueVersion == 3.0D) {
      byte[] arrayOfByte;
      AromaModel aromaModel = DeviceInfoModel.getInstance().getAromaModel(this.aroma - 1);
      StringBuilder stringBuilder1 = new StringBuilder();
      if (aromaModel.totalFan) {
        str1 = "1";
      } else {
        str1 = "0";
      } 
      stringBuilder1.append(str1);
      if (aromaModel.totalFog) {
        str1 = "1";
      } else {
        str1 = "0";
      } 
      stringBuilder1.append(str1);
      String str2 = stringBuilder1.toString();
      StringBuilder stringBuilder2 = new StringBuilder();
      if (this.fan) {
        str1 = "1";
      } else {
        str1 = "0";
      } 
      stringBuilder2.append(str1);
      if (this.timeOnOff) {
        str1 = "1";
      } else {
        str1 = "0";
      } 
      stringBuilder2.append(str1);
      if (!this.show)
        str = "0"; 
      stringBuilder2.append(str);
      String str1 = stringBuilder2.toString();
      if (deviceInfoModel.custom) {
        arrayOfByte = new byte[18];
        i = this.customWork;
        arrayOfByte[14] = (byte)(i / 256);
        arrayOfByte[15] = (byte)(i % 256);
        i = this.customStop;
        arrayOfByte[16] = (byte)(i / 256);
        arrayOfByte[17] = (byte)(i % 256);
      } else {
        arrayOfByte = new byte[14];
      } 
      arrayOfByte[0] = 42;
      arrayOfByte[1] = (byte)this.aroma;
      arrayOfByte[2] = 2;
      arrayOfByte[3] = (byte)Integer.parseInt(str2, 2);
      arrayOfByte[5] = (byte)this.index;
      arrayOfByte[6] = (byte)Integer.parseInt(str1, 2);
      arrayOfByte[7] = (byte)this.hourOn;
      arrayOfByte[8] = (byte)this.minuteOn;
      arrayOfByte[9] = (byte)this.hourOff;
      arrayOfByte[10] = (byte)this.minuteOff;
      arrayOfByte[11] = (byte)Integer.parseInt(this.repeat, 2);
      arrayOfByte[12] = (byte)this.customGrade;
      arrayOfByte[13] = (byte)this.grade;
      BluetoothManager.getInstance().writeData(arrayOfByte);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Data\DeviceTimeModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */