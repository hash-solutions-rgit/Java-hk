package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

class ResourcesReader implements ConfigReader {
  private static final String RES_NAME_PREFIX = "agc_";
  
  private static final String RES_TYPE_STRING = "string";
  
  private final Context mContext;
  
  ResourcesReader(Context paramContext) {
    this.mContext = paramContext;
  }
  
  private static String getResName(String paramString) {
    try {
      StringBuilder stringBuilder = new StringBuilder();
      this();
      stringBuilder.append("agc_");
      stringBuilder.append(Hex.encodeHexString(sha256(paramString.getBytes("UTF-8"))));
      return stringBuilder.toString();
    } catch (UnsupportedEncodingException|NoSuchAlgorithmException unsupportedEncodingException) {
      return "";
    } 
  }
  
  private static byte[] sha256(byte[] paramArrayOfbyte) throws NoSuchAlgorithmException {
    return MessageDigest.getInstance("SHA-256").digest(paramArrayOfbyte);
  }
  
  public String getString(String paramString1, String paramString2) {
    String str = getResName(paramString1);
    if (TextUtils.isEmpty(str))
      return paramString2; 
    paramString1 = this.mContext.getPackageName();
    int i = this.mContext.getResources().getIdentifier(str, "string", paramString1);
    if (i == 0)
      return paramString2; 
    try {
      return this.mContext.getResources().getString(i);
    } catch (android.content.res.Resources.NotFoundException notFoundException) {
      return paramString2;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\config\impl\ResourcesReader.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */