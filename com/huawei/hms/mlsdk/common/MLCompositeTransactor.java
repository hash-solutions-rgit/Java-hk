package com.huawei.hms.mlsdk.common;

import android.util.SparseArray;
import java.util.HashSet;

public class MLCompositeTransactor<T> implements MLAnalyzer.MLTransactor<T> {
  private TrailerFactory<T> a;
  
  private SparseArray<MLTrailerEvent> b = new SparseArray();
  
  private int c = 3;
  
  private MLCompositeTransactor() {}
  
  private void a(MLAnalyzer.Result<T> paramResult) {
    SparseArray<T> sparseArray = paramResult.getAnalyseList();
    for (byte b = 0; b < sparseArray.size(); b++) {
      int i = sparseArray.keyAt(b);
      Object object = sparseArray.valueAt(b);
      if (object != null) {
        MLTrailerEvent mLTrailerEvent = (MLTrailerEvent)this.b.get(i);
        MLTrailerEvent.d(mLTrailerEvent);
        MLTrailerEvent.a(mLTrailerEvent).objectUpdateCallback(paramResult, (T)object);
      } 
    } 
  }
  
  public void destroy() {
    for (byte b = 0; b < this.b.size(); b++)
      MLTrailerEvent.a((MLTrailerEvent)this.b.valueAt(b)).completeCallback(); 
    this.b.clear();
  }
  
  public void transactResult(MLAnalyzer.Result<T> paramResult) {
    SparseArray<T> sparseArray2 = paramResult.getAnalyseList();
    int j = 0;
    int i;
    for (i = 0; i < sparseArray2.size(); i++) {
      int k = sparseArray2.keyAt(i);
      if (this.b.get(k) == null) {
        Object object = sparseArray2.valueAt(i);
        if (object != null) {
          MLTrailerEvent mLTrailerEvent = new MLTrailerEvent((byte)0);
          MLTrailerEvent.a(mLTrailerEvent, this.a.create((T)object));
          MLTrailerEvent.a(mLTrailerEvent).objectCreateCallback(k, object);
          this.b.append(k, mLTrailerEvent);
        } 
      } 
    } 
    SparseArray<T> sparseArray1 = paramResult.getAnalyseList();
    HashSet<Integer> hashSet = new HashSet();
    for (i = j; i < this.b.size(); i++) {
      j = this.b.keyAt(i);
      if (sparseArray1.get(j) == null) {
        MLTrailerEvent mLTrailerEvent = (MLTrailerEvent)this.b.valueAt(i);
        if (mLTrailerEvent != null) {
          MLTrailerEvent.b(mLTrailerEvent);
          if (MLTrailerEvent.c(mLTrailerEvent) < this.c) {
            MLTrailerEvent.a(mLTrailerEvent).lostCallback(paramResult);
          } else {
            MLTrailerEvent.a(mLTrailerEvent).completeCallback();
            hashSet.add(Integer.valueOf(j));
          } 
        } 
      } 
    } 
    for (Integer integer : hashSet)
      this.b.delete(integer.intValue()); 
    a(paramResult);
  }
  
  public static class Creator<T> {
    private MLCompositeTransactor<T> a;
    
    public Creator(MLCompositeTransactor.TrailerFactory<T> param1TrailerFactory) {
      MLCompositeTransactor<T> mLCompositeTransactor = new MLCompositeTransactor((byte)0);
      this.a = mLCompositeTransactor;
      if (param1TrailerFactory != null) {
        MLCompositeTransactor.a(mLCompositeTransactor, param1TrailerFactory);
        return;
      } 
      throw new IllegalArgumentException("No trailer factory supplied.");
    }
    
    public MLCompositeTransactor<T> create() {
      return this.a;
    }
    
    public Creator<T> setMaxFrameLostCount(int param1Int) {
      if (param1Int >= 0) {
        MLCompositeTransactor.a(this.a, param1Int);
        return this;
      } 
      throw new IllegalArgumentException("Invalid maxFrameLostCount ".concat(String.valueOf(param1Int)));
    }
  }
  
  class MLTrailerEvent {
    final MLCompositeTransactor a;
    
    private MLResultTrailer<T> b;
    
    private int c = 0;
    
    private MLTrailerEvent(MLCompositeTransactor this$0) {}
  }
  
  public static interface TrailerFactory<T> {
    MLResultTrailer<T> create(T param1T);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\MLCompositeTransactor.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */