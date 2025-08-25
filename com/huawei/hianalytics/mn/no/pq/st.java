package com.huawei.hianalytics.mn.no.pq;

import android.text.TextUtils;
import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.no.b.pq;
import com.huawei.hianalytics.mn.no.mn.no;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

public class st {
  private static st mn = new st();
  
  private mn no = new mn(this);
  
  public static st mn() {
    return mn;
  }
  
  private String rs() {
    Closeable closeable;
    Exception exception;
    try {
      InputStream inputStream = no.a().getResources().getAssets().open("hianalytics_njjn");
      closeable = inputStream;
    } catch (IOException null) {
      exception = null;
      closeable = (Closeable)exception;
      com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "read pubKey error,the file is corrupted");
      return null;
    } finally {
      exception = null;
    } 
    pq.mn(closeable);
    throw exception;
  }
  
  public void no() {
    long l2 = qr();
    if (l2 == 0L) {
      long l = System.currentTimeMillis();
      String str3 = rs();
      if (TextUtils.isEmpty(str3)) {
        com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "get rsa pubkey config error");
        return;
      } 
      String str1 = no.mn().no(no.mn.mn);
      String str2 = no.mn().mn(no.mn.no).no(str3, str1);
      this.no.mn(str3);
      this.no.mn(l);
      this.no.no(str1);
      this.no.op(str2);
      return;
    } 
    long l1 = System.currentTimeMillis();
    if (l1 - l2 > 43200000L) {
      String str2 = this.no.mn;
      String str1 = no.mn().no(no.mn.mn);
      str2 = no.mn().mn(no.mn.no).no(str2, str1);
      this.no.mn(l1);
      this.no.no(str1);
      this.no.op(str2);
    } 
  }
  
  public String op() {
    return this.no.no;
  }
  
  public String pq() {
    return this.no.op;
  }
  
  public long qr() {
    return this.no.pq;
  }
  
  class mn {
    String mn;
    
    String no;
    
    String op;
    
    long pq = 0L;
    
    final st qr;
    
    mn(st this$0) {}
    
    void mn(long param1Long) {
      (st.mn(this.qr)).pq = param1Long;
    }
    
    void mn(String param1String) {
      (st.mn(this.qr)).mn = param1String;
    }
    
    void no(String param1String) {
      (st.mn(this.qr)).no = param1String;
    }
    
    void op(String param1String) {
      (st.mn(this.qr)).op = param1String;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\pq\st.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */