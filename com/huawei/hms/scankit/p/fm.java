package com.huawei.hms.scankit.p;

public final class fm {
  private final fn[] a;
  
  private int b;
  
  private final int c;
  
  private final int d;
  
  fm(int paramInt1, int paramInt2) {
    fn[] arrayOfFn = new fn[paramInt1];
    this.a = arrayOfFn;
    int i = arrayOfFn.length;
    for (byte b = 0; b < i; b++)
      this.a[b] = new fn((paramInt2 + 4) * 17 + 1); 
    this.d = paramInt2 * 17;
    this.c = paramInt1;
    this.b = -1;
  }
  
  void a() {
    this.b++;
  }
  
  public byte[][] a(int paramInt1, int paramInt2) {
    int i = this.c;
    int j = this.d;
    byte b = 0;
    byte[][] arrayOfByte = new byte[i * paramInt2][j * paramInt1];
    i = this.c * paramInt2;
    while (b < i) {
      arrayOfByte[i - b - 1] = this.a[b / paramInt2].a(paramInt1);
      b++;
    } 
    return arrayOfByte;
  }
  
  fn b() {
    try {
      int i = this.b;
      if (i >= 0) {
        fn[] arrayOfFn = this.a;
        if (i < arrayOfFn.length)
          return arrayOfFn[i]; 
      } 
      ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
      this();
      throw arrayIndexOutOfBoundsException;
    } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
      throw arrayIndexOutOfBoundsException;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fm.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */