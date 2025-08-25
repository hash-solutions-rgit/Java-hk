package com.huawei.hianalytics.mn.no.op.no;

import android.text.TextUtils;
import com.huawei.hianalytics.mn.no.mn.no;
import com.huawei.hianalytics.mn.no.st.no;
import org.json.JSONObject;

public class pq implements rs {
  private String mn;
  
  private String no;
  
  private String op;
  
  private String pq;
  
  private String qr;
  
  private String rs;
  
  public String mn() {
    return this.mn;
  }
  
  public void mn(String paramString) {
    this.mn = paramString;
  }
  
  public void mn(JSONObject paramJSONObject) {
    if (paramJSONObject == null)
      return; 
    this.no = paramJSONObject.optString("event");
    this.op = paramJSONObject.optString("properties");
    String str = no.mn().op();
    this.op = no.mn().mn(no.mn.mn).mn(str, this.op);
    this.mn = paramJSONObject.optString("type");
    this.pq = paramJSONObject.optString("eventtime");
    this.qr = paramJSONObject.optString("event_session_name");
    this.rs = paramJSONObject.optString("first_session_event");
  }
  
  public String no() {
    return this.pq;
  }
  
  public void no(String paramString) {
    this.no = paramString;
  }
  
  public JSONObject op() {
    JSONObject jSONObject = new JSONObject();
    jSONObject.put("type", this.mn);
    jSONObject.put("eventtime", this.pq);
    jSONObject.put("event", this.no);
    jSONObject.put("event_session_name", this.qr);
    jSONObject.put("first_session_event", this.rs);
    if (TextUtils.isEmpty(this.op))
      return null; 
    jSONObject.put("properties", new JSONObject(this.op));
    return jSONObject;
  }
  
  public void op(String paramString) {
    this.op = paramString;
  }
  
  public JSONObject pq() {
    JSONObject jSONObject = op();
    String str = no.mn().op();
    jSONObject.put("properties", no.mn().mn(no.mn.mn).no(str, this.op));
    return jSONObject;
  }
  
  public void pq(String paramString) {
    this.pq = paramString;
  }
  
  public void qr(String paramString) {
    this.qr = paramString;
  }
  
  public void rs(String paramString) {
    this.rs = paramString;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\op\no\pq.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */