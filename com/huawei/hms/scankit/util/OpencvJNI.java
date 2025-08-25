package com.huawei.hms.scankit.util;

import com.huawei.hms.scankit.g;

public class OpencvJNI {
  static {
    a.b("OpencvJNI", "start load method");
    try {
      System.loadLibrary("scannative");
    } catch (UnsatisfiedLinkError unsatisfiedLinkError) {
      a.d("OpencvJNI", "UnsatisfiedLinkError");
      g.a(false);
    } 
  }
  
  public static native byte[] adaptivebinary(byte[] paramArrayOfbyte, int paramInt1, int paramInt2);
  
  public static native byte[] imageResizeLiteSo(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, int paramInt4);
  
  public static native byte[] imageRotateLiteSo(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, int paramInt4, float paramFloat);
  
  public static void init() {
    a.b("OpencvJNI", "init()");
  }
  
  public static native float[] multiBarcodeDetect(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean);
  
  public static native float[] multiBarcodeDetectLiteSo(byte[] paramArrayOfbyte, int paramInt1, int paramInt2);
  
  public static native byte[] opencvImageResize(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, int paramInt4);
  
  public static native byte[] opencvRotate(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, int paramInt4, float paramFloat);
  
  public static native byte[] rotateImage(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int[] paramArrayOfint, double paramDouble1, double paramDouble2);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scanki\\util\OpencvJNI.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */