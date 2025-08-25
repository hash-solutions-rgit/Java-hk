package com.huawei.hms.mlsdk.common;

import java.util.Arrays;

public class MLPosition {
  private final Float a;
  
  private final Float b;
  
  private final Float c;
  
  public MLPosition(Float paramFloat1, Float paramFloat2) {
    this(paramFloat1, paramFloat2, null);
  }
  
  public MLPosition(Float paramFloat1, Float paramFloat2, Float paramFloat3) {
    this.a = paramFloat1;
    this.b = paramFloat2;
    this.c = paramFloat3;
  }
  
  public final boolean equals(Object paramObject) {
    if (paramObject == this)
      return true; 
    if (!(paramObject instanceof MLPosition))
      return false; 
    paramObject = paramObject;
    return toString().equals(paramObject.toString());
  }
  
  public final Float getX() {
    return this.a;
  }
  
  public final Float getY() {
    return this.b;
  }
  
  public final Float getZ() {
    return this.c;
  }
  
  public final int hashCode() {
    return Arrays.hashCode(new Object[] { this.a, this.b, this.c });
  }
  
  public final String toString() {
    StringBuilder stringBuilder = new StringBuilder("x=");
    stringBuilder.append(this.a);
    stringBuilder.append(",y=");
    stringBuilder.append(this.b);
    stringBuilder.append(",z=");
    stringBuilder.append(this.c);
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\MLPosition.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */