package com.huawei.hms.feature;

import android.content.Context;

public class DynamicModuleInitializer {
  private static Context sContext;
  
  public static Context getContext() {
    return sContext;
  }
  
  public static void initializeModule(Context paramContext) {
    sContext = paramContext;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\feature\DynamicModuleInitializer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */