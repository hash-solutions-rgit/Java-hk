package com.huawei.hms.mlsdk.common;

import android.os.SystemClock;
import android.util.SparseArray;
import com.huawei.hms.mlsdk.common.internal.client.a.a;
import com.huawei.hms.mlsdk.common.internal.client.a.c;

public abstract class ZoomableAnalyzer<T> extends MLAnalyzer<T> {
  private long a = 0L;
  
  private ZoomContext b = new ZoomContext(this);
  
  public boolean accept(MLFrame paramMLFrame) {
    int i;
    boolean bool = false;
    if (paramMLFrame == null)
      return false; 
    MLFrame.Property.Ext ext = getFramePropertyExt(paramMLFrame);
    if (ext == null) {
      i = 0;
    } else {
      i = ext.getZoom();
    } 
    synchronized (this.b) {
      boolean bool2 = this.b.isZooming();
      boolean bool1 = true;
      if (bool2) {
        boolean bool3;
        if (SystemClock.elapsedRealtime() - this.a > getZoomAcceptTimeout()) {
          bool3 = true;
        } else {
          bool3 = false;
        } 
        if (bool3)
          endZoom(); 
        bool1 = bool;
        if (i != this.b.getLastZoom())
          bool1 = true; 
      } 
      if (bool1) {
        if (!this.b.isZooming()) {
          this.b.setOriginZoom(i);
          this.b.setLastZoom(i);
          this.a = SystemClock.elapsedRealtime();
        } 
        ZoomContext zoomContext = this.b;
        int j = getFramePropertyExt(paramMLFrame).getMaxZoom();
        i = j;
        if (j == 0) {
          i = j;
          if (this.b.getMaxZoom() > 0)
            i = this.b.getMaxZoom(); 
        } 
        if (i > 0)
          this.b.setMaxZoom(i); 
        zoomContext.setMaxZoom(i);
      } 
      return bool1;
    } 
  }
  
  public void destroy() {
    super.destroy();
  }
  
  public abstract SparseArray<T> detect(MLFrame paramMLFrame);
  
  public void endZoom() {
    synchronized (this.b) {
      if (this.b.isZooming()) {
        c c = new c();
        this(this.b.getOriginZoom());
        postMonitorEvent((a)c);
        this.b.setZooming(false);
      } 
      return;
    } 
  }
  
  public int getZoomAcceptTimeout() {
    return 5000;
  }
  
  public boolean isZooming() {
    return this.b.isZooming();
  }
  
  public void startZoom(double paramDouble, int paramInt) {
    synchronized (this.b) {
      if (!this.b.isZooming()) {
        this.b.setZooming(true);
      } else {
        this.b.setLastZoom(paramInt);
      } 
      paramInt = this.b.getLastZoom();
      boolean bool = false;
      if (paramInt == 0 && paramDouble > 1.0D) {
        paramDouble--;
        paramInt = this.b.getMaxZoom();
      } else if (paramDouble > 0.0D) {
        paramInt = this.b.getLastZoom();
      } else {
        paramInt = 0;
        if (paramInt < 0)
          paramInt = bool; 
      } 
      paramInt = (int)(paramDouble * paramInt);
      if (paramInt < 0)
        paramInt = bool; 
    } 
  }
  
  final class ZoomContext {
    final ZoomableAnalyzer a;
    
    private int b = 0;
    
    private int c = 0;
    
    private int d = 0;
    
    private boolean e = false;
    
    public ZoomContext(ZoomableAnalyzer this$0) {}
    
    public final int getLastZoom() {
      return this.c;
    }
    
    public final int getMaxZoom() {
      return this.d;
    }
    
    public final int getOriginZoom() {
      return this.b;
    }
    
    public final boolean isZooming() {
      return this.e;
    }
    
    public final void setLastZoom(int param1Int) {
      this.c = param1Int;
    }
    
    public final void setMaxZoom(int param1Int) {
      this.d = param1Int;
    }
    
    public final void setOriginZoom(int param1Int) {
      this.b = param1Int;
    }
    
    public final void setZooming(boolean param1Boolean) {
      this.e = param1Boolean;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlsdk\common\ZoomableAnalyzer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */