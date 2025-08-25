package com.huawei.hianalytics.mn.no.no;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.mn.mn;
import com.huawei.hianalytics.mn.mn.op;
import com.huawei.hianalytics.mn.no.b.op;
import com.huawei.hianalytics.mn.no.op.mn.mn;
import com.huawei.hianalytics.mn.no.op.mn.pq;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.op.no.op;

public abstract class no {
  public static String mn(Context paramContext, String paramString1, String paramString2) {
    if (!TextUtils.isEmpty(mn.op(paramString1, paramString2)))
      return mn.op(paramString1, paramString2); 
    mn.no("hmsSdk", "getAndroidId(): to getConfigByType()");
    return op(paramContext, paramString1, paramString2);
  }
  
  public static String no(Context paramContext, String paramString1, String paramString2) {
    if (paramString2.equals("oper"))
      return pq(paramContext, paramString1, paramString2); 
    if (paramString2.equals("maint"))
      return pq(paramContext, paramString1, paramString2); 
    if (paramString2.equals("diffprivacy"))
      return pq(paramContext, paramString1, paramString2); 
    if (paramString2.equals("preins"))
      return pq(paramContext, paramString1, paramString2); 
    mn.op("hmsSdk", "getChannel(): Invalid type: ".concat(String.valueOf(paramString2)));
    return "";
  }
  
  private static String op(Context paramContext, String paramString1, String paramString2) {
    if (mn.uv(paramString1, paramString2)) {
      if (TextUtils.isEmpty(com.huawei.hianalytics.mn.mn.no.op())) {
        String str = op.op(paramContext);
        mn.mn().op().rs(str);
      } 
      return com.huawei.hianalytics.mn.mn.no.op();
    } 
    return "";
  }
  
  private static String pq(Context paramContext, String paramString1, String paramString2) {
    if (!TextUtils.isEmpty(op.no(paramString1, paramString2)))
      return op.no(paramString1, paramString2); 
    pq pq = mn.mn().op();
    if (TextUtils.isEmpty(pq.qr())) {
      paramString1 = op.pq(paramContext);
      String str = paramString1;
      if (!op.mn("channel", paramString1, 256))
        str = ""; 
      pq.no(str);
    } 
    return pq.qr();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\no\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */