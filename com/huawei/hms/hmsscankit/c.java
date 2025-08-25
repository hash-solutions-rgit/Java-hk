package com.huawei.hms.hmsscankit;

import android.os.RemoteException;
import com.huawei.hms.hmsscankit.api.IOnLightCallback;

class c extends IOnLightCallback.Stub {
  private final OnLightVisibleCallBack a;
  
  c(OnLightVisibleCallBack paramOnLightVisibleCallBack) {
    this.a = paramOnLightVisibleCallBack;
  }
  
  public void onVisibleChanged(boolean paramBoolean) throws RemoteException {
    this.a.onVisibleChanged(paramBoolean);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */