package com.huawei.hms.scankit.p;

final class bu extends bt {
  private final boolean a;
  
  bu(bp parambp, boolean paramBoolean) {
    super(parambp);
    this.a = paramBoolean;
  }
  
  private void a(bq[] paramArrayOfbq, bn parambn) throws e {
    for (byte b = 0; b < paramArrayOfbq.length; b++) {
      bq bq1 = paramArrayOfbq[b];
      if (paramArrayOfbq[b] != null) {
        int j = bq1.g() % 30;
        int i = bq1.h();
        if (i > parambn.c()) {
          paramArrayOfbq[b] = null;
        } else {
          int k = i;
          if (!this.a)
            k = i + 2; 
          k %= 3;
          if (k != 0) {
            if (k != 1) {
              if (k == 2) {
                if (j + 1 != parambn.a())
                  paramArrayOfbq[b] = null; 
              } else {
                throw e.a();
              } 
            } else if (j / 3 != parambn.b() || j % 3 != parambn.e()) {
              paramArrayOfbq[b] = null;
            } 
          } else if (j * 3 + 1 != parambn.d()) {
            paramArrayOfbq[b] = null;
          } 
        } 
      } 
    } 
  }
  
  private void b(bn parambn) {
    aa aa1;
    aa aa2;
    bp bp = a();
    if (this.a) {
      aa1 = bp.e();
    } else {
      aa1 = bp.f();
    } 
    if (this.a) {
      aa2 = bp.g();
    } else {
      aa2 = aa2.h();
    } 
    int k = b((int)aa1.b());
    int n = b((int)aa2.b());
    bq[] arrayOfBq = b();
    int m = -1;
    int j = 0;
    int i = 1;
    while (true) {
      if (k < n) {
        if (arrayOfBq[k] != null) {
          bq bq = arrayOfBq[k];
          bq.b();
          int i1 = bq.h() - m;
          if (i1 == 0) {
            j++;
          } else {
            if (i1 == 1) {
              i = Math.max(i, j);
              j = bq.h();
            } else {
              if (bq.h() >= parambn.c()) {
                arrayOfBq[k] = null;
              } else {
                j = bq.h();
                i1 = 1;
                m = j;
                j = i1;
              } 
              k++;
            } 
            i1 = 1;
            m = j;
            j = i1;
          } 
        } 
      } else {
        break;
      } 
      k++;
    } 
  }
  
  private void f() {
    for (bq bq : b()) {
      if (bq != null)
        bq.b(); 
    } 
  }
  
  void a(bn parambn) throws e {
    aa aa1;
    aa aa2;
    bq[] arrayOfBq = b();
    f();
    a(arrayOfBq, parambn);
    bp bp = a();
    if (this.a) {
      aa1 = bp.e();
    } else {
      aa1 = bp.f();
    } 
    if (this.a) {
      aa2 = bp.g();
    } else {
      aa2 = aa2.h();
    } 
    int j = b((int)aa1.b());
    int n = b((int)aa2.b());
    int m = -1;
    int k = 0;
    int i = 1;
    while (true) {
      int i1;
      if (j < n) {
        if (arrayOfBq[j] == null) {
          i1 = k;
        } else {
          bq bq = arrayOfBq[j];
          i1 = bq.h() - m;
          if (i1 == 0) {
            i1 = k + 1;
          } else {
            if (i1 == 1) {
              i = Math.max(i, k);
              i1 = bq.h();
            } else {
              if (i1 < 0 || bq.h() >= parambn.c() || i1 > j) {
                arrayOfBq[j] = null;
                i1 = k;
              } else {
                int i2 = i1;
                if (i > 2)
                  i2 = i1 * (i - 2); 
                if (i2 >= j) {
                  i1 = 1;
                } else {
                  i1 = 0;
                } 
                for (byte b = 1; b <= i2 && i1 == 0; b++) {
                  if (arrayOfBq[j - b] != null) {
                    i1 = 1;
                  } else {
                    i1 = 0;
                  } 
                } 
                if (i1 != 0) {
                  arrayOfBq[j] = null;
                  i1 = k;
                } else {
                  i1 = bq.h();
                  k = 1;
                  m = i1;
                  i1 = k;
                } 
              } 
              j++;
              k = i1;
            } 
            k = 1;
            m = i1;
            i1 = k;
          } 
        } 
      } else {
        break;
      } 
      j++;
      k = i1;
    } 
  }
  
  int[] c() throws e {
    bn bn = d();
    if (bn == null)
      return null; 
    b(bn);
    int i = bn.c();
    int[] arrayOfInt = new int[i];
    for (bq bq : b()) {
      if (bq != null) {
        int j = bq.h();
        if (j < i)
          arrayOfInt[j] = arrayOfInt[j] + 1; 
      } 
    } 
    return arrayOfInt;
  }
  
  bn d() throws e {
    bq[] arrayOfBq = b();
    bo bo2 = new bo();
    bo bo1 = new bo();
    bo bo3 = new bo();
    bo bo4 = new bo();
    int i = arrayOfBq.length;
    for (byte b = 0; b < i; b++) {
      bq bq = arrayOfBq[b];
      if (bq != null) {
        bq.b();
        int m = bq.g() % 30;
        int k = bq.h();
        int j = k;
        if (!this.a)
          j = k + 2; 
        j %= 3;
        if (j != 0) {
          if (j != 1) {
            if (j == 2) {
              bo2.a(m + 1);
            } else {
              throw e.a();
            } 
          } else {
            bo4.a(m / 3);
            bo3.a(m % 3);
          } 
        } else {
          bo1.a(m * 3 + 1);
        } 
      } 
    } 
    if ((bo2.a()).length == 0 || (bo1.a()).length == 0 || (bo3.a()).length == 0 || (bo4.a()).length == 0 || bo2.a()[0] < 1 || bo1.a()[0] + bo3.a()[0] < 3 || bo1.a()[0] + bo3.a()[0] > 90)
      return null; 
    bn bn = new bn(bo2.a()[0], bo1.a()[0], bo3.a()[0], bo4.a()[0]);
    a(arrayOfBq, bn);
    return bn;
  }
  
  boolean e() {
    return this.a;
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("IsLeft: ");
    stringBuilder.append(this.a);
    stringBuilder.append('\n');
    stringBuilder.append(super.toString());
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bu.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */