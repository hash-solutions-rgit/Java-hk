package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;
import java.util.Arrays;

public final class aj implements Cloneable {
  private final int a;
  
  private final int b;
  
  private final int c;
  
  private final int[] d;
  
  public aj(int paramInt) {
    this(paramInt, paramInt);
  }
  
  public aj(int paramInt1, int paramInt2) {
    if (paramInt1 >= 1 && paramInt2 >= 1) {
      this.a = paramInt1;
      this.b = paramInt2;
      paramInt1 = (paramInt1 + 31) / 32;
      this.c = paramInt1;
      this.d = new int[paramInt1 * paramInt2];
      return;
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("Both dimensions must be greater than 0");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public aj(int paramInt1, int paramInt2, int paramInt3, int[] paramArrayOfint) {
    this.a = paramInt1;
    this.b = paramInt2;
    this.c = paramInt3;
    this.d = paramArrayOfint;
  }
  
  private String a(String paramString1, String paramString2, String paramString3) {
    StringBuilder stringBuilder = new StringBuilder(this.b * (this.a + 1));
    for (byte b = 0; b < this.b; b++) {
      for (byte b1 = 0; b1 < this.a; b1++) {
        String str;
        if (a(b1, b)) {
          str = paramString1;
        } else {
          str = paramString2;
        } 
        stringBuilder.append(str);
      } 
      stringBuilder.append(paramString3);
    } 
    return stringBuilder.toString();
  }
  
  public ai a(int paramInt, ai paramai) {
    if (paramai == null || paramai.a() < this.a) {
      paramai = new ai(this.a);
    } else {
      paramai.g();
    } 
    int i = this.c;
    for (byte b = 0; b < this.c; b++)
      paramai.a(b * 32, this.d[paramInt * i + b]); 
    return paramai;
  }
  
  public String a(String paramString1, String paramString2) {
    return a(paramString1, paramString2, "\n");
  }
  
  public void a() {
    int i = this.d.length;
    for (byte b = 0; b < i; b++)
      this.d[b] = 0; 
  }
  
  public void a(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    if (paramInt2 >= 0 && paramInt1 >= 0) {
      if (paramInt4 >= 1 && paramInt3 >= 1) {
        int i = paramInt3 + paramInt1;
        paramInt4 += paramInt2;
        if (paramInt4 <= this.b && i <= this.a) {
          while (paramInt2 < paramInt4) {
            int j = this.c;
            for (paramInt3 = paramInt1; paramInt3 < i; paramInt3++) {
              int[] arrayOfInt = this.d;
              int k = paramInt3 / 32 + j * paramInt2;
              arrayOfInt[k] = arrayOfInt[k] | 1 << (paramInt3 & 0x1F);
            } 
            paramInt2++;
          } 
          return;
        } 
        try {
          IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
          this("The region must fit inside the matrix");
          throw illegalArgumentException;
        } catch (Exception exception) {
          throw exception;
        } 
      } 
      try {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
        this("Height and width must be at least 1");
        throw illegalArgumentException;
      } catch (Exception exception) {
        throw exception;
      } 
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("Left and top must be nonnegative");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public boolean a(int paramInt1, int paramInt2) {
    paramInt2 = paramInt2 * this.c + paramInt1 / 32;
    boolean bool = b.a(this.d, paramInt2);
    boolean bool2 = false;
    boolean bool1 = bool2;
    if (bool) {
      bool1 = bool2;
      if ((this.d[paramInt2] >>> (paramInt1 & 0x1F) & 0x1) != 0)
        bool1 = true; 
    } 
    return bool1;
  }
  
  public void b() {
    int i = c();
    int j = d();
    ai ai2 = new ai(i);
    ai ai1 = new ai(i);
    for (i = 0; i < (j + 1) / 2; i++) {
      ai2 = a(i, ai2);
      int k = j - 1 - i;
      ai1 = a(k, ai1);
      ai2.i();
      ai1.i();
      b(i, ai1);
      b(k, ai2);
    } 
  }
  
  public void b(int paramInt1, int paramInt2) {
    paramInt2 = paramInt2 * this.c + paramInt1 / 32;
    if (b.a(this.d, paramInt2)) {
      int[] arrayOfInt = this.d;
      arrayOfInt[paramInt2] = 1 << (paramInt1 & 0x1F) | arrayOfInt[paramInt2];
    } 
  }
  
  public void b(int paramInt, ai paramai) {
    int[] arrayOfInt1 = paramai.h();
    int[] arrayOfInt2 = this.d;
    int i = this.c;
    System.arraycopy(arrayOfInt1, 0, arrayOfInt2, paramInt * i, i);
  }
  
  public int c() {
    return this.a;
  }
  
  public void c(int paramInt1, int paramInt2) {
    paramInt2 = paramInt2 * this.c + paramInt1 / 32;
    if (b.a(this.d, paramInt2)) {
      int[] arrayOfInt = this.d;
      arrayOfInt[paramInt2] = 1 << (paramInt1 & 0x1F) ^ arrayOfInt[paramInt2];
    } 
  }
  
  public int d() {
    return this.b;
  }
  
  public aj e() {
    return new aj(this.a, this.b, this.c, (int[])this.d.clone());
  }
  
  public boolean equals(Object paramObject) {
    boolean bool = paramObject instanceof aj;
    boolean bool1 = false;
    if (!bool)
      return false; 
    paramObject = paramObject;
    bool = bool1;
    if (this.a == ((aj)paramObject).a) {
      bool = bool1;
      if (this.b == ((aj)paramObject).b) {
        bool = bool1;
        if (this.c == ((aj)paramObject).c) {
          bool = bool1;
          if (Arrays.equals(this.d, ((aj)paramObject).d))
            bool = true; 
        } 
      } 
    } 
    return bool;
  }
  
  public aj f() {
    int[] arrayOfInt = new int[this.d.length];
    byte b = 0;
    while (true) {
      int[] arrayOfInt1 = this.d;
      if (b < arrayOfInt1.length) {
        arrayOfInt[b] = arrayOfInt1[b] ^ 0xFFFFFFFF;
        b++;
        continue;
      } 
      return new aj(this.a, this.b, this.c, arrayOfInt);
    } 
  }
  
  public int hashCode() {
    int i = this.a;
    return (((i * 31 + i) * 31 + this.b) * 31 + this.c) * 31 + Arrays.hashCode(this.d);
  }
  
  public String toString() {
    return a("X ", "  ");
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\aj.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */