package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;

public class o {
  public static int a(int paramInt1, int paramInt2, int paramInt3) {
    if (paramInt1 < paramInt2) {
      paramInt2 = paramInt1;
      if (paramInt1 <= paramInt3)
        paramInt2 = paramInt3; 
    } 
    return paramInt2;
  }
  
  public static ah a(ah paramah) {
    int j = paramah.a();
    int i = paramah.b();
    byte[] arrayOfByte2 = paramah.e();
    byte[] arrayOfByte1 = new byte[j * i];
    for (byte b = 0; b < i; b++) {
      for (byte b1 = 0; b1 < j; b1++)
        arrayOfByte1[b1 * i + i - b - 1] = arrayOfByte2[b * j + b1]; 
    } 
    return new ah(new am(new u(arrayOfByte1, i, j, 0, 0, i, j, false)));
  }
  
  public static ah a(ah paramah, float paramFloat) {
    if (paramFloat == 1.0F)
      return paramah; 
    int k = paramah.b();
    int n = paramah.a();
    int j = (int)(n / paramFloat);
    int i = (int)(k / paramFloat);
    byte[] arrayOfByte2 = paramah.e();
    int m = j * i;
    byte[] arrayOfByte1 = new byte[m];
    for (byte b = 0; b < m; b++) {
      int i1 = a(b % j, j - 1, 0);
      int i2 = a(b / j, i - 1, 0);
      double d1 = (i1 * paramFloat);
      double d2 = (i2 * paramFloat);
      double d4 = Math.floor(d1);
      double d3 = Math.floor(d2);
      d1 -= d4;
      d2 -= d3;
      i2 = (int)d4;
      i1 = n - 1;
      int i3 = a(i2, i1, 0);
      int i4 = (int)d3;
      i2 = k - 1;
      int i5 = a(i4, i2, 0);
      int i6 = i5 * n;
      d3 = (arrayOfByte2[i6 + i3] & 0xFF);
      d4 = 1.0D - d1;
      double d6 = 1.0D - d2;
      i4 = i3 + 1;
      double d5 = (arrayOfByte2[i6 + a(i4, i1, 0)] & 0xFF);
      arrayOfByte1[b] = (byte)((int)(d3 * d4 * d6 + d5 * d1 * d6 + (arrayOfByte2[a(++i5, i2, 0) * n + i3] & 0xFF) * d4 * d2 + (arrayOfByte2[a(i5, i2, 0) * n + a(i4, i1, 0)] & 0xFF) * d1 * d2) & 0xFF);
    } 
    return new ah(new am(new u(arrayOfByte1, j, i, 0, 0, j, i, false)));
  }
  
  public static ah a(boolean paramBoolean, ah paramah, float paramFloat) {
    byte[] arrayOfByte;
    if (paramFloat == 1.0F)
      return paramah; 
    int j = paramah.b();
    int m = paramah.a();
    int i = (int)(m / paramFloat);
    int k = (int)(j / paramFloat);
    if (paramBoolean) {
      arrayOfByte = LoadOpencvJNIUtil.imageResizeLiteSo(paramah.e(), j, m, k, i);
    } else {
      arrayOfByte = LoadOpencvJNIUtil.opencvImageResize(arrayOfByte.e(), j, m, k, i);
    } 
    return new ah(new am(new u(arrayOfByte, i, k, 0, 0, i, k, false)));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\o.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */