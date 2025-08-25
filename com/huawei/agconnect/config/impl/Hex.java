package com.huawei.agconnect.config.impl;

public class Hex {
  private static final char[] hexCode = "0123456789ABCDEF".toCharArray();
  
  private static byte[] decodeHex(char[] paramArrayOfchar) {
    if ((paramArrayOfchar.length & 0x1) == 0) {
      byte[] arrayOfByte = new byte[paramArrayOfchar.length >> 1];
      byte b2 = 0;
      byte b1 = 0;
      while (b2 < paramArrayOfchar.length) {
        int i = Character.digit(paramArrayOfchar[b2], 16);
        if (i != -1) {
          int j = Character.digit(paramArrayOfchar[++b2], 16);
          if (j != -1) {
            b2++;
            arrayOfByte[b1] = (byte)((i << 4 | j) & 0xFF);
            b1++;
            continue;
          } 
          StringBuilder stringBuilder1 = new StringBuilder();
          stringBuilder1.append("Illegal hexadecimal character at index ");
          stringBuilder1.append(b2);
          throw new IllegalArgumentException(stringBuilder1.toString());
        } 
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Illegal hexadecimal character at index ");
        stringBuilder.append(b2);
        throw new IllegalArgumentException(stringBuilder.toString());
      } 
      return arrayOfByte;
    } 
    throw new IllegalArgumentException("Odd number of characters.");
  }
  
  public static byte[] decodeHexString(String paramString) {
    return decodeHex(paramString.toCharArray());
  }
  
  public static String encodeHexString(byte[] paramArrayOfbyte) {
    StringBuilder stringBuilder = new StringBuilder(paramArrayOfbyte.length * 2);
    int i = paramArrayOfbyte.length;
    for (byte b = 0; b < i; b++) {
      byte b1 = paramArrayOfbyte[b];
      char[] arrayOfChar = hexCode;
      stringBuilder.append(arrayOfChar[b1 >> 4 & 0xF]);
      stringBuilder.append(arrayOfChar[b1 & 0xF]);
    } 
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\config\impl\Hex.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */