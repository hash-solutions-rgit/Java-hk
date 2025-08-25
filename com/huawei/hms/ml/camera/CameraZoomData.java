package com.huawei.hms.ml.camera;

import java.util.ArrayList;
import java.util.List;

public class CameraZoomData {
  private List<Integer> allZoomRations;
  
  private int currentZoom;
  
  private int maxZoom;
  
  public CameraZoomData(int paramInt1, int paramInt2, List<Integer> paramList) {
    this.maxZoom = paramInt1;
    this.currentZoom = paramInt2;
    this.allZoomRations = new ArrayList<Integer>(paramList);
  }
  
  public List<Integer> getAllZoomRations() {
    return this.allZoomRations;
  }
  
  public int getCurrentZoomIndex() {
    return this.currentZoom;
  }
  
  public int getMaxZoomIndex() {
    return this.maxZoom;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\CameraZoomData.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */