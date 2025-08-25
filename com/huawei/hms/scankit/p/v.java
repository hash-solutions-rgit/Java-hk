package com.huawei.hms.scankit.p;

public final class v extends q {
  private final byte[] a;
  
  private final int b;
  
  private final int c;
  
  private final int d;
  
  private final int e;
  
  public v(int paramInt1, int paramInt2, int[] paramArrayOfint) {
    super(paramInt1, paramInt2);
    this.b = paramInt1;
    this.c = paramInt2;
    int i = 0;
    this.d = 0;
    this.e = 0;
    int j = paramInt1 * paramInt2;
    this.a = new byte[j];
    for (paramInt1 = i; paramInt1 < j; paramInt1++) {
      i = paramArrayOfint[paramInt1];
      paramInt2 = i;
      if ((0xFF000000 & i) == 0)
        paramInt2 = -1; 
      this.a[paramInt1] = (byte)((paramInt2 >> 16 & 0xFF) * 306 + (paramInt2 >> 8 & 0xFF) * 601 + (paramInt2 & 0xFF) * 117 + 512 >> 10);
    } 
  }
  
  private v(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6) {
    super(paramInt5, paramInt6);
    if (paramInt5 + paramInt3 <= paramInt1 && paramInt6 + paramInt4 <= paramInt2) {
      this.a = paramArrayOfbyte;
      this.b = paramInt1;
      this.c = paramInt2;
      this.d = paramInt3;
      this.e = paramInt4;
      return;
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("Crop rectangle does not fit within image data.");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public q a(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    return new v(this.a, this.b, this.c, this.d + paramInt1, this.e + paramInt2, paramInt3, paramInt4);
  }
  
  public byte[] a() {
    int k = b();
    int m = c();
    int i1 = this.b;
    if (k == i1 && m == this.c)
      return this.a; 
    int n = k * m;
    byte[] arrayOfByte = new byte[n];
    int j = this.e * i1 + this.d;
    byte b = 0;
    int i = j;
    if (k == i1) {
      System.arraycopy(this.a, j, arrayOfByte, 0, n);
      return arrayOfByte;
    } 
    while (b < m) {
      System.arraycopy(this.a, i, arrayOfByte, b * k, k);
      i += this.b;
      b++;
    } 
    return arrayOfByte;
  }
  
  public byte[] a(int paramInt, byte[] paramArrayOfbyte) {
    int m;
    if (paramInt >= 0 && paramInt < c()) {
      m = b();
      if (paramArrayOfbyte != null) {
        byte[] arrayOfByte1 = paramArrayOfbyte;
        if (paramArrayOfbyte.length < m) {
          arrayOfByte1 = new byte[m];
          int i5 = this.e;
          int i4 = this.b;
          int i3 = this.d;
          System.arraycopy(this.a, (paramInt + i5) * i4 + i3, arrayOfByte1, 0, m);
          return arrayOfByte1;
        } 
        int i2 = this.e;
        int i1 = this.b;
        int n = this.d;
        System.arraycopy(this.a, (paramInt + i2) * i1 + n, arrayOfByte1, 0, m);
        return arrayOfByte1;
      } 
    } else {
      try {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
        StringBuilder stringBuilder = new StringBuilder();
        this();
        stringBuilder.append("Requested row is outside the image: ");
        stringBuilder.append(paramInt);
        this(stringBuilder.toString());
        throw illegalArgumentException;
      } catch (Exception exception) {
        throw exception;
      } 
    } 
    byte[] arrayOfByte = new byte[m];
    int k = this.e;
    int j = this.b;
    int i = this.d;
    System.arraycopy(this.a, (paramInt + k) * j + i, arrayOfByte, 0, m);
    return arrayOfByte;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\v.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */