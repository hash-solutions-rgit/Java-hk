package com.huawei.agconnect;

import android.content.Context;
import com.huawei.agconnect.core.impl.AGConnectInstanceImpl;

public abstract class AGConnectInstance {
  private static AGConnectInstance INSTANCE;
  
  public static AGConnectInstance getInstance() {
    return INSTANCE;
  }
  
  public static void initialize(Context paramContext) {
    Context context = paramContext.getApplicationContext();
    if (context != null)
      paramContext = context; 
    INSTANCE = (AGConnectInstance)new AGConnectInstanceImpl(paramContext);
  }
  
  public abstract Context getContext();
  
  public abstract <T> T getService(Class<T> paramClass);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\AGConnectInstance.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */