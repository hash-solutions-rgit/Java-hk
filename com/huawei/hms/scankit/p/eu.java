package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.b;

public final class eu {
  private static final int[] a = new int[] { 
      5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 
      36, 42, 48, 56, 62, 68 };
  
  private static final int[][] b;
  
  private static final int[] c = new int[256];
  
  private static final int[] d = new int[255];
  
  static {
    while (b < 'ÿ') {
      try {
        arrayOfInt1 = d;
        if (b.a(arrayOfInt1, b))
          arrayOfInt1[b] = i; 
        arrayOfInt1 = c;
        if (b.a(arrayOfInt1, i))
          arrayOfInt1[i] = b; 
        int j = i * 2;
        i = j;
        if (j >= 256)
          i = j ^ 0x12D; 
        b++;
      } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
        throw arrayIndexOutOfBoundsException;
      } 
    } 
  }
  
  private static String a(CharSequence paramCharSequence, int paramInt) {
    return a(paramCharSequence, 0, paramCharSequence.length(), paramInt);
  }
  
  private static String a(CharSequence paramCharSequence, int paramInt1, int paramInt2, int paramInt3) {
    boolean bool = false;
    int i = 0;
    while (true) {
      int[] arrayOfInt = a;
      if (i < arrayOfInt.length) {
        if (arrayOfInt[i] == paramInt3)
          break; 
        i++;
        continue;
      } 
      i = -1;
      break;
    } 
    if (i >= 0) {
      int[] arrayOfInt = b[i];
      char[] arrayOfChar2 = new char[paramInt3];
      for (i = 0; i < paramInt3; i++)
        arrayOfChar2[i] = Character.MIN_VALUE; 
      for (i = paramInt1; i < paramInt1 + paramInt2; i++) {
        int j = paramInt3 - 1;
        int k = arrayOfChar2[j] ^ paramCharSequence.charAt(i);
        while (j > 0) {
          if (k != 0 && arrayOfInt[j] != 0) {
            char c = arrayOfChar2[j - 1];
            int[] arrayOfInt2 = d;
            int[] arrayOfInt1 = c;
            arrayOfChar2[j] = (char)(c ^ arrayOfInt2[(arrayOfInt1[k] + arrayOfInt1[arrayOfInt[j]]) % 255]);
          } else {
            arrayOfChar2[j] = arrayOfChar2[j - 1];
          } 
          j--;
        } 
        if (k != 0 && arrayOfInt[0] != 0) {
          int[] arrayOfInt1 = d;
          int[] arrayOfInt2 = c;
          arrayOfChar2[0] = (char)arrayOfInt1[(arrayOfInt2[k] + arrayOfInt2[arrayOfInt[0]]) % 255];
        } else {
          arrayOfChar2[0] = Character.MIN_VALUE;
        } 
      } 
      char[] arrayOfChar1 = new char[paramInt3];
      for (paramInt1 = bool; paramInt1 < paramInt3; paramInt1++)
        arrayOfChar1[paramInt1] = arrayOfChar2[paramInt3 - paramInt1 - 1]; 
      return String.valueOf(arrayOfChar1);
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      StringBuilder stringBuilder = new StringBuilder();
      this();
      stringBuilder.append("Illegal number of error correction codewords specified: ");
      stringBuilder.append(paramInt3);
      this(stringBuilder.toString());
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  public static String a(String paramString, ew paramew) {
    if (paramString.length() == paramew.f()) {
      StringBuilder stringBuilder = new StringBuilder(paramew.f() + paramew.g());
      stringBuilder.append(paramString);
      int i = paramew.a();
      if (i == 1) {
        stringBuilder.append(a(paramString, paramew.g()));
      } else {
        stringBuilder.setLength(stringBuilder.capacity());
        int[] arrayOfInt1 = new int[i];
        int[] arrayOfInt2 = new int[i];
        int[] arrayOfInt3 = new int[i];
        int j;
        for (j = 0; j < i; j = k) {
          int k = j + 1;
          arrayOfInt1[j] = paramew.a(k);
          arrayOfInt2[j] = paramew.b(k);
          arrayOfInt3[j] = 0;
          if (j > 0)
            arrayOfInt3[j] = arrayOfInt3[j - 1] + arrayOfInt1[j]; 
        } 
        for (j = 0; j < i; j++) {
          StringBuilder stringBuilder1 = new StringBuilder(arrayOfInt1[j]);
          int k;
          for (k = j; k < paramew.f(); k += i)
            stringBuilder1.append(paramString.charAt(k)); 
          String str = a(stringBuilder1.toString(), arrayOfInt2[j]);
          int m = j;
          for (k = 0; m < arrayOfInt2[j] * i; k++) {
            stringBuilder.setCharAt(paramew.f() + m, str.charAt(k));
            m += i;
          } 
        } 
      } 
      return stringBuilder.toString();
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("The number of codewords does not match the selected symbol");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
  
  static {
    byte b = 0;
    int i = 1;
    int[] arrayOfInt3 = { 28, 24, 185, 166, 223, 248, 116, 255, 110, 61 };
    int[] arrayOfInt4 = { 
        175, 138, 205, 12, 194, 168, 39, 245, 60, 97, 
        120 };
    int[] arrayOfInt5 = { 
        156, 97, 192, 252, 95, 9, 157, 119, 138, 45, 
        18, 186, 83, 185 };
    int[] arrayOfInt6 = { 
        83, 195, 100, 39, 188, 75, 66, 61, 241, 213, 
        109, 129, 94, 254, 225, 48, 90, 188 };
    int[] arrayOfInt7 = { 
        52, 190, 88, 205, 109, 39, 176, 21, 155, 197, 
        251, 223, 155, 21, 5, 172, 254, 124, 12, 181, 
        184, 96, 50, 193 };
    int[] arrayOfInt1 = { 
        245, 127, 242, 218, 130, 250, 162, 181, 102, 120, 
        84, 179, 220, 251, 80, 182, 229, 18, 2, 4, 
        68, 33, 101, 137, 95, 119, 115, 44, 175, 184, 
        59, 25, 225, 98, 81, 112 };
    int[] arrayOfInt2 = { 
        175, 9, 223, 238, 12, 17, 220, 208, 100, 29, 
        175, 170, 230, 192, 215, 235, 150, 159, 36, 223, 
        38, 200, 132, 54, 228, 146, 218, 234, 117, 203, 
        29, 232, 144, 238, 22, 150, 201, 117, 62, 207, 
        164, 13, 137, 245, 127, 67, 247, 28, 155, 43, 
        203, 107, 233, 53, 143, 46 };
    b = new int[][] { 
        { 228, 48, 15, 111, 62 }, { 23, 68, 144, 134, 240, 92, 254 }, arrayOfInt3, arrayOfInt4, { 
          41, 153, 158, 91, 61, 42, 142, 213, 97, 178, 
          100, 242 }, arrayOfInt5, arrayOfInt6, { 
          15, 195, 244, 9, 233, 71, 168, 2, 188, 160, 
          153, 145, 253, 79, 108, 82, 27, 174, 186, 172 }, arrayOfInt7, { 
          211, 231, 43, 97, 71, 96, 103, 174, 37, 151, 
          170, 53, 75, 34, 249, 121, 17, 138, 110, 213, 
          141, 136, 120, 151, 233, 168, 93, 255 }, 
        arrayOfInt1, { 
          77, 193, 137, 31, 19, 38, 22, 153, 247, 105, 
          122, 2, 245, 133, 242, 8, 175, 95, 100, 9, 
          167, 105, 214, 111, 57, 121, 21, 1, 253, 57, 
          54, 101, 248, 202, 69, 50, 150, 177, 226, 5, 
          9, 5 }, { 
          245, 132, 172, 223, 96, 32, 117, 22, 238, 133, 
          238, 231, 205, 188, 237, 87, 191, 106, 16, 147, 
          118, 23, 37, 90, 170, 205, 131, 88, 120, 100, 
          66, 138, 186, 240, 82, 44, 176, 87, 187, 147, 
          160, 175, 69, 213, 92, 253, 225, 19 }, arrayOfInt2, { 
          242, 93, 169, 50, 144, 210, 39, 118, 202, 188, 
          201, 189, 143, 108, 196, 37, 185, 112, 134, 230, 
          245, 63, 197, 190, 250, 106, 185, 221, 175, 64, 
          114, 71, 161, 44, 147, 6, 27, 218, 51, 63, 
          87, 10, 40, 130, 188, 17, 163, 31, 176, 170, 
          4, 107, 232, 7, 94, 166, 224, 124, 86, 47, 
          11, 204 }, { 
          220, 228, 173, 89, 251, 149, 159, 56, 89, 33, 
          147, 244, 154, 36, 73, 127, 213, 136, 248, 180, 
          234, 197, 158, 177, 68, 122, 93, 213, 15, 160, 
          227, 236, 66, 139, 153, 185, 202, 167, 179, 25, 
          220, 232, 96, 210, 231, 136, 223, 239, 181, 241, 
          59, 52, 172, 25, 49, 232, 211, 189, 64, 54, 
          108, 153, 132, 63, 96, 103, 82, 186 } };
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\eu.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */