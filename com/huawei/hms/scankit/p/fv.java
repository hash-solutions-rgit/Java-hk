package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;
import java.util.Arrays;

public final class fv {
  private final byte[][] a;
  
  private final int b;
  
  private final int c;
  
  public fv(int paramInt1, int paramInt2) {
    this.a = new byte[paramInt2][paramInt1];
    this.b = paramInt1;
    this.c = paramInt2;
  }
  
  public byte a(int paramInt1, int paramInt2) {
    try {
      if (b.a(this.a, paramInt2) && b.a(this.a[paramInt2], paramInt1))
        return this.a[paramInt2][paramInt1]; 
      ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
      this();
      throw arrayIndexOutOfBoundsException;
    } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
      throw arrayIndexOutOfBoundsException;
    } 
  }
  
  public int a() {
    return this.c;
  }
  
  public void a(byte paramByte) {
    byte[][] arrayOfByte = this.a;
    int i = arrayOfByte.length;
    for (byte b = 0; b < i; b++)
      Arrays.fill(arrayOfByte[b], paramByte); 
  }
  
  public void a(int paramInt1, int paramInt2, int paramInt3) {
    try {
      if (b.a(this.a, paramInt2) && b.a(this.a[paramInt2], paramInt1)) {
        this.a[paramInt2][paramInt1] = (byte)paramInt3;
        return;
      } 
      ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
      this();
      throw arrayIndexOutOfBoundsException;
    } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
      throw arrayIndexOutOfBoundsException;
    } 
  }
  
  public void a(int paramInt1, int paramInt2, boolean paramBoolean) {
    try {
      if (b.a(this.a, paramInt2) && b.a(this.a[paramInt2], paramInt1)) {
        byte[] arrayOfByte = this.a[paramInt2];
        if (paramBoolean) {
          paramInt2 = 1;
        } else {
          paramInt2 = 0;
        } 
        arrayOfByte[paramInt1] = (byte)paramInt2;
        return;
      } 
      ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
      this();
      throw arrayIndexOutOfBoundsException;
    } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
      throw arrayIndexOutOfBoundsException;
    } 
  }
  
  public int b() {
    return this.b;
  }
  
  public byte[][] c() {
    return this.a;
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder(this.b * 2 * this.c + 2);
    for (byte b = 0; b < this.c; b++) {
      byte[] arrayOfByte = this.a[b];
      for (byte b1 = 0; b1 < this.b; b1++) {
        byte b2 = arrayOfByte[b1];
        if (b2 != 0) {
          if (b2 != 1) {
            stringBuilder.append("  ");
          } else {
            stringBuilder.append(" 1");
          } 
        } else {
          stringBuilder.append(" 0");
        } 
      } 
      stringBuilder.append('\n');
    } 
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fv.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */