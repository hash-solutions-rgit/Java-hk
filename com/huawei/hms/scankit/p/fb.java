package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

public final class fb extends fh {
  private static int a(CharSequence paramCharSequence, int paramInt1, int paramInt2) {
    a a = a(paramCharSequence, paramInt1);
    if (a != a.a && a != a.b) {
      if (paramInt2 == 99)
        return 99; 
      if (paramInt2 == 100) {
        if (a == a.d)
          return 100; 
        a a2 = a(paramCharSequence, paramInt1 + 2);
        if (a2 == a.a || a2 == a.b)
          return 100; 
        if (a2 == a.d)
          return (a(paramCharSequence, paramInt1 + 3) == a.c) ? 99 : 100; 
        paramInt1 += 4;
        while (true) {
          a2 = a(paramCharSequence, paramInt1);
          if (a2 == a.c) {
            paramInt1 += 2;
            continue;
          } 
          return (a2 == a.b) ? 100 : 99;
        } 
      } 
      a a1 = a;
      if (a == a.d)
        a1 = a(paramCharSequence, paramInt1 + 1); 
      if (a1 == a.c)
        return 99; 
    } 
    return 100;
  }
  
  private static a a(CharSequence paramCharSequence, int paramInt) {
    int i = paramCharSequence.length();
    if (paramInt >= i)
      return a.a; 
    char c = paramCharSequence.charAt(paramInt);
    if (c == 'ñ')
      return a.d; 
    if (c < '0' || c > '9')
      return a.a; 
    if (++paramInt >= i)
      return a.b; 
    paramInt = paramCharSequence.charAt(paramInt);
    return (paramInt < 48 || paramInt > 57) ? a.b : a.c;
  }
  
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) throws WriterException {
    if (paramf == f.e)
      return super.a(paramString, paramf, paramInt1, paramInt2, paramMap); 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Can only encode CODE_128, but got ");
    stringBuilder.append(paramf);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public boolean[] a(String paramString) {
    int i = paramString.length();
    if (i >= 1 && i <= 80) {
      StringBuilder stringBuilder1;
      boolean bool = false;
      int j;
      for (j = 0; j < i; j++) {
        char c = paramString.charAt(j);
        if (c < ' ' || c > '~')
          switch (c) {
            default:
              stringBuilder1 = new StringBuilder();
              stringBuilder1.append("Bad character in input: ");
              stringBuilder1.append(c);
              throw new IllegalArgumentException(stringBuilder1.toString());
            case 'ñ':
            case 'ò':
            case 'ó':
            case 'ô':
              break;
          }  
      } 
      ArrayList<int[]> arrayList = new ArrayList();
      int m = 1;
      int k = 0;
      int n = 0;
      int i1 = n;
      while (k < i) {
        int i3;
        int i2 = a(stringBuilder1, k, i1);
        j = 100;
        if (i2 == i1) {
          i2 = k;
          switch (stringBuilder1.charAt(k)) {
            default:
              if (i1 == 100) {
                j = stringBuilder1.charAt(k) - 32;
                i2 = k;
                break;
              } 
              try {
                j = Integer.parseInt(stringBuilder1.substring(k, k + 2));
                i2 = k + 1;
              } catch (NumberFormatException numberFormatException) {
                throw new IllegalArgumentException("contents substring can not format integer");
              } 
              break;
            case 'ó':
              j = 96;
              i2 = k;
              break;
            case 'ò':
              j = 97;
              i2 = k;
              break;
            case 'ñ':
              j = 102;
              i2 = k;
              break;
            case 'ô':
              break;
          } 
          i2++;
          i3 = i1;
        } else {
          if (i1 == 0) {
            if (i2 == 100) {
              j = 104;
            } else {
              j = 105;
            } 
          } else {
            j = i2;
          } 
          i3 = i2;
          i2 = k;
        } 
        arrayList.add(ay.a[j]);
        j = n + j * m;
        k = i2;
        n = j;
        i1 = i3;
        if (i2 != 0) {
          m++;
          k = i2;
          n = j;
          i1 = i3;
        } 
      } 
      arrayList.add(ay.a[n % 103]);
      arrayList.add(ay.a[106]);
      Iterator<int> iterator1 = arrayList.iterator();
      m = 0;
      label60: while (iterator1.hasNext()) {
        int[] arrayOfInt = (int[])iterator1.next();
        n = arrayOfInt.length;
        k = 0;
        j = m;
        while (true) {
          m = j;
          if (k < n) {
            j += arrayOfInt[k];
            k++;
            continue;
          } 
          continue label60;
        } 
      } 
      boolean[] arrayOfBoolean = new boolean[m];
      Iterator<int> iterator2 = arrayList.iterator();
      for (j = bool; iterator2.hasNext(); j += a(arrayOfBoolean, j, (int[])iterator2.next(), true));
      return arrayOfBoolean;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Contents length should be between 1 and 80 characters, but got ");
    stringBuilder.append(i);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  private enum a {
    a, b, c, d;
    
    private static final a[] e;
    
    static {
      a a1 = new a("UNCODABLE", 0);
      a = a1;
      a a3 = new a("ONE_DIGIT", 1);
      b = a3;
      a a2 = new a("TWO_DIGITS", 2);
      c = a2;
      a a4 = new a("FNC_1", 3);
      d = a4;
      e = new a[] { a1, a3, a2, a4 };
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fb.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */