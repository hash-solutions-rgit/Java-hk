package com.huawei.hms.scankit.p;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public final class ax extends bg {
  public static final char[] a = "0123456789-$:/.+ABCD".toCharArray();
  
  public static final int[] b = new int[] { 
      3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 
      12, 24, 69, 81, 84, 21, 26, 41, 11, 14 };
  
  private static final char[] c = new char[] { 'A', 'B', 'C', 'D' };
  
  private final StringBuilder d = new StringBuilder(20);
  
  private int[] e = new int[80];
  
  private int f = 0;
  
  private int g;
  
  private int a() throws e {
    for (byte b = 1; b < this.f; b += 2) {
      int i = c(b);
      if (i != -1 && a(c, a[i])) {
        int j = 0;
        for (i = b; i < b + 7; i++)
          j += this.e[i]; 
        if (b == 1 || this.e[b - 1] >= j / 2)
          return b; 
      } 
    } 
    throw e.a();
  }
  
  private void a(int paramInt) throws e {
    int[] arrayOfInt1 = new int[4];
    arrayOfInt1[0] = 0;
    arrayOfInt1[1] = 0;
    arrayOfInt1[2] = 0;
    arrayOfInt1[3] = 0;
    int[] arrayOfInt2 = new int[4];
    arrayOfInt2[0] = 0;
    arrayOfInt2[1] = 0;
    arrayOfInt2[2] = 0;
    arrayOfInt2[3] = 0;
    int k = this.d.length() - 1;
    byte b = 0;
    int j = paramInt;
    for (int i = 0;; i++) {
      int n = b[this.d.charAt(i)];
      int m;
      for (m = 6; m >= 0; m--) {
        int i1 = (m & 0x1) + (n & 0x1) * 2;
        arrayOfInt1[i1] = arrayOfInt1[i1] + this.e[j + m];
        arrayOfInt2[i1] = arrayOfInt2[i1] + 1;
        n >>= 1;
      } 
      if (i >= k) {
        float[] arrayOfFloat1 = new float[4];
        float[] arrayOfFloat2 = new float[4];
        m = 0;
        while (true) {
          i = b;
          j = paramInt;
          if (m < 2) {
            arrayOfFloat2[m] = 0.0F;
            i = m + 2;
            arrayOfFloat2[i] = (arrayOfInt1[m] / arrayOfInt2[m] + arrayOfInt1[i] / arrayOfInt2[i]) / 2.0F;
            arrayOfFloat1[m] = arrayOfFloat2[i];
            arrayOfFloat1[i] = (arrayOfInt1[i] * 2.0F + 1.5F) / arrayOfInt2[i];
            m++;
            continue;
          } 
          break;
        } 
        while (true) {
          m = b[this.d.charAt(i)];
          paramInt = 6;
          while (paramInt >= 0) {
            n = (paramInt & 0x1) + (m & 0x1) * 2;
            float f = this.e[j + paramInt];
            if (f >= arrayOfFloat2[n] && f <= arrayOfFloat1[n]) {
              m >>= 1;
              paramInt--;
              continue;
            } 
            throw e.a();
          } 
          if (i >= k)
            return; 
          j += 8;
          i++;
        } 
        break;
      } 
      j += 8;
    } 
  }
  
  private void a(ai paramai) throws e {
    byte b = 0;
    this.f = 0;
    int i = paramai.e(0);
    this.g = i;
    int j = paramai.a();
    if (i < j) {
      boolean bool = true;
      while (i < j) {
        if (paramai.a(i) != bool) {
          b++;
        } else {
          b(b);
          int k = bool ^ true;
          b = 1;
        } 
        i++;
      } 
      b(b);
      return;
    } 
    throw e.a();
  }
  
  public static boolean a(char[] paramArrayOfchar, char paramChar) {
    if (paramArrayOfchar != null) {
      int i = paramArrayOfchar.length;
      for (byte b = 0; b < i; b++) {
        if (paramArrayOfchar[b] == paramChar)
          return true; 
      } 
    } 
    return false;
  }
  
  private void b(int paramInt) throws e {
    try {
      int[] arrayOfInt = this.e;
      int i = this.f;
      arrayOfInt[i] = paramInt;
      paramInt = i + 1;
      this.f = paramInt;
      if (paramInt >= arrayOfInt.length) {
        int[] arrayOfInt1 = new int[paramInt * 2];
        System.arraycopy(arrayOfInt, 0, arrayOfInt1, 0, paramInt);
        this.e = arrayOfInt1;
      } 
      return;
    } catch (NumberFormatException numberFormatException) {
      throw e.a();
    } 
  }
  
  private int c(int paramInt) {
    int j = paramInt + 7;
    if (j >= this.f)
      return -1; 
    int[] arrayOfInt = this.e;
    HashSet<Integer> hashSet = new HashSet();
    int i;
    for (i = paramInt; i < j; i++)
      hashSet.add(Integer.valueOf(arrayOfInt[i])); 
    Iterator<Integer> iterator = hashSet.iterator();
    byte b = 0;
    for (i = 0; iterator.hasNext(); i += ((Integer)iterator.next()).intValue());
    if (hashSet.size() > 0) {
      int k;
      int n = i / hashSet.size();
      int m = 128;
      j = 0;
      i = 0;
      while (true) {
        k = b;
        if (j < 7) {
          m >>= 1;
          k = i;
          if (arrayOfInt[paramInt + j] > n)
            k = i | m; 
          j++;
          i = k;
          continue;
        } 
        break;
      } 
      while (true) {
        arrayOfInt = b;
        if (k < arrayOfInt.length) {
          if (arrayOfInt[k] == i)
            return k; 
          k++;
          continue;
        } 
        break;
      } 
    } 
    return -1;
  }
  
  public z a(int paramInt, ai paramai, Map<h, ?> paramMap) throws e {
    Arrays.fill(this.e, 0);
    a(paramai);
    int j = a();
    this.d.setLength(0);
    int i = j;
    while (true) {
      int k = c(i);
      if (k != -1) {
        this.d.append((char)k);
        int m = i + 8;
        if (this.d.length() > 1 && a(c, a[k]))
          continue; 
        i = m;
        if (m >= this.f) {
          int[] arrayOfInt = this.e;
          int n = m - 1;
          int i1 = arrayOfInt[n];
          k = -8;
          i = 0;
          while (k < -1) {
            i += this.e[m + k];
            k++;
          } 
          if (m >= this.f || i1 >= i / 2) {
            a(j);
            for (i = 0; i < this.d.length(); i++) {
              StringBuilder stringBuilder = this.d;
              stringBuilder.setCharAt(i, a[stringBuilder.charAt(i)]);
            } 
            char c = this.d.charAt(0);
            char[] arrayOfChar = c;
            if (a(arrayOfChar, c)) {
              StringBuilder stringBuilder = this.d;
              if (a(arrayOfChar, stringBuilder.charAt(stringBuilder.length() - 1))) {
                if (this.d.length() > 3) {
                  i = this.g;
                  for (k = 0; k < j; k++)
                    i += this.e[k]; 
                  float f1 = i;
                  while (j < n) {
                    i += this.e[j];
                    j++;
                  } 
                  float f3 = i;
                  String str = this.d.toString();
                  float f2 = paramInt;
                  aa aa2 = new aa(f1, f2);
                  aa aa1 = new aa(f3, f2);
                  f f = f.b;
                  return new z(str, null, new aa[] { aa2, aa1 }, f);
                } 
                throw e.a();
              } 
              throw e.a();
            } 
            throw e.a();
          } 
          throw e.a();
        } 
        continue;
      } 
      throw e.a();
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ax.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */