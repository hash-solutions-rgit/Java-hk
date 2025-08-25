package com.huawei.hms.scankit.p;

import java.util.Formatter;

final class bs {
  private final bn a;
  
  private final bt[] b;
  
  private bp c;
  
  private final int d;
  
  bs(bn parambn, bp parambp) {
    this.a = parambn;
    int i = parambn.a();
    this.d = i;
    this.c = parambp;
    this.b = new bt[i + 2];
  }
  
  private static int a(int paramInt1, int paramInt2, bq parambq) {
    if (parambq == null)
      return paramInt2; 
    int i = paramInt2;
    if (!parambq.a())
      if (parambq.a(paramInt1)) {
        parambq.b(paramInt1);
        i = 0;
      } else {
        i = paramInt2 + 1;
      }  
    return i;
  }
  
  private void a(int paramInt1, int paramInt2, bq[] paramArrayOfbq) {
    bq[] arrayOfBq1;
    bq bq1 = paramArrayOfbq[paramInt2];
    bq[] arrayOfBq2 = this.b[paramInt1 - 1].b();
    bt[] arrayOfBt = this.b;
    if (arrayOfBt[++paramInt1] != null) {
      arrayOfBq1 = arrayOfBt[paramInt1].b();
    } else {
      arrayOfBq1 = arrayOfBq2;
    } 
    bq[] arrayOfBq3 = new bq[14];
    arrayOfBq3[2] = arrayOfBq2[paramInt2];
    arrayOfBq3[3] = arrayOfBq1[paramInt2];
    boolean bool = false;
    if (paramInt2 > 0) {
      paramInt1 = paramInt2 - 1;
      arrayOfBq3[0] = paramArrayOfbq[paramInt1];
      arrayOfBq3[4] = arrayOfBq2[paramInt1];
      arrayOfBq3[5] = arrayOfBq1[paramInt1];
    } 
    if (paramInt2 > 1) {
      paramInt1 = paramInt2 - 2;
      arrayOfBq3[8] = paramArrayOfbq[paramInt1];
      arrayOfBq3[10] = arrayOfBq2[paramInt1];
      arrayOfBq3[11] = arrayOfBq1[paramInt1];
    } 
    if (paramInt2 < paramArrayOfbq.length - 1) {
      paramInt1 = paramInt2 + 1;
      arrayOfBq3[1] = paramArrayOfbq[paramInt1];
      arrayOfBq3[6] = arrayOfBq2[paramInt1];
      arrayOfBq3[7] = arrayOfBq1[paramInt1];
    } 
    paramInt1 = bool;
    if (paramInt2 < paramArrayOfbq.length - 2) {
      paramInt1 = paramInt2 + 2;
      arrayOfBq3[9] = paramArrayOfbq[paramInt1];
      arrayOfBq3[12] = arrayOfBq2[paramInt1];
      arrayOfBq3[13] = arrayOfBq1[paramInt1];
      paramInt1 = bool;
    } 
    while (paramInt1 < 14) {
      if (a(bq1, arrayOfBq3[paramInt1]))
        return; 
      paramInt1++;
    } 
  }
  
  private void a(bt parambt) throws e {
    if (parambt != null)
      try {
        ((bu)parambt).a(this.a);
      } catch (ClassCastException classCastException) {
        throw e.a();
      }  
  }
  
  private static boolean a(bq parambq1, bq parambq2) {
    if (parambq2 == null)
      return false; 
    if (parambq2.a() && parambq2.f() == parambq1.f()) {
      parambq1.b(parambq2.h());
      return true;
    } 
    return false;
  }
  
  private int f() {
    int i = g();
    if (i == 0)
      return 0; 
    for (byte b = 1; b < this.d + 1; b++) {
      bq[] arrayOfBq = this.b[b].b();
      for (byte b1 = 0; b1 < arrayOfBq.length; b1++) {
        if (arrayOfBq[b1] != null && !arrayOfBq[b1].a())
          a(b, b1, arrayOfBq); 
      } 
    } 
    return i;
  }
  
  private int g() {
    h();
    return j() + i();
  }
  
  private void h() {
    bt[] arrayOfBt = this.b;
    byte b = 0;
    if (arrayOfBt[0] != null && arrayOfBt[this.d + 1] != null) {
      bq[] arrayOfBq1 = arrayOfBt[0].b();
      bq[] arrayOfBq2 = this.b[this.d + 1].b();
      while (b < arrayOfBq1.length) {
        if (arrayOfBq1[b] != null && arrayOfBq2[b] != null && arrayOfBq1[b].h() == arrayOfBq2[b].h())
          for (byte b1 = 1; b1 <= this.d; b1++) {
            bq bq = this.b[b1].b()[b];
            if (bq != null) {
              bq.b(arrayOfBq1[b].h());
              if (!bq.a())
                this.b[b1].b()[b] = null; 
            } 
          }  
        b++;
      } 
    } 
  }
  
  private int i() {
    bt[] arrayOfBt = this.b;
    int i = this.d;
    if (arrayOfBt[i + 1] == null)
      return 0; 
    bq[] arrayOfBq = arrayOfBt[i + 1].b();
    byte b = 0;
    for (i = 0; b < arrayOfBq.length; i = j) {
      int j;
      if (arrayOfBq[b] == null) {
        j = i;
      } else {
        int n = arrayOfBq[b].h();
        int k = this.d + 1;
        int m = 0;
        while (true) {
          j = i;
          if (k > 0) {
            j = i;
            if (m < 2) {
              bq bq = this.b[k].b()[b];
              int i1 = i;
              j = m;
              if (bq != null) {
                m = a(n, m, bq);
                i1 = i;
                j = m;
                if (!bq.a()) {
                  i1 = i + 1;
                  j = m;
                } 
              } 
              k--;
              i = i1;
              m = j;
              continue;
            } 
          } 
          break;
        } 
      } 
      b++;
    } 
    return i;
  }
  
  private int j() {
    bt[] arrayOfBt = this.b;
    if (arrayOfBt[0] == null)
      return 0; 
    bq[] arrayOfBq = arrayOfBt[0].b();
    byte b = 0;
    int i;
    for (i = 0; b < arrayOfBq.length; i = j) {
      int j;
      if (arrayOfBq[b] == null) {
        j = i;
      } else {
        int m = arrayOfBq[b].h();
        int k = 0;
        byte b1 = 1;
        while (true) {
          j = i;
          if (b1 < this.d + 1) {
            j = i;
            if (k < 2) {
              bq bq = this.b[b1].b()[b];
              int n = i;
              j = k;
              if (bq != null) {
                k = a(m, k, bq);
                n = i;
                j = k;
                if (!bq.a()) {
                  n = i + 1;
                  j = k;
                } 
              } 
              b1++;
              i = n;
              k = j;
              continue;
            } 
          } 
          break;
        } 
      } 
      b++;
    } 
    return i;
  }
  
  bt a(int paramInt) {
    return this.b[paramInt];
  }
  
  void a(int paramInt, bt parambt) {
    this.b[paramInt] = parambt;
  }
  
  void a(bp parambp) {
    this.c = parambp;
  }
  
  bt[] a() throws e {
    a(this.b[0]);
    a(this.b[this.d + 1]);
    for (int i = 928;; i = j) {
      int j = f();
      if (j <= 0 || j >= i)
        break; 
    } 
    return this.b;
  }
  
  int b() {
    return this.d;
  }
  
  int c() {
    return this.a.c();
  }
  
  int d() {
    return this.a.b();
  }
  
  bp e() {
    return this.c;
  }
  
  public String toString() {
    bt[] arrayOfBt = this.b;
    bt bt2 = arrayOfBt[0];
    bt bt1 = bt2;
    if (bt2 == null)
      bt1 = arrayOfBt[this.d + 1]; 
    Formatter formatter = new Formatter();
    byte b = 0;
    try {
      while (b < (bt1.b()).length) {
        formatter.format("CW %3d:", new Object[] { Integer.valueOf(b) });
        for (byte b1 = 0; b1 < this.d + 2; b1++) {
          arrayOfBt = this.b;
          bt bt3 = arrayOfBt[b1];
          if (bt3 == null) {
            formatter.format("    |   ", new Object[0]);
          } else {
            bq bq = arrayOfBt[b1].b()[b];
            if (bq == null) {
              formatter.format("    |   ", new Object[0]);
            } else {
              formatter.format(" %3d|%3d", new Object[] { Integer.valueOf(bq.h()), Integer.valueOf(bq.g()) });
            } 
          } 
        } 
        formatter.format("%n", new Object[0]);
        b++;
      } 
      return formatter.toString();
    } finally {
      bt1 = null;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bs.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */