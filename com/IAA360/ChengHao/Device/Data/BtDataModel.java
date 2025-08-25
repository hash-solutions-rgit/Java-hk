package com.IAA360.ChengHao.Device.Data;

import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.Other.HexConver;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BtDataModel {
  public static void readBluetoothData(byte[] paramArrayOfbyte) {
    String str1;
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    BluetoothManager bluetoothManager = BluetoothManager.getInstance();
    String str2 = HexConver.bytesToString(paramArrayOfbyte);
    int i = 0;
    byte b = paramArrayOfbyte[0];
    int j = 2;
    if (b != -127) {
      if (b != -115) {
        if (b != -120) {
          String str = "";
          if (b != -119) {
            String[] arrayOfString;
            TotalControlModel totalControlModel;
            AromaModel aromaModel1;
            GradeModel gradeModel;
            boolean bool;
            byte[] arrayOfByte;
            StringBuilder stringBuilder;
            switch (b) {
              default:
                i = j;
                switch (b) {
                  default:
                    switch (b) {
                      default:
                        switch (b) {
                          default:
                            return;
                          case 82:
                            if ((Global.getInstance()).version == 2) {
                              arrayOfString = (new String(Arrays.copyOfRange(paramArrayOfbyte, 1, paramArrayOfbyte.length), StandardCharsets.UTF_8)).split(",");
                              if (arrayOfString.length == 3) {
                                deviceInfoModel.mac = arrayOfString[0];
                                deviceInfoModel.productKey = arrayOfString[1];
                                deviceInfoModel.productName = arrayOfString[2];
                              } else {
                                bluetoothManager.disconnect();
                              } 
                            } 
                          case 81:
                            deviceInfoModel.lampModel.state = arrayOfString[3];
                            if (deviceInfoModel.reply)
                              bluetoothManager.writeData(new byte[] { -47 }); 
                          case 80:
                            break;
                        } 
                        i = 0;
                        for (j = 2; j < str2.length(); j = k) {
                          int k = j + 14;
                          str = str2.substring(j, k);
                          j = Integer.parseInt(str.substring(2, 6), 16);
                          aromaModel1 = deviceInfoModel.getAromaModel(i);
                          aromaModel1.save = str.startsWith("01");
                          aromaModel1.fogAmount = j / 100.0F;
                          aromaModel1.day = Integer.parseInt(str.substring(6, 10), 16);
                          aromaModel1.oldOilAmount = Integer.parseInt(str.substring(10, 14), 16);
                          CalculateModel.dayCalculate(i);
                          i++;
                        } 
                        if (deviceInfoModel.reply)
                          bluetoothManager.writeData(new byte[] { -48 }); 
                      case 78:
                        if (deviceInfoModel.reply)
                          bluetoothManager.writeData(new byte[] { -50 }); 
                      case 77:
                        str = HexConver.hexadecimalToBinary(str2.substring(2, 4), 8);
                        totalControlModel = deviceInfoModel.controlModel;
                        if (str.charAt(7) == '1') {
                          bool = true;
                        } else {
                          bool = false;
                        } 
                        totalControlModel.onOff = bool;
                        if (str.charAt(6) == '1') {
                          bool = true;
                        } else {
                          bool = false;
                        } 
                        totalControlModel.fan = bool;
                        if (str.charAt(5) == '1') {
                          bool = true;
                        } else {
                          bool = false;
                        } 
                        totalControlModel.demo = bool;
                        if (str.charAt(3) == '1') {
                          bool = true;
                        } else {
                          bool = false;
                        } 
                        totalControlModel.lamp = bool;
                        if (deviceInfoModel.reply)
                          bluetoothManager.writeData(new byte[] { -51 }); 
                      case 76:
                        if (deviceInfoModel.reply)
                          bluetoothManager.writeData(new byte[] { -52 }); 
                      case 75:
                        deviceInfoModel.batteryAmount = totalControlModel[1];
                        i = 0;
                        j = 4;
                        while (j < str2.length()) {
                          int k = j + 8;
                          str = str2.substring(j, k);
                          aromaModel1 = deviceInfoModel.getAromaModel(i);
                          aromaModel1.total = Integer.parseInt(str.substring(0, 4), 16);
                          aromaModel1.remainder = Integer.parseInt(str.substring(4, 8), 16);
                          j = k;
                          i++;
                        } 
                        if (deviceInfoModel.reply)
                          bluetoothManager.writeData(new byte[] { -53 }); 
                      case 74:
                        break;
                    } 
                    break;
                  case 72:
                    arrayOfByte = Arrays.copyOfRange((byte[])aromaModel1, 1, aromaModel1.length);
                    j = 0;
                    i = 0;
                    while (j < arrayOfByte.length) {
                      int k = j + 16;
                      str = new String(Arrays.copyOfRange(arrayOfByte, j, k), StandardCharsets.UTF_8);
                      AromaModel aromaModel = deviceInfoModel.getAromaModel(i);
                      j = 0;
                      while (true) {
                        str1 = str;
                        if (j < str.length()) {
                          char c = str.charAt(j);
                          if (c == '\000') {
                            str1 = str.replace(c, ' ').replace(" ", "");
                            break;
                          } 
                          j++;
                          continue;
                        } 
                        break;
                      } 
                      aromaModel.name = str1;
                      i++;
                      j = k;
                    } 
                    if (deviceInfoModel.reply)
                      bluetoothManager.writeData(new byte[] { -56 }); 
                  case 71:
                    while (i < arrayOfByte.length()) {
                      j = i + 8;
                      str = arrayOfByte.substring(i, j);
                      gradeModel = new GradeModel();
                      gradeModel.work = Integer.parseInt(str.substring(0, 4), 16);
                      gradeModel.pause = Integer.parseInt(str.substring(4), 16);
                      deviceInfoModel.gradeModelList.add(gradeModel);
                      i = j;
                    } 
                    if (deviceInfoModel.reply)
                      bluetoothManager.writeData(new byte[] { -57 }); 
                  case 70:
                    deviceInfoModel.maxGrade = gradeModel[1];
                    deviceInfoModel.customOnMin = Integer.parseInt(arrayOfByte.substring(4, 8), 16);
                    deviceInfoModel.customOnMax = Integer.parseInt(arrayOfByte.substring(8, 12), 16);
                    deviceInfoModel.customOffMin = Integer.parseInt(arrayOfByte.substring(12, 16), 16);
                    deviceInfoModel.customOffMax = Integer.parseInt(arrayOfByte.substring(16, 20), 16);
                    if (deviceInfoModel.reply)
                      bluetoothManager.writeData(new byte[] { -58 }); 
                  case 69:
                    deviceInfoModel.deviceType = new String(Arrays.copyOfRange((byte[])gradeModel, 1, gradeModel.length), StandardCharsets.UTF_8);
                    for (i = 0; i < 4; i++) {
                      (new String[4])[0] = "A310";
                      (new String[4])[1] = "NAS500";
                      (new String[4])[2] = "NAS052";
                      (new String[4])[3] = "BA106";
                      str1 = (new String[4])[i];
                      if (deviceInfoModel.deviceType.equals(str1)) {
                        deviceInfoModel.controlModel.show = true;
                        break;
                      } 
                    } 
                    if (deviceInfoModel.reply)
                      bluetoothManager.writeData(new byte[] { -59 }); 
                  case 68:
                    deviceInfoModel.PCBVersion = new String(Arrays.copyOfRange((byte[])str1, 1, 17), StandardCharsets.UTF_8);
                    deviceInfoModel.equipmentVersion = new String(Arrays.copyOfRange((byte[])str1, 17, str1.length), StandardCharsets.UTF_8);
                    if (deviceInfoModel.reply)
                      bluetoothManager.writeData(new byte[] { -60 }); 
                  case 67:
                    deviceInfoModel.deviceLabel = new String(Arrays.copyOfRange((byte[])str1, 1, str1.length), StandardCharsets.UTF_8);
                    if (deviceInfoModel.reply)
                      bluetoothManager.writeData(new byte[] { -61 }); 
                  case 66:
                    deviceInfoModel.setDeviceName(new String(Arrays.copyOfRange((byte[])str1, 1, str1.length), StandardCharsets.UTF_8));
                    if (deviceInfoModel.reply)
                      bluetoothManager.writeData(new byte[] { -62 }); 
                  case 65:
                    break;
                } 
                if (deviceInfoModel.reply)
                  bluetoothManager.writeData(new byte[] { -63 }); 
              case -122:
                deviceInfoModel.PCBVersion = new String(Arrays.copyOfRange((byte[])str1, 1, str1.length), StandardCharsets.UTF_8);
                bluetoothManager.writeData(new byte[] { -120 });
              case -123:
                str = HexConver.hexadecimalToBinary(arrayOfByte.substring(2, 4), 8);
                if (str.charAt(0) == '1') {
                  deviceInfoModel.deviceLabel = new String(Arrays.copyOfRange((byte[])str1, 2, str1.length), StandardCharsets.UTF_8);
                } else {
                  stringBuilder = new StringBuilder();
                  stringBuilder.append(deviceInfoModel.deviceLabel);
                  stringBuilder.append(new String(Arrays.copyOfRange((byte[])str1, 2, str1.length), StandardCharsets.UTF_8));
                  deviceInfoModel.deviceLabel = stringBuilder.toString();
                } 
                if (Integer.parseInt(str.substring(1, 8), 2) <= 16)
                  bluetoothManager.writeData(new byte[] { -125, 2 }); 
              case -124:
                deviceInfoModel.customOnMin = Integer.parseInt(stringBuilder.substring(2, 6), 16);
                deviceInfoModel.customOnMax = Integer.parseInt(stringBuilder.substring(6, 10), 16);
                deviceInfoModel.customOffMin = Integer.parseInt(stringBuilder.substring(10, 14), 16);
                deviceInfoModel.customOffMax = Integer.parseInt(stringBuilder.substring(14, 18), 16);
              case -125:
                break;
            } 
            DeviceTimeModel deviceTimeModel1 = new DeviceTimeModel((byte[])str1);
            AromaModel aromaModel2 = deviceInfoModel.getAromaModel(deviceTimeModel1.aroma - 1);
            if (aromaModel2.allTimeList.size() < deviceTimeModel1.index) {
              aromaModel2.allTimeList.add(deviceTimeModel1);
              if (deviceTimeModel1.show)
                aromaModel2.showTimeList.add(deviceTimeModel1); 
            } else {
              aromaModel2.showTimeList.clear();
              aromaModel2.allTimeList.set(deviceTimeModel1.index - 1, deviceTimeModel1);
              for (DeviceTimeModel deviceTimeModel : aromaModel2.allTimeList) {
                if (deviceTimeModel.show)
                  aromaModel2.showTimeList.add(deviceTimeModel); 
              } 
            } 
            if (aromaModel2.showTimeList.size() > 0 && deviceInfoModel.oilUI.equals("010"))
              CalculateModel.dayCalculate(deviceTimeModel1.aroma - 1); 
            if (str1[0] == 'J' && deviceInfoModel.reply)
              bluetoothManager.writeData(new byte[] { -54, (byte)deviceTimeModel1.aroma, (byte)deviceTimeModel1.index }); 
          } 
          if (str1.length == 2) {
            String str3 = str1[1];
            str1 = str;
            if (str3 > '\001') {
              str1 = str;
              if (str3 <= '\b') {
                (new String[8])[0] = "A1";
                (new String[8])[1] = "A501";
                (new String[8])[2] = "SA100";
                (new String[8])[3] = "SA250";
                (new String[8])[4] = "SA600";
                (new String[8])[5] = "AE103";
                (new String[8])[6] = "AE105";
                (new String[8])[7] = "AE106";
                str1 = (new String[8])[str3 - 1];
              } 
            } 
            deviceInfoModel.deviceType = str1;
          } else {
            deviceInfoModel.deviceType = new String(Arrays.copyOfRange((byte[])str1, 1, str1.length), StandardCharsets.UTF_8);
          } 
          while (i < 3) {
            (new String[3])[0] = "A306S";
            (new String[3])[1] = "A306M";
            (new String[3])[2] = "A306L";
            str1 = (new String[3])[i];
            if (deviceInfoModel.deviceType.equals(str1)) {
              deviceInfoModel.oilUI = "011";
              break;
            } 
            i++;
          } 
        } 
        deviceInfoModel.equipmentVersion = new String(Arrays.copyOfRange((byte[])str1, 1, str1.length), StandardCharsets.UTF_8);
        if (deviceInfoModel.custom)
          BluetoothManager.getInstance().writeData(new byte[] { -124 }); 
      } 
      deviceInfoModel.batteryAmount = str1[3];
      (deviceInfoModel.getAromaModel(0)).remainder = Integer.parseInt(deviceTimeModel.substring(2, 6), 16);
    } 
    deviceInfoModel.setDeviceName(new String(Arrays.copyOfRange((byte[])str1, 2, str1.length), StandardCharsets.UTF_8));
    bluetoothManager.writeData(new byte[] { -123 });
  }
  
  public static List<byte[]> writeDeviceLabel() {
    String str;
    ArrayList<byte[]> arrayList = new ArrayList();
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    byte[] arrayOfByte = deviceInfoModel.deviceLabel.getBytes(StandardCharsets.UTF_8);
    if (deviceInfoModel.blueVersion == 2.0D) {
      if (arrayOfByte.length > 0) {
        int i;
        for (i = 0; i < arrayOfByte.length / 16; i++) {
          byte[] arrayOfByte1 = new byte[18];
          if (i == 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("1");
            stringBuilder.append(HexConver.intToBinary(arrayOfByte.length, 7));
            str = stringBuilder.toString();
          } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("0");
            stringBuilder.append(HexConver.intToBinary(arrayOfByte.length - i * 16, 7));
            str = stringBuilder.toString();
          } 
          arrayOfByte1[0] = 5;
          arrayOfByte1[1] = (byte)Integer.parseInt(str, 2);
          System.arraycopy(arrayOfByte, i * 16, arrayOfByte1, 2, 16);
          arrayList.add(arrayOfByte1);
        } 
        i = arrayOfByte.length % 16;
        if (i > 0) {
          byte[] arrayOfByte1 = new byte[arrayOfByte.length % 16 + 2];
          if (arrayOfByte.length > 16) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("0");
            stringBuilder.append(HexConver.intToBinary(arrayOfByte.length % 16, 7));
            str = stringBuilder.toString();
          } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("1");
            stringBuilder.append(HexConver.intToBinary(arrayOfByte.length, 7));
            str = stringBuilder.toString();
          } 
          arrayOfByte1[0] = 5;
          arrayOfByte1[1] = (byte)Integer.parseInt(str, 2);
          System.arraycopy(arrayOfByte, arrayOfByte.length - i, arrayOfByte1, 2, i);
          arrayList.add(arrayOfByte1);
        } 
      } else {
        arrayList.add(new byte[] { 5, Byte.MIN_VALUE });
      } 
    } else if (((DeviceInfoModel)str).blueVersion == 3.0D) {
      byte[] arrayOfByte1 = new byte[arrayOfByte.length + 1];
      arrayOfByte1[0] = 35;
      System.arraycopy(arrayOfByte, 0, arrayOfByte1, 1, arrayOfByte.length);
      arrayList.add(arrayOfByte1);
    } 
    return (List<byte[]>)arrayList;
  }
  
  public static byte[] writeDeviceName() {
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(deviceInfoModel.appendName);
    stringBuilder.append(deviceInfoModel.deviceName);
    byte[] arrayOfByte = stringBuilder.toString().getBytes(StandardCharsets.UTF_8);
    if (deviceInfoModel.blueVersion == 2.0D) {
      byte[] arrayOfByte1 = new byte[arrayOfByte.length + 2];
      arrayOfByte1[0] = 1;
      arrayOfByte1[1] = (byte)(arrayOfByte.length - deviceInfoModel.appendName.length());
      System.arraycopy(arrayOfByte, 0, arrayOfByte1, 2, arrayOfByte.length);
      return arrayOfByte1;
    } 
    if (deviceInfoModel.blueVersion == 3.0D) {
      byte[] arrayOfByte1 = new byte[arrayOfByte.length + 1];
      arrayOfByte1[0] = 34;
      System.arraycopy(arrayOfByte, 0, arrayOfByte1, 1, arrayOfByte.length);
      return arrayOfByte1;
    } 
    return null;
  }
  
  public static byte[] writeOilAmount() {
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    if ((DeviceInfoModel.getInstance()).blueVersion == 2.0D) {
      AromaModel aromaModel = deviceInfoModel.aromaModelList.get(0);
      return new byte[] { 13, (byte)(aromaModel.remainder / 256), (byte)(aromaModel.remainder % 256), (byte)deviceInfoModel.batteryAmount };
    } 
    if ((DeviceInfoModel.getInstance()).blueVersion == 3.0D) {
      byte[] arrayOfByte = new byte[deviceInfoModel.aromaModelList.size() * 4 + 2];
      arrayOfByte[0] = 43;
      arrayOfByte[1] = (byte)deviceInfoModel.batteryAmount;
      for (byte b = 0; b < deviceInfoModel.aromaModelList.size(); b++) {
        AromaModel aromaModel = deviceInfoModel.getAromaModel(b);
        System.arraycopy(new byte[] { (byte)(aromaModel.total / 256), (byte)(aromaModel.total % 256), (byte)(aromaModel.remainder / 256), (byte)(aromaModel.remainder % 256) }, 0, arrayOfByte, b * 4 + 2, 4);
      } 
      return arrayOfByte;
    } 
    return null;
  }
  
  public static List<byte[]> writeOilCalculate() {
    ArrayList<byte[]> arrayList = new ArrayList();
    arrayList.add(writeOilAmount());
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    byte[] arrayOfByte = new byte[deviceInfoModel.aromaModelList.size() * 7 + 1];
    arrayOfByte[0] = 48;
    for (byte b = 0; b < deviceInfoModel.aromaModelList.size(); b++) {
      AromaModel aromaModel = deviceInfoModel.aromaModelList.get(b);
      String str1 = HexConver.intToHexadecimal(Math.round(aromaModel.fogAmount * 100.0F), 4);
      String str2 = HexConver.intToHexadecimal(aromaModel.day, 4);
      int i = b * 7;
      arrayOfByte[i + 2] = (byte)Integer.parseInt(str1.substring(0, 2), 16);
      arrayOfByte[i + 3] = (byte)Integer.parseInt(str1.substring(2), 16);
      arrayOfByte[i + 4] = (byte)Integer.parseInt(str2.substring(0, 2), 16);
      arrayOfByte[i + 5] = (byte)Integer.parseInt(str2.substring(2), 16);
    } 
    arrayList.add(arrayOfByte);
    return (List<byte[]>)arrayList;
  }
  
  public static byte[] writeOilName() {
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    byte[] arrayOfByte = new byte[deviceInfoModel.aromaModelList.size() * 16 + 1];
    arrayOfByte[0] = 40;
    for (byte b = 0; b < deviceInfoModel.aromaModelList.size(); b++) {
      byte[] arrayOfByte1 = (deviceInfoModel.getAromaModel(b)).name.getBytes(StandardCharsets.UTF_8);
      System.arraycopy(arrayOfByte1, 0, arrayOfByte, b * 16 + 1, arrayOfByte1.length);
    } 
    return arrayOfByte;
  }
  
  public static void writeWiFiInfo(String paramString) {
    byte[] arrayOfByte2 = paramString.getBytes(StandardCharsets.UTF_8);
    byte[] arrayOfByte1 = new byte[arrayOfByte2.length + 1];
    arrayOfByte1[0] = 50;
    System.arraycopy(arrayOfByte2, 0, arrayOfByte1, 1, arrayOfByte2.length);
    BluetoothManager.getInstance().writeData(arrayOfByte1);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Data\BtDataModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */