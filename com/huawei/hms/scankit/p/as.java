package com.huawei.hms.scankit.p;

public final class as {
  private final aj a;
  
  private final af b;
  
  public as(aj paramaj) throws e {
    this.a = paramaj;
    this.b = new af(paramaj);
  }
  
  private int a(aa paramaa1, aa paramaa2) {
    boolean bool;
    int i3 = (int)paramaa1.a();
    int n = (int)paramaa1.b();
    int m = (int)paramaa2.a();
    int k = (int)paramaa2.b();
    if (Math.abs(k - n) > Math.abs(m - i3)) {
      bool = true;
    } else {
      bool = false;
    } 
    int i = i3;
    int j = n;
    int i2 = m;
    int i1 = k;
    if (bool) {
      j = i3;
      i = n;
      i1 = m;
      i2 = k;
    } 
    int i6 = Math.abs(i2 - i);
    int i7 = Math.abs(i1 - j);
    int i4 = -i6 / 2;
    byte b = -1;
    if (j < i1) {
      i3 = 1;
    } else {
      i3 = -1;
    } 
    if (i < i2)
      b = 1; 
    aj aj1 = this.a;
    if (bool) {
      k = j;
    } else {
      k = i;
    } 
    if (bool) {
      m = i;
    } else {
      m = j;
    } 
    boolean bool1 = aj1.a(k, m);
    m = 0;
    int i5 = 0;
    k = 0;
    while (true) {
      n = k;
      if (i != i2) {
        int i8;
        aj1 = this.a;
        if (bool) {
          n = j;
        } else {
          n = i;
        } 
        if (bool) {
          i8 = i;
        } else {
          i8 = j;
        } 
        boolean bool2 = aj1.a(n, i8);
        int i9 = m + 1;
        if (bool2 != bool1) {
          m = i9;
          i8 = i5;
          n = k;
          if (i9 > Math.ceil(i5 / 1.5D)) {
            n = k + 1;
            i8 = i5 - (i5 - i9) / n;
            bool1 = bool2;
            m = 0;
          } 
        } else {
          n = k;
          i8 = i5;
          m = i9;
        } 
        i5 = i4 + i7;
        i4 = j;
        k = i5;
        if (i5 > 0) {
          if (j == i1)
            break; 
          i4 = j + i3;
          k = i5 - i6;
        } 
        i += b;
        j = i4;
        i4 = k;
        i5 = i8;
        k = n;
        continue;
      } 
      break;
    } 
    return n;
  }
  
  private static aa a(aa paramaa, float paramFloat1, float paramFloat2) {
    float f2 = paramaa.a();
    float f1 = paramaa.b();
    if (f2 < paramFloat1) {
      paramFloat1 = f2 - 1.0F;
    } else {
      paramFloat1 = f2 + 1.0F;
    } 
    if (f1 < paramFloat2) {
      paramFloat2 = f1 - 1.0F;
    } else {
      paramFloat2 = f1 + 1.0F;
    } 
    return new aa(paramFloat1, paramFloat2);
  }
  
  private static aa a(aa paramaa1, aa paramaa2, int paramInt) {
    float f2 = paramaa2.a();
    float f3 = paramaa1.a();
    float f1 = (paramInt + 1);
    f2 = (f2 - f3) / f1;
    f1 = (paramaa2.b() - paramaa1.b()) / f1;
    return new aa(paramaa1.a() + f2, paramaa1.b() + f1);
  }
  
  private static aj a(aj paramaj, aa paramaa1, aa paramaa2, aa paramaa3, aa paramaa4, int paramInt1, int paramInt2) throws e {
    n n = n.a();
    float f1 = paramInt1 - 0.5F;
    float f2 = paramInt2 - 0.5F;
    return n.a(paramaj, paramInt1, paramInt2, 0.5F, 0.5F, f1, 0.5F, f1, f2, 0.5F, f2, paramaa1.a(), paramaa1.b(), paramaa4.a(), paramaa4.b(), paramaa3.a(), paramaa3.b(), paramaa2.a(), paramaa2.b());
  }
  
  private boolean a(aa paramaa) {
    boolean bool;
    if (paramaa.a() >= 0.0F && paramaa.a() < this.a.c() && paramaa.b() > 0.0F && paramaa.b() < this.a.d()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private aa[] a(aa[] paramArrayOfaa) {
    aa aa1 = paramArrayOfaa[0];
    aa aa3 = paramArrayOfaa[1];
    aa aa2 = paramArrayOfaa[3];
    aa aa4 = paramArrayOfaa[2];
    int m = a(aa1, aa3);
    int k = a(aa3, aa2);
    int j = a(aa2, aa4);
    int n = a(aa4, aa1);
    paramArrayOfaa = new aa[4];
    paramArrayOfaa[0] = aa4;
    paramArrayOfaa[1] = aa1;
    paramArrayOfaa[2] = aa3;
    paramArrayOfaa[3] = aa2;
    int i = m;
    if (m > k) {
      paramArrayOfaa[0] = aa1;
      paramArrayOfaa[1] = aa3;
      paramArrayOfaa[2] = aa2;
      paramArrayOfaa[3] = aa4;
      i = k;
    } 
    if (i > j) {
      paramArrayOfaa[0] = aa3;
      paramArrayOfaa[1] = aa2;
      paramArrayOfaa[2] = aa4;
      paramArrayOfaa[3] = aa1;
      i = j;
    } 
    if (i > n) {
      paramArrayOfaa[0] = aa2;
      paramArrayOfaa[1] = aa4;
      paramArrayOfaa[2] = aa1;
      paramArrayOfaa[3] = aa3;
    } 
    return paramArrayOfaa;
  }
  
  private aa[] b(aa[] paramArrayOfaa) {
    aa aa2 = paramArrayOfaa[0];
    aa aa3 = paramArrayOfaa[1];
    aa aa5 = paramArrayOfaa[2];
    aa aa4 = paramArrayOfaa[3];
    int i = (a(aa2, aa4) + 1) * 4;
    aa aa6 = a(aa3, aa5, i);
    aa aa1 = a(aa5, aa3, i);
    if (a(aa6, aa2) < a(aa1, aa4)) {
      paramArrayOfaa[0] = aa2;
      paramArrayOfaa[1] = aa3;
      paramArrayOfaa[2] = aa5;
      paramArrayOfaa[3] = aa4;
    } else {
      paramArrayOfaa[0] = aa3;
      paramArrayOfaa[1] = aa5;
      paramArrayOfaa[2] = aa4;
      paramArrayOfaa[3] = aa2;
    } 
    return paramArrayOfaa;
  }
  
  private aa c(aa[] paramArrayOfaa) {
    aa aa2 = paramArrayOfaa[0];
    aa aa4 = paramArrayOfaa[1];
    aa aa6 = paramArrayOfaa[2];
    aa aa5 = paramArrayOfaa[3];
    int i = a(aa2, aa5);
    aa aa3 = a(aa2, aa4, (a(aa4, aa5) + 1) * 4);
    aa aa1 = a(aa6, aa4, (i + 1) * 4);
    i = a(aa3, aa5);
    int j = a(aa1, aa5);
    float f1 = aa5.a();
    float f3 = aa6.a();
    float f4 = aa4.a();
    float f2 = (i + 1);
    aa6 = new aa(f1 + (f3 - f4) / f2, aa5.b() + (aa6.b() - aa4.b()) / f2);
    f3 = aa5.a();
    f1 = aa2.a();
    f4 = aa4.a();
    f2 = (j + 1);
    aa2 = new aa(f3 + (f1 - f4) / f2, aa5.b() + (aa2.b() - aa4.b()) / f2);
    return !a(aa6) ? (a(aa2) ? aa2 : null) : (!a(aa2) ? aa6 : ((a(aa3, aa6) + a(aa1, aa6) > a(aa3, aa2) + a(aa1, aa2)) ? aa6 : aa2));
  }
  
  private aa[] d(aa[] paramArrayOfaa) {
    aa aa3 = paramArrayOfaa[0];
    aa aa4 = paramArrayOfaa[1];
    aa aa2 = paramArrayOfaa[2];
    aa aa1 = paramArrayOfaa[3];
    int i = a(aa3, aa1);
    aa aa6 = a(aa3, aa4, (a(aa2, aa1) + 1) * 4);
    aa aa5 = a(aa2, aa4, (i + 1) * 4);
    int j = a(aa6, aa1) + 1;
    int k = a(aa5, aa1) + 1;
    i = j;
    if ((j & 0x1) == 1)
      i = j + 1; 
    j = k;
    if ((k & 0x1) == 1)
      j = k + 1; 
    float f1 = (aa3.a() + aa4.a() + aa2.a() + aa1.a()) / 4.0F;
    float f2 = (aa3.b() + aa4.b() + aa2.b() + aa1.b()) / 4.0F;
    aa3 = a(aa3, f1, f2);
    aa4 = a(aa4, f1, f2);
    aa2 = a(aa2, f1, f2);
    aa1 = a(aa1, f1, f2);
    j *= 4;
    aa5 = a(aa3, aa4, j);
    i *= 4;
    return new aa[] { a(aa5, aa1, i), a(a(aa4, aa3, j), aa2, i), a(a(aa2, aa1, j), aa4, i), a(a(aa1, aa2, j), aa3, i) };
  }
  
  public k a() throws e {
    aa[] arrayOfAa = b(a(this.b.a()));
    arrayOfAa[3] = c(arrayOfAa);
    if (arrayOfAa[3] != null) {
      aa[] arrayOfAa1 = d(arrayOfAa);
      aa aa1 = arrayOfAa1[0];
      aa aa2 = arrayOfAa1[1];
      aa aa3 = arrayOfAa1[2];
      aa aa4 = arrayOfAa1[3];
      int j = a(aa1, aa4) + 1;
      int k = a(aa3, aa4) + 1;
      int i = j;
      if ((j & 0x1) == 1)
        i = j + 1; 
      j = k;
      if ((k & 0x1) == 1)
        j = k + 1; 
      if (i * 4 < j * 7 && j * 4 < i * 7) {
        k = Math.max(i, j);
        i = k;
        j = i;
      } else {
        k = i;
      } 
      return new k(a(this.a, aa1, aa2, aa3, aa4, k, j), new aa[] { aa1, aa2, aa3, aa4 });
    } 
    throw e.a();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\as.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */