package com.huawei.hianalytics.mn.no.rs;

import android.content.Context;
import android.os.Build;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public final class mn extends SSLSocketFactory {
  private static final String[] mn = new String[] { 
      "3DES", "DES", "MD5", "RC4", "aNULL", "eNULL", "TEA", "SHA0", "MD2", "MD4", 
      "RIPEMD", "DESX", "DES40", "RC2", "ANON", "NULL", "TLS_EMPTY_RENEGOTIATION_INFO_SCSV", "TLS_RSA" };
  
  private static SocketFactory op;
  
  private final SSLContext no;
  
  private mn(Context paramContext) {
    SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
    this.no = sSLContext;
    sSLContext.init(null, (TrustManager[])new X509TrustManager[] { new pq(paramContext) }, null);
  }
  
  public static SocketFactory mn(Context paramContext) {
    return no(paramContext);
  }
  
  private void mn(Socket paramSocket) {
    if (paramSocket instanceof SSLSocket) {
      paramSocket = paramSocket;
      mn((SSLSocket)paramSocket);
      no((SSLSocket)paramSocket);
    } 
  }
  
  private void mn(SSLSocket paramSSLSocket) {
    if (paramSSLSocket != null && Build.VERSION.SDK_INT >= 16)
      paramSSLSocket.setEnabledProtocols(new String[] { "TLSv1.2" }); 
  }
  
  private static boolean mn(String paramString) {
    String[] arrayOfString = mn;
    int i = arrayOfString.length;
    for (byte b = 0; b < i; b++) {
      if (paramString.contains(arrayOfString[b]))
        return true; 
    } 
    return false;
  }
  
  private static SocketFactory no(Context paramContext) {
    /* monitor enter TypeReferenceDotClassExpression{ObjectType{com/huawei/hianalytics/mn/no/rs/mn}} */
    try {
      if (op == null) {
        mn mn1 = new mn();
        this(paramContext);
        op = mn1;
      } 
      SocketFactory socketFactory = op;
      /* monitor exit TypeReferenceDotClassExpression{ObjectType{com/huawei/hianalytics/mn/no/rs/mn}} */
      return socketFactory;
    } catch (KeyManagementException keyManagementException) {
      String str = "getLocalInstanceLock(): Failed to new SSLSocketFactory instance,Key Manage!";
    } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
      String str = "getLocalInstanceLock(): Failed to new SSLSocketFactory instance,Algorithm Exception!";
    } catch (KeyStoreException keyStoreException) {
      String str = "getLocalInstanceLock(): Failed to new SSLSocketFactory instance,Key Store!";
    } catch (GeneralSecurityException generalSecurityException) {
      String str = "getLocalInstanceLock(): GeneralSecurityException: Failed to new SSLSocketFactory instance";
    } catch (IOException iOException) {
      String str = "getLocalInstanceLock(): Failed to new SSLSocketFactory instance,IO!";
    } finally {}
    com.huawei.hianalytics.mn.no.qr.mn.op("Factory", (String)paramContext);
    /* monitor exit TypeReferenceDotClassExpression{ObjectType{com/huawei/hianalytics/mn/no/rs/mn}} */
    return null;
  }
  
  private static void no(SSLSocket paramSSLSocket) {
    String[] arrayOfString = paramSSLSocket.getEnabledCipherSuites();
    if (arrayOfString != null && arrayOfString.length != 0) {
      ArrayList<String> arrayList = new ArrayList();
      for (byte b = 0; b < arrayOfString.length; b++) {
        String str = arrayOfString[b];
        if (!mn(str))
          arrayList.add(str); 
      } 
      paramSSLSocket.setEnabledCipherSuites(arrayList.<String>toArray(new String[arrayList.size()]));
    } 
  }
  
  public final Socket createSocket(String paramString, int paramInt) {
    Socket socket = this.no.getSocketFactory().createSocket(paramString, paramInt);
    mn(socket);
    return socket;
  }
  
  public final Socket createSocket(String paramString, int paramInt1, InetAddress paramInetAddress, int paramInt2) {
    return createSocket(paramString, paramInt1);
  }
  
  public final Socket createSocket(InetAddress paramInetAddress, int paramInt) {
    return createSocket(paramInetAddress.getHostAddress(), paramInt);
  }
  
  public final Socket createSocket(InetAddress paramInetAddress1, int paramInt1, InetAddress paramInetAddress2, int paramInt2) {
    return createSocket(paramInetAddress1.getHostAddress(), paramInt1);
  }
  
  public final Socket createSocket(Socket paramSocket, String paramString, int paramInt, boolean paramBoolean) {
    paramSocket = this.no.getSocketFactory().createSocket(paramSocket, paramString, paramInt, paramBoolean);
    mn(paramSocket);
    return paramSocket;
  }
  
  public final String[] getDefaultCipherSuites() {
    return new String[0];
  }
  
  public final String[] getSupportedCipherSuites() {
    return new String[0];
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\rs\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */