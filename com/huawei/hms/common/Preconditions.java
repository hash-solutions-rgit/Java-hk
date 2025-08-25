package com.huawei.hms.common;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.Locale;
import java.util.Objects;

public class Preconditions {
  private Preconditions() {
    throw new AssertionError("illegal Argument");
  }
  
  public static void checkArgument(boolean paramBoolean) {
    if (paramBoolean)
      return; 
    throw new IllegalArgumentException();
  }
  
  public static void checkArgument(boolean paramBoolean, Object paramObject) {
    if (paramBoolean)
      return; 
    throw new IllegalArgumentException(String.valueOf(paramObject));
  }
  
  public static void checkArgument(boolean paramBoolean, String paramString, Object... paramVarArgs) {
    if (paramBoolean)
      return; 
    throw new IllegalArgumentException(String.format(Locale.ROOT, paramString, paramVarArgs));
  }
  
  public static void checkHandlerThread(Handler paramHandler) {
    if (Looper.myLooper() == paramHandler.getLooper())
      return; 
    throw new IllegalStateException("The given thread is not the current thread.");
  }
  
  public static void checkMainThread(String paramString) {
    if (isMainThread())
      return; 
    throw new IllegalStateException(paramString);
  }
  
  public static String checkNotEmpty(String paramString) {
    if (!TextUtils.isEmpty(paramString))
      return paramString; 
    throw new IllegalArgumentException("The input parameter is empty.");
  }
  
  public static String checkNotEmpty(String paramString, Object paramObject) {
    if (!TextUtils.isEmpty(paramString))
      return paramString; 
    throw new IllegalArgumentException(String.valueOf(paramObject));
  }
  
  public static void checkNotMainThread() {
    checkNotMainThread("The given thread is main thread.");
  }
  
  public static void checkNotMainThread(String paramString) {
    if (!isMainThread())
      return; 
    throw new IllegalStateException(paramString);
  }
  
  public static <T> T checkNotNull(T paramT) {
    Objects.requireNonNull(paramT, "The input parameter is null.");
    return paramT;
  }
  
  public static <T> T checkNotNull(T paramT, Object paramObject) {
    if (paramT != null)
      return paramT; 
    throw new NullPointerException(String.valueOf(paramObject));
  }
  
  public static int checkNotZero(int paramInt) {
    if (paramInt != 0)
      return paramInt; 
    throw new IllegalArgumentException("The input parameter is 0.");
  }
  
  public static int checkNotZero(int paramInt, Object paramObject) {
    if (paramInt != 0)
      return paramInt; 
    throw new IllegalArgumentException(String.valueOf(paramObject));
  }
  
  public static long checkNotZero(long paramLong) {
    if (paramLong != 0L)
      return paramLong; 
    throw new IllegalArgumentException("The input parameter is 0.");
  }
  
  public static long checkNotZero(long paramLong, Object paramObject) {
    if (paramLong != 0L)
      return paramLong; 
    throw new IllegalArgumentException(String.valueOf(paramObject));
  }
  
  public static void checkState(boolean paramBoolean) {
    if (paramBoolean)
      return; 
    throw new IllegalStateException();
  }
  
  public static void checkState(boolean paramBoolean, Object paramObject) {
    if (paramBoolean)
      return; 
    throw new IllegalStateException(String.valueOf(paramObject));
  }
  
  public static void checkState(boolean paramBoolean, String paramString, Object... paramVarArgs) {
    if (paramBoolean)
      return; 
    throw new IllegalStateException(String.format(Locale.ROOT, paramString, paramVarArgs));
  }
  
  public static boolean isMainThread() {
    return (Looper.getMainLooper() == Looper.myLooper());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\common\Preconditions.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */