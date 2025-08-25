package com.huawei.hianalytics.mn.no.rs;

import android.content.Context;
import com.huawei.hianalytics.mn.no.qr.mn;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

public class pq implements X509TrustManager {
  protected List<X509TrustManager> mn = new ArrayList<X509TrustManager>();
  
  public pq(Context paramContext) {
    if (paramContext != null) {
      InputStream inputStream2 = null;
      InputStream inputStream1 = inputStream2;
      try {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
        inputStream1 = inputStream2;
        KeyStore keyStore = KeyStore.getInstance("bks");
        inputStream1 = inputStream2;
        InputStream inputStream = paramContext.getAssets().open("updatesdkcas.bks");
        inputStream1 = inputStream;
        inputStream.reset();
        inputStream1 = inputStream;
        keyStore.load(inputStream, "".toCharArray());
        inputStream1 = inputStream;
        trustManagerFactory.init(keyStore);
        inputStream1 = inputStream;
        TrustManager[] arrayOfTrustManager = trustManagerFactory.getTrustManagers();
        byte b = 0;
        while (true) {
          inputStream1 = inputStream;
          if (b < arrayOfTrustManager.length) {
            inputStream1 = inputStream;
            if (arrayOfTrustManager[b] instanceof X509TrustManager) {
              inputStream1 = inputStream;
              this.mn.add((X509TrustManager)arrayOfTrustManager[b]);
            } 
            b++;
            continue;
          } 
          inputStream1 = inputStream;
          boolean bool = this.mn.isEmpty();
          if (!bool)
            return; 
          inputStream1 = inputStream;
          CertificateException certificateException = new CertificateException();
          inputStream1 = inputStream;
          this("X509TrustManager is empty");
          inputStream1 = inputStream;
          throw certificateException;
        } 
      } finally {
        com.huawei.hianalytics.mn.no.b.pq.mn(inputStream1);
      } 
    } 
    throw new IllegalArgumentException("context is null,can not read CA");
  }
  
  public void checkClientTrusted(X509Certificate[] paramArrayOfX509Certificate, String paramString) {
    if (!this.mn.isEmpty()) {
      ((X509TrustManager)this.mn.get(0)).checkClientTrusted(paramArrayOfX509Certificate, paramString);
      return;
    } 
    throw new CertificateException("checkClientTrusted CertificateException");
  }
  
  public void checkServerTrusted(X509Certificate[] paramArrayOfX509Certificate, String paramString) {
    if (!this.mn.isEmpty()) {
      ((X509TrustManager)this.mn.get(0)).checkServerTrusted(paramArrayOfX509Certificate, paramString);
      return;
    } 
    throw new CertificateException("checkServerTrusted CertificateException");
  }
  
  public X509Certificate[] getAcceptedIssuers() {
    try {
      ArrayList arrayList = new ArrayList();
      this();
      Iterator<X509TrustManager> iterator = this.mn.iterator();
      while (iterator.hasNext())
        arrayList.addAll(Arrays.asList(((X509TrustManager)iterator.next()).getAcceptedIssuers())); 
      return (X509Certificate[])arrayList.toArray((Object[])new X509Certificate[arrayList.size()]);
    } catch (Exception exception) {
      StringBuilder stringBuilder = new StringBuilder("getAcceptedIssuers exception : ");
      stringBuilder.append(exception.getMessage());
      mn.pq("SecureX509TrustManager", stringBuilder.toString());
      return new X509Certificate[0];
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\rs\pq.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */