package com.huawei.hms.scankit.p;

public final class r {
  public static float a(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4) {
    paramFloat1 -= paramFloat3;
    paramFloat2 -= paramFloat4;
    return (float)Math.sqrt((paramFloat1 * paramFloat1 + paramFloat2 * paramFloat2));
  }
  
  public static float a(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    paramInt1 -= paramInt3;
    paramInt2 -= paramInt4;
    return (float)Math.sqrt((paramInt1 * paramInt1 + paramInt2 * paramInt2));
  }
  
  public static int a(float paramFloat) {
    float f;
    if (paramFloat < 0.0F) {
      f = -0.5F;
    } else {
      f = 0.5F;
    } 
    return (int)(paramFloat + f);
  }
  
  public static int a(int[] paramArrayOfint) {
    int j = paramArrayOfint.length;
    byte b = 0;
    int i = 0;
    while (b < j) {
      i += paramArrayOfint[b];
      b++;
    } 
    return i;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\r.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */