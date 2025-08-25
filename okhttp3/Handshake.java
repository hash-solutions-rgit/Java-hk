package okhttp3;

import java.io.IOException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import okhttp3.internal.Util;

public final class Handshake {
  private final CipherSuite cipherSuite;
  
  private final List<Certificate> localCertificates;
  
  private final List<Certificate> peerCertificates;
  
  private final TlsVersion tlsVersion;
  
  private Handshake(TlsVersion paramTlsVersion, CipherSuite paramCipherSuite, List<Certificate> paramList1, List<Certificate> paramList2) {
    this.tlsVersion = paramTlsVersion;
    this.cipherSuite = paramCipherSuite;
    this.peerCertificates = paramList1;
    this.localCertificates = paramList2;
  }
  
  public static Handshake get(SSLSession paramSSLSession) throws IOException {
    String str = paramSSLSession.getCipherSuite();
    if (str != null) {
      if (!"SSL_NULL_WITH_NULL_NULL".equals(str)) {
        CipherSuite cipherSuite = CipherSuite.forJavaName(str);
        str = paramSSLSession.getProtocol();
        if (str != null) {
          if (!"NONE".equals(str)) {
            List<?> list1;
            List<?> list2;
            TlsVersion tlsVersion = TlsVersion.forJavaName(str);
            try {
              Certificate[] arrayOfCertificate1 = paramSSLSession.getPeerCertificates();
            } catch (SSLPeerUnverifiedException sSLPeerUnverifiedException) {
              sSLPeerUnverifiedException = null;
            } 
            if (sSLPeerUnverifiedException != null) {
              list2 = Util.immutableList((Object[])sSLPeerUnverifiedException);
            } else {
              list2 = Collections.emptyList();
            } 
            Certificate[] arrayOfCertificate = paramSSLSession.getLocalCertificates();
            if (arrayOfCertificate != null) {
              list1 = Util.immutableList((Object[])arrayOfCertificate);
            } else {
              list1 = Collections.emptyList();
            } 
            return new Handshake(tlsVersion, cipherSuite, (List)list2, (List)list1);
          } 
          throw new IOException("tlsVersion == NONE");
        } 
        throw new IllegalStateException("tlsVersion == null");
      } 
      throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
    } 
    throw new IllegalStateException("cipherSuite == null");
  }
  
  public static Handshake get(TlsVersion paramTlsVersion, CipherSuite paramCipherSuite, List<Certificate> paramList1, List<Certificate> paramList2) {
    Objects.requireNonNull(paramTlsVersion, "tlsVersion == null");
    Objects.requireNonNull(paramCipherSuite, "cipherSuite == null");
    return new Handshake(paramTlsVersion, paramCipherSuite, Util.immutableList(paramList1), Util.immutableList(paramList2));
  }
  
  private List<String> names(List<Certificate> paramList) {
    ArrayList<String> arrayList = new ArrayList();
    for (Certificate certificate : paramList) {
      if (certificate instanceof X509Certificate) {
        arrayList.add(String.valueOf(((X509Certificate)certificate).getSubjectDN()));
        continue;
      } 
      arrayList.add(certificate.getType());
    } 
    return arrayList;
  }
  
  public CipherSuite cipherSuite() {
    return this.cipherSuite;
  }
  
  public boolean equals(@Nullable Object paramObject) {
    boolean bool = paramObject instanceof Handshake;
    boolean bool1 = false;
    if (!bool)
      return false; 
    paramObject = paramObject;
    bool = bool1;
    if (this.tlsVersion.equals(((Handshake)paramObject).tlsVersion)) {
      bool = bool1;
      if (this.cipherSuite.equals(((Handshake)paramObject).cipherSuite)) {
        bool = bool1;
        if (this.peerCertificates.equals(((Handshake)paramObject).peerCertificates)) {
          bool = bool1;
          if (this.localCertificates.equals(((Handshake)paramObject).localCertificates))
            bool = true; 
        } 
      } 
    } 
    return bool;
  }
  
  public int hashCode() {
    return (((527 + this.tlsVersion.hashCode()) * 31 + this.cipherSuite.hashCode()) * 31 + this.peerCertificates.hashCode()) * 31 + this.localCertificates.hashCode();
  }
  
  public List<Certificate> localCertificates() {
    return this.localCertificates;
  }
  
  @Nullable
  public Principal localPrincipal() {
    Principal principal;
    if (!this.localCertificates.isEmpty()) {
      principal = ((X509Certificate)this.localCertificates.get(0)).getSubjectX500Principal();
    } else {
      principal = null;
    } 
    return principal;
  }
  
  public List<Certificate> peerCertificates() {
    return this.peerCertificates;
  }
  
  @Nullable
  public Principal peerPrincipal() {
    Principal principal;
    if (!this.peerCertificates.isEmpty()) {
      principal = ((X509Certificate)this.peerCertificates.get(0)).getSubjectX500Principal();
    } else {
      principal = null;
    } 
    return principal;
  }
  
  public TlsVersion tlsVersion() {
    return this.tlsVersion;
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Handshake{tlsVersion=");
    stringBuilder.append(this.tlsVersion);
    stringBuilder.append(" cipherSuite=");
    stringBuilder.append(this.cipherSuite);
    stringBuilder.append(" peerCertificates=");
    stringBuilder.append(names(this.peerCertificates));
    stringBuilder.append(" localCertificates=");
    stringBuilder.append(names(this.localCertificates));
    stringBuilder.append('}');
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\Handshake.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */