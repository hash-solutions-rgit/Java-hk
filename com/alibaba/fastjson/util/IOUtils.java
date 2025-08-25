package com.alibaba.fastjson.util;

import java.io.Closeable;

public class IOUtils {
  public static final char[] ASCII_CHARS;
  
  public static final char[] DIGITS = new char[] { 
      '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
      'A', 'B', 'C', 'D', 'E', 'F' };
  
  static final char[] DigitOnes;
  
  static final char[] DigitTens;
  
  static final char[] digits;
  
  public static final boolean[] firstIdentifierFlags = new boolean[256];
  
  public static final boolean[] identifierFlags;
  
  public static final char[] replaceChars;
  
  static final int[] sizeTable;
  
  public static final byte[] specicalFlags_doubleQuotes;
  
  public static final byte[] specicalFlags_singleQuotes;
  
  static {
    char c = Character.MIN_VALUE;
    while (true) {
      boolean[] arrayOfBoolean = firstIdentifierFlags;
      if (c < arrayOfBoolean.length) {
        if (c >= 'A' && c <= 'Z') {
          arrayOfBoolean[c] = true;
        } else if (c >= 'a' && c <= 'z') {
          arrayOfBoolean[c] = true;
        } else if (c == '_') {
          arrayOfBoolean[c] = true;
        } 
        c = (char)(c + 1);
        continue;
      } 
      identifierFlags = new boolean[256];
      c = Character.MIN_VALUE;
      while (true) {
        arrayOfBoolean = identifierFlags;
        if (c < arrayOfBoolean.length) {
          if (c >= 'A' && c <= 'Z') {
            arrayOfBoolean[c] = true;
          } else if (c >= 'a' && c <= 'z') {
            arrayOfBoolean[c] = true;
          } else if (c == '_') {
            arrayOfBoolean[c] = true;
          } else if (c >= '0' && c <= '9') {
            arrayOfBoolean[c] = true;
          } 
          c = (char)(c + 1);
          continue;
        } 
        byte[] arrayOfByte1 = new byte[256];
        specicalFlags_doubleQuotes = arrayOfByte1;
        byte[] arrayOfByte2 = new byte[256];
        specicalFlags_singleQuotes = arrayOfByte2;
        replaceChars = new char[128];
        arrayOfByte1[0] = 4;
        arrayOfByte1[1] = 4;
        arrayOfByte1[2] = 4;
        arrayOfByte1[3] = 4;
        arrayOfByte1[4] = 4;
        arrayOfByte1[5] = 4;
        arrayOfByte1[6] = 4;
        arrayOfByte1[7] = 4;
        arrayOfByte1[8] = 1;
        arrayOfByte1[9] = 1;
        arrayOfByte1[10] = 1;
        arrayOfByte1[11] = 4;
        arrayOfByte1[12] = 1;
        arrayOfByte1[13] = 1;
        arrayOfByte1[34] = 1;
        arrayOfByte1[92] = 1;
        arrayOfByte2[0] = 4;
        arrayOfByte2[1] = 4;
        arrayOfByte2[2] = 4;
        arrayOfByte2[3] = 4;
        arrayOfByte2[4] = 4;
        arrayOfByte2[5] = 4;
        arrayOfByte2[6] = 4;
        arrayOfByte2[7] = 4;
        arrayOfByte2[8] = 1;
        arrayOfByte2[9] = 1;
        arrayOfByte2[10] = 1;
        arrayOfByte2[11] = 4;
        arrayOfByte2[12] = 1;
        arrayOfByte2[13] = 1;
        arrayOfByte2[92] = 1;
        arrayOfByte2[39] = 1;
        for (c = '\016'; c <= '\037'; c++) {
          specicalFlags_doubleQuotes[c] = 4;
          specicalFlags_singleQuotes[c] = 4;
        } 
        for (c = ''; c <= ' '; c++) {
          specicalFlags_doubleQuotes[c] = 4;
          specicalFlags_singleQuotes[c] = 4;
        } 
        char[] arrayOfChar = replaceChars;
        arrayOfChar[0] = '0';
        arrayOfChar[1] = '1';
        arrayOfChar[2] = '2';
        arrayOfChar[3] = '3';
        arrayOfChar[4] = '4';
        arrayOfChar[5] = '5';
        arrayOfChar[6] = '6';
        arrayOfChar[7] = '7';
        arrayOfChar[8] = 'b';
        arrayOfChar[9] = 't';
        arrayOfChar[10] = 'n';
        arrayOfChar[11] = 'v';
        arrayOfChar[12] = 'f';
        arrayOfChar[13] = 'r';
        arrayOfChar[34] = '"';
        arrayOfChar[39] = '\'';
        arrayOfChar[47] = '/';
        arrayOfChar[92] = '\\';
        ASCII_CHARS = new char[] { 
            '0', '0', '0', '1', '0', '2', '0', '3', '0', '4', 
            '0', '5', '0', '6', '0', '7', '0', '8', '0', '9', 
            '0', 'A', '0', 'B', '0', 'C', '0', 'D', '0', 'E', 
            '0', 'F', '1', '0', '1', '1', '1', '2', '1', '3', 
            '1', '4', '1', '5', '1', '6', '1', '7', '1', '8', 
            '1', '9', '1', 'A', '1', 'B', '1', 'C', '1', 'D', 
            '1', 'E', '1', 'F', '2', '0', '2', '1', '2', '2', 
            '2', '3', '2', '4', '2', '5', '2', '6', '2', '7', 
            '2', '8', '2', '9', '2', 'A', '2', 'B', '2', 'C', 
            '2', 'D', '2', 'E', '2', 'F' };
        digits = new char[] { 
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
            'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 
            'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 
            'u', 'v', 'w', 'x', 'y', 'z' };
        DigitTens = new char[] { 
            '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', 
            '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', 
            '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', 
            '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', 
            '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', 
            '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', 
            '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', 
            '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', 
            '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', 
            '9', '9', '9', '9', '9', '9', '9', '9', '9', '9' };
        DigitOnes = new char[] { 
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' };
        sizeTable = new int[] { 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE };
        return;
      } 
      break;
    } 
  }
  
  public static void close(Closeable paramCloseable) {
    if (paramCloseable != null)
      try {
        paramCloseable.close();
      } catch (Exception exception) {} 
  }
  
  public static void getChars(long paramLong, int paramInt, char[] paramArrayOfchar) {
    boolean bool;
    int j;
    int k;
    if (paramLong < 0L) {
      bool = true;
      paramLong = -paramLong;
    } else {
      bool = false;
    } 
    while (paramLong > 2147483647L) {
      long l = paramLong / 100L;
      int m = (int)(paramLong - (l << 6L) + (l << 5L) + (l << 2L));
      paramArrayOfchar[--paramInt] = DigitOnes[m];
      paramArrayOfchar[--paramInt] = DigitTens[m];
      paramLong = l;
    } 
    int i = (int)paramLong;
    while (true) {
      j = i;
      k = paramInt;
      if (i >= 65536) {
        j = i / 100;
        i -= (j << 6) + (j << 5) + (j << 2);
        paramArrayOfchar[--paramInt] = DigitOnes[i];
        paramArrayOfchar[--paramInt] = DigitTens[i];
        i = j;
        continue;
      } 
      break;
    } 
    while (true) {
      paramInt = 52429 * j >>> 19;
      paramArrayOfchar[--k] = digits[j - (paramInt << 3) + (paramInt << 1)];
      if (paramInt == 0) {
        if (bool)
          paramArrayOfchar[k - 1] = bool; 
        return;
      } 
      j = paramInt;
    } 
  }
  
  public static int stringSize(int paramInt) {
    for (byte b = 0;; b++) {
      if (paramInt <= sizeTable[b])
        return b + 1; 
    } 
  }
  
  public static int stringSize(long paramLong) {
    byte b = 1;
    long l = 10L;
    while (b < 19) {
      if (paramLong < l)
        return b; 
      l *= 10L;
      b++;
    } 
    return 19;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjso\\util\IOUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */