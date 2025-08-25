package com.huawei.hms.scankit.p;

import java.util.Formatter;

class bt {
  private final bp a;
  
  private final bq[] b;
  
  bt(bp parambp) {
    this.a = new bp(parambp);
    this.b = new bq[parambp.d() - parambp.c() + 1];
  }
  
  final bp a() {
    return this.a;
  }
  
  final bq a(int paramInt) {
    bq bq1 = c(paramInt);
    if (bq1 != null)
      return bq1; 
    for (byte b = 1; b < 5; b++) {
      int i = b(paramInt) - b;
      if (i >= 0) {
        bq1 = this.b[i];
        if (bq1 != null)
          return bq1; 
      } 
      i = b(paramInt) + b;
      bq[] arrayOfBq = this.b;
      if (i < arrayOfBq.length) {
        bq bq2 = arrayOfBq[i];
        if (bq2 != null)
          return bq2; 
      } 
    } 
    return null;
  }
  
  final void a(int paramInt, bq parambq) {
    this.b[b(paramInt)] = parambq;
  }
  
  final int b(int paramInt) {
    return paramInt - this.a.c();
  }
  
  final bq[] b() {
    return this.b;
  }
  
  final bq c(int paramInt) {
    return this.b[b(paramInt)];
  }
  
  public String toString() {
    Formatter formatter = new Formatter();
    try {
      bq[] arrayOfBq = this.b;
      int i = arrayOfBq.length;
      byte b2 = 0;
      byte b1 = 0;
      while (b2 < i) {
        bq bq1 = arrayOfBq[b2];
        if (bq1 == null) {
          formatter.format("%3d:    |   %n", new Object[] { Integer.valueOf(b1) });
          b1++;
        } else {
          formatter.format("%3d: %3d|%3d%n", new Object[] { Integer.valueOf(b1), Integer.valueOf(bq1.h()), Integer.valueOf(bq1.g()) });
          b1++;
        } 
        b2++;
      } 
      return formatter.toString();
    } finally {
      Exception exception = null;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bt.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */