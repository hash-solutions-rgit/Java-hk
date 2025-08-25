package com.IAA360.ChengHao.WifiVersion.Model;

import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;

public class GroupDeviceModel {
  public String deviceName = "";
  
  public String imageUrl = "";
  
  public String iotId;
  
  public String mac;
  
  public String product = "WIFI";
  
  public int rssi;
  
  public int status;
  
  public static List<GroupDeviceModel> groupDeviceList(JSONArray paramJSONArray) {
    ArrayList<GroupDeviceModel> arrayList = new ArrayList();
    for (GroupDeviceModel groupDeviceModel : paramJSONArray) {
      JSONObject jSONObject = JSONObject.parseObject((new Gson()).toJson(groupDeviceModel));
      groupDeviceModel = new GroupDeviceModel();
      groupDeviceModel.iotId = jSONObject.getString("sno");
      groupDeviceModel.mac = jSONObject.getString("mac");
      groupDeviceModel.status = jSONObject.getIntValue("onlineStatus");
      groupDeviceModel.product = jSONObject.getString("product");
      arrayList.add(groupDeviceModel);
    } 
    return arrayList;
  }
  
  public int getRssiImage() {
    int i = this.rssi;
    return (i <= 7 || (i >= 100 && i <= 122)) ? 2131165419 : (((i >= 8 && i <= 15) || (i >= 123 && i <= 145)) ? 2131165420 : (((i >= 16 && i <= 23) || (i >= 146 && i <= 168)) ? 2131165421 : 2131165422));
  }
  
  public void setDeviceName(String paramString) {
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
    //   28: putfield deviceName : Ljava/lang/String;
    //   31: return
  }
  
  public void setImageUrl(String paramString) {
    if (paramString != null && !paramString.isEmpty()) {
      String str = paramString;
      if (paramString.contains("."))
        str = paramString.substring(0, paramString.indexOf(".")); 
      if (!str.equals("0")) {
        int i = Integer.parseInt(str, 16);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(NetworkManager.MAIN_HOST());
        stringBuilder.append("/productImage/");
        stringBuilder.append(i);
        stringBuilder.append(".png");
        this.imageUrl = stringBuilder.toString();
      } 
    } else {
      this.imageUrl = "";
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Model\GroupDeviceModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */