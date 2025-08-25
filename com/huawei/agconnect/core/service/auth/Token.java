package com.huawei.agconnect.core.service.auth;

public interface Token {
  long getExpiration();
  
  long getIssuedAt();
  
  long getNotBefore();
  
  String getTokenString();
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\core\service\auth\Token.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */