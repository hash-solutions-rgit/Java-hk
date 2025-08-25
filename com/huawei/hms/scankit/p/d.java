package com.huawei.hms.scankit.p;

public final class d {
  private static final int[] a = new int[] { 3808, 476, 2107, 1799 };
  
  private final aj b;
  
  private boolean c;
  
  private int d;
  
  private int e;
  
  private int f;
  
  private int g;
  
  public d(aj paramaj) {
    this.b = paramaj;
  }
  
  private static float a(aa paramaa1, aa paramaa2) {
    return r.a(paramaa1.a(), paramaa1.b(), paramaa2.a(), paramaa2.b());
  }
  
  private static int a(long paramLong, boolean paramBoolean) throws e {
    byte b1;
    byte b2;
    if (paramBoolean) {
      b2 = 7;
      b1 = 2;
    } else {
      b2 = 10;
      b1 = 4;
    } 
    int[] arrayOfInt = new int[b2];
    int i;
    for (i = b2 - 1; i >= 0; i--) {
      arrayOfInt[i] = (int)paramLong & 0xF;
      paramLong >>= 4L;
    } 
    try {
      x x = new x();
      this(l.d);
      x.a(arrayOfInt, b2 - b1);
      b2 = 0;
      i = 0;
      while (b2 < b1) {
        i = (i << 4) + arrayOfInt[b2];
        b2++;
      } 
      return i;
    } catch (e e) {
      throw e.a();
    } 
  }
  
  private int a(aa paramaa1, aa paramaa2, int paramInt) {
    float f5 = a(paramaa1, paramaa2);
    float f4 = f5 / paramInt;
    float f3 = paramaa1.a();
    float f1 = paramaa1.b();
    float f2 = (paramaa2.a() - paramaa1.a()) * f4 / f5;
    f4 = f4 * (paramaa2.b() - paramaa1.b()) / f5;
    byte b = 0;
    int i;
    for (i = 0; b < paramInt; i = j) {
      aj aj1 = this.b;
      f5 = b;
      int j = i;
      if (aj1.a(r.a(f5 * f2 + f3), r.a(f5 * f4 + f1)))
        j = i | 1 << paramInt - b - 1; 
      b++;
    } 
    return i;
  }
  
  private int a(a parama1, a parama2) {
    float f5 = b(parama1, parama2);
    float f3 = (parama2.b() - parama1.b()) / f5;
    float f4 = (parama2.c() - parama1.c()) / f5;
    float f2 = parama1.b();
    float f1 = parama1.c();
    boolean bool2 = this.b.a(parama1.b(), parama1.c());
    int j = (int)Math.ceil(f5);
    boolean bool1 = false;
    byte b = 0;
    int i;
    for (i = 0; b < j; i = k) {
      f2 += f3;
      f1 += f4;
      int k = i;
      if (this.b.a(r.a(f2), r.a(f1)) != bool2)
        k = i + 1; 
      b++;
    } 
    f1 = i / f5;
    if (f1 > 0.1F && f1 < 0.9F)
      return 0; 
    i = 1;
    if (f1 <= 0.1F)
      bool1 = true; 
    if (bool1 != bool2)
      i = -1; 
    return i;
  }
  
  private static int a(int[] paramArrayOfint, int paramInt) throws e {
    int j = paramArrayOfint.length;
    boolean bool = false;
    byte b = 0;
    int i = 0;
    while (b < j) {
      int k = paramArrayOfint[b];
      i = (i << 3) + (k >> paramInt - 2 << 1) + (k & 0x1);
      b++;
    } 
    for (paramInt = bool; paramInt < 4; paramInt++) {
      if (Integer.bitCount(a[paramInt] ^ ((i & 0x1) << 11) + (i >> 1)) <= 2)
        return paramInt; 
    } 
    throw e.a();
  }
  
  private aj a(aj paramaj, aa paramaa1, aa paramaa2, aa paramaa3, aa paramaa4) throws e {
    n n = n.a();
    int i = b();
    float f2 = i / 2.0F;
    int j = this.f;
    float f1 = f2 - j;
    f2 += j;
    return n.a(paramaj, i, i, f1, f1, f2, f1, f2, f2, f1, f2, paramaa1.a(), paramaa1.b(), paramaa2.a(), paramaa2.b(), paramaa3.a(), paramaa3.b(), paramaa4.a(), paramaa4.b());
  }
  
  private a a() {
    aa aa1;
    aa aa2;
    aa aa3;
    aa aa4;
    try {
      af af = new af();
      this(this.b);
      aa[] arrayOfAa = af.a();
      aa1 = arrayOfAa[0];
      aa3 = arrayOfAa[1];
      aa2 = arrayOfAa[2];
      aa4 = arrayOfAa[3];
    } catch (e e) {
      int n = this.b.c() / 2;
      int i1 = this.b.d() / 2;
      int m = n + 7;
      int k = i1 - 7;
      aa1 = a(new a(m, k), false, 1, -1).a();
      i1 += 7;
      aa3 = a(new a(m, i1), false, 1, 1).a();
      m = n - 7;
      aa2 = a(new a(m, i1), false, -1, 1).a();
      aa4 = a(new a(m, k), false, -1, -1).a();
    } 
    int j = r.a((aa1.a() + aa4.a() + aa3.a() + aa2.a()) / 4.0F);
    int i = r.a((aa1.b() + aa4.b() + aa3.b() + aa2.b()) / 4.0F);
    try {
      af af = new af();
      this(this.b, 15, j, i);
      aa[] arrayOfAa = af.a();
      aa2 = arrayOfAa[0];
      aa3 = arrayOfAa[1];
      aa aa5 = arrayOfAa[2];
      aa aa6 = arrayOfAa[3];
    } catch (e e) {
      int m = j + 7;
      int k = i - 7;
      aa2 = a(new a(m, k), false, 1, -1).a();
      i += 7;
      aa3 = a(new a(m, i), false, 1, 1).a();
      j -= 7;
      aa1 = a(new a(j, i), false, -1, 1).a();
      aa4 = a(new a(j, k), false, -1, -1).a();
    } 
    return new a(r.a((aa2.a() + aa4.a() + aa3.a() + aa1.a()) / 4.0F), r.a((aa2.b() + aa4.b() + aa3.b() + aa1.b()) / 4.0F));
  }
  
  private a a(a parama, boolean paramBoolean, int paramInt1, int paramInt2) {
    int i = parama.b() + paramInt1;
    int j = parama.c();
    while (true) {
      j += paramInt2;
      if (a(i, j) && this.b.a(i, j) == paramBoolean) {
        i += paramInt1;
        continue;
      } 
      break;
    } 
    i -= paramInt1;
    j -= paramInt2;
    while (a(i, j) && this.b.a(i, j) == paramBoolean)
      i += paramInt1; 
    i -= paramInt1;
    for (paramInt1 = j; a(i, paramInt1) && this.b.a(i, paramInt1) == paramBoolean; paramInt1 += paramInt2);
    return new a(i, paramInt1 - paramInt2);
  }
  
  private void a(aa[] paramArrayOfaa) throws e {
    int i = 0;
    if (a(paramArrayOfaa[0]) && a(paramArrayOfaa[1]) && a(paramArrayOfaa[2]) && a(paramArrayOfaa[3])) {
      int j = this.f * 2;
      int[] arrayOfInt = new int[4];
      arrayOfInt[0] = a(paramArrayOfaa[0], paramArrayOfaa[1], j);
      arrayOfInt[1] = a(paramArrayOfaa[1], paramArrayOfaa[2], j);
      arrayOfInt[2] = a(paramArrayOfaa[2], paramArrayOfaa[3], j);
      arrayOfInt[3] = a(paramArrayOfaa[3], paramArrayOfaa[0], j);
      this.g = a(arrayOfInt, j);
      long l = 0L;
      while (i < 4) {
        long l1;
        j = arrayOfInt[(this.g + i) % 4];
        if (this.c) {
          l1 = l << 7L;
          l = (j >> 1 & 0x7F);
        } else {
          l1 = l << 10L;
          l = ((j >> 2 & 0x3E0) + (j >> 1 & 0x1F));
        } 
        l = l1 + l;
        i++;
      } 
      i = a(l, this.c);
      if (this.c) {
        this.d = (i >> 6) + 1;
        this.e = (i & 0x3F) + 1;
      } else {
        this.d = (i >> 11) + 1;
        this.e = (i & 0x7FF) + 1;
      } 
      return;
    } 
    throw e.a();
  }
  
  private boolean a(int paramInt1, int paramInt2) {
    boolean bool;
    if (paramInt1 >= 0 && paramInt1 < this.b.c() && paramInt2 > 0 && paramInt2 < this.b.d()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private boolean a(aa paramaa) {
    return a(r.a(paramaa.a()), r.a(paramaa.b()));
  }
  
  private boolean a(a parama1, a parama2, a parama3, a parama4) {
    parama1 = new a(parama1.b() - 3, parama1.c() + 3);
    parama2 = new a(parama2.b() - 3, parama2.c() - 3);
    parama3 = new a(parama3.b() + 3, parama3.c() - 3);
    parama4 = new a(parama4.b() + 3, parama4.c() + 3);
    int i = a(parama4, parama1);
    boolean bool = false;
    if (i == 0)
      return false; 
    if (a(parama1, parama2) != i)
      return false; 
    if (a(parama2, parama3) != i)
      return false; 
    if (a(parama3, parama4) == i)
      bool = true; 
    return bool;
  }
  
  private aa[] a(a parama) throws e {
    this.f = 1;
    a a1 = parama;
    a a2 = a1;
    a a3 = a2;
    int j = 1;
    while (this.f < 9) {
      a a6 = a(parama, j, 1, -1);
      a a5 = a(a1, j, 1, 1);
      a a4 = a(a2, j, -1, 1);
      a a7 = a(a3, j, -1, -1);
      if (this.f > 2) {
        double d1 = (b(a7, a6) * this.f / b(a3, parama) * (this.f + 2));
        if (d1 >= 0.75D && d1 <= 1.25D && b(a6, a5, a4, a7)) {
          if (!a(a6, a5, a4, a7)) {
            int k = this.f;
            if (k == 5 || k == 7)
              break; 
          } 
        } else {
          break;
        } 
      } 
      j ^= 0x1;
      this.f++;
      a3 = a7;
      parama = a6;
      a1 = a5;
      a2 = a4;
    } 
    int i = this.f;
    if (i == 5 || i == 7) {
      if (i == 5) {
        j = 1;
      } else {
        j = 0;
      } 
      this.c = j;
      aa aa1 = new aa(parama.b() + 0.5F, parama.c() - 0.5F);
      aa aa2 = new aa(a1.b() + 0.5F, a1.c() + 0.5F);
      aa aa3 = new aa(a2.b() - 0.5F, a2.c() + 0.5F);
      aa aa4 = new aa(a3.b() - 0.5F, a3.c() - 0.5F);
      i = this.f;
      return a(new aa[] { aa1, aa2, aa3, aa4 }, i * 2 - 3, i * 2);
    } 
    throw e.a();
  }
  
  private static aa[] a(aa[] paramArrayOfaa, int paramInt1, int paramInt2) {
    float f1 = paramInt2 / paramInt1 * 2.0F;
    float f7 = paramArrayOfaa[0].a();
    float f6 = paramArrayOfaa[2].a();
    float f4 = paramArrayOfaa[0].b();
    float f5 = paramArrayOfaa[2].b();
    float f2 = (paramArrayOfaa[0].a() + paramArrayOfaa[2].a()) / 2.0F;
    float f3 = (paramArrayOfaa[0].b() + paramArrayOfaa[2].b()) / 2.0F;
    f6 = (f7 - f6) * f1;
    f4 = (f4 - f5) * f1;
    aa aa1 = new aa(f2 + f6, f3 + f4);
    aa aa2 = new aa(f2 - f6, f3 - f4);
    f7 = paramArrayOfaa[1].a();
    f6 = paramArrayOfaa[3].a();
    f4 = paramArrayOfaa[1].b();
    f5 = paramArrayOfaa[3].b();
    f2 = (paramArrayOfaa[1].a() + paramArrayOfaa[3].a()) / 2.0F;
    f3 = (paramArrayOfaa[1].b() + paramArrayOfaa[3].b()) / 2.0F;
    f6 = (f7 - f6) * f1;
    f1 *= f4 - f5;
    return new aa[] { aa1, new aa(f2 + f6, f3 + f1), aa2, new aa(f2 - f6, f3 - f1) };
  }
  
  private static float b(a parama1, a parama2) {
    return r.a(parama1.b(), parama1.c(), parama2.b(), parama2.c());
  }
  
  private int b() {
    if (this.c)
      return this.d * 4 + 11; 
    int i = this.d;
    return (i <= 4) ? (i * 4 + 15) : (i * 4 + ((i - 4) / 8 + 1) * 2 + 15);
  }
  
  private boolean b(a parama1, a parama2, a parama3, a parama4) {
    float f2 = (a.a(parama1) + a.a(parama2) + a.a(parama3) + a.a(parama4)) / 4.0F;
    float f1 = (a.b(parama1) + a.b(parama2) + a.b(parama3) + a.b(parama4)) / 4.0F;
    a a1 = new a((int)Math.ceil(f2), (int)Math.ceil(f1));
    f1 = b(a1, parama1);
    float f3 = b(a1, parama2);
    f2 = b(a1, parama3);
    float f4 = b(a1, parama4);
    double d1 = (f1 / f3);
    if (d1 > 0.75D && d1 < 1.25D) {
      d1 = (f1 / f2);
      if (d1 > 0.75D && d1 < 1.25D) {
        d1 = (f1 / f4);
        if (d1 > 0.75D && d1 < 1.25D)
          return true; 
      } 
    } 
    return false;
  }
  
  private aa[] b(aa[] paramArrayOfaa) {
    return a(paramArrayOfaa, this.f * 2, b());
  }
  
  public a a(boolean paramBoolean) throws e {
    aa[] arrayOfAa = a(a());
    if (paramBoolean) {
      aa aa = arrayOfAa[0];
      arrayOfAa[0] = arrayOfAa[2];
      arrayOfAa[2] = aa;
    } 
    a(arrayOfAa);
    aj aj1 = this.b;
    int i = this.g;
    return new a(a(aj1, arrayOfAa[i % 4], arrayOfAa[(i + 1) % 4], arrayOfAa[(i + 2) % 4], arrayOfAa[(i + 3) % 4]), b(arrayOfAa), this.c, this.e, this.d);
  }
  
  static final class a {
    private final int a;
    
    private final int b;
    
    a(int param1Int1, int param1Int2) {
      this.a = param1Int1;
      this.b = param1Int2;
    }
    
    aa a() {
      return new aa(this.a, this.b);
    }
    
    int b() {
      return this.a;
    }
    
    int c() {
      return this.b;
    }
    
    public String toString() {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("<");
      stringBuilder.append(this.a);
      stringBuilder.append(' ');
      stringBuilder.append(this.b);
      stringBuilder.append('>');
      return stringBuilder.toString();
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */