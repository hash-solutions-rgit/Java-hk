package com.huawei.hms.feature.dynamic.a;

import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.DynamicModule;

public class c implements DynamicModule.VersionPolicy {
  private static final String a = "c";
  
  public Bundle getModuleInfo(Context paramContext, String paramString) throws DynamicModule.LoadingException {
    Bundle bundle1;
    try {
      bundle1 = DynamicModule.getRemoteModuleInfo(paramContext, paramString);
      loadingException = null;
    } catch (com.huawei.hms.feature.dynamic.DynamicModule.LoadingException loadingException) {
      String str1 = a;
      StringBuilder stringBuilder1 = new StringBuilder("Get remote module info failed: ");
      stringBuilder1.append(loadingException.getMessage());
      stringBuilder1.append(". try to query local.");
      Logger.w(str1, stringBuilder1.toString());
      bundle1 = new Bundle();
    } 
    Bundle bundle2 = DynamicModule.getLocalModuleInfo(paramContext, paramString);
    String str = a;
    StringBuilder stringBuilder = new StringBuilder("The version of remote module ");
    stringBuilder.append(paramString);
    stringBuilder.append(":");
    stringBuilder.append(bundle1.getInt("module_version"));
    Logger.i(str, stringBuilder.toString());
    stringBuilder = new StringBuilder("The version of local module ");
    stringBuilder.append(paramString);
    stringBuilder.append(":");
    stringBuilder.append(bundle2.getInt("local_module_version"));
    Logger.i(str, stringBuilder.toString());
    if (bundle2.getInt("local_module_version") > 0 && bundle2.getInt("local_module_version") >= bundle1.getInt("module_version")) {
      Logger.i(str, "Choose local module info.");
      return bundle2;
    } 
    if (loadingException == null || bundle1.getInt("module_version") != 0) {
      Logger.i(str, "Choose remote module info.");
      return bundle1;
    } 
    throw loadingException;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\feature\dynamic\a\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */