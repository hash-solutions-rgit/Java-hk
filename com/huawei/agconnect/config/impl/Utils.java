package com.huawei.agconnect.config.impl;

import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;

public final class Utils {
  private static final int BUFF_SIZE = 4096;
  
  private static final String TAG = "Utils";
  
  public static void closeQuietly(Closeable paramCloseable) {
    if (paramCloseable != null)
      try {
        paramCloseable.close();
      } catch (IOException iOException) {
        Log.e("Utils", "Exception when closing the 'Closeable'.");
      }  
  }
  
  public static void copy(Reader paramReader, Writer paramWriter) throws IOException {
    copy(paramReader, paramWriter, new char[4096]);
  }
  
  public static void copy(Reader paramReader, Writer paramWriter, char[] paramArrayOfchar) throws IOException {
    while (true) {
      int i = paramReader.read(paramArrayOfchar);
      if (-1 != i) {
        paramWriter.write(paramArrayOfchar, 0, i);
        continue;
      } 
      break;
    } 
  }
  
  public static String toString(InputStream paramInputStream, String paramString) throws UnsupportedEncodingException, IOException {
    StringWriter stringWriter = new StringWriter();
    copy(new InputStreamReader(paramInputStream, paramString), stringWriter);
    return stringWriter.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\agconnect\config\impl\Utils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */