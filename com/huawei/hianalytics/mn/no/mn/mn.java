package com.huawei.hianalytics.mn.no.mn;

import android.text.TextUtils;
import android.util.Pair;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class mn implements rs {
  private static final Charset mn = Charset.forName("UTF-8");
  
  private Pair<byte[], byte[]> mn(String paramString) {
    if (TextUtils.isEmpty(paramString) || paramString.length() < 32)
      return new Pair(new byte[0], new byte[0]); 
    String str = paramString.substring(0, 32);
    paramString = paramString.substring(32);
    return new Pair(pq.mn(str), pq.mn(paramString));
  }
  
  private String mn(String paramString, byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
    return (paramArrayOfbyte2 == null || paramString == null || paramArrayOfbyte1 == null || paramArrayOfbyte1.length == 0) ? "" : mn(paramArrayOfbyte1, pq.mn(no(paramString, paramArrayOfbyte1, paramArrayOfbyte2)));
  }
  
  private String mn(byte[] paramArrayOfbyte, String paramString) {
    if (paramArrayOfbyte == null || paramArrayOfbyte.length == 0)
      return paramString; 
    String str = paramString;
    if (paramString == null)
      str = ""; 
    return pq.mn(paramArrayOfbyte).concat(str);
  }
  
  private String mn(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, byte[] paramArrayOfbyte3) {
    String str;
    if (paramArrayOfbyte1.length == 0 || paramArrayOfbyte2.length == 0 || paramArrayOfbyte3.length == 0) {
      com.huawei.hianalytics.mn.no.qr.mn.op("Aes", "decrypt: parameter exception");
      return "";
    } 
    try {
      Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
      SecretKeySpec secretKeySpec = new SecretKeySpec();
      this(paramArrayOfbyte1, "AES");
      IvParameterSpec ivParameterSpec = new IvParameterSpec();
      this(paramArrayOfbyte2);
      cipher.init(2, secretKeySpec, ivParameterSpec);
      return new String(cipher.doFinal(paramArrayOfbyte3), mn);
    } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
      str = "aesDecrypt(): getInstance - No such algorithm,transformation";
    } catch (InvalidKeyException invalidKeyException) {
      str = "aesDecrypt(): init - Invalid key!";
    } catch (InvalidAlgorithmParameterException invalidAlgorithmParameterException) {
      str = "aesDecrypt(): init - Invalid algorithm parameters !";
    } catch (NoSuchPaddingException noSuchPaddingException) {
      str = "aesDecrypt():  No such filling parameters ";
    } catch (BadPaddingException badPaddingException) {
      str = "aesDecrypt(): False filling parameters!";
    } catch (IllegalBlockSizeException illegalBlockSizeException) {
      str = "aesDecrypt(): doFinal - The provided block is not filled with";
    } 
    com.huawei.hianalytics.mn.no.qr.mn.op("Aes", str);
    return "";
  }
  
  private byte[] no(String paramString, byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
    String str;
    if (TextUtils.isEmpty(paramString) || paramArrayOfbyte1 == null || paramArrayOfbyte1.length == 0)
      return new byte[0]; 
    try {
      Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
      byte[] arrayOfByte = pq.mn(paramString);
      SecretKeySpec secretKeySpec = new SecretKeySpec();
      this(arrayOfByte, "AES");
      IvParameterSpec ivParameterSpec = new IvParameterSpec();
      this(paramArrayOfbyte1);
      cipher.init(1, secretKeySpec, ivParameterSpec);
      return cipher.doFinal(paramArrayOfbyte2);
    } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
      str = "aesEncrypt(): getInstance - No such algorithm,transformation";
    } catch (InvalidKeyException invalidKeyException) {
      str = "aesEncrypt(): init - Invalid key!";
    } catch (InvalidAlgorithmParameterException invalidAlgorithmParameterException) {
      str = "aesEncrypt(): init - Invalid algorithm parameters !";
    } catch (NoSuchPaddingException noSuchPaddingException) {
      str = "aesEncrypt(): No such filling parameters ";
    } catch (BadPaddingException badPaddingException) {
      str = "aesEncrypt(): False filling parameters!";
    } catch (IllegalBlockSizeException illegalBlockSizeException) {
      str = "aesEncrypt(): doFinal - The provided block is not filled with";
    } 
    com.huawei.hianalytics.mn.no.qr.mn.op("Aes", str);
    return new byte[0];
  }
  
  public String mn(String paramString1, String paramString2) {
    if (TextUtils.isEmpty(paramString2) || TextUtils.isEmpty(paramString1)) {
      com.huawei.hianalytics.mn.no.qr.mn.op("Aes", "decrypt: content or key is empty");
      return "";
    } 
    byte[] arrayOfByte = pq.mn(paramString1);
    Pair<byte[], byte[]> pair = mn(paramString2);
    return mn(arrayOfByte, (byte[])pair.first, (byte[])pair.second);
  }
  
  public String mn(String paramString, byte[] paramArrayOfbyte) {
    return mn(paramString, pq.mn(), paramArrayOfbyte);
  }
  
  public String no(String paramString1, String paramString2) {
    try {
      return mn(paramString1, paramString2.getBytes("UTF-8"));
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      com.huawei.hianalytics.mn.no.qr.mn.no("Aes", "Unsupported Encoding Exception : utf-8");
      return "";
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\mn\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */