package com.huawei.agconnect.exception;

public class AGCNetworkException extends AGCException {
  public static final int NETWORK_UNAVAILABLE = 0;
  
  public static final int SERVER_NOT_REACH = 1;
  
  public AGCNetworkException(String paramString, int paramInt) {
    super(paramString, paramInt);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\exception\AGCNetworkException.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */