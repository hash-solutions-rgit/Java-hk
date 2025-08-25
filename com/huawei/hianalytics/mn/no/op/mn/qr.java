package com.huawei.hianalytics.mn.no.op.mn;

import com.huawei.hianalytics.mn.no.qr.mn;

public class qr {
  private op mn;
  
  private op no;
  
  private op op;
  
  private op pq;
  
  private String qr;
  
  public qr(String paramString) {
    this.qr = paramString;
  }
  
  public op mn() {
    return this.mn;
  }
  
  public op mn(String paramString) {
    if (paramString.equals("oper"))
      return no(); 
    if (paramString.equals("maint"))
      return mn(); 
    if (paramString.equals("diffprivacy"))
      return pq(); 
    if (paramString.equals("preins"))
      return op(); 
    mn.op("hmsSdk", "HiAnalyticsInstData.getConfig(type): wrong type: ".concat(String.valueOf(paramString)));
    return null;
  }
  
  public void mn(op paramop) {
    this.mn = paramop;
  }
  
  public op no() {
    return this.no;
  }
  
  public void no(op paramop) {
    this.no = paramop;
  }
  
  public op op() {
    return this.pq;
  }
  
  public void op(op paramop) {
    this.pq = paramop;
  }
  
  public op pq() {
    return this.op;
  }
  
  public void pq(op paramop) {
    this.op = paramop;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\op\mn\qr.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */