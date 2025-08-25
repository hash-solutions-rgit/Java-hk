package com.huawei.hms.ml.camera;

import android.graphics.Rect;

public class CameraMeteringData {
  private int maxNumMeteringAreas;
  
  private Rect meteringArea;
  
  public CameraMeteringData(int paramInt, Rect paramRect) {
    this.maxNumMeteringAreas = paramInt;
    this.meteringArea = new Rect(paramRect);
  }
  
  public int getMaxNumMeteringAreas() {
    return this.maxNumMeteringAreas;
  }
  
  public Rect getMeteringArea() {
    return this.meteringArea;
  }
  
  public static class Area {
    public Rect rect;
    
    public int weight;
    
    public Area(Rect param1Rect, int param1Int) {
      this.rect = param1Rect;
      this.weight = param1Int;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\CameraMeteringData.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */