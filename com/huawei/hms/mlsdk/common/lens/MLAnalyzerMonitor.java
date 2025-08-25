package com.huawei.hms.mlsdk.common.lens;

import android.hardware.Camera;
import com.huawei.hms.mlsdk.common.AnalyzerMonitor;
import com.huawei.hms.mlsdk.common.LensEngine;
import com.huawei.hms.mlsdk.common.internal.client.SmartLog;
import com.huawei.hms.mlsdk.common.internal.client.a.a;
import com.huawei.hms.mlsdk.common.internal.client.a.b;
import com.huawei.hms.mlsdk.common.internal.client.a.c;

public class MLAnalyzerMonitor implements AnalyzerMonitor {
  private static final String TAG = "LensAnalyzerMonitor";
  
  private LensEngine engine;
  
  public MLAnalyzerMonitor(LensEngine paramLensEngine) {
    this.engine = paramLensEngine;
  }
  
  public b receive(a parama) {
    if (parama instanceof c) {
      b b1;
      Camera.Parameters parameters = this.engine.getLens().getParameters();
      if (!parameters.isZoomSupported()) {
        SmartLog.w("LensAnalyzerMonitor", "Zoom is not supported on this device");
        b1 = new b();
        b1.a = "ZOOM_NOT_SUPPORT";
        b1.b = null;
        b1.c = null;
        return b1;
      } 
      int j = ((c)b1).a;
      int k = parameters.getMaxZoom();
      int i = j;
      if (j > k)
        i = k; 
      parameters.setZoom(i);
    } 
    b b = new b();
    b.a = "SUCCESS";
    b.b = null;
    b.c = null;
    return b;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\lens\MLAnalyzerMonitor.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */