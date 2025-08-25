package com.huawei.hms.scankit.util;

public class LoadOpencvJNIUtil {
  private static final String TAG = "LoadOpencvJNIUtil";
  
  public static byte[] adaptivebinary(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
    if (paramArrayOfbyte != null) {
      paramArrayOfbyte = OpencvJNI.adaptivebinary(paramArrayOfbyte, paramInt1, paramInt2);
    } else {
      paramArrayOfbyte = null;
    } 
    return paramArrayOfbyte;
  }
  
  public static byte[] imageResizeLiteSo(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    if (paramArrayOfbyte != null) {
      paramArrayOfbyte = OpencvJNI.imageResizeLiteSo(paramArrayOfbyte, paramInt1, paramInt2, paramInt3, paramInt4);
    } else {
      paramArrayOfbyte = null;
    } 
    return paramArrayOfbyte;
  }
  
  public static byte[] imageRotateLiteSo(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, int paramInt4, float paramFloat) {
    if (paramArrayOfbyte != null) {
      paramArrayOfbyte = OpencvJNI.imageRotateLiteSo(paramArrayOfbyte, paramInt1, paramInt2, paramInt3, paramInt4, paramFloat);
    } else {
      paramArrayOfbyte = null;
    } 
    return paramArrayOfbyte;
  }
  
  public static float[] multiBarcodeDetect(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean) {
    if (paramArrayOfbyte != null) {
      float[] arrayOfFloat = OpencvJNI.multiBarcodeDetect(paramArrayOfbyte, paramInt1, paramInt2, paramInt3, paramBoolean);
    } else {
      paramArrayOfbyte = null;
    } 
    return (float[])paramArrayOfbyte;
  }
  
  public static float[] multiBarcodeDetectLiteSo(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
    if (paramArrayOfbyte != null) {
      float[] arrayOfFloat = OpencvJNI.multiBarcodeDetectLiteSo(paramArrayOfbyte, paramInt1, paramInt2);
    } else {
      paramArrayOfbyte = null;
    } 
    return (float[])paramArrayOfbyte;
  }
  
  public static byte[] opencvImageResize(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    if (paramArrayOfbyte != null) {
      paramArrayOfbyte = OpencvJNI.opencvImageResize(paramArrayOfbyte, paramInt1, paramInt2, paramInt3, paramInt4);
    } else {
      paramArrayOfbyte = null;
    } 
    return paramArrayOfbyte;
  }
  
  public static byte[] opencvRotate(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, int paramInt4, float paramFloat) {
    if (paramArrayOfbyte != null) {
      paramArrayOfbyte = OpencvJNI.opencvRotate(paramArrayOfbyte, paramInt1, paramInt2, paramInt3, paramInt4, paramFloat);
    } else {
      paramArrayOfbyte = null;
    } 
    return paramArrayOfbyte;
  }
  
  public static byte[] rotateImage(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int[] paramArrayOfint, double paramDouble1, double paramDouble2) {
    if (paramArrayOfbyte != null && paramArrayOfint != null) {
      paramArrayOfbyte = OpencvJNI.rotateImage(paramArrayOfbyte, paramInt1, paramInt2, paramArrayOfint, paramDouble1, paramDouble2);
    } else {
      paramArrayOfbyte = null;
    } 
    return paramArrayOfbyte;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scanki\\util\LoadOpencvJNIUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */