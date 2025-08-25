package com.huawei.hms.framework.common;

import android.os.SystemClock;

public class Utils {
  public static long getCurrentTime(boolean paramBoolean) {
    return paramBoolean ? SystemClock.elapsedRealtime() : System.currentTimeMillis();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\common\Utils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */