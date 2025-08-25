package com.huawei.hms.framework.network.grs.c.b;

import android.os.Build;
import com.huawei.hms.framework.common.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;

public abstract class b {
  private static final String[] a = new String[] { "TLS_DHE_DSS_WITH_AES_128_CBC_SHA", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA", "TLS_DHE_DSS_WITH_AES_256_CBC_SHA", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA" };
  
  private static final String[] b = new String[] { "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384" };
  
  private static final String[] c = new String[] { 
      "TLS_RSA", "TEA", "SHA0", "MD2", "MD4", "RIPEMD", "NULL", "RC4", "DES", "DESX", 
      "DES40", "RC2", "MD5", "ANON", "TLS_EMPTY_RENEGOTIATION_INFO_SCSV" };
  
  private static final String[] d = new String[] { 
      "TEA", "SHA0", "MD2", "MD4", "RIPEMD", "NULL", "RC4", "DES", "DESX", "DES40", 
      "RC2", "MD5", "ANON", "TLS_EMPTY_RENEGOTIATION_INFO_SCSV" };
  
  private static final String[] e = new String[] { 
      "CBC", "TEA", "SHA0", "MD2", "MD4", "RIPEMD", "NULL", "RC4", "DES", "DESX", 
      "DES40", "RC2", "MD5", "ANON", "TLS_EMPTY_RENEGOTIATION_INFO_SCSV" };
  
  public static SSLContext a() {
    String str;
    if (Build.VERSION.SDK_INT >= 29) {
      str = "TLSv1.3";
    } else if (Build.VERSION.SDK_INT >= 16) {
      str = "TLSv1.2";
    } else {
      str = "TLS";
    } 
    return SSLContext.getInstance(str);
  }
  
  public static void a(SSLSocket paramSSLSocket) {
    if (paramSSLSocket == null)
      return; 
    if (!b(paramSSLSocket))
      c(paramSSLSocket); 
  }
  
  private static boolean a(SSLSocket paramSSLSocket, boolean paramBoolean) {
    String[] arrayOfString1;
    if (paramSSLSocket == null)
      return false; 
    String[] arrayOfString2 = paramSSLSocket.getEnabledCipherSuites();
    ArrayList<String> arrayList = new ArrayList();
    if (paramBoolean) {
      if (Build.VERSION.SDK_INT > 19) {
        arrayOfString1 = e;
      } else {
        arrayOfString1 = d;
      } 
    } else {
      arrayOfString1 = c;
    } 
    int i = arrayOfString2.length;
    byte b1 = 0;
    while (true) {
      boolean bool = true;
      if (b1 < i) {
        String str1 = arrayOfString2[b1];
        String str2 = str1.toUpperCase(Locale.ENGLISH);
        int j = arrayOfString1.length;
        byte b2 = 0;
        while (true) {
          if (b2 < j) {
            if (str2.contains(arrayOfString1[b2].toUpperCase(Locale.ENGLISH))) {
              b2 = bool;
              break;
            } 
            b2++;
            continue;
          } 
          b2 = 0;
          break;
        } 
        if (b2 == 0)
          arrayList.add(str1); 
        b1++;
        continue;
      } 
      if (!arrayList.isEmpty()) {
        paramSSLSocket.setEnabledCipherSuites(arrayList.<String>toArray(new String[arrayList.size()]));
        return true;
      } 
      return false;
    } 
  }
  
  public static boolean b(SSLSocket paramSSLSocket) {
    if (paramSSLSocket == null)
      return false; 
    String[] arrayOfString = paramSSLSocket.getEnabledCipherSuites();
    StringBuilder stringBuilder2 = new StringBuilder();
    stringBuilder2.append("before filter algriom: ");
    stringBuilder2.append(Arrays.asList(arrayOfString));
    Logger.v("SSLUtil", stringBuilder2.toString());
    ArrayList<String> arrayList = new ArrayList();
    List<String> list1 = Arrays.asList(b);
    List<String> list2 = Arrays.asList(a);
    int i = arrayOfString.length;
    for (byte b1 = 0; b1 < i; b1++) {
      String str1 = arrayOfString[b1];
      String str2 = str1.toUpperCase(Locale.ENGLISH);
      if ((Build.VERSION.SDK_INT > 19) ? list1.contains(str2) : list2.contains(str2))
        arrayList.add(str1); 
    } 
    StringBuilder stringBuilder1 = new StringBuilder();
    stringBuilder1.append("after filter algriom: ");
    stringBuilder1.append(arrayList);
    Logger.v("SSLUtil", stringBuilder1.toString());
    if (!arrayList.isEmpty()) {
      paramSSLSocket.setEnabledCipherSuites(arrayList.<String>toArray(new String[arrayList.size()]));
      return true;
    } 
    return false;
  }
  
  public static boolean c(SSLSocket paramSSLSocket) {
    return a(paramSSLSocket, false);
  }
  
  public static void d(SSLSocket paramSSLSocket) {
    if (paramSSLSocket == null)
      return; 
    if (Build.VERSION.SDK_INT >= 29)
      paramSSLSocket.setEnabledProtocols(new String[] { "TLSv1.3", "TLSv1.2" }); 
    if (Build.VERSION.SDK_INT >= 16 && Build.VERSION.SDK_INT < 29) {
      paramSSLSocket.setEnabledProtocols(new String[] { "TLSv1.2" });
    } else if (Build.VERSION.SDK_INT < 16) {
      paramSSLSocket.setEnabledProtocols(new String[] { "TLSv1" });
    } 
  }
  
  public static void e(SSLSocket paramSSLSocket) {
    if (paramSSLSocket == null)
      return; 
    d(paramSSLSocket);
    a(paramSSLSocket);
    Logger.v("SSLUtil", "current platform level is{%d},protocols is{%s} and safeCipherSuites is{%s}", new Object[] { Integer.valueOf(Build.VERSION.SDK_INT), Arrays.toString((Object[])paramSSLSocket.getEnabledProtocols()), Arrays.toString((Object[])paramSSLSocket.getEnabledCipherSuites()) });
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\c\b\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */