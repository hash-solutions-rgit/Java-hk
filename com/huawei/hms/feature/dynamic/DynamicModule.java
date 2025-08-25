package com.huawei.hms.feature.dynamic;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.a.a;
import com.huawei.hms.feature.dynamic.a.c;
import com.huawei.hms.feature.dynamic.a.d;
import com.huawei.hms.feature.dynamic.a.e;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Set;

public class DynamicModule {
  public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION;
  
  public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING;
  
  public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION;
  
  public static final VersionPolicy PREFER_REMOTE = (VersionPolicy)new e();
  
  private static final String a;
  
  private static final int b = 256;
  
  private static final int c = -100;
  
  private static final ThreadLocal<HashMap<String, Boolean>> d;
  
  private static final ThreadLocal<HashMap<String, String>> e;
  
  private static final ThreadLocal<HashMap<String, IDynamicLoader>> f;
  
  private static int h = 0;
  
  private static final int i = 1;
  
  private static final int j = 2;
  
  private Context g;
  
  static {
    PREFER_HIGHEST_OR_LOCAL_VERSION = (VersionPolicy)new c();
    PREFER_HIGHEST_OR_REMOTE_VERSION = (VersionPolicy)new d();
    PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = (VersionPolicy)new e();
    a = DynamicModule.class.getSimpleName();
    d = new ThreadLocal<HashMap<String, Boolean>>();
    e = new ThreadLocal<HashMap<String, String>>();
    f = new ThreadLocal<HashMap<String, IDynamicLoader>>();
  }
  
  private DynamicModule(Context paramContext) {
    this.g = paramContext;
  }
  
  public static Set<String> GetInstalledModuleInfo() {
    return (c.a()).a;
  }
  
  private static Context a(Context paramContext, String paramString, Bundle paramBundle, IDynamicLoader paramIDynamicLoader) throws LoadingException {
    try {
      IObjectWrapper iObjectWrapper = paramIDynamicLoader.load(ObjectWrapper.wrap(paramContext), paramString, paramBundle.getInt("module_version"), ObjectWrapper.wrap(paramBundle));
      if (ObjectWrapper.unwrap(iObjectWrapper) == null) {
        Logger.w(a, "Get remote context is null.");
        return null;
      } 
      if (ObjectWrapper.unwrap(iObjectWrapper) instanceof Context) {
        Logger.i(a, "Get context success.");
        return ObjectWrapper.<Context>unwrap(iObjectWrapper);
      } 
      if (!ObjectWrapper.<T>unwrap(iObjectWrapper).getClass().getName().equals(LoadingException.class.getName()))
        return null; 
      Bundle bundle = (Bundle)ObjectWrapper.<T>unwrap(iObjectWrapper).getClass().getDeclaredMethod("getBundle", new Class[0]).invoke(ObjectWrapper.unwrap(iObjectWrapper), new Object[0]);
      Logger.w(a, "Successfully get the bundle in exception.");
      LoadingException loadingException = new LoadingException();
      this("Failed to load, please check the bundle in exception.", bundle, (byte)0);
      throw loadingException;
    } catch (LoadingException loadingException) {
      throw loadingException;
    } catch (Exception exception) {
      Logger.w(a, "Failed to get remote module context.", exception);
      return null;
    } 
  }
  
  private static Bundle a(Context paramContext, String paramString) throws LoadingException, a {
    try {
      StringBuilder stringBuilder1;
      Bundle bundle = d(paramContext, paramString);
      String str1 = bundle.getString("loader_path");
      if (!TextUtils.isEmpty(str1)) {
        File file = new File();
        this(str1);
        if (file.exists()) {
          String str = a;
          stringBuilder1 = new StringBuilder();
          this("Query HMS module:");
          stringBuilder1.append(paramString);
          stringBuilder1.append(" info success.");
          Logger.i(str, stringBuilder1.toString());
          return bundle;
        } 
      } 
      String str2 = a;
      StringBuilder stringBuilder2 = new StringBuilder();
      this("The loader_path:");
      stringBuilder2.append((String)stringBuilder1);
      stringBuilder2.append(" is not available.");
      Logger.w(str2, stringBuilder2.toString());
      LoadingException loadingException = new LoadingException();
      this("The loader_path in queryBundle is empty or not exist.", (byte)0);
      throw loadingException;
    } catch (LoadingException loadingException) {
      throw loadingException;
    } catch (Exception exception) {
      StringBuilder stringBuilder = new StringBuilder("failed to get :");
      stringBuilder.append(paramString);
      stringBuilder.append(" info.");
      throw new a(stringBuilder.toString(), (byte)0);
    } 
  }
  
  private static DynamicModule a(Context paramContext, String paramString, Bundle paramBundle) throws LoadingException {
    // Byte code:
    //   0: ldc com/huawei/hms/feature/dynamic/DynamicModule
    //   2: monitorenter
    //   3: getstatic com/huawei/hms/feature/dynamic/DynamicModule.d : Ljava/lang/ThreadLocal;
    //   6: invokevirtual get : ()Ljava/lang/Object;
    //   9: astore_3
    //   10: aload_3
    //   11: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   14: pop
    //   15: aload_3
    //   16: checkcast java/util/HashMap
    //   19: aload_1
    //   20: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   23: checkcast java/lang/Boolean
    //   26: astore #4
    //   28: getstatic com/huawei/hms/feature/dynamic/DynamicModule.f : Ljava/lang/ThreadLocal;
    //   31: invokevirtual get : ()Ljava/lang/Object;
    //   34: astore_3
    //   35: aload_3
    //   36: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   39: pop
    //   40: aload_3
    //   41: checkcast java/util/HashMap
    //   44: aload_1
    //   45: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   48: checkcast com/huawei/hms/feature/dynamic/IDynamicLoader
    //   51: astore_3
    //   52: ldc com/huawei/hms/feature/dynamic/DynamicModule
    //   54: monitorexit
    //   55: aload #4
    //   57: ifnull -> 114
    //   60: aload_3
    //   61: ifnull -> 114
    //   64: aload_0
    //   65: invokevirtual getApplicationContext : ()Landroid/content/Context;
    //   68: ifnonnull -> 74
    //   71: goto -> 79
    //   74: aload_0
    //   75: invokevirtual getApplicationContext : ()Landroid/content/Context;
    //   78: astore_0
    //   79: aload_0
    //   80: aload_1
    //   81: aload_2
    //   82: aload_3
    //   83: invokestatic a : (Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Lcom/huawei/hms/feature/dynamic/IDynamicLoader;)Landroid/content/Context;
    //   86: astore_0
    //   87: aload_0
    //   88: ifnull -> 100
    //   91: new com/huawei/hms/feature/dynamic/DynamicModule
    //   94: dup
    //   95: aload_0
    //   96: invokespecial <init> : (Landroid/content/Context;)V
    //   99: areturn
    //   100: new com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   103: astore_0
    //   104: aload_0
    //   105: ldc_w 'Failed to get remote module context: null'
    //   108: iconst_0
    //   109: invokespecial <init> : (Ljava/lang/String;B)V
    //   112: aload_0
    //   113: athrow
    //   114: new com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   117: astore_0
    //   118: new java/lang/StringBuilder
    //   121: astore_2
    //   122: aload_2
    //   123: ldc_w 'The loader for '
    //   126: invokespecial <init> : (Ljava/lang/String;)V
    //   129: aload_2
    //   130: aload_1
    //   131: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   134: pop
    //   135: aload_2
    //   136: ldc_w ' was not prepared.'
    //   139: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   142: pop
    //   143: aload_0
    //   144: aload_2
    //   145: invokevirtual toString : ()Ljava/lang/String;
    //   148: iconst_0
    //   149: invokespecial <init> : (Ljava/lang/String;B)V
    //   152: aload_0
    //   153: athrow
    //   154: astore_0
    //   155: ldc com/huawei/hms/feature/dynamic/DynamicModule
    //   157: monitorexit
    //   158: aload_0
    //   159: athrow
    //   160: astore_0
    //   161: new com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   164: dup
    //   165: ldc_w 'Load Module Error.'
    //   168: iconst_0
    //   169: invokespecial <init> : (Ljava/lang/String;B)V
    //   172: athrow
    //   173: astore_0
    //   174: aload_0
    //   175: athrow
    // Exception table:
    //   from	to	target	type
    //   0	3	173	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   0	3	160	java/lang/Exception
    //   3	55	154	finally
    //   64	71	173	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   64	71	160	java/lang/Exception
    //   74	79	173	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   74	79	160	java/lang/Exception
    //   79	87	173	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   79	87	160	java/lang/Exception
    //   91	100	173	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   91	100	160	java/lang/Exception
    //   100	114	173	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   100	114	160	java/lang/Exception
    //   114	154	173	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   114	154	160	java/lang/Exception
    //   155	158	154	finally
    //   158	160	173	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   158	160	160	java/lang/Exception
  }
  
  private static IDynamicInstall a(Context paramContext) throws LoadingException {
    byte b1;
    byte b2;
    byte b3;
    String str2 = null;
    String str1 = str2;
    try {
      Bundle bundle = a(paramContext, "huawei_module_dynamicloader");
      str1 = str2;
      str2 = bundle.getString("loader_path");
      str1 = str2;
      b1 = bundle.getInt("loader_version");
      str1 = str2;
    } catch (Exception exception) {
      Logger.w(a, "Cannot get remote HMS dynamicLoader.", exception);
      b1 = 0;
    } 
    try {
      b2 = getLocalVersion(paramContext, "huawei_module_dynamicloader");
    } catch (Exception exception) {
      Logger.w(a, "Cannot find local dynamicLoader fallback.", exception);
      b2 = 0;
    } 
    str2 = a;
    StringBuilder stringBuilder2 = new StringBuilder("DynamicLoader remoteHMSVersion:");
    stringBuilder2.append(b1);
    stringBuilder2.append(", hmsLoaderPath:");
    stringBuilder2.append(str1);
    stringBuilder2.append(", localLoaderVersion:");
    stringBuilder2.append(b2);
    Logger.i(str2, stringBuilder2.toString());
    if (b1 > b2) {
      b3 = b1;
    } else {
      b3 = b2;
    } 
    if (b3 > 10009300) {
      if (b1 > b2) {
        Logger.i(str2, "Choose hms dynamicLoader: ".concat(String.valueOf(str1)));
        h = 1;
        return a(str1);
      } 
      Logger.i(str2, "Choose local dynamicLoader fallback: ");
      h = 2;
      return b(paramContext);
    } 
    StringBuilder stringBuilder1 = new StringBuilder("The current version:");
    stringBuilder1.append(b3);
    stringBuilder1.append(" is too low.");
    Logger.w(str2, stringBuilder1.toString());
    stringBuilder1 = new StringBuilder("The loader version:");
    stringBuilder1.append(b3);
    stringBuilder1.append(" is too low to support HFF.");
    throw new LoadingException(stringBuilder1.toString(), (byte)0);
  }
  
  private static IDynamicInstall a(String paramString) throws LoadingException {
    LoadingException loadingException;
    if (paramString != null) {
      try {
        if (!TextUtils.isEmpty(paramString)) {
          a a = new a();
          this(paramString, ClassLoader.getSystemClassLoader());
          return IDynamicInstall.Stub.asInterface(a.loadClass("com.huawei.hms.dynamicloader.DynamicInstaller").getConstructor(new Class[0]).newInstance(new Object[0]));
        } 
        loadingException = new LoadingException();
        this("Failed to get dynamicLoader path.", (byte)0);
        throw loadingException;
      } catch (IllegalAccessException illegalAccessException) {
      
      } catch (InstantiationException instantiationException) {
      
      } catch (InvocationTargetException invocationTargetException) {
      
      } catch (NoSuchMethodException noSuchMethodException) {
      
      } catch (ClassNotFoundException classNotFoundException) {}
    } else {
      loadingException = new LoadingException();
      this("Failed to get dynamicLoader path.", (byte)0);
      throw loadingException;
    } 
    StringBuilder stringBuilder = new StringBuilder("getHMSDynamicInstaller: failed to instantiate dynamic loader:");
    stringBuilder.append(loadingException.getMessage());
    throw new LoadingException(stringBuilder.toString(), (byte)0);
  }
  
  private static void a(String paramString, ClassLoader paramClassLoader) throws LoadingException {
    try {
      IBinder iBinder = paramClassLoader.loadClass("com.huawei.hms.dynamicloader.DynamicLoader").getConstructor(new Class[0]).newInstance(new Object[0]);
      ThreadLocal<HashMap<String, IDynamicLoader>> threadLocal = f;
      HashMap<String, IDynamicLoader> hashMap = new HashMap<String, IDynamicLoader>() {
          final String a;
          
          final IBinder b;
        };
      super(paramString, iBinder);
      threadLocal.set(hashMap);
      return;
    } catch (IllegalAccessException illegalAccessException) {
    
    } catch (InstantiationException instantiationException) {
    
    } catch (InvocationTargetException invocationTargetException) {
    
    } catch (NoSuchMethodException noSuchMethodException) {
    
    } catch (ClassNotFoundException classNotFoundException) {}
    StringBuilder stringBuilder = new StringBuilder("Failed to get loader interface:");
    stringBuilder.append(classNotFoundException.getMessage());
    throw new LoadingException(stringBuilder.toString(), (byte)0);
  }
  
  private static Bundle b(Context paramContext, String paramString) throws LoadingException {
    // Byte code:
    //   0: iconst_1
    //   1: istore_2
    //   2: aload_0
    //   3: invokevirtual getApplicationContext : ()Landroid/content/Context;
    //   6: ifnonnull -> 14
    //   9: aload_0
    //   10: astore_3
    //   11: goto -> 19
    //   14: aload_0
    //   15: invokevirtual getApplicationContext : ()Landroid/content/Context;
    //   18: astore_3
    //   19: aload_3
    //   20: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   23: ldc com/huawei/hms/feature/dynamic/DynamicModule$DynamicLoaderClassLoader
    //   25: invokevirtual getName : ()Ljava/lang/String;
    //   28: invokevirtual loadClass : (Ljava/lang/String;)Ljava/lang/Class;
    //   31: astore_3
    //   32: aload_3
    //   33: ldc_w 'getsClassLoader'
    //   36: iconst_1
    //   37: anewarray java/lang/Class
    //   40: dup
    //   41: iconst_0
    //   42: ldc java/lang/String
    //   44: aastore
    //   45: invokevirtual getDeclaredMethod : (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    //   48: astore #4
    //   50: aload_3
    //   51: ldc_w 'setsClassLoader'
    //   54: iconst_2
    //   55: anewarray java/lang/Class
    //   58: dup
    //   59: iconst_0
    //   60: ldc java/lang/String
    //   62: aastore
    //   63: dup
    //   64: iconst_1
    //   65: ldc_w java/lang/ClassLoader
    //   68: aastore
    //   69: invokevirtual getDeclaredMethod : (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    //   72: astore_3
    //   73: aload #4
    //   75: aconst_null
    //   76: iconst_1
    //   77: anewarray java/lang/Object
    //   80: dup
    //   81: iconst_0
    //   82: aload_1
    //   83: aastore
    //   84: invokevirtual invoke : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    //   87: checkcast java/lang/ClassLoader
    //   90: astore #4
    //   92: aload #4
    //   94: ifnull -> 140
    //   97: aload #4
    //   99: invokestatic getSystemClassLoader : ()Ljava/lang/ClassLoader;
    //   102: if_acmpne -> 108
    //   105: goto -> 348
    //   108: getstatic com/huawei/hms/feature/dynamic/DynamicModule.a : Ljava/lang/String;
    //   111: ldc_w 'Cached loader is available, ready to use it.'
    //   114: invokestatic i : (Ljava/lang/String;Ljava/lang/Object;)V
    //   117: aload_1
    //   118: aload #4
    //   120: invokestatic a : (Ljava/lang/String;Ljava/lang/ClassLoader;)V
    //   123: goto -> 350
    //   126: astore_0
    //   127: getstatic com/huawei/hms/feature/dynamic/DynamicModule.a : Ljava/lang/String;
    //   130: ldc_w 'Get loader interface failed.'
    //   133: aload_0
    //   134: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    //   137: goto -> 350
    //   140: getstatic com/huawei/hms/feature/dynamic/DynamicModule.a : Ljava/lang/String;
    //   143: astore #6
    //   145: aload #6
    //   147: ldc_w 'No available cached loader, query remote.'
    //   150: invokestatic i : (Ljava/lang/String;Ljava/lang/Object;)V
    //   153: aload_0
    //   154: aload_1
    //   155: invokestatic c : (Landroid/content/Context;Ljava/lang/String;)Landroid/os/Bundle;
    //   158: astore #4
    //   160: ldc com/huawei/hms/feature/dynamic/DynamicModule
    //   162: monitorenter
    //   163: getstatic com/huawei/hms/feature/dynamic/DynamicModule.e : Ljava/lang/ThreadLocal;
    //   166: invokevirtual get : ()Ljava/lang/Object;
    //   169: astore #5
    //   171: aload #5
    //   173: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   176: pop
    //   177: aload #5
    //   179: checkcast java/util/HashMap
    //   182: aload_1
    //   183: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   186: checkcast java/lang/String
    //   189: astore #5
    //   191: aload #5
    //   193: invokestatic isEmpty : (Ljava/lang/CharSequence;)Z
    //   196: ifeq -> 205
    //   199: ldc com/huawei/hms/feature/dynamic/DynamicModule
    //   201: monitorexit
    //   202: aload #4
    //   204: areturn
    //   205: ldc com/huawei/hms/feature/dynamic/DynamicModule
    //   207: monitorexit
    //   208: getstatic android/os/Build$VERSION.SDK_INT : I
    //   211: bipush #21
    //   213: if_icmpge -> 274
    //   216: aload #6
    //   218: ldc_w 'The android version is below android 5.'
    //   221: invokestatic i : (Ljava/lang/String;Ljava/lang/Object;)V
    //   224: aload_0
    //   225: invokevirtual getFilesDir : ()Ljava/io/File;
    //   228: astore #6
    //   230: new com/huawei/hms/feature/dynamic/a/b
    //   233: astore_0
    //   234: aload_0
    //   235: aload #5
    //   237: aload #6
    //   239: invokevirtual getAbsolutePath : ()Ljava/lang/String;
    //   242: invokestatic getSystemClassLoader : ()Ljava/lang/ClassLoader;
    //   245: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/ClassLoader;)V
    //   248: aload_1
    //   249: aload_0
    //   250: invokestatic a : (Ljava/lang/String;Ljava/lang/ClassLoader;)V
    //   253: aload_3
    //   254: aconst_null
    //   255: iconst_2
    //   256: anewarray java/lang/Object
    //   259: dup
    //   260: iconst_0
    //   261: aload_1
    //   262: aastore
    //   263: dup
    //   264: iconst_1
    //   265: aload_0
    //   266: aastore
    //   267: invokevirtual invoke : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    //   270: pop
    //   271: goto -> 310
    //   274: new com/huawei/hms/feature/dynamic/a/a
    //   277: astore_0
    //   278: aload_0
    //   279: aload #5
    //   281: invokestatic getSystemClassLoader : ()Ljava/lang/ClassLoader;
    //   284: invokespecial <init> : (Ljava/lang/String;Ljava/lang/ClassLoader;)V
    //   287: aload_1
    //   288: aload_0
    //   289: invokestatic a : (Ljava/lang/String;Ljava/lang/ClassLoader;)V
    //   292: aload_3
    //   293: aconst_null
    //   294: iconst_2
    //   295: anewarray java/lang/Object
    //   298: dup
    //   299: iconst_0
    //   300: aload_1
    //   301: aastore
    //   302: dup
    //   303: iconst_1
    //   304: aload_0
    //   305: aastore
    //   306: invokevirtual invoke : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    //   309: pop
    //   310: getstatic com/huawei/hms/feature/dynamic/DynamicModule.d : Ljava/lang/ThreadLocal;
    //   313: astore_3
    //   314: new com/huawei/hms/feature/dynamic/DynamicModule$1
    //   317: astore_0
    //   318: aload_0
    //   319: aload_1
    //   320: invokespecial <init> : (Ljava/lang/String;)V
    //   323: aload_3
    //   324: aload_0
    //   325: invokevirtual set : (Ljava/lang/Object;)V
    //   328: aload #4
    //   330: areturn
    //   331: astore_0
    //   332: ldc com/huawei/hms/feature/dynamic/DynamicModule
    //   334: monitorexit
    //   335: aload_0
    //   336: athrow
    //   337: astore_0
    //   338: getstatic com/huawei/hms/feature/dynamic/DynamicModule.a : Ljava/lang/String;
    //   341: ldc_w 'failed to load.'
    //   344: aload_0
    //   345: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    //   348: iconst_0
    //   349: istore_2
    //   350: new java/util/HashMap
    //   353: dup
    //   354: invokespecial <init> : ()V
    //   357: astore_0
    //   358: aload_0
    //   359: aload_1
    //   360: iload_2
    //   361: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   364: invokevirtual put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   367: pop
    //   368: getstatic com/huawei/hms/feature/dynamic/DynamicModule.d : Ljava/lang/ThreadLocal;
    //   371: aload_0
    //   372: invokevirtual set : (Ljava/lang/Object;)V
    //   375: new android/os/Bundle
    //   378: dup
    //   379: invokespecial <init> : ()V
    //   382: areturn
    //   383: astore_0
    //   384: aload_0
    //   385: athrow
    //   386: astore_0
    //   387: goto -> 348
    // Exception table:
    //   from	to	target	type
    //   2	9	383	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   2	9	337	java/lang/Exception
    //   14	19	383	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   14	19	337	java/lang/Exception
    //   19	92	383	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   19	92	337	java/lang/Exception
    //   97	105	383	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   97	105	337	java/lang/Exception
    //   108	117	383	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   108	117	337	java/lang/Exception
    //   117	123	126	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   117	123	337	java/lang/Exception
    //   127	137	383	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   127	137	337	java/lang/Exception
    //   140	163	386	com/huawei/hms/feature/dynamic/DynamicModule$a
    //   140	163	383	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   140	163	337	java/lang/Exception
    //   163	202	331	finally
    //   205	208	331	finally
    //   208	271	386	com/huawei/hms/feature/dynamic/DynamicModule$a
    //   208	271	383	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   208	271	337	java/lang/Exception
    //   274	310	386	com/huawei/hms/feature/dynamic/DynamicModule$a
    //   274	310	383	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   274	310	337	java/lang/Exception
    //   310	328	386	com/huawei/hms/feature/dynamic/DynamicModule$a
    //   310	328	383	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   310	328	337	java/lang/Exception
    //   332	335	331	finally
    //   335	337	386	com/huawei/hms/feature/dynamic/DynamicModule$a
    //   335	337	383	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   335	337	337	java/lang/Exception
  }
  
  private static IDynamicInstall b(Context paramContext) throws LoadingException {
    try {
      return (IDynamicInstall)paramContext.getClassLoader().loadClass("com.huawei.hms.dynamicloader.DynamicInstaller").newInstance();
    } catch (IllegalAccessException illegalAccessException) {
    
    } catch (InstantiationException instantiationException) {
    
    } catch (ClassNotFoundException classNotFoundException) {}
    StringBuilder stringBuilder = new StringBuilder("getLocalLoaderFallback: failed to instantiate dynamic loader: ");
    stringBuilder.append(classNotFoundException.getMessage());
    throw new LoadingException(stringBuilder.toString(), (byte)0);
  }
  
  private static Bundle c(Context paramContext, String paramString) throws LoadingException, a {
    try {
      StringBuilder stringBuilder2;
      Bundle bundle = d(paramContext, paramString);
      String str1 = bundle.getString("loader_path");
      if (!TextUtils.isEmpty(str1)) {
        File file = new File();
        this(str1);
        if (file.exists()) {
          ThreadLocal<HashMap<String, String>> threadLocal = e;
          HashMap<String, String> hashMap = new HashMap<String, String>() {
              final String a;
              
              final String b;
            };
          super(paramString, str1);
          threadLocal.set(hashMap);
          String str = a;
          stringBuilder2 = new StringBuilder();
          this("Query remote version by module name:");
          stringBuilder2.append(paramString);
          stringBuilder2.append(" success.");
          Logger.i(str, stringBuilder2.toString());
          return bundle;
        } 
      } 
      String str2 = a;
      StringBuilder stringBuilder1 = new StringBuilder();
      this("The loader_path:");
      stringBuilder1.append((String)stringBuilder2);
      stringBuilder1.append(" in query bundle is not available,change the module version to:-100");
      Logger.w(str2, stringBuilder1.toString());
      bundle.putInt("module_version", -100);
      return bundle;
    } catch (LoadingException loadingException) {
      throw loadingException;
    } catch (Exception exception) {
      throw new a("failed to Query remote version.", (byte)0);
    } 
  }
  
  private static Bundle d(Context paramContext, String paramString) throws LoadingException, a {
    try {
      ContentResolver contentResolver = paramContext.getContentResolver();
      if (contentResolver != null) {
        Bundle bundle = contentResolver.call(Uri.parse("content://com.huawei.hms"), paramString, null, null);
        if (bundle != null) {
          int i = bundle.getInt("errcode");
          String str2 = bundle.getString("loader_path");
          String str1 = a;
          StringBuilder stringBuilder = new StringBuilder();
          this("bundle info: errorCode:");
          stringBuilder.append(i);
          stringBuilder.append(", moduleVersion:");
          stringBuilder.append(bundle.getInt("module_version"));
          stringBuilder.append(", modulePath:");
          stringBuilder.append(bundle.getString("module_path"));
          stringBuilder.append(", loader_version:");
          stringBuilder.append(bundle.getInt("loader_version"));
          stringBuilder.append(", loaderPath:");
          stringBuilder.append(str2);
          stringBuilder.append(", armeabiType:");
          stringBuilder.append(bundle.getInt("armeabiType"));
          Logger.i(str1, stringBuilder.toString());
          if (i == 0)
            return bundle; 
          stringBuilder = new StringBuilder();
          this("Failed to get ");
          stringBuilder.append(paramString);
          stringBuilder.append(" bundle info, errcode:");
          stringBuilder.append(i);
          Logger.w(str1, stringBuilder.toString());
          LoadingException loadingException = new LoadingException();
          stringBuilder = new StringBuilder();
          this("Query ");
          stringBuilder.append(paramString);
          stringBuilder.append(" unavailable, errorCode:");
          stringBuilder.append(i);
          this(stringBuilder.toString(), bundle, (byte)0);
          throw loadingException;
        } 
        Logger.w(a, "Failed to get bundle info:null.");
        a a1 = new a();
        this("Query remote version failed: null bundle info.", (byte)0);
        throw a1;
      } 
      a a = new a();
      this("Query remote version failed: null contentResolver.", (byte)0);
      throw a;
    } catch (LoadingException loadingException) {
      throw loadingException;
    } catch (Exception exception) {
      StringBuilder stringBuilder = new StringBuilder("failed to get :");
      stringBuilder.append(paramString);
      stringBuilder.append(" info.");
      throw new a(stringBuilder.toString(), (byte)0);
    } 
  }
  
  public static Bundle getLocalModuleInfo(Context paramContext, String paramString) {
    int i = getLocalVersion(paramContext, paramString);
    Bundle bundle = new Bundle();
    bundle.putString("module_name", paramString);
    bundle.putInt("local_module_version", i);
    return bundle;
  }
  
  public static int getLocalVersion(Context paramContext, String paramString) {
    if (paramContext == null || paramString.length() == 0 || paramString.length() > 256) {
      Logger.e(a, "Invalid context or moduleName.");
      return 0;
    } 
    try {
      StringBuilder stringBuilder = new StringBuilder();
      this("com.huawei.hms.feature.dynamic.descriptors.");
      stringBuilder.append(paramString);
      stringBuilder.append(".ModuleDescriptor");
      String str = stringBuilder.toString();
      if (paramContext.getApplicationContext() != null)
        paramContext = paramContext.getApplicationContext(); 
      return paramContext.getClassLoader().loadClass(str).getDeclaredField("MODULE_VERSION").getInt(null);
    } catch (ClassNotFoundException classNotFoundException) {
      Logger.w(a, "Cannot find the class of module descriptor for ".concat(String.valueOf(paramString)));
    } catch (Exception exception) {
      Logger.w(a, "Get local module info failed.", exception);
    } 
    return 0;
  }
  
  public static Bundle getRemoteModuleInfo(Context paramContext, String paramString) throws LoadingException {
    // Byte code:
    //   0: ldc com/huawei/hms/feature/dynamic/DynamicModule
    //   2: monitorenter
    //   3: getstatic com/huawei/hms/feature/dynamic/DynamicModule.d : Ljava/lang/ThreadLocal;
    //   6: astore #4
    //   8: aload #4
    //   10: invokevirtual get : ()Ljava/lang/Object;
    //   13: ifnull -> 52
    //   16: aload #4
    //   18: invokevirtual get : ()Ljava/lang/Object;
    //   21: checkcast java/util/HashMap
    //   24: aload_1
    //   25: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   28: ifnull -> 52
    //   31: aload #4
    //   33: invokevirtual get : ()Ljava/lang/Object;
    //   36: checkcast java/util/HashMap
    //   39: aload_1
    //   40: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   43: checkcast java/lang/Boolean
    //   46: invokevirtual booleanValue : ()Z
    //   49: ifne -> 72
    //   52: aload_0
    //   53: aload_1
    //   54: invokestatic b : (Landroid/content/Context;Ljava/lang/String;)Landroid/os/Bundle;
    //   57: astore_3
    //   58: aload_3
    //   59: ldc 'module_version'
    //   61: invokevirtual getInt : (Ljava/lang/String;)I
    //   64: ifle -> 72
    //   67: ldc com/huawei/hms/feature/dynamic/DynamicModule
    //   69: monitorexit
    //   70: aload_3
    //   71: areturn
    //   72: ldc com/huawei/hms/feature/dynamic/DynamicModule
    //   74: monitorexit
    //   75: aload #4
    //   77: invokevirtual get : ()Ljava/lang/Object;
    //   80: checkcast java/util/HashMap
    //   83: aload_1
    //   84: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   87: checkcast java/lang/Boolean
    //   90: invokevirtual booleanValue : ()Z
    //   93: istore_2
    //   94: iload_2
    //   95: ifeq -> 167
    //   98: aload_0
    //   99: aload_1
    //   100: invokestatic c : (Landroid/content/Context;Ljava/lang/String;)Landroid/os/Bundle;
    //   103: astore_0
    //   104: aload_0
    //   105: areturn
    //   106: astore_0
    //   107: getstatic com/huawei/hms/feature/dynamic/DynamicModule.a : Ljava/lang/String;
    //   110: ldc_w 'Query remote module info in HMS failed.'
    //   113: aload_0
    //   114: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    //   117: goto -> 167
    //   120: astore_0
    //   121: ldc com/huawei/hms/feature/dynamic/DynamicModule
    //   123: monitorexit
    //   124: aload_0
    //   125: athrow
    //   126: astore #4
    //   128: getstatic com/huawei/hms/feature/dynamic/DynamicModule.a : Ljava/lang/String;
    //   131: astore_0
    //   132: new java/lang/StringBuilder
    //   135: dup
    //   136: ldc_w 'Get remote module info for '
    //   139: invokespecial <init> : (Ljava/lang/String;)V
    //   142: astore_3
    //   143: aload_3
    //   144: aload_1
    //   145: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   148: pop
    //   149: aload_3
    //   150: ldc_w ' failed.'
    //   153: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   156: pop
    //   157: aload_0
    //   158: aload_3
    //   159: invokevirtual toString : ()Ljava/lang/String;
    //   162: aload #4
    //   164: invokestatic w : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    //   167: new android/os/Bundle
    //   170: dup
    //   171: invokespecial <init> : ()V
    //   174: areturn
    //   175: astore_0
    //   176: aload_0
    //   177: athrow
    // Exception table:
    //   from	to	target	type
    //   0	3	175	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   0	3	126	java/lang/Exception
    //   3	52	120	finally
    //   52	70	120	finally
    //   72	75	120	finally
    //   75	94	175	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   75	94	126	java/lang/Exception
    //   98	104	106	com/huawei/hms/feature/dynamic/DynamicModule$a
    //   98	104	175	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   98	104	126	java/lang/Exception
    //   107	117	175	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   107	117	126	java/lang/Exception
    //   121	124	120	finally
    //   124	126	175	com/huawei/hms/feature/dynamic/DynamicModule$LoadingException
    //   124	126	126	java/lang/Exception
  }
  
  public static int getRemoteVersion(Context paramContext, String paramString) throws LoadingException {
    try {
      Bundle bundle = c(paramContext, paramString);
      if (bundle != null && !bundle.isEmpty())
        return bundle.getInt("module_version"); 
      String str = a;
      StringBuilder stringBuilder = new StringBuilder();
      this("Query remote module:");
      stringBuilder.append(paramString);
      stringBuilder.append(" info failed.");
      Logger.w(str, stringBuilder.toString());
      LoadingException loadingException = new LoadingException();
      this("Query remote module info failed: null or empty.", (byte)0);
      throw loadingException;
    } catch (a a) {
      String str = a;
      StringBuilder stringBuilder = new StringBuilder("Query remote module:");
      stringBuilder.append(paramString);
      stringBuilder.append(" exception:");
      stringBuilder.append(a);
      Logger.w(str, stringBuilder.toString());
      return 0;
    } 
  }
  
  public static void install(Context paramContext) {
    String str;
    if (paramContext == null) {
      Logger.e(a, "The input context is null.");
      return;
    } 
    try {
      IDynamicInstall iDynamicInstall = a(paramContext);
      if (iDynamicInstall != null) {
        IObjectWrapper iObjectWrapper = ObjectWrapper.wrap(paramContext);
        Bundle bundle2 = new Bundle();
        this();
        Bundle bundle1 = iDynamicInstall.install(iObjectWrapper, bundle2);
        if (bundle1 != null) {
          c.a().a(bundle1);
          Logger.i(a, "Install module success.");
          return;
        } 
        LoadingException loadingException1 = new LoadingException();
        this("Get install info failed: moduleBundle is null.", (byte)0);
        throw loadingException1;
      } 
      LoadingException loadingException = new LoadingException();
      this("Get dynamicInstaller failed.", (byte)0);
      throw loadingException;
    } catch (LoadingException loadingException) {
    
    } catch (RemoteException remoteException) {
    
    } catch (NullPointerException nullPointerException) {}
    if (h != 2 && getLocalVersion(paramContext, "huawei_module_dynamicloader") > 0) {
      str = a;
      Logger.i(str, "Ready to use local loader-fallback to retry:");
      try {
        IDynamicInstall iDynamicInstall = b(paramContext);
        IObjectWrapper iObjectWrapper = ObjectWrapper.wrap(paramContext);
        Bundle bundle2 = new Bundle();
        this();
        Bundle bundle1 = iDynamicInstall.install(iObjectWrapper, bundle2);
        if (bundle1 != null) {
          c.a().a(bundle1);
          Logger.i(str, "Retry install module with local loader-fallback success.");
          return;
        } 
        LoadingException loadingException = new LoadingException();
        this("Retry: get install info failed: moduleBundle is null.", (byte)0);
        throw loadingException;
      } catch (LoadingException loadingException) {
      
      } catch (RemoteException remoteException) {
      
      } catch (NullPointerException nullPointerException) {}
      Logger.w(a, "Retry failed with local loader-fallback.", nullPointerException);
      return;
    } 
    Logger.w(a, "Install module failed.", (Throwable)str);
  }
  
  public static DynamicModule load(Context paramContext, VersionPolicy paramVersionPolicy, String paramString) throws LoadingException {
    if (paramContext != null && paramVersionPolicy != null && paramString != null && paramString.length() != 0 && paramString.length() <= 256) {
      LoadingException loadingException = null;
      try {
        DynamicModule dynamicModule;
        Bundle bundle = paramVersionPolicy.getModuleInfo(paramContext, paramString);
        int i = bundle.getInt("module_version");
        if (i > 0) {
          try {
            return a(paramContext, paramString, bundle);
          } catch (LoadingException loadingException1) {
            Logger.w(a, "Failed to load remote module.", loadingException1);
            loadingException1 = loadingException;
            if (getLocalVersion(paramContext, paramString) > 0) {
              Logger.d(a, "Local module version is valid, use local fallback.");
              dynamicModule = new DynamicModule(paramContext.getApplicationContext());
            } 
          } 
        } else {
          if (dynamicModule.getInt("local_module_version") > 0) {
            Logger.i(a, "Remote version is invalid, use local context.");
            return new DynamicModule(paramContext.getApplicationContext());
          } 
          LoadingException loadingException1 = new LoadingException();
          this("Query remote version and local version failed.", (byte)0);
          throw loadingException1;
        } 
        return dynamicModule;
      } catch (LoadingException loadingException1) {
        throw loadingException1;
      } catch (Exception exception) {
        Logger.e(a, "Other exception:".concat(String.valueOf(exception)));
        throw new LoadingException("Load failed.", (byte)0);
      } 
    } 
    throw new LoadingException("Null param, please check it.", (byte)0);
  }
  
  public final Context getModuleContext() {
    return this.g;
  }
  
  public static class DynamicLoaderClassLoader {
    private static HashMap<String, ClassLoader> a = new HashMap<String, ClassLoader>();
    
    public static ClassLoader getsClassLoader(String param1String) {
      return a.get(param1String);
    }
    
    public static void setsClassLoader(String param1String, ClassLoader param1ClassLoader) {
      a.put(param1String, param1ClassLoader);
    }
  }
  
  public static class LoadingException extends Exception {
    private Bundle a;
    
    private LoadingException(String param1String) {
      super(param1String);
    }
    
    private LoadingException(String param1String, Bundle param1Bundle) {
      super(param1String);
      this.a = param1Bundle;
    }
    
    public Bundle getBundle() {
      return this.a;
    }
  }
  
  public static interface VersionPolicy {
    Bundle getModuleInfo(Context param1Context, String param1String) throws DynamicModule.LoadingException;
  }
  
  static final class a extends Exception {
    private a(String param1String) {
      super(param1String);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\feature\dynamic\DynamicModule.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */