package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;

final class fz {
  private static final int[][] a;
  
  private static final int[][] b;
  
  private static final int[][] c;
  
  private static final int[][] d;
  
  static {
    int[] arrayOfInt5 = { 1, 1, 1, 1, 1, 1, 1 };
    int[] arrayOfInt3 = { 1, 0, 0, 0, 0, 0, 1 };
    int[] arrayOfInt2 = { 1, 0, 1, 1, 1, 0, 1 };
    int[] arrayOfInt1 = { 1, 0, 1, 1, 1, 0, 1 };
    int[] arrayOfInt6 = { 1, 0, 0, 0, 0, 0, 1 };
    int[] arrayOfInt4 = { 1, 1, 1, 1, 1, 1, 1 };
    a = new int[][] { arrayOfInt5, arrayOfInt3, arrayOfInt2, { 1, 0, 1, 1, 1, 0, 1 }, arrayOfInt1, arrayOfInt6, arrayOfInt4 };
    arrayOfInt2 = new int[] { 1, 1, 1, 1, 1 };
    arrayOfInt3 = new int[] { 1, 0, 0, 0, 1 };
    arrayOfInt1 = new int[] { 1, 0, 1, 0, 1 };
    arrayOfInt4 = new int[] { 1, 1, 1, 1, 1 };
    b = new int[][] { arrayOfInt2, arrayOfInt3, arrayOfInt1, { 1, 0, 0, 0, 1 }, arrayOfInt4 };
    int[] arrayOfInt9 = { 6, 22, -1, -1, -1, -1, -1 };
    int[] arrayOfInt11 = { 6, 22, 38, -1, -1, -1, -1 };
    int[] arrayOfInt17 = { 6, 24, 42, -1, -1, -1, -1 };
    arrayOfInt4 = new int[] { 6, 28, 50, -1, -1, -1, -1 };
    arrayOfInt2 = new int[] { 6, 30, 54, -1, -1, -1, -1 };
    int[] arrayOfInt12 = { 6, 32, 58, -1, -1, -1, -1 };
    int[] arrayOfInt14 = { 6, 26, 46, 66, -1, -1, -1 };
    arrayOfInt6 = new int[] { 6, 30, 56, 82, -1, -1, -1 };
    arrayOfInt1 = new int[] { 6, 30, 58, 86, -1, -1, -1 };
    int[] arrayOfInt7 = { 6, 26, 50, 74, 98, -1, -1 };
    int[] arrayOfInt15 = { 6, 28, 54, 80, 106, -1, -1 };
    arrayOfInt3 = new int[] { 6, 30, 58, 86, 114, -1, -1 };
    int[] arrayOfInt8 = { 6, 26, 50, 74, 98, 122, -1 };
    int[] arrayOfInt13 = { 6, 34, 60, 86, 112, 138, -1 };
    int[] arrayOfInt16 = { 6, 30, 58, 86, 114, 142, -1 };
    int[] arrayOfInt10 = { 6, 34, 62, 90, 118, 146, -1 };
    arrayOfInt5 = new int[] { 6, 24, 50, 76, 102, 128, 154 };
    c = new int[][] { 
        { -1, -1, -1, -1, -1, -1, -1 }, { 6, 18, -1, -1, -1, -1, -1 }, arrayOfInt9, { 6, 26, -1, -1, -1, -1, -1 }, { 6, 30, -1, -1, -1, -1, -1 }, { 6, 34, -1, -1, -1, -1, -1 }, arrayOfInt11, arrayOfInt17, { 6, 26, 46, -1, -1, -1, -1 }, arrayOfInt4, 
        arrayOfInt2, arrayOfInt12, { 6, 34, 62, -1, -1, -1, -1 }, arrayOfInt14, { 6, 26, 48, 70, -1, -1, -1 }, { 6, 26, 50, 74, -1, -1, -1 }, { 6, 30, 54, 78, -1, -1, -1 }, arrayOfInt6, arrayOfInt1, { 6, 34, 62, 90, -1, -1, -1 }, 
        { 6, 28, 50, 72, 94, -1, -1 }, arrayOfInt7, { 6, 30, 54, 78, 102, -1, -1 }, arrayOfInt15, { 6, 32, 58, 84, 110, -1, -1 }, arrayOfInt3, { 6, 34, 62, 90, 118, -1, -1 }, arrayOfInt8, { 6, 30, 54, 78, 102, 126, -1 }, { 6, 26, 52, 78, 104, 130, -1 }, 
        { 6, 30, 56, 82, 108, 134, -1 }, arrayOfInt13, arrayOfInt16, arrayOfInt10, { 6, 30, 54, 78, 102, 126, 150 }, arrayOfInt5, { 6, 28, 54, 80, 106, 132, 158 }, { 6, 32, 58, 84, 110, 136, 162 }, { 6, 26, 54, 82, 110, 138, 166 }, { 6, 30, 58, 86, 114, 142, 170 } };
    arrayOfInt1 = new int[] { 8, 1 };
    d = new int[][] { 
        { 8, 0 }, arrayOfInt1, { 8, 2 }, { 8, 3 }, { 8, 4 }, { 8, 5 }, { 8, 7 }, { 8, 8 }, { 7, 8 }, { 5, 8 }, 
        { 4, 8 }, { 3, 8 }, { 2, 8 }, { 1, 8 }, { 0, 8 } };
  }
  
  static int a(int paramInt) {
    return 32 - Integer.numberOfLeadingZeros(paramInt);
  }
  
  static int a(int paramInt1, int paramInt2) {
    if (paramInt2 != 0) {
      int i = a(paramInt2);
      for (paramInt1 <<= i - 1; a(paramInt1) >= i; paramInt1 ^= paramInt2 << a(paramInt1) - i);
      return paramInt1;
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("0 polynomial");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  private static void a(int paramInt1, int paramInt2, fv paramfv) throws WriterException {
    byte b = 0;
    while (b < 8) {
      int i = paramInt1 + b;
      if (b(paramfv.a(i, paramInt2))) {
        paramfv.a(i, paramInt2, 0);
        b++;
        continue;
      } 
      throw new WriterException();
    } 
  }
  
  static void a(ai paramai, int paramInt, fv paramfv) throws WriterException {
    int j = paramfv.b() - 1;
    int i = paramfv.a() - 1;
    byte b = -1;
    int k;
    for (k = 0; j > 0; k = i1) {
      int m = j;
      int n = i;
      int i1 = k;
      if (j == 6) {
        m = j - 1;
        i1 = k;
        n = i;
      } 
      while (n >= 0 && n < paramfv.a()) {
        j = 0;
        i = i1;
        while (j < 2) {
          i1 = m - j;
          if (b(paramfv.a(i1, n))) {
            byte b1;
            if (i < paramai.a()) {
              b1 = paramai.a(i);
              i++;
            } else {
              b1 = 0;
            } 
            int i2 = b1;
            if (paramInt != -1) {
              i2 = b1;
              if (fy.a(paramInt, i1, n))
                i2 = b1 ^ 0x1; 
            } 
            paramfv.a(i1, n, i2);
          } 
          j++;
        } 
        n += b;
        i1 = i;
      } 
      b = -b;
      i = n + b;
      j = m - 2;
    } 
    if (k == paramai.a())
      return; 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Not all bits consumed: ");
    stringBuilder.append(k);
    stringBuilder.append('/');
    stringBuilder.append(paramai.a());
    throw new WriterException(stringBuilder.toString());
  }
  
  static void a(ai paramai, cn paramcn, cv paramcv, int paramInt, fv paramfv) throws WriterException {
    a(paramfv);
    a(paramcv, paramfv);
    a(paramcn, paramInt, paramfv);
    b(paramcv, paramfv);
    a(paramai, paramInt, paramfv);
  }
  
  static void a(cn paramcn, int paramInt, ai paramai) throws WriterException {
    if (ga.b(paramInt)) {
      paramInt = paramcn.a() << 3 | paramInt;
      paramai.b(paramInt, 5);
      paramai.b(a(paramInt, 1335), 10);
      ai ai1 = new ai();
      ai1.b(21522, 15);
      paramai.b(ai1);
      if (paramai.a() == 15)
        return; 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("should not happen but we got: ");
      stringBuilder.append(paramai.a());
      throw new WriterException(stringBuilder.toString());
    } 
    throw new WriterException("Invalid mask pattern");
  }
  
  static void a(cn paramcn, int paramInt, fv paramfv) throws WriterException {
    ai ai = new ai();
    a(paramcn, paramInt, ai);
    for (paramInt = 0; paramInt < ai.a(); paramInt++) {
      boolean bool = ai.a(ai.a() - 1 - paramInt);
      int[] arrayOfInt = d[paramInt];
      paramfv.a(arrayOfInt[0], arrayOfInt[1], bool);
      if (paramInt < 8) {
        paramfv.a(paramfv.b() - paramInt - 1, 8, bool);
      } else {
        paramfv.a(8, paramfv.a() - 7 + paramInt - 8, bool);
      } 
    } 
  }
  
  static void a(cv paramcv, ai paramai) throws WriterException {
    paramai.b(paramcv.a(), 6);
    paramai.b(a(paramcv.a(), 7973), 12);
    if (paramai.a() == 18)
      return; 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("should not happen but we got: ");
    stringBuilder.append(paramai.a());
    throw new WriterException(stringBuilder.toString());
  }
  
  static void a(cv paramcv, fv paramfv) throws WriterException {
    d(paramfv);
    c(paramfv);
    c(paramcv, paramfv);
    b(paramfv);
  }
  
  static void a(fv paramfv) {
    paramfv.a((byte)-1);
  }
  
  private static void b(int paramInt1, int paramInt2, fv paramfv) throws WriterException {
    byte b = 0;
    while (b < 7) {
      int i = paramInt2 + b;
      if (b(paramfv.a(paramInt1, i))) {
        paramfv.a(paramInt1, i, 0);
        b++;
        continue;
      } 
      throw new WriterException();
    } 
  }
  
  static void b(cv paramcv, fv paramfv) throws WriterException {
    if (paramcv.a() < 7)
      return; 
    ai ai = new ai();
    a(paramcv, ai);
    byte b2 = 17;
    for (byte b1 = 0; b1 < 6; b1++) {
      for (byte b = 0; b < 3; b++) {
        boolean bool = ai.a(b2);
        b2--;
        paramfv.a(b1, paramfv.a() - 11 + b, bool);
        paramfv.a(paramfv.a() - 11 + b, b1, bool);
      } 
    } 
  }
  
  private static void b(fv paramfv) {
    for (int i = 8; i < paramfv.b() - 8; i = j) {
      int j = i + 1;
      int k = j % 2;
      if (b(paramfv.a(i, 6)))
        paramfv.a(i, 6, k); 
      if (b(paramfv.a(6, i)))
        paramfv.a(6, i, k); 
    } 
  }
  
  private static boolean b(int paramInt) {
    boolean bool;
    if (paramInt == -1) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private static void c(int paramInt1, int paramInt2, fv paramfv) {
    for (byte b = 0; b < 5; b++) {
      int[] arrayOfInt = b[b];
      for (byte b1 = 0; b1 < 5; b1++)
        paramfv.a(paramInt1 + b1, paramInt2 + b, arrayOfInt[b1]); 
    } 
  }
  
  private static void c(cv paramcv, fv paramfv) {
    if (paramcv.a() < 2)
      return; 
    int i = paramcv.a() - 1;
    int[][] arrayOfInt = c;
    if (i < arrayOfInt.length)
      for (int j : arrayOfInt[i]) {
        if (j >= 0) {
          int k = null.length;
          for (byte b = 0; b < k; b++) {
            int m = null[b];
            if (m >= 0 && b(paramfv.a(m, j)))
              c(m - 2, j - 2, paramfv); 
          } 
        } 
      }  
  }
  
  private static void c(fv paramfv) throws WriterException {
    if (paramfv.a(8, paramfv.a() - 8) != 0) {
      paramfv.a(8, paramfv.a() - 8, 1);
      return;
    } 
    throw new WriterException();
  }
  
  private static void d(int paramInt1, int paramInt2, fv paramfv) {
    for (byte b = 0; b < 7; b++) {
      int[] arrayOfInt = a[b];
      for (byte b1 = 0; b1 < 7; b1++)
        paramfv.a(paramInt1 + b1, paramInt2 + b, arrayOfInt[b1]); 
    } 
  }
  
  private static void d(fv paramfv) throws WriterException {
    int i = (a[0]).length;
    d(0, 0, paramfv);
    d(paramfv.b() - i, 0, paramfv);
    d(0, paramfv.b() - i, paramfv);
    a(0, 7, paramfv);
    a(paramfv.b() - 8, 7, paramfv);
    a(0, paramfv.b() - 8, paramfv);
    b(7, 0, paramfv);
    b(paramfv.a() - 7 - 1, 0, paramfv);
    b(7, paramfv.a() - 7, paramfv);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fz.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */