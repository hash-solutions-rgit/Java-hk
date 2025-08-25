package com.huawei.agconnect.config;

import android.content.Context;
import com.huawei.agconnect.config.impl.AGConnectServicesConfigImpl;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public abstract class AGConnectServicesConfig {
  private static final Map<String, AGConnectServicesConfig> INSTANCES = new HashMap<String, AGConnectServicesConfig>();
  
  private static final Object INSTANCES_LOCK = new Object();
  
  public static AGConnectServicesConfig fromContext(Context paramContext) {
    Context context = paramContext.getApplicationContext();
    if (context != null)
      paramContext = context; 
    synchronized (INSTANCES_LOCK) {
      AGConnectServicesConfigImpl aGConnectServicesConfigImpl;
      Map<String, AGConnectServicesConfig> map = INSTANCES;
      AGConnectServicesConfig aGConnectServicesConfig2 = map.get(paramContext.getPackageName());
      AGConnectServicesConfig aGConnectServicesConfig1 = aGConnectServicesConfig2;
      if (aGConnectServicesConfig2 == null) {
        aGConnectServicesConfigImpl = new AGConnectServicesConfigImpl();
        this(paramContext);
        map.put(paramContext.getPackageName(), aGConnectServicesConfigImpl);
      } 
      return (AGConnectServicesConfig)aGConnectServicesConfigImpl;
    } 
  }
  
  public abstract boolean getBoolean(String paramString);
  
  public abstract boolean getBoolean(String paramString, boolean paramBoolean);
  
  public abstract int getInt(String paramString);
  
  public abstract int getInt(String paramString, int paramInt);
  
  public abstract String getString(String paramString);
  
  public abstract String getString(String paramString1, String paramString2);
  
  public abstract void overlayWith(LazyInputStream paramLazyInputStream);
  
  public abstract void overlayWith(InputStream paramInputStream);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\config\AGConnectServicesConfig.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */