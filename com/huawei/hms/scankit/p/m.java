package com.huawei.hms.scankit.p;

final class m {
  private final l a;
  
  private final int[] b;
  
  m(l paraml, int[] paramArrayOfint) {
    if (paramArrayOfint.length != 0) {
      this.a = paraml;
      int i = paramArrayOfint.length;
      if (i > 1 && paramArrayOfint[0] == 0) {
        byte b;
        for (b = 1; b < i && paramArrayOfint[b] == 0; b++);
        if (b == i) {
          this.b = new int[] { 0 };
        } else {
          int[] arrayOfInt = new int[i - b];
          this.b = arrayOfInt;
          System.arraycopy(paramArrayOfint, b, arrayOfInt, 0, arrayOfInt.length);
        } 
      } else {
        this.b = paramArrayOfint;
      } 
      return;
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this();
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  int a(int paramInt) {
    int[] arrayOfInt = this.b;
    return arrayOfInt[arrayOfInt.length - 1 - paramInt];
  }
  
  m a(int paramInt1, int paramInt2) {
    if (paramInt1 >= 0) {
      if (paramInt2 == 0)
        return this.a.a(); 
      int i = this.b.length;
      int[] arrayOfInt = new int[paramInt1 + i];
      for (paramInt1 = 0; paramInt1 < i; paramInt1++)
        arrayOfInt[paramInt1] = this.a.c(this.b[paramInt1], paramInt2); 
      return new m(this.a, arrayOfInt);
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this();
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  m a(m paramm) {
    if (this.a.equals(paramm.a)) {
      int[] arrayOfInt1;
      if (c())
        return paramm; 
      if (paramm.c())
        return this; 
      int[] arrayOfInt2 = this.b;
      int[] arrayOfInt3 = paramm.b;
      if (arrayOfInt2.length > arrayOfInt3.length) {
        arrayOfInt1 = arrayOfInt2;
        arrayOfInt2 = arrayOfInt3;
      } else {
        arrayOfInt1 = arrayOfInt3;
      } 
      arrayOfInt3 = new int[arrayOfInt1.length];
      int j = arrayOfInt1.length - arrayOfInt2.length;
      System.arraycopy(arrayOfInt1, 0, arrayOfInt3, 0, j);
      for (int i = j; i < arrayOfInt1.length; i++)
        arrayOfInt3[i] = l.b(arrayOfInt2[i - j], arrayOfInt1[i]); 
      return new m(this.a, arrayOfInt3);
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("GenericGFPolys do not have same GenericGF field");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  int[] a() {
    return this.b;
  }
  
  int b() {
    return this.b.length - 1;
  }
  
  int b(int paramInt) {
    int i = 0;
    if (paramInt == 0)
      return a(0); 
    int j = 1;
    if (paramInt == 1) {
      int[] arrayOfInt1 = this.b;
      j = arrayOfInt1.length;
      paramInt = 0;
      while (i < j) {
        paramInt = l.b(paramInt, arrayOfInt1[i]);
        i++;
      } 
      return paramInt;
    } 
    int[] arrayOfInt = this.b;
    int k = arrayOfInt[0];
    int n = arrayOfInt.length;
    i = j;
    j = k;
    while (i < n) {
      j = l.b(this.a.c(paramInt, j), this.b[i]);
      i++;
    } 
    return j;
  }
  
  m b(m paramm) {
    if (this.a.equals(paramm.a)) {
      if (c() || paramm.c())
        return this.a.a(); 
      int[] arrayOfInt2 = this.b;
      int j = arrayOfInt2.length;
      int[] arrayOfInt3 = paramm.b;
      int i = arrayOfInt3.length;
      int[] arrayOfInt1 = new int[j + i - 1];
      for (byte b = 0; b < j; b++) {
        int k = arrayOfInt2[b];
        for (byte b1 = 0; b1 < i; b1++) {
          int n = b + b1;
          arrayOfInt1[n] = l.b(arrayOfInt1[n], this.a.c(k, arrayOfInt3[b1]));
        } 
      } 
      return new m(this.a, arrayOfInt1);
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("GenericGFPolys do not have same GenericGF field");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  m c(int paramInt) {
    if (paramInt == 0)
      return this.a.a(); 
    if (paramInt == 1)
      return this; 
    int i = this.b.length;
    int[] arrayOfInt = new int[i];
    for (byte b = 0; b < i; b++)
      arrayOfInt[b] = this.a.c(this.b[b], paramInt); 
    return new m(this.a, arrayOfInt);
  }
  
  boolean c() {
    int[] arrayOfInt = this.b;
    boolean bool = false;
    if (arrayOfInt[0] == 0)
      bool = true; 
    return bool;
  }
  
  m[] c(m paramm) {
    if (this.a.equals(paramm.a)) {
      if (!paramm.c()) {
        m m2 = this.a.a();
        int i = paramm.a(paramm.b());
        int j = this.a.c(i);
        m m1;
        for (m1 = this; m1.b() >= paramm.b() && !m1.c(); m1 = m1.a(m3)) {
          i = m1.b() - paramm.b();
          int k = this.a.c(m1.a(m1.b()), j);
          m m3 = paramm.a(i, k);
          m2 = m2.a(this.a.a(i, k));
        } 
        return new m[] { m2, m1 };
      } 
      try {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
        this("Divide by 0");
        throw illegalArgumentException;
      } catch (Exception exception) {
        throw exception;
      } 
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("GenericGFPolys do not have same GenericGF field");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder(b() * 8);
    for (int i = b(); i >= 0; i--) {
      int j = a(i);
      if (j != 0) {
        int k;
        if (j < 0) {
          stringBuilder.append(" - ");
          k = -j;
        } else {
          k = j;
          if (stringBuilder.length() > 0) {
            stringBuilder.append(" + ");
            k = j;
          } 
        } 
        if (i == 0 || k != 1) {
          k = this.a.b(k);
          if (k == 0) {
            stringBuilder.append('1');
          } else if (k == 1) {
            stringBuilder.append('a');
          } else {
            stringBuilder.append("a^");
            stringBuilder.append(k);
          } 
        } 
        if (i != 0)
          if (i == 1) {
            stringBuilder.append('x');
          } else {
            stringBuilder.append("x^");
            stringBuilder.append(i);
          }  
      } 
    } 
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\m.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */