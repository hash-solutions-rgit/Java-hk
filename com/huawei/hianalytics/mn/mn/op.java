package com.huawei.hianalytics.mn.mn;

import com.huawei.hianalytics.mn.no.op.mn.mn;
import com.huawei.hianalytics.mn.no.op.mn.qr;
import java.util.Map;

public abstract class op {
  public static boolean a(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.f() : false;
  }
  
  public static boolean b(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.d() : true;
  }
  
  public static Map<String, String> c(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.mn() : null;
  }
  
  public static String d(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.g() : "";
  }
  
  public static long e(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.h() : 0L;
  }
  
  private static com.huawei.hianalytics.mn.no.op.mn.op f(String paramString1, String paramString2) {
    qr qr = mn.mn().mn(paramString1);
    if (qr != null) {
      com.huawei.hianalytics.mn.no.op.mn.op op1;
      if ("alltype".equals(paramString2)) {
        op1 = qr.mn("oper");
        com.huawei.hianalytics.mn.no.op.mn.op op2 = op1;
        if (op1 == null)
          op2 = qr.mn("maint"); 
        return op2;
      } 
      return qr.mn((String)op1);
    } 
    return null;
  }
  
  public static String mn(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.c() : "";
  }
  
  public static void mn(String paramString1, String paramString2, long paramLong) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    if (op1 != null)
      op1.mn(paramLong); 
  }
  
  public static String no(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.st() : "";
  }
  
  public static String op(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.tu() : "";
  }
  
  public static String pq(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.uv() : "";
  }
  
  public static String qr(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.a() : "";
  }
  
  public static String rs(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.b() : "";
  }
  
  public static int st(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.op() : 7;
  }
  
  public static int tu(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.pq() : 10;
  }
  
  public static boolean uv(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.no.op.mn.op op1 = f(paramString1, paramString2);
    return (op1 != null) ? op1.e() : true;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\mn\op.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */