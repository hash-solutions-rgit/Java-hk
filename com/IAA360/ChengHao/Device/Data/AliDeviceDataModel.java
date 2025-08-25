package com.IAA360.ChengHao.Device.Data;

import com.alibaba.fastjson.JSONObject;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class AliDeviceDataModel {
  public JSONObject aromaSwitch;
  
  public List<JSONObject> aromaType = new ArrayList<JSONObject>();
  
  public JSONObject aromaTypeName;
  
  public JSONObject atomizationCount;
  
  public String deivceLabel = "";
  
  public String deviceName = "";
  
  public String deviceType = "";
  
  public JSONObject funChoose;
  
  public JSONObject gradeParameter;
  
  public String imgId;
  
  public JSONObject limit;
  
  public JSONObject oilRemain;
  
  public boolean powerSwitch;
  
  public int rssi;
  
  public JSONObject version;
  
  public static AliDeviceDataModel aliDeviceData(JSONObject paramJSONObject) {
    if (paramJSONObject.containsKey("aliDeviceData")) {
      Pattern pattern = Pattern.compile("[0-9]*");
      JSONObject jSONObject = paramJSONObject.getJSONObject("aliDeviceData");
      AliDeviceDataModel aliDeviceDataModel = (AliDeviceDataModel)(new Gson()).fromJson(jSONObject.toString(), AliDeviceDataModel.class);
      for (String str : jSONObject.keySet()) {
        if (str.startsWith("aromaType") && pattern.matcher(str.substring(str.length() - 1)).matches()) {
          int i = Integer.parseInt(str.substring(str.length() - 1));
          while (aliDeviceDataModel.aromaType.size() < i)
            aliDeviceDataModel.aromaType.add(new JSONObject()); 
          aliDeviceDataModel.aromaType.set(i - 1, jSONObject.getJSONObject(str));
        } 
      } 
      return aliDeviceDataModel;
    } 
    return null;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Data\AliDeviceDataModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */