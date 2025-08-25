package com.huawei.hms.framework.network.grs.b;

import android.content.Context;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.framework.common.hianalytics.LinkedHashMapPack;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.json.JSONArray;

public class e {
  public static void a(ArrayList<d> paramArrayList, long paramLong, JSONArray paramJSONArray, Context paramContext) {
    if (paramContext != null && paramArrayList != null && paramArrayList.size() > 0 && HianalyticsHelper.getInstance().isEnableReportNoSeed(paramContext))
      HianalyticsHelper.getInstance().getReportExecutor().submit(new Runnable(paramLong, paramContext, paramArrayList, paramJSONArray) {
            final long a;
            
            final Context b;
            
            final ArrayList c;
            
            final JSONArray d;
            
            public void run() {
              // Byte code:
              //   0: new com/huawei/hms/framework/network/grs/b/b/a
              //   3: dup
              //   4: invokespecial <init> : ()V
              //   7: astore_2
              //   8: aload_2
              //   9: ldc 'total_time'
              //   11: aload_0
              //   12: getfield a : J
              //   15: invokevirtual put : (Ljava/lang/String;J)Lcom/huawei/hms/framework/common/hianalytics/HianalyticsBaseData;
              //   18: pop
              //   19: aload_2
              //   20: ldc 'network_type'
              //   22: aload_0
              //   23: getfield b : Landroid/content/Context;
              //   26: invokestatic getNetworkType : (Landroid/content/Context;)I
              //   29: i2l
              //   30: invokevirtual put : (Ljava/lang/String;J)Lcom/huawei/hms/framework/common/hianalytics/HianalyticsBaseData;
              //   33: pop
              //   34: aload_0
              //   35: getfield c : Ljava/util/ArrayList;
              //   38: invokevirtual iterator : ()Ljava/util/Iterator;
              //   41: astore_3
              //   42: aload_3
              //   43: invokeinterface hasNext : ()Z
              //   48: ifeq -> 91
              //   51: aload_3
              //   52: invokeinterface next : ()Ljava/lang/Object;
              //   57: checkcast com/huawei/hms/framework/network/grs/b/d
              //   60: astore #4
              //   62: aload #4
              //   64: invokevirtual h : ()Z
              //   67: ifeq -> 42
              //   70: aload_2
              //   71: aload #4
              //   73: invokestatic a : (Lcom/huawei/hms/framework/network/grs/b/d;)Ljava/util/LinkedHashMap;
              //   76: invokevirtual put : (Ljava/util/LinkedHashMap;)Lcom/huawei/hms/framework/common/hianalytics/HianalyticsBaseData;
              //   79: pop
              //   80: aload_3
              //   81: invokeinterface remove : ()V
              //   86: iconst_1
              //   87: istore_1
              //   88: goto -> 93
              //   91: iconst_0
              //   92: istore_1
              //   93: iload_1
              //   94: ifne -> 144
              //   97: aload_0
              //   98: getfield c : Ljava/util/ArrayList;
              //   101: invokevirtual size : ()I
              //   104: ifle -> 144
              //   107: aload_0
              //   108: getfield c : Ljava/util/ArrayList;
              //   111: astore_3
              //   112: aload_3
              //   113: aload_3
              //   114: invokevirtual size : ()I
              //   117: iconst_1
              //   118: isub
              //   119: invokevirtual get : (I)Ljava/lang/Object;
              //   122: checkcast com/huawei/hms/framework/network/grs/b/d
              //   125: astore_3
              //   126: aload_2
              //   127: aload_3
              //   128: invokestatic a : (Lcom/huawei/hms/framework/network/grs/b/d;)Ljava/util/LinkedHashMap;
              //   131: invokevirtual put : (Ljava/util/LinkedHashMap;)Lcom/huawei/hms/framework/common/hianalytics/HianalyticsBaseData;
              //   134: pop
              //   135: aload_0
              //   136: getfield c : Ljava/util/ArrayList;
              //   139: aload_3
              //   140: invokevirtual remove : (Ljava/lang/Object;)Z
              //   143: pop
              //   144: aload_0
              //   145: getfield c : Ljava/util/ArrayList;
              //   148: invokevirtual size : ()I
              //   151: ifle -> 206
              //   154: aload_0
              //   155: getfield c : Ljava/util/ArrayList;
              //   158: invokevirtual iterator : ()Ljava/util/Iterator;
              //   161: astore #4
              //   163: aload #4
              //   165: invokeinterface hasNext : ()Z
              //   170: ifeq -> 206
              //   173: new org/json/JSONObject
              //   176: dup
              //   177: aload #4
              //   179: invokeinterface next : ()Ljava/lang/Object;
              //   184: checkcast com/huawei/hms/framework/network/grs/b/d
              //   187: invokestatic a : (Lcom/huawei/hms/framework/network/grs/b/d;)Ljava/util/LinkedHashMap;
              //   190: invokespecial <init> : (Ljava/util/Map;)V
              //   193: astore_3
              //   194: aload_0
              //   195: getfield d : Lorg/json/JSONArray;
              //   198: aload_3
              //   199: invokevirtual put : (Ljava/lang/Object;)Lorg/json/JSONArray;
              //   202: pop
              //   203: goto -> 163
              //   206: aload_0
              //   207: getfield d : Lorg/json/JSONArray;
              //   210: invokevirtual length : ()I
              //   213: ifle -> 230
              //   216: aload_2
              //   217: ldc 'failed_info'
              //   219: aload_0
              //   220: getfield d : Lorg/json/JSONArray;
              //   223: invokevirtual toString : ()Ljava/lang/String;
              //   226: invokevirtual put : (Ljava/lang/String;Ljava/lang/String;)Lcom/huawei/hms/framework/common/hianalytics/HianalyticsBaseData;
              //   229: pop
              //   230: ldc 'HaReportHelper'
              //   232: ldc 'grssdk report data to aiops is: %s'
              //   234: iconst_1
              //   235: anewarray java/lang/Object
              //   238: dup
              //   239: iconst_0
              //   240: new org/json/JSONObject
              //   243: dup
              //   244: aload_2
              //   245: invokevirtual get : ()Ljava/util/LinkedHashMap;
              //   248: invokespecial <init> : (Ljava/util/Map;)V
              //   251: aastore
              //   252: invokestatic d : (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
              //   255: invokestatic getInstance : ()Lcom/huawei/hms/framework/common/hianalytics/HianalyticsHelper;
              //   258: aload_2
              //   259: invokevirtual get : ()Ljava/util/LinkedHashMap;
              //   262: ldc 'networkkit_grs'
              //   264: invokevirtual onEvent : (Ljava/util/LinkedHashMap;Ljava/lang/String;)V
              //   267: return
            }
          }); 
  }
  
  private static LinkedHashMap<String, String> b(d paramd) {
    LinkedHashMapPack linkedHashMapPack = new LinkedHashMapPack();
    Exception exception = paramd.j();
    if (exception != null) {
      linkedHashMapPack.put("error_code", ExceptionCode.getErrorCodeFromException(exception));
      linkedHashMapPack.put("exception_name", exception.getClass().getSimpleName());
      linkedHashMapPack.put("message", StringUtils.anonymizeMessage(exception.getMessage()));
    } else {
      linkedHashMapPack.put("error_code", paramd.l());
      linkedHashMapPack.put("exception_name", paramd.g());
    } 
    try {
      URL uRL = new URL();
      this(paramd.k());
      linkedHashMapPack.put("domain", uRL.getHost());
    } catch (MalformedURLException malformedURLException) {
      Logger.w("HaReportHelper", "report host MalformedURLException", malformedURLException);
    } 
    linkedHashMapPack.put("req_start_time", paramd.a());
    linkedHashMapPack.put("req_end_time", paramd.b());
    linkedHashMapPack.put("req_total_time", paramd.m());
    return linkedHashMapPack.getAll();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\b\e.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */