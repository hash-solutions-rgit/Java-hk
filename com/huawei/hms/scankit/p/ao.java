package com.huawei.hms.scankit.p;

final class ao {
  private final int a;
  
  private final byte[] b;
  
  private ao(int paramInt, byte[] paramArrayOfbyte) {
    this.a = paramInt;
    this.b = paramArrayOfbyte;
  }
  
  static ao[] a(byte[] paramArrayOfbyte, at paramat) {
    at.b b = paramat.g();
    at.a[] arrayOfA = b.b();
    int k = arrayOfA.length;
    int j = 0;
    int i = 0;
    while (j < k) {
      i += arrayOfA[j].a();
      j++;
    } 
    ao[] arrayOfAo = new ao[i];
    int m = arrayOfA.length;
    j = 0;
    i = 0;
    while (j < m) {
      at.a a = arrayOfA[j];
      k = 0;
      while (k < a.a()) {
        int i4 = a.b();
        arrayOfAo[i] = new ao(i4, new byte[b.a() + i4]);
        k++;
        i++;
      } 
      j++;
    } 
    int i1 = (arrayOfAo[0]).b.length - b.a();
    int i2 = i1 - 1;
    k = 0;
    j = 0;
    while (k < i2) {
      m = 0;
      while (m < i) {
        (arrayOfAo[m]).b[k] = paramArrayOfbyte[j];
        m++;
        j++;
      } 
      k++;
    } 
    if (paramat.a() == 24) {
      m = 1;
    } else {
      m = 0;
    } 
    if (m != 0) {
      k = 8;
    } else {
      k = i;
    } 
    int n = 0;
    while (n < k) {
      (arrayOfAo[n]).b[i2] = paramArrayOfbyte[j];
      n++;
      j++;
    } 
    int i3 = (arrayOfAo[0]).b.length;
    n = j;
    for (j = i1; j < i3; j++) {
      k = 0;
      while (k < i) {
        if (m != 0) {
          i1 = (k + 8) % i;
        } else {
          i1 = k;
        } 
        if (m != 0 && i1 > 7) {
          i2 = j - 1;
        } else {
          i2 = j;
        } 
        (arrayOfAo[i1]).b[i2] = paramArrayOfbyte[n];
        k++;
        n++;
      } 
    } 
    if (n == paramArrayOfbyte.length)
      return arrayOfAo; 
    throw new IllegalArgumentException();
  }
  
  int a() {
    return this.a;
  }
  
  byte[] b() {
    return this.b;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ao.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */