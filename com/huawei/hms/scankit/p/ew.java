package com.huawei.hms.scankit.p;

public class ew {
  static final ew[] a;
  
  private static ew[] d;
  
  public final int b;
  
  public final int c;
  
  private final boolean e;
  
  private final int f;
  
  private final int g;
  
  private final int h;
  
  private final int i;
  
  private final int j;
  
  static {
    ew[] arrayOfEw = new ew[30];
    arrayOfEw[0] = new ew(false, 3, 5, 8, 8, 1);
    arrayOfEw[1] = new ew(false, 5, 7, 10, 10, 1);
    arrayOfEw[2] = new ew(true, 5, 7, 16, 6, 1);
    arrayOfEw[3] = new ew(false, 8, 10, 12, 12, 1);
    arrayOfEw[4] = new ew(true, 10, 11, 14, 6, 2);
    arrayOfEw[5] = new ew(false, 12, 12, 14, 14, 1);
    arrayOfEw[6] = new ew(true, 16, 14, 24, 10, 1);
    arrayOfEw[7] = new ew(false, 18, 14, 16, 16, 1);
    arrayOfEw[8] = new ew(false, 22, 18, 18, 18, 1);
    arrayOfEw[9] = new ew(true, 22, 18, 16, 10, 2);
    arrayOfEw[10] = new ew(false, 30, 20, 20, 20, 1);
    arrayOfEw[11] = new ew(true, 32, 24, 16, 14, 2);
    arrayOfEw[12] = new ew(false, 36, 24, 22, 22, 1);
    arrayOfEw[13] = new ew(false, 44, 28, 24, 24, 1);
    arrayOfEw[14] = new ew(true, 49, 28, 22, 14, 2);
    arrayOfEw[15] = new ew(false, 62, 36, 14, 14, 4);
    arrayOfEw[16] = new ew(false, 86, 42, 16, 16, 4);
    arrayOfEw[17] = new ew(false, 114, 48, 18, 18, 4);
    arrayOfEw[18] = new ew(false, 144, 56, 20, 20, 4);
    arrayOfEw[19] = new ew(false, 174, 68, 22, 22, 4);
    arrayOfEw[20] = new ew(false, 204, 84, 24, 24, 4, 102, 42);
    arrayOfEw[21] = new ew(false, 280, 112, 14, 14, 16, 140, 56);
    arrayOfEw[22] = new ew(false, 368, 144, 16, 16, 16, 92, 36);
    arrayOfEw[23] = new ew(false, 456, 192, 18, 18, 16, 114, 48);
    arrayOfEw[24] = new ew(false, 576, 224, 20, 20, 16, 144, 56);
    arrayOfEw[25] = new ew(false, 696, 272, 22, 22, 16, 174, 68);
    arrayOfEw[26] = new ew(false, 816, 336, 24, 24, 16, 136, 56);
    arrayOfEw[27] = new ew(false, 1050, 408, 18, 18, 36, 175, 68);
    arrayOfEw[28] = new ew(false, 1304, 496, 20, 20, 36, 163, 62);
    arrayOfEw[29] = new ep();
    a = arrayOfEw;
    d = arrayOfEw;
  }
  
  public ew(boolean paramBoolean, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
    this(paramBoolean, paramInt1, paramInt2, paramInt3, paramInt4, paramInt5, paramInt1, paramInt2);
  }
  
  ew(boolean paramBoolean, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7) {
    this.e = paramBoolean;
    this.f = paramInt1;
    this.g = paramInt2;
    this.b = paramInt3;
    this.c = paramInt4;
    this.h = paramInt5;
    this.i = paramInt6;
    this.j = paramInt7;
  }
  
  public static ew a(int paramInt, ex paramex, ea paramea1, ea paramea2, boolean paramBoolean) {
    for (ew ew1 : d) {
      if ((paramex != ex.b || !ew1.e) && (paramex != ex.c || ew1.e) && (paramea1 == null || (ew1.d() >= paramea1.a() && ew1.e() >= paramea1.b())) && (paramea2 == null || (ew1.d() <= paramea2.a() && ew1.e() <= paramea2.b())) && paramInt <= ew1.f)
        return ew1; 
    } 
    if (!paramBoolean)
      return null; 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      StringBuilder stringBuilder = new StringBuilder();
      this();
      stringBuilder.append("Can't find a symbol arrangement that matches the message. Data codewords: ");
      stringBuilder.append(paramInt);
      this(stringBuilder.toString());
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  private int h() {
    int i = this.h;
    byte b = 1;
    if (i != 1) {
      byte b1 = 2;
      b = b1;
      if (i != 2) {
        b = b1;
        if (i != 4) {
          if (i != 16) {
            if (i == 36)
              return 6; 
            try {
              IllegalStateException illegalStateException = new IllegalStateException();
              this("Cannot handle this number of data regions");
              throw illegalStateException;
            } catch (Exception exception) {
              throw exception;
            } 
          } 
          return 4;
        } 
      } 
    } 
    return b;
  }
  
  private int i() {
    int i = this.h;
    if (i != 1 && i != 2) {
      if (i != 4) {
        if (i != 16) {
          if (i == 36)
            return 6; 
          try {
            IllegalStateException illegalStateException = new IllegalStateException();
            this("Cannot handle this number of data regions");
            throw illegalStateException;
          } catch (Exception exception) {
            throw exception;
          } 
        } 
        return 4;
      } 
      return 2;
    } 
    return 1;
  }
  
  public int a() {
    return this.f / this.i;
  }
  
  public int a(int paramInt) {
    return this.i;
  }
  
  public final int b() {
    return h() * this.b;
  }
  
  public final int b(int paramInt) {
    return this.j;
  }
  
  public final int c() {
    return i() * this.c;
  }
  
  public final int d() {
    return b() + h() * 2;
  }
  
  public final int e() {
    return c() + i() * 2;
  }
  
  public final int f() {
    return this.f;
  }
  
  public final int g() {
    return this.g;
  }
  
  public final String toString() {
    String str;
    StringBuilder stringBuilder = new StringBuilder();
    if (this.e) {
      str = "Rectangular Symbol:";
    } else {
      str = "Square Symbol:";
    } 
    stringBuilder.append(str);
    stringBuilder.append(" data region ");
    stringBuilder.append(this.b);
    stringBuilder.append('x');
    stringBuilder.append(this.c);
    stringBuilder.append(", symbol size ");
    stringBuilder.append(d());
    stringBuilder.append('x');
    stringBuilder.append(e());
    stringBuilder.append(", symbol data size ");
    stringBuilder.append(b());
    stringBuilder.append('x');
    stringBuilder.append(c());
    stringBuilder.append(", codewords ");
    stringBuilder.append(this.f);
    stringBuilder.append('+');
    stringBuilder.append(this.g);
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ew.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */