package com.huawei.hms.framework.network.grs.b;

import android.content.Context;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.a.a;
import com.huawei.hms.framework.network.grs.b;
import com.huawei.hms.framework.network.grs.b.b.b;
import com.huawei.hms.framework.network.grs.c.d;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class h {
  private ExecutorService a = ExecutorsUtils.newCachedThreadPool("GRS_RequestController-Task");
  
  private Map<String, b> b = new ConcurrentHashMap<String, b>(16);
  
  private final Object c = new Object();
  
  private a d;
  
  private void a(d paramd, b paramb) {
    if (paramb != null)
      if (paramd == null) {
        Logger.v("RequestController", "GrsResponse is null");
        paramb.a();
      } else {
        Logger.v("RequestController", "GrsResponse is not null");
        paramb.a(paramd);
      }  
  }
  
  public d a(GrsBaseInfo paramGrsBaseInfo, Context paramContext, String paramString) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("request to server with service name is: ");
    stringBuilder.append(paramString);
    Logger.d("RequestController", stringBuilder.toString());
    String str = paramGrsBaseInfo.getGrsParasKey(false, true, paramContext);
    synchronized (this.c) {
      Future<d> future;
      String str1;
      ExecutorService executorService;
      d.a a1 = d.a(str);
      b b = this.b.get(str);
      if (b == null || !b.b()) {
        if (a1 == null || !a1.a()) {
          Logger.d("RequestController", "hitGrsRequestBean == null or request block is released.");
          executorService = this.a;
          Callable<d> callable = new Callable<d>() {
              final GrsBaseInfo a;
              
              final Context b;
              
              final String c;
              
              final h d;
              
              public d a() {
                return (new c(this.a, this.b, h.b(this.d))).a(h.a(this.d), this.c);
              }
            };
          super(this, paramGrsBaseInfo, paramContext, paramString);
          future = executorService.submit(callable);
          Map<String, b> map = this.b;
          b b1 = new b();
          this(future);
          map.put(str, b1);
        } else {
          return null;
        } 
      } else {
        future = executorService.a();
      } 
      try {
        return future.get();
      } catch (CancellationException cancellationException) {
        str1 = "when check result, find CancellationException, check others";
      } catch (ExecutionException executionException) {
        str1 = "when check result, find ExecutionException, check others";
      } catch (InterruptedException interruptedException) {
        str1 = "when check result, find InterruptedException, check others";
      } 
      Logger.w("RequestController", str1, interruptedException);
      return null;
    } 
  }
  
  public void a(GrsBaseInfo paramGrsBaseInfo, Context paramContext, b paramb, String paramString) {
    this.a.submit(new Runnable(this, paramGrsBaseInfo, paramContext, paramString, paramb) {
          final GrsBaseInfo a;
          
          final Context b;
          
          final String c;
          
          final b d;
          
          final h e;
          
          public void run() {
            h h1 = this.e;
            h.a(h1, h1.a(this.a, this.b, this.c), this.d);
          }
        });
  }
  
  public void a(a parama) {
    this.d = parama;
  }
  
  public void a(String paramString) {
    synchronized (this.c) {
      this.b.remove(paramString);
      return;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\b\h.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */