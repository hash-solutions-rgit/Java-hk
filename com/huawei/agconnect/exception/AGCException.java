package com.huawei.agconnect.exception;

public abstract class AGCException extends Exception {
  private int code;
  
  private String errMsg;
  
  public AGCException(String paramString, int paramInt) {
    this.code = paramInt;
    this.errMsg = paramString;
  }
  
  public int getCode() {
    return this.code;
  }
  
  public String getErrMsg() {
    return this.errMsg;
  }
  
  public String getMessage() {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(" code: ");
    stringBuilder.append(this.code);
    stringBuilder.append(" message: ");
    stringBuilder.append(this.errMsg);
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\exception\AGCException.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */