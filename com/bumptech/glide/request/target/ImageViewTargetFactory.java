package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

public class ImageViewTargetFactory {
  public <Z> ViewTarget<ImageView, Z> buildTarget(ImageView paramImageView, Class<Z> paramClass) {
    if (Bitmap.class.equals(paramClass))
      return new BitmapImageViewTarget(paramImageView); 
    if (Drawable.class.isAssignableFrom(paramClass))
      return new DrawableImageViewTarget(paramImageView); 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Unhandled class: ");
    stringBuilder.append(paramClass);
    stringBuilder.append(", try .as*(Class).transcode(ResourceTranscoder)");
    throw new IllegalArgumentException(stringBuilder.toString());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\request\target\ImageViewTargetFactory.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */