package com.huawei.hianalytics.mn.no.b;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.no.uv.mn;
import java.io.File;

public class no {
  public static boolean mn(Context paramContext) {
    long l = mn.no(paramContext, "Privacy_MY", "flashKeyTime", -1L);
    return (System.currentTimeMillis() - l > 43200000L);
  }
  
  public static boolean mn(Context paramContext, String paramString) {
    if (paramContext == null)
      return true; 
    if (Build.VERSION.SDK_INT < 23) {
      if (paramContext.getPackageManager().checkPermission(paramString, paramContext.getPackageName()) != 0) {
        mn.op("hmsSdk", "not have read phone permission!");
        return true;
      } 
    } else if (paramContext.checkSelfPermission(paramString) != 0) {
      mn.op("hmsSdk", "not have read phone permission!");
      return true;
    } 
    return false;
  }
  
  public static boolean mn(Context paramContext, String paramString, int paramInt) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(mn.mn(paramContext, paramString));
    stringBuilder.append(".xml");
    paramString = stringBuilder.toString();
    long l = (new File(paramContext.getFilesDir(), "../shared_prefs/".concat(String.valueOf(paramString)))).length();
    if (l > paramInt) {
      mn.no("hmsSdk", String.format("reach local file limited size - file len: %d limitedSize: %d", new Object[] { Long.valueOf(l), Integer.valueOf(paramInt) }));
      return true;
    } 
    return false;
  }
  
  public static boolean mn(String paramString, long paramLong1, long paramLong2) {
    if (TextUtils.isEmpty(paramString))
      return true; 
    try {
      long l = Long.parseLong(paramString);
      return (paramLong1 - l > paramLong2);
    } catch (NumberFormatException numberFormatException) {
      mn.op("TaskAssistant", "isTimeExpired(): Data type conversion error : number format !");
      return true;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\b\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */