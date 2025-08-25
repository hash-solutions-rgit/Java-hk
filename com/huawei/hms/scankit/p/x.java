package com.huawei.hms.scankit.p;

public final class x {
  private final l a;
  
  public x(l paraml) {
    this.a = paraml;
  }
  
  private int[] a(m paramm) throws e {
    int j = paramm.b();
    int i = 0;
    byte b = 1;
    if (j == 1)
      return new int[] { paramm.a(1) }; 
    int[] arrayOfInt = new int[j];
    while (b < this.a.c() && i < j) {
      int k = i;
      if (paramm.b(b) == 0) {
        arrayOfInt[i] = this.a.c(b);
        k = i + 1;
      } 
      b++;
      i = k;
    } 
    if (i == j)
      return arrayOfInt; 
    throw e.a("Error locator degree does not match number of roots");
  }
  
  private int[] a(m paramm, int[] paramArrayOfint) {
    int i = paramArrayOfint.length;
    int[] arrayOfInt = new int[i];
    for (byte b = 0; b < i; b++) {
      int k = this.a.c(paramArrayOfint[b]);
      int j = 1;
      byte b1 = 0;
      while (b1 < i) {
        int n = j;
        if (b != b1) {
          n = this.a.c(paramArrayOfint[b1], k);
          if ((n & 0x1) == 0) {
            n |= 0x1;
          } else {
            n &= 0xFFFFFFFE;
          } 
          n = this.a.c(j, n);
        } 
        b1++;
        j = n;
      } 
      arrayOfInt[b] = this.a.c(paramm.b(k), this.a.c(j));
      if (this.a.d() != 0)
        arrayOfInt[b] = this.a.c(arrayOfInt[b], k); 
    } 
    return arrayOfInt;
  }
  
  private m[] a(m paramm1, m paramm2, int paramInt) throws e {
    m m1 = paramm1;
    m m2 = paramm2;
    if (paramm1.b() < paramm2.b()) {
      m2 = paramm1;
      m1 = paramm2;
    } 
    m m3 = this.a.a();
    paramm2 = this.a.b();
    paramm1 = m2;
    m2 = m3;
    while (true) {
      m3 = m2;
      m2 = m1;
      m1 = paramm1;
      if (m1.b() >= paramInt / 2) {
        if (!m1.c()) {
          m m4 = this.a.a();
          int i = m1.a(m1.b());
          int j = this.a.c(i);
          paramm1 = m2;
          m2 = m4;
          while (paramm1.b() >= m1.b() && !paramm1.c()) {
            int k = paramm1.b() - m1.b();
            i = this.a.c(paramm1.a(paramm1.b()), j);
            m2 = m2.a(this.a.a(k, i));
            paramm1 = paramm1.a(m1.a(k, i));
          } 
          m3 = m2.b(paramm2).a(m3);
          if (paramm1.b() < m1.b()) {
            m2 = paramm2;
            paramm2 = m3;
            continue;
          } 
          throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
        } 
        throw e.a("r_{i-1} was zero");
      } 
      paramInt = paramm2.a(0);
      if (paramInt != 0) {
        paramInt = this.a.c(paramInt);
        return new m[] { paramm2.c(paramInt), m1.c(paramInt) };
      } 
      throw e.a("sigmaTilde(0) was zero");
    } 
  }
  
  public void a(int[] paramArrayOfint, int paramInt) throws e {
    m m3 = new m(this.a, paramArrayOfint);
    int[] arrayOfInt3 = new int[paramInt];
    boolean bool2 = false;
    int i = 0;
    boolean bool1 = true;
    while (i < paramInt) {
      l l1 = this.a;
      int j = m3.b(l1.a(l1.d() + i));
      arrayOfInt3[paramInt - 1 - i] = j;
      if (j != 0)
        bool1 = false; 
      i++;
    } 
    if (bool1)
      return; 
    m m1 = new m(this.a, arrayOfInt3);
    m[] arrayOfM = a(this.a.a(paramInt, 1), m1, paramInt);
    m1 = arrayOfM[0];
    m m2 = arrayOfM[1];
    int[] arrayOfInt1 = a(m1);
    int[] arrayOfInt2 = a(m2, arrayOfInt1);
    paramInt = bool2;
    while (paramInt < arrayOfInt1.length) {
      i = paramArrayOfint.length - 1 - this.a.b(arrayOfInt1[paramInt]);
      if (i >= 0) {
        paramArrayOfint[i] = l.b(paramArrayOfint[i], arrayOfInt2[paramInt]);
        paramInt++;
        continue;
      } 
      throw e.a("Bad error location");
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\x.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */