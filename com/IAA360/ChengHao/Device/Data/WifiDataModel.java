package com.IAA360.ChengHao.Device.Data;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.Other.HexConver;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Model.PropertiesModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WifiDataModel {
  public static String[] aromaKey = new String[] { "N", "O", "P", "Q" };
  
  public static void initializeWifiData(PropertiesModel paramPropertiesModel) {
    boolean bool;
    String str2;
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    deviceInfoModel.blueVersion = 0.0D;
    deviceInfoModel.hidVersion = false;
    deviceInfoModel.gradeModelList.clear();
    deviceInfoModel.aromaModelList.clear();
    deviceInfoModel.lampModel = new LampModel();
    deviceInfoModel.controlModel = new TotalControlModel();
    TotalControlModel totalControlModel1 = deviceInfoModel.controlModel;
    char c = paramPropertiesModel.A.value.charAt(0);
    if (c == '1') {
      bool = true;
    } else {
      bool = false;
    } 
    totalControlModel1.onOff = bool;
    if (paramPropertiesModel.A.value.length() > 1) {
      str2 = HexConver.hexadecimalToBinary(paramPropertiesModel.A.value.substring(1, 2), 3);
      TotalControlModel totalControlModel = deviceInfoModel.controlModel;
      if (str2.charAt(2) == '1') {
        bool = true;
      } else {
        bool = false;
      } 
      totalControlModel.fan = bool;
      totalControlModel = deviceInfoModel.controlModel;
      if (str2.charAt(1) == '1') {
        bool = true;
      } else {
        bool = false;
      } 
      totalControlModel.demo = bool;
      totalControlModel = deviceInfoModel.controlModel;
      if (str2.charAt(2) == '1') {
        bool = true;
      } else {
        bool = false;
      } 
      totalControlModel.lamp = bool;
    } 
    String[] arrayOfString2 = paramPropertiesModel.B.value.split("~");
    deviceInfoModel.deviceType = arrayOfString2[0];
    deviceInfoModel.setDeviceName(arrayOfString2[1]);
    if (arrayOfString2.length > 2) {
      str2 = arrayOfString2[2];
    } else {
      str2 = "";
    } 
    deviceInfoModel.deviceLabel = str2;
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("initializeWifiData: ");
    stringBuilder.append(paramPropertiesModel.C.value);
    Log.d("Scent", stringBuilder.toString());
    if (paramPropertiesModel.E.value.length() > 4)
      deviceInfoModel.lampModel.state = Integer.parseInt(paramPropertiesModel.E.value.substring(4), 16); 
    deviceInfoModel.maxGrade = Integer.parseInt(paramPropertiesModel.G.value.substring(0, 2), 16);
    deviceInfoModel.customOnMin = Integer.parseInt(paramPropertiesModel.G.value.substring(2, 6), 16);
    deviceInfoModel.customOnMax = Integer.parseInt(paramPropertiesModel.G.value.substring(6, 10), 16);
    deviceInfoModel.customOffMin = Integer.parseInt(paramPropertiesModel.G.value.substring(10, 14), 16);
    deviceInfoModel.customOffMax = Integer.parseInt(paramPropertiesModel.G.value.substring(14, 18), 16);
    int i = Integer.parseInt(paramPropertiesModel.G.value.substring(18, 19), 16);
    if (i > 1) {
      bool = true;
    } else {
      bool = false;
    } 
    deviceInfoModel.manyAroma = bool;
    String[] arrayOfString1 = paramPropertiesModel.H.value.split("~");
    deviceInfoModel.PCBVersion = arrayOfString1[0];
    deviceInfoModel.equipmentVersion = arrayOfString1[1];
    String str4 = HexConver.hexadecimalToBinary(paramPropertiesModel.I.value.substring(3, 4), 4);
    String str1 = HexConver.hexadecimalToBinary(paramPropertiesModel.I.value.substring(4, 5), 3);
    if (paramPropertiesModel.I.value.charAt(0) == '1') {
      bool = true;
    } else {
      bool = false;
    } 
    deviceInfoModel.oil = bool;
    if (paramPropertiesModel.I.value.charAt(1) == '1') {
      bool = true;
    } else {
      bool = false;
    } 
    deviceInfoModel.custom = bool;
    if (str4.charAt(3) == '1') {
      bool = true;
    } else {
      bool = false;
    } 
    deviceInfoModel.fan = bool;
    if (str4.startsWith("10")) {
      deviceInfoModel.oilUI = "010";
    } else if (str4.startsWith("11")) {
      deviceInfoModel.oilUI = "100";
    } else {
      deviceInfoModel.oilUI = "000";
    } 
    TotalControlModel totalControlModel2 = deviceInfoModel.controlModel;
    if (str1.charAt(0) == '1') {
      bool = true;
    } else {
      bool = false;
    } 
    totalControlModel2.show = bool;
    if (paramPropertiesModel.I.value.length() > 6) {
      LampModel lampModel = deviceInfoModel.lampModel;
      if (str1.charAt(2) == '1') {
        bool = true;
      } else {
        bool = false;
      } 
      lampModel.show = bool;
      deviceInfoModel.lampModel.ui = Integer.parseInt(paramPropertiesModel.I.value.substring(6, 8), 16);
    } 
    for (c = Character.MIN_VALUE; c < deviceInfoModel.maxGrade; c++) {
      str1 = paramPropertiesModel.K.value;
      int j = c * 8;
      String str = str1.substring(j, j + 8);
      GradeModel gradeModel = new GradeModel();
      gradeModel.work = Integer.parseInt(str.substring(0, 4), 16);
      gradeModel.pause = Integer.parseInt(str.substring(4), 16);
      deviceInfoModel.gradeModelList.add(gradeModel);
    } 
    String str5 = paramPropertiesModel.N.value;
    str1 = paramPropertiesModel.O.value;
    String str3 = paramPropertiesModel.P.value;
    String str6 = paramPropertiesModel.Q.value;
    String[] arrayOfString3 = paramPropertiesModel.S.value.split("~");
    c = Character.MIN_VALUE;
    while (c < i) {
      String str7 = paramPropertiesModel.J.value;
      int k = c * 8;
      String str8 = str7.substring(k, k + 8);
      AromaModel aromaModel = deviceInfoModel.getAromaModel(c);
      aromaModel.total = Integer.parseInt(str8.substring(0, 4), 16);
      aromaModel.remainder = Integer.parseInt(str8.substring(4), 16);
      str8 = paramPropertiesModel.L.value;
      int m = c + 1;
      str8 = HexConver.hexadecimalToBinary(str8.substring(c, m), 2);
      if (str8.charAt(1) == '1') {
        bool = true;
      } else {
        bool = false;
      } 
      aromaModel.totalFog = bool;
      if (str8.charAt(0) == '1') {
        bool = true;
      } else {
        bool = false;
      } 
      aromaModel.totalFan = bool;
      k = 0;
      while (k < 5) {
        (new String[4])[0] = str5;
        (new String[4])[1] = str1;
        (new String[4])[2] = str3;
        (new String[4])[3] = str6;
        str8 = (new String[4])[c];
        int n = k * 24;
        DeviceTimeModel deviceTimeModel = new DeviceTimeModel(str8.substring(n, n + 24));
        deviceTimeModel.aroma = m;
        deviceTimeModel.index = ++k;
        aromaModel.allTimeList.add(deviceTimeModel);
        if (deviceTimeModel.show)
          aromaModel.showTimeList.add(deviceTimeModel); 
      } 
      aromaModel.workTime = Integer.parseInt(paramPropertiesModel.R.value.substring(c, m), 16);
      aromaModel.name = arrayOfString3[c];
      if (paramPropertiesModel.a != null && paramPropertiesModel.a.value.length() == i * 13) {
        str8 = paramPropertiesModel.a.value;
        k = c * 13;
        str8 = str8.substring(k, k + 13);
        if (str8.charAt(0) == '1') {
          bool = true;
        } else {
          bool = false;
        } 
        aromaModel.save = bool;
        aromaModel.fogAmount = Integer.parseInt(str8.substring(1, 5), 16) / 100.0F;
        aromaModel.day = Integer.parseInt(str8.substring(5, 9), 16);
        aromaModel.oldOilAmount = Integer.parseInt(str8.substring(9, 13), 16);
        CalculateModel.dayCalculate(c);
      } 
      int j = m;
    } 
  }
  
  public static void writeWifiData(String paramString) {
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
        byte b1 = 0;
        while (true) {
          String[] arrayOfString1 = aromaKey;
          if (b1 < arrayOfString1.length) {
            if (arrayOfString1[b1].equals(str)) {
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
            b1++;
            continue;
          } 
          break;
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


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Data\WifiDataModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */