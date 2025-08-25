package com.IAA360.ChengHao.WifiVersion.Networking;

import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.alibaba.fastjson.JSONObject;
import java.util.Arrays;
import java.util.List;
import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public class NetworkManager {
  public static String americaHost = "https://wifi.myscentwifi.com";
  
  public static String asiaHost = "https://myscentwifi.iaa360.com";
  
  public static String europeHost = "https://cy.myscentwifi.com";
  
  private static NetworkManager instance;
  
  public RequestApi requestApi;
  
  public static String MAIN_HOST() {
    List<String> list3 = Arrays.asList(new String[] { 
          "KZ", "MY", "CX", "AU", "CC", "ID", "PH", "SG", "TH", "JP", 
          "KR", "VN", "CN", "TR", "IN", "PK", "AF", "LK", "MM", "IR", 
          "TL", "BN", "NR", "PG", "TO", "VU", "FJ", "PW", "WF", "CK", 
          "NU", "WS", "KI", "NC", "TV", "PF", "TK", "FM", "MH", "KP", 
          "HK", "MO", "KH", "LA", "BD", "TW", "MV", "LB", "JO", "SY", 
          "IQ", "KW", "SA", "YE", "OM", "PS", "AE", "IL", "BH", "QA", 
          "BT", "MN", "NP", "AZ", "GE", "NZ", "PN", "IO", "TJ", "TM", 
          "KG", "UZ", "SB" });
    List<String> list1 = Arrays.asList(new String[] { 
          "RU", "EG", "ZA", "GR", "NL", "BE", "FR", "ES", "HU", "IT", 
          "RO", "CH", "AT", "GB", "DK", "SE", "BV", "NO", "PL", "DE", 
          "PE", "SS", "MA", "EH", "DZ", "TN", "LY", "GM", "SN", "MR", 
          "ML", "GN", "CI", "BF", "NE", "TG", "BJ", "MU", "LR", "SL", 
          "GH", "NG", "TD", "CF", "CM", "CV", "ST", "GQ", "GA", "CG", 
          "CD", "AO", "GW", "AC", "SC", "SD", "RW", "ET", "SO", "DJ", 
          "KE", "TZ", "UG", "BI", "MZ", "ZM", "MG", "RE", "YT", "ZW", 
          "NA", "MW", "LS", "BW", "SZ", "KM", "SH", "ER", "FO", "GL", 
          "GI", "PT", "LU", "IE", "IS", "AL", "MT", "CY", "FI", "BG", 
          "LT", "LV", "EE", "MD", "AM", "BY", "AD", "MC", "SM", "VA", 
          "UA", "RS", "ME", "XK", "HR", "SI", "BA", "MK", "CZ", "SK", 
          "LI", "BQ", "SX", "SJ", "AX", "GG", "JE", "IM", "GS" });
    List<String> list2 = Arrays.asList(new String[] { 
          "CA", "US", "MX", "CU", "AR", "BR", "CL", "CO", "VE", "UM", 
          "AW", "FK", "BZ", "GT", "SV", "HN", "NI", "CR", "PA", "PM", 
          "HT", "MF", "GP", "BL", "BO", "GY", "EC", "GF", "PY", "MQ", 
          "SR", "UY", "CW", "NF", "HM", "AQ", "BS", "BB", "AI", "AG", 
          "VG", "VI", "KY", "BM", "GD", "TC", "MS", "MP", "GU", "AS", 
          "LC", "DM", "VC", "PR", "DO", "TT", "KN", "JM" });
    return list1.contains((Global.getInstance()).country) ? europeHost : (list2.contains((Global.getInstance()).country) ? americaHost : (list3.contains((Global.getInstance()).country) ? asiaHost : asiaHost));
  }
  
  public static NetworkManager getInstance() {
    // Byte code:
    //   0: getstatic com/IAA360/ChengHao/WifiVersion/Networking/NetworkManager.instance : Lcom/IAA360/ChengHao/WifiVersion/Networking/NetworkManager;
    //   3: ifnonnull -> 33
    //   6: ldc com/IAA360/ChengHao/WifiVersion/Networking/NetworkManager
    //   8: monitorenter
    //   9: new com/IAA360/ChengHao/WifiVersion/Networking/NetworkManager
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/IAA360/ChengHao/WifiVersion/Networking/NetworkManager.instance : Lcom/IAA360/ChengHao/WifiVersion/Networking/NetworkManager;
    //   21: ldc com/IAA360/ChengHao/WifiVersion/Networking/NetworkManager
    //   23: monitorexit
    //   24: goto -> 33
    //   27: astore_0
    //   28: ldc com/IAA360/ChengHao/WifiVersion/Networking/NetworkManager
    //   30: monitorexit
    //   31: aload_0
    //   32: athrow
    //   33: getstatic com/IAA360/ChengHao/WifiVersion/Networking/NetworkManager.instance : Lcom/IAA360/ChengHao/WifiVersion/Networking/NetworkManager;
    //   36: areturn
    // Exception table:
    //   from	to	target	type
    //   9	24	27	finally
    //   28	31	27	finally
  }
  
  public void initRequest() {
    this.requestApi = (RequestApi)(new Retrofit.Builder()).baseUrl(MAIN_HOST()).addConverterFactory((Converter.Factory)GsonConverterFactory.create()).build().create(RequestApi.class);
  }
  
  public static interface RequestApi {
    @POST("/device/device/newBindDevice")
    Call<BackDataModel> bindDevice(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/device/deviceGroup/addCGroup")
    Call<BackDataModel> createGroup(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/deleteUser")
    Call<BackDataModel> deleteUser(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/device/device/deletedDevice")
    Call<BackDataModel> deletedDevice(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/device/deviceGroup/deletedGroup")
    Call<BackDataModel> deletedGroup(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/device/device/appFire")
    Call<BackDataModel> deviceControl(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/device/device/appYDetail")
    Call<BackDataModel> deviceDetail(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/device/deviceGroup/appForCList")
    Call<BackDataModel> deviceGroup(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/device/deviceGroup/update")
    Call<BackDataModel> editGroup(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/forgetAppPassword")
    Call<BackDataModel> forgetPassword(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/device/device/groupDeviceList")
    Call<BackDataModel> groupDeviceList(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/device/deviceGroup/addDeviceToGroupC")
    Call<BackDataModel> moveDevice(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/EmailCodeForApp")
    Call<BackDataModel> passwordEmailSMS(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/messageCodeForApp")
    Call<BackDataModel> passwordPhoneSMS(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/picture")
    Call<BackDataModel> picture(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/mailResetPwdCode")
    Call<BackDataModel> regEmailSMS(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/message")
    Call<BackDataModel> regPhoneSMS(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/updateEmail")
    Call<BackDataModel> updateEmail(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/updateUsername")
    Call<BackDataModel> updateNickNameSIM(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/resetPwd")
    Call<BackDataModel> updatePasswordSIM(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/updatePhone")
    Call<BackDataModel> updatePhone(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/update")
    Call<BackDataModel> updatePhoto(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @Multipart
    @POST("/sys/file/upload")
    Call<BackDataModel> uploadPhoto(@Part MultipartBody.Part param1Part, @HeaderMap JSONObject param1JSONObject);
    
    @POST("/user/detail")
    Call<BackDataModel> userInfo(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/login")
    Call<BackDataModel> userLogin(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
    
    @POST("/user/register")
    Call<BackDataModel> userReg(@Body JSONObject param1JSONObject1, @HeaderMap JSONObject param1JSONObject2);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Networking\NetworkManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */