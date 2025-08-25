package com.IAA360.ChengHao.Device.Data;

import android.content.Context;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.Other.HexConver;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SIMDataModel {
  public static void initSIMData(AliDeviceDataModel paramAliDeviceDataModel) {
    byte b2;
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    deviceInfoModel.blueVersion = 0.0D;
    deviceInfoModel.hidVersion = false;
    deviceInfoModel.gradeModelList.clear();
    deviceInfoModel.aromaModelList.clear();
    deviceInfoModel.lampModel = new LampModel();
    deviceInfoModel.controlModel = new TotalControlModel();
    deviceInfoModel.deviceName = paramAliDeviceDataModel.deviceName;
    deviceInfoModel.deviceType = paramAliDeviceDataModel.deviceType;
    deviceInfoModel.deviceLabel = paramAliDeviceDataModel.deivceLabel;
    if (paramAliDeviceDataModel.version != null)
      for (String str : paramAliDeviceDataModel.version.keySet()) {
        if (str.equals("PcbVersion")) {
          deviceInfoModel.PCBVersion = paramAliDeviceDataModel.version.getString("PcbVersion");
          continue;
        } 
        if (str.equals("EquipmentVersion"))
          deviceInfoModel.equipmentVersion = paramAliDeviceDataModel.version.getString("EquipmentVersion"); 
      }  
    if (paramAliDeviceDataModel.funChoose != null)
      for (String str : paramAliDeviceDataModel.funChoose.keySet()) {
        if (str.equals("OilEn")) {
          boolean bool;
          if (paramAliDeviceDataModel.funChoose.getIntValue("OilEn") == 1) {
            bool = true;
          } else {
            bool = false;
          } 
          deviceInfoModel.oil = bool;
          continue;
        } 
        if (str.equals("CustomEn")) {
          boolean bool;
          if (paramAliDeviceDataModel.funChoose.getIntValue("CustomEn") == 1) {
            bool = true;
          } else {
            bool = false;
          } 
          deviceInfoModel.custom = bool;
          continue;
        } 
        if (str.equals("BitsEn1")) {
          boolean bool;
          str = HexConver.intToBinary(paramAliDeviceDataModel.funChoose.getIntValue("BitsEn1"), 4);
          if (str.charAt(3) == '1') {
            bool = true;
          } else {
            bool = false;
          } 
          deviceInfoModel.fan = bool;
          if (str.startsWith("10")) {
            deviceInfoModel.oilUI = "010";
            continue;
          } 
          if (str.startsWith("11")) {
            deviceInfoModel.oilUI = "100";
            continue;
          } 
          deviceInfoModel.oilUI = "000";
          continue;
        } 
        if (str.equals("BitsEn2")) {
          boolean bool;
          str = HexConver.intToBinary(paramAliDeviceDataModel.funChoose.getIntValue("BitsEn2"), 3);
          LampModel lampModel = deviceInfoModel.lampModel;
          if (str.charAt(2) == '1') {
            bool = true;
          } else {
            bool = false;
          } 
          lampModel.show = bool;
          TotalControlModel totalControlModel = deviceInfoModel.controlModel;
          if (str.charAt(0) == '1') {
            bool = true;
          } else {
            bool = false;
          } 
          totalControlModel.show = bool;
          deviceInfoModel.controlModel.onOff = paramAliDeviceDataModel.powerSwitch;
          continue;
        } 
        if (str.equals("LightUI"))
          deviceInfoModel.lampModel.ui = paramAliDeviceDataModel.funChoose.getIntValue("LightUI"); 
      }  
    if (paramAliDeviceDataModel.limit != null) {
      Iterator<String> iterator = paramAliDeviceDataModel.limit.keySet().iterator();
      int i = 0;
      while (true) {
        b2 = i;
        if (iterator.hasNext()) {
          String str = iterator.next();
          if (str.equals("PauseMin")) {
            deviceInfoModel.customOffMin = paramAliDeviceDataModel.limit.getIntValue("PauseMin");
            continue;
          } 
          if (str.equals("PauseMax")) {
            deviceInfoModel.customOffMax = paramAliDeviceDataModel.limit.getIntValue("PauseMax");
            continue;
          } 
          if (str.equals("AromaMax")) {
            i = paramAliDeviceDataModel.limit.getIntValue("AromaMax");
            continue;
          } 
          if (str.equals("WorkingMin")) {
            deviceInfoModel.customOnMin = paramAliDeviceDataModel.limit.getIntValue("WorkingMin");
            continue;
          } 
          if (str.equals("WorkingMax")) {
            deviceInfoModel.customOnMax = paramAliDeviceDataModel.limit.getIntValue("WorkingMax");
            continue;
          } 
          if (str.equals("GradeMax"))
            deviceInfoModel.maxGrade = paramAliDeviceDataModel.limit.getIntValue("GradeMax"); 
          continue;
        } 
        break;
      } 
    } else {
      b2 = 0;
    } 
    if (paramAliDeviceDataModel.gradeParameter != null) {
      int i = paramAliDeviceDataModel.gradeParameter.keySet().size() / 2;
      for (byte b = 1; b <= i; b++) {
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append("G");
        stringBuilder1.append(b);
        stringBuilder1.append("Working");
        String str1 = stringBuilder1.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("G");
        stringBuilder2.append(b);
        stringBuilder2.append("Pause");
        String str2 = stringBuilder2.toString();
        if (paramAliDeviceDataModel.gradeParameter.containsKey(str1) && paramAliDeviceDataModel.gradeParameter.containsKey(str2)) {
          GradeModel gradeModel = new GradeModel();
          gradeModel.work = paramAliDeviceDataModel.gradeParameter.getIntValue(str1);
          gradeModel.pause = paramAliDeviceDataModel.gradeParameter.getIntValue(str2);
          deviceInfoModel.gradeModelList.add(gradeModel);
        } 
      } 
    } 
    for (byte b1 = 1; b1 <= b2; b1++) {
      int i = b1 - 1;
      AromaModel aromaModel = deviceInfoModel.getAromaModel(i);
      if (paramAliDeviceDataModel.aromaType.size() >= b1) {
        aromaModel.allTimeList.addAll(DeviceTimeModel.deviceWorkTime(paramAliDeviceDataModel.aromaType.get(i)));
        for (DeviceTimeModel deviceTimeModel : aromaModel.allTimeList) {
          deviceTimeModel.aroma = b1;
          if (deviceTimeModel.show)
            aromaModel.showTimeList.add(deviceTimeModel); 
        } 
      } 
      if (paramAliDeviceDataModel.aromaTypeName != null) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Aroma");
        stringBuilder.append(b1);
        String str = stringBuilder.toString();
        if (paramAliDeviceDataModel.aromaTypeName.containsKey(str))
          aromaModel.name = paramAliDeviceDataModel.aromaTypeName.getString(str); 
      } 
      if (paramAliDeviceDataModel.aromaSwitch != null) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Aro");
        stringBuilder.append(b1);
        stringBuilder.append("OnOff");
        String str = stringBuilder.toString();
        if (paramAliDeviceDataModel.aromaSwitch.containsKey(str)) {
          boolean bool;
          str = HexConver.intToBinary(paramAliDeviceDataModel.aromaSwitch.getIntValue(str), 2);
          if (str.charAt(1) == '1') {
            bool = true;
          } else {
            bool = false;
          } 
          aromaModel.totalFog = bool;
          if (str.charAt(0) == '1') {
            bool = true;
          } else {
            bool = false;
          } 
          aromaModel.totalFan = bool;
        } 
      } 
      if (paramAliDeviceDataModel.oilRemain != null) {
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append("Oil");
        stringBuilder1.append(b1);
        stringBuilder1.append("Tatol");
        String str1 = stringBuilder1.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Oil");
        stringBuilder2.append(b1);
        stringBuilder2.append("Remain");
        String str2 = stringBuilder2.toString();
        if (paramAliDeviceDataModel.oilRemain.containsKey(str1))
          aromaModel.total = paramAliDeviceDataModel.oilRemain.getIntValue(str1); 
        if (paramAliDeviceDataModel.oilRemain.containsKey(str2))
          aromaModel.remainder = paramAliDeviceDataModel.oilRemain.getIntValue(str2); 
      } 
      if (paramAliDeviceDataModel.atomizationCount != null) {
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append("Oil");
        stringBuilder1.append(b1);
        stringBuilder1.append("Duration");
        String str1 = stringBuilder1.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Oil");
        stringBuilder2.append(b1);
        stringBuilder2.append("Consumption");
        String str2 = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Oil");
        stringBuilder3.append(b1);
        stringBuilder3.append("LastRemain");
        String str3 = stringBuilder3.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("Oil");
        stringBuilder4.append(b1);
        stringBuilder4.append("Saved");
        String str4 = stringBuilder4.toString();
        if (paramAliDeviceDataModel.atomizationCount.containsKey(str1))
          aromaModel.day = paramAliDeviceDataModel.atomizationCount.getIntValue(str1); 
        if (paramAliDeviceDataModel.atomizationCount.containsKey(str2))
          aromaModel.fogAmount = paramAliDeviceDataModel.atomizationCount.getFloat(str2).floatValue(); 
        if (paramAliDeviceDataModel.atomizationCount.containsKey(str3))
          aromaModel.oldOilAmount = paramAliDeviceDataModel.atomizationCount.getIntValue(str3); 
        if (paramAliDeviceDataModel.atomizationCount.containsKey(str4)) {
          boolean bool;
          if (paramAliDeviceDataModel.atomizationCount.getIntValue(str4) == 1) {
            bool = true;
          } else {
            bool = false;
          } 
          aromaModel.save = bool;
        } 
        CalculateModel.dayCalculate(i);
      } 
    } 
  }
  
  public static void writeSIMData(String paramString) {
    String[] arrayOfString = paramString.split("~");
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    JSONObject jSONObject = new JSONObject();
    int i = arrayOfString.length;
    for (byte b = 0; b < i; b++) {
      String str = arrayOfString[b];
      StringBuilder stringBuilder = new StringBuilder();
      if (str.equals("A")) {
        TotalControlModel totalControlModel = deviceInfoModel.controlModel;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(totalControlModel.lamp);
        stringBuffer.append(totalControlModel.demo);
        stringBuffer.append(totalControlModel.fan);
        stringBuilder.append(totalControlModel.onOff);
        stringBuilder.append(HexConver.binaryToHexadecimal(stringBuffer.toString(), 1));
      } else if (str.equals("B")) {
        stringBuilder.append(deviceInfoModel.deviceType);
        stringBuilder.append("~");
        stringBuilder.append(deviceInfoModel.appendName);
        stringBuilder.append(deviceInfoModel.deviceName);
        stringBuilder.append("~");
        stringBuilder.append(deviceInfoModel.deviceLabel);
      } else if (str.equals("E")) {
        stringBuilder.append(HexConver.intToHexadecimal(deviceInfoModel.lampModel.ui, 2));
        stringBuilder.append("00");
        stringBuilder.append(HexConver.intToHexadecimal(deviceInfoModel.lampModel.state, 0));
      } else if (str.equals("J")) {
        for (AromaModel aromaModel : deviceInfoModel.aromaModelList) {
          stringBuilder.append(HexConver.intToHexadecimal(aromaModel.total, 4));
          stringBuilder.append(HexConver.intToHexadecimal(aromaModel.remainder, 4));
        } 
      } else if (str.equals("L")) {
        for (AromaModel aromaModel : deviceInfoModel.aromaModelList) {
          StringBuilder stringBuilder1 = new StringBuilder();
          boolean bool = aromaModel.totalFan;
          String str1 = "1";
          if (bool) {
            paramString = "1";
          } else {
            paramString = "0";
          } 
          stringBuilder1.append(paramString);
          if (aromaModel.totalFog) {
            paramString = str1;
          } else {
            paramString = "0";
          } 
          stringBuilder1.append(paramString);
          stringBuilder.append(HexConver.binaryToHexadecimal(stringBuilder1.toString(), 1));
        } 
      } else if (str.equals("N") || str.equals("O") || str.equals("P") || str.equals("Q")) {
        for (byte b1 = 0; b1 < WifiDataModel.aromaKey.length; b1++) {
          if (WifiDataModel.aromaKey[b1].equals(str)) {
            for (DeviceTimeModel deviceTimeModel : ((AromaModel)deviceInfoModel.aromaModelList.get(b1)).allTimeList) {
              stringBuilder.append(deviceTimeModel.show);
              stringBuilder.append(deviceTimeModel.timeOnOff);
              stringBuilder.append(HexConver.intToHexadecimal(deviceTimeModel.hourOn * 60 + deviceTimeModel.minuteOn, 4));
              stringBuilder.append(HexConver.intToHexadecimal(deviceTimeModel.hourOff * 60 + deviceTimeModel.minuteOff, 4));
              stringBuilder.append(HexConver.binaryToHexadecimal(deviceTimeModel.repeat, 2));
              stringBuilder.append(deviceTimeModel.fan);
              stringBuilder.append(deviceTimeModel.customGrade);
              stringBuilder.append(HexConver.intToHexadecimal(deviceTimeModel.grade, 2));
              stringBuilder.append(HexConver.intToHexadecimal(deviceTimeModel.customWork, 4));
              stringBuilder.append(HexConver.intToHexadecimal(deviceTimeModel.customStop, 4));
            } 
            break;
          } 
        } 
      } else if (str.equals("S")) {
        for (AromaModel aromaModel : deviceInfoModel.aromaModelList) {
          if (aromaModel.index > 1)
            stringBuilder.append("~"); 
          stringBuilder.append(aromaModel.name);
        } 
      } else if (str.equals("U")) {
        paramString = (new SimpleDateFormat("yyyyMMddHHmmss")).format(new Date(System.currentTimeMillis()));
        stringBuilder.append(HexConver.intToHexadecimal(Calendar.getInstance().get(7) - 1, 1));
        stringBuilder.append(HexConver.intToHexadecimal(Integer.parseInt(paramString.substring(0, 4)), 3));
        stringBuilder.append(HexConver.intToHexadecimal(Integer.parseInt(paramString.substring(4, 6)), 1));
        stringBuilder.append(HexConver.intToHexadecimal(Integer.parseInt(paramString.substring(6, 8)), 2));
        stringBuilder.append(HexConver.intToHexadecimal(Integer.parseInt(paramString.substring(8, 10)), 2));
        stringBuilder.append(HexConver.intToHexadecimal(Integer.parseInt(paramString.substring(10, 12)), 2));
        stringBuilder.append(HexConver.intToHexadecimal(Integer.parseInt(paramString.substring(12, 14)), 2));
      } else if (str.equals("a")) {
        for (AromaModel aromaModel : deviceInfoModel.aromaModelList) {
          stringBuilder.append(aromaModel.save);
          stringBuilder.append(HexConver.intToHexadecimal(Math.round(aromaModel.fogAmount * 100.0F), 4));
          stringBuilder.append(HexConver.intToHexadecimal(aromaModel.day, 4));
          stringBuilder.append("0000");
        } 
      } 
      if (stringBuilder.length() > 0)
        jSONObject.put(str, stringBuilder.toString()); 
    } 
    final AppCompatActivity activity = (Global.getInstance()).activities.get((Global.getInstance()).activities.size() - 1);
    if (deviceInfoModel.state) {
      Body body = new Body();
      body.add("sno", deviceInfoModel.iotId);
      body.add("attrs", jSONObject);
      (NetworkManager.getInstance()).requestApi.deviceControl((JSONObject)body, Body.headerObject()).enqueue(new Callback<BackDataModel>() {
            final AppCompatActivity val$activity;
            
            public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
            
            public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
              if (param1Response.body() != null) {
                String str;
                if (((BackDataModel)param1Response.body()).code == 200) {
                  str = activity.getString(2131624172);
                } else {
                  str = ((BackDataModel)param1Response.body()).message;
                } 
                if (!activity.getClass().toString().endsWith("AddSuccessActivity"))
                  Toast.makeText((Context)activity, str, 0).show(); 
              } 
            }
          });
    } else {
      Toast.makeText((Context)appCompatActivity, 2131624121, 0).show();
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Data\SIMDataModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */