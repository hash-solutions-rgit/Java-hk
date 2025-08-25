package com.huawei.hms.framework.common.hianalytics;

import android.content.Context;
import android.provider.Settings;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hianalytics.v2.HiAnalytics;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;

public class HianalyticsHelper {
  private static final String EVENT_ID = "networkkit_restclient";
  
  private static final String HWID_HA_SERVICE_TAG = "hms_hwid";
  
  private static final String TAG = "HianalyticsHelper";
  
  private static final int TYPE_MAINTF = 1;
  
  private static final String USER_EXPERIENCE_INVOLVED = "user_experience_involved";
  
  private static final int USER_EXPERIENCE_ON = 1;
  
  private static volatile HianalyticsHelper instance;
  
  private HiAnalyticsInstance hInstance = null;
  
  private String haTag = "hms_hwid";
  
  private boolean hasHianalytics;
  
  private ExecutorService reportExecutor = ExecutorsUtils.newSingleThreadExecutor("report_ha");
  
  public static HianalyticsHelper getInstance() {
    // Byte code:
    //   0: getstatic com/huawei/hms/framework/common/hianalytics/HianalyticsHelper.instance : Lcom/huawei/hms/framework/common/hianalytics/HianalyticsHelper;
    //   3: ifnonnull -> 39
    //   6: ldc com/huawei/hms/framework/common/hianalytics/HianalyticsHelper
    //   8: monitorenter
    //   9: getstatic com/huawei/hms/framework/common/hianalytics/HianalyticsHelper.instance : Lcom/huawei/hms/framework/common/hianalytics/HianalyticsHelper;
    //   12: ifnonnull -> 27
    //   15: new com/huawei/hms/framework/common/hianalytics/HianalyticsHelper
    //   18: astore_0
    //   19: aload_0
    //   20: invokespecial <init> : ()V
    //   23: aload_0
    //   24: putstatic com/huawei/hms/framework/common/hianalytics/HianalyticsHelper.instance : Lcom/huawei/hms/framework/common/hianalytics/HianalyticsHelper;
    //   27: ldc com/huawei/hms/framework/common/hianalytics/HianalyticsHelper
    //   29: monitorexit
    //   30: goto -> 39
    //   33: astore_0
    //   34: ldc com/huawei/hms/framework/common/hianalytics/HianalyticsHelper
    //   36: monitorexit
    //   37: aload_0
    //   38: athrow
    //   39: getstatic com/huawei/hms/framework/common/hianalytics/HianalyticsHelper.instance : Lcom/huawei/hms/framework/common/hianalytics/HianalyticsHelper;
    //   42: areturn
    // Exception table:
    //   from	to	target	type
    //   9	27	33	finally
    //   27	30	33	finally
    //   34	37	33	finally
  }
  
  public ExecutorService getReportExecutor() {
    return this.reportExecutor;
  }
  
  public boolean isEnableReport(Context paramContext) {
    return !this.hasHianalytics ? false : isEnableReportNoSeed(paramContext);
  }
  
  public boolean isEnableReportNoSeed(Context paramContext) {
    boolean bool = this.hasHianalytics;
    boolean bool1 = false;
    if (!bool)
      return false; 
    if (paramContext == null)
      return false; 
    bool = bool1;
    if (Settings.Secure.getInt(paramContext.getContentResolver(), "user_experience_involved", -1) == 1) {
      if (HiAnalytics.getInitFlag())
        return true; 
      if (this.hInstance == null)
        this.hInstance = HiAnalyticsManager.getInstanceByTag(this.haTag); 
      bool = bool1;
      if (this.hInstance != null)
        bool = true; 
    } 
    return bool;
  }
  
  public void onEvent(LinkedHashMap<String, String> paramLinkedHashMap) {
    onEvent(paramLinkedHashMap, "networkkit_restclient");
  }
  
  public void onEvent(LinkedHashMap<String, String> paramLinkedHashMap, String paramString) {
    if (!this.hasHianalytics)
      return; 
    if (paramLinkedHashMap == null)
      return; 
    Logger.v("HianalyticsHelper", "data = %s", new Object[] { paramLinkedHashMap });
    if (HiAnalytics.getInitFlag()) {
      HiAnalytics.onEvent(1, paramString, paramLinkedHashMap);
    } else {
      HiAnalyticsInstance hiAnalyticsInstance = this.hInstance;
      if (hiAnalyticsInstance != null)
        hiAnalyticsInstance.onEvent(1, paramString, paramLinkedHashMap); 
    } 
  }
  
  public void setHaTag(String paramString) {
    this.haTag = paramString;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\common\hianalytics\HianalyticsHelper.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */