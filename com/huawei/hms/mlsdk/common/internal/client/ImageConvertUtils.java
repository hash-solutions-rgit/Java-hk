package com.huawei.hms.mlsdk.common.internal.client;

import android.graphics.Bitmap;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class ImageConvertUtils {
  public static final int INDEX_PLANE_U = 1;
  
  public static final int INDEX_PLANE_V = 2;
  
  public static final int INDEX_PLANE_Y = 0;
  
  public static final int YUV_FORMAT_I420 = 1;
  
  public static final int YUV_FORMAT_NV21 = 2;
  
  private static final ImageConvertUtils instance = new ImageConvertUtils();
  
  private static byte[] argbToNv21(int[] paramArrayOfint, int paramInt1, int paramInt2) {
    int i = paramInt1 * paramInt2;
    int j = i * 3 / 2;
    byte[] arrayOfByte = new byte[j];
    byte b1 = 0;
    byte b2 = 0;
    byte b3 = b2;
    while (b1 < paramInt2) {
      byte b = 0;
      while (b < paramInt1) {
        int n = (paramArrayOfint[b3] & 0xFF0000) >> 16;
        int k = (paramArrayOfint[b3] & 0xFF00) >> 8;
        int m = paramArrayOfint[b3];
        char c = 'ÿ';
        int i2 = m & 0xFF;
        int i1 = (n * 66 + k * 129 + i2 * 25 + 128 >> 8) + 16;
        m = (n * -38 - k * 74 + i2 * 112 + 128 >> 8) + 128;
        n = (n * 112 - k * 94 - i2 * 18 + 128 >> 8) + 128;
        if (i1 < 0) {
          k = 0;
        } else {
          k = i1;
          if (i1 > 255)
            k = 255; 
        } 
        arrayOfByte[b2] = (byte)k;
        k = i;
        if (b1 % 2 == 0) {
          k = i;
          if (b3 % 2 == 0) {
            k = i;
            if (i < j - 2) {
              i1 = i + 1;
              if (n < 0) {
                k = 0;
              } else {
                k = n;
                if (n > 255)
                  k = 255; 
              } 
              arrayOfByte[i] = (byte)k;
              i = i1 + 1;
              if (m < 0) {
                k = 0;
              } else if (m > 255) {
                k = c;
              } else {
                k = m;
              } 
              arrayOfByte[i1] = (byte)k;
              k = i;
            } 
          } 
        } 
        b3++;
        b++;
        b2++;
        i = k;
      } 
      b1++;
    } 
    return arrayOfByte;
  }
  
  public static byte[] bitmap2Jpeg(Bitmap paramBitmap, int paramInt) {
    try {
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
      this();
      try {
        paramBitmap.compress(Bitmap.CompressFormat.JPEG, paramInt, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
      } finally {
        Exception exception = null;
      } 
    } catch (IOException iOException) {
      return new byte[0];
    } 
  }
  
  public static byte[] bitmapToNv21(Bitmap paramBitmap, int paramInt1, int paramInt2) {
    if (paramBitmap != null && paramBitmap.getWidth() >= paramInt1 && paramBitmap.getHeight() >= paramInt2) {
      int[] arrayOfInt = new int[paramInt1 * paramInt2];
      paramBitmap.getPixels(arrayOfInt, 0, paramInt1, 0, 0, paramInt1, paramInt2);
      return argbToNv21(arrayOfInt, paramInt1, paramInt2);
    } 
    return new byte[0];
  }
  
  public static byte[] buffer2Byte(ByteBuffer paramByteBuffer) {
    paramByteBuffer.rewind();
    int i = paramByteBuffer.limit();
    byte[] arrayOfByte = new byte[i];
    paramByteBuffer.get(arrayOfByte, 0, i);
    return arrayOfByte;
  }
  
  public static byte[] byteToNv21(byte[] paramArrayOfbyte) {
    int k = paramArrayOfbyte.length;
    int i = k * 2 / 3;
    int j = k / 6;
    byte[] arrayOfByte = new byte[k];
    byte b = 0;
    System.arraycopy(paramArrayOfbyte, 0, arrayOfByte, 0, i);
    while (b < k - i) {
      if (b % 2 == 0) {
        arrayOfByte[i + b] = paramArrayOfbyte[b / 2 + i];
      } else {
        arrayOfByte[i + b] = paramArrayOfbyte[i + j + b / 2];
      } 
      b++;
    } 
    return arrayOfByte;
  }
  
  private static void checkFormat(Image paramImage, int paramInt) {
    if (paramInt == 1 || paramInt == 2) {
      if (isImageFormatSupported(paramImage))
        return; 
      StringBuilder stringBuilder = new StringBuilder("can't convert Image to byte array, format ");
      stringBuilder.append(paramImage.getFormat());
      throw new RuntimeException(stringBuilder.toString());
    } 
    throw new IllegalArgumentException("only support YUV_FORMAT_I420 and YUV_FORMAT_NV21");
  }
  
  private static int getChannelOffset(int paramInt1, int paramInt2, int paramInt3) {
    if (paramInt1 != 0) {
      if (paramInt1 != 1) {
        paramInt1 = paramInt3;
        if (paramInt2 == 1)
          paramInt1 = (int)(paramInt3 * 1.25D); 
      } else if (paramInt2 == 1) {
        paramInt1 = paramInt3;
      } else {
        paramInt1 = paramInt3 + 1;
      } 
    } else {
      paramInt1 = 0;
    } 
    return paramInt1;
  }
  
  public static byte[] getDataFromImage(Image paramImage, int paramInt) {
    checkFormat(paramImage, paramInt);
    Rect rect2 = paramImage.getCropRect();
    int i = paramImage.getFormat();
    int j = rect2.width();
    int m = rect2.height();
    Image.Plane[] arrayOfPlane = paramImage.getPlanes();
    int k = j * m;
    byte[] arrayOfByte1 = new byte[ImageFormat.getBitsPerPixel(i) * k / 8];
    byte[] arrayOfByte2 = new byte[arrayOfPlane[0].getRowStride()];
    byte b = 0;
    Rect rect1 = rect2;
    while (b < arrayOfPlane.length) {
      ByteBuffer byteBuffer = arrayOfPlane[b].getBuffer();
      int i2 = arrayOfPlane[b].getRowStride();
      int i3 = arrayOfPlane[b].getPixelStride();
      int n = getChannelOffset(b, paramInt, k);
      int i4 = getOutputStride(b, paramInt);
      if (b == 0) {
        i = 0;
      } else {
        i = 1;
      } 
      int i1 = j >> i;
      int i5 = m >> i;
      byteBuffer.position((rect1.top >> i) * i2 + (rect1.left >> i) * i3);
      byte b1 = 0;
      for (i = n; b1 < i5; i = n) {
        int i6;
        if (i3 != 1 || i4 != 1) {
          int i7 = (i1 - 1) * i3 + 1;
          byte b2 = 0;
          byteBuffer.get(arrayOfByte2, 0, i7);
          while (true) {
            i6 = i7;
            n = i;
            if (b2 < i1) {
              arrayOfByte1[i] = arrayOfByte2[b2 * i3];
              i += i4;
              b2++;
              continue;
            } 
            break;
          } 
        } else {
          byteBuffer.get(arrayOfByte1, i, i1);
          n = i + i1;
          i6 = i1;
        } 
        if (b1 < i5 - 1)
          byteBuffer.position(byteBuffer.position() + i2 - i6); 
        b1++;
      } 
      b++;
    } 
    return arrayOfByte1;
  }
  
  public static ImageConvertUtils getInstance() {
    return instance;
  }
  
  private static int getOutputStride(int paramInt1, int paramInt2) {
    return (paramInt1 == 0) ? 1 : ((paramInt2 == 1) ? 1 : 2);
  }
  
  private static boolean isImageFormatSupported(Image paramImage) {
    int i = paramImage.getFormat();
    return (i == 35 || i == 17 || i == 842094169);
  }
  
  public static byte[] nv21ToGray(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
    paramInt1 *= paramInt2;
    paramInt2 = paramInt1 / 2;
    byte[] arrayOfByte = new byte[paramInt2];
    Arrays.fill(arrayOfByte, -128);
    System.arraycopy(arrayOfByte, 0, paramArrayOfbyte, paramInt1, paramInt2);
    return paramArrayOfbyte;
  }
  
  public static byte[] nv21ToJpeg(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
    try {
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
      this();
      try {
        YuvImage yuvImage = new YuvImage();
        this(paramArrayOfbyte, 17, paramInt1, paramInt2, null);
        Rect rect = new Rect();
        this(0, 0, paramInt1, paramInt2);
        yuvImage.compressToJpeg(rect, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
      } finally {
        Exception exception = null;
      } 
    } catch (IOException iOException) {
      return new byte[0];
    } 
  }
  
  public static byte[] yuv2Buffer(Image paramImage) {
    Image.Plane[] arrayOfPlane = paramImage.getPlanes();
    ByteBuffer byteBuffer1 = arrayOfPlane[0].getBuffer();
    ByteBuffer byteBuffer2 = arrayOfPlane[1].getBuffer();
    ByteBuffer byteBuffer3 = arrayOfPlane[2].getBuffer();
    int j = byteBuffer1.remaining();
    int i = byteBuffer2.remaining();
    int k = byteBuffer3.remaining();
    int m = j + i + k;
    byte[] arrayOfByte = new byte[m];
    byteBuffer1.get(arrayOfByte, 0, j);
    byteBuffer3.get(arrayOfByte, j, k);
    byteBuffer2.get(arrayOfByte, m - i, i);
    return arrayOfByte;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\internal\client\ImageConvertUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */