package com.huawei.hms.hmsscankit;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.util.Log;
import com.huawei.hms.common.Preconditions;
import com.huawei.hms.feature.dynamic.DynamicModule;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.scankit.util.a;
import java.lang.reflect.InvocationTargetException;

class f {
  private static volatile Context a;
  
  private static volatile IRemoteCreator b;
  
  static IRemoteCreator a(Context paramContext, boolean paramBoolean) {
    Preconditions.checkNotNull(paramContext);
    if (b != null)
      return b; 
    try {
      paramContext = b(paramContext, paramBoolean);
      if (paramContext == null)
        return b; 
      paramContext = (Context)paramContext.getClassLoader().loadClass("com.huawei.hms.scankit.Creator").newInstance();
      if (paramContext instanceof IBinder)
        b = IRemoteCreator.Stub.asInterface((IBinder)paramContext); 
    } catch (ClassNotFoundException classNotFoundException) {
      a.d("exception", "ClassNotFoundException");
    } catch (InstantiationException instantiationException) {
      a.d("exception", "InstantiationException");
    } catch (IllegalAccessException illegalAccessException) {
      a.d("exception", "IllegalAccessException");
    } catch (NoSuchMethodException noSuchMethodException) {
      a.d("exception", "NoSuchMethodException");
    } catch (InvocationTargetException invocationTargetException) {
      a.d("exception", "InvocationTargetException");
    } 
    return b;
  }
  
  static void a(Context paramContext) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
    paramContext.getClassLoader().loadClass("com.huawei.hms.feature.DynamicModuleInitializer").getDeclaredMethod("initializeModule", new Class[] { Context.class }).invoke(null, new Object[] { paramContext });
  }
  
  private static int b(Context paramContext) {
    byte b1;
    byte b2 = -1;
    try {
      b1 = (paramContext.getPackageManager().getApplicationInfo(paramContext.getPackageName(), 128)).metaData.getInt("huawei_module_scankit_local", -1);
    } catch (android.content.pm.PackageManager.NameNotFoundException nameNotFoundException) {
      a.d("exception", "NameNotFoundException");
      b1 = b2;
    } 
    return b1;
  }
  
  private static Context b(Context paramContext, boolean paramBoolean) throws ClassNotFoundException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
    Log.i("ScankitSDK", "ScankitSDK Version 1.1.3.301");
    if (a != null) {
      Log.i("ScankitSDK", "context has been inited");
      return a;
    } 
    try {
      int j = DynamicModule.getRemoteVersion(paramContext, "huawei_module_scankit");
      int i = b(paramContext);
      if (i > j) {
        StringBuilder stringBuilder1 = new StringBuilder();
        this();
        stringBuilder1.append("local Version is Higher");
        return paramContext;
      } 
      if (j >= 1030300 && j <= 1030400) {
        if (paramBoolean) {
          StringBuilder stringBuilder1 = new StringBuilder();
          this();
          stringBuilder1.append("use mul local scankit");
          return paramContext;
        } 
        Log.i("ScankitSDK", "use mul 3.0.3version");
        a.a();
      } 
      StringBuilder stringBuilder = new StringBuilder();
      this();
      stringBuilder.append("use remote scankit");
      return a;
    } catch (com.huawei.hms.feature.dynamic.DynamicModule.LoadingException loadingException) {
      return paramContext;
    } catch (ClassNotFoundException classNotFoundException) {
      return paramContext;
    } catch (NoSuchMethodException noSuchMethodException) {
      return paramContext;
    } catch (IllegalAccessException illegalAccessException) {
      return paramContext;
    } catch (InvocationTargetException invocationTargetException) {
      return paramContext;
    } catch (RuntimeException runtimeException) {
      return paramContext;
    } catch (Exception exception) {
      return paramContext;
    } finally {
      Exception exception = null;
      Log.e("ScankitSDK", "Throwable exception");
      a(paramContext);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\f.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */