package com.huawei.hianalytics.mn.no.uv;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.mn.op;
import java.util.Map;

public class mn {
  public static String mn(Context paramContext, String paramString) {
    StringBuilder stringBuilder1;
    String str1 = paramContext.getPackageName();
    String str2 = op.d("_hms_config_tag", "oper");
    if (TextUtils.isEmpty(str2)) {
      stringBuilder1 = new StringBuilder("hms_");
      stringBuilder1.append(paramString);
      stringBuilder1.append("_");
      stringBuilder1.append(str1);
      return stringBuilder1.toString();
    } 
    StringBuilder stringBuilder2 = new StringBuilder("hms_");
    stringBuilder2.append(paramString);
    stringBuilder2.append("_");
    stringBuilder2.append(str1);
    stringBuilder2.append("_");
    stringBuilder2.append((String)stringBuilder1);
    return stringBuilder2.toString();
  }
  
  public static void mn(Context paramContext, String paramString1, String paramString2, long paramLong) {
    if (paramContext == null || TextUtils.isEmpty(paramString1) || TextUtils.isEmpty(paramString2)) {
      com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "context is null or spName empty or spkey is empty");
      return;
    } 
    SharedPreferences sharedPreferences = pq(paramContext, paramString1);
    if (sharedPreferences != null) {
      SharedPreferences.Editor editor = sharedPreferences.edit();
      editor.putLong(paramString2, paramLong);
      editor.commit();
    } 
  }
  
  public static void mn(Context paramContext, String paramString1, String paramString2, String paramString3) {
    if (paramContext == null || TextUtils.isEmpty(paramString1) || TextUtils.isEmpty(paramString2)) {
      com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "context is null or spName empty or spkey is empty");
      return;
    } 
    SharedPreferences sharedPreferences = pq(paramContext, paramString1);
    if (sharedPreferences != null) {
      SharedPreferences.Editor editor = sharedPreferences.edit();
      editor.putString(paramString2, paramString3);
      editor.commit();
    } 
  }
  
  public static void mn(Context paramContext, String paramString, String... paramVarArgs) {
    if (paramContext == null || TextUtils.isEmpty(paramString)) {
      com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "clearData(): parameter error.context,spname");
      return;
    } 
    if (paramVarArgs == null) {
      com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "clearData(): No data need to be deleted,keys is null");
      return;
    } 
    SharedPreferences sharedPreferences = pq(paramContext, paramString);
    if (sharedPreferences != null) {
      SharedPreferences.Editor editor = sharedPreferences.edit();
      if (paramVarArgs.length == 0) {
        editor.clear();
        editor.commit();
        return;
      } 
      int i = paramVarArgs.length;
      for (byte b = 0; b < i; b++) {
        String str = paramVarArgs[b];
        if (sharedPreferences.contains(str)) {
          editor.remove(str);
          editor.commit();
        } 
      } 
    } 
  }
  
  public static long no(Context paramContext, String paramString1, String paramString2, long paramLong) {
    if (paramContext == null || TextUtils.isEmpty(paramString1) || TextUtils.isEmpty(paramString2)) {
      com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "context is null or spName empty or spkey is empty");
      return paramLong;
    } 
    SharedPreferences sharedPreferences = pq(paramContext, paramString1);
    long l = paramLong;
    if (sharedPreferences != null)
      l = sharedPreferences.getLong(paramString2, paramLong); 
    return l;
  }
  
  public static String no(Context paramContext, String paramString1, String paramString2, String paramString3) {
    if (paramContext == null || TextUtils.isEmpty(paramString1) || TextUtils.isEmpty(paramString2)) {
      com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "context is null or spName empty or spkey is empty");
      return paramString3;
    } 
    SharedPreferences sharedPreferences = pq(paramContext, paramString1);
    String str = paramString3;
    if (sharedPreferences != null)
      str = sharedPreferences.getString(paramString2, paramString3); 
    return str;
  }
  
  public static Map<String, ?> no(Context paramContext, String paramString) {
    return pq(paramContext, paramString).getAll();
  }
  
  public static void op(Context paramContext, String paramString) {
    if (TextUtils.isEmpty(paramString)) {
      com.huawei.hianalytics.mn.no.qr.mn.op("SharedPreUtils", "clearTypeDataByTag() eventTag is null or empty!");
      return;
    } 
    if ("_default_config_tag".equals(paramString)) {
      mn(paramContext, "stat_v2_1", new String[] { paramString });
      mn(paramContext, "cached_v2_1", new String[] { paramString });
      return;
    } 
    StringBuilder stringBuilder1 = new StringBuilder();
    stringBuilder1.append(paramString);
    stringBuilder1.append("-oper");
    String str1 = stringBuilder1.toString();
    StringBuilder stringBuilder2 = new StringBuilder();
    stringBuilder2.append(paramString);
    stringBuilder2.append("-maint");
    String str2 = stringBuilder2.toString();
    StringBuilder stringBuilder3 = new StringBuilder();
    stringBuilder3.append(paramString);
    stringBuilder3.append("-diffprivacy");
    paramString = stringBuilder3.toString();
    mn(paramContext, "stat_v2_1", new String[] { str1 });
    mn(paramContext, "cached_v2_1", new String[] { str1 });
    mn(paramContext, "stat_v2_1", new String[] { str2 });
    mn(paramContext, "cached_v2_1", new String[] { str2 });
    mn(paramContext, "stat_v2_1", new String[] { paramString });
    mn(paramContext, "cached_v2_1", new String[] { paramString });
  }
  
  private static SharedPreferences pq(Context paramContext, String paramString) {
    return paramContext.getSharedPreferences(mn(paramContext, paramString), 0);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\n\\uv\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */