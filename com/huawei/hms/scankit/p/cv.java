package com.huawei.hms.scankit.p;

public final class cv {
  private static final int[] a = new int[] { 
      31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 
      70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 
      110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 
      152622, 158308, 161089, 167017 };
  
  private static final cv[] b = f();
  
  private final int c;
  
  private final int[] d;
  
  private final b[] e;
  
  private final int f;
  
  private cv(int paramInt, int[] paramArrayOfint, b... paramVarArgs) {
    this.c = paramInt;
    this.d = paramArrayOfint;
    this.e = paramVarArgs;
    paramInt = 0;
    int j = paramVarArgs[0].a();
    a[] arrayOfA = paramVarArgs[0].d();
    int k = arrayOfA.length;
    int i = 0;
    while (paramInt < k) {
      a a = arrayOfA[paramInt];
      i += a.a() * (a.b() + j);
      paramInt++;
    } 
    this.f = i;
  }
  
  public static cv a(int paramInt) throws e {
    if (paramInt % 4 == 1)
      try {
        return b((paramInt - 17) / 4);
      } catch (IllegalArgumentException illegalArgumentException) {
        throw e.a();
      }  
    throw e.a();
  }
  
  public static cv b(int paramInt) {
    if (paramInt >= 1 && paramInt <= 40)
      return b[paramInt - 1]; 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this();
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  static cv c(int paramInt) {
    byte b1 = 0;
    int i = Integer.MAX_VALUE;
    int j = 0;
    while (true) {
      int[] arrayOfInt = a;
      if (b1 < arrayOfInt.length) {
        int k = arrayOfInt[b1];
        if (k == paramInt)
          return b(b1 + 7); 
        int m = cr.a(paramInt, k);
        k = i;
        if (m < i) {
          j = b1 + 7;
          k = m;
        } 
        b1++;
        i = k;
        continue;
      } 
      return (i <= 3) ? b(j) : null;
    } 
  }
  
  private static cv[] f() {
    b b3 = new b(7, new a[] { new a(1, 19) });
    b b2 = new b(10, new a[] { new a(1, 16) });
    b b4 = new b(13, new a[] { new a(1, 13) });
    b b1 = new b(17, new a[] { new a(1, 9) });
    cv cv1 = new cv(1, new int[0], new b[] { b3, b2, b4, b1 });
    b b5 = new b(10, new a[] { new a(1, 34) });
    b3 = new b(16, new a[] { new a(1, 28) });
    b2 = new b(22, new a[] { new a(1, 22) });
    b4 = new b(28, new a[] { new a(1, 16) });
    cv cv2 = new cv(2, new int[] { 6, 18 }, new b[] { b5, b3, b2, b4 });
    b b6 = new b(15, new a[] { new a(1, 55) });
    b4 = new b(26, new a[] { new a(1, 44) });
    b3 = new b(18, new a[] { new a(2, 17) });
    b5 = new b(22, new a[] { new a(2, 13) });
    cv cv3 = new cv(3, new int[] { 6, 22 }, new b[] { b6, b4, b3, b5 });
    b6 = new b(20, new a[] { new a(1, 80) });
    b4 = new b(18, new a[] { new a(2, 32) });
    b b7 = new b(26, new a[] { new a(2, 24) });
    b5 = new b(16, new a[] { new a(4, 9) });
    cv cv4 = new cv(4, new int[] { 6, 26 }, new b[] { b6, b4, b7, b5 });
    b5 = new b(26, new a[] { new a(1, 108) });
    b b8 = new b(24, new a[] { new a(2, 43) });
    b7 = new b(18, new a[] { new a(2, 15), new a(2, 16) });
    b6 = new b(22, new a[] { new a(2, 11), new a(2, 12) });
    cv cv5 = new cv(5, new int[] { 6, 30 }, new b[] { b5, b8, b7, b6 });
    b b9 = new b(18, new a[] { new a(2, 68) });
    b8 = new b(16, new a[] { new a(4, 27) });
    b6 = new b(24, new a[] { new a(4, 19) });
    b7 = new b(28, new a[] { new a(4, 15) });
    cv cv6 = new cv(6, new int[] { 6, 34 }, new b[] { b9, b8, b6, b7 });
    b7 = new b(20, new a[] { new a(2, 78) });
    b b10 = new b(18, new a[] { new a(4, 31) });
    b9 = new b(18, new a[] { new a(2, 14), new a(4, 15) });
    b8 = new b(26, new a[] { new a(4, 13), new a(1, 14) });
    cv cv7 = new cv(7, new int[] { 6, 22, 38 }, new b[] { b7, b10, b9, b8 });
    b8 = new b(24, new a[] { new a(2, 97) });
    b10 = new b(22, new a[] { new a(2, 38), new a(2, 39) });
    b b11 = new b(22, new a[] { new a(4, 18), new a(2, 19) });
    b9 = new b(26, new a[] { new a(4, 14), new a(2, 15) });
    cv cv8 = new cv(8, new int[] { 6, 24, 42 }, new b[] { b8, b10, b11, b9 });
    b11 = new b(30, new a[] { new a(2, 116) });
    b10 = new b(22, new a[] { new a(3, 36), new a(2, 37) });
    b9 = new b(20, new a[] { new a(4, 16), new a(4, 17) });
    b b12 = new b(24, new a[] { new a(4, 12), new a(4, 13) });
    cv cv9 = new cv(9, new int[] { 6, 26, 46 }, new b[] { b11, b10, b9, b12 });
    b12 = new b(18, new a[] { new a(2, 68), new a(2, 69) });
    b b13 = new b(26, new a[] { new a(4, 43), new a(1, 44) });
    b11 = new b(24, new a[] { new a(6, 19), new a(2, 20) });
    b10 = new b(28, new a[] { new a(6, 15), new a(2, 16) });
    cv cv10 = new cv(10, new int[] { 6, 28, 50 }, new b[] { b12, b13, b11, b10 });
    b13 = new b(20, new a[] { new a(4, 81) });
    b11 = new b(30, new a[] { new a(1, 50), new a(4, 51) });
    b12 = new b(28, new a[] { new a(4, 22), new a(4, 23) });
    b b14 = new b(24, new a[] { new a(3, 12), new a(8, 13) });
    cv cv11 = new cv(11, new int[] { 6, 30, 54 }, new b[] { b13, b11, b12, b14 });
    b14 = new b(24, new a[] { new a(2, 92), new a(2, 93) });
    b13 = new b(22, new a[] { new a(6, 36), new a(2, 37) });
    b b15 = new b(26, new a[] { new a(4, 20), new a(6, 21) });
    b12 = new b(28, new a[] { new a(7, 14), new a(4, 15) });
    cv cv12 = new cv(12, new int[] { 6, 32, 58 }, new b[] { b14, b13, b15, b12 });
    b14 = new b(26, new a[] { new a(4, 107) });
    b b16 = new b(22, new a[] { new a(8, 37), new a(1, 38) });
    b13 = new b(24, new a[] { new a(8, 20), new a(4, 21) });
    b15 = new b(22, new a[] { new a(12, 11), new a(4, 12) });
    cv cv13 = new cv(13, new int[] { 6, 34, 62 }, new b[] { b14, b16, b13, b15 });
    b16 = new b(30, new a[] { new a(3, 115), new a(1, 116) });
    b14 = new b(24, new a[] { new a(4, 40), new a(5, 41) });
    b b17 = new b(20, new a[] { new a(11, 16), new a(5, 17) });
    b15 = new b(24, new a[] { new a(11, 12), new a(5, 13) });
    cv cv14 = new cv(14, new int[] { 6, 26, 46, 66 }, new b[] { b16, b14, b17, b15 });
    b b18 = new b(22, new a[] { new a(5, 87), new a(1, 88) });
    b15 = new b(24, new a[] { new a(5, 41), new a(5, 42) });
    b17 = new b(30, new a[] { new a(5, 24), new a(7, 25) });
    b16 = new b(24, new a[] { new a(11, 12), new a(7, 13) });
    cv cv15 = new cv(15, new int[] { 6, 26, 48, 70 }, new b[] { b18, b15, b17, b16 });
    b16 = new b(24, new a[] { new a(5, 98), new a(1, 99) });
    b18 = new b(28, new a[] { new a(7, 45), new a(3, 46) });
    b17 = new b(24, new a[] { new a(15, 19), new a(2, 20) });
    b b19 = new b(30, new a[] { new a(3, 15), new a(13, 16) });
    cv cv16 = new cv(16, new int[] { 6, 26, 50, 74 }, new b[] { b16, b18, b17, b19 });
    b18 = new b(28, new a[] { new a(1, 107), new a(5, 108) });
    b b20 = new b(28, new a[] { new a(10, 46), new a(1, 47) });
    b19 = new b(28, new a[] { new a(1, 22), new a(15, 23) });
    b17 = new b(28, new a[] { new a(2, 14), new a(17, 15) });
    cv cv17 = new cv(17, new int[] { 6, 30, 54, 78 }, new b[] { b18, b20, b19, b17 });
    b20 = new b(30, new a[] { new a(5, 120), new a(1, 121) });
    b19 = new b(26, new a[] { new a(9, 43), new a(4, 44) });
    b b21 = new b(28, new a[] { new a(17, 22), new a(1, 23) });
    b18 = new b(28, new a[] { new a(2, 14), new a(19, 15) });
    cv cv18 = new cv(18, new int[] { 6, 30, 56, 82 }, new b[] { b20, b19, b21, b18 });
    b21 = new b(28, new a[] { new a(3, 113), new a(4, 114) });
    b19 = new b(26, new a[] { new a(3, 44), new a(11, 45) });
    b b22 = new b(26, new a[] { new a(17, 21), new a(4, 22) });
    b20 = new b(26, new a[] { new a(9, 13), new a(16, 14) });
    cv cv19 = new cv(19, new int[] { 6, 30, 58, 86 }, new b[] { b21, b19, b22, b20 });
    b22 = new b(28, new a[] { new a(3, 107), new a(5, 108) });
    b20 = new b(26, new a[] { new a(3, 41), new a(13, 42) });
    b b23 = new b(30, new a[] { new a(15, 24), new a(5, 25) });
    b21 = new b(28, new a[] { new a(15, 15), new a(10, 16) });
    cv cv20 = new cv(20, new int[] { 6, 34, 62, 90 }, new b[] { b22, b20, b23, b21 });
    b23 = new b(28, new a[] { new a(4, 116), new a(4, 117) });
    b22 = new b(26, new a[] { new a(17, 42) });
    b21 = new b(28, new a[] { new a(17, 22), new a(6, 23) });
    b b24 = new b(30, new a[] { new a(19, 16), new a(6, 17) });
    cv cv21 = new cv(21, new int[] { 6, 28, 50, 72, 94 }, new b[] { b23, b22, b21, b24 });
    b23 = new b(28, new a[] { new a(2, 111), new a(7, 112) });
    b b25 = new b(28, new a[] { new a(17, 46) });
    b24 = new b(30, new a[] { new a(7, 24), new a(16, 25) });
    b22 = new b(24, new a[] { new a(34, 13) });
    cv cv22 = new cv(22, new int[] { 6, 26, 50, 74, 98 }, new b[] { b23, b25, b24, b22 });
    b25 = new b(30, new a[] { new a(4, 121), new a(5, 122) });
    b24 = new b(28, new a[] { new a(4, 47), new a(14, 48) });
    b23 = new b(30, new a[] { new a(11, 24), new a(14, 25) });
    b b26 = new b(30, new a[] { new a(16, 15), new a(14, 16) });
    cv cv23 = new cv(23, new int[] { 6, 30, 54, 78, 102 }, new b[] { b25, b24, b23, b26 });
    b24 = new b(30, new a[] { new a(6, 117), new a(4, 118) });
    b25 = new b(28, new a[] { new a(6, 45), new a(14, 46) });
    b b27 = new b(30, new a[] { new a(11, 24), new a(16, 25) });
    b26 = new b(30, new a[] { new a(30, 16), new a(2, 17) });
    cv cv24 = new cv(24, new int[] { 6, 28, 54, 80, 106 }, new b[] { b24, b25, b27, b26 });
    b26 = new b(26, new a[] { new a(8, 106), new a(4, 107) });
    b25 = new b(28, new a[] { new a(8, 47), new a(13, 48) });
    b b28 = new b(30, new a[] { new a(7, 24), new a(22, 25) });
    b27 = new b(30, new a[] { new a(22, 15), new a(13, 16) });
    cv cv25 = new cv(25, new int[] { 6, 32, 58, 84, 110 }, new b[] { b26, b25, b28, b27 });
    b27 = new b(28, new a[] { new a(10, 114), new a(2, 115) });
    b26 = new b(28, new a[] { new a(19, 46), new a(4, 47) });
    b28 = new b(28, new a[] { new a(28, 22), new a(6, 23) });
    b b29 = new b(30, new a[] { new a(33, 16), new a(4, 17) });
    cv cv26 = new cv(26, new int[] { 6, 30, 58, 86, 114 }, new b[] { b27, b26, b28, b29 });
    b29 = new b(30, new a[] { new a(8, 122), new a(4, 123) });
    b28 = new b(28, new a[] { new a(22, 45), new a(3, 46) });
    b27 = new b(30, new a[] { new a(8, 23), new a(26, 24) });
    b b30 = new b(30, new a[] { new a(12, 15), new a(28, 16) });
    cv cv27 = new cv(27, new int[] { 6, 34, 62, 90, 118 }, new b[] { b29, b28, b27, b30 });
    b28 = new b(30, new a[] { new a(3, 117), new a(10, 118) });
    b29 = new b(28, new a[] { new a(3, 45), new a(23, 46) });
    b30 = new b(30, new a[] { new a(4, 24), new a(31, 25) });
    b b31 = new b(30, new a[] { new a(11, 15), new a(31, 16) });
    cv cv28 = new cv(28, new int[] { 6, 26, 50, 74, 98, 122 }, new b[] { b28, b29, b30, b31 });
    b31 = new b(30, new a[] { new a(7, 116), new a(7, 117) });
    b30 = new b(28, new a[] { new a(21, 45), new a(7, 46) });
    b29 = new b(30, new a[] { new a(1, 23), new a(37, 24) });
    b b32 = new b(30, new a[] { new a(19, 15), new a(26, 16) });
    cv cv29 = new cv(29, new int[] { 6, 30, 54, 78, 102, 126 }, new b[] { b31, b30, b29, b32 });
    b30 = new b(30, new a[] { new a(5, 115), new a(10, 116) });
    b31 = new b(28, new a[] { new a(19, 47), new a(10, 48) });
    b32 = new b(30, new a[] { new a(15, 24), new a(25, 25) });
    b b33 = new b(30, new a[] { new a(23, 15), new a(25, 16) });
    cv cv30 = new cv(30, new int[] { 6, 26, 52, 78, 104, 130 }, new b[] { b30, b31, b32, b33 });
    b31 = new b(30, new a[] { new a(13, 115), new a(3, 116) });
    b b34 = new b(28, new a[] { new a(2, 46), new a(29, 47) });
    b33 = new b(30, new a[] { new a(42, 24), new a(1, 25) });
    b32 = new b(30, new a[] { new a(23, 15), new a(28, 16) });
    cv cv31 = new cv(31, new int[] { 6, 30, 56, 82, 108, 134 }, new b[] { b31, b34, b33, b32 });
    b32 = new b(30, new a[] { new a(17, 115) });
    b b35 = new b(28, new a[] { new a(10, 46), new a(23, 47) });
    b33 = new b(30, new a[] { new a(10, 24), new a(35, 25) });
    b34 = new b(30, new a[] { new a(19, 15), new a(35, 16) });
    cv cv32 = new cv(32, new int[] { 6, 34, 60, 86, 112, 138 }, new b[] { b32, b35, b33, b34 });
    b35 = new b(30, new a[] { new a(17, 115), new a(1, 116) });
    b34 = new b(28, new a[] { new a(14, 46), new a(21, 47) });
    b33 = new b(30, new a[] { new a(29, 24), new a(19, 25) });
    b b36 = new b(30, new a[] { new a(11, 15), new a(46, 16) });
    cv cv33 = new cv(33, new int[] { 6, 30, 58, 86, 114, 142 }, new b[] { b35, b34, b33, b36 });
    b34 = new b(30, new a[] { new a(13, 115), new a(6, 116) });
    b36 = new b(28, new a[] { new a(14, 46), new a(23, 47) });
    b b37 = new b(30, new a[] { new a(44, 24), new a(7, 25) });
    b35 = new b(30, new a[] { new a(59, 16), new a(1, 17) });
    cv cv34 = new cv(34, new int[] { 6, 34, 62, 90, 118, 146 }, new b[] { b34, b36, b37, b35 });
    b36 = new b(30, new a[] { new a(12, 121), new a(7, 122) });
    b35 = new b(28, new a[] { new a(12, 47), new a(26, 48) });
    b b38 = new b(30, new a[] { new a(39, 24), new a(14, 25) });
    b37 = new b(30, new a[] { new a(22, 15), new a(41, 16) });
    cv cv35 = new cv(35, new int[] { 6, 30, 54, 78, 102, 126, 150 }, new b[] { b36, b35, b38, b37 });
    b37 = new b(30, new a[] { new a(6, 121), new a(14, 122) });
    b b39 = new b(28, new a[] { new a(6, 47), new a(34, 48) });
    b38 = new b(30, new a[] { new a(46, 24), new a(10, 25) });
    b36 = new b(30, new a[] { new a(2, 15), new a(64, 16) });
    cv cv36 = new cv(36, new int[] { 6, 24, 50, 76, 102, 128, 154 }, new b[] { b37, b39, b38, b36 });
    b39 = new b(30, new a[] { new a(17, 122), new a(4, 123) });
    b38 = new b(28, new a[] { new a(29, 46), new a(14, 47) });
    b b40 = new b(30, new a[] { new a(49, 24), new a(10, 25) });
    b37 = new b(30, new a[] { new a(24, 15), new a(46, 16) });
    cv cv37 = new cv(37, new int[] { 6, 28, 54, 80, 106, 132, 158 }, new b[] { b39, b38, b40, b37 });
    b b41 = new b(30, new a[] { new a(4, 122), new a(18, 123) });
    b40 = new b(28, new a[] { new a(13, 46), new a(32, 47) });
    b38 = new b(30, new a[] { new a(48, 24), new a(14, 25) });
    b39 = new b(30, new a[] { new a(42, 15), new a(32, 16) });
    cv cv38 = new cv(38, new int[] { 6, 32, 58, 84, 110, 136, 162 }, new b[] { b41, b40, b38, b39 });
    b40 = new b(30, new a[] { new a(20, 117), new a(4, 118) });
    b41 = new b(28, new a[] { new a(40, 47), new a(7, 48) });
    b39 = new b(30, new a[] { new a(43, 24), new a(22, 25) });
    b b42 = new b(30, new a[] { new a(10, 15), new a(67, 16) });
    cv cv39 = new cv(39, new int[] { 6, 26, 54, 82, 110, 138, 166 }, new b[] { b40, b41, b39, b42 });
    b39 = new b(30, new a[] { new a(19, 118), new a(6, 119) });
    b41 = new b(28, new a[] { new a(18, 47), new a(31, 48) });
    b42 = new b(30, new a[] { new a(34, 24), new a(34, 25) });
    b40 = new b(30, new a[] { new a(20, 15), new a(61, 16) });
    return new cv[] { 
        cv1, cv2, cv3, cv4, cv5, cv6, cv7, cv8, cv9, cv10, 
        cv11, cv12, cv13, cv14, cv15, cv16, cv17, cv18, cv19, cv20, 
        cv21, cv22, cv23, cv24, cv25, cv26, cv27, cv28, cv29, cv30, 
        cv31, cv32, cv33, cv34, cv35, cv36, cv37, cv38, cv39, new cv(40, new int[] { 6, 30, 58, 86, 114, 142, 170 }, new b[] { b39, b41, b42, b40 }) };
  }
  
  public int a() {
    return this.c;
  }
  
  public b a(cn paramcn) {
    return this.e[paramcn.ordinal()];
  }
  
  public int[] b() {
    return this.d;
  }
  
  public int c() {
    return this.f;
  }
  
  public int d() {
    return this.c * 4 + 17;
  }
  
  aj e() {
    int j = d();
    aj aj = new aj(j);
    aj.a(0, 0, 9, 9);
    int i = j - 8;
    aj.a(i, 0, 8, 9);
    aj.a(0, i, 9, 8);
    int k = this.d.length;
    for (i = 0; i < k; i++) {
      int m = this.d[i];
      for (byte b1 = 0; b1 < k; b1++) {
        if ((i != 0 || (b1 != 0 && b1 != k - 1)) && (i != k - 1 || b1 != 0))
          aj.a(this.d[b1] - 2, m - 2, 5, 5); 
      } 
    } 
    i = j - 17;
    aj.a(6, 9, 1, i);
    aj.a(9, 6, i, 1);
    if (this.c > 6) {
      i = j - 11;
      aj.a(i, 0, 3, 6);
      aj.a(0, i, 6, 3);
    } 
    return aj;
  }
  
  public String toString() {
    return String.valueOf(this.c);
  }
  
  public static final class a {
    private final int a;
    
    private final int b;
    
    a(int param1Int1, int param1Int2) {
      this.a = param1Int1;
      this.b = param1Int2;
    }
    
    public int a() {
      return this.a;
    }
    
    public int b() {
      return this.b;
    }
  }
  
  public static final class b {
    private final int a;
    
    private final cv.a[] b;
    
    b(int param1Int, cv.a... param1VarArgs) {
      this.a = param1Int;
      this.b = param1VarArgs;
    }
    
    public int a() {
      return this.a;
    }
    
    public int b() {
      cv.a[] arrayOfA = this.b;
      int j = arrayOfA.length;
      byte b1 = 0;
      int i = 0;
      while (b1 < j) {
        i += arrayOfA[b1].a();
        b1++;
      } 
      return i;
    }
    
    public int c() {
      return this.a * b();
    }
    
    public cv.a[] d() {
      return this.b;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cv.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */