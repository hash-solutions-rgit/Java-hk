package retrofit2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

class Platform {
  private static final Platform PLATFORM = findPlatform();
  
  private final boolean hasJava8Types;
  
  @Nullable
  private final Constructor<MethodHandles.Lookup> lookupConstructor;
  
  Platform(boolean paramBoolean) {
    this.hasJava8Types = paramBoolean;
    Constructor<MethodHandles.Lookup> constructor2 = null;
    Constructor<MethodHandles.Lookup> constructor1 = null;
    if (paramBoolean) {
      constructor1 = constructor2;
      try {
        constructor2 = MethodHandles.Lookup.class.getDeclaredConstructor(new Class[] { Class.class, int.class });
        constructor1 = constructor2;
        constructor2.setAccessible(true);
        constructor1 = constructor2;
      } catch (NoClassDefFoundError|NoSuchMethodException noClassDefFoundError) {}
    } 
    this.lookupConstructor = constructor1;
  }
  
  private static Platform findPlatform() {
    Platform platform;
    if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
      platform = new Android();
    } else {
      platform = new Platform(true);
    } 
    return platform;
  }
  
  static Platform get() {
    return PLATFORM;
  }
  
  List<? extends CallAdapter.Factory> defaultCallAdapterFactories(@Nullable Executor paramExecutor) {
    List<CallAdapter.Factory> list;
    DefaultCallAdapterFactory defaultCallAdapterFactory = new DefaultCallAdapterFactory(paramExecutor);
    if (this.hasJava8Types) {
      list = Arrays.asList(new CallAdapter.Factory[] { CompletableFutureCallAdapterFactory.INSTANCE, defaultCallAdapterFactory });
    } else {
      list = Collections.singletonList(list);
    } 
    return list;
  }
  
  int defaultCallAdapterFactoriesSize() {
    boolean bool;
    if (this.hasJava8Types) {
      bool = true;
    } else {
      bool = true;
    } 
    return bool;
  }
  
  @Nullable
  Executor defaultCallbackExecutor() {
    return null;
  }
  
  List<? extends Converter.Factory> defaultConverterFactories() {
    List<?> list;
    if (this.hasJava8Types) {
      list = Collections.singletonList(OptionalConverterFactory.INSTANCE);
    } else {
      list = Collections.emptyList();
    } 
    return (List)list;
  }
  
  int defaultConverterFactoriesSize() {
    return this.hasJava8Types;
  }
  
  @Nullable
  Object invokeDefaultMethod(Method paramMethod, Class<?> paramClass, Object paramObject, Object... paramVarArgs) throws Throwable {
    MethodHandles.Lookup lookup;
    Constructor<MethodHandles.Lookup> constructor = this.lookupConstructor;
    if (constructor != null) {
      lookup = constructor.newInstance(new Object[] { paramClass, Integer.valueOf(-1) });
    } else {
      lookup = MethodHandles.lookup();
    } 
    return lookup.unreflectSpecial(paramMethod, paramClass).bindTo(paramObject).invokeWithArguments(paramVarArgs);
  }
  
  boolean isDefaultMethod(Method paramMethod) {
    boolean bool;
    if (this.hasJava8Types && paramMethod.isDefault()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  static final class Android extends Platform {
    Android() {
      super(bool);
    }
    
    public Executor defaultCallbackExecutor() {
      return new MainThreadExecutor();
    }
    
    @Nullable
    Object invokeDefaultMethod(Method param1Method, Class<?> param1Class, Object param1Object, Object... param1VarArgs) throws Throwable {
      if (Build.VERSION.SDK_INT >= 26)
        return super.invokeDefaultMethod(param1Method, param1Class, param1Object, param1VarArgs); 
      throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
    }
    
    static final class MainThreadExecutor implements Executor {
      private final Handler handler = new Handler(Looper.getMainLooper());
      
      public void execute(Runnable param2Runnable) {
        this.handler.post(param2Runnable);
      }
    }
  }
  
  static final class MainThreadExecutor implements Executor {
    private final Handler handler = new Handler(Looper.getMainLooper());
    
    public void execute(Runnable param1Runnable) {
      this.handler.post(param1Runnable);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\retrofit2\Platform.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */