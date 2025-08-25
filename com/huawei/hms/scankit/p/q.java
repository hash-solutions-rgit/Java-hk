package com.huawei.hms.scankit.p;

public abstract class q {
  private final int a;
  
  private final int b;
  
  protected q(int paramInt1, int paramInt2) {
    this.a = paramInt1;
    this.b = paramInt2;
  }
  
  public q a(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    try {
      UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
      this("This luminance source does not support cropping.");
      throw unsupportedOperationException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public abstract byte[] a();
  
  public abstract byte[] a(int paramInt, byte[] paramArrayOfbyte);
  
  public final int b() {
    return this.a;
  }
  
  public final int c() {
    return this.b;
  }
  
  public final String toString() {
    int i = this.a;
    byte[] arrayOfByte = new byte[i];
    StringBuilder stringBuilder = new StringBuilder(this.b * (i + 1));
    for (i = 0; i < this.b; i++) {
      arrayOfByte = a(i, arrayOfByte);
      for (byte b = 0; b < this.a; b++) {
        byte b1;
        int j = arrayOfByte[b] & 0xFF;
        if (j < 64) {
          b1 = 35;
        } else if (j < 128) {
          b1 = 43;
        } else if (j < 192) {
          b1 = 46;
        } else {
          b1 = 32;
        } 
        stringBuilder.append(b1);
      } 
      stringBuilder.append('\n');
    } 
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\q.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */