package com.huawei.hms.mlsdk.common.lens;

import com.huawei.hms.common.size.Size;

public class LensRequest {
  private Size displaySize;
  
  private String flashMode;
  
  private String focusMode;
  
  private int fps;
  
  private int lensType;
  
  public Size getDisplaySize() {
    return this.displaySize;
  }
  
  public String getFlashMode() {
    return this.flashMode;
  }
  
  public String getFocusMode() {
    return this.focusMode;
  }
  
  public int getFps() {
    return this.fps;
  }
  
  public int getLensType() {
    return this.lensType;
  }
  
  public void setDisplaySize(Size paramSize) {
    this.displaySize = paramSize;
  }
  
  public void setFlashMode(String paramString) {
    this.flashMode = paramString;
  }
  
  public void setFocusMode(String paramString) {
    this.focusMode = paramString;
  }
  
  public void setFps(int paramInt) {
    this.fps = paramInt;
  }
  
  public void setLensType(int paramInt) {
    this.lensType = paramInt;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\lens\LensRequest.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */