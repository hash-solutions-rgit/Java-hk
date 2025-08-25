package com.huawei.hms.mlkit.common.ha;

import android.content.Context;
import com.huawei.hianalytics.scankit.HiAnalytics;
import com.huawei.hianalytics.scankit.HiAnalyticsConf;
import com.huawei.hianalytics.scankit.HiAnalyticsTools;
import java.util.LinkedHashMap;
import java.util.List;

public final class c {
  public static volatile c a = new c();
  
  public static void a() {
    HiAnalytics.onReport();
  }
  
  public static void a(String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    HiAnalytics.onEvent(0, paramString, paramLinkedHashMap);
    HiAnalytics.onEvent(1, paramString, paramLinkedHashMap);
  }
  
  public static boolean a(Context paramContext, List<String> paramList) {
    if (paramContext == null || paramList.isEmpty()) {
      b.c("HaLogExecutor", "HianalyticsLogExecutor executeInitialize failed, context or haServiceUrls is empty.");
      return false;
    } 
    HiAnalyticsTools.enableLog();
    (new HiAnalyticsConf.Builder(paramContext)).setEnableImei(false).setEnableUUID(false).setCollectURL(0, paramList.get(0)).setCollectURL(1, paramList.get(0)).create();
    b.a("HaLogExecutor", "HianalyticsLogExecutor executeInitialize init success");
    return true;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlkit\common\ha\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */