package com.huawei.hianalytics.mn.no.tu;

import java.util.Calendar;
import java.util.UUID;

public class no {
  private long mn = 1800000L;
  
  private long no = 30000L;
  
  private volatile boolean op = false;
  
  private volatile long pq = 0L;
  
  private mn qr = null;
  
  public String mn() {
    mn mn1 = this.qr;
    if (mn1 == null) {
      com.huawei.hianalytics.mn.no.qr.mn.op("SessionWrapper", "getSessionName(): session not prepared. onEvent() must be called first.");
      return "";
    } 
    return mn1.mn;
  }
  
  void mn(long paramLong) {
    mn mn1 = this.qr;
    if (mn1 == null) {
      com.huawei.hianalytics.mn.no.qr.mn.no("SessionWrapper", "Session is first flush");
      this.qr = new mn(this, paramLong);
      return;
    } 
    mn1.mn(paramLong);
  }
  
  public boolean no() {
    mn mn1 = this.qr;
    if (mn1 == null) {
      com.huawei.hianalytics.mn.no.qr.mn.op("SessionWrapper", "isFirstEvent(): session not prepared. onEvent() must be called first.");
      return false;
    } 
    return mn1.no;
  }
  
  public void op() {
    this.qr = null;
    this.pq = 0L;
    this.op = false;
  }
  
  class mn {
    String mn = UUID.randomUUID().toString().replace("-", "");
    
    boolean no;
    
    final no op;
    
    private long pq;
    
    mn(no this$0, long param1Long) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(this.mn);
      stringBuilder.append("_");
      stringBuilder.append(param1Long);
      this.mn = stringBuilder.toString();
      this.pq = param1Long;
      this.no = true;
      no.mn(this$0, false);
    }
    
    private boolean mn(long param1Long1, long param1Long2) {
      Calendar calendar1 = Calendar.getInstance();
      calendar1.setTimeInMillis(param1Long1);
      Calendar calendar2 = Calendar.getInstance();
      calendar2.setTimeInMillis(param1Long2);
      return (calendar1.get(1) != calendar2.get(1) || calendar1.get(6) != calendar2.get(6));
    }
    
    private void no(long param1Long) {
      com.huawei.hianalytics.mn.no.qr.mn.no("SessionWrapper", "getNewSession() session is flush!");
      String str = UUID.randomUUID().toString();
      this.mn = str;
      this.mn = str.replace("-", "");
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(this.mn);
      stringBuilder.append("_");
      stringBuilder.append(param1Long);
      this.mn = stringBuilder.toString();
      this.pq = param1Long;
      this.no = true;
    }
    
    private boolean no(long param1Long1, long param1Long2) {
      return (param1Long2 - param1Long1 >= no.no(this.op));
    }
    
    void mn(long param1Long) {
      if (no.mn(this.op)) {
        no.mn(this.op, false);
        no(param1Long);
        return;
      } 
      if (no(this.pq, param1Long) || mn(this.pq, param1Long)) {
        no(param1Long);
        return;
      } 
      this.pq = param1Long;
      this.no = false;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\tu\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */