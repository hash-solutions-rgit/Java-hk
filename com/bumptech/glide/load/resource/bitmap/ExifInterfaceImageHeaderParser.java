package com.bumptech.glide.load.resource.bitmap;

import android.media.ExifInterface;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class ExifInterfaceImageHeaderParser implements ImageHeaderParser {
  public int getOrientation(InputStream paramInputStream, ArrayPool paramArrayPool) throws IOException {
    int j = (new ExifInterface(paramInputStream)).getAttributeInt("Orientation", 1);
    int i = j;
    if (j == 0)
      i = -1; 
    return i;
  }
  
  public int getOrientation(ByteBuffer paramByteBuffer, ArrayPool paramArrayPool) throws IOException {
    return getOrientation(ByteBufferUtil.toStream(paramByteBuffer), paramArrayPool);
  }
  
  public ImageHeaderParser.ImageType getType(InputStream paramInputStream) throws IOException {
    return ImageHeaderParser.ImageType.UNKNOWN;
  }
  
  public ImageHeaderParser.ImageType getType(ByteBuffer paramByteBuffer) throws IOException {
    return ImageHeaderParser.ImageType.UNKNOWN;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\resource\bitmap\ExifInterfaceImageHeaderParser.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */