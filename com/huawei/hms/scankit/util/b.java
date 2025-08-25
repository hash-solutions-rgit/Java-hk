package com.huawei.hms.scankit.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.util.Log;
import com.huawei.hms.ml.scan.HmsScan;

public class b {
  public static int a(int paramInt) {
    int k = 0;
    int j = 0;
    int i = k;
    if (paramInt > 0)
      if (paramInt >= 8192) {
        i = k;
      } else {
        if ((paramInt - 1 & paramInt) == 0)
          return paramInt; 
        i = j;
        if ((HmsScan.AZTEC_SCAN_TYPE & paramInt) != 0)
          i = 0x0 | b(HmsScan.AZTEC_SCAN_TYPE); 
        j = i;
        if ((HmsScan.CODABAR_SCAN_TYPE & paramInt) != 0)
          j = i | b(HmsScan.CODABAR_SCAN_TYPE); 
        i = j;
        if ((HmsScan.CODE39_SCAN_TYPE & paramInt) != 0)
          i = j | b(HmsScan.CODE39_SCAN_TYPE); 
        j = i;
        if ((HmsScan.CODE93_SCAN_TYPE & paramInt) != 0)
          j = i | b(HmsScan.CODE93_SCAN_TYPE); 
        k = j;
        if ((HmsScan.CODE128_SCAN_TYPE & paramInt) != 0)
          k = j | b(HmsScan.CODE128_SCAN_TYPE); 
        i = k;
        if ((HmsScan.DATAMATRIX_SCAN_TYPE & paramInt) != 0)
          i = k | b(HmsScan.DATAMATRIX_SCAN_TYPE); 
        k = i;
        if ((HmsScan.EAN8_SCAN_TYPE & paramInt) != 0)
          k = i | b(HmsScan.EAN8_SCAN_TYPE); 
        j = k;
        if ((HmsScan.EAN13_SCAN_TYPE & paramInt) != 0)
          j = k | b(HmsScan.EAN13_SCAN_TYPE); 
        i = j;
        if ((HmsScan.QRCODE_SCAN_TYPE & paramInt) != 0)
          i = j | b(HmsScan.QRCODE_SCAN_TYPE); 
        j = i;
        if ((HmsScan.ITF14_SCAN_TYPE & paramInt) != 0)
          j = i | b(HmsScan.ITF14_SCAN_TYPE); 
        i = j;
        if ((HmsScan.PDF417_SCAN_TYPE & paramInt) != 0)
          i = j | b(HmsScan.PDF417_SCAN_TYPE); 
        j = i;
        if ((HmsScan.UPCCODE_A_SCAN_TYPE & paramInt) != 0)
          j = i | b(HmsScan.UPCCODE_A_SCAN_TYPE); 
        i = j;
        if ((paramInt & HmsScan.UPCCODE_E_SCAN_TYPE) != 0)
          i = j | b(HmsScan.UPCCODE_E_SCAN_TYPE); 
      }  
    return i;
  }
  
  public static int a(Context paramContext, String paramString) {
    return (paramContext.checkPermission(paramString, Process.myPid(), Process.myUid()) == -1) ? -1 : 0;
  }
  
  public static Bitmap a(Bitmap paramBitmap, float paramFloat1, float paramFloat2) {
    if (paramFloat1 <= 0.0F || paramFloat2 <= 0.0F)
      return null; 
    float f2 = 1.0F / paramFloat1;
    float f1 = 1.0F / paramFloat2;
    int j = paramBitmap.getWidth();
    int i = paramBitmap.getHeight();
    int k = (int)(j * paramFloat1);
    int m = (int)(i * paramFloat2);
    int[] arrayOfInt2 = new int[j * i];
    paramBitmap.getPixels(arrayOfInt2, 0, j, 0, 0, j, i);
    int[] arrayOfInt1 = new int[k * m];
    for (i = 0; i < m; i++) {
      for (byte b1 = 0; b1 < k; b1++)
        arrayOfInt1[i * k + b1] = arrayOfInt2[(int)(i * f1) * j + (int)(b1 * f2)]; 
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("dstPixels:");
    stringBuilder.append(k);
    stringBuilder.append(" x ");
    stringBuilder.append(m);
    Log.d(">>>", stringBuilder.toString());
    Bitmap bitmap = Bitmap.createBitmap(k, m, Bitmap.Config.ARGB_8888);
    bitmap.setPixels(arrayOfInt1, 0, k, 0, 0, k, m);
    return bitmap;
  }
  
  public static Bitmap a(Bitmap paramBitmap, int paramInt1, int paramInt2) {
    return (paramBitmap.getWidth() <= 0 || paramBitmap.getHeight() <= 0) ? null : a(paramBitmap, paramInt1 / paramBitmap.getWidth(), paramInt2 / paramBitmap.getHeight());
  }
  
  public static boolean a(byte[] paramArrayOfbyte, int paramInt) {
    return (paramInt >= 0 && paramInt < paramArrayOfbyte.length);
  }
  
  public static boolean a(float[] paramArrayOffloat, int paramInt) {
    return (paramInt >= 0 && paramInt < paramArrayOffloat.length);
  }
  
  public static boolean a(int[] paramArrayOfint, int paramInt) {
    return (paramInt >= 0 && paramInt < paramArrayOfint.length);
  }
  
  public static boolean a(String[] paramArrayOfString, int paramInt) {
    return (paramInt >= 0 && paramInt < paramArrayOfString.length);
  }
  
  public static boolean a(byte[][] paramArrayOfbyte, int paramInt) {
    return (paramInt >= 0 && paramInt < paramArrayOfbyte.length);
  }
  
  public static boolean a(int[][] paramArrayOfint, int paramInt) {
    return (paramInt >= 0 && paramInt < paramArrayOfint.length);
  }
  
  public static HmsScan[] a(HmsScan[] paramArrayOfHmsScan) {
    if (paramArrayOfHmsScan != null && paramArrayOfHmsScan.length != 0)
      for (byte b1 = 0; b1 < paramArrayOfHmsScan.length; b1++) {
        if (paramArrayOfHmsScan[b1] != null)
          (paramArrayOfHmsScan[b1]).scanType = b((paramArrayOfHmsScan[b1]).scanType); 
      }  
    return paramArrayOfHmsScan;
  }
  
  public static int b(int paramInt) {
    if (paramInt == 0)
      return 0; 
    if (paramInt == HmsScan.QRCODE_SCAN_TYPE)
      return 256; 
    if (paramInt == HmsScan.AZTEC_SCAN_TYPE)
      return 4096; 
    if (paramInt == HmsScan.DATAMATRIX_SCAN_TYPE)
      return 16; 
    if (paramInt == HmsScan.PDF417_SCAN_TYPE)
      return 2048; 
    if (paramInt == HmsScan.CODE39_SCAN_TYPE)
      return 2; 
    if (paramInt == HmsScan.CODE93_SCAN_TYPE)
      return 4; 
    if (paramInt == HmsScan.CODE128_SCAN_TYPE)
      return 1; 
    if (paramInt == HmsScan.EAN13_SCAN_TYPE)
      return 32; 
    if (paramInt == HmsScan.EAN8_SCAN_TYPE)
      return 64; 
    if (paramInt == HmsScan.ITF14_SCAN_TYPE)
      return 128; 
    if (paramInt == HmsScan.UPCCODE_A_SCAN_TYPE)
      return 512; 
    if (paramInt == HmsScan.UPCCODE_E_SCAN_TYPE)
      return 1024; 
    int i = paramInt;
    if (paramInt == HmsScan.CODABAR_SCAN_TYPE)
      i = 8; 
    return i;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scanki\\util\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */