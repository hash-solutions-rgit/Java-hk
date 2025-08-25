package com.huawei.hms.ml.scan;

import com.huawei.hms.scankit.util.b;

public class HmsScanAnalyzerOptions {
  public final int mode;
  
  public final boolean photoMode;
  
  private HmsScanAnalyzerOptions(int paramInt, boolean paramBoolean) {
    this.mode = paramInt;
    this.photoMode = paramBoolean;
  }
  
  public boolean equals(Object paramObject) {
    return false;
  }
  
  public int hashCode() {
    return 0;
  }
  
  public static class Creator {
    private boolean photoMode = false;
    
    private int type = 0;
    
    public HmsScanAnalyzerOptions create() {
      return new HmsScanAnalyzerOptions(this.type, this.photoMode);
    }
    
    public Creator setHmsScanTypes(int param1Int, int... param1VarArgs) {
      param1Int = b.a(param1Int);
      this.type = param1Int;
      if (param1VarArgs != null && param1VarArgs.length > 0) {
        this.type = b.b(param1Int);
        int i = param1VarArgs.length;
        for (param1Int = 0; param1Int < i; param1Int++)
          this.type = b.b(param1VarArgs[param1Int]) | this.type; 
      } 
      return this;
    }
    
    public Creator setPhotoMode(boolean param1Boolean) {
      this.photoMode = param1Boolean;
      return this;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\scan\HmsScanAnalyzerOptions.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */