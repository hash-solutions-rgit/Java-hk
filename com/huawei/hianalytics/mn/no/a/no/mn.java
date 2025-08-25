package com.huawei.hianalytics.mn.no.a.no;

import com.huawei.hianalytics.mn.no.a.op.mn;
import com.huawei.hianalytics.mn.no.a.op.no;
import com.huawei.hianalytics.mn.no.op.no.pq;
import com.huawei.hianalytics.mn.no.rs.no;
import com.huawei.hianalytics.mn.no.rs.op;
import java.util.List;
import java.util.Map;

public class mn implements mn {
  private byte[] mn;
  
  private String no;
  
  private String op;
  
  private String pq;
  
  private String qr;
  
  private List<pq> rs;
  
  public mn(byte[] paramArrayOfbyte, String paramString1, String paramString2, String paramString3, String paramString4, List<pq> paramList) {
    this.mn = (byte[])paramArrayOfbyte.clone();
    this.no = paramString1;
    this.op = paramString2;
    this.qr = paramString3;
    this.pq = paramString4;
    this.rs = paramList;
  }
  
  private op mn(Map<String, String> paramMap) {
    return no.mn(this.no, this.mn, paramMap);
  }
  
  private Map<String, String> mn() {
    return com.huawei.hianalytics.mn.pq.mn.op(this.op, this.qr, this.pq);
  }
  
  private void no() {
    pq pq = new pq(this.rs, this.op, this.pq, this.qr);
    no.mn().mn(pq);
  }
  
  public void run() {
    com.huawei.hianalytics.mn.no.qr.mn.no("DataSendTask", "send data running");
    int i = mn(mn()).mn();
    if (i != 200) {
      no();
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder("events PostRequest sendevent TYPE : %s, TAG : %s, resultCode: %d ,reqID:");
    stringBuilder.append(this.pq);
    com.huawei.hianalytics.mn.no.qr.mn.mn("DataSendTask", stringBuilder.toString(), new Object[] { this.qr, this.op, Integer.valueOf(i) });
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\a\no\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */