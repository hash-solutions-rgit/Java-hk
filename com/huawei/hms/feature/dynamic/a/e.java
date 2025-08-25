package com.huawei.hms.feature.dynamic.a;

import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.DynamicModule;

public class e implements DynamicModule.VersionPolicy {
  private static final String a = "e";
  
  public Bundle getModuleInfo(Context paramContext, String paramString) throws DynamicModule.LoadingException {
    StringBuilder stringBuilder;
    Bundle bundle = DynamicModule.getRemoteModuleInfo(paramContext, paramString);
    if (bundle.getInt("module_version") > 0) {
      String str = a;
      stringBuilder = new StringBuilder("Prefer remote: The version of remote module ");
      stringBuilder.append(paramString);
      stringBuilder.append(":");
      stringBuilder.append(bundle.getInt("module_version"));
      Logger.i(str, stringBuilder.toString());
      return bundle;
    } 
    bundle = DynamicModule.getLocalModuleInfo((Context)stringBuilder, paramString);
    if (bundle.getInt("local_module_version") > 0) {
      String str = a;
      stringBuilder = new StringBuilder("Choose local: The version of local module ");
      stringBuilder.append(paramString);
      stringBuilder.append(":");
      stringBuilder.append(bundle.getInt("local_module_version"));
      Logger.i(str, stringBuilder.toString());
      return bundle;
    } 
    Logger.i(a, "Cannot get module info in remote or local.");
    return new Bundle();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\feature\dynamic\a\e.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */