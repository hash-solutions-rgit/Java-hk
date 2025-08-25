package com.huawei.hianalytics.mn.no.a.no;

import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.no.a.op.mn;
import com.huawei.hianalytics.mn.no.b.no;
import com.huawei.hianalytics.mn.no.b.qr;
import com.huawei.hianalytics.mn.no.pq.qr;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.no.uv.mn;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

public class pq implements mn {
  private String mn;
  
  private String no;
  
  private String op;
  
  private List<com.huawei.hianalytics.mn.no.op.no.pq> pq;
  
  public pq(List<com.huawei.hianalytics.mn.no.op.no.pq> paramList, String paramString1, String paramString2, String paramString3) {
    this.mn = paramString1;
    this.no = paramString2;
    this.op = paramString3;
    this.pq = paramList;
  }
  
  private void mn() {
    String str = qr.mn(this.mn, this.op, this.no);
    mn.mn(no.a(), "backup_event", new String[] { str });
  }
  
  public void run() {
    List<com.huawei.hianalytics.mn.no.op.no.pq> list = this.pq;
    if (list == null || list.size() == 0) {
      mn.no("FailedEventHandlerTask", "failed events is empty");
      return;
    } 
    int i = no.uv();
    if (no.mn(no.a(), "cached_v2_1", i * 1048576)) {
      StringBuilder stringBuilder1 = new StringBuilder("The cacheFile is full,Can not writing data! reqID:");
      stringBuilder1.append(this.no);
      mn.op("FailedEventHandlerTask", stringBuilder1.toString());
      return;
    } 
    String str1 = qr.mn(this.mn, this.op);
    List<? extends com.huawei.hianalytics.mn.no.op.no.pq> list1 = (List)qr.no(no.a(), "cached_v2_1", str1).get(str1);
    if (list1 != null && list1.size() != 0)
      this.pq.addAll(list1); 
    JSONArray jSONArray = new JSONArray();
    for (com.huawei.hianalytics.mn.no.op.no.pq pq1 : this.pq) {
      try {
        jSONArray.put(pq1.pq());
      } catch (JSONException jSONException) {
        mn.op("FailedEventHandlerTask", "event to json error");
      } 
    } 
    String str2 = jSONArray.toString();
    i = no.tu();
    if (str2.length() > i * 1048576) {
      mn.op("FailedEventHandlerTask", "this failed data is too long,can not writing it");
      this.pq = null;
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder("data send failed, write to cache file...reqID:");
    stringBuilder.append(this.no);
    mn.no("FailedEventHandlerTask", stringBuilder.toString());
    mn.mn(no.a(), "cached_v2_1", str1, str2);
    mn();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\a\no\pq.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */