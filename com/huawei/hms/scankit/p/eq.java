package com.huawei.hms.scankit.p;

import java.util.Arrays;

public class eq {
  private final CharSequence a;
  
  private final int b;
  
  private final int c;
  
  private final byte[] d;
  
  public eq(CharSequence paramCharSequence, int paramInt1, int paramInt2) {
    this.a = paramCharSequence;
    this.c = paramInt1;
    this.b = paramInt2;
    byte[] arrayOfByte = new byte[paramInt1 * paramInt2];
    this.d = arrayOfByte;
    Arrays.fill(arrayOfByte, (byte)-1);
  }
  
  private void a(int paramInt) {
    a(this.b - 1, 0, paramInt, 1);
    a(this.b - 1, 1, paramInt, 2);
    a(this.b - 1, 2, paramInt, 3);
    a(0, this.c - 2, paramInt, 4);
    a(0, this.c - 1, paramInt, 5);
    a(1, this.c - 1, paramInt, 6);
    a(2, this.c - 1, paramInt, 7);
    a(3, this.c - 1, paramInt, 8);
  }
  
  private void a(int paramInt1, int paramInt2, int paramInt3) {
    int k = paramInt1 - 2;
    int j = paramInt2 - 2;
    a(k, j, paramInt3, 1);
    int i = paramInt2 - 1;
    a(k, i, paramInt3, 2);
    k = paramInt1 - 1;
    a(k, j, paramInt3, 3);
    a(k, i, paramInt3, 4);
    a(k, paramInt2, paramInt3, 5);
    a(paramInt1, j, paramInt3, 6);
    a(paramInt1, i, paramInt3, 7);
    a(paramInt1, paramInt2, paramInt3, 8);
  }
  
  private void a(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    int i = paramInt1;
    int j = paramInt2;
    if (paramInt1 < 0) {
      j = this.b;
      i = paramInt1 + j;
      j = paramInt2 + 4 - (j + 4) % 8;
    } 
    paramInt2 = i;
    paramInt1 = j;
    if (j < 0) {
      paramInt2 = this.c;
      paramInt1 = j + paramInt2;
      paramInt2 = i + 4 - (paramInt2 + 4) % 8;
    } 
    paramInt3 = this.a.charAt(paramInt3);
    boolean bool = true;
    if ((paramInt3 & 1 << 8 - paramInt4) == 0)
      bool = false; 
    a(paramInt1, paramInt2, bool);
  }
  
  private void a(int paramInt1, int paramInt2, boolean paramBoolean) {
    this.d[paramInt2 * this.c + paramInt1] = (byte)paramBoolean;
  }
  
  private void b(int paramInt) {
    a(this.b - 3, 0, paramInt, 1);
    a(this.b - 2, 0, paramInt, 2);
    a(this.b - 1, 0, paramInt, 3);
    a(0, this.c - 4, paramInt, 4);
    a(0, this.c - 3, paramInt, 5);
    a(0, this.c - 2, paramInt, 6);
    a(0, this.c - 1, paramInt, 7);
    a(1, this.c - 1, paramInt, 8);
  }
  
  private boolean b(int paramInt1, int paramInt2) {
    boolean bool;
    if (this.d[paramInt2 * this.c + paramInt1] >= 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private void c(int paramInt) {
    a(this.b - 3, 0, paramInt, 1);
    a(this.b - 2, 0, paramInt, 2);
    a(this.b - 1, 0, paramInt, 3);
    a(0, this.c - 2, paramInt, 4);
    a(0, this.c - 1, paramInt, 5);
    a(1, this.c - 1, paramInt, 6);
    a(2, this.c - 1, paramInt, 7);
    a(3, this.c - 1, paramInt, 8);
  }
  
  private void d(int paramInt) {
    a(this.b - 1, 0, paramInt, 1);
    a(this.b - 1, this.c - 1, paramInt, 2);
    a(0, this.c - 3, paramInt, 3);
    a(0, this.c - 2, paramInt, 4);
    a(0, this.c - 1, paramInt, 5);
    a(1, this.c - 3, paramInt, 6);
    a(1, this.c - 2, paramInt, 7);
    a(1, this.c - 1, paramInt, 8);
  }
  
  public final void a() {
    int j = 0;
    int k = 0;
    int i = 4;
    while (true) {
      int i2;
      int m = k;
      if (i == this.b) {
        m = k;
        if (!j) {
          a(k);
          m = k + 1;
        } 
      } 
      int n = m;
      if (i == this.b - 2) {
        n = m;
        if (!j) {
          n = m;
          if (this.c % 4 != 0) {
            b(m);
            n = m + 1;
          } 
        } 
      } 
      k = n;
      if (i == this.b - 2) {
        k = n;
        if (!j) {
          k = n;
          if (this.c % 8 == 4) {
            c(n);
            k = n + 1;
          } 
        } 
      } 
      int i1 = j;
      m = k;
      n = i;
      if (i == this.b + 4) {
        i1 = j;
        m = k;
        n = i;
        if (j == 2) {
          i1 = j;
          m = k;
          n = i;
          if (this.c % 8 == 0) {
            d(k);
            m = k + 1;
            n = i;
            i1 = j;
          } 
        } 
      } 
      while (true) {
        i = m;
        if (n < this.b) {
          i = m;
          if (i1) {
            i = m;
            if (!b(i1, n)) {
              a(n, i1, m);
              i = m + 1;
            } 
          } 
        } 
        k = n - 2;
        j = i1 + 2;
        if (k >= 0) {
          i1 = j;
          m = i;
          n = k;
          if (j >= this.c)
            break; 
          continue;
        } 
        break;
      } 
      m = k + 1;
      k = j + 3;
      j = m;
      while (true) {
        m = i;
        if (j >= 0) {
          m = i;
          if (k < this.c) {
            m = i;
            if (!b(k, j)) {
              a(j, k, i);
              m = i + 1;
            } 
          } 
        } 
        n = j + 2;
        i1 = k - 2;
        i2 = this.b;
        if (n < i2) {
          k = i1;
          i = m;
          j = n;
          if (i1 < 0)
            break; 
          continue;
        } 
        break;
      } 
      n += 3;
      j = ++i1;
      k = m;
      i = n;
      if (n >= i2) {
        int i3 = this.c;
        j = i1;
        k = m;
        i = n;
        if (i1 >= i3) {
          if (!b(i3 - 1, i2 - 1)) {
            a(this.c - 1, this.b - 1, true);
            a(this.c - 2, this.b - 2, true);
          } 
          return;
        } 
      } 
    } 
  }
  
  public final boolean a(int paramInt1, int paramInt2) {
    paramInt1 = this.d[paramInt2 * this.c + paramInt1];
    boolean bool = true;
    if (paramInt1 != 1)
      bool = false; 
    return bool;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\eq.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */