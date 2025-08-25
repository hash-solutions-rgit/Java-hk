package com.huawei.hianalytics.scankit;

import android.content.Context;
import com.huawei.hianalytics.mn.no.b.st;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.rs.mn;
import com.huawei.hianalytics.mn.rs.op;
import java.util.LinkedHashMap;

public abstract class HiAnalytics {
  private static op defaultInstance;
  
  public static void clearCachedData() {
    if (st.mn().no())
      mn.mn().no(); 
  }
  
  private static op getDefaultInstance() {
    // Byte code:
    //   0: ldc com/huawei/hianalytics/scankit/HiAnalytics
    //   2: monitorenter
    //   3: getstatic com/huawei/hianalytics/scankit/HiAnalytics.defaultInstance : Lcom/huawei/hianalytics/mn/rs/op;
    //   6: ifnonnull -> 18
    //   9: invokestatic mn : ()Lcom/huawei/hianalytics/scankit/mn;
    //   12: invokevirtual no : ()Lcom/huawei/hianalytics/mn/rs/op;
    //   15: putstatic com/huawei/hianalytics/scankit/HiAnalytics.defaultInstance : Lcom/huawei/hianalytics/mn/rs/op;
    //   18: getstatic com/huawei/hianalytics/scankit/HiAnalytics.defaultInstance : Lcom/huawei/hianalytics/mn/rs/op;
    //   21: astore_0
    //   22: ldc com/huawei/hianalytics/scankit/HiAnalytics
    //   24: monitorexit
    //   25: aload_0
    //   26: areturn
    //   27: astore_0
    //   28: ldc com/huawei/hianalytics/scankit/HiAnalytics
    //   30: monitorexit
    //   31: aload_0
    //   32: athrow
    // Exception table:
    //   from	to	target	type
    //   3	18	27	finally
    //   18	22	27	finally
  }
  
  public static boolean getInitFlag() {
    return mn.mn().op();
  }
  
  public static void onEvent(int paramInt, String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    if (getDefaultInstance() != null && st.mn().no()) {
      if (paramInt == 1 || paramInt == 0) {
        defaultInstance.mn(paramInt, paramString, paramLinkedHashMap);
        return;
      } 
      mn.no("hmsSdk", "Data type no longer collects range.type: ".concat(String.valueOf(paramInt)));
    } 
  }
  
  @Deprecated
  public static void onEvent(Context paramContext, String paramString1, String paramString2) {
    if (getDefaultInstance() != null)
      defaultInstance.mn(paramContext, paramString1, paramString2); 
  }
  
  public static void onEvent(String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    if (getDefaultInstance() != null && st.mn().no())
      defaultInstance.mn(0, paramString, paramLinkedHashMap); 
  }
  
  public static void onPause(Context paramContext) {
    if (getDefaultInstance() != null && st.mn().no())
      defaultInstance.mn(paramContext); 
  }
  
  public static void onPause(Context paramContext, LinkedHashMap<String, String> paramLinkedHashMap) {
    if (getDefaultInstance() != null && st.mn().no())
      defaultInstance.mn(paramContext, paramLinkedHashMap); 
  }
  
  public static void onPause(String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    if (getDefaultInstance() != null && st.mn().no())
      defaultInstance.mn(paramString, paramLinkedHashMap); 
  }
  
  public static void onReport() {
    if (getDefaultInstance() != null && st.mn().no())
      defaultInstance.mn(-1); 
  }
  
  @Deprecated
  public static void onReport(Context paramContext) {
    if (getDefaultInstance() != null && st.mn().no())
      defaultInstance.mn(paramContext, -1); 
  }
  
  public static void onResume(Context paramContext) {
    if (getDefaultInstance() != null && st.mn().no())
      defaultInstance.no(paramContext); 
  }
  
  public static void onResume(Context paramContext, LinkedHashMap<String, String> paramLinkedHashMap) {
    if (getDefaultInstance() != null && st.mn().no())
      defaultInstance.no(paramContext, paramLinkedHashMap); 
  }
  
  public static void onResume(String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    if (getDefaultInstance() != null && st.mn().no())
      defaultInstance.no(paramString, paramLinkedHashMap); 
  }
  
  public static void onStreamEvent(int paramInt, String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    if (getDefaultInstance() != null && st.mn().no()) {
      if (paramInt == 1 || paramInt == 0) {
        defaultInstance.no(paramInt, paramString, paramLinkedHashMap);
        return;
      } 
      mn.no("hmsSdk", "Data type no longer collects range.type: ".concat(String.valueOf(paramInt)));
    } 
  }
  
  public static void setIsOaidTracking(boolean paramBoolean) {
    if (getDefaultInstance() != null) {
      defaultInstance.mn(1, paramBoolean);
      defaultInstance.mn(0, paramBoolean);
    } 
  }
  
  public static void setOAID(String paramString) {
    if (getDefaultInstance() != null) {
      defaultInstance.no(1, paramString);
      defaultInstance.no(0, paramString);
    } 
  }
  
  public static void setUPID(String paramString) {
    if (getDefaultInstance() != null) {
      defaultInstance.mn(1, paramString);
      defaultInstance.mn(0, paramString);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\scankit\HiAnalytics.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */