package com.huawei.hms.mlkit.common.ha;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

final class b {
  private static final Pattern a = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");
  
  private static String a(String paramString) {
    StringBuilder stringBuilder = new StringBuilder(512);
    if (!TextUtils.isEmpty(paramString))
      stringBuilder.append(paramString); 
    return stringBuilder.toString();
  }
  
  public static void a(String paramString1, String paramString2) {
    if (!TextUtils.isEmpty(paramString2))
      Log.i(paramString1, a(paramString2)); 
  }
  
  public static void b(String paramString1, String paramString2) {
    if (!TextUtils.isEmpty(paramString2))
      Log.w(paramString1, a(paramString2)); 
  }
  
  public static void c(String paramString1, String paramString2) {
    if (!TextUtils.isEmpty(paramString2))
      Log.e(paramString1, a(paramString2)); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlkit\common\ha\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */