package com.huawei.hianalytics.mn.no.a.no;

import android.content.Context;
import com.huawei.hianalytics.mn.mn.mn;
import com.huawei.hianalytics.mn.mn.op;
import com.huawei.hianalytics.mn.no.a.mn.mn;
import com.huawei.hianalytics.mn.no.a.op.mn;
import com.huawei.hianalytics.mn.no.b.qr;
import com.huawei.hianalytics.mn.no.op.no.pq;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.no.tu.mn;
import com.huawei.hianalytics.mn.no.uv.mn;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class no implements mn {
  private Context mn = com.huawei.hianalytics.mn.mn.no.a();
  
  private String no;
  
  private JSONObject op;
  
  private String pq;
  
  private String qr;
  
  private String rs;
  
  private String st;
  
  private Boolean tu;
  
  public no(String paramString1, JSONObject paramJSONObject, String paramString2, String paramString3, long paramLong) {
    this.no = paramString1;
    this.op = paramJSONObject;
    this.pq = paramString2;
    this.qr = paramString3;
    this.rs = String.valueOf(paramLong);
    if (mn.qr(paramString2, "oper")) {
      com.huawei.hianalytics.mn.no.tu.no no1 = mn.mn().mn(paramString2, paramLong);
      this.st = no1.mn();
      this.tu = Boolean.valueOf(no1.no());
    } 
  }
  
  public void run() {
    String str;
    mn.no("EventRecordTask", "Begin to run EventRecordTask...");
    int i = com.huawei.hianalytics.mn.mn.no.tu();
    int j = op.tu(this.pq, this.qr);
    if (com.huawei.hianalytics.mn.no.b.no.mn(this.mn, "stat_v2_1", i * 1048576)) {
      mn.no("hmsSdk", "stat sp file reach max limited size, discard new event");
      mn.mn().mn("", "alltype");
      return;
    } 
    pq pq = new pq();
    pq.no(this.no);
    pq.op(this.op.toString());
    pq.mn(this.qr);
    pq.pq(this.rs);
    pq.qr(this.st);
    Boolean bool = this.tu;
    if (bool == null) {
      bool = null;
    } else {
      str = String.valueOf(bool);
    } 
    pq.rs(str);
    try {
      JSONArray jSONArray;
      JSONObject jSONObject = pq.pq();
      String str1 = qr.mn(this.pq, this.qr);
      String str2 = mn.no(this.mn, "stat_v2_1", str1, "");
      try {
        jSONArray = new JSONArray();
        this(str2);
      } catch (JSONException jSONException) {
        mn.no("EventRecordTask", "Cached data corrupted: stat_v2_1");
        jSONArray = new JSONArray();
      } 
      jSONArray.put(jSONObject);
      mn.mn(this.mn, "stat_v2_1", str1, jSONArray.toString());
      if (jSONArray.toString().length() > j * 1024)
        mn.mn().mn(this.pq, this.qr); 
      return;
    } catch (JSONException jSONException) {
      mn.op("EventRecordTask", "eventRecord toJson error! The record failed.");
      return;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\a\no\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */