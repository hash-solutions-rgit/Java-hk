package com.IAA360.ChengHao.WifiVersion.Model;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.gson.Gson;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GroupModel implements Serializable {
  public int deviceCnt;
  
  public String name = "";
  
  public String roomId = "";
  
  public static List<GroupModel> deviceGroup(JSONArray paramJSONArray) {
    ArrayList<GroupModel> arrayList = new ArrayList();
    for (JSONObject jSONObject : paramJSONArray) {
      Gson gson = new Gson();
      String str = gson.toJson(jSONObject);
      jSONObject = JSONObject.parseObject(str);
      GroupModel groupModel = (GroupModel)gson.fromJson(str, GroupModel.class);
      groupModel.deviceCnt = jSONObject.getIntValue("deviceCount");
      groupModel.roomId = String.valueOf(jSONObject.getIntValue("id"));
      arrayList.add(groupModel);
    } 
    return arrayList;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Model\GroupModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */