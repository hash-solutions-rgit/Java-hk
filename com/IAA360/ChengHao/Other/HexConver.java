package com.IAA360.ChengHao.Other;

public class HexConver {
  public static String binaryToHexadecimal(String paramString, int paramInt) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(Integer.toString(Integer.parseInt(paramString, 2), 16));
    while (stringBuilder.length() < paramInt)
      stringBuilder.insert(0, 0); 
    return stringBuilder.toString();
  }
  
  public static int byteToInt(byte paramByte1, byte paramByte2) {
    return ((paramByte1 & 0xFF) << 8) + (paramByte2 & 0xFF);
  }
  
  public static String bytesToString(byte[] paramArrayOfbyte) {
    if (paramArrayOfbyte != null && paramArrayOfbyte.length > 0) {
      StringBuilder stringBuilder = new StringBuilder(paramArrayOfbyte.length);
      int i = paramArrayOfbyte.length;
      for (byte b = 0; b < i; b++) {
        String str2 = Integer.toHexString(paramArrayOfbyte[b] & 0xFF);
        String str1 = str2;
        if (str2.length() == 1) {
          StringBuilder stringBuilder1 = new StringBuilder();
          stringBuilder1.append('0');
          stringBuilder1.append(str2);
          str1 = stringBuilder1.toString();
        } 
        stringBuilder.append(str1.toUpperCase());
      } 
      String str = stringBuilder.toString();
    } else {
      paramArrayOfbyte = null;
    } 
    return (String)paramArrayOfbyte;
  }
  
  public static String hexadecimalToBinary(String paramString, int paramInt) {
    return intToBinary(Integer.parseInt(paramString, 16), paramInt);
  }
  
  public static String intToBinary(int paramInt1, int paramInt2) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(Integer.toBinaryString(paramInt1));
    while (stringBuilder.length() < paramInt2)
      stringBuilder.insert(0, "0"); 
    if (stringBuilder.length() > paramInt2)
      stringBuilder.replace(0, stringBuilder.length() - paramInt2, ""); 
    return stringBuilder.toString();
  }
  
  public static String intToHexadecimal(int paramInt1, int paramInt2) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(Integer.toString(paramInt1, 16));
    while (stringBuilder.length() < paramInt2)
      stringBuilder.insert(0, 0); 
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Other\HexConver.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */