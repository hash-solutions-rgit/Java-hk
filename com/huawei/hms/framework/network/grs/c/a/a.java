package com.huawei.hms.framework.network.grs.c.a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.c.b.c;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;

public class a {
  public static HttpsURLConnection a(String paramString1, Context paramContext, String paramString2) {
    if (TextUtils.isEmpty(paramString1))
      return null; 
    URLConnection uRLConnection = (new URL(paramString1)).openConnection();
    if (uRLConnection instanceof HttpsURLConnection) {
      uRLConnection = uRLConnection;
      try {
        uRLConnection.setSSLSocketFactory(com.huawei.hms.framework.network.grs.c.b.a.a(paramContext));
        uRLConnection.setHostnameVerifier((HostnameVerifier)c.b);
      } catch (IllegalArgumentException illegalArgumentException) {
        Logger.w("URLConnectionHelper", "init https ssl socket failed.");
      } 
      uRLConnection.setConnectTimeout(10000);
      uRLConnection.setReadTimeout(10000);
      paramString2 = com.huawei.hms.framework.network.grs.c.a.b(paramContext, "NetworkKit-grs", paramString2);
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("request to grs server with a User-Agent header is:");
      stringBuilder.append(paramString2);
      Logger.d("URLConnectionHelper", stringBuilder.toString());
      uRLConnection.setRequestProperty("User-Agent", paramString2);
      return (HttpsURLConnection)uRLConnection;
    } 
    Logger.w("URLConnectionHelper", "urlConnection is not an instance of HttpsURLConnection");
    return null;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\c\a\a.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */