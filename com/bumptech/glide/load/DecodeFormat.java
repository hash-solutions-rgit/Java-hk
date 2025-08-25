package com.bumptech.glide.load;

public enum DecodeFormat {
  PREFER_ARGB_8888, PREFER_RGB_565;
  
  private static final DecodeFormat[] $VALUES;
  
  public static final DecodeFormat DEFAULT;
  
  static {
    DecodeFormat decodeFormat2 = new DecodeFormat("PREFER_ARGB_8888", 0);
    PREFER_ARGB_8888 = decodeFormat2;
    DecodeFormat decodeFormat1 = new DecodeFormat("PREFER_RGB_565", 1);
    PREFER_RGB_565 = decodeFormat1;
    $VALUES = new DecodeFormat[] { decodeFormat2, decodeFormat1 };
    DEFAULT = decodeFormat2;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\DecodeFormat.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */