package com.huawei.agconnect.config.impl;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONException;
import org.json.JSONObject;

class InputStreamReader implements ConfigReader {
  private static final String PATH_SEPARATOR = "/";
  
  private static final String TAG = "InputStreamReader";
  
  private final JSONObject config;
  
  InputStreamReader(InputStream paramInputStream) {
    this.config = toJSONObject(paramInputStream);
  }
  
  private JSONObject toJSONObject(InputStream paramInputStream) {
    if (paramInputStream != null)
      try {
        return new JSONObject(Utils.toString(paramInputStream, "UTF-8"));
      } catch (IOException iOException) {
        Log.e("InputStreamReader", "IOException when reading the 'Config' from InputStream.");
      } catch (JSONException jSONException) {
        Log.e("InputStreamReader", "JSONException when reading the 'Config' from InputStream.");
      }  
    return new JSONObject();
  }
  
  public String getString(String paramString1, String paramString2) {
    if (paramString1.endsWith("/"))
      return paramString2; 
    String[] arrayOfString = paramString1.split("/");
    try {
      JSONObject jSONObject = this.config;
      for (byte b = 1; b < arrayOfString.length; b++) {
        if (b == arrayOfString.length - 1)
          return jSONObject.get(arrayOfString[b]).toString(); 
        jSONObject = jSONObject.getJSONObject(arrayOfString[b]);
      } 
    } catch (JSONException jSONException) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("JSONException when reading 'path': ");
      stringBuilder.append(paramString1);
      Log.w("InputStreamReader", stringBuilder.toString());
    } 
    return paramString2;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\config\impl\InputStreamReader.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */