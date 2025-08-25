package com.huawei.hms.framework.network.grs.b.a;

import android.content.Context;
import com.huawei.hms.framework.network.grs.b.b.c;

public class a {
  private static final String a = "a";
  
  private static c b;
  
  public static c a(Context paramContext) {
    // Byte code:
    //   0: ldc com/huawei/hms/framework/network/grs/b/a/a
    //   2: monitorenter
    //   3: getstatic com/huawei/hms/framework/network/grs/b/a/a.b : Lcom/huawei/hms/framework/network/grs/b/b/c;
    //   6: astore_3
    //   7: aload_3
    //   8: ifnull -> 16
    //   11: ldc com/huawei/hms/framework/network/grs/b/a/a
    //   13: monitorexit
    //   14: aload_3
    //   15: areturn
    //   16: ldc 'grs_sdk_server_config.json'
    //   18: aload_0
    //   19: invokestatic a : (Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;
    //   22: astore_0
    //   23: aload_0
    //   24: invokestatic isEmpty : (Ljava/lang/CharSequence;)Z
    //   27: istore_2
    //   28: aconst_null
    //   29: astore_3
    //   30: iload_2
    //   31: ifeq -> 39
    //   34: ldc com/huawei/hms/framework/network/grs/b/a/a
    //   36: monitorexit
    //   37: aconst_null
    //   38: areturn
    //   39: new org/json/JSONObject
    //   42: astore #4
    //   44: aload #4
    //   46: aload_0
    //   47: invokespecial <init> : (Ljava/lang/String;)V
    //   50: aload #4
    //   52: ldc 'grs_server'
    //   54: invokevirtual getJSONObject : (Ljava/lang/String;)Lorg/json/JSONObject;
    //   57: astore #4
    //   59: aload #4
    //   61: ldc 'grs_base_url'
    //   63: invokevirtual getJSONArray : (Ljava/lang/String;)Lorg/json/JSONArray;
    //   66: astore #5
    //   68: aload_3
    //   69: astore_0
    //   70: aload #5
    //   72: ifnull -> 128
    //   75: aload_3
    //   76: astore_0
    //   77: aload #5
    //   79: invokevirtual length : ()I
    //   82: ifle -> 128
    //   85: new java/util/ArrayList
    //   88: astore_3
    //   89: aload_3
    //   90: invokespecial <init> : ()V
    //   93: iconst_0
    //   94: istore_1
    //   95: aload_3
    //   96: astore_0
    //   97: iload_1
    //   98: aload #5
    //   100: invokevirtual length : ()I
    //   103: if_icmpge -> 128
    //   106: aload_3
    //   107: aload #5
    //   109: iload_1
    //   110: invokevirtual get : (I)Ljava/lang/Object;
    //   113: invokevirtual toString : ()Ljava/lang/String;
    //   116: invokeinterface add : (Ljava/lang/Object;)Z
    //   121: pop
    //   122: iinc #1, 1
    //   125: goto -> 95
    //   128: new com/huawei/hms/framework/network/grs/b/b/c
    //   131: astore_3
    //   132: aload_3
    //   133: invokespecial <init> : ()V
    //   136: aload_3
    //   137: putstatic com/huawei/hms/framework/network/grs/b/a/a.b : Lcom/huawei/hms/framework/network/grs/b/b/c;
    //   140: aload_3
    //   141: aload_0
    //   142: invokevirtual a : (Ljava/util/List;)V
    //   145: aload #4
    //   147: ldc 'grs_query_endpoint_1.0'
    //   149: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
    //   152: astore_0
    //   153: getstatic com/huawei/hms/framework/network/grs/b/a/a.b : Lcom/huawei/hms/framework/network/grs/b/b/c;
    //   156: aload_0
    //   157: invokevirtual a : (Ljava/lang/String;)V
    //   160: aload #4
    //   162: ldc 'grs_query_endpoint_2.0'
    //   164: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
    //   167: astore_0
    //   168: getstatic com/huawei/hms/framework/network/grs/b/a/a.b : Lcom/huawei/hms/framework/network/grs/b/b/c;
    //   171: aload_0
    //   172: invokevirtual b : (Ljava/lang/String;)V
    //   175: aload #4
    //   177: ldc 'grs_query_timeout'
    //   179: invokevirtual getInt : (Ljava/lang/String;)I
    //   182: istore_1
    //   183: getstatic com/huawei/hms/framework/network/grs/b/a/a.b : Lcom/huawei/hms/framework/network/grs/b/b/c;
    //   186: iload_1
    //   187: invokevirtual a : (I)V
    //   190: goto -> 203
    //   193: astore_0
    //   194: getstatic com/huawei/hms/framework/network/grs/b/a/a.a : Ljava/lang/String;
    //   197: ldc 'getGrsServerBean catch JSONException'
    //   199: aload_0
    //   200: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    //   203: getstatic com/huawei/hms/framework/network/grs/b/a/a.b : Lcom/huawei/hms/framework/network/grs/b/b/c;
    //   206: astore_0
    //   207: ldc com/huawei/hms/framework/network/grs/b/a/a
    //   209: monitorexit
    //   210: aload_0
    //   211: areturn
    //   212: astore_0
    //   213: ldc com/huawei/hms/framework/network/grs/b/a/a
    //   215: monitorexit
    //   216: aload_0
    //   217: athrow
    // Exception table:
    //   from	to	target	type
    //   3	7	212	finally
    //   16	28	212	finally
    //   39	68	193	org/json/JSONException
    //   39	68	212	finally
    //   77	93	193	org/json/JSONException
    //   77	93	212	finally
    //   97	122	193	org/json/JSONException
    //   97	122	212	finally
    //   128	190	193	org/json/JSONException
    //   128	190	212	finally
    //   194	203	212	finally
    //   203	207	212	finally
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\b\a\a.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */