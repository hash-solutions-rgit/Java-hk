package com.huawei.hms.framework.network.grs;

import android.content.Context;
import com.huawei.hms.framework.network.restclient.hwhttp.plugin.BasePlugin;
import com.huawei.hms.framework.network.restclient.hwhttp.plugin.PluginInterceptor;

public class GrsManager implements BasePlugin {
  private static final int GRS_KEY_INDEX = 1;
  
  private static final int GRS_PATH_INDEX = 2;
  
  private static final String GRS_SCHEMA = "grs://";
  
  private static final int GRS_SERVICE_INDEX = 0;
  
  private static final int MAX_GRS_SPLIT = 3;
  
  private static final String SEPARATOR = "/";
  
  private static final String TAG = "GrsManager";
  
  private static volatile GrsManager instance;
  
  private GrsConfig grsConfig;
  
  private e grsInterceptor;
  
  public static GrsManager getInstance() {
    // Byte code:
    //   0: getstatic com/huawei/hms/framework/network/grs/GrsManager.instance : Lcom/huawei/hms/framework/network/grs/GrsManager;
    //   3: ifnonnull -> 39
    //   6: ldc com/huawei/hms/framework/network/grs/GrsManager
    //   8: monitorenter
    //   9: getstatic com/huawei/hms/framework/network/grs/GrsManager.instance : Lcom/huawei/hms/framework/network/grs/GrsManager;
    //   12: ifnonnull -> 27
    //   15: new com/huawei/hms/framework/network/grs/GrsManager
    //   18: astore_0
    //   19: aload_0
    //   20: invokespecial <init> : ()V
    //   23: aload_0
    //   24: putstatic com/huawei/hms/framework/network/grs/GrsManager.instance : Lcom/huawei/hms/framework/network/grs/GrsManager;
    //   27: ldc com/huawei/hms/framework/network/grs/GrsManager
    //   29: monitorexit
    //   30: goto -> 39
    //   33: astore_0
    //   34: ldc com/huawei/hms/framework/network/grs/GrsManager
    //   36: monitorexit
    //   37: aload_0
    //   38: athrow
    //   39: getstatic com/huawei/hms/framework/network/grs/GrsManager.instance : Lcom/huawei/hms/framework/network/grs/GrsManager;
    //   42: areturn
    // Exception table:
    //   from	to	target	type
    //   9	27	33	finally
    //   27	30	33	finally
    //   34	37	33	finally
  }
  
  private String getServiceNameUrl(String paramString1, String paramString2) {
    return GrsApi.synGetGrsUrl(paramString1, paramString2);
  }
  
  public static boolean isGRSSchema(String paramString) {
    boolean bool;
    if (paramString != null && paramString.startsWith("grs://")) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private String[] parseGRSSchema(String paramString) {
    return paramString.substring(paramString.toLowerCase().indexOf("grs://") + 6).split("/", 3);
  }
  
  public PluginInterceptor getInterceptor() {
    if (this.grsInterceptor == null)
      this.grsInterceptor = new e(); 
    return this.grsInterceptor;
  }
  
  public boolean initGrs(Context paramContext, GrsConfig paramGrsConfig) {
    GrsConfig grsConfig = this.grsConfig;
    if (grsConfig == null || !grsConfig.equal(paramGrsConfig)) {
      this.grsConfig = paramGrsConfig;
      Context context = paramContext;
      if (paramContext != null)
        context = paramContext.getApplicationContext(); 
      GrsConfig grsConfig1 = this.grsConfig;
      if (grsConfig1 != null) {
        GrsBaseInfo grsBaseInfo = grsConfig1.getGrsBaseInfo(context);
      } else {
        grsConfig1 = null;
      } 
      GrsApi.grsSdkInit(context, (GrsBaseInfo)grsConfig1);
    } 
    return true;
  }
  
  protected String parseGrs(String paramString) {
    // Byte code:
    //   0: aload_1
    //   1: astore_2
    //   2: aload_1
    //   3: ldc '/'
    //   5: invokevirtual endsWith : (Ljava/lang/String;)Z
    //   8: ifeq -> 28
    //   11: aload_1
    //   12: aload_1
    //   13: ldc 'grs://'
    //   15: invokevirtual indexOf : (Ljava/lang/String;)I
    //   18: aload_1
    //   19: invokevirtual length : ()I
    //   22: iconst_1
    //   23: isub
    //   24: invokevirtual substring : (II)Ljava/lang/String;
    //   27: astore_2
    //   28: aload_0
    //   29: aload_2
    //   30: invokespecial parseGRSSchema : (Ljava/lang/String;)[Ljava/lang/String;
    //   33: astore_3
    //   34: aload_3
    //   35: arraylength
    //   36: iconst_1
    //   37: if_icmpne -> 57
    //   40: aload_3
    //   41: iconst_0
    //   42: aaload
    //   43: astore_2
    //   44: ldc 'ROOT'
    //   46: astore_1
    //   47: aload_0
    //   48: aload_2
    //   49: aload_1
    //   50: invokespecial getServiceNameUrl : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   53: astore_1
    //   54: goto -> 84
    //   57: aload_3
    //   58: arraylength
    //   59: iconst_2
    //   60: if_icmplt -> 74
    //   63: aload_3
    //   64: iconst_0
    //   65: aaload
    //   66: astore_2
    //   67: aload_3
    //   68: iconst_1
    //   69: aaload
    //   70: astore_1
    //   71: goto -> 47
    //   74: ldc 'GrsManager'
    //   76: ldc 'parseGrs params.length<1.'
    //   78: invokestatic i : (Ljava/lang/String;Ljava/lang/Object;)V
    //   81: ldc ''
    //   83: astore_1
    //   84: aload_1
    //   85: invokestatic isEmpty : (Ljava/lang/CharSequence;)Z
    //   88: ifne -> 174
    //   91: aload_1
    //   92: astore_2
    //   93: aload_3
    //   94: arraylength
    //   95: iconst_2
    //   96: if_icmple -> 172
    //   99: aload_1
    //   100: ldc '/'
    //   102: invokevirtual endsWith : (Ljava/lang/String;)Z
    //   105: ifeq -> 138
    //   108: new java/lang/StringBuilder
    //   111: dup
    //   112: invokespecial <init> : ()V
    //   115: astore_2
    //   116: aload_2
    //   117: aload_1
    //   118: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   121: pop
    //   122: aload_2
    //   123: aload_3
    //   124: iconst_2
    //   125: aaload
    //   126: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   129: pop
    //   130: aload_2
    //   131: invokevirtual toString : ()Ljava/lang/String;
    //   134: astore_2
    //   135: goto -> 172
    //   138: new java/lang/StringBuilder
    //   141: dup
    //   142: invokespecial <init> : ()V
    //   145: astore_2
    //   146: aload_2
    //   147: aload_1
    //   148: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   151: pop
    //   152: aload_2
    //   153: ldc '/'
    //   155: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   158: pop
    //   159: aload_2
    //   160: aload_3
    //   161: iconst_2
    //   162: aaload
    //   163: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   166: pop
    //   167: aload_2
    //   168: invokevirtual toString : ()Ljava/lang/String;
    //   171: astore_2
    //   172: aload_2
    //   173: areturn
    //   174: new java/io/IOException
    //   177: dup
    //   178: ldc 'can not get url, do grsUrl(serviceName or key) error?'
    //   180: invokespecial <init> : (Ljava/lang/String;)V
    //   183: athrow
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\GrsManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */