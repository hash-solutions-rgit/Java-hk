package com.huawei.hms.ml.camera;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.huawei.hms.mlkit.common.ha.HianalyticsLog;
import com.huawei.hms.mlkit.common.ha.HianalyticsLogProvider;
import java.lang.ref.WeakReference;
import java.util.HashMap;

public final class h extends Thread {
  Handler a;
  
  private WeakReference<Context> b;
  
  public h(Context paramContext) {
    this.b = new WeakReference<Context>(paramContext);
  }
  
  public final void run() {
    Looper.prepare();
    this.a = new a(this.b);
    Looper.loop();
  }
  
  static final class a extends Handler {
    private boolean a = true;
    
    private WeakReference<Context> b;
    
    private HashMap<String, HianalyticsLog> c = new HashMap<String, HianalyticsLog>();
    
    public a(WeakReference<Context> param1WeakReference) {
      this.b = param1WeakReference;
    }
    
    private HianalyticsLog a(String param1String) {
      if (!HianalyticsLogProvider.getInstance().sdkForbiddenHiLog(this.b.get())) {
        Bundle bundle = (new a(this.b.get())).a();
        HianalyticsLog hianalyticsLog = HianalyticsLogProvider.getInstance().logBegin(this.b.get(), bundle).setModuleName(param1String).setApiName(param1String).setApkVersion("1.0.3.340");
      } else {
        param1String = null;
      } 
      return (HianalyticsLog)param1String;
    }
    
    private static void a(HianalyticsLog param1HianalyticsLog) {
      if (param1HianalyticsLog != null)
        HianalyticsLogProvider.getInstance().logEnd(param1HianalyticsLog); 
    }
    
    public final void handleMessage(Message param1Message) {
      HianalyticsLog hianalyticsLog;
      if (!this.a)
        return; 
      int i = param1Message.what;
      if (i == R.id.mlkit_camera_preview_ha_begin) {
        hianalyticsLog = a((String)param1Message.obj);
        this.c.put("preview", hianalyticsLog);
        return;
      } 
      if (i == R.id.mlkit_camera_preview_ha_end) {
        a(this.c.get("preview"));
        this.c.put("preview", null);
        return;
      } 
      if (i == R.id.mlkit_camera_picture_ha_begin) {
        hianalyticsLog = a((String)((Message)hianalyticsLog).obj);
        this.c.put("picture", hianalyticsLog);
        return;
      } 
      if (i == R.id.mlkit_camera_picture_ha_end) {
        a(this.c.get("picture"));
        this.c.put("picture", null);
        return;
      } 
      if (i == R.id.mlkit_camera_ha_quit) {
        this.a = false;
        Looper.myLooper().quit();
        return;
      } 
      Log.w("CameraManager", "HiAnalyticsThread::handleMessage unknown message");
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\camera\h.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */