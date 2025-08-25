package com.huawei.hms.scankit.p;

final class an {
  private final aj a;
  
  private final aj b;
  
  private final at c;
  
  an(aj paramaj) throws e {
    int i = paramaj.d();
    if (i >= 8 && i <= 144 && (i & 0x1) == 0) {
      this.c = a(paramaj);
      paramaj = b(paramaj);
      this.a = paramaj;
      this.b = new aj(paramaj.c(), paramaj.d());
      return;
    } 
    throw e.a();
  }
  
  private int a(int paramInt1, int paramInt2) {
    int k = paramInt1 - 1;
    if (a(k, 0, paramInt1, paramInt2)) {
      i = 1;
    } else {
      i = 0;
    } 
    int j = i << 1;
    int i = j;
    if (a(k, 1, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(k, 2, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(0, paramInt2 - 2, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    k = paramInt2 - 1;
    i = j;
    if (a(0, k, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(1, k, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(2, k, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(3, k, paramInt1, paramInt2))
      i = j | 0x1; 
    return i;
  }
  
  private static at a(aj paramaj) throws e {
    return at.a(paramaj.d(), paramaj.c());
  }
  
  private boolean a(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    int i = paramInt1;
    int j = paramInt2;
    if (paramInt1 < 0) {
      i = paramInt1 + paramInt3;
      j = paramInt2 + 4 - (paramInt3 + 4 & 0x7);
    } 
    paramInt2 = i;
    paramInt1 = j;
    if (j < 0) {
      paramInt1 = j + paramInt4;
      paramInt2 = i + 4 - (paramInt4 + 4 & 0x7);
    } 
    this.b.b(paramInt1, paramInt2);
    return this.a.a(paramInt1, paramInt2);
  }
  
  private int b(int paramInt1, int paramInt2) {
    if (a(paramInt1 - 3, 0, paramInt1, paramInt2)) {
      i = 1;
    } else {
      i = 0;
    } 
    int j = i << 1;
    int i = j;
    if (a(paramInt1 - 2, 0, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(paramInt1 - 1, 0, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(0, paramInt2 - 4, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(0, paramInt2 - 3, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(0, paramInt2 - 2, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    int k = paramInt2 - 1;
    i = j;
    if (a(0, k, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(1, k, paramInt1, paramInt2))
      i = j | 0x1; 
    return i;
  }
  
  private int b(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    int n = paramInt1 - 2;
    int m = paramInt2 - 2;
    if (a(n, m, paramInt3, paramInt4)) {
      i = 1;
    } else {
      i = 0;
    } 
    int j = i << 1;
    int k = paramInt2 - 1;
    int i = j;
    if (a(n, k, paramInt3, paramInt4))
      i = j | 0x1; 
    j = i << 1;
    n = paramInt1 - 1;
    i = j;
    if (a(n, m, paramInt3, paramInt4))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(n, k, paramInt3, paramInt4))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(n, paramInt2, paramInt3, paramInt4))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(paramInt1, m, paramInt3, paramInt4))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(paramInt1, k, paramInt3, paramInt4))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(paramInt1, paramInt2, paramInt3, paramInt4))
      i = j | 0x1; 
    return i;
  }
  
  private aj b(aj paramaj) {
    int j = this.c.b();
    int i = this.c.c();
    if (paramaj.d() == j) {
      int m = this.c.d();
      int k = this.c.e();
      int n = j / m;
      int i1 = i / k;
      aj aj1 = new aj(i1 * k, n * m);
      for (i = 0; i < n; i++) {
        for (j = 0; j < i1; j++) {
          for (byte b = 0; b < m; b++) {
            for (byte b1 = 0; b1 < k; b1++) {
              if (paramaj.a((k + 2) * j + 1 + b1, (m + 2) * i + 1 + b))
                aj1.b(j * k + b1, i * m + b); 
            } 
          } 
        } 
      } 
      return aj1;
    } 
    throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
  }
  
  private int c(int paramInt1, int paramInt2) {
    int m = paramInt1 - 1;
    if (a(m, 0, paramInt1, paramInt2)) {
      i = 1;
    } else {
      i = 0;
    } 
    int j = i << 1;
    int k = paramInt2 - 1;
    int i = j;
    if (a(m, k, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    int n = paramInt2 - 3;
    i = j;
    if (a(0, n, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    m = paramInt2 - 2;
    i = j;
    if (a(0, m, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(0, k, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(1, n, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(1, m, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(1, k, paramInt1, paramInt2))
      i = j | 0x1; 
    return i;
  }
  
  private int d(int paramInt1, int paramInt2) {
    if (a(paramInt1 - 3, 0, paramInt1, paramInt2)) {
      i = 1;
    } else {
      i = 0;
    } 
    int j = i << 1;
    int i = j;
    if (a(paramInt1 - 2, 0, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(paramInt1 - 1, 0, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(0, paramInt2 - 2, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    int k = paramInt2 - 1;
    i = j;
    if (a(0, k, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(1, k, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(2, k, paramInt1, paramInt2))
      i = j | 0x1; 
    j = i << 1;
    i = j;
    if (a(3, k, paramInt1, paramInt2))
      i = j | 0x1; 
    return i;
  }
  
  at a() {
    return this.c;
  }
  
  byte[] b() throws e {
    Object object1;
    Object object2;
    Object object3;
    Object object4;
    Object object5;
    byte[] arrayOfByte = new byte[this.c.f()];
    int i3 = this.a.d();
    int i4 = this.a.c();
    int m = 0;
    byte b = 4;
    boolean bool = false;
    int k = 0;
    int i = k;
    int j = i;
    int n = j;
    int i1 = j;
    int i2 = i;
    while (true) {
      int i7;
      if (object1 == i3 && m == 0 && object5 == null) {
        arrayOfByte[k] = (byte)a(i3, i4);
        i6 = object1 - 2;
        i = m + 2;
        j = k + 1;
        boolean bool1 = true;
        Object object11 = object4;
        Object object12 = object3;
        Object object13 = object2;
        continue;
      } 
      i = i3 - 2;
      if (object1 == i && m == 0 && (i4 & 0x3) != 0 && object4 == null) {
        arrayOfByte[k] = (byte)b(i3, i4);
        i6 = object1 - 2;
        i = m + 2;
        j = k + 1;
        boolean bool1 = true;
        object7 = object5;
        Object object11 = object3;
        Object object12 = object2;
        continue;
      } 
      if (object1 == i3 + 4 && m == 2 && (i4 & 0x7) == 0 && object3 == null) {
        arrayOfByte[k] = (byte)c(i3, i4);
        i6 = object1 - 2;
        i = m + 2;
        j = k + 1;
        boolean bool1 = true;
        object7 = object5;
        Object object11 = object4;
        Object object12 = object2;
        continue;
      } 
      j = m;
      int i8 = k;
      Object object6 = object1;
      if (object1 == i) {
        j = m;
        i8 = k;
        object6 = object1;
        if (m == 0) {
          j = m;
          i8 = k;
          object6 = object1;
          if ((i4 & 0x7) == 4) {
            j = m;
            i8 = k;
            object6 = object1;
            if (object2 == null) {
              arrayOfByte[k] = (byte)d(i3, i4);
              i6 = object1 - 2;
              i = m + 2;
              j = k + 1;
              boolean bool1 = true;
              object7 = object5;
              Object object11 = object4;
              Object object12 = object3;
              continue;
            } 
          } 
        } 
      } 
      while (true) {
        Object object = object7;
        if (i6 < i3) {
          object = object7;
          if (j >= 0) {
            object = object7;
            if (!this.b.a(j, i6)) {
              arrayOfByte[object7] = (byte)b(i6, j, i3, i4);
              i5 = object7 + 1;
            } 
          } 
        } 
        i7 = i6 - 2;
        k = j + 2;
        if (i7 >= 0) {
          j = k;
          int i9 = i5;
          i6 = i7;
          if (k >= i4)
            break; 
          continue;
        } 
        break;
      } 
      int i6 = i7 + 1;
      j = k + 3;
      k = i5;
      int i5 = j;
      while (true) {
        j = k;
        if (i6 >= 0) {
          j = k;
          if (i5 < i4) {
            j = k;
            if (!this.b.a(i5, i6)) {
              arrayOfByte[k] = (byte)b(i6, i5, i3, i4);
              j = k + 1;
            } 
          } 
        } 
        m = i6 + 2;
        i7 = i5 - 2;
        if (m < i3) {
          i5 = i7;
          k = j;
          i6 = m;
          if (i7 < 0)
            break; 
          continue;
        } 
        break;
      } 
      i6 = m + 3;
      i5 = i7 + 1;
      Object object10 = object2;
      Object object9 = object3;
      Object object8 = object4;
      Object object7 = object5;
      continue;
      m = i;
      object5 = SYNTHETIC_LOCAL_VARIABLE_11;
      k = j;
      object4 = SYNTHETIC_LOCAL_VARIABLE_12;
      object3 = SYNTHETIC_LOCAL_VARIABLE_13;
      object2 = SYNTHETIC_LOCAL_VARIABLE_14;
      object1 = SYNTHETIC_LOCAL_VARIABLE_3;
      if (SYNTHETIC_LOCAL_VARIABLE_3 >= i3) {
        m = i;
        object5 = SYNTHETIC_LOCAL_VARIABLE_11;
        k = j;
        object4 = SYNTHETIC_LOCAL_VARIABLE_12;
        object3 = SYNTHETIC_LOCAL_VARIABLE_13;
        object2 = SYNTHETIC_LOCAL_VARIABLE_14;
        object1 = SYNTHETIC_LOCAL_VARIABLE_3;
        if (i >= i4) {
          if (j == this.c.f())
            return arrayOfByte; 
          throw e.a();
        } 
      } 
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\an.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */