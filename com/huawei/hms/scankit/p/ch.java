package com.huawei.hms.scankit.p;

final class ch {
  private final aj a;
  
  private cv b;
  
  private cr c;
  
  private boolean d;
  
  ch(aj paramaj) throws e {
    int i = paramaj.d();
    if (i >= 21 && (i & 0x3) == 1) {
      this.a = paramaj;
      return;
    } 
    throw e.a();
  }
  
  private int a(int paramInt1, int paramInt2, int paramInt3) {
    boolean bool;
    if (this.d) {
      bool = this.a.a(paramInt2, paramInt1);
    } else {
      bool = this.a.a(paramInt1, paramInt2);
    } 
    if (bool) {
      paramInt1 = paramInt3 << 1 | 0x1;
    } else {
      paramInt1 = paramInt3 << 1;
    } 
    return paramInt1;
  }
  
  cr a() throws e {
    cr cr1 = this.c;
    if (cr1 != null)
      return cr1; 
    boolean bool = false;
    int j = 0;
    int i = 0;
    while (j < 6) {
      i = a(j, 8, i);
      j++;
    } 
    j = a(8, 7, a(8, 8, a(7, 8, i)));
    for (i = 5; i >= 0; i--)
      j = a(8, i, j); 
    int m = this.a.d();
    int k = m - 1;
    i = bool;
    while (k >= m - 7) {
      i = a(8, k, i);
      k--;
    } 
    for (k = m - 8; k < m; k++)
      i = a(k, 8, i); 
    cr1 = cr.b(j, i);
    this.c = cr1;
    if (cr1 != null)
      return cr1; 
    throw e.a();
  }
  
  void a(boolean paramBoolean) {
    this.b = null;
    this.c = null;
    this.d = paramBoolean;
  }
  
  cv b() throws e {
    cv cv1 = this.b;
    if (cv1 != null)
      return cv1; 
    int k = this.a.d();
    int i = (k - 17) / 4;
    if (i <= 6)
      return cv.b(i); 
    int m = k - 11;
    byte b = 5;
    boolean bool = false;
    i = 5;
    int j = 0;
    while (i >= 0) {
      for (int n = k - 9; n >= m; n--)
        j = a(n, i, j); 
      i--;
    } 
    cv1 = cv.c(j);
    i = b;
    j = bool;
    if (cv1 != null) {
      i = b;
      j = bool;
      if (cv1.d() == k) {
        this.b = cv1;
        return cv1;
      } 
    } 
    while (i >= 0) {
      for (int n = k - 9; n >= m; n--)
        j = a(i, n, j); 
      i--;
    } 
    cv1 = cv.c(j);
    if (cv1 != null && cv1.d() == k) {
      this.b = cv1;
      return cv1;
    } 
    throw e.a();
  }
  
  byte[] c() throws e {
    cr cr1 = a();
    cv cv1 = b();
    cj cj = cj.values()[cr1.b()];
    int i2 = this.a.d();
    cj.a(this.a, i2);
    aj aj1 = cv1.e();
    byte[] arrayOfByte = new byte[cv1.c()];
    int i1 = i2 - 1;
    int m = 1;
    int i = i1;
    int n = 0;
    int j = 0;
    int k = 0;
    while (i > 0) {
      int i3 = i;
      if (i == 6)
        i3 = i - 1; 
      i = 0;
      while (i < i2) {
        int i5;
        if (m) {
          i5 = i1 - i;
        } else {
          i5 = i;
        } 
        byte b = 0;
        int i4 = k;
        int i6 = j;
        while (b < 2) {
          int i8 = i3 - b;
          int i7 = n;
          k = i6;
          j = i4;
          if (!aj1.a(i8, i5)) {
            i6++;
            j = i4 << 1;
            i4 = j;
            if (this.a.a(i8, i5))
              i4 = j | 0x1; 
            i7 = n;
            k = i6;
            j = i4;
            if (i6 == 8) {
              arrayOfByte[n] = (byte)i4;
              i7 = n + 1;
              k = 0;
              j = 0;
            } 
          } 
          b++;
          n = i7;
          i6 = k;
          i4 = j;
        } 
        i++;
        j = i6;
        k = i4;
      } 
      m ^= 0x1;
      i = i3 - 2;
    } 
    if (n == cv1.c())
      return arrayOfByte; 
    throw e.a();
  }
  
  void d() {
    if (this.c == null)
      return; 
    cj cj = cj.values()[this.c.b()];
    int i = this.a.d();
    cj.a(this.a, i);
  }
  
  void e() {
    for (int i = 0; i < this.a.c(); i = j) {
      int j = i + 1;
      for (int k = j; k < this.a.d(); k++) {
        if (this.a.a(i, k) != this.a.a(k, i)) {
          this.a.c(k, i);
          this.a.c(i, k);
        } 
      } 
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ch.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */