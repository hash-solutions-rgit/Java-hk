package com.huawei.hianalytics.mn.qr;

import android.os.Build;
import com.huawei.hianalytics.mn.no.op.no.op;
import org.json.JSONObject;

public class op extends op {
  String rs;
  
  String st;
  
  private String tu;
  
  public JSONObject op() {
    JSONObject jSONObject = new JSONObject();
    jSONObject.put("_rom_ver", this.tu);
    jSONObject.put("_emui_ver", this.mn);
    jSONObject.put("_model", Build.MODEL);
    jSONObject.put("_mcc", this.rs);
    jSONObject.put("_mnc", this.st);
    jSONObject.put("_package_name", this.no);
    jSONObject.put("_app_ver", this.op);
    jSONObject.put("_lib_ver", "2.2.0.304");
    jSONObject.put("_channel", this.pq);
    jSONObject.put("_lib_name", "hianalytics");
    jSONObject.put("_oaid_tracking_flag", this.qr);
    return jSONObject;
  }
  
  public void rs(String paramString) {
    this.rs = paramString;
  }
  
  public void st(String paramString) {
    this.st = paramString;
  }
  
  public void tu(String paramString) {
    this.tu = paramString;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\qr\op.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */