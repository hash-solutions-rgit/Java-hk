package com.huawei.hianalytics.mn.qr;

import com.huawei.hianalytics.mn.no.op.no.no;
import org.json.JSONObject;

public class no extends no {
  private String st = "";
  
  public JSONObject op() {
    JSONObject jSONObject = new JSONObject();
    jSONObject.put("protocol_version", "1");
    jSONObject.put("compress_mode", "1");
    jSONObject.put("serviceid", this.pq);
    jSONObject.put("appid", this.mn);
    jSONObject.put("hmac", this.st);
    jSONObject.put("chifer", this.rs);
    jSONObject.put("timestamp", this.no);
    jSONObject.put("servicetag", this.op);
    jSONObject.put("requestid", this.qr);
    return jSONObject;
  }
  
  public void st(String paramString) {
    this.st = paramString;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\qr\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */