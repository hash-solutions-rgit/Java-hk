package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;
import java.util.Arrays;

public final class ev {
  private static char a(char paramChar, int paramInt) {
    int i = paramChar + paramInt * 149 % 253 + 1;
    if (i > 254)
      i -= 254; 
    return (char)i;
  }
  
  public static int a(CharSequence paramCharSequence, int paramInt) {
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
            i = paramInt + 1;
            j = m + 1;
            paramInt = i;
            m = j;
            if (j < k) {
              c = paramCharSequence.charAt(j);
              paramInt = i;
              m = j;
            } 
            continue;
          } 
        } 
        break;
      } 
    } 
    return i;
  }
  
  static int a(CharSequence paramCharSequence, int paramInt1, int paramInt2) {
    float[] arrayOfFloat;
    if (paramInt1 >= paramCharSequence.length())
      return paramInt2; 
    if (paramInt2 == 0) {
      arrayOfFloat = new float[6];
      arrayOfFloat[0] = 0.0F;
      arrayOfFloat[1] = 1.0F;
      arrayOfFloat[2] = 1.0F;
      arrayOfFloat[3] = 1.0F;
      arrayOfFloat[4] = 1.0F;
      arrayOfFloat[5] = 1.25F;
    } else {
      arrayOfFloat = new float[6];
      arrayOfFloat[0] = 1.0F;
      arrayOfFloat[1] = 2.0F;
      arrayOfFloat[2] = 2.0F;
      arrayOfFloat[3] = 2.0F;
      arrayOfFloat[4] = 2.0F;
      arrayOfFloat[5] = 2.25F;
      arrayOfFloat[paramInt2] = 0.0F;
    } 
    paramInt2 = 0;
    while (true) {
      int i = paramInt1 + paramInt2;
      if (i == paramCharSequence.length()) {
        byte[] arrayOfByte = new byte[6];
        int[] arrayOfInt = new int[6];
        paramInt2 = a(arrayOfFloat, arrayOfInt, 2147483647, arrayOfByte);
        paramInt1 = a(arrayOfByte);
        try {
          if (b.a(arrayOfInt, 0) && arrayOfInt[0] == paramInt2)
            return 0; 
          if (paramInt1 == 1 && b.a(arrayOfByte, 5) && arrayOfByte[5] > 0)
            return 5; 
          if (paramInt1 == 1 && b.a(arrayOfByte, 4) && arrayOfByte[4] > 0)
            return 4; 
          if (paramInt1 == 1 && b.a(arrayOfByte, 2) && arrayOfByte[2] > 0)
            return 2; 
          if (paramInt1 == 1 && b.a(arrayOfByte, 3)) {
            paramInt1 = arrayOfByte[3];
            if (paramInt1 > 0)
              return 3; 
          } 
          return 1;
        } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
          throw arrayIndexOutOfBoundsException;
        } 
      } 
      char c = arrayIndexOutOfBoundsException.charAt(i);
      i = paramInt2 + 1;
      if (a(c)) {
        arrayOfFloat[0] = arrayOfFloat[0] + 0.5F;
      } else if (b(c)) {
        arrayOfFloat[0] = (float)Math.ceil(arrayOfFloat[0]);
        arrayOfFloat[0] = arrayOfFloat[0] + 2.0F;
      } else {
        arrayOfFloat[0] = (float)Math.ceil(arrayOfFloat[0]);
        arrayOfFloat[0] = arrayOfFloat[0] + 1.0F;
      } 
      if (1 < arrayOfFloat.length)
        if (d(c)) {
          arrayOfFloat[1] = arrayOfFloat[1] + 0.6666667F;
        } else if (b(c)) {
          arrayOfFloat[1] = arrayOfFloat[1] + 2.6666667F;
        } else {
          arrayOfFloat[1] = arrayOfFloat[1] + 1.3333334F;
        }  
      if (2 < arrayOfFloat.length)
        if (e(c)) {
          arrayOfFloat[2] = arrayOfFloat[2] + 0.6666667F;
        } else if (b(c)) {
          arrayOfFloat[2] = arrayOfFloat[2] + 2.6666667F;
        } else {
          arrayOfFloat[2] = arrayOfFloat[2] + 1.3333334F;
        }  
      if (3 < arrayOfFloat.length)
        if (f(c)) {
          arrayOfFloat[3] = arrayOfFloat[3] + 0.6666667F;
        } else if (b(c)) {
          arrayOfFloat[3] = arrayOfFloat[3] + 4.3333335F;
        } else {
          arrayOfFloat[3] = arrayOfFloat[3] + 3.3333333F;
        }  
      if (4 < arrayOfFloat.length)
        if (h(c)) {
          arrayOfFloat[4] = arrayOfFloat[4] + 0.75F;
        } else if (b(c)) {
          arrayOfFloat[4] = arrayOfFloat[4] + 4.25F;
        } else {
          arrayOfFloat[4] = arrayOfFloat[4] + 3.25F;
        }  
      if (5 < arrayOfFloat.length)
        if (i(c)) {
          arrayOfFloat[5] = arrayOfFloat[5] + 4.0F;
        } else {
          arrayOfFloat[5] = arrayOfFloat[5] + 1.0F;
        }  
      paramInt2 = i;
      if (i >= 4) {
        int[] arrayOfInt = new int[6];
        byte[] arrayOfByte = new byte[6];
        a(arrayOfFloat, arrayOfInt, 2147483647, arrayOfByte);
        paramInt2 = a(arrayOfByte);
        if (arrayOfInt[0] < arrayOfInt[5] && arrayOfInt[0] < arrayOfInt[1] && arrayOfInt[0] < arrayOfInt[2] && arrayOfInt[0] < arrayOfInt[3] && arrayOfInt[0] < arrayOfInt[4])
          return 0; 
        if (arrayOfInt[5] < arrayOfInt[0] || arrayOfByte[1] + arrayOfByte[2] + arrayOfByte[3] + arrayOfByte[4] == 0)
          break; 
        if (paramInt2 == 1 && arrayOfByte[4] > 0)
          return 4; 
        if (paramInt2 == 1 && arrayOfByte[2] > 0)
          return 2; 
        if (paramInt2 == 1 && arrayOfByte[3] > 0)
          return 3; 
        paramInt2 = i;
        if (arrayOfInt[1] + 1 < arrayOfInt[0]) {
          paramInt2 = i;
          if (arrayOfInt[1] + 1 < arrayOfInt[5]) {
            paramInt2 = i;
            if (arrayOfInt[1] + 1 < arrayOfInt[4]) {
              paramInt2 = i;
              if (arrayOfInt[1] + 1 < arrayOfInt[2]) {
                if (arrayOfInt[1] < arrayOfInt[3])
                  return 1; 
                paramInt2 = i;
                if (arrayOfInt[1] == arrayOfInt[3]) {
                  paramInt1 = paramInt1 + i + 1;
                  try {
                    while (paramInt1 < arrayIndexOutOfBoundsException.length()) {
                      c = arrayIndexOutOfBoundsException.charAt(paramInt1);
                      if (g(c))
                        return 3; 
                      boolean bool = f(c);
                      if (!bool)
                        break; 
                      paramInt1++;
                    } 
                    return 1;
                  } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException1) {
                    throw arrayIndexOutOfBoundsException1;
                  } 
                } 
              } 
            } 
          } 
        } 
      } 
    } 
    return 5;
  }
  
  private static int a(byte[] paramArrayOfbyte) {
    byte b = 0;
    int i = 0;
    while (b < 6) {
      i += paramArrayOfbyte[b];
      b++;
    } 
    return i;
  }
  
  private static int a(float[] paramArrayOffloat, int[] paramArrayOfint, int paramInt, byte[] paramArrayOfbyte) {
    Arrays.fill(paramArrayOfbyte, (byte)0);
    byte b = 0;
    while (b < 6) {
      paramArrayOfint[b] = (int)Math.ceil(paramArrayOffloat[b]);
      int j = paramArrayOfint[b];
      int i = paramInt;
      if (paramInt > j) {
        Arrays.fill(paramArrayOfbyte, (byte)0);
        i = j;
      } 
      if (i == j)
        paramArrayOfbyte[b] = (byte)(paramArrayOfbyte[b] + 1); 
      b++;
      paramInt = i;
    } 
    return paramInt;
  }
  
  public static String a(String paramString, ex paramex, ea paramea1, ea paramea2) {
    int i;
    em em = new em();
    int j = 0;
    eo eo = new eo();
    ey ey = new ey();
    ez ez = new ez();
    er er = new er();
    en en = new en();
    et et = new et(paramString);
    et.a(paramex);
    et.a(paramea1, paramea2);
    if (paramString.startsWith("[)>\03605\035") && paramString.endsWith("\036\004")) {
      et.a('ì');
      et.a(2);
      et.a += 7;
      i = j;
    } else {
      i = j;
      if (paramString.startsWith("[)>\03606\035")) {
        i = j;
        if (paramString.endsWith("\036\004")) {
          et.a('í');
          et.a(2);
          et.a += 7;
          i = j;
        } 
      } 
    } 
    while (et.g()) {
      if (i && i < 6) {
        (new es[6])[0] = em;
        (new es[6])[1] = eo;
        (new es[6])[2] = ey;
        (new es[6])[3] = ez;
        (new es[6])[4] = er;
        (new es[6])[5] = en;
        (new es[6])[i].a(et);
      } 
      if (et.e() >= 0) {
        i = et.e();
        et.f();
      } 
    } 
    j = et.d();
    et.j();
    int k = et.i().f();
    if (j < k && i != 0 && i != 5 && i != 4)
      et.a('þ'); 
    StringBuilder stringBuilder = et.c();
    if (stringBuilder.length() < k)
      stringBuilder.append(''); 
    while (stringBuilder.length() < k)
      stringBuilder.append(a('', stringBuilder.length() + 1)); 
    return et.c().toString();
  }
  
  static boolean a(char paramChar) {
    boolean bool;
    if (paramChar >= '0' && paramChar <= '9') {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  static boolean b(char paramChar) {
    boolean bool;
    if (paramChar >= '' && paramChar <= 'ÿ') {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  static void c(char paramChar) {
    String str1 = Integer.toHexString(paramChar);
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("0000".substring(0, 4 - str1.length()));
    stringBuilder.append(str1);
    String str2 = stringBuilder.toString();
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      stringBuilder = new StringBuilder();
      this();
      stringBuilder.append("Illegal character: ");
      stringBuilder.append(paramChar);
      stringBuilder.append(" (0x");
      stringBuilder.append(str2);
      stringBuilder.append(')');
      this(stringBuilder.toString());
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  private static boolean d(char paramChar) {
    return (paramChar == ' ' || (paramChar >= '0' && paramChar <= '9') || (paramChar >= 'A' && paramChar <= 'Z'));
  }
  
  private static boolean e(char paramChar) {
    return (paramChar == ' ' || (paramChar >= '0' && paramChar <= '9') || (paramChar >= 'a' && paramChar <= 'z'));
  }
  
  private static boolean f(char paramChar) {
    return (g(paramChar) || paramChar == ' ' || (paramChar >= '0' && paramChar <= '9') || (paramChar >= 'A' && paramChar <= 'Z'));
  }
  
  private static boolean g(char paramChar) {
    return (paramChar == '\r' || paramChar == '*' || paramChar == '>');
  }
  
  private static boolean h(char paramChar) {
    boolean bool;
    if (paramChar >= ' ' && paramChar <= '^') {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private static boolean i(char paramChar) {
    return false;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ev.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */