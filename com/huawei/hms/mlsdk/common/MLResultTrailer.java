package com.huawei.hms.mlsdk.common;

public class MLResultTrailer<T> {
  public void completeCallback() {}
  
  public void lostCallback(MLAnalyzer.Result<T> paramResult) {}
  
  public void objectCreateCallback(int paramInt, T paramT) {}
  
  public void objectUpdateCallback(MLAnalyzer.Result<T> paramResult, T paramT) {}
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\MLResultTrailer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */