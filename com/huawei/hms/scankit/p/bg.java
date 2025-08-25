package com.huawei.hms.scankit.p;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

public abstract class bg implements w {
  protected static float a(int[] paramArrayOfint1, int[] paramArrayOfint2, float paramFloat) {
    int k = paramArrayOfint1.length;
    boolean bool = false;
    byte b = 0;
    int j = 0;
    int i = j;
    while (b < k) {
      j += paramArrayOfint1[b];
      i += paramArrayOfint2[b];
      b++;
    } 
    if (j < i)
      return Float.POSITIVE_INFINITY; 
    float f2 = j;
    float f3 = f2 / i;
    float f1 = 0.0F;
    for (i = bool; i < k; i++) {
      j = paramArrayOfint1[i];
      float f5 = paramArrayOfint2[i] * f3;
      float f4 = j;
      if (f4 > f5) {
        f4 -= f5;
      } else {
        f4 = f5 - f4;
      } 
      if (f4 > paramFloat * f3)
        return Float.POSITIVE_INFINITY; 
      f1 += f4;
    } 
    return f1 / f2;
  }
  
  protected static void a(ai paramai, int paramInt, int[] paramArrayOfint) throws e {
    int k = paramArrayOfint.length;
    int i = 0;
    Arrays.fill(paramArrayOfint, 0, k, 0);
    int j = paramai.a();
    if (paramInt < j) {
      int n = paramai.a(paramInt) ^ true;
      int m = paramInt;
      paramInt = i;
      while (true) {
        i = paramInt;
        if (m < j) {
          if (paramai.a(m) != n) {
            if (paramInt >= 0 && paramInt < paramArrayOfint.length) {
              paramArrayOfint[paramInt] = paramArrayOfint[paramInt] + 1;
            } else {
              throw e.a();
            } 
          } else {
            if (++paramInt == k) {
              i = paramInt;
              break;
            } 
            if (paramInt >= 0 && paramInt < paramArrayOfint.length) {
              paramArrayOfint[paramInt] = 1;
              n ^= 0x1;
            } else {
              throw e.a();
            } 
          } 
          m++;
          continue;
        } 
        break;
      } 
      if (i == k || (i == k - 1 && m == j))
        return; 
      throw e.a();
    } 
    throw e.a();
  }
  
  private static boolean a(int[] paramArrayOfint) {
    boolean bool = false;
    byte b = 0;
    int i = 0;
    int j = i;
    while (b < paramArrayOfint.length && i < 20) {
      i += Integer.bitCount((j | paramArrayOfint[b] << 1) ^ paramArrayOfint[b]);
      j = paramArrayOfint[b] >> 31 & 0x1;
      b++;
    } 
    if (i >= 20)
      bool = true; 
    return bool;
  }
  
  private z b(ah paramah, Map<h, ?> paramMap) throws e {
    int m = paramah.a();
    int i1 = paramah.b();
    ai ai = new ai(m);
    int i = 1;
    int n = Math.max(1, i1 >> 5);
    int j = i1 / 2;
    int k = j;
    if (paramMap != null) {
      k = j;
      if (paramMap.containsKey(h.d))
        k = j + ((Integer)paramMap.get(h.d)).intValue() * n / 3; 
    } 
    j = 0;
    label87: while (true) {
      if (j < 15) {
        int i3 = j + 1;
        int i2 = i3 / 2;
        if ((j & 0x1) == 0) {
          j = i;
        } else {
          j = 0;
        } 
        if (j != 0) {
          j = i2;
        } else {
          j = -i2;
        } 
        int i4 = j * n + k;
        if (i4 >= 0 && i4 < i1) {
          ai ai1;
          aa aa;
          try {
            ai ai2 = paramah.a(i4, ai);
            if (!a(ai2.h())) {
              j = 3;
              ai = ai2;
            } else {
              j = 0;
              ai = ai2;
            } 
            label84: while (true) {
              ai ai3;
              aa aa1;
              Map<h, ?> map = paramMap;
              ai ai4 = ai;
              i2 = i;
              if (j < 4) {
                if (j == 0)
                  ai.d(); 
                if (j == i)
                  ai.c(); 
                if (j == 2) {
                  ai.e();
                  ai.f();
                } 
                ai3 = ai;
                if (j == 3) {
                  ai = paramah.c().a(i4, ai);
                  ai3 = ai;
                  if (!a(ai.h())) {
                    Map<h, ?> map1 = paramMap;
                    int i5 = i;
                    continue;
                  } 
                } 
                i2 = 0;
                while (true) {
                  Map<h, ?> map1 = paramMap;
                  ai = ai3;
                  int i5 = i;
                  if (i2 < 2) {
                    if (i2 == i) {
                      ai3.i();
                      if (paramMap != null && paramMap.containsKey(h.h)) {
                        EnumMap<h, Object> enumMap = new EnumMap<h, Object>(h.class);
                        enumMap.putAll(paramMap);
                        enumMap.remove(h.h);
                        paramMap = enumMap;
                      } 
                    } 
                    try {
                      z z = a(i4, ai3, paramMap);
                      if (i2 == i) {
                        aa[] arrayOfAa = z.f();
                        if (arrayOfAa != null) {
                          aa1 = new aa();
                          float f = m;
                          try {
                            float f1 = arrayOfAa[0].a();
                            try {
                              this(f - f1 - 1.0F, arrayOfAa[0].b());
                              arrayOfAa[0] = aa1;
                              try {
                                arrayOfAa[1] = new aa(f - arrayOfAa[1].a() - 1.0F, arrayOfAa[1].b());
                              } catch (e null) {
                                i = 1;
                              } 
                              return (z)e;
                            } catch (e null) {}
                          } catch (e e) {}
                        } else {
                          return (z)e;
                        } 
                      } else {
                        return (z)e;
                      } 
                      i = 1;
                    } catch (e e) {}
                    if (i2 == i)
                      ai3.i(); 
                    i2++;
                    continue;
                  } 
                  j++;
                  aa aa2 = aa1;
                  i = i5;
                  continue label84;
                } 
                break;
              } 
              j = i3;
              ai1 = ai3;
              aa = aa1;
              i = i2;
              continue label87;
            } 
          } catch (e e) {
            ai ai2 = ai1;
            aa aa1 = aa;
            i2 = i;
            continue;
          } 
          break;
        } 
      } 
      throw e.a();
    } 
  }
  
  public abstract z a(int paramInt, ai paramai, Map<h, ?> paramMap) throws e;
  
  public z a(ah paramah, Map<h, ?> paramMap) throws e, e {
    return b(paramah, paramMap);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bg.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */