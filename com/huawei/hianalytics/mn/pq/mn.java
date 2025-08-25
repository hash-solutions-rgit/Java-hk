package com.huawei.hianalytics.mn.pq;

import android.util.Pair;
import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.mn.op;
import com.huawei.hianalytics.mn.no.mn.no;
import com.huawei.hianalytics.mn.no.op.no.no;
import com.huawei.hianalytics.mn.no.op.no.op;
import com.huawei.hianalytics.mn.no.op.no.pq;
import com.huawei.hianalytics.mn.no.op.no.qr;
import com.huawei.hianalytics.mn.no.pq.pq;
import com.huawei.hianalytics.mn.no.pq.st;
import com.huawei.hianalytics.mn.op.mn.no;
import com.huawei.hianalytics.mn.op.no.op;
import com.huawei.hianalytics.mn.qr.no;
import com.huawei.hianalytics.mn.qr.op;
import java.util.List;
import java.util.Map;

public class mn extends pq {
  public static qr mn(List<pq> paramList, String paramString1, String paramString2, String paramString3, String paramString4) {
    com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "generate UploadData");
    qr qr = pq.mn();
    if (qr == null)
      return null; 
    qr.mn((no)no(st.mn().pq(), paramString1, paramString2, paramString3));
    qr.mn(op(paramString1, paramString2));
    qr.mn((op)no(paramString2, paramString1, paramString4));
    qr.mn(op.rs(paramString1, paramString2));
    qr.mn(paramList);
    return qr;
  }
  
  protected static no no(String paramString1, String paramString2, String paramString3, String paramString4) {
    no no = pq.mn(paramString1, paramString2, paramString3, paramString4);
    paramString3 = com.huawei.hianalytics.mn.op.no.mn.mn().mn(op.b(paramString2, paramString3));
    long l = System.currentTimeMillis();
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(no.qr());
    stringBuilder.append(paramString3);
    stringBuilder.append(l);
    String str = stringBuilder.toString();
    str = no.mn().mn(str);
    no.no(String.valueOf(l));
    no.st(str);
    return no;
  }
  
  protected static op no(String paramString1, String paramString2, String paramString3) {
    op op = pq.mn(paramString1, paramString2, paramString3);
    Pair pair = com.huawei.hianalytics.mn.op.no.mn.mn().no(paramString2, paramString1);
    op.rs((String)pair.first);
    op.st((String)pair.second);
    op.tu(op.no());
    op.qr(com.huawei.hianalytics.mn.op.no.mn.mn().rs(paramString2, paramString1));
    return op;
  }
  
  protected static com.huawei.hianalytics.mn.qr.mn op(String paramString1, String paramString2) {
    com.huawei.hianalytics.mn.qr.mn mn2 = pq.mn(paramString1, paramString2);
    com.huawei.hianalytics.mn.op.mn.mn mn1 = com.huawei.hianalytics.mn.op.no.mn.mn().mn(paramString1, paramString2);
    mn2.rs(com.huawei.hianalytics.mn.op.no.mn.mn().mn(op.b(paramString1, paramString2)));
    mn2.pq(op.mn(paramString1, paramString2));
    mn2.st(com.huawei.hianalytics.mn.op.no.mn.mn().op(paramString1, paramString2));
    no no = mn1.mn();
    int i = null.mn[no.ordinal()];
    if (i != 1) {
      if (i != 2) {
        if (i == 3)
          mn2.qr(mn1.no()); 
      } else {
        mn2.no(mn1.no());
      } 
    } else {
      mn2.op(mn1.no());
    } 
    return mn2;
  }
  
  public static Map<String, String> op(String paramString1, String paramString2, String paramString3) {
    Map<String, String> map1 = no(paramString1, paramString3);
    Map<? extends String, ? extends String> map = op.c(paramString1, paramString2);
    if (map == null)
      return map1; 
    map1.putAll(map);
    return map1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\pq\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */