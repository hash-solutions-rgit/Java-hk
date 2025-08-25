package com.huawei.agconnect.exception;

public class AGCServerException extends AGCException {
  public static final int AUTHENTICATION_FAILED = 403;
  
  public static final int OK = 200;
  
  public static final int SERVER_NOT_AVAILABLE = 503;
  
  public static final int SERVER_RSP_INVALID = 2;
  
  public static final int UNKNOW_EXCEPTION = 500;
  
  public AGCServerException(String paramString, int paramInt) {
    super(paramString, paramInt);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\exception\AGCServerException.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */