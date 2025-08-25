package com.huawei.hms.ml.camera;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;

public final class i implements Camera.PictureCallback {
  private CameraManager.ImageCallback a;
  
  private h b;
  
  public i(h paramh, CameraManager.ImageCallback paramImageCallback) {
    this.a = paramImageCallback;
    this.b = paramh;
  }
  
  public final void onPictureTaken(byte[] paramArrayOfbyte, Camera paramCamera) {
    Handler handler = this.b.a;
    if (handler == null) {
      this.a.onImage(paramArrayOfbyte);
      return;
    } 
    Message.obtain(handler, R.id.mlkit_camera_picture_ha_begin, "MLKitCamera").sendToTarget();
    this.a.onImage(paramArrayOfbyte);
    Message.obtain(handler, R.id.mlkit_camera_picture_ha_end).sendToTarget();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\i.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */