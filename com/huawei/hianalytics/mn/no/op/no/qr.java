package com.huawei.hianalytics.mn.no.op.no;

import android.text.TextUtils;
import com.huawei.hianalytics.mn.no.b.pq;
import com.huawei.hianalytics.mn.no.mn.no;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.qr.mn;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class qr implements rs {
  private List<pq> mn;
  
  private no no;
  
  private op op;
  
  private rs pq;
  
  private String qr = "";
  
  private String rs;
  
  public qr(String paramString) {
    this.rs = paramString;
  }
  
  public void mn(no paramno) {
    this.no = paramno;
  }
  
  public void mn(op paramop) {
    this.op = paramop;
  }
  
  public void mn(mn parammn) {
    this.pq = (rs)parammn;
  }
  
  public void mn(String paramString) {
    if (paramString != null)
      this.qr = paramString; 
  }
  
  public void mn(List<pq> paramList) {
    this.mn = paramList;
  }
  
  public JSONObject op() {
    String str1;
    List<pq> list = this.mn;
    if (list == null || list.size() == 0) {
      str1 = "Not have actionEvent to send";
      mn.op("EventUploadModel", str1);
      return null;
    } 
    if (this.no == null || this.op == null || this.pq == null) {
      str1 = "model in wrong format";
      mn.op("EventUploadModel", str1);
      return null;
    } 
    JSONObject jSONObject1 = new JSONObject();
    jSONObject1.put("header", this.no.op());
    JSONObject jSONObject2 = new JSONObject();
    JSONObject jSONObject3 = this.pq.op();
    jSONObject3.put("properties", this.op.op());
    try {
      JSONObject jSONObject = new JSONObject();
      this(this.qr);
      jSONObject3.put("events_global_properties", jSONObject);
    } catch (JSONException jSONException) {
      jSONObject3.put("events_global_properties", this.qr);
    } 
    jSONObject2.put("events_common", jSONObject3);
    JSONArray jSONArray = new JSONArray();
    Iterator<pq> iterator = this.mn.iterator();
    while (iterator.hasNext()) {
      JSONObject jSONObject = ((pq)iterator.next()).op();
      if (jSONObject != null) {
        jSONArray.put(jSONObject);
        continue;
      } 
      mn.op("EventUploadModel", "custom event is empty,delete this event");
    } 
    jSONObject2.put("events", jSONArray);
    String str2 = jSONObject2.toString();
    try {
      byte[] arrayOfByte = pq.mn(str2.getBytes("UTF-8"));
      String str = no.mn().mn(no.mn.mn).mn(this.rs, arrayOfByte);
      if (TextUtils.isEmpty(str)) {
        mn.op("EventUploadModel", "eventInfo encrypt failed,report over!");
        return null;
      } 
      jSONObject1.put("event", str);
      return jSONObject1;
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      str1 = "getBitZip(): Unsupported coding : utf-8";
    } 
    mn.op("EventUploadModel", str1);
    return null;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\op\no\qr.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */