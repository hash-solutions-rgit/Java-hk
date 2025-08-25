package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;

final class ci {
  private final int a;
  
  private final byte[] b;
  
  private ci(int paramInt, byte[] paramArrayOfbyte) {
    this.a = paramInt;
    this.b = paramArrayOfbyte;
  }
  
  static ci[] a(byte[] paramArrayOfbyte, cv paramcv, cn paramcn) {
    if (paramArrayOfbyte.length == paramcv.c()) {
      cv.b b = paramcv.a(paramcn);
      cv.a[] arrayOfA = b.d();
      int j = arrayOfA.length;
      int i = 0;
      int k = 0;
      while (i < j) {
        k += arrayOfA[i].a();
        i++;
      } 
      ci[] arrayOfCi = new ci[k];
      int m = arrayOfA.length;
      i = 0;
      byte b1 = 0;
      while (i < m) {
        cv.a a = arrayOfA[i];
        j = 0;
        while (j < a.a()) {
          int i3 = a.b();
          arrayOfCi[b1] = new ci(i3, new byte[b.a() + i3]);
          j++;
          b1++;
        } 
        i++;
      } 
      j = (arrayOfCi[0]).b.length;
      for (i = k - 1; i >= 0 && (arrayOfCi[i]).b.length != j; i--);
      int i1 = i + 1;
      int n = j - b.a();
      j = 0;
      i = 0;
      while (j < n) {
        m = 0;
        while (m < b1) {
          (arrayOfCi[m]).b[j] = paramArrayOfbyte[i];
          m++;
          i++;
        } 
        j++;
      } 
      m = i1;
      for (j = i; m < b1; j++) {
        (arrayOfCi[m]).b[n] = paramArrayOfbyte[j];
        m++;
      } 
      int i2 = (arrayOfCi[0]).b.length;
      for (i = n; i < i2; i++) {
        m = 0;
        while (m < b1) {
          if (m < i1) {
            n = i;
          } else {
            n = i + 1;
          } 
          if (m >= 0 && m < k)
            try {
              if (b.a((arrayOfCi[m]).b, n) && b.a(paramArrayOfbyte, j)) {
                (arrayOfCi[m]).b[n] = paramArrayOfbyte[j];
                m++;
                j++;
                continue;
              } 
              ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException1 = new ArrayIndexOutOfBoundsException();
              this();
              throw arrayIndexOutOfBoundsException1;
            } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException1) {
              throw arrayIndexOutOfBoundsException1;
            }  
          ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
          this();
          throw arrayIndexOutOfBoundsException;
        } 
      } 
      return arrayOfCi;
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this();
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  int a() {
    return this.a;
  }
  
  byte[] b() {
    return this.b;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ci.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */