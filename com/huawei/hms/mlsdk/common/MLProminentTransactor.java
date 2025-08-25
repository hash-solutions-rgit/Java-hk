package com.huawei.hms.mlsdk.common;

import android.util.Log;
import android.util.SparseArray;

public abstract class MLProminentTransactor<T> implements MLAnalyzer.MLTransactor<T> {
  Object a;
  
  private MLAnalyzer<T> b;
  
  private MLResultTrailer<T> c;
  
  private int d = 3;
  
  private boolean e = false;
  
  private int f = 0;
  
  public MLProminentTransactor(MLAnalyzer<T> paramMLAnalyzer, MLResultTrailer<T> paramMLResultTrailer) {
    this.b = paramMLAnalyzer;
    this.c = paramMLResultTrailer;
  }
  
  public boolean compare(Object paramObject1, Object paramObject2) {
    return false;
  }
  
  public void destroy() {
    this.c.completeCallback();
  }
  
  public abstract int getSpecificTarget(MLAnalyzer.Result<T> paramResult);
  
  protected void setMaxFrameLostCount(int paramInt) {
    if (paramInt >= 0) {
      this.d = paramInt;
      return;
    } 
    throw new IllegalArgumentException("Invalid maxFrameLostCount: ".concat(String.valueOf(paramInt)));
  }
  
  public void transactResult(MLAnalyzer.Result<T> paramResult) {
    if (paramResult == null) {
      Log.w("ConcentrateTransactor", "transactResult() result is null.");
      return;
    } 
    SparseArray<T> sparseArray = paramResult.getAnalyseList();
    int i = sparseArray.size();
    Object object = null;
    if (i > 0) {
      this.f = 0;
      if (this.e) {
        Object object2;
        Object object3 = this.a;
        i = 0;
        while (true) {
          object2 = object;
          if (i < sparseArray.size()) {
            object2 = sparseArray.valueAt(i);
            if (compare(object3, object2))
              break; 
            i++;
            continue;
          } 
          break;
        } 
        if (object2 != null) {
          this.c.objectUpdateCallback(paramResult, (T)object2);
          return;
        } 
        this.c.completeCallback();
        this.e = false;
      } 
      i = getSpecificTarget(paramResult);
      Object object1 = sparseArray.get(i);
      if (object1 != null) {
        this.e = true;
        this.a = object1;
        this.b.traceItem(i);
        this.c.objectCreateCallback(i, (T)object1);
        this.c.objectUpdateCallback(paramResult, (T)object1);
      } 
      return;
    } 
    if (this.f != this.d) {
      this.c.lostCallback(paramResult);
    } else {
      this.c.completeCallback();
      this.e = false;
      this.a = null;
    } 
    this.f++;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\MLProminentTransactor.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */