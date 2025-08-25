package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.util.a;
import com.huawei.hms.scankit.util.b;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

final class fs {
  private static final byte[] a = new byte[] { 
      48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 
      38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 
      43, 37, 42, 61, 94, 0, 32, 0, 0, 0 };
  
  private static final byte[] b = new byte[] { 
      59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 
      33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 
      34, 124, 42, 40, 41, 63, 123, 125, 39, 0 };
  
  private static final byte[] c;
  
  private static final byte[] d = new byte[128];
  
  private static final Charset e = StandardCharsets.ISO_8859_1;
  
  static {
    Arrays.fill(arrayOfByte, (byte)-1);
    byte b2 = 0;
    byte b1 = 0;
    while (true) {
      arrayOfByte = a;
      if (b1 < arrayOfByte.length) {
        byte b = arrayOfByte[b1];
        if (b > 0)
          c[b] = (byte)b1; 
        b1++;
        continue;
      } 
      Arrays.fill(d, (byte)-1);
      b1 = b2;
      while (true) {
        arrayOfByte = b;
        if (b1 < arrayOfByte.length) {
          b2 = arrayOfByte[b1];
          if (b2 > 0)
            d[b2] = (byte)b1; 
          b1++;
          continue;
        } 
        break;
      } 
      return;
    } 
  }
  
  private static int a(CharSequence paramCharSequence, int paramInt) {
    int k = paramCharSequence.length();
    int i = 0;
    int j = 0;
    if (paramInt < k) {
      char c = paramCharSequence.charAt(paramInt);
      int m = paramInt;
      paramInt = j;
      while (true) {
        i = paramInt;
        if (a(c)) {
          i = paramInt;
          if (m < k) {
            j = paramInt + 1;
            i = m + 1;
            paramInt = j;
            m = i;
            if (i < k) {
              c = paramCharSequence.charAt(i);
              paramInt = j;
              m = i;
            } 
            continue;
          } 
        } 
        break;
      } 
    } 
    return i;
  }
  
  private static int a(CharSequence paramCharSequence, int paramInt1, int paramInt2, StringBuilder paramStringBuilder, int paramInt3) {
    StringBuilder stringBuilder = new StringBuilder(paramInt2);
    for (int i = 0;; i = j) {
      int j = paramInt1 + i;
      char c = paramCharSequence.charAt(j);
      if (paramInt3 != 0) {
        if (paramInt3 != 1) {
          if (paramInt3 != 2) {
            if (e(c)) {
              stringBuilder.append((char)d[c]);
            } else {
              stringBuilder.append('\035');
              paramInt3 = 0;
            } 
          } else if (d(c)) {
            stringBuilder.append((char)c[c]);
          } else {
            if (b(c)) {
              stringBuilder.append('\034');
            } else {
              if (c(c)) {
                stringBuilder.append('\033');
              } else {
                if (++j < paramInt2 && e(paramCharSequence.charAt(j))) {
                  paramInt3 = 3;
                  stringBuilder.append('\031');
                  continue;
                } 
                stringBuilder.append('\035');
                stringBuilder.append((char)d[c]);
                j = i + 1;
                i = j;
              } 
              paramInt3 = 1;
            } 
            paramInt3 = 0;
          } 
        } else if (c(c)) {
          if (c == ' ') {
            stringBuilder.append('\032');
          } else {
            stringBuilder.append((char)(c - 97));
          } 
        } else if (b(c)) {
          stringBuilder.append('\033');
          stringBuilder.append((char)(c - 65));
        } else {
          if (d(c)) {
            stringBuilder.append('\034');
          } else {
            stringBuilder.append('\035');
            stringBuilder.append((char)d[c]);
            j = i + 1;
            i = j;
          } 
          paramInt3 = 2;
        } 
      } else if (b(c)) {
        if (c == ' ') {
          stringBuilder.append('\032');
        } else {
          stringBuilder.append((char)(c - 65));
        } 
      } else {
        if (c(c)) {
          stringBuilder.append('\033');
        } else {
          if (d(c)) {
            stringBuilder.append('\034');
          } else {
            stringBuilder.append('\035');
            stringBuilder.append((char)d[c]);
            j = i + 1;
            i = j;
          } 
          paramInt3 = 2;
        } 
        paramInt3 = 1;
      } 
      j = i + 1;
    } 
  }
  
  private static int a(String paramString, int paramInt, Charset paramCharset) throws WriterException {
    CharsetEncoder charsetEncoder = paramCharset.newEncoder();
    int j = paramString.length();
    int i = paramInt;
    while (i < j) {
      int k;
      char c = paramString.charAt(i);
      byte b = 0;
      while (true) {
        k = b;
        if (b < 13) {
          k = b;
          if (a(c)) {
            k = i + ++b;
            if (k >= j) {
              k = b;
              break;
            } 
            c = paramString.charAt(k);
            continue;
          } 
        } 
        break;
      } 
      if (k >= 13)
        return i - paramInt; 
      c = paramString.charAt(i);
      if (charsetEncoder.canEncode(c)) {
        i++;
        continue;
      } 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("Non-encodable character detected: ");
      stringBuilder.append(c);
      stringBuilder.append(" (Unicode: ");
      stringBuilder.append(c);
      stringBuilder.append(')');
      throw new WriterException(stringBuilder.toString());
    } 
    return i - paramInt;
  }
  
  static String a(String paramString, fo paramfo, Charset paramCharset) throws WriterException {
    byte[] arrayOfByte;
    Charset charset;
    StringBuilder stringBuilder = new StringBuilder(paramString.length());
    if (paramCharset == null) {
      charset = e;
    } else if (!e.equals(paramCharset)) {
      g g = g.a(paramCharset.name());
      charset = paramCharset;
      if (g != null) {
        a(g.a(), stringBuilder);
        charset = paramCharset;
      } 
    } else {
      a.a("PDF417", "else");
      charset = paramCharset;
    } 
    int j = paramString.length();
    int i = null.a[paramfo.ordinal()];
    if (i != 1) {
      if (i != 2) {
        if (i != 3) {
          int m = 0;
          i = 0;
          int k = i;
          while (m < j) {
            int n = a(paramString, m);
            if (n >= 13) {
              stringBuilder.append('Ά');
              a(paramString, m, n, stringBuilder);
              m += n;
              i = 0;
              k = 2;
              continue;
            } 
            int i1 = b(paramString, m);
            if (i1 >= 5 || n == j) {
              n = k;
              if (k != 0) {
                stringBuilder.append('΄');
                i = 0;
                n = 0;
              } 
              i = a(paramString, m, i1, stringBuilder, i);
              m += i1;
              k = n;
              continue;
            } 
            i1 = a(paramString, m, charset);
            n = i1;
            if (i1 == 0)
              n = 1; 
            n += m;
            byte[] arrayOfByte1 = paramString.substring(m, n).getBytes(charset);
            if (arrayOfByte1.length == 1 && k == 0) {
              a(arrayOfByte1, 0, 1, 0, stringBuilder);
            } else {
              a(arrayOfByte1, 0, arrayOfByte1.length, k, stringBuilder);
              k = 1;
              i = 0;
            } 
            m = n;
          } 
        } else {
          stringBuilder.append('Ά');
          a(paramString, 0, j, stringBuilder);
        } 
      } else {
        arrayOfByte = paramString.getBytes(charset);
        a(arrayOfByte, 0, arrayOfByte.length, 1, stringBuilder);
      } 
    } else {
      a((CharSequence)arrayOfByte, 0, j, stringBuilder, 0);
    } 
    return stringBuilder.toString();
  }
  
  private static void a(int paramInt, StringBuilder paramStringBuilder) throws WriterException {
    if (paramInt >= 0 && paramInt < 900) {
      paramStringBuilder.append('Ο');
      paramStringBuilder.append((char)paramInt);
    } else if (paramInt < 810900) {
      paramStringBuilder.append('Ξ');
      paramStringBuilder.append((char)(paramInt / 900 - 1));
      paramStringBuilder.append((char)(paramInt % 900));
    } else {
      if (paramInt < 811800) {
        paramStringBuilder.append('Ν');
        paramStringBuilder.append((char)(810900 - paramInt));
        return;
      } 
      paramStringBuilder = new StringBuilder();
      paramStringBuilder.append("ECI number not in valid range from 0..811799, but was ");
      paramStringBuilder.append(paramInt);
      throw new WriterException(paramStringBuilder.toString());
    } 
  }
  
  private static void a(String paramString, int paramInt1, int paramInt2, StringBuilder paramStringBuilder) {
    StringBuilder stringBuilder = new StringBuilder(paramInt2 / 3 + 1);
    BigInteger bigInteger2 = BigInteger.valueOf(900L);
    BigInteger bigInteger1 = BigInteger.valueOf(0L);
    int i;
    for (i = 0; i < paramInt2; i += k) {
      stringBuilder.setLength(0);
      int k = Math.min(44, paramInt2 - i);
      if (paramString.length() > 0) {
        BigInteger bigInteger4;
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append('1');
        int m = paramInt1 + i;
        stringBuilder1.append(paramString.substring(m, m + k));
        BigInteger bigInteger3 = new BigInteger(stringBuilder1.toString());
        do {
          stringBuilder.append((char)bigInteger3.mod(bigInteger2).intValue());
          bigInteger4 = bigInteger3.divide(bigInteger2);
          bigInteger3 = bigInteger4;
        } while (!bigInteger4.equals(bigInteger1));
      } 
      for (int j = stringBuilder.length() - 1; j >= 0; j--)
        paramStringBuilder.append(stringBuilder.charAt(j)); 
    } 
  }
  
  private static void a(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, StringBuilder paramStringBuilder) {
    int i;
    if (paramInt2 == 1 && paramInt3 == 0) {
      paramStringBuilder.append('Α');
    } else if (paramInt2 % 6 == 0) {
      paramStringBuilder.append('Μ');
    } else {
      paramStringBuilder.append('΅');
    } 
    if (paramInt2 >= 6) {
      char[] arrayOfChar = new char[5];
      paramInt3 = paramInt1;
      while (true) {
        i = paramInt3;
        if (paramInt1 + paramInt2 - paramInt3 >= 6) {
          byte b1;
          long l2;
          long l1 = 0L;
          byte b2 = 0;
          i = 0;
          while (true) {
            l2 = l1;
            b1 = b2;
            if (i < 6) {
              l1 = (l1 << 8L) + (paramArrayOfbyte[paramInt3 + i] & 0xFF);
              i++;
              continue;
            } 
            break;
          } 
          while (b1 < 5) {
            arrayOfChar[b1] = (char)(int)(l2 % 900L);
            l2 /= 900L;
            b1++;
          } 
          for (i = 4; i >= 0; i--)
            paramStringBuilder.append(arrayOfChar[i]); 
          paramInt3 += 6;
          continue;
        } 
        break;
      } 
    } else {
      i = paramInt1;
    } 
    while (i < paramInt1 + paramInt2) {
      paramStringBuilder.append((char)(paramArrayOfbyte[i] & 0xFF));
      i++;
    } 
  }
  
  private static boolean a(char paramChar) {
    boolean bool;
    if (paramChar >= '0' && paramChar <= '9') {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private static int b(CharSequence paramCharSequence, int paramInt) {
    int j;
    int k = paramCharSequence.length();
    int i = paramInt;
    while (true) {
      j = i;
      if (i < k) {
        char c = paramCharSequence.charAt(i);
        j = 0;
        while (j < 13 && a(c) && i < k) {
          int n = j + 1;
          int m = i + 1;
          i = m;
          j = n;
          if (m < k) {
            c = paramCharSequence.charAt(m);
            i = m;
            j = n;
          } 
        } 
        if (j >= 13)
          return i - paramInt - j; 
        if (j > 0)
          continue; 
        if (!f(paramCharSequence.charAt(i))) {
          j = i;
          break;
        } 
        i++;
        continue;
      } 
      break;
    } 
    return j - paramInt;
  }
  
  private static boolean b(char paramChar) {
    return (paramChar == ' ' || (paramChar >= 'A' && paramChar <= 'Z'));
  }
  
  private static boolean c(char paramChar) {
    return (paramChar == ' ' || (paramChar >= 'a' && paramChar <= 'z'));
  }
  
  private static boolean d(char paramChar) {
    try {
      byte[] arrayOfByte = c;
      if (b.a(arrayOfByte, paramChar)) {
        boolean bool;
        if (arrayOfByte[paramChar] != -1) {
          bool = true;
        } else {
          bool = false;
        } 
        return bool;
      } 
      ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
      this();
      throw arrayIndexOutOfBoundsException;
    } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
      throw arrayIndexOutOfBoundsException;
    } 
  }
  
  private static boolean e(char paramChar) {
    try {
      if (b.a(c, paramChar)) {
        boolean bool;
        if (d[paramChar] != -1) {
          bool = true;
        } else {
          bool = false;
        } 
        return bool;
      } 
      ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
      this();
      throw arrayIndexOutOfBoundsException;
    } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
      throw arrayIndexOutOfBoundsException;
    } 
  }
  
  private static boolean f(char paramChar) {
    return (paramChar == '\t' || paramChar == '\n' || paramChar == '\r' || (paramChar >= ' ' && paramChar <= '~'));
  }
  
  static {
    byte[] arrayOfByte = new byte[128];
    c = arrayOfByte;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fs.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */