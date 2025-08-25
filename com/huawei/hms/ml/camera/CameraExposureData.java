package com.huawei.hms.ml.camera;

public class CameraExposureData {
  private float compensationStep;
  
  private int currentValue;
  
  private int maxValue;
  
  private int minValue;
  
  public CameraExposureData(int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
    this.maxValue = paramInt1;
    this.minValue = paramInt2;
    this.currentValue = paramInt3;
    this.compensationStep = paramFloat;
  }
  
  public float getCompensationStep() {
    return this.compensationStep;
  }
  
  public int getCurrentValue() {
    return this.currentValue;
  }
  
  public int getMaxValue() {
    return this.maxValue;
  }
  
  public int getMinValue() {
    return this.minValue;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\CameraExposureData.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */