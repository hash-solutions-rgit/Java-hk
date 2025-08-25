package com.huawei.hms.scankit.p;

import java.util.Map;

public final class cl {
  private final x a = new x(l.e);
  
  private i a(ch paramch, Map<h, ?> paramMap) throws e {
    cv cv = paramch.b();
    cn cn = paramch.a().a();
    ci[] arrayOfCi = ci.a(paramch.c(), cv, cn);
    int j = arrayOfCi.length;
    byte b = 0;
    int i = 0;
    while (b < j) {
      i += arrayOfCi[b].a();
      b++;
    } 
    byte[] arrayOfByte = new byte[i];
    int k = arrayOfCi.length;
    b = 0;
    i = 0;
    while (b < k) {
      ci ci = arrayOfCi[b];
      byte[] arrayOfByte1 = ci.b();
      int m = ci.a();
      a(arrayOfByte1, m);
      j = 0;
      while (j < m) {
        arrayOfByte[i] = arrayOfByte1[j];
        j++;
        i++;
      } 
      b++;
    } 
    return ck.a(arrayOfByte, cv, cn, paramMap);
  }
  
  private void a(byte[] paramArrayOfbyte, int paramInt) throws e {
    int i = paramArrayOfbyte.length;
    int[] arrayOfInt = new int[i];
    boolean bool = false;
    byte b;
    for (b = 0; b < i; b++)
      arrayOfInt[b] = paramArrayOfbyte[b] & 0xFF; 
    try {
      this.a.a(arrayOfInt, paramArrayOfbyte.length - paramInt);
      for (b = bool; b < paramInt; b++)
        paramArrayOfbyte[b] = (byte)arrayOfInt[b]; 
      return;
    } catch (e e) {
      throw e.a();
    } 
  }
  
  public i a(aj paramaj, Map<h, ?> paramMap) throws e {
    ch ch = new ch(paramaj);
    try {
      return a(ch, paramMap);
    } catch (e e) {
      try {
        ch.d();
        ch.a(true);
        ch.b();
        ch.a();
        ch.e();
        i i = a(ch, paramMap);
        ct ct = new ct();
        this(true);
        i.a(ct);
        return i;
      } catch (e e1) {
        throw e;
      } 
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cl.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */