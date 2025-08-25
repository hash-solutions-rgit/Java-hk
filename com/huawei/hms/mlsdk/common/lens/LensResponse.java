package com.huawei.hms.mlsdk.common.lens;

import android.hardware.Camera;

public class LensResponse {
  private Camera lens;
  
  private int lensId;
  
  private int quadrant;
  
  public Camera getLens() {
    return this.lens;
  }
  
  public int getLensId() {
    return this.lensId;
  }
  
  public int getQuadrant() {
    return this.quadrant;
  }
  
  public void setLens(Camera paramCamera) {
    this.lens = paramCamera;
  }
  
  public void setLensId(int paramInt) {
    this.lensId = paramInt;
  }
  
  public void setQuadrant(int paramInt) {
    this.quadrant = paramInt;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\lens\LensResponse.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */