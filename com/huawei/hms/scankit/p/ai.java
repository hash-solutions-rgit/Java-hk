package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;
import java.util.Arrays;

public final class ai implements Cloneable {
  private int[] a;
  
  private int[] b;
  
  private int c;
  
  public ai() {
    this.c = 0;
    this.a = new int[1];
  }
  
  public ai(int paramInt) {
    this.c = paramInt;
    this.a = h(paramInt);
  }
  
  ai(int[] paramArrayOfint, int paramInt) {
    this.a = paramArrayOfint;
    this.c = paramInt;
  }
  
  private void f(int paramInt) {
    if (paramInt > this.a.length * 32) {
      int[] arrayOfInt1 = h(paramInt);
      int[] arrayOfInt2 = this.a;
      System.arraycopy(arrayOfInt2, 0, arrayOfInt1, 0, arrayOfInt2.length);
      this.a = arrayOfInt1;
    } 
  }
  
  private int g(int paramInt) {
    byte b;
    for (b = 0; paramInt > 0; b++)
      paramInt &= paramInt - 1; 
    return b;
  }
  
  private static int[] h(int paramInt) {
    return new int[(paramInt + 31) / 32];
  }
  
  public int a() {
    return this.c;
  }
  
  public void a(int paramInt1, int paramInt2) {
    this.a[paramInt1 / 32] = paramInt2;
  }
  
  public void a(int paramInt1, byte[] paramArrayOfbyte, int paramInt2, int paramInt3) {
    byte b = 0;
    int i = paramInt1;
    for (paramInt1 = b; paramInt1 < paramInt3; paramInt1++) {
      b = 0;
      int j;
      for (j = 0; b < 8; j = k) {
        int k = j;
        if (a(i))
          k = j | 1 << 7 - b; 
        i++;
        b++;
      } 
      paramArrayOfbyte[paramInt2 + paramInt1] = (byte)j;
    } 
  }
  
  public void a(ai paramai) {
    int i = paramai.c;
    f(this.c + i);
    for (byte b = 0; b < i; b++)
      a(paramai.a(b)); 
  }
  
  public void a(boolean paramBoolean) {
    f(this.c + 1);
    if (paramBoolean) {
      int[] arrayOfInt = this.a;
      int i = this.c;
      int j = i / 32;
      arrayOfInt[j] = 1 << (i & 0x1F) | arrayOfInt[j];
    } 
    this.c++;
  }
  
  public boolean a(int paramInt) {
    int i = this.a[paramInt / 32];
    boolean bool = true;
    if ((1 << (paramInt & 0x1F) & i) == 0)
      bool = false; 
    return bool;
  }
  
  public boolean a(int paramInt1, int paramInt2, boolean paramBoolean1, boolean paramBoolean2) {
    if (paramInt2 >= paramInt1 && paramInt1 >= 0 && paramInt2 <= this.c) {
      if (paramInt2 == paramInt1)
        return true; 
      int m = paramInt2 - 1;
      int j = paramInt1 / 32;
      int k = m / 32;
      int i = j;
      for (paramInt2 = 0; i <= k; paramInt2 = n) {
        if (i > j) {
          n = 0;
        } else {
          n = paramInt1 & 0x1F;
        } 
        if (i < k) {
          i1 = 31;
        } else {
          i1 = m & 0x1F;
        } 
        int i1 = (2 << i1) - (1 << n);
        int n = paramInt2;
        if (!paramBoolean2) {
          paramInt2 += g(this.a[i] & i1);
          n = paramInt2;
          if (paramInt2 > (m - paramInt1) / 10)
            return false; 
        } 
        if (paramBoolean2) {
          int i2 = this.a[i];
          if (paramBoolean1) {
            paramInt2 = i1;
          } else {
            paramInt2 = 0;
          } 
          if ((i2 & i1) != paramInt2)
            return false; 
        } 
        i++;
      } 
      return true;
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this();
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public int b() {
    return (this.c + 7) / 8;
  }
  
  public void b(int paramInt) {
    int[] arrayOfInt = this.a;
    int i = paramInt / 32;
    arrayOfInt[i] = 1 << (paramInt & 0x1F) | arrayOfInt[i];
  }
  
  public void b(int paramInt1, int paramInt2) {
    if (paramInt2 >= 0 && paramInt2 <= 32) {
      f(this.c + paramInt2);
      while (paramInt2 > 0) {
        boolean bool = true;
        if ((paramInt1 >> paramInt2 - 1 & 0x1) != 1)
          bool = false; 
        a(bool);
        paramInt2--;
      } 
      return;
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("Num bits must be between 0 and 32");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public void b(ai paramai) {
    if (this.c == paramai.c) {
      byte b = 0;
      while (true) {
        int[] arrayOfInt = this.a;
        if (b < arrayOfInt.length) {
          arrayOfInt[b] = arrayOfInt[b] ^ paramai.a[b];
          b++;
          continue;
        } 
        break;
      } 
      return;
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("Sizes don't match");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public void c() {
    for (byte b = 0; b < this.c - 1; b++) {
      if (!a(b) && a(b + 1))
        b(b); 
    } 
  }
  
  public void c(int paramInt) {
    int[] arrayOfInt = this.a;
    int i = paramInt / 32;
    arrayOfInt[i] = arrayOfInt[i] - (1 << (paramInt & 0x1F));
  }
  
  public int d(int paramInt) {
    int i = this.c;
    if (paramInt >= i)
      return i; 
    int j = paramInt / 32;
    if (b.a(this.a, j)) {
      i = this.a[j];
      i = -(1 << (paramInt & 0x1F)) & i;
      paramInt = j;
      while (i == 0) {
        j = paramInt + 1;
        int[] arrayOfInt = this.a;
        if (j == arrayOfInt.length)
          return this.c; 
        paramInt = j;
        if (b.a(arrayOfInt, j)) {
          i = this.a[j];
          paramInt = j;
        } 
      } 
      j = paramInt * 32 + Integer.numberOfTrailingZeros(i);
      i = this.c;
      paramInt = j;
      if (j > i)
        paramInt = i; 
      return paramInt;
    } 
    return -1;
  }
  
  public void d() {
    this.b = this.a;
  }
  
  public int e(int paramInt) {
    int i = this.c;
    if (paramInt >= i)
      return i; 
    i = paramInt / 32;
    if (b.a(this.a, i)) {
      int j = this.a[i];
      paramInt = -(1 << (paramInt & 0x1F)) & (j ^ 0xFFFFFFFF);
      while (paramInt == 0) {
        j = i + 1;
        int[] arrayOfInt = this.a;
        if (j == arrayOfInt.length)
          return this.c; 
        i = j;
        if (b.a(arrayOfInt, j)) {
          paramInt = this.a[j] ^ 0xFFFFFFFF;
          i = j;
        } 
      } 
      i = i * 32 + Integer.numberOfTrailingZeros(paramInt);
      j = this.c;
      paramInt = i;
      if (i > j)
        paramInt = j; 
      return paramInt;
    } 
    return -1;
  }
  
  public void e() {
    this.a = this.b;
  }
  
  public boolean equals(Object paramObject) {
    boolean bool = paramObject instanceof ai;
    boolean bool1 = false;
    if (!bool)
      return false; 
    paramObject = paramObject;
    bool = bool1;
    if (this.c == ((ai)paramObject).c) {
      bool = bool1;
      if (Arrays.equals(this.a, ((ai)paramObject).a))
        bool = true; 
    } 
    return bool;
  }
  
  public void f() {
    for (byte b = 0; b < this.c - 1; b++) {
      if (a(b) && !a(b + 1))
        c(b); 
    } 
  }
  
  public void g() {
    int i = this.a.length;
    for (byte b = 0; b < i; b++)
      this.a[b] = 0; 
  }
  
  public int[] h() {
    return this.a;
  }
  
  public int hashCode() {
    return this.c * 31 + Arrays.hashCode(this.a);
  }
  
  public void i() {
    int[] arrayOfInt = new int[this.a.length];
    int j = (this.c - 1) / 32;
    int k = j + 1;
    int i;
    for (i = 0; i < k; i++) {
      long l = this.a[i];
      l = (l & 0x55555555L) << 1L | l >> 1L & 0x55555555L;
      l = (l & 0x33333333L) << 2L | l >> 2L & 0x33333333L;
      l = (l & 0xF0F0F0FL) << 4L | l >> 4L & 0xF0F0F0FL;
      l = (l & 0xFF00FFL) << 8L | l >> 8L & 0xFF00FFL;
      arrayOfInt[j - i] = (int)((l & 0xFFFFL) << 16L | l >> 16L & 0xFFFFL);
    } 
    j = this.c;
    i = k * 32;
    if (j != i) {
      int m = i - j;
      j = arrayOfInt[0] >>> m;
      for (i = 1; i < k; i++) {
        int n = arrayOfInt[i];
        arrayOfInt[i - 1] = j | n << 32 - m;
        j = n >>> m;
      } 
      arrayOfInt[k - 1] = j;
    } 
    this.a = arrayOfInt;
  }
  
  public ai j() {
    return new ai((int[])this.a.clone(), this.c);
  }
  
  public String toString() {
    int i = this.c;
    StringBuilder stringBuilder = new StringBuilder(i + i / 8 + 1);
    for (i = 0; i < this.c; i++) {
      byte b;
      if ((i & 0x7) == 0)
        stringBuilder.append(' '); 
      if (a(i)) {
        b = 88;
      } else {
        b = 46;
      } 
      stringBuilder.append(b);
    } 
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ai.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */