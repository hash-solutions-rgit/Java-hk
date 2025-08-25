package com.huawei.hms.scankit.p;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

final class aq {
  private static final char[] a = new char[] { 
      '*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', 
      '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 
      'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 
      'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z' };
  
  private static final char[] b;
  
  private static final char[] c = new char[] { 
      '*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', 
      '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 
      'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 
      'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z' };
  
  private static final char[] d;
  
  private static final char[] e = new char[] { 
      '`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 
      'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 
      'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', 
      '~', '' };
  
  private static int a(int paramInt1, int paramInt2) {
    paramInt1 -= paramInt2 * 149 % 255 + 1;
    if (paramInt1 < 0)
      paramInt1 += 256; 
    return paramInt1;
  }
  
  private static a a(ak paramak, StringBuilder paramStringBuilder1, StringBuilder paramStringBuilder2) throws e {
    boolean bool = false;
    while (true) {
      int i = paramak.a(8);
      if (i != 0) {
        boolean bool1;
        if (i <= 128) {
          bool1 = i;
          if (bool)
            bool1 = i + 128; 
          paramStringBuilder1.append((char)(bool1 - 1));
          return a.b;
        } 
        if (i == 129)
          return a.a; 
        if (i <= 229) {
          bool1 = i - 130;
          if (bool1 < 10)
            paramStringBuilder1.append('0'); 
          paramStringBuilder1.append(bool1);
          bool1 = bool;
        } else {
          bool1 = bool;
          switch (i) {
            default:
              if (i == 254) {
                if (paramak.c() == 0) {
                  bool1 = bool;
                  break;
                } 
                continue;
              } 
              throw e.a("AIScanException");
            case 240:
              return a.f;
            case 239:
              return a.d;
            case 238:
              return a.e;
            case 237:
              paramStringBuilder1.append("[)>\03606\035");
              paramStringBuilder2.insert(0, "\036\004");
              bool1 = bool;
              break;
            case 236:
              paramStringBuilder1.append("[)>\03605\035");
              paramStringBuilder2.insert(0, "\036\004");
              bool1 = bool;
              break;
            case 235:
              bool1 = true;
              break;
            case 232:
              paramStringBuilder1.append('\035');
              bool1 = bool;
              break;
            case 231:
              return a.g;
            case 230:
              return a.c;
            case 233:
            case 234:
            case 241:
              break;
          } 
        } 
        bool = bool1;
        if (paramak.c() <= 0)
          return a.b; 
        continue;
      } 
      throw e.a("AIScanException");
    } 
  }
  
  static i a(byte[] paramArrayOfbyte, Map<h, ?> paramMap) throws e {
    ak ak = new ak(paramArrayOfbyte);
    StringBuilder stringBuilder1 = new StringBuilder(100);
    byte b = 0;
    StringBuilder stringBuilder2 = new StringBuilder(0);
    ArrayList<byte[]> arrayList = new ArrayList(1);
    a a = a.b;
    do {
      if (a == a.b) {
        a = a(ak, stringBuilder1, stringBuilder2);
      } else {
        int j = null.a[a.ordinal()];
        if (j != 1) {
          if (j != 2) {
            if (j != 3) {
              if (j != 4) {
                if (j == 5) {
                  a(ak, stringBuilder1, (Collection<byte[]>)arrayList);
                } else {
                  throw e.a("AIScanException");
                } 
              } else {
                d(ak, stringBuilder1);
              } 
            } else {
              c(ak, stringBuilder1);
            } 
          } else {
            b(ak, stringBuilder1);
          } 
        } else {
          a(ak, stringBuilder1);
        } 
        a = a.b;
      } 
    } while (a != a.a && ak.c() > 0);
    if (stringBuilder2.length() > 0)
      stringBuilder1.append(stringBuilder2); 
    int i = stringBuilder1.length();
    byte[] arrayOfByte = new byte[i];
    while (b < i) {
      arrayOfByte[b] = (byte)stringBuilder1.charAt(b);
      b++;
    } 
    String str = ac.a(arrayOfByte, paramMap);
    try {
      String str1 = new String(arrayOfByte, str);
      ArrayList<byte[]> arrayList1 = arrayList;
      if (arrayList.isEmpty())
        arrayList1 = null; 
      return new i(paramArrayOfbyte, str1, (List<byte[]>)arrayList1, null);
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      throw e.a();
    } 
  }
  
  private static void a(int paramInt1, int paramInt2, int[] paramArrayOfint) {
    paramInt1 = (paramInt1 << 8) + paramInt2 - 1;
    paramInt2 = paramInt1 / 1600;
    paramArrayOfint[0] = paramInt2;
    paramInt1 -= paramInt2 * 1600;
    paramInt2 = paramInt1 / 40;
    paramArrayOfint[1] = paramInt2;
    paramArrayOfint[2] = paramInt1 - paramInt2 * 40;
  }
  
  private static void a(ak paramak, StringBuilder paramStringBuilder) throws e {
    int[] arrayOfInt = new int[3];
    boolean bool = false;
    int i = 0;
    do {
      if (paramak.c() == 8)
        return; 
      int j = paramak.a(8);
      if (j == 254)
        return; 
      a(j, paramak.a(8), arrayOfInt);
      j = 0;
      while (true) {
        if (j < 3) {
          int k = arrayOfInt[j];
          if (i) {
            if (i != 1) {
              if (i != 2) {
                if (i == 3) {
                  if (bool) {
                    paramStringBuilder.append((char)(k + 224));
                  } else {
                    paramStringBuilder.append((char)(k + 96));
                    i = 0;
                  } 
                } else {
                  throw e.a("AIScanException");
                } 
              } else {
                char[] arrayOfChar = b;
                if (k < arrayOfChar.length) {
                  char c = arrayOfChar[k];
                  if (bool) {
                    paramStringBuilder.append((char)(c + 128));
                  } else {
                    paramStringBuilder.append(c);
                    i = 0;
                  } 
                } else {
                  if (k != 27) {
                    if (k == 30) {
                      bool = true;
                    } else {
                      throw e.a("AIScanException");
                    } 
                  } else {
                    paramStringBuilder.append('\035');
                  } 
                  i = 0;
                } 
              } 
            } else if (bool) {
              paramStringBuilder.append((char)(k + 128));
            } else {
              paramStringBuilder.append((char)k);
              i = 0;
            } 
            bool = false;
          } else {
            if (k < 3) {
              i = k + 1;
            } else {
              char[] arrayOfChar = a;
              if (k < arrayOfChar.length) {
                char c = arrayOfChar[k];
                if (bool) {
                  paramStringBuilder.append((char)(c + 128));
                  bool = false;
                } else {
                  paramStringBuilder.append(c);
                } 
              } else {
                throw e.a("AIScanException");
              } 
            } 
            j++;
          } 
        } else {
          break;
        } 
        i = 0;
      } 
    } while (paramak.c() > 0);
  }
  
  private static void a(ak paramak, StringBuilder paramStringBuilder, Collection<byte[]> paramCollection) throws e {
    int i = paramak.b() + 1;
    int k = paramak.a(8);
    int j = i + 1;
    i = a(k, i);
    if (i == 0) {
      i = paramak.c() / 8;
    } else if (i >= 250) {
      i = (i - 249) * 250 + a(paramak.a(8), j);
      j++;
    } 
    if (i >= 0) {
      byte[] arrayOfByte = new byte[i];
      k = 0;
      while (k < i) {
        if (paramak.c() >= 8) {
          arrayOfByte[k] = (byte)a(paramak.a(8), j);
          k++;
          j++;
          continue;
        } 
        throw e.a("AIScanException");
      } 
      paramCollection.add(arrayOfByte);
      try {
        String str = new String();
        this(arrayOfByte, "ISO8859_1");
        paramStringBuilder.append(str);
        return;
      } catch (UnsupportedEncodingException unsupportedEncodingException) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Platform does not support required encoding: ");
        stringBuilder.append(unsupportedEncodingException);
        throw new IllegalStateException(stringBuilder.toString());
      } 
    } 
    throw e.a("AIScanException");
  }
  
  private static void b(ak paramak, StringBuilder paramStringBuilder) throws e {
    int[] arrayOfInt = new int[3];
    boolean bool = false;
    int i = 0;
    do {
      if (paramak.c() == 8)
        return; 
      int j = paramak.a(8);
      if (j == 254)
        return; 
      a(j, paramak.a(8), arrayOfInt);
      j = 0;
      while (true) {
        if (j < 3) {
          int k = arrayOfInt[j];
          if (i) {
            if (i != 1) {
              if (i != 2) {
                if (i == 3) {
                  char[] arrayOfChar = e;
                  if (k < arrayOfChar.length) {
                    char c = arrayOfChar[k];
                    if (bool) {
                      paramStringBuilder.append((char)(c + 128));
                    } else {
                      paramStringBuilder.append(c);
                      i = 0;
                    } 
                  } else {
                    throw e.a("AIScanException");
                  } 
                } else {
                  throw e.a("AIScanException");
                } 
              } else {
                char[] arrayOfChar = d;
                if (k < arrayOfChar.length) {
                  char c = arrayOfChar[k];
                  if (bool) {
                    paramStringBuilder.append((char)(c + 128));
                  } else {
                    paramStringBuilder.append(c);
                    i = 0;
                  } 
                } else {
                  if (k != 27) {
                    if (k == 30) {
                      bool = true;
                    } else {
                      throw e.a("AIScanException");
                    } 
                  } else {
                    paramStringBuilder.append('\035');
                  } 
                  i = 0;
                } 
              } 
            } else if (bool) {
              paramStringBuilder.append((char)(k + 128));
            } else {
              paramStringBuilder.append((char)k);
              i = 0;
            } 
            bool = false;
          } else {
            if (k < 3) {
              i = k + 1;
            } else {
              char[] arrayOfChar = c;
              if (k < arrayOfChar.length) {
                char c = arrayOfChar[k];
                if (bool) {
                  paramStringBuilder.append((char)(c + 128));
                  bool = false;
                } else {
                  paramStringBuilder.append(c);
                } 
              } else {
                throw e.a("AIScanException");
              } 
            } 
            j++;
          } 
        } else {
          break;
        } 
        i = 0;
      } 
    } while (paramak.c() > 0);
  }
  
  private static void c(ak paramak, StringBuilder paramStringBuilder) throws e {
    int[] arrayOfInt = new int[3];
    do {
      if (paramak.c() == 8)
        return; 
      int i = paramak.a(8);
      if (i == 254)
        return; 
      a(i, paramak.a(8), arrayOfInt);
      for (i = 0; i < 3; i++) {
        int j = arrayOfInt[i];
        if (j != 0) {
          if (j != 1) {
            if (j != 2) {
              if (j != 3) {
                if (j < 14) {
                  paramStringBuilder.append((char)(j + 44));
                } else if (j < 40) {
                  paramStringBuilder.append((char)(j + 51));
                } else {
                  throw e.a("AIScanException");
                } 
              } else {
                paramStringBuilder.append(' ');
              } 
            } else {
              paramStringBuilder.append('>');
            } 
          } else {
            paramStringBuilder.append('*');
          } 
        } else {
          paramStringBuilder.append('\r');
        } 
      } 
    } while (paramak.c() > 0);
  }
  
  private static void d(ak paramak, StringBuilder paramStringBuilder) {
    do {
      if (paramak.c() <= 16)
        return; 
      for (int i = 0; i < 4; i++) {
        int k = paramak.a(6);
        if (k == 31) {
          i = 8 - paramak.a();
          if (i != 8)
            paramak.a(i); 
          return;
        } 
        int j = k;
        if ((k & 0x20) == 0)
          j = k | 0x40; 
        paramStringBuilder.append((char)j);
      } 
    } while (paramak.c() > 0);
  }
  
  static {
    char[] arrayOfChar = new char[27];
    arrayOfChar[0] = '!';
    arrayOfChar[1] = '"';
    arrayOfChar[2] = '#';
    arrayOfChar[3] = '$';
    arrayOfChar[4] = '%';
    arrayOfChar[5] = '&';
    arrayOfChar[6] = '\'';
    arrayOfChar[7] = '(';
    arrayOfChar[8] = ')';
    arrayOfChar[9] = '*';
    arrayOfChar[10] = '+';
    arrayOfChar[11] = ',';
    arrayOfChar[12] = '-';
    arrayOfChar[13] = '.';
    arrayOfChar[14] = '/';
    arrayOfChar[15] = ':';
    arrayOfChar[16] = ';';
    arrayOfChar[17] = '<';
    arrayOfChar[18] = '=';
    arrayOfChar[19] = '>';
    arrayOfChar[20] = '?';
    arrayOfChar[21] = '@';
    arrayOfChar[22] = '[';
    arrayOfChar[23] = '\\';
    arrayOfChar[24] = ']';
    arrayOfChar[25] = '^';
    arrayOfChar[26] = '_';
    b = arrayOfChar;
  }
  
  static {
    d = arrayOfChar;
  }
  
  private enum a {
    a, b, c, d, e, f, g;
    
    private static final a[] h;
    
    static {
      a a6 = new a("PAD_ENCODE", 0);
      a = a6;
      a a3 = new a("ASCII_ENCODE", 1);
      b = a3;
      a a7 = new a("C40_ENCODE", 2);
      c = a7;
      a a1 = new a("TEXT_ENCODE", 3);
      d = a1;
      a a2 = new a("ANSIX12_ENCODE", 4);
      e = a2;
      a a5 = new a("EDIFACT_ENCODE", 5);
      f = a5;
      a a4 = new a("BASE256_ENCODE", 6);
      g = a4;
      h = new a[] { a6, a3, a7, a1, a2, a5, a4 };
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\aq.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */