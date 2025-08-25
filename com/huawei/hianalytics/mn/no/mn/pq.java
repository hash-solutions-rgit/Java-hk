package com.huawei.hianalytics.mn.no.mn;

import android.text.TextUtils;
import com.huawei.hianalytics.mn.no.qr.mn;
import java.security.SecureRandom;
import java.util.Locale;

public abstract class pq {
  private static final char[] mn = new char[] { 
      '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
      'a', 'b', 'c', 'd', 'e', 'f' };
  
  private static byte mn(char paramChar) {
    return (byte)"0123456789ABCDEF".indexOf(paramChar);
  }
  
  static String mn(int paramInt) {
    SecureRandom secureRandom = new SecureRandom();
    byte[] arrayOfByte = new byte[paramInt];
    secureRandom.nextBytes(arrayOfByte);
    return mn(arrayOfByte);
  }
  
  static String mn(byte[] paramArrayOfbyte) {
    if (paramArrayOfbyte == null || paramArrayOfbyte.length == 0) {
      mn.op("HexUtil", "byteArray is empty");
      return "";
    } 
    StringBuilder stringBuilder = new StringBuilder(paramArrayOfbyte.length * 2);
    int i = paramArrayOfbyte.length;
    for (byte b = 0; b < i; b++) {
      byte b1 = paramArrayOfbyte[b];
      char[] arrayOfChar = mn;
      stringBuilder.append(arrayOfChar[(b1 & 0xF0) >> 4]);
      stringBuilder.append(arrayOfChar[b1 & 0xF]);
    } 
    return stringBuilder.toString();
  }
  
  static byte[] mn() {
    SecureRandom secureRandom = new SecureRandom();
    byte[] arrayOfByte = new byte[16];
    secureRandom.nextBytes(arrayOfByte);
    return arrayOfByte;
  }
  
  static byte[] mn(String paramString) {
    boolean bool = TextUtils.isEmpty(paramString);
    byte b = 0;
    if (bool)
      return new byte[0]; 
    paramString = paramString.toUpperCase(Locale.ENGLISH);
    int i = paramString.length() / 2;
    char[] arrayOfChar = paramString.toCharArray();
    byte[] arrayOfByte = new byte[i];
    while (b < i) {
      int j = b * 2;
      byte b1 = mn(arrayOfChar[j]);
      arrayOfByte[b] = (byte)(mn(arrayOfChar[j + 1]) | b1 << 4);
      b++;
    } 
    return arrayOfByte;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\mn\pq.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */