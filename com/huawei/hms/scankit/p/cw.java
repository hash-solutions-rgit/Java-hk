package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.camera.CameraManager;
import com.huawei.hms.scankit.util.a;

public final class cw {
  public static void a(CameraManager paramCameraManager, boolean paramBoolean) {
    int j = paramCameraManager.getCameraExposureData().getMinValue();
    int i = paramCameraManager.getCameraExposureData().getMaxValue();
    float f = paramCameraManager.getCameraExposureData().getCompensationStep();
    if ((j != 0 || i != 0) && f > 0.0F) {
      float f1;
      if (paramBoolean) {
        f1 = -1.5F;
      } else {
        f1 = 1.5F;
      } 
      i = Math.max(Math.min(Math.round(f1 / f), i), j);
      if (paramCameraManager.getCameraExposureData().getCurrentValue() == i) {
        a.b("CameraConfiguration", "parameters.getExposureCompensation() == compensationSteps");
      } else {
        paramCameraManager.setCameraExposureValue(i);
      } 
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cw.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */