package com.huawei.hianalytics.mn.rs;

import android.content.Context;
import com.huawei.hianalytics.mn.no.b.op;

public final class mn {
  private static final String[] mn = new String[] { "ABTesting", "_default_config_tag", "_openness_config_tag", "_hms_config_tag" };
  
  private static mn no = null;
  
  private static final Object op = new Object();
  
  private Context pq;
  
  public static mn mn() {
    if (no == null)
      op(); 
    return no;
  }
  
  private static void op() {
    // Byte code:
    //   0: ldc com/huawei/hianalytics/mn/rs/mn
    //   2: monitorenter
    //   3: getstatic com/huawei/hianalytics/mn/rs/mn.no : Lcom/huawei/hianalytics/mn/rs/mn;
    //   6: ifnonnull -> 21
    //   9: new com/huawei/hianalytics/mn/rs/mn
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/huawei/hianalytics/mn/rs/mn.no : Lcom/huawei/hianalytics/mn/rs/mn;
    //   21: ldc com/huawei/hianalytics/mn/rs/mn
    //   23: monitorexit
    //   24: return
    //   25: astore_0
    //   26: ldc com/huawei/hianalytics/mn/rs/mn
    //   28: monitorexit
    //   29: aload_0
    //   30: athrow
    // Exception table:
    //   from	to	target	type
    //   3	21	25	finally
  }
  
  public final void mn(Context paramContext) {
    synchronized (op) {
      if (this.pq != null) {
        com.huawei.hianalytics.mn.no.qr.mn.op("HiAnalyticsDataManager", "DataManager already initialized.");
        return;
      } 
      this.pq = paramContext;
      com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().mn(this.pq);
      com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().st(paramContext.getPackageName());
      com.huawei.hianalytics.mn.op.no.mn.mn().mn(paramContext);
      return;
    } 
  }
  
  public final void mn(String paramString) {
    if (this.pq == null) {
      com.huawei.hianalytics.mn.no.qr.mn.op("HiAnalyticsDataManager", "clearDataByTag() sdk is not init");
      return;
    } 
    com.huawei.hianalytics.mn.no.qr.mn.no("HiAnalyticsDataManager", "HiAnalyticsDataManager.clearDataByTag(String appid) is execute.");
    com.huawei.hianalytics.mn.no.uv.mn.op(this.pq, paramString);
  }
  
  public final void no() {
    com.huawei.hianalytics.mn.no.qr.mn.no("HiAnalyticsDataManager", "clearCachedData() is execute.");
    if (this.pq == null) {
      com.huawei.hianalytics.mn.no.qr.mn.op("HiAnalyticsDataManager", "clearCachedData() sdk is not init");
      return;
    } 
    com.huawei.hianalytics.mn.no.qr.mn.no("HiAnalyticsDataManager", "HiAnalyticsDataManager.clearCachedData() is execute.");
    com.huawei.hianalytics.mn.no.uv.mn.mn(this.pq, "stat_v2_1", new String[0]);
    com.huawei.hianalytics.mn.no.uv.mn.mn(this.pq, "cached_v2_1", new String[0]);
  }
  
  public final void no(String paramString) {
    com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsDataManager.setAppid(String appid) is execute.");
    Context context = this.pq;
    if (context == null) {
      com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "sdk is not init");
      return;
    } 
    paramString = op.mn("appID", paramString, "[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}", context.getPackageName());
    com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().tu(paramString);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\rs\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */