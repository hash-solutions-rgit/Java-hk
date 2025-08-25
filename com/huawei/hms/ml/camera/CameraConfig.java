package com.huawei.hms.ml.camera;

import android.graphics.Point;

public class CameraConfig {
  public static final int CAMERA_FACING_BACK = 0;
  
  public static final int CAMERA_FACING_FRONT = 1;
  
  public static final int CAMERA_FIRST_DEGREE = 0;
  
  public static final String CAMERA_FOCUS_AUTO = "auto";
  
  public static final String CAMERA_FOCUS_MACRO = "macro";
  
  public static final int CAMERA_FOURTH_DEGREE = 270;
  
  public static final int CAMERA_ID = 0;
  
  public static final int CAMERA_PICTURE_MODE = 0;
  
  public static final int CAMERA_PREVIEW_MULTI_SHOT = 2;
  
  public static final int CAMERA_PREVIEW_ONE_SHOT = 1;
  
  public static final int CAMERA_SECOND_DEGREE = 90;
  
  public static final int CAMERA_THIRD_DEGREE = 180;
  
  public static final String CAMERA_TORCH_OFF = "off";
  
  public static final String CAMERA_TORCH_ON = "torch";
  
  private Point cameraExpectSize;
  
  private int cameraFacing;
  
  private int cameraMode;
  
  private int cameraOrientation;
  
  private String torchMode;
  
  private CameraConfig(int paramInt1, int paramInt2, int paramInt3, String paramString, Point paramPoint) {
    this.cameraFacing = paramInt1;
    this.cameraMode = paramInt2;
    this.cameraOrientation = paramInt3;
    this.torchMode = paramString;
    this.cameraExpectSize = paramPoint;
  }
  
  public Point getCameraExpectSize() {
    return this.cameraExpectSize;
  }
  
  public int getCameraFacing() {
    return this.cameraFacing;
  }
  
  public int getCameraMode() {
    return this.cameraMode;
  }
  
  public int getCameraOrientation() {
    return this.cameraOrientation;
  }
  
  public String getTorchMode() {
    return this.torchMode;
  }
  
  public static class Factory {
    private int cameraFacing = 0;
    
    private int cameraMode = 1;
    
    private int cameraOrientation = 0;
    
    private Point screenSize;
    
    private String torchMode = "off";
    
    public CameraConfig create() {
      return new CameraConfig(this.cameraFacing, this.cameraMode, this.cameraOrientation, this.torchMode, this.screenSize);
    }
    
    public Factory setCameraExpectSize(Point param1Point) {
      this.screenSize = param1Point;
      return this;
    }
    
    public Factory setCameraFacing(int param1Int) {
      this.cameraFacing = param1Int;
      return this;
    }
    
    public Factory setCameraMode(int param1Int) {
      this.cameraMode = param1Int;
      return this;
    }
    
    public Factory setCameraOrientation(int param1Int) {
      this.cameraOrientation = param1Int;
      return this;
    }
    
    public Factory setTorchMode(String param1String) {
      this.torchMode = param1String;
      return this;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\CameraConfig.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */