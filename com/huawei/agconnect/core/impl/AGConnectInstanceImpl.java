package com.huawei.agconnect.core.impl;

import android.content.Context;
import com.huawei.agconnect.AGConnectInstance;

public class AGConnectInstanceImpl extends AGConnectInstance {
  private final Context mContext;
  
  private final ServiceRepository mServiceRepository;
  
  public AGConnectInstanceImpl(Context paramContext) {
    this.mContext = paramContext;
    this.mServiceRepository = new ServiceRepository((new ServiceRegistrarParser(paramContext)).getServices());
  }
  
  public Context getContext() {
    return this.mContext;
  }
  
  public <T> T getService(Class<T> paramClass) {
    return this.mServiceRepository.getService(this, paramClass);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\core\impl\AGConnectInstanceImpl.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */