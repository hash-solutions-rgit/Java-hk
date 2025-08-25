package com.huawei.hms.scankit.p;

public final class af {
  private final aj a;
  
  private final int b;
  
  private final int c;
  
  private final int d;
  
  private final int e;
  
  private final int f;
  
  private final int g;
  
  public af(aj paramaj) throws e {
    this(paramaj, 10, paramaj.c() / 2, paramaj.d() / 2);
  }
  
  public af(aj paramaj, int paramInt1, int paramInt2, int paramInt3) throws e {
    this.a = paramaj;
    int i = paramaj.d();
    this.b = i;
    int j = paramaj.c();
    this.c = j;
    int m = paramInt1 / 2;
    paramInt1 = paramInt2 - m;
    this.d = paramInt1;
    int k = paramInt2 + m;
    this.e = k;
    paramInt2 = paramInt3 - m;
    this.g = paramInt2;
    paramInt3 += m;
    this.f = paramInt3;
    if (paramInt2 >= 0 && paramInt1 >= 0 && paramInt3 < i && k < j)
      return; 
    throw e.a();
  }
  
  private aa a(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4) {
    int i = r.a(r.a(paramFloat1, paramFloat2, paramFloat3, paramFloat4));
    float f = i;
    paramFloat3 = (paramFloat3 - paramFloat1) / f;
    paramFloat4 = (paramFloat4 - paramFloat2) / f;
    for (byte b = 0; b < i; b++) {
      f = b;
      int k = r.a(f * paramFloat3 + paramFloat1);
      int j = r.a(f * paramFloat4 + paramFloat2);
      if (this.a.a(k, j))
        return new aa(k, j); 
    } 
    return null;
  }
  
  private boolean a(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean) {
    int i = paramInt1;
    if (paramBoolean) {
      while (paramInt1 <= paramInt2) {
        if (this.a.a(paramInt1, paramInt3))
          return true; 
        paramInt1++;
      } 
    } else {
      while (i <= paramInt2) {
        if (this.a.a(paramInt3, i))
          return true; 
        i++;
      } 
    } 
    return false;
  }
  
  private aa[] a(aa paramaa1, aa paramaa2, aa paramaa3, aa paramaa4) {
    float f2 = paramaa1.a();
    float f8 = paramaa1.b();
    float f1 = paramaa2.a();
    float f7 = paramaa2.b();
    float f6 = paramaa3.a();
    float f3 = paramaa3.b();
    float f5 = paramaa4.a();
    float f4 = paramaa4.b();
    return (f2 < this.c / 2.0F) ? new aa[] { new aa(f5 - 1.0F, f4 + 1.0F), new aa(f1 + 1.0F, f7 + 1.0F), new aa(f6 - 1.0F, f3 - 1.0F), new aa(f2 + 1.0F, f8 - 1.0F) } : new aa[] { new aa(f5 + 1.0F, f4 + 1.0F), new aa(f1 + 1.0F, f7 - 1.0F), new aa(f6 - 1.0F, f3 + 1.0F), new aa(f2 - 1.0F, f8 - 1.0F) };
  }
  
  public aa[] a() throws e {
    int i1;
    int i2;
    int i4;
    int k = this.d;
    int i3 = this.e;
    int n = this.g;
    int m = this.f;
    byte b2 = 0;
    boolean bool2 = true;
    boolean bool1 = false;
    byte b1 = 0;
    int i = b1;
    int j = i;
    int i6 = j;
    int i8 = 1;
    int i5 = j;
    int i7 = i;
    i = n;
    while (true) {
      i2 = k;
      j = i3;
      i1 = i;
      n = m;
      i4 = b2;
      if (i8) {
        i1 = 0;
        boolean bool3 = true;
        boolean bool = bool1;
        j = i3;
        while ((bool3 || !bool) && j < this.c) {
          boolean bool4 = a(i, m, j, false);
          if (bool4) {
            j++;
            bool = true;
            i1 = 1;
            bool3 = bool4;
            continue;
          } 
          bool3 = bool4;
          if (!bool) {
            j++;
            bool3 = bool4;
          } 
        } 
        if (j < this.c) {
          bool3 = true;
          byte b = b1;
          n = m;
          while ((bool3 || b == 0) && n < this.b) {
            boolean bool4 = a(k, j, n, true);
            if (bool4) {
              n++;
              b = 1;
              i1 = 1;
              bool3 = bool4;
              continue;
            } 
            bool3 = bool4;
            if (b == 0) {
              n++;
              bool3 = bool4;
            } 
          } 
          if (n >= this.b) {
            m = n;
          } else {
            bool3 = true;
            m = i1;
            int i9 = i7;
            i1 = k;
            while ((bool3 || i9 == 0) && i1 >= 0) {
              boolean bool4 = a(i, n, i1, false);
              if (bool4) {
                i1--;
                i9 = 1;
                m = 1;
                bool3 = bool4;
                continue;
              } 
              bool3 = bool4;
              if (i9 == 0) {
                i1--;
                bool3 = bool4;
              } 
            } 
            if (i1 < 0) {
              k = i1;
              m = n;
            } else {
              bool3 = true;
              int i10 = i6;
              i4 = m;
              i2 = i;
              while ((bool3 || i10 == 0) && i2 >= 0) {
                boolean bool4 = a(i1, j, i2, true);
                if (bool4) {
                  i2--;
                  i4 = 1;
                  i10 = 1;
                  bool3 = bool4;
                  continue;
                } 
                bool3 = bool4;
                if (i10 == 0) {
                  i2--;
                  bool3 = bool4;
                } 
              } 
              if (i2 < 0) {
                k = i1;
                i = i2;
                m = n;
              } else {
                k = i1;
                i3 = j;
                i = i2;
                m = n;
                i8 = i4;
                bool1 = bool;
                b1 = b;
                i7 = i9;
                i6 = i10;
                if (i4 != 0) {
                  i5 = 1;
                  k = i1;
                  i3 = j;
                  i = i2;
                  m = n;
                  i8 = i4;
                  bool1 = bool;
                  b1 = b;
                  i7 = i9;
                  i6 = i10;
                } 
                continue;
              } 
            } 
          } 
        } 
        i4 = 1;
        i2 = k;
        i1 = i;
        n = m;
      } 
      break;
    } 
    if (i4 == 0 && i5 != 0) {
      k = j - i2;
      aa aa2 = null;
      i = 1;
      aa aa1 = null;
      while (aa1 == null && i < k) {
        aa1 = a(i2, (n - i), (i2 + i), n);
        i++;
      } 
      if (aa1 != null) {
        i = 1;
        aa aa = null;
        while (aa == null && i < k) {
          aa = a(i2, (i1 + i), (i2 + i), i1);
          i++;
        } 
        if (aa != null) {
          i = 1;
          aa aa3 = null;
          while (aa3 == null && i < k) {
            aa3 = a(j, (i1 + i), (j - i), i1);
            i++;
          } 
          if (aa3 != null) {
            for (i = bool2; aa2 == null && i < k; i++)
              aa2 = a(j, (n - i), (j - i), n); 
            if (aa2 != null)
              return a(aa2, aa1, aa3, aa); 
            throw e.a();
          } 
          throw e.a();
        } 
        throw e.a();
      } 
      throw e.a();
    } 
    throw e.a();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\af.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */