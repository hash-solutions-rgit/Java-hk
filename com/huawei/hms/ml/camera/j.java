package com.huawei.hms.ml.camera;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;

public final class j implements Camera.PreviewCallback {
  private CameraManager.FrameCallback a;
  
  private h b;
  
  public j(h paramh, CameraManager.FrameCallback paramFrameCallback) {
    this.a = paramFrameCallback;
    this.b = paramh;
  }
  
  public final void onPreviewFrame(byte[] paramArrayOfbyte, Camera paramCamera) {
    Handler handler = this.b.a;
    if (handler == null) {
      this.a.onFrame(paramArrayOfbyte);
      return;
    } 
    Message.obtain(handler, R.id.mlkit_camera_preview_ha_begin, "MLKitCamera").sendToTarget();
    this.a.onFrame(paramArrayOfbyte);
    Message.obtain(handler, R.id.mlkit_camera_preview_ha_end).sendToTarget();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\j.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */