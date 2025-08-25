package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.a.a;
import com.huawei.hms.framework.network.grs.a.c;
import com.huawei.hms.framework.network.grs.b.h;
import com.huawei.hms.framework.network.grs.local.b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class c {
  private static final String a = "c";
  
  private static ExecutorService b = ExecutorsUtils.newCachedThreadPool("GRS_GrsClient-Init");
  
  private GrsBaseInfo c;
  
  private boolean d = false;
  
  private final Object e = new Object();
  
  private Context f;
  
  private h g;
  
  private a h;
  
  private c i;
  
  private a j;
  
  private Future<Boolean> k;
  
  c(Context paramContext, GrsBaseInfo paramGrsBaseInfo) {
    // Byte code:
    //   0: aload_0
    //   1: invokespecial <init> : ()V
    //   4: aload_0
    //   5: iconst_0
    //   6: putfield d : Z
    //   9: new java/lang/Object
    //   12: dup
    //   13: invokespecial <init> : ()V
    //   16: astore_3
    //   17: aload_0
    //   18: aload_3
    //   19: putfield e : Ljava/lang/Object;
    //   22: aload_0
    //   23: aload_1
    //   24: invokevirtual getApplicationContext : ()Landroid/content/Context;
    //   27: putfield f : Landroid/content/Context;
    //   30: aload_0
    //   31: new com/huawei/hms/framework/network/grs/b/h
    //   34: dup
    //   35: invokespecial <init> : ()V
    //   38: putfield g : Lcom/huawei/hms/framework/network/grs/b/h;
    //   41: aload_0
    //   42: new com/huawei/hms/framework/network/grs/a/c
    //   45: dup
    //   46: aload_0
    //   47: getfield f : Landroid/content/Context;
    //   50: invokespecial <init> : (Landroid/content/Context;)V
    //   53: putfield i : Lcom/huawei/hms/framework/network/grs/a/c;
    //   56: aload_0
    //   57: new com/huawei/hms/framework/network/grs/a/a
    //   60: dup
    //   61: aload_0
    //   62: getfield i : Lcom/huawei/hms/framework/network/grs/a/c;
    //   65: aload_0
    //   66: getfield g : Lcom/huawei/hms/framework/network/grs/b/h;
    //   69: invokespecial <init> : (Lcom/huawei/hms/framework/network/grs/a/c;Lcom/huawei/hms/framework/network/grs/b/h;)V
    //   72: putfield h : Lcom/huawei/hms/framework/network/grs/a/a;
    //   75: aload_0
    //   76: aload_2
    //   77: invokespecial a : (Lcom/huawei/hms/framework/network/grs/GrsBaseInfo;)V
    //   80: aload_0
    //   81: new com/huawei/hms/framework/network/grs/a
    //   84: dup
    //   85: aload_0
    //   86: getfield c : Lcom/huawei/hms/framework/network/grs/GrsBaseInfo;
    //   89: aload_0
    //   90: getfield h : Lcom/huawei/hms/framework/network/grs/a/a;
    //   93: aload_0
    //   94: getfield g : Lcom/huawei/hms/framework/network/grs/b/h;
    //   97: invokespecial <init> : (Lcom/huawei/hms/framework/network/grs/GrsBaseInfo;Lcom/huawei/hms/framework/network/grs/a/a;Lcom/huawei/hms/framework/network/grs/b/h;)V
    //   100: putfield j : Lcom/huawei/hms/framework/network/grs/a;
    //   103: aload_0
    //   104: getfield d : Z
    //   107: ifne -> 169
    //   110: aload_3
    //   111: monitorenter
    //   112: aload_0
    //   113: getfield d : Z
    //   116: ifne -> 159
    //   119: aload_0
    //   120: getfield c : Lcom/huawei/hms/framework/network/grs/GrsBaseInfo;
    //   123: astore #5
    //   125: aload_0
    //   126: getfield f : Landroid/content/Context;
    //   129: astore #4
    //   131: getstatic com/huawei/hms/framework/network/grs/c.b : Ljava/util/concurrent/ExecutorService;
    //   134: astore_1
    //   135: new com/huawei/hms/framework/network/grs/c$1
    //   138: astore_2
    //   139: aload_2
    //   140: aload_0
    //   141: aload #4
    //   143: aload #5
    //   145: invokespecial <init> : (Lcom/huawei/hms/framework/network/grs/c;Landroid/content/Context;Lcom/huawei/hms/framework/network/grs/GrsBaseInfo;)V
    //   148: aload_0
    //   149: aload_1
    //   150: aload_2
    //   151: invokeinterface submit : (Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;
    //   156: putfield k : Ljava/util/concurrent/Future;
    //   159: aload_3
    //   160: monitorexit
    //   161: goto -> 169
    //   164: astore_1
    //   165: aload_3
    //   166: monitorexit
    //   167: aload_1
    //   168: athrow
    //   169: return
    // Exception table:
    //   from	to	target	type
    //   112	159	164	finally
    //   159	161	164	finally
    //   165	167	164	finally
  }
  
  c(GrsBaseInfo paramGrsBaseInfo) {
    a(paramGrsBaseInfo);
  }
  
  private void a(GrsBaseInfo paramGrsBaseInfo) {
    try {
      this.c = paramGrsBaseInfo.clone();
    } catch (CloneNotSupportedException cloneNotSupportedException) {
      Logger.w(a, "GrsClient catch CloneNotSupportedException", cloneNotSupportedException);
      this.c = paramGrsBaseInfo.copy();
    } 
  }
  
  private void a(Map<String, ?> paramMap) {
    if (paramMap == null || paramMap.isEmpty()) {
      Logger.v(a, "sp's content is empty.");
      return;
    } 
    for (String str : paramMap.keySet()) {
      if (str.endsWith("time")) {
        String str1 = this.i.a(str, "");
        boolean bool = TextUtils.isEmpty(str1);
        long l2 = 0L;
        long l1 = l2;
        if (!bool) {
          l1 = l2;
          if (str1.matches("\\d+"))
            try {
              l1 = Long.parseLong(str1);
            } catch (NumberFormatException numberFormatException) {
              Logger.w(a, "convert expire time from String to Long catch NumberFormatException.", numberFormatException);
              l1 = l2;
            }  
        } 
        if (!a(l1)) {
          Logger.i(a, "init interface auto clear some invalid sp's data.");
          str1 = str.substring(0, str.length() - 4);
          this.i.a(str1);
          this.i.a(str);
        } 
      } 
    } 
  }
  
  private boolean a(long paramLong) {
    boolean bool;
    if (System.currentTimeMillis() - paramLong <= 604800000L) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private boolean c() {
    boolean bool = false;
    try {
      Future<Boolean> future = this.k;
      if (future != null)
        bool = ((Boolean)future.get(10L, TimeUnit.SECONDS)).booleanValue(); 
      return bool;
    } catch (CancellationException cancellationException) {
      Logger.i(a, "init compute task canceled.");
      return false;
    } catch (ExecutionException executionException) {
      Logger.w(a, "init compute task failed.", executionException);
      return false;
    } catch (InterruptedException interruptedException) {
      Logger.w(a, "init compute task interrupted.", interruptedException);
      return false;
    } catch (TimeoutException timeoutException) {
      Logger.w(a, "init compute task timed out");
      return false;
    } catch (Exception exception) {
      Logger.w(a, "init compute task occur unknown Exception", exception);
      return false;
    } 
  }
  
  String a(String paramString1, String paramString2) {
    if (this.c == null || paramString1 == null || paramString2 == null) {
      Logger.w(a, "invalid para!");
      return null;
    } 
    return c() ? this.j.a(paramString1, paramString2, this.f) : null;
  }
  
  Map<String, String> a(String paramString) {
    if (this.c == null || paramString == null) {
      Logger.w(a, "invalid para!");
      return new HashMap<String, String>();
    } 
    return c() ? this.j.a(paramString, this.f) : new HashMap<String, String>();
  }
  
  void a(String paramString, IQueryUrlsCallBack paramIQueryUrlsCallBack) {
    if (paramIQueryUrlsCallBack == null) {
      Logger.w(a, "IQueryUrlsCallBack is must not null for process continue.");
      return;
    } 
    if (this.c == null || paramString == null) {
      paramIQueryUrlsCallBack.onCallBackFail(-6);
      return;
    } 
    if (c())
      this.j.a(paramString, paramIQueryUrlsCallBack, this.f); 
  }
  
  void a(String paramString1, String paramString2, IQueryUrlCallBack paramIQueryUrlCallBack) {
    if (paramIQueryUrlCallBack == null) {
      Logger.w(a, "IQueryUrlCallBack is must not null for process continue.");
      return;
    } 
    if (this.c == null || paramString1 == null || paramString2 == null) {
      paramIQueryUrlCallBack.onCallBackFail(-6);
      return;
    } 
    if (c())
      this.j.a(paramString1, paramString2, paramIQueryUrlCallBack, this.f); 
  }
  
  boolean a() {
    if (!c())
      return false; 
    GrsBaseInfo grsBaseInfo = this.c;
    if (grsBaseInfo != null) {
      Context context = this.f;
      if (context != null) {
        this.h.b(grsBaseInfo, context);
        return true;
      } 
    } 
    return false;
  }
  
  boolean a(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (paramObject != null && getClass() == paramObject.getClass() && paramObject instanceof c) {
      paramObject = paramObject;
      return this.c.compare(((c)paramObject).c);
    } 
    return false;
  }
  
  void b() {
    if (!c())
      return; 
    String str = this.c.getGrsParasKey(false, true, this.f);
    this.i.a(str);
    c c1 = this.i;
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(str);
    stringBuilder.append("time");
    c1.a(stringBuilder.toString());
    this.g.a(str);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */