package com.alibaba.fastjson.util;

import java.util.Arrays;

public class Base64 {
  public static final char[] CA;
  
  public static final int[] IA;
  
  static {
    char[] arrayOfChar = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
    CA = arrayOfChar;
    int[] arrayOfInt = new int[256];
    IA = arrayOfInt;
    Arrays.fill(arrayOfInt, -1);
    int i = arrayOfChar.length;
    for (byte b = 0; b < i; b++)
      IA[CA[b]] = b; 
    IA[61] = 0;
  }
  
  public static final byte[] decodeFast(String paramString) {
    int n;
    byte b;
    int j = paramString.length();
    boolean bool = false;
    if (j == 0)
      return new byte[0]; 
    int i = j - 1;
    int k = 0;
    while (true) {
      n = i;
      if (k < i) {
        n = i;
        if (IA[paramString.charAt(k) & 0xFF] < 0) {
          k++;
          continue;
        } 
      } 
      break;
    } 
    while (n > 0 && IA[paramString.charAt(n) & 0xFF] < 0)
      n--; 
    if (paramString.charAt(n) == '=') {
      if (paramString.charAt(n - 1) == '=') {
        i = 2;
      } else {
        i = 1;
      } 
    } else {
      i = 0;
    } 
    int m = n - k + 1;
    if (j > 76) {
      if (paramString.charAt(76) == '\r') {
        j = m / 78;
      } else {
        j = 0;
      } 
      b = j << 1;
    } else {
      b = 0;
    } 
    int i2 = ((m - b) * 6 >> 3) - i;
    byte[] arrayOfByte = new byte[i2];
    int i3 = i2 / 3;
    j = 0;
    int i1 = 0;
    m = k;
    while (j < i3 * 3) {
      int[] arrayOfInt = IA;
      int i4 = m + 1;
      k = arrayOfInt[paramString.charAt(m)];
      m = i4 + 1;
      int i5 = arrayOfInt[paramString.charAt(i4)];
      i4 = m + 1;
      int i6 = arrayOfInt[paramString.charAt(m)];
      m = i4 + 1;
      i5 = k << 18 | i5 << 12 | i6 << 6 | arrayOfInt[paramString.charAt(i4)];
      k = j + 1;
      arrayOfByte[j] = (byte)(i5 >> 16);
      i4 = k + 1;
      arrayOfByte[k] = (byte)(i5 >> 8);
      arrayOfByte[i4] = (byte)i5;
      k = i1;
      j = m;
      if (b > 0) {
        k = ++i1;
        j = m;
        if (i1 == 19) {
          j = m + 2;
          k = 0;
        } 
      } 
      i1 = i4 + 1;
      m = j;
      j = i1;
      i1 = k;
    } 
    if (j < i2) {
      b = 0;
      k = bool;
      while (m <= n - i) {
        k |= IA[paramString.charAt(m)] << 18 - b * 6;
        b++;
        m++;
      } 
      i = 16;
      while (j < i2) {
        arrayOfByte[j] = (byte)(k >> i);
        i -= 8;
        j++;
      } 
    } 
    return arrayOfByte;
  }
  
  public static final byte[] decodeFast(String paramString, int paramInt1, int paramInt2) {
    int j;
    boolean bool = false;
    if (paramInt2 == 0)
      return new byte[0]; 
    int k = paramInt1 + paramInt2 - 1;
    int i = paramInt1;
    while (true) {
      j = k;
      if (i < k) {
        j = k;
        if (IA[paramString.charAt(i)] < 0) {
          i++;
          continue;
        } 
      } 
      break;
    } 
    while (j > 0 && IA[paramString.charAt(j)] < 0)
      j--; 
    if (paramString.charAt(j) == '=') {
      if (paramString.charAt(j - 1) == '=') {
        paramInt1 = 2;
      } else {
        paramInt1 = 1;
      } 
    } else {
      paramInt1 = 0;
    } 
    int m = j - i + 1;
    if (paramInt2 > 76) {
      if (paramString.charAt(76) == '\r') {
        paramInt2 = m / 78;
      } else {
        paramInt2 = 0;
      } 
      k = paramInt2 << 1;
    } else {
      k = 0;
    } 
    int n = ((m - k) * 6 >> 3) - paramInt1;
    byte[] arrayOfByte = new byte[n];
    int i1 = n / 3;
    paramInt2 = 0;
    m = 0;
    while (paramInt2 < i1 * 3) {
      int[] arrayOfInt = IA;
      int i3 = i + 1;
      i = arrayOfInt[paramString.charAt(i)];
      int i2 = i3 + 1;
      int i4 = arrayOfInt[paramString.charAt(i3)];
      i3 = i2 + 1;
      int i5 = arrayOfInt[paramString.charAt(i2)];
      i2 = i3 + 1;
      i = i << 18 | i4 << 12 | i5 << 6 | arrayOfInt[paramString.charAt(i3)];
      i4 = paramInt2 + 1;
      arrayOfByte[paramInt2] = (byte)(i >> 16);
      i3 = i4 + 1;
      arrayOfByte[i4] = (byte)(i >> 8);
      arrayOfByte[i3] = (byte)i;
      i = m;
      paramInt2 = i2;
      if (k > 0) {
        i = ++m;
        paramInt2 = i2;
        if (m == 19) {
          paramInt2 = i2 + 2;
          i = 0;
        } 
      } 
      i2 = paramInt2;
      paramInt2 = i3 + 1;
      m = i;
      i = i2;
    } 
    if (paramInt2 < n) {
      k = 0;
      m = i;
      i = bool;
      while (m <= j - paramInt1) {
        i |= IA[paramString.charAt(m)] << 18 - k * 6;
        k++;
        m++;
      } 
      paramInt1 = 16;
      while (paramInt2 < n) {
        arrayOfByte[paramInt2] = (byte)(i >> paramInt1);
        paramInt1 -= 8;
        paramInt2++;
      } 
    } 
    return arrayOfByte;
  }
  
  public static final byte[] decodeFast(char[] paramArrayOfchar, int paramInt1, int paramInt2) {
    int j;
    boolean bool = false;
    if (paramInt2 == 0)
      return new byte[0]; 
    int k = paramInt1 + paramInt2 - 1;
    int i = paramInt1;
    while (true) {
      j = k;
      if (i < k) {
        j = k;
        if (IA[paramArrayOfchar[i]] < 0) {
          i++;
          continue;
        } 
      } 
      break;
    } 
    while (j > 0 && IA[paramArrayOfchar[j]] < 0)
      j--; 
    if (paramArrayOfchar[j] == '=') {
      if (paramArrayOfchar[j - 1] == '=') {
        paramInt1 = 2;
      } else {
        paramInt1 = 1;
      } 
    } else {
      paramInt1 = 0;
    } 
    int m = j - i + 1;
    if (paramInt2 > 76) {
      if (paramArrayOfchar[76] == '\r') {
        paramInt2 = m / 78;
      } else {
        paramInt2 = 0;
      } 
      k = paramInt2 << 1;
    } else {
      k = 0;
    } 
    int n = ((m - k) * 6 >> 3) - paramInt1;
    byte[] arrayOfByte = new byte[n];
    int i1 = n / 3;
    paramInt2 = 0;
    m = 0;
    while (paramInt2 < i1 * 3) {
      int[] arrayOfInt = IA;
      int i3 = i + 1;
      i = arrayOfInt[paramArrayOfchar[i]];
      int i2 = i3 + 1;
      int i4 = arrayOfInt[paramArrayOfchar[i3]];
      i3 = i2 + 1;
      int i5 = arrayOfInt[paramArrayOfchar[i2]];
      i2 = i3 + 1;
      i = i << 18 | i4 << 12 | i5 << 6 | arrayOfInt[paramArrayOfchar[i3]];
      i4 = paramInt2 + 1;
      arrayOfByte[paramInt2] = (byte)(i >> 16);
      i3 = i4 + 1;
      arrayOfByte[i4] = (byte)(i >> 8);
      arrayOfByte[i3] = (byte)i;
      i = m;
      paramInt2 = i2;
      if (k > 0) {
        i = ++m;
        paramInt2 = i2;
        if (m == 19) {
          paramInt2 = i2 + 2;
          i = 0;
        } 
      } 
      i2 = paramInt2;
      paramInt2 = i3 + 1;
      m = i;
      i = i2;
    } 
    if (paramInt2 < n) {
      k = 0;
      m = i;
      i = bool;
      while (m <= j - paramInt1) {
        i |= IA[paramArrayOfchar[m]] << 18 - k * 6;
        k++;
        m++;
      } 
      paramInt1 = 16;
      while (paramInt2 < n) {
        arrayOfByte[paramInt2] = (byte)(i >> paramInt1);
        paramInt1 -= 8;
        paramInt2++;
      } 
    } 
    return arrayOfByte;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjso\\util\Base64.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */