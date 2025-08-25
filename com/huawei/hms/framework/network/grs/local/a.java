package com.huawei.hms.framework.network.grs.local;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.c.c;
import com.huawei.hms.framework.network.grs.local.model.a;
import com.huawei.hms.framework.network.grs.local.model.b;
import com.huawei.hms.framework.network.grs.local.model.c;
import com.huawei.hms.framework.network.grs.local.model.d;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

public abstract class a {
  protected a a;
  
  protected List<b> b;
  
  protected Map<String, String> c = new ConcurrentHashMap<String, String>(16);
  
  protected boolean d = false;
  
  protected Set<String> e = new HashSet<String>(16);
  
  private Map<String, String> a(List<b> paramList, GrsBaseInfo paramGrsBaseInfo) {
    ConcurrentHashMap<Object, Object> concurrentHashMap = new ConcurrentHashMap<Object, Object>(16);
    concurrentHashMap.put("no_route_country", "no-country");
    for (b b : paramList) {
      if (b.b().contains(paramGrsBaseInfo.getIssueCountry()))
        concurrentHashMap.put(paramGrsBaseInfo.getIssueCountry(), b.a()); 
      if (b.b().contains(paramGrsBaseInfo.getRegCountry()))
        concurrentHashMap.put(paramGrsBaseInfo.getRegCountry(), b.a()); 
      if (b.b().contains(paramGrsBaseInfo.getSerCountry()))
        concurrentHashMap.put(paramGrsBaseInfo.getSerCountry(), b.a()); 
    } 
    return (Map)concurrentHashMap;
  }
  
  private int d(String paramString) {
    if (TextUtils.isEmpty(paramString))
      return -1; 
    int i = c(paramString);
    if (i != 0)
      return i; 
    i = a(paramString);
    return (i != 0) ? i : b(paramString);
  }
  
  private int e(String paramString) {
    if (TextUtils.isEmpty(paramString))
      return -1; 
    List<b> list = this.b;
    if (list == null || list.isEmpty()) {
      int i = c(paramString);
      if (i != 0)
        return i; 
    } 
    return b(paramString);
  }
  
  public abstract int a(String paramString);
  
  int a(String paramString, Context paramContext) {
    byte b1;
    byte b3;
    if (d(c.a(paramString, paramContext)) == 0) {
      Logger.i("AbstractLocalManager", "load APP_CONFIG_FILE success.");
      b1 = 0;
    } else {
      b1 = -1;
    } 
    AssetManager assetManager = paramContext.getAssets();
    byte b2 = b1;
    try {
      String[] arrayOfString = assetManager.list("");
      b3 = b1;
      if (arrayOfString != null) {
        b2 = b1;
        b3 = b1;
        if (arrayOfString.length > 0) {
          b2 = b1;
          int i = arrayOfString.length;
          byte b = 0;
          while (true) {
            b3 = b1;
            if (b < i) {
              String str = arrayOfString[b];
              b3 = b1;
              b2 = b1;
              if (Pattern.matches("^grs_sdk_global_route_config_[a-zA-Z]+\\.json$", str)) {
                b3 = b1;
                b2 = b1;
                if (e(c.a(str, paramContext)) == 0) {
                  b2 = b1;
                  Logger.i("AbstractLocalManager", "load SDK_CONFIG_FILE sucess.");
                  b3 = 0;
                } 
              } 
              b++;
              b1 = b3;
              continue;
            } 
            break;
          } 
        } 
      } 
    } catch (IOException iOException) {
      Logger.w("AbstractLocalManager", "list assets files fail,please check if according to our standard config json files.");
      b3 = b2;
    } 
    return b3;
  }
  
  public a a() {
    return this.a;
  }
  
  public String a(GrsBaseInfo paramGrsBaseInfo, String paramString1, String paramString2) {
    Map<String, String> map = a(paramGrsBaseInfo, paramString1);
    if (map == null) {
      Logger.w("AbstractLocalManager", "addresses not found by routeby in local config{%s}", new Object[] { paramString1 });
      return null;
    } 
    return map.get(paramString2);
  }
  
  public Map<String, String> a(GrsBaseInfo paramGrsBaseInfo, String paramString) {
    Map<String, String> map;
    if (!this.d)
      return null; 
    c c = this.a.b(paramString);
    if (c == null) {
      Logger.w("AbstractLocalManager", "service not found in local config{%s}", new Object[] { paramString });
      return null;
    } 
    paramString = e.a(c.b(), paramGrsBaseInfo);
    if (paramString == null) {
      Logger.w("AbstractLocalManager", "country not found by routeby in local config{%s}", new Object[] { c.b() });
      return null;
    } 
    List<b> list = c.c();
    if (list != null && list.size() != 0) {
      map = a(list, paramGrsBaseInfo);
    } else {
      map = this.c;
    } 
    d d = c.b(map.get(paramString));
    return (d == null) ? null : d.b();
  }
  
  public boolean a(GrsBaseInfo paramGrsBaseInfo) {
    List<b> list = this.b;
    if (list == null || list.isEmpty())
      return false; 
    this.c.put("no_route_country", "no-country");
    for (b b : this.b) {
      if (b.b().contains(paramGrsBaseInfo.getIssueCountry()))
        this.c.put(paramGrsBaseInfo.getIssueCountry(), b.a()); 
      if (b.b().contains(paramGrsBaseInfo.getRegCountry()))
        this.c.put(paramGrsBaseInfo.getRegCountry(), b.a()); 
      if (b.b().contains(paramGrsBaseInfo.getSerCountry()))
        this.c.put(paramGrsBaseInfo.getSerCountry(), b.a()); 
    } 
    return true;
  }
  
  public abstract int b(String paramString);
  
  public boolean b() {
    return this.d;
  }
  
  public abstract int c(String paramString);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\local\a.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */