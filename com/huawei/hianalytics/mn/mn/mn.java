package com.huawei.hianalytics.mn.mn;

import com.huawei.hianalytics.mn.no.op.mn.no;
import com.huawei.hianalytics.mn.no.op.mn.op;
import com.huawei.hianalytics.mn.no.op.mn.qr;

public abstract class mn {
  public static boolean a(String paramString1, String paramString2) {
    no no = b(paramString1, paramString2);
    return (no != null && no.no());
  }
  
  private static no b(String paramString1, String paramString2) {
    qr qr = com.huawei.hianalytics.mn.no.op.mn.mn.mn().mn(paramString1);
    if (qr != null) {
      op op = qr.mn(paramString2);
      if (op != null)
        return op.no(); 
    } 
    return null;
  }
  
  public static String mn(String paramString1, String paramString2) {
    no no = b(paramString1, paramString2);
    return (no != null) ? no.qr() : "";
  }
  
  public static String no(String paramString1, String paramString2) {
    no no = b(paramString1, paramString2);
    return (no != null) ? no.rs() : "";
  }
  
  public static String op(String paramString1, String paramString2) {
    no no = b(paramString1, paramString2);
    return (no != null) ? no.st() : "";
  }
  
  public static String pq(String paramString1, String paramString2) {
    no no = b(paramString1, paramString2);
    return (no != null) ? no.tu() : "";
  }
  
  public static boolean qr(String paramString1, String paramString2) {
    qr qr = com.huawei.hianalytics.mn.no.op.mn.mn.mn().mn(paramString1);
    if (qr != null) {
      op op = qr.mn(paramString2);
      if (op != null)
        return op.qr(); 
    } 
    return false;
  }
  
  public static boolean rs(String paramString1, String paramString2) {
    qr qr = com.huawei.hianalytics.mn.no.op.mn.mn.mn().mn(paramString1);
    if (qr != null) {
      op op = qr.mn(paramString2);
      if (op != null)
        return op.rs(); 
    } 
    return false;
  }
  
  public static boolean st(String paramString1, String paramString2) {
    no no = b(paramString1, paramString2);
    return (no != null && no.mn());
  }
  
  public static boolean tu(String paramString1, String paramString2) {
    no no = b(paramString1, paramString2);
    return (no != null && no.op());
  }
  
  public static boolean uv(String paramString1, String paramString2) {
    no no = b(paramString1, paramString2);
    return (no != null && no.pq());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\mn\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */