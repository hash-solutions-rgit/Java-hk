package com.IAA360.ChengHao.WifiVersion.Networking;

import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Model.UserInfoModel;
import com.alibaba.fastjson.JSONObject;

public class Body extends JSONObject {
  private final JSONObject jsonObject;
  
  public Body() {
    JSONObject jSONObject = new JSONObject();
    this.jsonObject = jSONObject;
    put("appKey", "sdsddfasdfasdfsdfasfdsf");
    put("version", "1.0");
    put("data", jSONObject);
  }
  
  public static JSONObject headerLanguage() {
    JSONObject jSONObject = new JSONObject();
    jSONObject.put("lang", (Global.getInstance()).languageModel.fileName);
    return jSONObject;
  }
  
  public static JSONObject headerObject() {
    JSONObject jSONObject = new JSONObject();
    jSONObject.put("lang", (Global.getInstance()).languageModel.fileName);
    if (!(UserInfoModel.getInstance()).authorization.isEmpty())
      jSONObject.put("Authorization", (UserInfoModel.getInstance()).authorization); 
    return jSONObject;
  }
  
  public void add(String paramString, Object paramObject) {
    this.jsonObject.put(paramString, paramObject);
  }
  
  public void addAll(JSONObject paramJSONObject) {
    for (String str : paramJSONObject.keySet())
      this.jsonObject.put(str, paramJSONObject.get(str)); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Networking\Body.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */