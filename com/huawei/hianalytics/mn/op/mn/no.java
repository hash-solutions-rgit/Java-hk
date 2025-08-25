package com.huawei.hianalytics.mn.op.mn;

public enum no {
  mn, no, op, pq;
  
  private static final no[] qr;
  
  static {
    no no3 = new no("IMEI", 0);
    mn = no3;
    no no2 = new no("UDID", 1);
    no = no2;
    no no4 = new no("SN", 2);
    op = no4;
    no no1 = new no("EMPTY", 3);
    pq = no1;
    qr = new no[] { no3, no2, no4, no1 };
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\op\mn\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */