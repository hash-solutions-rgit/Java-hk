package com.huawei.hms.framework.network.grs.b;

import android.content.Context;
import android.os.SystemClock;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.c.a.a;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.net.ssl.HttpsURLConnection;

public class f extends b implements Callable<d> {
  private static final String b = "f";
  
  public f(String paramString1, int paramInt, a parama, Context paramContext, String paramString2) {
    super(paramString1, paramInt, parama, paramContext, paramString2);
  }
  
  public d g() {
    String str = b;
    Logger.i(str, "Get call execute");
    long l2 = 0L;
    try {
      long l = SystemClock.elapsedRealtime();
      l1 = l2;
      try {
        l2 = System.currentTimeMillis();
        l1 = l2;
        HttpsURLConnection httpsURLConnection = a.a(a(), d(), e());
        InputStream inputStream = null;
        if (httpsURLConnection == null) {
          l1 = l2;
          Logger.w(str, "create HttpsURLConnection instance by url return null.");
          return null;
        } 
        l1 = l2;
        httpsURLConnection.setRequestMethod("GET");
        l1 = l2;
        httpsURLConnection.connect();
        l1 = l2;
        int i = httpsURLConnection.getResponseCode();
        if (i == 200) {
          byte[] arrayOfByte;
          try {
            InputStream inputStream1 = httpsURLConnection.getInputStream();
            inputStream = inputStream1;
            byte[] arrayOfByte1 = IoUtils.toByteArray(inputStream1);
          } finally {
            l1 = l2;
            IoUtils.closeSecure((InputStream)arrayOfByte);
            l1 = l2;
          } 
        } else {
          inputStream = null;
        } 
        l1 = l2;
        Map<String, List<String>> map = httpsURLConnection.getHeaderFields();
        l1 = l2;
        httpsURLConnection.disconnect();
        l1 = l2;
        long l6 = SystemClock.elapsedRealtime();
        l1 = l2;
        long l5 = System.currentTimeMillis();
        l1 = l2;
        d d = new d();
        l1 = l2;
        this(i, map, (byte[])inputStream, l6 - l);
        l1 = l2;
        this.a = d;
        l1 = l5;
      } catch (IOException null) {
        l2 = l;
      } 
    } catch (IOException iOException) {
      l1 = 0L;
    } 
    long l4 = SystemClock.elapsedRealtime();
    long l3 = System.currentTimeMillis();
    Logger.w(b, "RequestCallable run task catch IOException", iOException);
    this.a = new d(iOException, l4 - l2);
    l2 = l1;
    long l1 = l3;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\b\f.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */