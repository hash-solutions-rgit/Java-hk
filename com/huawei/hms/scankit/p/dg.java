package com.huawei.hms.scankit.p;

import android.content.Context;
import com.huawei.hianalytics.scankit.HiAnalytics;
import com.huawei.hianalytics.scankit.HiAnalyticsConf;
import com.huawei.hianalytics.scankit.HiAnalyticsTools;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.framework.network.grs.GrsApi;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class dg {
  private static final String a = "dg";
  
  private static volatile dg b = new dg();
  
  private Timer c = new Timer();
  
  private volatile boolean d = true;
  
  private volatile boolean e;
  
  private volatile long f;
  
  private final Lock g = new ReentrantLock();
  
  private List<a> h = new ArrayList<a>(5);
  
  public static dg a() {
    return b;
  }
  
  private String a(Context paramContext) {
    try {
      GrsBaseInfo grsBaseInfo = new GrsBaseInfo();
      this();
      da da = new da();
      this(paramContext, false);
      String str = da.a();
      if (str != null && !str.isEmpty() && !"UNKNOWN".equals(str))
        grsBaseInfo.setSerCountry(str.toUpperCase(Locale.ENGLISH)); 
      GrsApi.grsSdkInit(paramContext, grsBaseInfo);
      return GrsApi.synGetGrsUrl("com.huawei.cloud.mlkithianalytics", "ROOT");
    } catch (RuntimeException|Exception runtimeException) {
      return null;
    } 
  }
  
  private void b(String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    HiAnalytics.onEvent(0, paramString, paramLinkedHashMap);
    HiAnalytics.onEvent(1, paramString, paramLinkedHashMap);
    if (this.d) {
      this.d = false;
      this.c.schedule(new b(), 3000L);
    } 
    com.huawei.hms.scankit.util.a.a(a, paramLinkedHashMap.toString());
  }
  
  private void c() {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: iconst_1
    //   4: putfield e : Z
    //   7: aload_0
    //   8: getfield h : Ljava/util/List;
    //   11: invokeinterface iterator : ()Ljava/util/Iterator;
    //   16: astore_1
    //   17: aload_1
    //   18: invokeinterface hasNext : ()Z
    //   23: ifeq -> 51
    //   26: aload_1
    //   27: invokeinterface next : ()Ljava/lang/Object;
    //   32: checkcast com/huawei/hms/scankit/p/dg$a
    //   35: astore_2
    //   36: aload_0
    //   37: aload_2
    //   38: invokestatic a : (Lcom/huawei/hms/scankit/p/dg$a;)Ljava/lang/String;
    //   41: aload_2
    //   42: invokestatic b : (Lcom/huawei/hms/scankit/p/dg$a;)Ljava/util/LinkedHashMap;
    //   45: invokespecial b : (Ljava/lang/String;Ljava/util/LinkedHashMap;)V
    //   48: goto -> 17
    //   51: aload_0
    //   52: aconst_null
    //   53: putfield h : Ljava/util/List;
    //   56: aload_0
    //   57: monitorexit
    //   58: return
    //   59: astore_1
    //   60: aload_0
    //   61: monitorexit
    //   62: aload_1
    //   63: athrow
    // Exception table:
    //   from	to	target	type
    //   2	17	59	finally
    //   17	48	59	finally
    //   51	56	59	finally
  }
  
  private void c(String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    // Byte code:
    //   0: aload_0
    //   1: monitorenter
    //   2: aload_0
    //   3: getfield e : Z
    //   6: ifeq -> 18
    //   9: aload_0
    //   10: aload_1
    //   11: aload_2
    //   12: invokespecial b : (Ljava/lang/String;Ljava/util/LinkedHashMap;)V
    //   15: aload_0
    //   16: monitorexit
    //   17: return
    //   18: aload_0
    //   19: getfield h : Ljava/util/List;
    //   22: invokeinterface size : ()I
    //   27: istore_3
    //   28: iload_3
    //   29: bipush #100
    //   31: if_icmplt -> 37
    //   34: aload_0
    //   35: monitorexit
    //   36: return
    //   37: new com/huawei/hms/scankit/p/dg$a
    //   40: astore #4
    //   42: aload #4
    //   44: aload_0
    //   45: aload_1
    //   46: aload_2
    //   47: aconst_null
    //   48: invokespecial <init> : (Lcom/huawei/hms/scankit/p/dg;Ljava/lang/String;Ljava/util/LinkedHashMap;Lcom/huawei/hms/scankit/p/dg$1;)V
    //   51: aload_0
    //   52: getfield h : Ljava/util/List;
    //   55: aload #4
    //   57: invokeinterface add : (Ljava/lang/Object;)Z
    //   62: pop
    //   63: aload_0
    //   64: monitorexit
    //   65: return
    //   66: astore_1
    //   67: aload_0
    //   68: monitorexit
    //   69: aload_1
    //   70: athrow
    // Exception table:
    //   from	to	target	type
    //   2	15	66	finally
    //   18	28	66	finally
    //   37	63	66	finally
  }
  
  private void d() {
    long l = System.currentTimeMillis();
    if (l - this.f > 6000L) {
      this.f = l;
      (new Thread(this, a) {
          final dg a;
          
          public void run() {
            dg.a(this.a);
          }
        }).start();
    } 
  }
  
  private void e() {
    if (this.g.tryLock() && !this.e)
      try {
        Context context = DynamicModuleInitializer.getContext();
        if (context == null)
          return; 
        String str = a(context);
        if (str == null || str.isEmpty())
          return; 
        HiAnalyticsTools.enableLog();
        HiAnalyticsConf.Builder builder = new HiAnalyticsConf.Builder();
        this(context);
        builder.setEnableImei(false).setEnableUUID(false).setCollectURL(0, str).setCollectURL(1, str).create();
        c();
      } finally {
        this.g.unlock();
      }  
  }
  
  public void a(String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    if (this.e) {
      b(paramString, paramLinkedHashMap);
    } else {
      c(paramString, paramLinkedHashMap);
      d();
    } 
  }
  
  private class a {
    final dg a;
    
    private String b;
    
    private LinkedHashMap<String, String> c;
    
    private a(dg this$0, String param1String, LinkedHashMap<String, String> param1LinkedHashMap) {
      this.b = param1String;
      this.c = param1LinkedHashMap;
    }
  }
  
  private class b extends TimerTask {
    final dg a;
    
    private b(dg this$0) {}
    
    public void run() {
      try {
        dg.a(this.a, true);
        HiAnalytics.onReport();
      } catch (Exception exception) {
        com.huawei.hms.scankit.util.a.d(dg.b(), exception.getMessage());
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dg.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */