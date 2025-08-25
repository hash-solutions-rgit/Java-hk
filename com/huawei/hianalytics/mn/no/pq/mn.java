package com.huawei.hianalytics.mn.no.pq;

import android.text.TextUtils;
import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.no.mn.no;
import com.huawei.hianalytics.mn.no.st.no;

public class mn {
  private static mn mn = new mn();
  
  private final Object no = new Object();
  
  private String op;
  
  public static mn mn() {
    return mn;
  }
  
  private String op() {
    String str2 = no.mn().op();
    String str1 = com.huawei.hianalytics.mn.no.uv.mn.no(no.a(), "global_v2", "common_prop", "");
    return no.mn().mn(no.mn.mn).mn(str2, str1);
  }
  
  private void pq() {
    String str = no.mn().op();
    str = no.mn().mn(no.mn.mn).no(str, this.op);
    com.huawei.hianalytics.mn.no.uv.mn.mn(no.a(), "global_v2", "common_prop", str);
  }
  
  public void mn(String paramString) {
    synchronized (this.no) {
      this.op = paramString;
      pq();
      return;
    } 
  }
  
  public String no() {
    synchronized (this.no) {
      if (TextUtils.isEmpty(this.op))
        this.op = op(); 
      return this.op;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\pq\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */