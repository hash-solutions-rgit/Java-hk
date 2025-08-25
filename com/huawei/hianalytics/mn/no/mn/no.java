package com.huawei.hianalytics.mn.no.mn;

import java.nio.charset.Charset;

public final class no {
  public static final Charset mn = Charset.forName("UTF-8");
  
  private static no no;
  
  private rs op;
  
  public static no mn() {
    if (no == null)
      no(); 
    return no;
  }
  
  private static void no() {
    // Byte code:
    //   0: ldc com/huawei/hianalytics/mn/no/mn/no
    //   2: monitorenter
    //   3: getstatic com/huawei/hianalytics/mn/no/mn/no.no : Lcom/huawei/hianalytics/mn/no/mn/no;
    //   6: ifnonnull -> 21
    //   9: new com/huawei/hianalytics/mn/no/mn/no
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/huawei/hianalytics/mn/no/mn/no.no : Lcom/huawei/hianalytics/mn/no/mn/no;
    //   21: ldc com/huawei/hianalytics/mn/no/mn/no
    //   23: monitorexit
    //   24: return
    //   25: astore_0
    //   26: ldc com/huawei/hianalytics/mn/no/mn/no
    //   28: monitorexit
    //   29: aload_0
    //   30: athrow
    // Exception table:
    //   from	to	target	type
    //   3	21	25	finally
  }
  
  public final rs mn(mn parammn) {
    int i = null.mn[parammn.ordinal()];
    if (i != 1) {
      if (i != 2) {
        if (i != 3) {
          com.huawei.hianalytics.mn.no.qr.mn.no("CryptFactory", "crypt type is other");
        } else {
          st st = new st();
          this.op = st;
        } 
      } else {
        qr qr = new qr();
        this.op = qr;
      } 
    } else {
      mn mn1 = new mn();
      this.op = mn1;
    } 
    return this.op;
  }
  
  public final String mn(String paramString) {
    return op.mn(paramString);
  }
  
  public final String mn(char[] paramArrayOfchar, byte[] paramArrayOfbyte) {
    return op.mn(paramArrayOfchar, paramArrayOfbyte);
  }
  
  public final String no(mn parammn) {
    return pq.mn(parammn.mn());
  }
  
  public final byte[] no(String paramString) {
    return pq.mn(paramString);
  }
  
  public enum mn {
    mn, no, op, pq;
    
    private static final mn[] rs;
    
    private int qr;
    
    static {
      mn mn1 = new mn("AES", 0, 16);
      mn = mn1;
      mn mn2 = new mn("RSA", 1, 128);
      no = mn2;
      mn mn4 = new mn("HMCSHA256", 2, 16);
      op = mn4;
      mn mn3 = new mn("OTHER", 3, 0);
      pq = mn3;
      rs = new mn[] { mn1, mn2, mn4, mn3 };
    }
    
    mn(int param1Int1) {
      this.qr = param1Int1;
    }
    
    public final int mn() {
      return this.qr;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\mn\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */