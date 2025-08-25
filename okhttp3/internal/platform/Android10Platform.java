package okhttp3.internal.platform;

import android.net.ssl.SSLSockets;
import java.io.IOException;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;

class Android10Platform extends AndroidPlatform {
  Android10Platform(Class<?> paramClass) {
    super(paramClass, null, null, null, null, null);
  }
  
  @Nullable
  public static Platform buildIfSupported() {
    if (!Platform.isAndroid())
      return null; 
    try {
      if (getSdkInt() >= 29)
        return new Android10Platform(Class.forName("com.android.org.conscrypt.SSLParametersImpl")); 
    } catch (ReflectiveOperationException reflectiveOperationException) {}
    return null;
  }
  
  private void enableSessionTickets(SSLSocket paramSSLSocket) {
    if (SSLSockets.isSupportedSocket(paramSSLSocket))
      SSLSockets.setUseSessionTickets(paramSSLSocket, true); 
  }
  
  public void configureTlsExtensions(SSLSocket paramSSLSocket, String paramString, List<Protocol> paramList) throws IOException {
    try {
      enableSessionTickets(paramSSLSocket);
      SSLParameters sSLParameters = paramSSLSocket.getSSLParameters();
      sSLParameters.setApplicationProtocols(Platform.alpnProtocolNames(paramList).<String>toArray(new String[0]));
      paramSSLSocket.setSSLParameters(sSLParameters);
      return;
    } catch (IllegalArgumentException illegalArgumentException) {
      throw new IOException("Android internal error", illegalArgumentException);
    } 
  }
  
  @Nullable
  public String getSelectedProtocol(SSLSocket paramSSLSocket) {
    String str = paramSSLSocket.getApplicationProtocol();
    return (str == null || str.isEmpty()) ? null : str;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\okhttp3\internal\platform\Android10Platform.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */