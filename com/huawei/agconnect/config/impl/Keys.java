package com.huawei.agconnect.config.impl;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Objects;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class Keys {
  public static final int AES_KEY_SIZE = 16;
  
  private static final int KEY_ITERATION_COUNT = 5000;
  
  public static SecretKey buildAesKey(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, byte[] paramArrayOfbyte3, byte[] paramArrayOfbyte4) throws NoSuchAlgorithmException, InvalidKeySpecException {
    if (paramArrayOfbyte1.length == 16 && paramArrayOfbyte2.length == 16 && paramArrayOfbyte3.length == 16) {
      String str = Hex.encodeHexString(getKey(paramArrayOfbyte1, paramArrayOfbyte2, paramArrayOfbyte3));
      return new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(str.toCharArray(), paramArrayOfbyte4, 5000, 128)).getEncoded(), "AES");
    } 
    throw new IllegalArgumentException("invalid data for generating the key.");
  }
  
  private static byte[] bytesShift(byte[] paramArrayOfbyte, int paramInt) {
    Objects.requireNonNull(paramArrayOfbyte, "bytes must not be null.");
    for (byte b = 0; b < paramArrayOfbyte.length; b++) {
      if (paramInt < 0) {
        paramArrayOfbyte[b] = (byte)(paramArrayOfbyte[b] << -paramInt);
      } else {
        paramArrayOfbyte[b] = (byte)(paramArrayOfbyte[b] >> paramInt);
      } 
    } 
    return paramArrayOfbyte;
  }
  
  private static byte[] bytesXor(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
    if (paramArrayOfbyte1 != null && paramArrayOfbyte2 != null) {
      if (paramArrayOfbyte1.length == paramArrayOfbyte2.length) {
        byte[] arrayOfByte = new byte[paramArrayOfbyte1.length];
        for (byte b = 0; b < paramArrayOfbyte1.length; b++)
          arrayOfByte[b] = (byte)(paramArrayOfbyte1[b] ^ paramArrayOfbyte2[b]); 
        return arrayOfByte;
      } 
      throw new IllegalArgumentException("left and right must be the same length.");
    } 
    throw new NullPointerException("left or right must not be null.");
  }
  
  public static byte[] getKey(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, byte[] paramArrayOfbyte3) {
    return bytesXor(bytesShift(bytesXor(bytesShift(paramArrayOfbyte1, -4), paramArrayOfbyte2), 6), paramArrayOfbyte3);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\config\impl\Keys.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */