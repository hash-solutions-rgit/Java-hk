package com.huawei.hms.feature.dynamic.a;

import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.DynamicModule;

public class d implements DynamicModule.VersionPolicy {
  private static final String a = "d";
  
  public Bundle getModuleInfo(Context paramContext, String paramString) throws DynamicModule.LoadingException {
    Bundle bundle2 = DynamicModule.getRemoteModuleInfo(paramContext, paramString);
    Bundle bundle1 = DynamicModule.getLocalModuleInfo(paramContext, paramString);
    String str = a;
    StringBuilder stringBuilder = new StringBuilder("The version of remote module ");
    stringBuilder.append(paramString);
    stringBuilder.append(":");
    stringBuilder.append(bundle2.getInt("module_version"));
    Logger.i(str, stringBuilder.toString());
    stringBuilder = new StringBuilder("The version of local module ");
    stringBuilder.append(paramString);
    stringBuilder.append(":");
    stringBuilder.append(bundle1.getInt("local_module_version"));
    Logger.i(str, stringBuilder.toString());
    if (bundle2.getInt("module_version") >= bundle1.getInt("local_module_version")) {
      Logger.i(str, "Choose remote module info.");
      return bundle2;
    } 
    Logger.i(str, "Choose local module info.");
    return bundle1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\feature\dynamic\a\d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */