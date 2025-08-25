package com.IAA360.ChengHao.WifiVersion.Model;

import android.content.Context;
import android.content.SharedPreferences;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import com.google.gson.Gson;
import java.util.regex.Pattern;

public class UserInfoModel {
  private static UserInfoModel instance;
  
  public String authorization;
  
  public String email = "";
  
  public String headPic = "";
  
  public String homeId;
  
  public String mobile = "";
  
  public String name;
  
  public String nickName = "";
  
  public int sysUserId;
  
  public String token;
  
  public static UserInfoModel getInstance() {
    // Byte code:
    //   0: getstatic com/IAA360/ChengHao/WifiVersion/Model/UserInfoModel.instance : Lcom/IAA360/ChengHao/WifiVersion/Model/UserInfoModel;
    //   3: ifnonnull -> 33
    //   6: ldc com/IAA360/ChengHao/WifiVersion/Model/UserInfoModel
    //   8: monitorenter
    //   9: new com/IAA360/ChengHao/WifiVersion/Model/UserInfoModel
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/IAA360/ChengHao/WifiVersion/Model/UserInfoModel.instance : Lcom/IAA360/ChengHao/WifiVersion/Model/UserInfoModel;
    //   21: ldc com/IAA360/ChengHao/WifiVersion/Model/UserInfoModel
    //   23: monitorexit
    //   24: goto -> 33
    //   27: astore_0
    //   28: ldc com/IAA360/ChengHao/WifiVersion/Model/UserInfoModel
    //   30: monitorexit
    //   31: aload_0
    //   32: athrow
    //   33: getstatic com/IAA360/ChengHao/WifiVersion/Model/UserInfoModel.instance : Lcom/IAA360/ChengHao/WifiVersion/Model/UserInfoModel;
    //   36: areturn
    // Exception table:
    //   from	to	target	type
    //   9	24	27	finally
    //   28	31	27	finally
  }
  
  public void initData(String paramString) {
    JSONObject jSONObject = JSONObject.parseObject(paramString);
    this.name = jSONObject.getString("username");
    if (jSONObject.containsKey("nickname")) {
      paramString = jSONObject.getString("nickname");
    } else {
      paramString = this.name;
    } 
    this.nickName = paramString;
    if (jSONObject.containsKey("mobile")) {
      paramString = jSONObject.getString("mobile");
      if (Pattern.compile("^[-\\+]?[\\d]*$").matcher(paramString).matches()) {
        this.mobile = paramString.substring((Global.getInstance()).areaCode.length());
        this.email = "";
      } else {
        this.email = paramString;
        this.mobile = "";
      } 
    } 
    if (jSONObject.containsKey("email"))
      this.email = jSONObject.getString("email"); 
    if (jSONObject.containsKey("avatar")) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(NetworkManager.MAIN_HOST());
      stringBuilder.append("/");
      stringBuilder.append(jSONObject.getString("avatar"));
      this.headPic = stringBuilder.toString();
    } 
  }
  
  public void setAuthorization(Context paramContext, BackDataModel paramBackDataModel) {
    LoginModel loginModel = (LoginModel)(new Gson()).fromJson(paramBackDataModel.getJSONString(), LoginModel.class);
    this.sysUserId = loginModel.sysUserId;
    if (loginModel.jwtAuthenticationDto.containsKey("token"))
      this.authorization = loginModel.jwtAuthenticationDto.getString("token"); 
    SharedPreferences.Editor editor = paramContext.getSharedPreferences("UserData", 0).edit();
    editor.putString("authorization", this.authorization);
    editor.putInt("sysUserId", this.sysUserId);
    editor.apply();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Model\UserInfoModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */