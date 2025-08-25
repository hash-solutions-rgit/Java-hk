package com.huawei.hms.framework.network.grs.local.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class c {
  private String a;
  
  private String b;
  
  private Map<String, d> c = new HashMap<String, d>(16);
  
  private List<b> d = new ArrayList<b>(16);
  
  public String a() {
    return this.a;
  }
  
  public void a(String paramString) {
    this.a = paramString;
  }
  
  public void a(String paramString, d paramd) {
    this.c.put(paramString, paramd);
  }
  
  public void a(List<b> paramList) {
    this.d = paramList;
  }
  
  public d b(String paramString) {
    return this.c.get(paramString);
  }
  
  public String b() {
    return this.b;
  }
  
  public List<b> c() {
    return this.d;
  }
  
  public void c(String paramString) {
    this.b = paramString;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\local\model\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */