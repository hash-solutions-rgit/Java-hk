package com.huawei.hianalytics.mn.no.a.mn;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.mn.op;
import com.huawei.hianalytics.mn.no.a.no.no;
import com.huawei.hianalytics.mn.no.a.no.op;
import com.huawei.hianalytics.mn.no.a.op.no;
import com.huawei.hianalytics.mn.no.b.qr;
import com.huawei.hianalytics.mn.no.b.st;
import com.huawei.hianalytics.mn.no.no.op;
import com.huawei.hianalytics.mn.no.pq.rs;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class mn {
  private static mn mn;
  
  private static Map<String, Long> op = new HashMap<String, Long>();
  
  private Context no;
  
  public static mn mn() {
    return no();
  }
  
  private static void mn(String paramString1, String paramString2, long paramLong1, long paramLong2, JSONObject paramJSONObject, String paramString3, String paramString4) {
    no no = new no(paramString3, qr.mn(paramJSONObject, paramString2, String.valueOf(paramLong2), paramString4), paramString1, "oper", paramLong1);
    no.mn().mn((com.huawei.hianalytics.mn.no.a.op.mn)no);
  }
  
  private static mn no() {
    // Byte code:
    //   0: ldc com/huawei/hianalytics/mn/no/a/mn/mn
    //   2: monitorenter
    //   3: getstatic com/huawei/hianalytics/mn/no/a/mn/mn.mn : Lcom/huawei/hianalytics/mn/no/a/mn/mn;
    //   6: ifnonnull -> 21
    //   9: new com/huawei/hianalytics/mn/no/a/mn/mn
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/huawei/hianalytics/mn/no/a/mn/mn.mn : Lcom/huawei/hianalytics/mn/no/a/mn/mn;
    //   21: getstatic com/huawei/hianalytics/mn/no/a/mn/mn.mn : Lcom/huawei/hianalytics/mn/no/a/mn/mn;
    //   24: astore_0
    //   25: ldc com/huawei/hianalytics/mn/no/a/mn/mn
    //   27: monitorexit
    //   28: aload_0
    //   29: areturn
    //   30: astore_0
    //   31: ldc com/huawei/hianalytics/mn/no/a/mn/mn
    //   33: monitorexit
    //   34: aload_0
    //   35: athrow
    // Exception table:
    //   from	to	target	type
    //   3	21	30	finally
    //   21	25	30	finally
  }
  
  private void no(Context paramContext) {
    String str1;
    String str2 = com.huawei.hianalytics.mn.no.no.mn.no(paramContext);
    no.no(str2);
    if (st.mn().no()) {
      String str = com.huawei.hianalytics.mn.no.uv.mn.no(paramContext, "global_v2", "app_ver", "");
      com.huawei.hianalytics.mn.no.uv.mn.mn(paramContext, "global_v2", "app_ver", str2);
      no.op(str);
      if (TextUtils.isEmpty(str)) {
        str1 = "app ver is first save!";
      } else {
        if (!str.equals(str2)) {
          com.huawei.hianalytics.mn.no.qr.mn.no("HiAnalyticsEventServer", "the appVers are different!");
          mn().mn("", "alltype", str);
        } 
        return;
      } 
    } else {
      str1 = "userManager.isUserUnlocked() == false";
    } 
    com.huawei.hianalytics.mn.no.qr.mn.no("HiAnalyticsEventServer", str1);
  }
  
  private static void op(String paramString1, String paramString2, String paramString3, JSONObject paramJSONObject) {
    long l1;
    long l3 = System.currentTimeMillis();
    boolean bool = op.containsKey(paramString1);
    long l2 = 0L;
    if (bool) {
      l1 = ((Long)op.get(paramString1)).longValue();
    } else {
      l1 = 0L;
    } 
    if (l1 == 0L) {
      l1 = l2;
    } else {
      l1 = l3 - l1;
    } 
    mn(paramString1, paramString3, l3, l1, paramJSONObject, paramString2, "OnPause");
  }
  
  public void mn(Context paramContext) {
    this.no = paramContext;
    no(paramContext);
    com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().op(com.huawei.hianalytics.mn.no.no.mn.mn());
  }
  
  public void mn(String paramString, int paramInt) {
    if (this.no == null) {
      com.huawei.hianalytics.mn.no.qr.mn.op("HiAnalyticsEventServer", "onReport() null context or SDK was not init.");
      return;
    } 
    com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "onReport: Before calling runtaskhandler()");
    mn(paramString, qr.mn(paramInt), no.rs());
  }
  
  public void mn(String paramString1, int paramInt, String paramString2, JSONObject paramJSONObject) {
    long l2 = System.currentTimeMillis();
    long l1 = l2;
    if (2 == paramInt)
      l1 = qr.mn("yyyy-MM-dd", l2); 
    no no = new no(paramString2, paramJSONObject, paramString1, qr.mn(paramInt), l1);
    no.mn().mn((com.huawei.hianalytics.mn.no.a.op.mn)no);
  }
  
  public void mn(String paramString1, int paramInt, String paramString2, JSONObject paramJSONObject, long paramLong) {
    (new rs(paramString1, qr.mn(paramInt), paramString2, paramJSONObject.toString(), paramLong)).mn();
  }
  
  public void mn(String paramString1, String paramString2) {
    if (op.uv(paramString1, paramString2)) {
      long l1 = op.e(paramString1, paramString2);
      long l2 = System.currentTimeMillis();
      if (l2 - l1 > 30000L) {
        com.huawei.hianalytics.mn.no.qr.mn.mn("HiAnalyticsEventServer", "begin to call onReport!");
        op.mn(paramString1, paramString2, l2);
        mn(paramString1, paramString2, no.rs());
        return;
      } 
      com.huawei.hianalytics.mn.no.qr.mn.op("HiAnalyticsEventServer", "autoReport timeout. interval < 30s ");
      return;
    } 
    com.huawei.hianalytics.mn.no.qr.mn.no("HiAnalyticsEventServer", "auto report is closed tag:".concat(String.valueOf(paramString1)));
  }
  
  public void mn(String paramString1, String paramString2, String paramString3) {
    if (op.a(paramString1, paramString2)) {
      String str = op.mn(this.no);
      if (!"WIFI".equals(str)) {
        com.huawei.hianalytics.mn.no.qr.mn.no("HiAnalyticsEventServer", "strNetworkType is :".concat(String.valueOf(str)));
        return;
      } 
    } 
    op op = new op(paramString1, paramString2, paramString3);
    no.mn().mn((com.huawei.hianalytics.mn.no.a.op.mn)op);
  }
  
  public void mn(String paramString1, String paramString2, String paramString3, JSONObject paramJSONObject) {
    if (this.no == null) {
      com.huawei.hianalytics.mn.no.qr.mn.op("HiAnalyticsEventServer", "onPause null context or SDK was not init.");
      return;
    } 
    op(paramString1, paramString2, paramString3, paramJSONObject);
    op.put(paramString1, Long.valueOf(0L));
  }
  
  public void mn(String paramString1, String paramString2, JSONObject paramJSONObject) {
    mn(paramString1, "$AppOnPause", paramString2, paramJSONObject);
  }
  
  public void no(String paramString1, String paramString2, String paramString3, JSONObject paramJSONObject) {
    long l = System.currentTimeMillis();
    op.put(paramString1, Long.valueOf(l));
    mn(paramString1, paramString3, l, 0L, paramJSONObject, paramString2, "OnResume");
  }
  
  public void no(String paramString1, String paramString2, JSONObject paramJSONObject) {
    no(paramString1, "$AppOnResume", paramString2, paramJSONObject);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\a\mn\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */