package com.huawei.hianalytics.mn.op.no;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.no.op.mn.mn;
import com.huawei.hianalytics.mn.no.op.mn.pq;
import com.huawei.hianalytics.mn.op.mn.mn;

public abstract class no {
  private mn mn(int paramInt, Context paramContext) {
    String str;
    if ((paramInt & 0x4) != 0 && (paramInt & 0x1) != 0)
      return new mn(com.huawei.hianalytics.mn.op.mn.no.no, mn(no(paramContext))); 
    if ((paramInt & 0x1) != 0) {
      String str1 = no(paramContext);
      str = str1;
      if (!TextUtils.isEmpty(str1))
        return new mn(com.huawei.hianalytics.mn.op.mn.no.op, str1); 
    } else {
      str = "";
    } 
    if ((paramInt & 0x2) != 0) {
      String str1 = op(paramContext);
      return new mn(com.huawei.hianalytics.mn.op.mn.no.mn, str1);
    } 
    return new mn(com.huawei.hianalytics.mn.op.mn.no.pq, str);
  }
  
  private mn no(int paramInt, Context paramContext) {
    String str;
    if (paramInt != 0) {
      String str1 = rs();
      str = str1;
      if (!TextUtils.isEmpty(str1))
        return new mn(com.huawei.hianalytics.mn.op.mn.no.no, str1); 
    } else {
      str = "";
    } 
    if ((paramInt & 0x2) != 0) {
      String str1 = op(paramContext);
      str = str1;
      if (!TextUtils.isEmpty(str1))
        return new mn(com.huawei.hianalytics.mn.op.mn.no.mn, str1); 
    } 
    if ((paramInt & 0x1) != 0) {
      String str1 = no(paramContext);
      return new mn(com.huawei.hianalytics.mn.op.mn.no.op, str1);
    } 
    return new mn(com.huawei.hianalytics.mn.op.mn.no.pq, str);
  }
  
  private String no(Context paramContext) {
    pq pq = mn.mn().op();
    if (TextUtils.isEmpty(pq.pq()))
      pq.mn(op.rs(paramContext)); 
    return pq.pq();
  }
  
  private String op(Context paramContext) {
    pq pq = mn.mn().op();
    if (TextUtils.isEmpty(pq.st()))
      pq.pq(op.qr(paramContext)); 
    return pq.st();
  }
  
  private boolean qr() {
    pq pq = mn.mn().op();
    if (TextUtils.isEmpty(pq.rs()))
      pq.op(op.mn()); 
    return !TextUtils.isEmpty(pq.rs());
  }
  
  private String rs() {
    pq pq = mn.mn().op();
    if (TextUtils.isEmpty(pq.tu()))
      pq.qr(op.op()); 
    return pq.tu();
  }
  
  public mn mn(Context paramContext) {
    mn mn;
    String str = mn();
    if (!TextUtils.isEmpty(str))
      return new mn(com.huawei.hianalytics.mn.op.mn.no.no, str); 
    str = no();
    if (!TextUtils.isEmpty(str))
      return new mn(com.huawei.hianalytics.mn.op.mn.no.mn, str); 
    boolean bool = qr();
    str = op();
    if (!TextUtils.isEmpty(str)) {
      mn = new mn();
      if (bool) {
        this(com.huawei.hianalytics.mn.op.mn.no.op, str);
        return mn;
      } 
      this(com.huawei.hianalytics.mn.op.mn.no.no, mn(str));
      return mn;
    } 
    return bool ? no(pq(), (Context)mn) : mn(pq(), (Context)mn);
  }
  
  public abstract String mn();
  
  public abstract String mn(String paramString);
  
  public abstract String no();
  
  public abstract String op();
  
  public abstract int pq();
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\op\no\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */