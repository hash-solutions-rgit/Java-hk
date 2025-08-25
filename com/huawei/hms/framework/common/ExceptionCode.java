package com.huawei.hms.framework.common;

import android.text.TextUtils;

public class ExceptionCode {
  public static final int CANCEL = 1104;
  
  private static final String CONNECT = "connect";
  
  public static final int CONNECTION_ABORT = 110205;
  
  public static final int CONNECTION_REFUSED = 110209;
  
  public static final int CONNECTION_RESET = 110204;
  
  public static final int CONNECT_FAILED = 110206;
  
  public static final int CRASH_EXCEPTION = 1103;
  
  public static final int INTERRUPT_CONNECT_CLOSE = 110214;
  
  public static final int INTERRUPT_EXCEPTION = 110213;
  
  public static final int NETWORK_IO_EXCEPTION = 1102;
  
  public static final int NETWORK_UNREACHABLE = 110208;
  
  private static final String READ = "read";
  
  public static final int READ_ERROR = 110203;
  
  public static final int ROUTE_FAILED = 110207;
  
  public static final int SOCKET_CLOSE = 110215;
  
  public static final int SOCKET_CONNECT_TIMEOUT = 110221;
  
  public static final int SOCKET_READ_TIMEOUT = 110223;
  
  public static final int SOCKET_TIMEOUT = 110200;
  
  public static final int SOCKET_WRITE_TIMEOUT = 110225;
  
  public static final int SSL_HANDSHAKE_EXCEPTION = 110211;
  
  public static final int SSL_PEERUNVERIFIED_EXCEPTION = 110212;
  
  public static final int SSL_PROTOCOL_EXCEPTION = 110210;
  
  public static final int UNABLE_TO_RESOLVE_HOST = 110202;
  
  public static final int UNEXPECTED_EOF = 110201;
  
  private static final String WRITE = "write";
  
  private static String checkExceptionContainsKey(Exception paramException, String... paramVarArgs) {
    String str2 = checkStrContainsKey(StringUtils.toLowerCase(paramException.getMessage()), paramVarArgs);
    if (!TextUtils.isEmpty(str2))
      return str2; 
    StackTraceElement[] arrayOfStackTraceElement = paramException.getStackTrace();
    int i = arrayOfStackTraceElement.length;
    byte b = 0;
    String str1 = str2;
    while (b < i) {
      str1 = checkStrContainsKey(StringUtils.toLowerCase(arrayOfStackTraceElement[b].toString()), paramVarArgs);
      if (!TextUtils.isEmpty(str1))
        return str1; 
      b++;
    } 
    return str1;
  }
  
  private static String checkStrContainsKey(String paramString, String... paramVarArgs) {
    if (TextUtils.isEmpty(paramString))
      return ""; 
    int i = paramVarArgs.length;
    for (byte b = 0; b < i; b++) {
      String str = paramVarArgs[b];
      if (paramString.contains(str))
        return str; 
    } 
    return "";
  }
  
  public static int getErrorCodeFromException(Exception paramException) {
    if (paramException == null)
      return 1102; 
    if (!(paramException instanceof java.io.IOException))
      return 1103; 
    String str = paramException.getMessage();
    if (str == null)
      return 1102; 
    str = StringUtils.toLowerCase(str);
    int i = getErrorCodeFromMsg(str);
    return (i != 1102) ? i : ((paramException instanceof java.net.SocketTimeoutException) ? getErrorCodeSocketTimeout(paramException) : ((paramException instanceof java.net.ConnectException) ? 110206 : ((paramException instanceof java.net.NoRouteToHostException) ? 110207 : ((paramException instanceof javax.net.ssl.SSLProtocolException) ? 110210 : ((paramException instanceof javax.net.ssl.SSLHandshakeException) ? 110211 : ((paramException instanceof javax.net.ssl.SSLPeerUnverifiedException) ? 110212 : ((paramException instanceof java.net.UnknownHostException) ? 110202 : ((paramException instanceof java.io.InterruptedIOException) ? (str.contains("connection has been shut down") ? 110214 : 110213) : i))))))));
  }
  
  private static int getErrorCodeFromMsg(String paramString) {
    char c;
    if (paramString.contains("unexpected end of stream")) {
      c = '깹';
    } else if (paramString.contains("unable to resolve host")) {
      c = '깺';
    } else if (paramString.contains("read error")) {
      c = '깻';
    } else if (paramString.contains("connection reset")) {
      c = '깼';
    } else if (paramString.contains("software caused connection abort")) {
      c = '깽';
    } else if (paramString.contains("failed to connect to")) {
      c = '깾';
    } else if (paramString.contains("connection refused")) {
      c = '꺁';
    } else {
      if (paramString.contains("connection timed out"))
        return 110221; 
      if (paramString.contains("no route to host")) {
        c = '깿';
      } else if (paramString.contains("network is unreachable")) {
        c = '꺀';
      } else if (paramString.contains("socket closed")) {
        c = '꺇';
      } else {
        c = 'ю';
      } 
    } 
    return c;
  }
  
  private static int getErrorCodeSocketTimeout(Exception paramException) {
    String str = checkExceptionContainsKey(paramException, new String[] { "connect", "read", "write" });
    str.hashCode();
    int i = str.hashCode();
    byte b = -1;
    switch (i) {
      case 951351530:
        if (!str.equals("connect"))
          break; 
        b = 2;
        break;
      case 113399775:
        if (!str.equals("write"))
          break; 
        b = 1;
        break;
      case 3496342:
        if (!str.equals("read"))
          break; 
        b = 0;
        break;
    } 
    switch (b) {
      default:
        return 110200;
      case 2:
        return 110221;
      case 1:
        return 110225;
      case 0:
        break;
    } 
    return 110223;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\common\ExceptionCode.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */