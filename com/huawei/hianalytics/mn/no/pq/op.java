package com.huawei.hianalytics.mn.no.pq;

import android.text.TextUtils;
import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.no.a.no.mn;
import com.huawei.hianalytics.mn.no.a.no.pq;
import com.huawei.hianalytics.mn.no.a.op.mn;
import com.huawei.hianalytics.mn.no.a.op.no;
import com.huawei.hianalytics.mn.no.b.no;
import com.huawei.hianalytics.mn.no.b.pq;
import com.huawei.hianalytics.mn.no.b.qr;
import com.huawei.hianalytics.mn.no.op.no.pq;
import com.huawei.hianalytics.mn.no.op.no.qr;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.no.uv.mn;
import com.huawei.hianalytics.mn.pq.mn;
import java.io.UnsupportedEncodingException;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class op {
  private String mn;
  
  private String no;
  
  private String op;
  
  private List<pq> pq;
  
  private String qr;
  
  public op(String paramString1, String paramString2, String paramString3, List<pq> paramList, String paramString4) {
    this.mn = paramString1;
    this.no = paramString2;
    this.op = paramString3;
    this.pq = paramList;
    this.qr = paramString4;
  }
  
  private String mn(String paramString1, String paramString2) {
    String str2 = com.huawei.hianalytics.mn.mn.op.op(paramString1, paramString2);
    boolean bool = TextUtils.isEmpty(str2);
    String str1 = "";
    if (bool) {
      mn.mn("DataReportHandler", "No report address,TAG : %s,TYPE: %s ", new Object[] { paramString1, paramString2 });
      return "";
    } 
    if ("oper".equals(paramString2)) {
      paramString1 = "{url}/common/hmshioperqrt";
    } else if ("maint".equals(paramString2)) {
      paramString1 = "{url}/common/hmshimaintqrt";
    } else {
      paramString1 = str1;
      if ("diffprivacy".equals(paramString2)) {
        paramString1 = "{url}/common/common2";
      } else {
        return paramString1;
      } 
    } 
    return paramString1.replace("{url}", str2);
  }
  
  private byte[] mn(qr paramqr) {
    String str;
    try {
      JSONObject jSONObject = paramqr.op();
      if (jSONObject == null) {
        mn.op("DataReportHandler", "uploadEvents is null");
        return new byte[0];
      } 
      return pq.mn(jSONObject.toString().getBytes("UTF-8"));
    } catch (JSONException jSONException) {
      str = "uploadEvents to json error";
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      str = "sendData(): getBytes - Unsupported coding format!!";
    } 
    mn.op("DataReportHandler", str);
    return new byte[0];
  }
  
  private JSONArray no() {
    JSONArray jSONArray = new JSONArray();
    for (pq pq : this.pq) {
      try {
        JSONObject jSONObject = pq.pq();
        jSONArray.put(jSONObject);
      } catch (JSONException jSONException) {
        mn.no("DataReportHandler", "handleEvents: json error,Abandon this data");
      } 
    } 
    return jSONArray;
  }
  
  private void op() {
    if (no.mn(no.a(), "backup_event", 5242880)) {
      mn.no("DataReportHandler", "backup file reach max limited size, discard new event ");
      return;
    } 
    JSONArray jSONArray = no();
    String str = qr.mn(this.mn, this.no, this.qr);
    mn.no("DataReportHandler", "Update data cached into backup,spKey: ".concat(String.valueOf(str)));
    mn.mn(no.a(), "backup_event", str, jSONArray.toString());
  }
  
  private qr pq() {
    return mn.mn(this.pq, this.mn, this.no, this.qr, this.op);
  }
  
  public void mn() {
    String str = mn(this.mn, this.no);
    if (TextUtils.isEmpty(str) && !"preins".equals(this.no)) {
      mn.op("DataReportHandler", "collectUrl is empty");
      return;
    } 
    if (!"_hms_config_tag".equals(this.mn) && !"_openness_config_tag".equals(this.mn))
      op(); 
    qr qr = pq();
    if (qr != null) {
      byte[] arrayOfByte = mn(qr);
      if (arrayOfByte.length == 0) {
        mn.op("DataReportHandler", "request body is empty");
        return;
      } 
      mn mn = new mn(arrayOfByte, str, this.mn, this.no, this.qr, this.pq);
      no.no().mn((mn)mn);
      return;
    } 
    pq pq = new pq(this.pq, this.mn, this.qr, this.no);
    no.mn().mn((mn)pq);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\pq\op.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */