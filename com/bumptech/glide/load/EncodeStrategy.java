package com.bumptech.glide.load;

public enum EncodeStrategy {
  NONE, SOURCE, TRANSFORMED;
  
  private static final EncodeStrategy[] $VALUES;
  
  static {
    EncodeStrategy encodeStrategy1 = new EncodeStrategy("SOURCE", 0);
    SOURCE = encodeStrategy1;
    EncodeStrategy encodeStrategy2 = new EncodeStrategy("TRANSFORMED", 1);
    TRANSFORMED = encodeStrategy2;
    EncodeStrategy encodeStrategy3 = new EncodeStrategy("NONE", 2);
    NONE = encodeStrategy3;
    $VALUES = new EncodeStrategy[] { encodeStrategy1, encodeStrategy2, encodeStrategy3 };
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\load\EncodeStrategy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */