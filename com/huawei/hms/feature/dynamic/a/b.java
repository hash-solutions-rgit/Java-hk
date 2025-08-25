package com.huawei.hms.feature.dynamic.a;

import android.util.Log;
import dalvik.system.DexClassLoader;

public final class b extends DexClassLoader {
  private static final String a = "b";
  
  public b(String paramString1, String paramString2, ClassLoader paramClassLoader) {
    super(paramString1, paramString2, null, paramClassLoader);
  }
  
  protected final Class<?> loadClass(String paramString, boolean paramBoolean) throws ClassNotFoundException {
    if (!paramString.startsWith("java.") && !paramString.startsWith("android."))
      try {
        return findClass(paramString);
      } catch (ClassNotFoundException classNotFoundException) {
        Log.w(a, "Cannot find The class:".concat(String.valueOf(paramString)));
      }  
    return super.loadClass(paramString, paramBoolean);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\feature\dynamic\a\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */