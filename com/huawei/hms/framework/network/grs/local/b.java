package com.huawei.hms.framework.network.grs.local;

import android.content.Context;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.local.model.a;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class b {
  private static Map<String, b> a = new ConcurrentHashMap<String, b>(16);
  
  private a b;
  
  public b(Context paramContext) {
    a(paramContext);
    a.put(paramContext.getPackageName(), this);
  }
  
  public static b a(String paramString) {
    return a.get(paramString);
  }
  
  public a a() {
    return this.b.a();
  }
  
  public String a(GrsBaseInfo paramGrsBaseInfo, String paramString1, String paramString2) {
    return this.b.a(paramGrsBaseInfo, paramString1, paramString2);
  }
  
  public Map<String, String> a(GrsBaseInfo paramGrsBaseInfo, String paramString) {
    return this.b.a(paramGrsBaseInfo, paramString);
  }
  
  public void a(Context paramContext) {
    d d = new d(paramContext);
    this.b = d;
    if (!d.b())
      this.b = new c(paramContext); 
  }
  
  public void a(GrsBaseInfo paramGrsBaseInfo) {
    this.b.a(paramGrsBaseInfo);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\local\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */