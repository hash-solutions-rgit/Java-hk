package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.List;

final class cg {
  private final aj a;
  
  private final List<cf> b;
  
  private final int c;
  
  private final int d;
  
  private final int e;
  
  private final int f;
  
  private final float g;
  
  private final int[] h;
  
  private final ab i;
  
  cg(aj paramaj, int paramInt1, int paramInt2, int paramInt3, int paramInt4, float paramFloat, ab paramab) {
    this.a = paramaj;
    this.b = new ArrayList<cf>(5);
    this.c = paramInt1;
    this.d = paramInt2;
    this.e = paramInt3;
    this.f = paramInt4;
    this.g = paramFloat;
    this.h = new int[3];
    this.i = paramab;
  }
  
  private float a(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    aj aj1 = this.a;
    int j = aj1.d();
    int[] arrayOfInt = this.h;
    arrayOfInt[0] = 0;
    arrayOfInt[1] = 0;
    arrayOfInt[2] = 0;
    int i;
    for (i = paramInt1; i >= 0 && aj1.a(paramInt2, i) && arrayOfInt[1] <= paramInt3; i--)
      arrayOfInt[1] = arrayOfInt[1] + 1; 
    float f2 = Float.NaN;
    float f1 = f2;
    if (i >= 0)
      if (arrayOfInt[1] > paramInt3) {
        f1 = f2;
      } else {
        while (i >= 0 && !aj1.a(paramInt2, i) && arrayOfInt[0] <= paramInt3) {
          arrayOfInt[0] = arrayOfInt[0] + 1;
          i--;
        } 
        if (arrayOfInt[0] > paramInt3)
          return Float.NaN; 
        while (++paramInt1 < j && aj1.a(paramInt2, paramInt1) && arrayOfInt[1] <= paramInt3) {
          arrayOfInt[1] = arrayOfInt[1] + 1;
          paramInt1++;
        } 
        f1 = f2;
        if (paramInt1 != j)
          if (arrayOfInt[1] > paramInt3) {
            f1 = f2;
          } else {
            while (paramInt1 < j && !aj1.a(paramInt2, paramInt1) && arrayOfInt[2] <= paramInt3) {
              arrayOfInt[2] = arrayOfInt[2] + 1;
              paramInt1++;
            } 
            if (arrayOfInt[2] > paramInt3)
              return Float.NaN; 
            if (Math.abs(arrayOfInt[0] + arrayOfInt[1] + arrayOfInt[2] - paramInt4) * 5 >= paramInt4 * 2)
              return Float.NaN; 
            f1 = f2;
            if (a(arrayOfInt))
              f1 = a(arrayOfInt, paramInt1); 
          }  
      }  
    return f1;
  }
  
  private static float a(int[] paramArrayOfint, int paramInt) {
    return (paramInt - paramArrayOfint[2]) - paramArrayOfint[1] / 2.0F;
  }
  
  private cf a(int[] paramArrayOfint, int paramInt1, int paramInt2) {
    int j = paramArrayOfint[0];
    int k = paramArrayOfint[1];
    int i = paramArrayOfint[2];
    float f2 = a(paramArrayOfint, paramInt2);
    float f1 = a(paramInt1, (int)f2, paramArrayOfint[1] * 3, j + k + i);
    if (!Float.isNaN(f1)) {
      float f = (paramArrayOfint[0] + paramArrayOfint[1] + paramArrayOfint[2]) / 3.0F;
      for (cf cf1 : this.b) {
        if (cf1.a(f, f1, f2))
          return cf1.b(f1, f2, f); 
      } 
      cf cf = new cf(f2, f1, f);
      this.b.add(cf);
      ab ab1 = this.i;
      if (ab1 != null)
        ab1.a(cf); 
    } 
    return null;
  }
  
  private boolean a(int[] paramArrayOfint) {
    float f1 = this.g;
    float f2 = 3.0F * f1 / 4.0F;
    for (byte b = 0; b < 3; b++) {
      if (Math.abs(f1 - paramArrayOfint[b]) >= f2)
        return false; 
    } 
    return true;
  }
  
  cf a() throws e {
    int i = this.c;
    int n = this.f;
    int m = this.e + i;
    int k = this.d;
    int j = n / 2;
    int[] arrayOfInt = new int[3];
    for (byte b = 0; b < n; b++) {
      if ((b & 0x1) == 0) {
        i1 = (b + 1) / 2;
      } else {
        i1 = -((b + 1) / 2);
      } 
      int i4 = i1 + k + j;
      arrayOfInt[0] = 0;
      arrayOfInt[1] = 0;
      arrayOfInt[2] = 0;
      int i2;
      for (i2 = i; i2 < m && !this.a.a(i2, i4); i2++);
      int i1 = 0;
      for (int i3 = i2; i3 < m; i3++) {
        if (this.a.a(i3, i4)) {
          if (i1 == 1) {
            arrayOfInt[1] = arrayOfInt[1] + 1;
          } else if (i1 == 2) {
            if (a(arrayOfInt)) {
              cf cf = a(arrayOfInt, i4, i3);
              if (cf != null)
                return cf; 
            } 
            arrayOfInt[0] = arrayOfInt[2];
            arrayOfInt[1] = 1;
            arrayOfInt[2] = 0;
            i1 = 1;
          } else {
            arrayOfInt[++i1] = arrayOfInt[i1] + 1;
          } 
        } else {
          i2 = i1;
          if (i1 == 1)
            i2 = i1 + 1; 
          arrayOfInt[i2] = arrayOfInt[i2] + 1;
          i1 = i2;
        } 
      } 
      if (a(arrayOfInt)) {
        cf cf = a(arrayOfInt, i4, m);
        if (cf != null)
          return cf; 
      } 
    } 
    if (!this.b.isEmpty())
      return this.b.get(0); 
    throw e.a();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cg.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */