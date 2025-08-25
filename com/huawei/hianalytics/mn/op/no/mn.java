package com.huawei.hianalytics.mn.op.no;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.no.mn.no;
import java.util.UUID;

public class mn {
  private static mn no;
  
  private Context mn;
  
  public static mn mn() {
    // Byte code:
    //   0: ldc com/huawei/hianalytics/mn/op/no/mn
    //   2: monitorenter
    //   3: getstatic com/huawei/hianalytics/mn/op/no/mn.no : Lcom/huawei/hianalytics/mn/op/no/mn;
    //   6: ifnonnull -> 21
    //   9: new com/huawei/hianalytics/mn/op/no/mn
    //   12: astore_0
    //   13: aload_0
    //   14: invokespecial <init> : ()V
    //   17: aload_0
    //   18: putstatic com/huawei/hianalytics/mn/op/no/mn.no : Lcom/huawei/hianalytics/mn/op/no/mn;
    //   21: getstatic com/huawei/hianalytics/mn/op/no/mn.no : Lcom/huawei/hianalytics/mn/op/no/mn;
    //   24: astore_0
    //   25: ldc com/huawei/hianalytics/mn/op/no/mn
    //   27: monitorexit
    //   28: aload_0
    //   29: areturn
    //   30: astore_0
    //   31: ldc com/huawei/hianalytics/mn/op/no/mn
    //   33: monitorexit
    //   34: aload_0
    //   35: athrow
    // Exception table:
    //   from	to	target	type
    //   3	21	30	finally
    //   21	28	30	finally
    //   31	34	30	finally
  }
  
  public com.huawei.hianalytics.mn.op.mn.mn mn(String paramString1, String paramString2) {
    return (new mn(paramString1, paramString2)).mn(this.mn);
  }
  
  public String mn(boolean paramBoolean) {
    if (!paramBoolean)
      return ""; 
    String str2 = no.st();
    String str1 = str2;
    if (TextUtils.isEmpty(str2)) {
      str2 = com.huawei.hianalytics.mn.no.uv.mn.no(this.mn, "global_v2", "uuid", "");
      str1 = str2;
      if (TextUtils.isEmpty(str2)) {
        str1 = UUID.randomUUID().toString().replace("-", "");
        com.huawei.hianalytics.mn.no.uv.mn.mn(this.mn, "global_v2", "uuid", str1);
      } 
      no.mn(str1);
    } 
    return str1;
  }
  
  public void mn(Context paramContext) {
    if (this.mn == null)
      this.mn = paramContext; 
  }
  
  public Pair<String, String> no(String paramString1, String paramString2) {
    if (com.huawei.hianalytics.mn.mn.mn.rs(paramString1, paramString2)) {
      Pair<String, String> pair;
      paramString2 = com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().e();
      paramString1 = com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().f();
      if (TextUtils.isEmpty(paramString2) || TextUtils.isEmpty(paramString1)) {
        pair = op.st(this.mn);
        com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().c((String)pair.first);
        com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().d((String)pair.second);
        return pair;
      } 
      return new Pair(paramString2, pair);
    } 
    return new Pair("", "");
  }
  
  public String op(String paramString1, String paramString2) {
    return pq.no(paramString1, paramString2);
  }
  
  public String pq(String paramString1, String paramString2) {
    return pq.mn(this.mn, paramString1, paramString2);
  }
  
  public String qr(String paramString1, String paramString2) {
    return pq.no(this.mn, paramString1, paramString2);
  }
  
  public String rs(String paramString1, String paramString2) {
    return pq.mn(paramString1, paramString2);
  }
  
  static class mn extends no {
    String mn;
    
    String no;
    
    public mn(String param1String1, String param1String2) {
      this.mn = param1String1;
      this.no = param1String2;
    }
    
    public String mn() {
      return com.huawei.hianalytics.mn.mn.mn.no(this.mn, this.no);
    }
    
    public String mn(String param1String) {
      return no.mn().mn(param1String);
    }
    
    public String no() {
      return com.huawei.hianalytics.mn.mn.mn.mn(this.mn, this.no);
    }
    
    public String op() {
      return com.huawei.hianalytics.mn.mn.mn.pq(this.mn, this.no);
    }
    
    public int pq() {
      boolean bool;
      boolean bool1 = com.huawei.hianalytics.mn.mn.mn.tu(this.mn, this.no);
      byte b = 0;
      if (bool1) {
        bool = true;
      } else {
        bool = false;
      } 
      if (com.huawei.hianalytics.mn.mn.mn.st(this.mn, this.no))
        b = 2; 
      return bool | false | b | com.huawei.hianalytics.mn.mn.mn.a(this.mn, this.no);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\op\no\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */