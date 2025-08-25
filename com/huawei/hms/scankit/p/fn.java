package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;

final class fn {
  private final byte[] a;
  
  private int b;
  
  fn(int paramInt) {
    this.a = new byte[paramInt];
    this.b = 0;
  }
  
  private void a(int paramInt, boolean paramBoolean) {
    try {
      if (b.a(this.a, paramInt)) {
        boolean bool;
        byte[] arrayOfByte = this.a;
        if (paramBoolean) {
          bool = true;
        } else {
          bool = false;
        } 
        arrayOfByte[paramInt] = (byte)bool;
        return;
      } 
      ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
      this();
      throw arrayIndexOutOfBoundsException;
    } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
      throw arrayIndexOutOfBoundsException;
    } 
  }
  
  void a(boolean paramBoolean, int paramInt) {
    for (byte b = 0; b < paramInt; b++) {
      int i = this.b;
      this.b = i + 1;
      a(i, paramBoolean);
    } 
  }
  
  byte[] a(int paramInt) {
    int i = this.a.length * paramInt;
    byte[] arrayOfByte = new byte[i];
    for (byte b = 0; b < i; b++)
      arrayOfByte[b] = this.a[b / paramInt]; 
    return arrayOfByte;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */