package com.huawei.hianalytics.mn.no.a.no;

import android.content.Context;
import android.util.Pair;
import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.no.a.op.mn;
import com.huawei.hianalytics.mn.no.b.no;
import com.huawei.hianalytics.mn.no.b.qr;
import com.huawei.hianalytics.mn.no.op.no.pq;
import com.huawei.hianalytics.mn.no.pq.mn;
import com.huawei.hianalytics.mn.no.pq.no;
import com.huawei.hianalytics.mn.no.pq.qr;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.no.st.no;
import com.huawei.hianalytics.mn.no.uv.mn;
import java.util.List;
import java.util.Map;

public class op implements mn {
  private Context mn = no.a();
  
  private String no;
  
  private String op;
  
  private String pq;
  
  public op(String paramString1, String paramString2, String paramString3) {
    this.no = paramString1;
    this.op = paramString2;
    this.pq = paramString3;
  }
  
  private void mn(String paramString, List<pq> paramList) {
    Pair pair = qr.mn(paramString);
    (new no(paramList, (String)pair.first, (String)pair.second, this.pq)).mn();
  }
  
  public void run() {
    mn.no("EventReportTask", "eventReportTask is running");
    boolean bool = no.mn(this.mn);
    if (bool) {
      mn.no("EventReportTask", "workKey is refresh,begin report all data");
      this.op = "alltype";
    } 
    Map map = qr.mn(this.mn, this.no, this.op);
    if (map.size() == 0) {
      mn.mn("EventReportTask", "no have events to report: tag:%s : type:%s", new Object[] { this.no, this.op });
      return;
    } 
    for (Map.Entry entry : map.entrySet())
      mn((String)entry.getKey(), (List<pq>)entry.getValue()); 
    if ("alltype".equals(this.op)) {
      mn.mn(this.mn, "stat_v2_1", new String[0]);
      mn.mn(this.mn, "cached_v2_1", new String[0]);
    } else {
      String str = qr.mn(this.no, this.op);
      mn.mn(this.mn, "stat_v2_1", new String[] { str });
      mn.mn(this.mn, "cached_v2_1", new String[] { str });
    } 
    if (bool) {
      mn.no("EventReportTask", "refresh local key");
      no.mn().no();
      String str = mn.mn().no();
      mn.mn().mn(str);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\a\no\op.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */