package com.huawei.hms.mlsdk.common;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MLCompositeAnalyzer extends MLAnalyzer<Object> {
  private List<MLAnalyzer<? extends Object>> a = new ArrayList<MLAnalyzer<? extends Object>>();
  
  private MLCompositeAnalyzer() {}
  
  public SparseArray<Object> analyseFrame(MLFrame paramMLFrame) {
    SparseArray<Object> sparseArray = new SparseArray();
    Iterator<MLAnalyzer<? extends Object>> iterator = this.a.iterator();
    while (iterator.hasNext()) {
      SparseArray sparseArray1 = ((MLAnalyzer)iterator.next()).analyseFrame(paramMLFrame);
      byte b = 0;
      while (b < sparseArray1.size()) {
        int i = sparseArray1.keyAt(b);
        if (sparseArray.get(i) == null) {
          sparseArray.append(i, sparseArray1.valueAt(b));
          b++;
          continue;
        } 
        StringBuilder stringBuilder = new StringBuilder(105);
        stringBuilder.append("The analyse result of item id:");
        stringBuilder.append(i);
        stringBuilder.append(" already exists");
        throw new IllegalStateException(stringBuilder.toString());
      } 
    } 
    return sparseArray;
  }
  
  public void destroy() {
    Iterator<MLAnalyzer<? extends Object>> iterator = this.a.iterator();
    while (iterator.hasNext())
      ((MLAnalyzer)iterator.next()).destroy(); 
    this.a.clear();
    super.destroy();
  }
  
  public boolean isAvailable() {
    Iterator<MLAnalyzer<? extends Object>> iterator = this.a.iterator();
    while (true) {
      if (!iterator.hasNext())
        return true; 
      if (!((MLAnalyzer)iterator.next()).isAvailable())
        return false; 
    } 
  }
  
  public void obtainPicture(MLFrame paramMLFrame) {
    Iterator<MLAnalyzer<? extends Object>> iterator = this.a.iterator();
    while (iterator.hasNext())
      ((MLAnalyzer)iterator.next()).obtainPicture(paramMLFrame); 
  }
  
  public void setTransactor(MLAnalyzer.MLTransactor<Object> paramMLTransactor) {
    throw new UnsupportedOperationException("MultiDetector.setProcessor is not supported.  You should set a processor instance on each underlying detector instead.");
  }
  
  public static class Creator {
    private MLCompositeAnalyzer a = new MLCompositeAnalyzer((byte)0);
    
    public Creator add(MLAnalyzer<? extends Object> param1MLAnalyzer) {
      MLCompositeAnalyzer.a(this.a).add(param1MLAnalyzer);
      return this;
    }
    
    public MLCompositeAnalyzer create() {
      if (MLCompositeAnalyzer.a(this.a).size() != 0)
        return this.a; 
      throw new RuntimeException("Not any analyzer registed in MLCompositateAnalyzer.");
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\MLCompositeAnalyzer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */