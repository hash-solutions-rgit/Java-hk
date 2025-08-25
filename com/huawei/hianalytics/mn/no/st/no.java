package com.huawei.hianalytics.mn.no.st;

import android.text.TextUtils;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.no.uv.mn;

public class no {
  private static no mn;
  
  private String no;
  
  private String op;
  
  public static no mn() {
    if (mn == null)
      pq(); 
    return mn;
  }
  
  private boolean mn(String paramString) {
    mn.no("RootKeyManager", "refresh sp aes key");
    paramString = com.huawei.hianalytics.mn.no.mn.no.mn().mn(com.huawei.hianalytics.mn.no.mn.no.mn.mn).no(rs(), paramString);
    if (TextUtils.isEmpty(paramString)) {
      mn.no("RootKeyManager", "refreshLocalKey(): encrypted key is empty");
      return false;
    } 
    mn.mn(com.huawei.hianalytics.mn.mn.no.a(), "Privacy_MY", "PrivacyData", paramString);
    mn.mn(com.huawei.hianalytics.mn.mn.no.a(), "Privacy_MY", "flashKeyTime", System.currentTimeMillis());
    return true;
  }
  
  private static void pq() {
    // Byte code:
    //   0: ldc com/huawei/hianalytics/mn/no/st/no
    //   2: monitorenter
    //   3: getstatic com/huawei/hianalytics/mn/no/st/no.mn : Lcom/huawei/hianalytics/mn/no/st/no;
    //   6: ifnonnull -> 21
    //   9: new com/huawei/hianalytics/mn/no/st/no
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/huawei/hianalytics/mn/no/st/no.mn : Lcom/huawei/hianalytics/mn/no/st/no;
    //   21: ldc com/huawei/hianalytics/mn/no/st/no
    //   23: monitorexit
    //   24: return
    //   25: astore_0
    //   26: ldc com/huawei/hianalytics/mn/no/st/no
    //   28: monitorexit
    //   29: aload_0
    //   30: athrow
    // Exception table:
    //   from	to	target	type
    //   3	21	25	finally
  }
  
  private String qr() {
    String str1 = mn.no(com.huawei.hianalytics.mn.mn.no.a(), "Privacy_MY", "PrivacyData", "");
    com.huawei.hianalytics.mn.no.mn.no no1 = com.huawei.hianalytics.mn.no.mn.no.mn();
    if (TextUtils.isEmpty(str1)) {
      str1 = no1.no(com.huawei.hianalytics.mn.no.mn.no.mn.mn);
      mn(str1);
      return str1;
    } 
    String str2 = no1.mn(com.huawei.hianalytics.mn.no.mn.no.mn.mn).mn(rs(), str1);
    str1 = str2;
    if (TextUtils.isEmpty(str2)) {
      str1 = no1.no(com.huawei.hianalytics.mn.no.mn.no.mn.mn);
      mn(str1);
    } 
    return str1;
  }
  
  private String rs() {
    if (TextUtils.isEmpty(this.op))
      this.op = (new mn()).mn(); 
    return this.op;
  }
  
  public void no() {
    String str = com.huawei.hianalytics.mn.no.mn.no.mn().no(com.huawei.hianalytics.mn.no.mn.no.mn.mn);
    if (mn(str))
      this.no = str; 
  }
  
  public String op() {
    if (TextUtils.isEmpty(this.no))
      this.no = qr(); 
    return this.no;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\st\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */