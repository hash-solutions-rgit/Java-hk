package com.huawei.hms.scankit.p;

public final class bw {
  private final bx a = bx.a;
  
  private int[] a(by paramby) throws e {
    int j = paramby.a();
    int[] arrayOfInt = new int[j];
    byte b = 1;
    int i;
    for (i = 0; b < this.a.c() && i < j; i = k) {
      int k = i;
      if (paramby.b(b) == 0) {
        arrayOfInt[i] = this.a.c(b);
        k = i + 1;
      } 
      b++;
    } 
    if (i == j)
      return arrayOfInt; 
    throw e.a();
  }
  
  private int[] a(by paramby1, by paramby2, int[] paramArrayOfint) {
    int i = paramby2.a();
    int[] arrayOfInt2 = new int[i];
    byte b;
    for (b = 1; b <= i; b++)
      arrayOfInt2[i - b] = this.a.d(b, paramby2.a(b)); 
    by by1 = new by(this.a, arrayOfInt2);
    i = paramArrayOfint.length;
    int[] arrayOfInt1 = new int[i];
    for (b = 0; b < i; b++) {
      int k = this.a.c(paramArrayOfint[b]);
      int j = this.a.c(0, paramby1.b(k));
      k = this.a.c(by1.b(k));
      arrayOfInt1[b] = this.a.d(j, k);
    } 
    return arrayOfInt1;
  }
  
  private by[] a(by paramby1, by paramby2, int paramInt) throws e {
    by by2 = paramby1;
    by by1 = paramby2;
    if (paramby1.a() < paramby2.a()) {
      by1 = paramby1;
      by2 = paramby2;
    } 
    by by3 = this.a.a();
    paramby2 = this.a.b();
    paramby1 = by1;
    by1 = by2;
    by2 = by3;
    while (true) {
      by3 = by2;
      by2 = by1;
      by1 = paramby1;
      if (by1.a() >= paramInt / 2) {
        if (!by1.b()) {
          by by4 = this.a.a();
          int i = by1.a(by1.a());
          int j = this.a.c(i);
          paramby1 = by2;
          by2 = by4;
          while (paramby1.a() >= by1.a() && !paramby1.b()) {
            i = paramby1.a() - by1.a();
            int k = this.a.d(paramby1.a(paramby1.a()), j);
            by2 = by2.a(this.a.a(i, k));
            paramby1 = paramby1.b(by1.a(i, k));
          } 
          by3 = by2.c(paramby2).b(by3).c();
          by2 = paramby2;
          paramby2 = by3;
          continue;
        } 
        throw e.a();
      } 
      paramInt = paramby2.a(0);
      if (paramInt != 0) {
        paramInt = this.a.c(paramInt);
        return new by[] { paramby2.c(paramInt), by1.c(paramInt) };
      } 
      throw e.a();
    } 
  }
  
  public int a(int[] paramArrayOfint1, int paramInt, int[] paramArrayOfint2) throws e {
    by by2 = new by(this.a, paramArrayOfint1);
    int[] arrayOfInt3 = new int[paramInt];
    boolean bool = false;
    int i = paramInt;
    int j = 0;
    while (i > 0) {
      int k = by2.b(this.a.a(i));
      arrayOfInt3[paramInt - i] = k;
      if (k != 0)
        j = 1; 
      i--;
    } 
    if (!j)
      return 0; 
    by2 = this.a.b();
    if (paramArrayOfint2 != null) {
      j = paramArrayOfint2.length;
      for (i = 0; i < j; i++) {
        int k = paramArrayOfint2[i];
        k = this.a.a(paramArrayOfint1.length - 1 - k);
        bx bx1 = this.a;
        by2 = by2.c(new by(bx1, new int[] { bx1.c(0, k), 1 }));
      } 
    } 
    by by1 = new by(this.a, arrayOfInt3);
    by[] arrayOfBy = a(this.a.a(paramInt, 1), by1, paramInt);
    by1 = arrayOfBy[0];
    by by3 = arrayOfBy[1];
    int[] arrayOfInt2 = a(by1);
    int[] arrayOfInt1 = a(by3, by1, arrayOfInt2);
    paramInt = bool;
    while (paramInt < arrayOfInt2.length) {
      i = paramArrayOfint1.length - 1 - this.a.b(arrayOfInt2[paramInt]);
      if (i >= 0) {
        paramArrayOfint1[i] = this.a.c(paramArrayOfint1[i], arrayOfInt1[paramInt]);
        paramInt++;
        continue;
      } 
      throw e.a();
    } 
    return arrayOfInt2.length;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bw.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */