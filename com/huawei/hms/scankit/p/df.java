package com.huawei.hms.scankit.p;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.huawei.agconnect.config.AGConnectServicesConfig;

public class df {
  private static final String a = "df";
  
  private static volatile Bundle b;
  
  public static Bundle a(Context paramContext) {
    if (paramContext == null)
      return new Bundle(); 
    if (b == null) {
      Bundle bundle = new Bundle();
      try {
        String str2 = AGConnectServicesConfig.fromContext(paramContext).getString("client/app_id");
        String str1 = str2;
        if (str2 == null)
          str1 = paramContext.getPackageName(); 
        bundle.putString("appid", str1);
      } catch (RuntimeException runtimeException) {
        Log.e(a, "getAppInfo: RuntimeException");
      } catch (Exception exception) {
        Log.e(a, "getAppInfo: Exception");
      } 
      b = bundle;
    } 
    return b;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\df.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */