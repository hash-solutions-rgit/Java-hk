package com.huawei.hms.framework.network.grs.b;

import android.content.Context;
import android.os.SystemClock;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.c.a.a;
import com.huawei.hms.framework.network.grs.local.b;
import com.huawei.hms.framework.network.grs.local.model.a;
import com.huawei.hms.framework.network.grs.local.model.c;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class g extends b implements Callable<d> {
  private static final String b = "g";
  
  public g(String paramString1, int paramInt, a parama, Context paramContext, String paramString2) {
    super(paramString1, paramInt, parama, paramContext, paramString2);
  }
  
  private String h() {
    HashSet<String> hashSet = new HashSet();
    a a = b.a(d().getPackageName()).a();
    if (a == null) {
      Logger.w(b, "get local assets appGrs is null.");
      return "";
    } 
    Map map = a.b();
    if (map != null && !map.isEmpty()) {
      Iterator<Map.Entry> iterator1 = map.entrySet().iterator();
      while (iterator1.hasNext())
        hashSet.add(((c)((Map.Entry)iterator1.next()).getValue()).a()); 
      if (hashSet.isEmpty())
        return ""; 
      JSONObject jSONObject = new JSONObject();
      JSONArray jSONArray = new JSONArray();
      Iterator<String> iterator = hashSet.iterator();
      while (iterator.hasNext())
        jSONArray.put(iterator.next()); 
      try {
        jSONObject.put("services", jSONArray);
        Logger.v(b, "post service list is:%s,and appName is:%s", new Object[] { jSONObject.toString(), a.a() });
        return jSONObject.toString();
      } catch (JSONException jSONException) {}
    } 
    return "";
  }
  
  public d g() {
    long l1;
    String str = b;
    Logger.i(str, "Post call execute");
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
        httpsURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        l1 = l2;
        httpsURLConnection.setRequestMethod("POST");
        l1 = l2;
        httpsURLConnection.setDoOutput(true);
        l1 = l2;
        httpsURLConnection.setDoInput(true);
        l1 = l2;
        httpsURLConnection.connect();
        l1 = l2;
        OutputStream outputStream = httpsURLConnection.getOutputStream();
        l1 = l2;
        outputStream.write(h().getBytes());
        l1 = l2;
        outputStream.close();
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
        l = l5;
      } catch (IOException null) {
        l2 = l;
      } 
    } catch (IOException iOException) {
      l1 = 0L;
    } 
    long l4 = SystemClock.elapsedRealtime();
    long l3 = System.currentTimeMillis();
    Logger.w(b, "RequestCallableV2 run task catch IOException", iOException);
    this.a = new d(iOException, l4 - l2);
    l2 = l1;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\b\g.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */