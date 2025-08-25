package com.huawei.hianalytics.mn.no.a.op;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class no {
  private static no no;
  
  private static no op;
  
  private static no pq;
  
  private static no qr = new no();
  
  private ThreadPoolExecutor mn;
  
  static {
    pq = new no();
    no = new no();
    op = new no();
  }
  
  private no() {
    LinkedBlockingQueue<Runnable> linkedBlockingQueue = new LinkedBlockingQueue(5000);
    this.mn = new ThreadPoolExecutor(0, 1, 60000L, TimeUnit.MILLISECONDS, linkedBlockingQueue);
  }
  
  public static no mn() {
    return no;
  }
  
  public static no no() {
    return op;
  }
  
  public void mn(mn parammn) {
    try {
      ThreadPoolExecutor threadPoolExecutor = this.mn;
      mn mn1 = new mn();
      this(parammn);
      threadPoolExecutor.execute(mn1);
      return;
    } catch (RejectedExecutionException rejectedExecutionException) {
      com.huawei.hianalytics.mn.no.qr.mn.op("TaskThread", "addToQueue() Exception has happened!Form rejected execution");
      return;
    } 
  }
  
  static class mn implements Runnable {
    private Runnable mn;
    
    public mn(Runnable param1Runnable) {
      this.mn = param1Runnable;
    }
    
    public void run() {
      Runnable runnable = this.mn;
      if (runnable != null)
        try {
          runnable.run();
          return;
        } catch (Exception exception) {
          com.huawei.hianalytics.mn.no.qr.mn.op("TaskThread", "InnerTask : Exception has happened,From internal operations!");
        }  
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\a\op\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */