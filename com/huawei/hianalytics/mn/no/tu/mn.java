package com.huawei.hianalytics.mn.no.tu;

import java.util.HashMap;
import java.util.Map;

public final class mn {
  private static mn mn;
  
  private volatile Map<String, no> no = new HashMap<String, no>();
  
  public static mn mn() {
    if (mn == null)
      no(); 
    return mn;
  }
  
  private no no(String paramString) {
    if (!this.no.containsKey(paramString)) {
      no no = new no();
      this.no.put(paramString, no);
    } 
    return this.no.get(paramString);
  }
  
  private static void no() {
    // Byte code:
    //   0: ldc com/huawei/hianalytics/mn/no/tu/mn
    //   2: monitorenter
    //   3: getstatic com/huawei/hianalytics/mn/no/tu/mn.mn : Lcom/huawei/hianalytics/mn/no/tu/mn;
    //   6: ifnonnull -> 21
    //   9: new com/huawei/hianalytics/mn/no/tu/mn
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/huawei/hianalytics/mn/no/tu/mn.mn : Lcom/huawei/hianalytics/mn/no/tu/mn;
    //   21: ldc com/huawei/hianalytics/mn/no/tu/mn
    //   23: monitorexit
    //   24: return
    //   25: astore_0
    //   26: ldc com/huawei/hianalytics/mn/no/tu/mn
    //   28: monitorexit
    //   29: aload_0
    //   30: athrow
    // Exception table:
    //   from	to	target	type
    //   3	21	25	finally
  }
  
  public final no mn(String paramString, long paramLong) {
    no no = no(paramString);
    no.mn(paramLong);
    return no;
  }
  
  public final void mn(String paramString) {
    no(paramString).op();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\tu\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */