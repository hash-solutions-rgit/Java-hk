package com.huawei.hms.scankit;

import com.huawei.hms.ml.camera.CameraManager;
import com.huawei.hms.mlsdk.common.internal.client.SmartLog;

public class p implements CameraManager.FrameCallback {
  private i a;
  
  public p(i parami) {
    this.a = parami;
  }
  
  public void onFrame(byte[] paramArrayOfbyte) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("PreviewCallback onFrame length: ");
    stringBuilder.append(paramArrayOfbyte.length);
    SmartLog.i("wfp", stringBuilder.toString());
    this.a.a().obtainMessage(R.id.scankit_decode, paramArrayOfbyte).sendToTarget();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */