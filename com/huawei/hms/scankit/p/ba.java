package com.huawei.hms.scankit.p;

import java.util.Arrays;
import java.util.Map;

public final class ba extends bg {
  public static final int[] a;
  
  private static final char[] b = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();
  
  private static final int c;
  
  private final StringBuilder d = new StringBuilder(20);
  
  private final int[] e = new int[6];
  
  static {
    int[] arrayOfInt = new int[48];
    arrayOfInt[0] = 276;
    arrayOfInt[1] = 328;
    arrayOfInt[2] = 324;
    arrayOfInt[3] = 322;
    arrayOfInt[4] = 296;
    arrayOfInt[5] = 292;
    arrayOfInt[6] = 290;
    arrayOfInt[7] = 336;
    arrayOfInt[8] = 274;
    arrayOfInt[9] = 266;
    arrayOfInt[10] = 424;
    arrayOfInt[11] = 420;
    arrayOfInt[12] = 418;
    arrayOfInt[13] = 404;
    arrayOfInt[14] = 402;
    arrayOfInt[15] = 394;
    arrayOfInt[16] = 360;
    arrayOfInt[17] = 356;
    arrayOfInt[18] = 354;
    arrayOfInt[19] = 308;
    arrayOfInt[20] = 282;
    arrayOfInt[21] = 344;
    arrayOfInt[22] = 332;
    arrayOfInt[23] = 326;
    arrayOfInt[24] = 300;
    arrayOfInt[25] = 278;
    arrayOfInt[26] = 436;
    arrayOfInt[27] = 434;
    arrayOfInt[28] = 428;
    arrayOfInt[29] = 422;
    arrayOfInt[30] = 406;
    arrayOfInt[31] = 410;
    arrayOfInt[32] = 364;
    arrayOfInt[33] = 358;
    arrayOfInt[34] = 310;
    arrayOfInt[35] = 314;
    arrayOfInt[36] = 302;
    arrayOfInt[37] = 468;
    arrayOfInt[38] = 466;
    arrayOfInt[39] = 458;
    arrayOfInt[40] = 366;
    arrayOfInt[41] = 374;
    arrayOfInt[42] = 430;
    arrayOfInt[43] = 294;
    arrayOfInt[44] = 474;
    arrayOfInt[45] = 470;
    arrayOfInt[46] = 306;
    arrayOfInt[47] = 350;
    a = arrayOfInt;
    c = arrayOfInt[47];
  }
  
  private static char a(int paramInt) throws e {
    byte b = 0;
    while (true) {
      int[] arrayOfInt = a;
      if (b < arrayOfInt.length) {
        if (arrayOfInt[b] == paramInt)
          return b[b]; 
        b++;
        continue;
      } 
      throw e.a();
    } 
  }
  
  private static int a(int[] paramArrayOfint) {
    int j = paramArrayOfint.length;
    int i = 0;
    int k = 0;
    while (i < j) {
      k += paramArrayOfint[i];
      i++;
    } 
    int m = paramArrayOfint.length;
    byte b = 0;
    i = 0;
    while (b < m) {
      int n = Math.round(paramArrayOfint[b] * 9.0F / k);
      if (n < 1 || n > 4)
        return -1; 
      if ((b & 0x1) == 0) {
        byte b1 = 0;
        j = i;
        while (true) {
          i = j;
          if (b1 < n) {
            j = j << 1 | 0x1;
            b1++;
            continue;
          } 
          break;
        } 
      } else {
        i <<= n;
      } 
      b++;
    } 
    return i;
  }
  
  private static String a(CharSequence paramCharSequence) throws e {
    int j = paramCharSequence.length();
    StringBuilder stringBuilder = new StringBuilder(j);
    for (int i = 0; i < j; i++) {
      char c = paramCharSequence.charAt(i);
      if (c >= 'a' && c <= 'd') {
        if (i < j - 1) {
          int k = i + 1;
          i = paramCharSequence.charAt(k);
          switch (c) {
            default:
              c = Character.MIN_VALUE;
              break;
            case 'd':
              if (i >= 65 && i <= 90) {
                i += ' ';
              } else {
                throw e.a();
              } 
              c = (char)i;
              break;
            case 'c':
              if (i >= 65 && i <= 79) {
                i -= ' ';
              } else {
                if (i == 90) {
                  c = ':';
                  break;
                } 
                throw e.a();
              } 
              c = (char)i;
              break;
            case 'b':
              if (i >= 65 && i <= 69) {
                i -= '&';
              } else if (i >= 70 && i <= 74) {
                i -= '\013';
              } else if (i >= 75 && i <= 79) {
                i += '\020';
              } else if (i >= 80 && i <= 83) {
                i += '+';
              } else {
                if (i >= 84 && i <= 90) {
                  c = '';
                  break;
                } 
                throw e.a();
              } 
              c = (char)i;
              break;
            case 'a':
              if (i >= 65 && i <= 90) {
                i -= '@';
              } else {
                throw e.a();
              } 
              c = (char)i;
              break;
          } 
          stringBuilder.append(c);
          i = k;
        } else {
          throw e.a();
        } 
      } else {
        stringBuilder.append(c);
      } 
    } 
    return stringBuilder.toString();
  }
  
  private static void a(CharSequence paramCharSequence, int paramInt1, int paramInt2) throws e {
    int j = paramInt1 - 1;
    int k = 0;
    int i = 1;
    while (j >= 0) {
      k += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(paramCharSequence.charAt(j)) * i;
      int m = i + 1;
      i = m;
      if (m > paramInt2)
        i = 1; 
      j--;
    } 
    if (paramCharSequence.charAt(paramInt1) == b[k % 47])
      return; 
    throw e.a();
  }
  
  private int[] a(ai paramai) throws e {
    int m = paramai.a();
    int j = paramai.d(0);
    Arrays.fill(this.e, 0);
    int[] arrayOfInt = this.e;
    int k = arrayOfInt.length;
    boolean bool = false;
    byte b = 0;
    int i = j;
    while (j < m) {
      if (paramai.a(j) != bool) {
        if (b && b < arrayOfInt.length) {
          arrayOfInt[b] = arrayOfInt[b] + 1;
        } else {
          throw e.a();
        } 
      } else {
        if (b == k - 1) {
          if (a(arrayOfInt) == c)
            return new int[] { i, j }; 
          i += arrayOfInt[0] + arrayOfInt[1];
          int i1 = b - 1;
          System.arraycopy(arrayOfInt, 2, arrayOfInt, 0, i1);
          arrayOfInt[i1] = 0;
          arrayOfInt[b] = 0;
          b--;
        } else {
          b++;
        } 
        arrayOfInt[b] = 1;
        int n = bool ^ true;
      } 
      j++;
    } 
    throw e.a();
  }
  
  private static void b(CharSequence paramCharSequence) throws e {
    int i = paramCharSequence.length();
    a(paramCharSequence, i - 2, 20);
    a(paramCharSequence, i - 1, 15);
  }
  
  public z a(int paramInt, ai paramai, Map<h, ?> paramMap) throws e, e, e {
    int[] arrayOfInt1 = a(paramai);
    int i = paramai.d(arrayOfInt1[1]);
    int j = paramai.a();
    int[] arrayOfInt2 = this.e;
    Arrays.fill(arrayOfInt2, 0);
    StringBuilder stringBuilder = this.d;
    stringBuilder.setLength(0);
    while (true) {
      a(paramai, i, arrayOfInt2);
      int k = a(arrayOfInt2);
      if (k >= 0) {
        char c = a(k);
        stringBuilder.append(c);
        int m = arrayOfInt2.length;
        k = i;
        byte b;
        for (b = 0; b < m; b++)
          k += arrayOfInt2[b]; 
        m = paramai.d(k);
        if (c == '*') {
          stringBuilder.deleteCharAt(stringBuilder.length() - 1);
          int n = arrayOfInt2.length;
          b = 0;
          k = 0;
          while (b < n) {
            k += arrayOfInt2[b];
            b++;
          } 
          if (m != j && paramai.a(m)) {
            if (stringBuilder.length() >= 2) {
              b(stringBuilder);
              stringBuilder.setLength(stringBuilder.length() - 2);
              String str = a(stringBuilder);
              float f1 = arrayOfInt1[0];
              float f3 = (i + k * 10 / 9);
              float f2 = paramInt;
              aa aa2 = new aa(f1, f2);
              aa aa1 = new aa(f3, f2);
              f f = f.d;
              return new z(str, null, new aa[] { aa2, aa1 }, f);
            } 
            throw e.a();
          } 
          throw e.a();
        } 
        i = m;
        continue;
      } 
      throw e.a();
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ba.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */