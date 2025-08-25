package com.huawei.hms.framework.network.grs.c;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class c {
  private static final String a = "c";
  
  public static String a(String paramString, Context paramContext) {
    if (TextUtils.isEmpty(paramString))
      return ""; 
    InputStream inputStream2 = null;
    InputStream inputStream1 = null;
    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
    try {
      InputStream inputStream = paramContext.getAssets().open(paramString);
      inputStream1 = inputStream;
      inputStream2 = inputStream;
      byte[] arrayOfByte = new byte[8192];
      while (true) {
        inputStream1 = inputStream;
        inputStream2 = inputStream;
        int i = inputStream.read(arrayOfByte);
        if (i != -1) {
          inputStream1 = inputStream;
          inputStream2 = inputStream;
          byteArrayOutputStream.write(arrayOfByte, 0, i);
          continue;
        } 
        inputStream1 = inputStream;
        inputStream2 = inputStream;
        byteArrayOutputStream.flush();
        inputStream1 = inputStream;
        inputStream2 = inputStream;
        String str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
        a(byteArrayOutputStream);
        a(inputStream);
        return str;
      } 
    } catch (IOException iOException) {
      inputStream1 = inputStream2;
      Logger.w(a, "local config file is not exist.filename is {%s}", new Object[] { paramString });
      a(byteArrayOutputStream);
      a(inputStream2);
      return "";
    } finally {}
    a(byteArrayOutputStream);
    a(inputStream1);
    throw paramString;
  }
  
  public static void a(Closeable paramCloseable) {
    if (paramCloseable != null)
      try {
        paramCloseable.close();
      } catch (IOException iOException) {
        Logger.e(a, "closeQuietly IOException", iOException);
      }  
  }
  
  public static void a(InputStream paramInputStream) {
    a(paramInputStream);
  }
  
  public static void a(OutputStream paramOutputStream) {
    a(paramOutputStream);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\c\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */