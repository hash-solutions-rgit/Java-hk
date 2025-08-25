package com.huawei.hianalytics.mn.no.pq;

import android.text.TextUtils;
import com.huawei.hianalytics.mn.mn.op;
import com.huawei.hianalytics.mn.no.op.no.pq;
import com.huawei.hianalytics.mn.no.qr.mn;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class no {
  private List<pq> mn;
  
  private String no;
  
  private String op;
  
  private String pq;
  
  public no(List<pq> paramList, String paramString1, String paramString2, String paramString3) {
    this.mn = paramList;
    this.no = paramString1;
    this.op = paramString2;
    this.pq = paramString3;
  }
  
  private void mn(List<pq> paramList, String paramString1, String paramString2) {
    if (paramList.isEmpty())
      return; 
    int i = paramList.size() / 500;
    for (byte b = 0; b < i + 1; b++) {
      int j = b * 500;
      List<pq> list = paramList.subList(j, Math.min(paramList.size(), j + 500));
      String str = UUID.randomUUID().toString().replace("-", "");
      long l1 = System.currentTimeMillis();
      long l2 = op.st(paramString2, paramString1);
      ArrayList<pq> arrayList = new ArrayList();
      for (pq pq : list) {
        if (!com.huawei.hianalytics.mn.no.b.no.mn(pq.no(), l1, l2 * 86400000L))
          arrayList.add(pq); 
      } 
      if (arrayList.size() > 0) {
        (new op(paramString2, paramString1, this.pq, arrayList, str)).mn();
      } else {
        mn.op("DataOrganizeHandler", "No data to report handler");
      } 
    } 
  }
  
  public void mn() {
    if ("_default_config_tag".equals(this.op)) {
      ArrayList<pq> arrayList2 = new ArrayList();
      ArrayList<pq> arrayList4 = new ArrayList();
      ArrayList<pq> arrayList1 = new ArrayList();
      ArrayList<pq> arrayList3 = new ArrayList();
      for (pq pq : this.mn) {
        String str = pq.mn();
        if (TextUtils.isEmpty(str) || "oper".equals(str)) {
          arrayList3.add(pq);
          continue;
        } 
        if ("maint".equals(str)) {
          arrayList2.add(pq);
          continue;
        } 
        if ("preins".equals(str)) {
          arrayList4.add(pq);
          continue;
        } 
        if ("diffprivacy".equals(str))
          arrayList1.add(pq); 
      } 
      mn(arrayList3, "oper", "_default_config_tag");
      mn(arrayList2, "maint", "_default_config_tag");
      mn(arrayList4, "preins", "_default_config_tag");
      mn(arrayList1, "diffprivacy", "_default_config_tag");
      return;
    } 
    mn(this.mn, this.op, this.no);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\pq\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */