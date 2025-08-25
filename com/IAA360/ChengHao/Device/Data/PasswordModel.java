package com.IAA360.ChengHao.Device.Data;

import com.IAA360.ChengHao.Other.HexConver;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

public class PasswordModel {
  public int loginState;
  
  public PasswordModel(byte[] paramArrayOfbyte) {
    String str2 = new String(Arrays.copyOfRange(paramArrayOfbyte, 1, Math.min(12, paramArrayOfbyte.length)), StandardCharsets.UTF_8);
    String str1 = DeviceInfoModel.pairCode;
    boolean bool = false;
    List<String> list = Arrays.asList(new String[] { str1.substring(0, 2), "OK" });
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    deviceInfoModel.aromaModelList.clear();
    deviceInfoModel.gradeModelList.clear();
    deviceInfoModel.lampModel = new LampModel();
    deviceInfoModel.controlModel = new TotalControlModel();
    deviceInfoModel.iotId = "";
    deviceInfoModel.oilUI = "000";
    deviceInfoModel.reply = false;
    if (!str2.equals("ERROR")) {
      String str;
      if (str2.length() > 2) {
        deviceInfoModel.hidVersion = false;
        deviceInfoModel.blueVersion = Double.parseDouble(str2.substring(4, 7));
      } else {
        deviceInfoModel.hidVersion = true;
        deviceInfoModel.blueVersion = 2.0D;
      } 
      if (deviceInfoModel.blueVersion == 2.0D) {
        str = str2.substring(0, 2);
        deviceInfoModel.manyAroma = false;
        deviceInfoModel.fan = false;
        this.loginState = list.contains(str) ^ true;
      } else if (deviceInfoModel.blueVersion == 3.0D) {
        if (str.length > 8) {
          boolean bool1;
          str2 = str2.substring(7, 9);
          String str4 = HexConver.bytesToString((byte[])str);
          String str3 = HexConver.hexadecimalToBinary(str4.substring(26, 28), 8);
          if (str3.charAt(7) == '1') {
            bool1 = true;
          } else {
            bool1 = false;
          } 
          deviceInfoModel.oil = bool1;
          if (str3.charAt(6) == '1') {
            bool1 = true;
          } else {
            bool1 = false;
          } 
          deviceInfoModel.battery = bool1;
          if (str3.charAt(5) == '1') {
            bool1 = true;
          } else {
            bool1 = false;
          } 
          deviceInfoModel.custom = bool1;
          if (str3.charAt(4) == '1') {
            bool1 = true;
          } else {
            bool1 = false;
          } 
          deviceInfoModel.manyAroma = bool1;
          if (str3.charAt(3) == '1') {
            bool1 = true;
          } else {
            bool1 = false;
          } 
          deviceInfoModel.fan = bool1;
          if (str3.charAt(0) == '1') {
            bool1 = true;
          } else {
            bool1 = false;
          } 
          deviceInfoModel.roundBattery = bool1;
          if (str.length > 14) {
            str3 = HexConver.hexadecimalToBinary(str4.substring(28, 30), 8);
            deviceInfoModel.oilUI = str3.substring(5);
            LampModel lampModel = deviceInfoModel.lampModel;
            if (str3.charAt(3) == '1') {
              bool1 = true;
            } else {
              bool1 = false;
            } 
            lampModel.show = bool1;
            TotalControlModel totalControlModel = deviceInfoModel.controlModel;
            if (str3.charAt(1) == '1') {
              bool1 = true;
            } else {
              bool1 = false;
            } 
            totalControlModel.show = bool1;
            bool1 = bool;
            if (str3.charAt(0) == '1')
              bool1 = true; 
            deviceInfoModel.reply = bool1;
          } 
          if (str.length > 17)
            deviceInfoModel.lampModel.ui = str[17]; 
          this.loginState = list.contains(str2) ^ true;
        } else {
          this.loginState = 3;
        } 
      } 
    } else {
      this.loginState = 2;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Data\PasswordModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */