package com.huawei.hms.mlkit.common.ha;

import java.util.Date;
import java.util.TimerTask;

public final class e extends TimerTask {
  public final void run() {
    try {
      c c = c.a;
      c.a();
      StringBuilder stringBuilder = new StringBuilder();
      this("onReport time =");
      Date date = new Date();
      this(System.currentTimeMillis());
      stringBuilder.append(date);
      b.a("HaLogOnReport", stringBuilder.toString());
      return;
    } catch (Exception exception) {
      b.c("HaLogOnReport", "Failed to report hianalytics data");
      return;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\mlkit\common\ha\e.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */