package com.huawei.hms.mlkit.common.ha;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.huawei.hms.framework.common.SystemPropUtils;
import com.huawei.hms.framework.network.grs.GrsApi;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.UUID;

public class HianalyticsLogProvider {
  private static volatile boolean a = false;
  
  private static volatile boolean b = true;
  
  private static volatile Map<String, Long> d = new HashMap<String, Long>();
  
  private static Map<String, Timer> g = new HashMap<String, Timer>();
  
  private static volatile HianalyticsLogProvider j = new HianalyticsLogProvider();
  
  private String c = null;
  
  private Context e;
  
  private a f;
  
  private GrsBaseInfo h;
  
  private Map<String, Map<String, Long>> i = new HashMap<String, Map<String, Long>>();
  
  private void a(String paramString) {
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    Long long_ = Long.valueOf(0L);
    hashMap.put("allCnt", long_);
    this.i.put(paramString, hashMap);
    hashMap = new HashMap<Object, Object>();
    hashMap.put("failCnt", long_);
    this.i.put(paramString, hashMap);
    hashMap = new HashMap<Object, Object>();
    hashMap.put("costTimeAll", long_);
    this.i.put(paramString, hashMap);
  }
  
  private static boolean a(Context paramContext, String paramString) {
    try {
      paramContext.getPackageManager().getPackageInfo(paramString, 0);
      return true;
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      return false;
    } 
  }
  
  public static HianalyticsLogProvider getInstance() {
    return j;
  }
  
  public void initTimer(String paramString) {
    if (this.c == null)
      this.c = UUID.randomUUID().toString(); 
    if ((Timer)g.get(paramString) == null) {
      Timer timer = new Timer();
      timer.schedule(new e(), 0L, 5000L);
      g.put(paramString, timer);
      StringBuilder stringBuilder = new StringBuilder("init timer, timer=");
      stringBuilder.append(timer);
      stringBuilder.append(",moduleName=");
      stringBuilder.append(paramString);
      b.a("HaLogProvider", stringBuilder.toString());
    } 
    a(paramString);
  }
  
  public HianalyticsLog logBegin(Context paramContext, Bundle paramBundle) {
    this.e = paramContext;
    this.f = d.a(paramContext, paramBundle);
    HianalyticsLog hianalyticsLog = new HianalyticsLog();
    if (!a) {
      StringBuilder stringBuilder1;
      boolean bool;
      b.c("HaLogProvider", "initlizeHaSdk APK mode,BUILD_MODE=AAR");
      if (this.h == null) {
        this.h = new GrsBaseInfo();
        String str1 = this.f.f;
        b.a("HaLogProvider", "initGrsBaseInfo CountryCode = ".concat(String.valueOf(str1)));
        if (str1 != null && !str1.isEmpty() && !"UNKNOWN".equals(str1))
          this.h.setSerCountry(str1.toUpperCase(Locale.ENGLISH)); 
      } 
      GrsApi.grsSdkInit(paramContext, this.h);
      String str = GrsApi.synGetGrsUrl("com.huawei.cloud.mlkithianalytics", "ROOT");
      StringBuilder stringBuilder2 = new StringBuilder("GrsApi.synGetGrsUrl=");
      stringBuilder2.append(str);
      stringBuilder2.append(",BuildConfig.HIA_MODE=com.huawei.cloud.mlkithianalytics");
      b.c("HaLogProvider", stringBuilder2.toString());
      a = true;
      if (str == null || str.isEmpty()) {
        stringBuilder1 = new StringBuilder("grs get url is empty, countryCode=");
        stringBuilder1.append(this.h.getSerCountry());
        b.c("HaLogProvider", stringBuilder1.toString());
        bool = false;
      } else {
        ArrayList<String> arrayList = new ArrayList();
        arrayList.add(str);
        c c = c.a;
        bool = c.a((Context)stringBuilder1, arrayList);
      } 
      if (!bool)
        return hianalyticsLog; 
    } 
    hianalyticsLog.h = String.valueOf(System.currentTimeMillis());
    return hianalyticsLog;
  }
  
  public void logEnd(HianalyticsLog paramHianalyticsLog) {
    long l1;
    if (paramHianalyticsLog.h == null)
      return; 
    String str = paramHianalyticsLog.r;
    Map<Object, Object> map2 = (Map)this.i.get(str);
    long l2 = 0L;
    Map<Object, Object> map1 = map2;
    if (map2 == null) {
      map1 = new HashMap<Object, Object>();
      map1.put("allCnt", Long.valueOf(0L));
      map1.put("costTimeAll", Long.valueOf(0L));
      this.i.put(str, map1);
    } 
    if (map1.get("allCnt") == null) {
      l1 = 0L;
    } else {
      l1 = ((Long)map1.get("allCnt")).longValue();
    } 
    map1.put("allCnt", Long.valueOf(Long.valueOf(l1).longValue() + 1L));
    long l3 = System.currentTimeMillis();
    long l4 = Long.parseLong(paramHianalyticsLog.h);
    if (map1.get("costTimeAll") == null) {
      l1 = 0L;
    } else {
      l1 = ((Long)map1.get("costTimeAll")).longValue();
    } 
    map1.put("costTimeAll", Long.valueOf(Long.valueOf(l1).longValue() + l3 - l4));
    this.i.put(str, map1);
    l3 = System.currentTimeMillis();
    str = paramHianalyticsLog.r;
    Long long_2 = d.get(str);
    Long long_1 = long_2;
    if (long_2 == null) {
      long_1 = Long.valueOf(0L);
      d.put(str, long_1);
    } 
    if (b || l3 - long_1.longValue() > 1000L) {
      paramHianalyticsLog.g = String.valueOf(l3 - Long.parseLong(paramHianalyticsLog.h));
      paramHianalyticsLog.a = this.f.a;
      paramHianalyticsLog.b = this.f.b;
      paramHianalyticsLog.c = this.f.c;
      paramHianalyticsLog.m = this.f.d;
      paramHianalyticsLog.j = d.a(this.e);
      paramHianalyticsLog.o = d.a();
      paramHianalyticsLog.p = d.b();
      paramHianalyticsLog.q = d.c();
      paramHianalyticsLog.t = d.d();
      paramHianalyticsLog.d = d.e();
      paramHianalyticsLog.n = this.f.f;
      paramHianalyticsLog.s = "";
      paramHianalyticsLog.i = this.c;
      paramHianalyticsLog.k = d.b(this.e);
      LinkedHashMap<String, String> linkedHashMap = d.a(paramHianalyticsLog);
      Map map = this.i.get(str);
      if (map.get("allCnt") == null) {
        l1 = 0L;
      } else {
        l1 = ((Long)map.get("allCnt")).longValue();
      } 
      long_2 = Long.valueOf(l1);
      linkedHashMap.put("allCnt", String.valueOf(long_2));
      if (map.get("failCnt") == null) {
        l1 = 0L;
      } else {
        l1 = ((Long)map.get("failCnt")).longValue();
      } 
      Long long_ = Long.valueOf(l1);
      linkedHashMap.put("failCnt", String.valueOf(long_));
      if (map.get("costTimeAll") == null) {
        l1 = l2;
      } else {
        l1 = ((Long)map.get("costTimeAll")).longValue();
      } 
      linkedHashMap.put("costTime", String.valueOf(l1 / long_2.longValue()));
      if (linkedHashMap.containsKey("moduleName")) {
        linkedHashMap.put("lastCallTime", String.valueOf(System.currentTimeMillis()));
      } else {
        linkedHashMap.remove("lastCallTime");
      } 
      linkedHashMap.put("result", String.format("{0:%s}", new Object[] { String.valueOf(long_2.longValue() - long_.longValue()) }));
      c c = c.a;
      c.a("60001", linkedHashMap);
      b = false;
      b.c("HaLogProvider", linkedHashMap.toString());
      d.put(str, Long.valueOf(l3));
      a(str);
    } 
  }
  
  public void reportAndCancelTimer() {}
  
  public void reportAndCancelTimer(String paramString) {
    if (this.c != null)
      this.c = null; 
    b = true;
    d.clear();
    Timer timer = g.get(paramString);
    if (timer != null) {
      c c = c.a;
      c.a();
      StringBuilder stringBuilder = new StringBuilder("cancel timer, timer=");
      stringBuilder.append(timer);
      stringBuilder.append(",moduleName=");
      stringBuilder.append(paramString);
      b.a("HaLogProvider", stringBuilder.toString());
      timer.cancel();
      g.remove(paramString);
    } 
  }
  
  public boolean sdkForbiddenHiLog(Context paramContext) {
    if (a(paramContext, "com.huawei.hwid") && this.f != null) {
      StringBuilder stringBuilder = new StringBuilder("forbiddenHiLog openHa = ");
      stringBuilder.append(this.f.e);
      b.c("HaLogProvider", stringBuilder.toString());
      String str2 = "UNKNOWN";
      String str3 = SystemPropUtils.getProperty("get", "ro.hw.country", "android.os.SystemProperties", "UNKNOWN");
      String str1 = str2;
      if (!"eu".equalsIgnoreCase(str3))
        if ("la".equalsIgnoreCase(str3)) {
          str1 = str2;
        } else {
          str1 = str3;
        }  
      b.c("HaLogProvider", "forbiddenHiLog.getVenderCountry=".concat(String.valueOf(str1)));
      if ("CN".equalsIgnoreCase(str1))
        return false; 
      if (this.f != null) {
        StringBuilder stringBuilder1 = new StringBuilder("forbiddenHiLog openHa = ");
        stringBuilder1.append(this.f.e);
        b.c("HaLogProvider", stringBuilder1.toString());
        return !this.f.e;
      } 
      b.c("HaLogProvider", "forbiddenHiLog openHa is empty, appInfo is null");
      return true;
    } 
    return false;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlkit\common\ha\HianalyticsLogProvider.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */