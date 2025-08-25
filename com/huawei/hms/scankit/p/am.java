package com.huawei.hms.scankit.p;

public final class am extends al {
  private static int a = 3;
  
  private static int b = 0;
  
  private static int c = 0;
  
  private static int d = 0;
  
  private static int e = 24;
  
  private aj f;
  
  static {
    int i = 1 << 3;
    b = i;
    c = i - 1;
    d = i * 5;
  }
  
  public am(q paramq) {
    super(paramq);
    a(cz.h);
  }
  
  private static int a(int paramInt1, int paramInt2, int paramInt3) {
    if (paramInt1 >= paramInt2) {
      paramInt2 = paramInt1;
      if (paramInt1 > paramInt3)
        paramInt2 = paramInt3; 
    } 
    return paramInt2;
  }
  
  private static aj a(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int[][] paramArrayOfint) {
    int[] arrayOfInt2 = new int[paramInt1 * paramInt2];
    for (byte b = 0; b < paramInt2; b++) {
      int i = a(b, 2, paramInt2 - 3);
      byte b1 = 0;
      while (true) {
        if (b1 < paramInt1) {
          int k = a(b1, 2, paramInt1 - 3);
          int j = i + 2;
          int[] arrayOfInt = paramArrayOfint[j];
          int n = k + 2;
          int m = arrayOfInt[n];
          if (i == 2 && k == 2) {
            boolean bool = false;
          } else {
            int i1;
            if (i == 2) {
              j = paramArrayOfint[j][k - 3];
              k = 0;
              i1 = 0;
            } else {
              if (k == 2) {
                i1 = paramArrayOfint[i - 3][n];
              } else {
                i1 = i - 3;
                arrayOfInt = paramArrayOfint[i1];
                int i2 = k - 3;
                k = arrayOfInt[i2];
                i1 = paramArrayOfint[i1][n];
                j = paramArrayOfint[j][i2];
                arrayOfInt2[b * paramInt1 + b1] = (m + k - i1 - j) / 25;
                b1++;
              } 
              j = 0;
              k = 0;
            } 
            arrayOfInt2[b * paramInt1 + b1] = (m + k - i1 - j) / 25;
            b1++;
          } 
        } else {
          break;
        } 
        boolean bool1 = false;
        boolean bool2 = false;
      } 
    } 
    int[] arrayOfInt1 = a(paramArrayOfbyte, arrayOfInt2, paramInt1, paramInt2, paramInt3, paramInt4);
    return new aj(paramInt3, paramInt4, (paramInt3 + 31) / 32, arrayOfInt1);
  }
  
  private void a(boolean paramBoolean) {
    if (paramBoolean) {
      a = 2;
      int i = 1 << 2;
      b = i;
      c = i - 1;
      d = i * 5;
    } 
  }
  
  private static int[] a(byte[] paramArrayOfbyte, int[] paramArrayOfint, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    int j = (paramInt3 + 31) / 32;
    int i = j * paramInt4;
    int[] arrayOfInt = new int[i];
    for (paramInt2 = 0; paramInt2 < i; paramInt2++)
      arrayOfInt[paramInt2] = 0; 
    int k = b;
    for (paramInt2 = 0; paramInt2 < paramInt4; paramInt2++) {
      int m = paramInt2 / k;
      for (byte b = 0; b < paramInt3; b++) {
        int n = b / k;
        if ((paramArrayOfbyte[paramInt2 * paramInt3 + b] & 0xFF) <= paramArrayOfint[m * paramInt1 + n]) {
          n = paramInt2 * j + b / 32;
          if (n < i)
            arrayOfInt[n] = arrayOfInt[n] | 1 << (b & 0x1F); 
        } 
      } 
    } 
    return arrayOfInt;
  }
  
  private static int[][] a(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    int i = b;
    int j = paramInt4 - i;
    int k = paramInt3 - i;
    paramInt4 = 2;
    boolean bool = true;
    int[][] arrayOfInt1 = new int[paramInt2][paramInt1];
    int[][] arrayOfInt2 = new int[paramInt2][paramInt1];
    for (byte b = 0; b < paramInt2; b++) {
      i = b << a;
      int m = i;
      if (i > j)
        m = j; 
      byte b1 = 0;
      int n = 0;
      while (b1 < paramInt1) {
        i = b1 << a;
        paramInt4 = i;
        if (i > k)
          paramInt4 = k; 
        paramInt4 = m * paramInt3 + paramInt4;
        i = 0;
        int i1 = 0;
        int i2 = i1;
        int i3 = 255;
        while (i < b) {
          int i4 = 0;
          while (i4 < b) {
            int i7 = paramArrayOfbyte[paramInt4 + i4] & 0xFF;
            int i8 = i1 + i7;
            i1 = i3;
            if (i7 < i3)
              i1 = i7; 
            i3 = i2;
            if (i7 > i2)
              i3 = i7; 
            i4++;
            i2 = i3;
            i3 = i1;
            i1 = i8;
          } 
          int i5 = paramInt4;
          int i6 = i;
          i4 = i1;
          if (i2 - i3 > e) {
            i4 = i;
            i = paramInt4;
            while (true) {
              paramInt4 = i4 + 1;
              i += paramInt3;
              i5 = i;
              i6 = paramInt4;
              i4 = i1;
              if (paramInt4 < b) {
                for (i4 = 0; i4 < b; i4++)
                  i1 += paramArrayOfbyte[i + i4] & 0xFF; 
                i4 = paramInt4;
                continue;
              } 
              break;
            } 
          } 
          i = i6 + 1;
          paramInt4 = i5 + paramInt3;
          bool = true;
          i1 = i4;
        } 
        paramInt4 = i1 >> a * 2;
        if (i2 - i3 <= e) {
          i = i3 / 2;
          paramInt4 = i;
          if (b > 0) {
            paramInt4 = i;
            if (b1 > 0) {
              i1 = b - 1;
              i2 = arrayOfInt2[i1][b1];
              int[] arrayOfInt = arrayOfInt2[b];
              paramInt4 = b1 - 1;
              i1 = (i2 + arrayOfInt[paramInt4] * 2 + arrayOfInt2[i1][paramInt4]) / 4;
              paramInt4 = i;
              if (i3 < i1)
                paramInt4 = i1; 
            } 
          } 
        } 
        n += paramInt4;
        arrayOfInt2[b][b1] = paramInt4;
        if (b == 0 && b1 == 0) {
          arrayOfInt1[b][b1] = paramInt4;
        } else if (b == 0) {
          arrayOfInt1[b][b1] = n;
        } else {
          arrayOfInt1[b][b1] = arrayOfInt1[b - 1][b1] + n;
        } 
        b1++;
        paramInt4 = 2;
      } 
    } 
    return arrayOfInt1;
  }
  
  public ag a(q paramq) {
    return new am(paramq);
  }
  
  public aj b() throws e {
    aj aj1 = this.f;
    if (aj1 != null)
      return aj1; 
    q q = a();
    int j = q.b();
    int k = q.c();
    int i = d;
    if (j >= i && k >= i) {
      byte[] arrayOfByte = q.a();
      int n = a;
      int m = j >> n;
      int i1 = c;
      i = m;
      if ((j & i1) != 0)
        i = m + 1; 
      n = k >> n;
      m = n;
      if ((i1 & k) != 0)
        m = n + 1; 
      this.f = a(arrayOfByte, i, m, j, k, a(arrayOfByte, i, m, j, k));
    } else {
      this.f = super.b();
    } 
    return this.f;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\am.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */