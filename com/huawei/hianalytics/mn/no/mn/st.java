package com.huawei.hianalytics.mn.no.mn;

import com.huawei.hianalytics.mn.no.qr.mn;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

public class st implements rs {
  private PublicKey mn(byte[] paramArrayOfbyte) {
    X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(paramArrayOfbyte);
    return KeyFactory.getInstance("RSA").generatePublic(x509EncodedKeySpec);
  }
  
  private byte[] mn(byte[] paramArrayOfbyte, PublicKey paramPublicKey) {
    UnsupportedEncodingException unsupportedEncodingException;
    if (paramPublicKey != null) {
      try {
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWITHSHA-1ANDMGF1PADDING");
        cipher.init(1, paramPublicKey);
        return cipher.doFinal(paramArrayOfbyte);
      } catch (UnsupportedEncodingException unsupportedEncodingException1) {
        String str = "rsaEncrypt(): getBytes - Unsupported coding format!";
      } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
        String str = "rsaEncrypt(): getInstance - No such algorithm,transformation";
      } catch (InvalidKeyException invalidKeyException) {
        String str = "rsaEncrypt(): init - Invalid key!";
      } catch (NoSuchPaddingException noSuchPaddingException) {
        String str = "rsaEncrypt():  No such filling parameters ";
      } catch (BadPaddingException badPaddingException) {
        String str = "rsaEncrypt():False filling parameters!";
      } catch (IllegalBlockSizeException illegalBlockSizeException) {
        String str = "rsaEncrypt(): doFinal - The provided block is not filled with";
      } 
    } else {
      unsupportedEncodingException = new UnsupportedEncodingException();
      this("The loaded public key is null");
      throw unsupportedEncodingException;
    } 
    mn.op("Rsa", (String)unsupportedEncodingException);
    return new byte[0];
  }
  
  public String mn(String paramString1, String paramString2) {
    mn.no("Rsa", "No RSA decryption method");
    return "";
  }
  
  public String mn(String paramString, byte[] paramArrayOfbyte) {
    String str;
    if (paramArrayOfbyte == null || paramArrayOfbyte.length == 0) {
      mn.op("Rsa", "encrypt: content is empty or null");
      return "";
    } 
    try {
      return pq.mn(mn(paramArrayOfbyte, mn(pq.mn(paramString))));
    } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
      str = "encrypt(): getInstance - No such algorithm,transformation";
    } catch (InvalidKeySpecException invalidKeySpecException) {
      str = "encrypt(): Invalid key specification";
    } 
    mn.op("Rsa", str);
    return "";
  }
  
  public String no(String paramString1, String paramString2) {
    try {
      return mn(paramString1, paramString2.getBytes("UTF-8"));
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      mn.no("Rsa", "Unsupported encoding exception,utf-8");
      return "";
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\mn\st.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */