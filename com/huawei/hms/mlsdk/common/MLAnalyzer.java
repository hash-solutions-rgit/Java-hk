package com.huawei.hms.mlsdk.common;

import android.util.SparseArray;
import com.huawei.hms.mlsdk.common.internal.client.a.a;
import java.util.ArrayList;
import java.util.List;

public abstract class MLAnalyzer<T> {
  private List<AnalyzerMonitor> a = new ArrayList<AnalyzerMonitor>();
  
  private final Object b = new Object();
  
  private MLTransactor<T> c;
  
  public abstract SparseArray<T> analyseFrame(MLFrame paramMLFrame);
  
  public void destroy() {
    synchronized (this.b) {
      MLTransactor<T> mLTransactor = this.c;
      if (mLTransactor != null) {
        mLTransactor.destroy();
        this.c = null;
      } 
      return;
    } 
  }
  
  protected MLFrame.Property.Ext getFramePropertyExt(MLFrame paramMLFrame) {
    return (paramMLFrame == null || paramMLFrame.acquireProperty() == null) ? null : paramMLFrame.acquireProperty().getExt();
  }
  
  public boolean hasMonitorRegistered() {
    return !this.a.isEmpty();
  }
  
  public boolean isAvailable() {
    return true;
  }
  
  public void obtainPicture(MLFrame paramMLFrame) {
    synchronized (this.b) {
      if (this.c != null) {
        MLFrame.Property property = new MLFrame.Property();
        this(paramMLFrame.acquireProperty());
        property.resetWidthAndHeight();
        Result<T> result = new Result();
        this(analyseFrame(paramMLFrame), property, isAvailable());
        this.c.transactResult(result);
        return;
      } 
      IllegalStateException illegalStateException = new IllegalStateException();
      this("Transactor must be specified first to receive detection results.");
      throw illegalStateException;
    } 
  }
  
  public void postMonitorEvent(a parama) {
    for (AnalyzerMonitor analyzerMonitor : this.a) {
      if (analyzerMonitor != null)
        analyzerMonitor.receive(parama); 
    } 
  }
  
  public void registerMonitor(AnalyzerMonitor paramAnalyzerMonitor) {
    this.a.add(paramAnalyzerMonitor);
  }
  
  public void setTransactor(MLTransactor<T> paramMLTransactor) {
    synchronized (this.b) {
      this.c = paramMLTransactor;
      return;
    } 
  }
  
  public boolean traceItem(int paramInt) {
    return true;
  }
  
  public void unregisterMonitor(AnalyzerMonitor paramAnalyzerMonitor) {
    this.a.remove(paramAnalyzerMonitor);
  }
  
  public static interface MLTransactor<T> {
    void destroy();
    
    void transactResult(MLAnalyzer.Result<T> param1Result);
  }
  
  public static class Result<T> {
    private SparseArray<T> a;
    
    private MLFrame.Property b;
    
    private boolean c;
    
    public Result(SparseArray<T> param1SparseArray, MLFrame.Property param1Property, boolean param1Boolean) {
      this.a = param1SparseArray;
      this.b = param1Property;
      this.c = param1Boolean;
    }
    
    public SparseArray<T> getAnalyseList() {
      return this.a;
    }
    
    public MLFrame.Property getFrameProperty() {
      return this.b;
    }
    
    public boolean isAnalyzerAvaliable() {
      return this.c;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\MLAnalyzer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */