package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;

public abstract class BitmapTransformation implements Transformation<Bitmap> {
  protected abstract Bitmap transform(BitmapPool paramBitmapPool, Bitmap paramBitmap, int paramInt1, int paramInt2);
  
  public final Resource<Bitmap> transform(Context paramContext, Resource<Bitmap> paramResource, int paramInt1, int paramInt2) {
    if (Util.isValidDimensions(paramInt1, paramInt2)) {
      BitmapPool bitmapPool = Glide.get(paramContext).getBitmapPool();
      Bitmap bitmap2 = (Bitmap)paramResource.get();
      int i = paramInt1;
      if (paramInt1 == Integer.MIN_VALUE)
        i = bitmap2.getWidth(); 
      paramInt1 = paramInt2;
      if (paramInt2 == Integer.MIN_VALUE)
        paramInt1 = bitmap2.getHeight(); 
      Bitmap bitmap1 = transform(bitmapPool, bitmap2, i, paramInt1);
      if (!bitmap2.equals(bitmap1))
        paramResource = BitmapResource.obtain(bitmap1, bitmapPool); 
      return paramResource;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Cannot apply transformation on width: ");
    stringBuilder.append(paramInt1);
    stringBuilder.append(" or height: ");
    stringBuilder.append(paramInt2);
    stringBuilder.append(" less than or equal to zero and not Target.SIZE_ORIGINAL");
    throw new IllegalArgumentException(stringBuilder.toString());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\resource\bitmap\BitmapTransformation.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */