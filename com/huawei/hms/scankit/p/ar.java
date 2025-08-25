package com.huawei.hms.scankit.p;

import java.util.Map;

public final class ar {
  private final x a = new x(l.f);
  
  private at b = null;
  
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
  
  public at a() {
    return this.b;
  }
  
  public i a(aj paramaj, Map<h, ?> paramMap) throws e {
    an an = new an(paramaj);
    at at1 = an.a();
    this.b = at1;
    ao[] arrayOfAo = ao.a(an.b(), at1);
    int j = arrayOfAo.length;
    byte b = 0;
    int i = 0;
    while (b < j) {
      i += arrayOfAo[b].a();
      b++;
    } 
    byte[] arrayOfByte = new byte[i];
    j = arrayOfAo.length;
    for (b = 0; b < j; b++) {
      ao ao = arrayOfAo[b];
      byte[] arrayOfByte1 = ao.b();
      int k = ao.a();
      a(arrayOfByte1, k);
      for (i = 0; i < k; i++)
        arrayOfByte[i * j + b] = arrayOfByte1[i]; 
    } 
    return aq.a(arrayOfByte, paramMap);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ar.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */