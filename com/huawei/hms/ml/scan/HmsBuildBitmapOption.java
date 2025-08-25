package com.huawei.hms.ml.scan;

public class HmsBuildBitmapOption {
  public static final String TYPE_BUILD_BITMAP_BACKCOLOR = "BitmapBackColor";
  
  public static final String TYPE_BUILD_BITMAP_COLOR = "BitmapColor";
  
  public static final String TYPE_BUILD_BITMAP_CONTENT = "BitmapContent";
  
  public static final String TYPE_BUILD_BITMAP_FOTMAT = "BitmapFormat";
  
  public static final String TYPE_BUILD_BITMAP_HEIGHT = "BitmapHeight";
  
  public static final String TYPE_BUILD_BITMAP_MARGIN = "BitmapMargin";
  
  public static final String TYPE_BUILD_BITMAP_WIDTH = "BitmapWidth";
  
  public final ErrorCorrectionLevel QRErrorCorrection;
  
  public final int bimapColor;
  
  public final int bitmapBackgroundColor;
  
  public final int margin;
  
  private HmsBuildBitmapOption(int paramInt1, int paramInt2, int paramInt3, ErrorCorrectionLevel paramErrorCorrectionLevel) {
    this.margin = paramInt1;
    this.bitmapBackgroundColor = paramInt3;
    this.bimapColor = paramInt2;
    this.QRErrorCorrection = paramErrorCorrectionLevel;
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("{");
    stringBuilder.append("margin:");
    stringBuilder.append(this.margin);
    stringBuilder.append(";");
    stringBuilder.append("bitmapBackgroundColor:");
    stringBuilder.append(this.bitmapBackgroundColor);
    stringBuilder.append(";");
    stringBuilder.append("bimapColor:");
    stringBuilder.append(this.bimapColor);
    stringBuilder.append("}");
    return stringBuilder.toString();
  }
  
  public static class Creator {
    private HmsBuildBitmapOption.ErrorCorrectionLevel QRErrorCorrection = HmsBuildBitmapOption.ErrorCorrectionLevel.L;
    
    private int bimapBackgroundColor = -1;
    
    private int bimapColor = -1;
    
    private int margin = 1;
    
    public HmsBuildBitmapOption create() {
      return new HmsBuildBitmapOption(this.margin, this.bimapColor, this.bimapBackgroundColor, this.QRErrorCorrection);
    }
    
    public Creator setBitmapBackgroundColor(int param1Int) {
      this.bimapBackgroundColor = param1Int;
      return this;
    }
    
    public Creator setBitmapColor(int param1Int) {
      this.bimapColor = param1Int;
      return this;
    }
    
    public Creator setBitmapMargin(int param1Int) {
      this.margin = param1Int;
      return this;
    }
    
    public Creator setQRErrorCorrection(HmsBuildBitmapOption.ErrorCorrectionLevel param1ErrorCorrectionLevel) {
      this.QRErrorCorrection = param1ErrorCorrectionLevel;
      return this;
    }
  }
  
  public enum ErrorCorrectionLevel {
    H, L, M, Q;
    
    private static final ErrorCorrectionLevel[] $VALUES;
    
    public final String value;
    
    static {
      ErrorCorrectionLevel errorCorrectionLevel1 = new ErrorCorrectionLevel("L", 0, "L");
      L = errorCorrectionLevel1;
      ErrorCorrectionLevel errorCorrectionLevel3 = new ErrorCorrectionLevel("M", 1, "M");
      M = errorCorrectionLevel3;
      ErrorCorrectionLevel errorCorrectionLevel2 = new ErrorCorrectionLevel("Q", 2, "Q");
      Q = errorCorrectionLevel2;
      ErrorCorrectionLevel errorCorrectionLevel4 = new ErrorCorrectionLevel("H", 3, "H");
      H = errorCorrectionLevel4;
      $VALUES = new ErrorCorrectionLevel[] { errorCorrectionLevel1, errorCorrectionLevel3, errorCorrectionLevel2, errorCorrectionLevel4 };
    }
    
    ErrorCorrectionLevel(String param1String1) {
      this.value = param1String1;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\scan\HmsBuildBitmapOption.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */