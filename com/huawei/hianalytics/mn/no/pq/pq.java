package com.huawei.hianalytics.mn.no.pq;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.no.op.no.qr;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.op.no.mn;
import com.huawei.hianalytics.mn.qr.mn;
import com.huawei.hianalytics.mn.qr.no;
import com.huawei.hianalytics.mn.qr.op;
import java.util.HashMap;
import java.util.Map;

public class pq {
  public static qr mn() {
    mn.no("hmsSdk", "generate UploadData");
    st.mn().no();
    if (TextUtils.isEmpty(st.mn().pq())) {
      mn.op("hmsSdk", "event chifer is empty");
      return null;
    } 
    return new qr(st.mn().op());
  }
  
  public static mn mn(String paramString1, String paramString2) {
    mn mn = new mn();
    mn.mn(mn.mn().pq(paramString1, paramString2));
    return mn;
  }
  
  public static no mn(String paramString1, String paramString2, String paramString3, String paramString4) {
    no no = new no();
    no.rs(paramString1);
    no.mn(no.qr());
    no.op(paramString2);
    no.qr(paramString4);
    StringBuffer stringBuffer = new StringBuffer("hmshi");
    stringBuffer.append(paramString3);
    stringBuffer.append("qrt");
    no.pq(stringBuffer.toString());
    return no;
  }
  
  public static op mn(String paramString1, String paramString2, String paramString3) {
    op op = new op();
    op.mn(no.no());
    op.no(no.pq());
    op.op(paramString3);
    op.pq(mn.mn().qr(paramString2, paramString1));
    return op;
  }
  
  public static Map<String, String> no(String paramString1, String paramString2) {
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    hashMap.put("App-Id", no.qr());
    hashMap.put("App-Ver", no.rs());
    hashMap.put("Sdk-Name", "hianalytics");
    hashMap.put("Sdk-Ver", "2.2.0.304");
    hashMap.put("Device-Type", Build.MODEL);
    hashMap.put("servicetag", paramString1);
    mn.mn("hmsSdk", "sendData RequestId : %s", new Object[] { paramString2 });
    hashMap.put("Request-Id", paramString2);
    return (Map)hashMap;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\pq\pq.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */