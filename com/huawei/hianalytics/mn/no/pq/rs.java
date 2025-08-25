package com.huawei.hianalytics.mn.no.pq;

import com.huawei.hianalytics.mn.mn.mn;
import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.no.op.no.pq;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.no.tu.mn;
import com.huawei.hianalytics.mn.no.tu.no;
import java.util.ArrayList;
import java.util.UUID;

public class rs {
  private String mn;
  
  private String no;
  
  private String op;
  
  private String pq;
  
  private long qr;
  
  public rs(String paramString1, String paramString2, String paramString3, String paramString4, long paramLong) {
    this.mn = paramString1;
    this.no = paramString2;
    this.op = paramString3;
    this.pq = paramString4;
    this.qr = paramLong;
  }
  
  public void mn() {
    mn.no("StreamEventHandler", "Begin to handle stream events...");
    pq pq = new pq();
    pq.no(this.op);
    pq.mn(this.no);
    pq.op(this.pq);
    pq.pq(String.valueOf(this.qr));
    if ("oper".equals(this.no) && mn.qr(this.mn, "oper")) {
      no no = mn.mn().mn(this.mn, this.qr);
      String str1 = no.mn();
      boolean bool = no.no();
      pq.qr(str1);
      pq.rs(String.valueOf(Boolean.valueOf(bool)));
    } 
    String str = UUID.randomUUID().toString().replace("-", "");
    ArrayList<pq> arrayList = new ArrayList();
    arrayList.add(pq);
    (new op(this.mn, this.no, no.rs(), arrayList, str)).mn();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\pq\rs.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */