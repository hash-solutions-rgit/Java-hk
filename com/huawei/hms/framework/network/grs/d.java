package com.huawei.hms.framework.network.grs;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class d {
  private static Map<String, c> a = new ConcurrentHashMap<String, c>(16);
  
  private static final Object b = new Object();
  
  public static c a(GrsBaseInfo paramGrsBaseInfo, Context paramContext) {
    synchronized (b) {
      int i = paramGrsBaseInfo.uniqueCode();
      Map<String, c> map1 = a;
      StringBuilder stringBuilder2 = new StringBuilder();
      this();
      stringBuilder2.append(paramContext.getPackageName());
      stringBuilder2.append(i);
      c c2 = map1.get(stringBuilder2.toString());
      if (c2 != null) {
        c c = new c();
        this(paramGrsBaseInfo);
        if (c2.a(c))
          return c2; 
        c = new c();
        this(paramContext, paramGrsBaseInfo);
        Map<String, c> map = a;
        stringBuilder1 = new StringBuilder();
        this();
        stringBuilder1.append(paramContext.getPackageName());
        stringBuilder1.append(i);
        map.put(stringBuilder1.toString(), c);
        return c;
      } 
      c c1 = new c();
      this(paramContext, (GrsBaseInfo)stringBuilder1);
      Map<String, c> map2 = a;
      StringBuilder stringBuilder1 = new StringBuilder();
      this();
      stringBuilder1.append(paramContext.getPackageName());
      stringBuilder1.append(i);
      map2.put(stringBuilder1.toString(), c1);
      return c1;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */