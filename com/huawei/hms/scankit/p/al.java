package com.huawei.hms.scankit.p;

public class al extends ag {
  private static final byte[] a = new byte[0];
  
  private byte[] b = a;
  
  private final int[] c = new int[32];
  
  public al(q paramq) {
    super(paramq);
  }
  
  private static int a(int[] paramArrayOfint) throws e {
    int i2 = paramArrayOfint.length;
    int i1 = 0;
    int k = 0;
    int n = 0;
    int j = n;
    int i = j;
    int m = j;
    j = k;
    while (j < i2) {
      k = n;
      if (paramArrayOfint[j] > n) {
        k = paramArrayOfint[j];
        i = j;
      } 
      int i3 = m;
      if (paramArrayOfint[j] > m)
        i3 = paramArrayOfint[j]; 
      j++;
      n = k;
      m = i3;
    } 
    j = 0;
    n = 0;
    k = i1;
    while (k < i2) {
      int i3 = k - i;
      i1 = paramArrayOfint[k] * i3 * i3;
      i3 = n;
      if (i1 > n) {
        j = k;
        i3 = i1;
      } 
      k++;
      n = i3;
    } 
    if (i > j) {
      k = i;
    } else {
      k = j;
      j = i;
    } 
    if (k - j > i2 / 16) {
      i = k - 1;
      n = -1;
      i1 = i;
      while (i > j) {
        int i3 = i - j;
        i2 = i3 * i3 * (k - i) * (m - paramArrayOfint[i]);
        i3 = n;
        if (i2 > n) {
          i1 = i;
          i3 = i2;
        } 
        i--;
        n = i3;
      } 
      return i1 << 3;
    } 
    throw e.a();
  }
  
  private void a(int paramInt) {
    if (this.b.length < paramInt)
      this.b = new byte[paramInt]; 
    for (paramInt = 0; paramInt < 32; paramInt++)
      this.c[paramInt] = 0; 
  }
  
  public ag a(q paramq) {
    return new al(paramq);
  }
  
  public ai a(int paramInt, ai paramai) throws e {
    q q = a();
    int j = q.b();
    if (paramai == null || paramai.a() < j) {
      paramai = new ai(j);
    } else {
      paramai.g();
    } 
    a(j);
    byte[] arrayOfByte = q.a(paramInt, this.b);
    int[] arrayOfInt = this.c;
    int i = 0;
    for (paramInt = 0; paramInt < j; paramInt++) {
      int m = (arrayOfByte[paramInt] & 0xFF) >> 3;
      arrayOfInt[m] = arrayOfInt[m] + 1;
    } 
    int k = a(arrayOfInt);
    if (j < 3) {
      for (paramInt = i; paramInt < j; paramInt++) {
        if ((arrayOfByte[paramInt] & 0xFF) < k)
          paramai.b(paramInt); 
      } 
    } else {
      byte b = arrayOfByte[0];
      paramInt = arrayOfByte[1];
      i = 1;
      int m = b & 0xFF;
      for (paramInt &= 0xFF; i < j - 1; paramInt = n) {
        int i1 = i + 1;
        int n = arrayOfByte[i1] & 0xFF;
        if ((paramInt * 4 - m - n) / 2 < k)
          paramai.b(i); 
        m = paramInt;
        i = i1;
      } 
    } 
    return paramai;
  }
  
  public aj b() throws e {
    q q = a();
    int i = q.b();
    int j = q.c();
    a(i);
    int[] arrayOfInt2 = this.c;
    byte b;
    for (b = 1; b < 5; b++) {
      byte[] arrayOfByte1 = q.a(j * b / 5, this.b);
      int i1 = i * 4 / 5;
      for (int n = i / 5; n < i1; n++) {
        int i2 = (arrayOfByte1[n] & 0xFF) >> 3;
        arrayOfInt2[i2] = arrayOfInt2[i2] + 1;
      } 
    } 
    int m = a(arrayOfInt2);
    byte[] arrayOfByte = q.a();
    int k = (i + 31) / 32;
    int[] arrayOfInt1 = new int[k * j];
    for (b = 0; b < j; b++) {
      arrayOfInt1[b] = 0;
      for (byte b1 = 0; b1 < i; b1++) {
        if ((arrayOfByte[b * i + b1] & 0xFF) < m) {
          int n = b * k + (b1 >> 5);
          arrayOfInt1[n] = arrayOfInt1[n] | 1 << (b1 & 0x1F);
        } 
      } 
    } 
    return new aj(i, j, k, arrayOfInt1);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\al.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */