package com.IAA360.ChengHao.WifiVersion.Model;

import com.alibaba.fastjson.JSONObject;
import com.google.gson.Gson;

public class BackDataModel<T> {
  public int code;
  
  public T data;
  
  public T display;
  
  public String message = "";
  
  public JSONObject getJSONData() {
    return JSONObject.parseObject((new Gson()).toJson(this.data));
  }
  
  public String getJSONString() {
    return (new Gson()).toJson(this.data);
  }
  
  public void setMsg(String paramString) {
    this.message = paramString;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Model\BackDataModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */