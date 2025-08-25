package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;

public final class u extends q {
  private final byte[] a;
  
  private final int b;
  
  private final int c;
  
  private final int d;
  
  private final int e;
  
  public u(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, boolean paramBoolean) {
    super(paramInt5, paramInt6);
    if (paramInt3 + paramInt5 <= paramInt1 && paramInt4 + paramInt6 <= paramInt2) {
      this.a = paramArrayOfbyte;
      this.b = paramInt1;
      this.c = paramInt2;
      this.d = paramInt3;
      this.e = paramInt4;
      if (paramBoolean)
        a(paramInt5, paramInt6); 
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
  
  private void a(int paramInt1, int paramInt2) {
    byte[] arrayOfByte = this.a;
    int i = this.e * this.b + this.d;
    byte b = 0;
    while (b < paramInt2) {
      int m = paramInt1 / 2;
      int j = i + paramInt1 - 1;
      int k = i;
      while (k < m + i) {
        if (b.a(arrayOfByte, k) && b.a(arrayOfByte, j)) {
          byte b1 = arrayOfByte[k];
          arrayOfByte[k] = arrayOfByte[j];
          arrayOfByte[j] = b1;
        } 
        k++;
        j--;
      } 
      b++;
      i += this.b;
    } 
  }
  
  public q a(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    return new u(this.a, this.b, this.c, this.d + paramInt1, this.e + paramInt2, paramInt3, paramInt4, false);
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
    int i;
    if (paramInt >= 0 && paramInt < c()) {
      i = b();
      if (paramArrayOfbyte != null) {
        byte[] arrayOfByte1 = paramArrayOfbyte;
        if (paramArrayOfbyte.length < i) {
          arrayOfByte1 = new byte[i];
          int i3 = this.e;
          int i4 = this.b;
          int i5 = this.d;
          System.arraycopy(this.a, (paramInt + i3) * i4 + i5, arrayOfByte1, 0, i);
          return arrayOfByte1;
        } 
        int n = this.e;
        int i1 = this.b;
        int i2 = this.d;
        System.arraycopy(this.a, (paramInt + n) * i1 + i2, arrayOfByte1, 0, i);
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
    byte[] arrayOfByte = new byte[i];
    int j = this.e;
    int k = this.b;
    int m = this.d;
    System.arraycopy(this.a, (paramInt + j) * k + m, arrayOfByte, 0, i);
    return arrayOfByte;
  }
  
  public int[] d() {
    int j = b() / 2;
    int k = c() / 2;
    int[] arrayOfInt = new int[j * k];
    byte[] arrayOfByte = this.a;
    int i = this.e * this.b + this.d;
    for (byte b = 0; b < k; b++) {
      for (byte b1 = 0; b1 < j; b1++)
        arrayOfInt[b * j + b1] = (arrayOfByte[b1 * 2 + i] & 0xFF) * 65793 | 0xFF000000; 
      i += this.b * 2;
    } 
    return arrayOfInt;
  }
  
  public int e() {
    return b() / 2;
  }
  
  public int f() {
    return c() / 2;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\\\u.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */