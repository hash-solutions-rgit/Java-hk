package com.huawei.hianalytics.mn.no.b;

import android.util.Pair;
import com.huawei.hianalytics.mn.no.qr.mn;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class qr {
  public static long mn(String paramString, long paramLong) {
    try {
      SimpleDateFormat simpleDateFormat = new SimpleDateFormat();
      this(paramString, Locale.getDefault());
      paramLong = simpleDateFormat.parse(simpleDateFormat.format(Long.valueOf(paramLong))).getTime();
    } catch (ParseException parseException) {
      mn.op("hmsSdk/stringUtil", "getMillisOfDate(): Time conversion Exception !");
      paramLong = 0L;
    } 
    return paramLong;
  }
  
  public static Pair<String, String> mn(String paramString) {
    if (!"_default_config_tag".equals(paramString)) {
      String str1;
      String str2;
      String[] arrayOfString = paramString.split("-");
      if (arrayOfString.length > 2) {
        str2 = arrayOfString[arrayOfString.length - 1];
        int i = str2.length();
        str1 = paramString.substring(0, paramString.length() - i - 1);
        paramString = str2;
      } else {
        str1 = str2[0];
        paramString = str2[1];
      } 
      return new Pair(str1, paramString);
    } 
    return new Pair(paramString, "");
  }
  
  public static String mn(int paramInt) {
    return (paramInt != 0) ? ((paramInt != 1) ? ((paramInt != 2) ? ((paramInt != 3) ? "alltype" : "diffprivacy") : "preins") : "maint") : "oper";
  }
  
  public static String mn(String paramString1, String paramString2) {
    if ("_default_config_tag".equals(paramString1))
      return paramString1; 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(paramString1);
    stringBuilder.append("-");
    stringBuilder.append(paramString2);
    return stringBuilder.toString();
  }
  
  public static String mn(String paramString1, String paramString2, String paramString3) {
    if ("_default_config_tag".equals(paramString1)) {
      paramString1 = "_default_config_tag#".concat(String.valueOf(paramString3));
    } else {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(paramString1);
      stringBuilder.append("-");
      stringBuilder.append(paramString2);
      stringBuilder.append("#");
      stringBuilder.append(paramString3);
      paramString1 = stringBuilder.toString();
    } 
    return paramString1;
  }
  
  public static Set<String> mn(Set<String> paramSet) {
    if (paramSet == null || paramSet.size() == 0)
      return new HashSet<String>(); 
    HashSet<String> hashSet = new HashSet();
    for (String str : paramSet) {
      if (!"_default_config_tag".equals(str)) {
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append(str);
        stringBuilder1.append("-oper");
        String str1 = stringBuilder1.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        stringBuilder2.append("-maint");
        String str2 = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(str);
        stringBuilder3.append("-diffprivacy");
        str = stringBuilder3.toString();
        hashSet.add(str1);
        hashSet.add(str2);
        hashSet.add(str);
        continue;
      } 
      hashSet.add("_default_config_tag");
    } 
    return hashSet;
  }
  
  public static JSONObject mn(JSONObject paramJSONObject, String paramString1, String paramString2, String paramString3) {
    JSONObject jSONObject = paramJSONObject;
    if (paramJSONObject == null)
      jSONObject = new JSONObject(); 
    try {
      if ("OnPause".equals(paramString3))
        jSONObject.put("_event_duration", paramString2); 
      jSONObject.put("_activity_name", paramString1);
    } catch (JSONException jSONException) {
      mn.op("hmsSdk/stringUtil", "getEventContent(): JSONException");
    } 
    return jSONObject;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\b\qr.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */