package com.huawei.hms.hmsscankit;

import android.os.RemoteException;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.ml.scan.HmsScan;

class d extends IOnResultCallback.Stub {
  private final OnResultCallback a;
  
  d(OnResultCallback paramOnResultCallback) {
    this.a = paramOnResultCallback;
  }
  
  public void onResult(HmsScan[] paramArrayOfHmsScan) throws RemoteException {
    a.a(paramArrayOfHmsScan);
    this.a.onResult(paramArrayOfHmsScan);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */