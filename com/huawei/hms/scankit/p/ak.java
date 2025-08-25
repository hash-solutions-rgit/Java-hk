package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;

public final class ak {
  private final byte[] a;
  
  private int b;
  
  private int c;
  
  public ak(byte[] paramArrayOfbyte) {
    this.a = paramArrayOfbyte;
  }
  
  public int a() {
    return this.c;
  }
  
  public int a(int paramInt) {
    if (paramInt >= 1 && paramInt <= 32 && paramInt <= c()) {
      int k = this.c;
      int i = 0;
      int j = paramInt;
      if (k > 0) {
        i = 8 - k;
        if (paramInt < i) {
          j = paramInt;
        } else {
          j = i;
        } 
        i -= j;
        if (b.a(this.a, this.b)) {
          i = (255 >> 8 - j << i & this.a[this.b]) >> i;
        } else {
          i = 0;
        } 
        paramInt -= j;
        j = this.c + j;
        this.c = j;
        if (j == 8) {
          this.c = 0;
          this.b++;
        } 
        j = paramInt;
      } 
      k = i;
      if (j > 0) {
        for (paramInt = i; j >= 8; paramInt = i) {
          i = paramInt;
          if (b.a(this.a, this.b))
            i = paramInt << 8 | this.a[this.b] & 0xFF; 
          this.b++;
          j -= 8;
        } 
        k = paramInt;
        if (j > 0) {
          i = 8 - j;
          k = paramInt;
          if (b.a(this.a, this.b))
            k = (255 >> i << i & this.a[this.b]) >> i | paramInt << j; 
          this.c += j;
        } 
      } 
      return k;
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this(String.valueOf(paramInt));
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public int b() {
    return this.b;
  }
  
  public int c() {
    return (this.a.length - this.b) * 8 - this.c;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ak.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */