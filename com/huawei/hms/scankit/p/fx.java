package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

public final class fx {
  private static final int[] a = new int[] { 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, 
      -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 
      2, 3, 4, 5, 6, 7, 8, 9, 44, -1, 
      -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 
      15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 
      25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 
      35, -1, -1, -1, -1, -1 };
  
  static int a(int paramInt) {
    int[] arrayOfInt = a;
    return (paramInt < arrayOfInt.length) ? arrayOfInt[paramInt] : -1;
  }
  
  private static int a(ai paramai, cn paramcn, cv paramcv, fv paramfv) throws WriterException {
    int i = Integer.MAX_VALUE;
    byte b1 = -1;
    byte b = 0;
    while (b < 8) {
      fz.a(paramai, paramcn, paramcv, b, paramfv);
      int k = a(paramfv);
      int j = i;
      if (k < i) {
        b1 = b;
        j = k;
      } 
      b++;
      i = j;
    } 
    return b1;
  }
  
  private static int a(cs paramcs, ai paramai1, ai paramai2, cv paramcv) {
    return paramai1.a() + paramcs.a(paramcv) + paramai2.a();
  }
  
  private static int a(fv paramfv) {
    return fy.a(paramfv) + fy.b(paramfv) + fy.c(paramfv) + fy.d(paramfv);
  }
  
  static ai a(ai paramai, int paramInt1, int paramInt2, int paramInt3) throws WriterException {
    if (paramai.b() == paramInt2) {
      ArrayList<fu> arrayList = new ArrayList(paramInt3);
      boolean bool = false;
      byte b = 0;
      int k = 0;
      int i = k;
      int j = i;
      while (b < paramInt3) {
        int[] arrayOfInt1 = new int[1];
        int[] arrayOfInt2 = new int[1];
        a(paramInt1, paramInt2, paramInt3, b, arrayOfInt1, arrayOfInt2);
        int m = arrayOfInt1[0];
        byte[] arrayOfByte1 = new byte[m];
        paramai.a(k * 8, arrayOfByte1, 0, m);
        byte[] arrayOfByte2 = a(arrayOfByte1, arrayOfInt2[0]);
        arrayList.add(new fu(arrayOfByte1, arrayOfByte2));
        i = Math.max(i, m);
        j = Math.max(j, arrayOfByte2.length);
        k += arrayOfInt1[0];
        b++;
      } 
      if (paramInt2 == k) {
        paramai = new ai();
        paramInt2 = 0;
        while (true) {
          paramInt3 = bool;
          if (paramInt2 < i) {
            Iterator<fu> iterator = arrayList.iterator();
            while (iterator.hasNext()) {
              byte[] arrayOfByte = ((fu)iterator.next()).a();
              if (paramInt2 < arrayOfByte.length)
                paramai.b(arrayOfByte[paramInt2], 8); 
            } 
            paramInt2++;
            continue;
          } 
          break;
        } 
        while (paramInt3 < j) {
          Iterator<fu> iterator = arrayList.iterator();
          while (iterator.hasNext()) {
            byte[] arrayOfByte = ((fu)iterator.next()).b();
            if (paramInt3 < arrayOfByte.length)
              paramai.b(arrayOfByte[paramInt3], 8); 
          } 
          paramInt3++;
        } 
        if (paramInt1 == paramai.b())
          return paramai; 
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Interleaving error: ");
        stringBuilder.append(paramInt1);
        stringBuilder.append(" and ");
        stringBuilder.append(paramai.b());
        stringBuilder.append(" differ.");
        throw new WriterException(stringBuilder.toString());
      } 
      throw new WriterException("Data bytes does not match offset");
    } 
    throw new WriterException("Number of bits and data bytes does not match");
  }
  
  private static cs a(String paramString1, String paramString2) {
    if ("Shift_JIS".equals(paramString2) && a(paramString1))
      return cs.g; 
    byte b = 0;
    boolean bool1 = false;
    boolean bool2 = false;
    while (b < paramString1.length()) {
      char c = paramString1.charAt(b);
      if (c >= '0' && c <= '9') {
        bool2 = true;
      } else if (a(c) != -1) {
        bool1 = true;
      } else {
        return cs.e;
      } 
      b++;
    } 
    return bool1 ? cs.c : (bool2 ? cs.b : cs.e);
  }
  
  private static cv a(int paramInt, cn paramcn) throws WriterException {
    for (byte b = 1; b <= 40; b++) {
      cv cv = cv.b(b);
      if (a(paramInt, cv, paramcn))
        return cv; 
    } 
    throw new WriterException("Data too big");
  }
  
  private static cv a(cn paramcn, cs paramcs, ai paramai1, ai paramai2) throws WriterException {
    return a(a(paramcs, paramai1, paramai2, a(a(paramcs, paramai1, paramai2, cv.b(1)), paramcn)), paramcn);
  }
  
  public static ga a(String paramString, cn paramcn, Map<fw, ?> paramMap) throws WriterException {
    cv cv;
    String str;
    byte b1 = 1;
    if (paramMap != null && paramMap.containsKey(fw.b)) {
      i = 1;
    } else {
      i = 0;
    } 
    if (i) {
      str = paramMap.get(fw.b).toString();
    } else {
      str = "ISO-8859-1";
    } 
    cs cs = a(paramString, str);
    ai ai3 = new ai();
    if (cs == cs.e && i) {
      g g = g.a(str);
      if (g != null)
        a(g, ai3); 
    } 
    if (paramMap != null && paramMap.containsKey(fw.l)) {
      i = b1;
    } else {
      i = 0;
    } 
    if (i && Boolean.valueOf(paramMap.get(fw.l).toString()).booleanValue())
      a(cs.h, ai3); 
    a(cs, ai3);
    ai ai4 = new ai();
    a(paramString, cs, ai4, str);
    if (paramMap != null && paramMap.containsKey(fw.k)) {
      try {
        cv = cv.b(Integer.parseInt(paramMap.get(fw.k).toString()));
        if (!a(a(cs, ai3, ai4, cv), cv, paramcn))
          throw new WriterException("Data too big for requested version"); 
      } catch (Exception exception) {
        throw exception;
      } 
    } else {
      cv = a(paramcn, cs, ai3, ai4);
    } 
    ai ai2 = new ai();
    ai2.a(ai3);
    if (cs == cs.e) {
      i = ai4.b();
    } else {
      i = exception.length();
    } 
    a(i, cv, cs, ai2);
    ai2.a(ai4);
    cv.b b = cv.a(paramcn);
    int i = cv.c() - b.c();
    a(i, ai2);
    ai ai1 = a(ai2, cv.c(), i, b.b());
    ga ga = new ga();
    ga.a(paramcn);
    ga.a(cs);
    ga.a(cv);
    i = cv.d();
    fv fv = new fv(i, i);
    i = a(ai1, paramcn, cv, fv);
    ga.a(i);
    fz.a(ai1, paramcn, cv, i, fv);
    ga.a(fv);
    return ga;
  }
  
  static void a(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int[] paramArrayOfint1, int[] paramArrayOfint2) throws WriterException {
    if (paramInt4 < paramInt3) {
      int j = paramInt1 % paramInt3;
      int i = paramInt3 - j;
      int k = paramInt1 / paramInt3;
      int n = paramInt2 / paramInt3;
      paramInt2 = n + 1;
      int m = k - n;
      k = k + 1 - paramInt2;
      if (m == k) {
        if (paramInt3 == i + j) {
          if (paramInt1 == (n + m) * i + (paramInt2 + k) * j) {
            if (paramInt4 < i) {
              paramArrayOfint1[0] = n;
              paramArrayOfint2[0] = m;
            } else {
              paramArrayOfint1[0] = paramInt2;
              paramArrayOfint2[0] = k;
            } 
            return;
          } 
          throw new WriterException("Total bytes mismatch");
        } 
        throw new WriterException("RS blocks mismatch");
      } 
      throw new WriterException("EC bytes mismatch");
    } 
    throw new WriterException("Block ID too large");
  }
  
  static void a(int paramInt, ai paramai) throws WriterException {
    int i = paramInt * 8;
    if (paramai.a() <= i) {
      char c = Character.MIN_VALUE;
      int j;
      for (j = 0; j < 4 && paramai.a() < i; j++)
        paramai.a(false); 
      j = paramai.a() & 0x7;
      if (j > 0)
        while (j < 8) {
          paramai.a(false);
          j++;
        }  
      int k = paramai.b();
      for (j = c; j < paramInt - k; j++) {
        if ((j & 0x1) == 0) {
          c = 'ì';
        } else {
          c = '\021';
        } 
        paramai.b(c, 8);
      } 
      if (paramai.a() == i)
        return; 
      throw new WriterException("Bits size does not equal capacity");
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("data bits cannot fit in the QR Code");
    stringBuilder.append(paramai.a());
    stringBuilder.append(" > ");
    stringBuilder.append(i);
    throw new WriterException(stringBuilder.toString());
  }
  
  static void a(int paramInt, cv paramcv, cs paramcs, ai paramai) throws WriterException {
    int j = paramcs.a(paramcv);
    int i = 1 << j;
    if (paramInt < i) {
      paramai.b(paramInt, j);
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(paramInt);
    stringBuilder.append(" is bigger than ");
    stringBuilder.append(i - 1);
    throw new WriterException(stringBuilder.toString());
  }
  
  static void a(cs paramcs, ai paramai) {
    paramai.b(paramcs.a(), 4);
  }
  
  private static void a(g paramg, ai paramai) {
    paramai.b(cs.f.a(), 4);
    paramai.b(paramg.a(), 8);
  }
  
  static void a(CharSequence paramCharSequence, ai paramai) {
    int j = paramCharSequence.length();
    int i = 0;
    while (i < j) {
      int m = paramCharSequence.charAt(i) - 48;
      int k = i + 2;
      if (k < j) {
        paramai.b(m * 100 + (paramCharSequence.charAt(i + 1) - 48) * 10 + paramCharSequence.charAt(k) - 48, 10);
        i += 3;
        continue;
      } 
      if (++i < j) {
        paramai.b(m * 10 + paramCharSequence.charAt(i) - 48, 7);
        i = k;
        continue;
      } 
      paramai.b(m, 4);
    } 
  }
  
  static void a(String paramString, ai paramai) throws WriterException {
    try {
      byte[] arrayOfByte = paramString.getBytes("Shift_JIS");
      int i = arrayOfByte.length;
      byte b = 0;
      while (true) {
        int j;
        if (b < i) {
          int k = (arrayOfByte[b] & 0xFF) << 8 | arrayOfByte[b + 1] & 0xFF;
          j = 33088;
          if (k < 33088 || k > 40956)
            if (k >= 57408 && k <= 60351) {
              j = 49472;
            } else {
              j = -1;
              if (j != -1) {
                paramai.b((j >> 8) * 192 + (j & 0xFF), 13);
                b += 2;
                continue;
              } 
            }  
          j = k - j;
        } else {
          break;
        } 
        if (j != -1) {
          paramai.b((j >> 8) * 192 + (j & 0xFF), 13);
          b += 2;
        } 
      } 
      return;
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      throw new WriterException(unsupportedEncodingException);
    } 
  }
  
  static void a(String paramString1, ai paramai, String paramString2) throws WriterException {
    try {
      byte[] arrayOfByte = paramString1.getBytes(paramString2);
      int i = arrayOfByte.length;
      for (byte b = 0; b < i; b++)
        paramai.b(arrayOfByte[b], 8); 
      return;
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      throw new WriterException(unsupportedEncodingException);
    } 
  }
  
  static void a(String paramString1, cs paramcs, ai paramai, String paramString2) throws WriterException {
    StringBuilder stringBuilder;
    int i = null.a[paramcs.ordinal()];
    if (i != 1) {
      if (i != 2) {
        if (i != 3) {
          if (i == 4) {
            a(paramString1, paramai);
          } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid mode: ");
            stringBuilder.append(paramcs);
            throw new WriterException(stringBuilder.toString());
          } 
        } else {
          a((String)stringBuilder, paramai, paramString2);
        } 
      } else {
        b(stringBuilder, paramai);
      } 
    } else {
      a(stringBuilder, paramai);
    } 
  }
  
  private static boolean a(int paramInt, cv paramcv, cn paramcn) {
    boolean bool;
    if (paramcv.c() - paramcv.a(paramcn).c() >= (paramInt + 7) / 8) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private static boolean a(String paramString) {
    try {
      byte[] arrayOfByte = paramString.getBytes("Shift_JIS");
      int i = arrayOfByte.length;
      if (i % 2 != 0)
        return false; 
      for (byte b = 0; b < i; b += 2) {
        int j = arrayOfByte[b] & 0xFF;
        if ((j < 129 || j > 159) && (j < 224 || j > 235))
          return false; 
      } 
      return true;
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      return false;
    } 
  }
  
  static byte[] a(byte[] paramArrayOfbyte, int paramInt) {
    int i = paramArrayOfbyte.length;
    int[] arrayOfInt = new int[i + paramInt];
    boolean bool = false;
    byte b;
    for (b = 0; b < i; b++)
      arrayOfInt[b] = paramArrayOfbyte[b] & 0xFF; 
    (new y(l.e)).a(arrayOfInt, paramInt);
    paramArrayOfbyte = new byte[paramInt];
    for (b = bool; b < paramInt; b++)
      paramArrayOfbyte[b] = (byte)arrayOfInt[i + b]; 
    return paramArrayOfbyte;
  }
  
  static void b(CharSequence paramCharSequence, ai paramai) throws WriterException {
    int j = paramCharSequence.length();
    int i = 0;
    while (i < j) {
      int k = a(paramCharSequence.charAt(i));
      if (k != -1) {
        int m = i + 1;
        if (m < j) {
          m = a(paramCharSequence.charAt(m));
          if (m != -1) {
            paramai.b(k * 45 + m, 11);
            i += 2;
            continue;
          } 
          throw new WriterException();
        } 
        paramai.b(k, 6);
        i = m;
        continue;
      } 
      throw new WriterException();
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fx.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */