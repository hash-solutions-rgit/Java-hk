package com.huawei.hianalytics.mn.no.mn;

import com.huawei.hianalytics.mn.no.qr.mn;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class op {
  static String mn(String paramString) {
    String str;
    try {
      return pq.mn(MessageDigest.getInstance("SHA-256").digest(paramString.getBytes("UTF-8")));
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      str = "sha256Digest(): UnsupportedEncodingException: Exception when writing the log file.";
    } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
      str = "sha256Digest(): NoSuch Algorithm Exception";
    } 
    mn.op("EncryptUtil", str);
    return "";
  }
  
  static String mn(char[] paramArrayOfchar, byte[] paramArrayOfbyte) {
    String str;
    try {
      PBEKeySpec pBEKeySpec = new PBEKeySpec();
      this(paramArrayOfchar, paramArrayOfbyte, 10000, 128);
      return pq.mn(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(pBEKeySpec).getEncoded());
    } catch (InvalidKeySpecException invalidKeySpecException) {
      str = "getAuthToken() encryptPBKDF2 Invalid key specification !";
    } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
      str = "getAuthToken() encryptPBKDF2 No such algorithm!";
    } 
    mn.pq("EncryptUtil", str);
    return null;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\mn\op.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */