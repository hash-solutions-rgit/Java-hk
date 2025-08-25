package com.huawei.hms.ml.scan;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.hmsscankit.ScanUtil;
import com.huawei.hms.mlsdk.common.MLAnalyzer;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.scankit.util.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class HmsScanAnalyzer extends MLAnalyzer<HmsScan> {
  private static final String TAG = "HmsScanAnalyzer";
  
  private Context mContext;
  
  private HmsScanAnalyzerOptions mlVisionScanDetectorOptions;
  
  public HmsScanAnalyzer() {
    if (AGConnectInstance.getInstance() != null) {
      this.mContext = AGConnectInstance.getInstance().getContext();
    } else {
      a.c("HmsScanAnalyzer", "AGConnectInstanceImpl contect is null");
    } 
  }
  
  private HmsScanAnalyzer(Context paramContext, HmsScanAnalyzerOptions paramHmsScanAnalyzerOptions) {
    this.mContext = paramContext;
    this.mlVisionScanDetectorOptions = paramHmsScanAnalyzerOptions;
  }
  
  public HmsScanAnalyzer(HmsScanAnalyzerOptions paramHmsScanAnalyzerOptions) {
    this.mContext = AGConnectInstance.getInstance().getContext();
    this.mlVisionScanDetectorOptions = paramHmsScanAnalyzerOptions;
  }
  
  public SparseArray<HmsScan> analyseFrame(MLFrame paramMLFrame) {
    if (paramMLFrame == null)
      return new SparseArray(); 
    HmsScan[] arrayOfHmsScan = ScanUtil.detectForHmsDector(this.mContext, paramMLFrame, this.mlVisionScanDetectorOptions);
    SparseArray<HmsScan> sparseArray = new SparseArray();
    for (byte b = 0; b < arrayOfHmsScan.length; b++) {
      HmsScan hmsScan = arrayOfHmsScan[b];
      if (hmsScan != null && !TextUtils.isEmpty(hmsScan.originalValue))
        sparseArray.append(hmsScan.originalValue.hashCode(), hmsScan); 
    } 
    return sparseArray;
  }
  
  public Task<List<HmsScan>> analyzInAsyn(final MLFrame frame) {
    return Tasks.callInBackground(new Callable<List<HmsScan>>() {
          final HmsScanAnalyzer this$0;
          
          final MLFrame val$frame;
          
          public List<HmsScan> call() throws Exception {
            if (frame == null)
              return null; 
            HmsScan[] arrayOfHmsScan = ScanUtil.detectForHmsDector(HmsScanAnalyzer.this.mContext, frame, HmsScanAnalyzer.this.mlVisionScanDetectorOptions);
            ArrayList<HmsScan> arrayList = new ArrayList();
            int i = arrayOfHmsScan.length;
            for (byte b = 0; b < i; b++) {
              HmsScan hmsScan = arrayOfHmsScan[b];
              if (hmsScan != null && !TextUtils.isEmpty(hmsScan.originalValue))
                arrayList.add(hmsScan); 
            } 
            return arrayList;
          }
        });
  }
  
  public void destory() throws IOException {
    destroy();
  }
  
  public boolean isAvailable() {
    return ScanUtil.isScanAvailable(this.mContext);
  }
  
  public static class Creator {
    private Context mContext = AGConnectInstance.getInstance().getContext();
    
    private HmsScanAnalyzerOptions mOptions;
    
    public Creator() {}
    
    public Creator(Context param1Context) {}
    
    public HmsScanAnalyzer create() {
      Context context = this.mContext;
      HmsScanAnalyzerOptions hmsScanAnalyzerOptions2 = this.mOptions;
      HmsScanAnalyzerOptions hmsScanAnalyzerOptions1 = hmsScanAnalyzerOptions2;
      if (hmsScanAnalyzerOptions2 == null)
        hmsScanAnalyzerOptions1 = (new HmsScanAnalyzerOptions.Creator()).setHmsScanTypes(0, new int[0]).create(); 
      return new HmsScanAnalyzer(context, hmsScanAnalyzerOptions1);
    }
    
    public Creator setHmsScanTypes(int param1Int, int... param1VarArgs) {
      this.mOptions = (new HmsScanAnalyzerOptions.Creator()).setHmsScanTypes(param1Int, param1VarArgs).create();
      return this;
    }
    
    public Creator setHmsScanTypes(HmsScanAnalyzerOptions param1HmsScanAnalyzerOptions) {
      if (param1HmsScanAnalyzerOptions == null) {
        this.mOptions = (new HmsScanAnalyzerOptions.Creator()).setHmsScanTypes(0, new int[0]).create();
      } else {
        this.mOptions = param1HmsScanAnalyzerOptions;
      } 
      return this;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\scan\HmsScanAnalyzer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */