package com.huawei.hianalytics.mn.rs;

import android.content.Context;
import com.huawei.hianalytics.mn.no.a.mn.mn;
import com.huawei.hianalytics.mn.no.qr.mn;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final class no {
  private static no mn;
  
  private Context no;
  
  private final Object op = new Object();
  
  public static no mn() {
    if (mn == null)
      no(); 
    return mn;
  }
  
  private JSONObject mn(Map<String, String> paramMap) {
    JSONObject jSONObject = new JSONObject();
    if (paramMap != null)
      try {
        for (Map.Entry<String, String> entry : paramMap.entrySet())
          jSONObject.put((String)entry.getKey(), entry.getValue()); 
      } catch (JSONException jSONException) {
        mn.pq("HiAnalyticsEventManager", "Exception occured when transferring bundle to json");
      }  
    return jSONObject;
  }
  
  private static void no() {
    // Byte code:
    //   0: ldc com/huawei/hianalytics/mn/rs/no
    //   2: monitorenter
    //   3: getstatic com/huawei/hianalytics/mn/rs/no.mn : Lcom/huawei/hianalytics/mn/rs/no;
    //   6: ifnonnull -> 21
    //   9: new com/huawei/hianalytics/mn/rs/no
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/huawei/hianalytics/mn/rs/no.mn : Lcom/huawei/hianalytics/mn/rs/no;
    //   21: ldc com/huawei/hianalytics/mn/rs/no
    //   23: monitorexit
    //   24: return
    //   25: astore_0
    //   26: ldc com/huawei/hianalytics/mn/rs/no
    //   28: monitorexit
    //   29: aload_0
    //   30: athrow
    // Exception table:
    //   from	to	target	type
    //   3	21	25	finally
  }
  
  public final void mn(Context paramContext) {
    synchronized (this.op) {
      if (this.no != null)
        return; 
      this.no = paramContext;
      mn.mn().mn(paramContext);
      return;
    } 
  }
  
  public final void mn(String paramString, int paramInt) {
    mn.mn().mn(paramString, paramInt);
  }
  
  public final void mn(String paramString1, int paramInt, String paramString2, LinkedHashMap<String, String> paramLinkedHashMap) {
    JSONObject jSONObject = mn(paramLinkedHashMap);
    mn.mn().mn(paramString1, paramInt, paramString2, jSONObject);
  }
  
  public final void mn(String paramString, Context paramContext) {
    String str = paramContext.getClass().getCanonicalName();
    mn.mn().mn(paramString, str, new JSONObject());
  }
  
  public final void mn(String paramString1, Context paramContext, String paramString2, String paramString3) {
    JSONObject jSONObject = new JSONObject();
    try {
      jSONObject.put("_constants", paramString3);
      mn.mn().mn(paramString1, 0, paramString2, jSONObject);
      return;
    } catch (JSONException jSONException) {
      mn.op("HiAnalyticsEventManager", "onEvent():JSON structure Exception!");
      return;
    } 
  }
  
  public final void mn(String paramString, Context paramContext, LinkedHashMap<String, String> paramLinkedHashMap) {
    JSONObject jSONObject = mn(paramLinkedHashMap);
    String str = paramContext.getClass().getCanonicalName();
    mn.mn().mn(paramString, str, jSONObject);
  }
  
  public final void mn(String paramString1, String paramString2, LinkedHashMap<String, String> paramLinkedHashMap) {
    JSONObject jSONObject = mn(paramLinkedHashMap);
    mn.mn().mn(paramString1, paramString2, jSONObject);
  }
  
  public final void no(String paramString1, int paramInt, String paramString2, LinkedHashMap<String, String> paramLinkedHashMap) {
    JSONObject jSONObject = mn(paramLinkedHashMap);
    mn.mn().mn(paramString1, paramInt, paramString2, jSONObject, System.currentTimeMillis());
  }
  
  public final void no(String paramString, Context paramContext) {
    String str = paramContext.getClass().getCanonicalName();
    mn.mn().no(paramString, str, new JSONObject());
  }
  
  public final void no(String paramString, Context paramContext, LinkedHashMap<String, String> paramLinkedHashMap) {
    String str = paramContext.getClass().getCanonicalName();
    JSONObject jSONObject = mn(paramLinkedHashMap);
    mn.mn().no(paramString, str, jSONObject);
  }
  
  public final void no(String paramString1, String paramString2, LinkedHashMap<String, String> paramLinkedHashMap) {
    JSONObject jSONObject = mn(paramLinkedHashMap);
    mn.mn().no(paramString1, paramString2, jSONObject);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\rs\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */