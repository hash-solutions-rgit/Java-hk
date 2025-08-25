package com.huawei.hms.scankit.p;

final class by {
  private final bx a;
  
  private final int[] b;
  
  by(bx parambx, int[] paramArrayOfint) {
    if (paramArrayOfint.length != 0) {
      this.a = parambx;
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
    throw new IllegalArgumentException();
  }
  
  int a() {
    return this.b.length - 1;
  }
  
  int a(int paramInt) {
    int[] arrayOfInt = this.b;
    return arrayOfInt[arrayOfInt.length - 1 - paramInt];
  }
  
  by a(int paramInt1, int paramInt2) {
    if (paramInt1 >= 0) {
      if (paramInt2 == 0)
        return this.a.a(); 
      int i = this.b.length;
      int[] arrayOfInt = new int[paramInt1 + i];
      for (paramInt1 = 0; paramInt1 < i; paramInt1++)
        arrayOfInt[paramInt1] = this.a.d(this.b[paramInt1], paramInt2); 
      return new by(this.a, arrayOfInt);
    } 
    throw new IllegalArgumentException();
  }
  
  by a(by paramby) {
    if (this.a.equals(paramby.a)) {
      int[] arrayOfInt3;
      if (b())
        return paramby; 
      if (paramby.b())
        return this; 
      int[] arrayOfInt2 = this.b;
      int[] arrayOfInt1 = paramby.b;
      if (arrayOfInt2.length > arrayOfInt1.length) {
        arrayOfInt3 = arrayOfInt1;
      } else {
        arrayOfInt3 = arrayOfInt2;
        arrayOfInt2 = arrayOfInt1;
      } 
      arrayOfInt1 = new int[arrayOfInt2.length];
      int j = arrayOfInt2.length - arrayOfInt3.length;
      System.arraycopy(arrayOfInt2, 0, arrayOfInt1, 0, j);
      for (int i = j; i < arrayOfInt2.length; i++)
        arrayOfInt1[i] = this.a.b(arrayOfInt3[i - j], arrayOfInt2[i]); 
      return new by(this.a, arrayOfInt1);
    } 
    throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
  }
  
  int b(int paramInt) {
    int j = 0;
    if (paramInt == 0)
      return a(0); 
    int i = 1;
    if (paramInt == 1) {
      int[] arrayOfInt1 = this.b;
      int m = arrayOfInt1.length;
      i = 0;
      for (paramInt = j; paramInt < m; paramInt++) {
        j = arrayOfInt1[paramInt];
        i = this.a.b(i, j);
      } 
      return i;
    } 
    int[] arrayOfInt = this.b;
    j = arrayOfInt[0];
    int k = arrayOfInt.length;
    while (i < k) {
      bx bx1 = this.a;
      j = bx1.b(bx1.d(paramInt, j), this.b[i]);
      i++;
    } 
    return j;
  }
  
  by b(by paramby) {
    if (this.a.equals(paramby.a))
      return paramby.b() ? this : a(paramby.c()); 
    throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
  }
  
  boolean b() {
    int[] arrayOfInt = this.b;
    boolean bool = false;
    if (arrayOfInt[0] == 0)
      bool = true; 
    return bool;
  }
  
  by c() {
    int i = this.b.length;
    int[] arrayOfInt = new int[i];
    for (byte b = 0; b < i; b++)
      arrayOfInt[b] = this.a.c(0, this.b[b]); 
    return new by(this.a, arrayOfInt);
  }
  
  by c(int paramInt) {
    if (paramInt == 0)
      return this.a.a(); 
    if (paramInt == 1)
      return this; 
    int i = this.b.length;
    int[] arrayOfInt = new int[i];
    for (byte b = 0; b < i; b++)
      arrayOfInt[b] = this.a.d(this.b[b], paramInt); 
    return new by(this.a, arrayOfInt);
  }
  
  by c(by paramby) {
    if (this.a.equals(paramby.a)) {
      if (b() || paramby.b())
        return this.a.a(); 
      int[] arrayOfInt2 = this.b;
      int j = arrayOfInt2.length;
      int[] arrayOfInt1 = paramby.b;
      int i = arrayOfInt1.length;
      int[] arrayOfInt3 = new int[j + i - 1];
      for (byte b = 0; b < j; b++) {
        int k = arrayOfInt2[b];
        for (byte b1 = 0; b1 < i; b1++) {
          int m = b + b1;
          bx bx1 = this.a;
          arrayOfInt3[m] = bx1.b(arrayOfInt3[m], bx1.d(k, arrayOfInt1[b1]));
        } 
      } 
      return new by(this.a, arrayOfInt3);
    } 
    throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder(a() * 8);
    for (int i = a(); i >= 0; i--) {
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
        if (i == 0 || k != 1)
          stringBuilder.append(k); 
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


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\by.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */