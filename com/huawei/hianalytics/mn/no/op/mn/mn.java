package com.huawei.hianalytics.mn.no.op.mn;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public final class mn {
  static Map<String, qr> mn = new HashMap<String, qr>();
  
  private static mn op;
  
  private pq no = new pq();
  
  public static mn mn() {
    if (op == null)
      pq(); 
    return op;
  }
  
  private static void pq() {
    // Byte code:
    //   0: ldc com/huawei/hianalytics/mn/no/op/mn/mn
    //   2: monitorenter
    //   3: getstatic com/huawei/hianalytics/mn/no/op/mn/mn.op : Lcom/huawei/hianalytics/mn/no/op/mn/mn;
    //   6: ifnonnull -> 21
    //   9: new com/huawei/hianalytics/mn/no/op/mn/mn
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/huawei/hianalytics/mn/no/op/mn/mn.op : Lcom/huawei/hianalytics/mn/no/op/mn/mn;
    //   21: ldc com/huawei/hianalytics/mn/no/op/mn/mn
    //   23: monitorexit
    //   24: return
    //   25: astore_0
    //   26: ldc com/huawei/hianalytics/mn/no/op/mn/mn
    //   28: monitorexit
    //   29: aload_0
    //   30: athrow
    // Exception table:
    //   from	to	target	type
    //   3	21	25	finally
  }
  
  public final qr mn(String paramString) {
    return mn.get(paramString);
  }
  
  public final void mn(String paramString, qr paramqr) {
    mn.put(paramString, paramqr);
  }
  
  public final Set<String> no() {
    return mn.keySet();
  }
  
  public final pq op() {
    return this.no;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\op\mn\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */