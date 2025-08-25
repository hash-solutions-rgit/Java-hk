package com.huawei.hms.mlsdk.common;

public class MLCoordinate {
  private final double a;
  
  private final double b;
  
  public MLCoordinate(double paramDouble1, double paramDouble2) {
    this.a = paramDouble1;
    this.b = paramDouble2;
  }
  
  public double getLat() {
    return this.a;
  }
  
  public double getLng() {
    return this.b;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\MLCoordinate.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */