package com.huawei.hms.framework.network.grs.a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.b.d;
import com.huawei.hms.framework.network.grs.b.h;
import com.huawei.hms.framework.network.grs.c.e;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class a {
  private static final String a = "a";
  
  private Map<String, Map<String, Map<String, String>>> b = new ConcurrentHashMap<String, Map<String, Map<String, String>>>(16);
  
  private Map<String, Long> c = new ConcurrentHashMap<String, Long>(16);
  
  private c d;
  
  private h e;
  
  public a(c paramc, h paramh) {
    this.d = paramc;
    this.e = paramh;
    paramh.a(this);
  }
  
  private void a(GrsBaseInfo paramGrsBaseInfo, b paramb, Context paramContext, String paramString) {
    String str = paramGrsBaseInfo.getGrsParasKey(false, true, paramContext);
    Long long_ = this.c.get(str);
    if (e.a(long_)) {
      paramb.a(2);
      return;
    } 
    if (e.a(long_, 300000L))
      this.e.a(paramGrsBaseInfo, paramContext, null, paramString); 
    paramb.a(1);
  }
  
  private void a(GrsBaseInfo paramGrsBaseInfo, String paramString, Context paramContext) {
    if (e.a(this.c.get(paramString), 300000L))
      this.e.a(paramGrsBaseInfo, paramContext, null, null); 
  }
  
  public String a(GrsBaseInfo paramGrsBaseInfo, String paramString1, String paramString2, b paramb, Context paramContext) {
    Map<String, String> map = a(paramGrsBaseInfo, paramString1, paramb, paramContext);
    return (map == null) ? null : map.get(paramString2);
  }
  
  public Map<String, String> a(GrsBaseInfo paramGrsBaseInfo, String paramString, b paramb, Context paramContext) {
    String str = paramGrsBaseInfo.getGrsParasKey(false, true, paramContext);
    Map map = this.b.get(str);
    if (map == null || map.isEmpty())
      return new HashMap<String, String>(); 
    a(paramGrsBaseInfo, paramb, paramContext, paramString);
    return (Map<String, String>)map.get(paramString);
  }
  
  public void a(GrsBaseInfo paramGrsBaseInfo, Context paramContext) {
    String str2 = paramGrsBaseInfo.getGrsParasKey(false, true, paramContext);
    String str1 = this.d.a(str2, "");
    c c1 = this.d;
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(str2);
    stringBuilder.append("time");
    String str3 = c1.a(stringBuilder.toString(), "0");
    boolean bool = TextUtils.isEmpty(str3);
    long l2 = 0L;
    long l1 = l2;
    if (!bool) {
      l1 = l2;
      if (str3.matches("\\d+"))
        try {
          l1 = Long.parseLong(str3);
        } catch (NumberFormatException numberFormatException) {
          Logger.w(a, "convert urlParamKey from String to Long catch NumberFormatException.", numberFormatException);
          l1 = l2;
        }  
    } 
    this.b.put(str2, com.huawei.hms.framework.network.grs.a.a(str1));
    this.c.put(str2, Long.valueOf(l1));
    a(paramGrsBaseInfo, str2, paramContext);
  }
  
  public void a(GrsBaseInfo paramGrsBaseInfo, d paramd, Context paramContext) {
    if (paramd.f() == 2) {
      Logger.w(a, "update cache from server failed");
      return;
    } 
    String str = paramGrsBaseInfo.getGrsParasKey(false, true, paramContext);
    this.d.b(str, paramd.c());
    c c1 = this.d;
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(str);
    stringBuilder.append("time");
    c1.b(stringBuilder.toString(), paramd.d());
    this.b.put(str, com.huawei.hms.framework.network.grs.a.a(paramd.c()));
    this.c.put(str, Long.valueOf(Long.parseLong(paramd.d())));
  }
  
  public void b(GrsBaseInfo paramGrsBaseInfo, Context paramContext) {
    String str = paramGrsBaseInfo.getGrsParasKey(false, true, paramContext);
    c c1 = this.d;
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(str);
    stringBuilder.append("time");
    c1.b(stringBuilder.toString(), "0");
    Map<String, Long> map = this.c;
    stringBuilder = new StringBuilder();
    stringBuilder.append(str);
    stringBuilder.append("time");
    map.remove(stringBuilder.toString());
    this.b.remove(str);
    this.e.a(str);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\a\a.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */