package com.huawei.hms.scankit.p;

final class fy {
  static int a(fv paramfv) {
    return a(paramfv, true) + a(paramfv, false);
  }
  
  private static int a(fv paramfv, boolean paramBoolean) {
    int j;
    int k;
    if (paramBoolean) {
      j = paramfv.a();
    } else {
      j = paramfv.b();
    } 
    if (paramBoolean) {
      k = paramfv.b();
    } else {
      k = paramfv.a();
    } 
    byte[][] arrayOfByte = paramfv.c();
    byte b = 0;
    int i;
    for (i = 0; b < j; i = m) {
      int m = -1;
      byte b1 = 0;
      int n;
      for (n = 0; b1 < k; n = i1) {
        int i1;
        if (paramBoolean) {
          i1 = arrayOfByte[b][b1];
        } else {
          i1 = arrayOfByte[b1][b];
        } 
        if (i1 == m) {
          i1 = n + 1;
          n = m;
        } else {
          m = i;
          if (n >= 5)
            m = i + n - 5 + 3; 
          i = 1;
          n = i1;
          i1 = i;
          i = m;
        } 
        b1++;
        m = n;
      } 
      m = i;
      if (n >= 5)
        m = i + n - 5 + 3; 
      b++;
    } 
    return i;
  }
  
  static boolean a(int paramInt1, int paramInt2, int paramInt3) {
    boolean bool = true;
    int i = paramInt2;
    int j = paramInt3;
    int k = paramInt3;
    switch (paramInt1) {
      default:
        try {
          IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
          StringBuilder stringBuilder = new StringBuilder();
          this();
          stringBuilder.append("Invalid mask pattern: ");
          stringBuilder.append(paramInt1);
          this(stringBuilder.toString());
          throw illegalArgumentException;
        } catch (Exception exception) {
          throw exception;
        } 
      case 7:
        paramInt1 = paramInt3 * paramInt2 % 3 + (paramInt3 + paramInt2 & 0x1);
        paramInt1 &= 0x1;
        break;
      case 6:
        paramInt1 = paramInt3 * paramInt2;
        paramInt1 = (paramInt1 & 0x1) + paramInt1 % 3;
        paramInt1 &= 0x1;
        break;
      case 5:
        paramInt1 = paramInt3 * paramInt2;
        paramInt1 = (paramInt1 & 0x1) + paramInt1 % 3;
        break;
      case 4:
        j = paramInt3 / 2;
        i = paramInt2 / 3;
      case 3:
        paramInt1 = (paramInt3 + paramInt2) % 3;
        break;
      case 2:
        paramInt1 = paramInt2 % 3;
        break;
      case 0:
        k = j + i;
      case 1:
        paramInt1 = k & 0x1;
        break;
    } 
    if (paramInt1 != 0)
      bool = false; 
    return bool;
  }
  
  private static boolean a(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
    paramInt1 = Math.max(paramInt1, 0);
    paramInt2 = Math.min(paramInt2, paramArrayOfbyte.length);
    while (paramInt1 < paramInt2) {
      if (paramArrayOfbyte[paramInt1] == 1)
        return false; 
      paramInt1++;
    } 
    return true;
  }
  
  private static boolean a(byte[][] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3) {
    paramInt2 = Math.max(paramInt2, 0);
    paramInt3 = Math.min(paramInt3, paramArrayOfbyte.length);
    while (paramInt2 < paramInt3) {
      if (paramInt2 < paramArrayOfbyte.length && paramInt1 < (paramArrayOfbyte[0]).length && paramArrayOfbyte[paramInt2][paramInt1] == 1)
        return false; 
      paramInt2++;
    } 
    return true;
  }
  
  static int b(fv paramfv) {
    byte[][] arrayOfByte = paramfv.c();
    int k = paramfv.b();
    int j = paramfv.a();
    byte b = 0;
    int i = 0;
    while (b < j - 1) {
      byte[] arrayOfByte1 = arrayOfByte[b];
      int m = 0;
      while (m < k - 1) {
        byte b1 = arrayOfByte1[m];
        int i1 = m + 1;
        int n = i;
        if (b1 == arrayOfByte1[i1]) {
          int i2 = b + 1;
          n = i;
          if (b1 == arrayOfByte[i2][m]) {
            n = i;
            if (b1 == arrayOfByte[i2][i1])
              n = i + 1; 
          } 
        } 
        m = i1;
        i = n;
      } 
      b++;
    } 
    return i * 3;
  }
  
  static int c(fv paramfv) {
    byte[][] arrayOfByte = paramfv.c();
    int i = paramfv.b();
    int j = paramfv.a();
    byte b2 = 0;
    byte b1 = 0;
    while (b2 < j) {
      byte b = 0;
      while (true)
        b++; 
      continue;
      b2++;
    } 
    return b1 * 40;
  }
  
  static int d(fv paramfv) {
    byte[][] arrayOfByte = paramfv.c();
    int m = paramfv.b();
    int k = paramfv.a();
    int i = 0;
    int j = 0;
    while (i < k) {
      byte[] arrayOfByte1 = arrayOfByte[i];
      byte b = 0;
      while (b < m) {
        int n = j;
        if (arrayOfByte1[b] == 1)
          n = j + 1; 
        b++;
        j = n;
      } 
      i++;
    } 
    i = paramfv.a() * paramfv.b();
    return Math.abs(j * 2 - i) * 10 / i * 10;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */