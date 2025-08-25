package com.huawei.hianalytics.mn.qr;

import com.huawei.hianalytics.mn.no.op.no.mn;
import org.json.JSONObject;

public class mn extends mn {
  protected String no = "";
  
  private String op = "";
  
  private String pq = "";
  
  private String qr = "";
  
  private String rs = "";
  
  private String st;
  
  public void no(String paramString) {
    this.op = paramString;
  }
  
  public JSONObject op() {
    JSONObject jSONObject = new JSONObject();
    jSONObject.put("androidid", this.mn);
    jSONObject.put("oaid", this.st);
    jSONObject.put("uuid", this.no);
    jSONObject.put("upid", this.rs);
    jSONObject.put("imei", this.op);
    jSONObject.put("sn", this.pq);
    jSONObject.put("udid", this.qr);
    return jSONObject;
  }
  
  public void op(String paramString) {
    this.pq = paramString;
  }
  
  public void pq(String paramString) {
    this.rs = paramString;
  }
  
  public void qr(String paramString) {
    this.qr = paramString;
  }
  
  public void rs(String paramString) {
    this.no = paramString;
  }
  
  public void st(String paramString) {
    this.st = paramString;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\qr\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */