package com.huawei.hianalytics.mn.no.mn;

import android.text.TextUtils;
import com.huawei.hianalytics.mn.no.qr.mn;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class qr implements rs {
  public String mn(String paramString1, String paramString2) {
    mn.no("HmacSHA256Crypt", "No HMAC_SHA256 decryption method");
    return "";
  }
  
  public String mn(String paramString, byte[] paramArrayOfbyte) {
    String str;
    if (paramArrayOfbyte == null || paramArrayOfbyte.length == 0) {
      mn.op("HmacSHA256Crypt", "encrypt: content is empty or null");
      return "";
    } 
    SecretKeySpec secretKeySpec = new SecretKeySpec(paramString.getBytes(Charset.forName("UTF-8")), "HmacSHA256");
    try {
      Mac mac = Mac.getInstance(secretKeySpec.getAlgorithm());
      mac.init(secretKeySpec);
      return pq.mn(mac.doFinal(paramArrayOfbyte));
    } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
      str = "When digest2byte executed Exception has happened!From Algorithm error !";
    } catch (InvalidKeyException invalidKeyException) {
      str = "Exception has happened when digest2byte,From Invalid key!";
    } 
    mn.op("HmacSHA256Crypt", str);
    return "";
  }
  
  public String no(String paramString1, String paramString2) {
    if (TextUtils.isEmpty(paramString1) || TextUtils.isEmpty(paramString2)) {
      mn.op("HmacSHA256Crypt", "key or content is empty");
      return "";
    } 
    try {
      return mn(paramString1, paramString2.getBytes("UTF-8"));
    } catch (UnsupportedEncodingException unsupportedEncodingException) {
      mn.no("HmacSHA256Crypt", "Unsupported encoding exception,utf-8");
      return "";
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\mn\qr.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */