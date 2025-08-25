package com.huawei.hianalytics.mn.no.b;

import com.huawei.hianalytics.mn.no.qr.mn;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.zip.Deflater;

public final class pq {
  public static String mn(File paramFile) {
    IOException iOException1;
    IOException iOException2 = null;
    FileNotFoundException fileNotFoundException = null;
    mn mn2 = null;
    mn mn1 = mn2;
    try {
      FileInputStream fileInputStream = new FileInputStream();
      mn1 = mn2;
      this(paramFile);
      try {
        mn1 = new mn();
        this(1024);
        byte[] arrayOfByte = new byte[1024];
        while (true) {
          int i = fileInputStream.read(arrayOfByte);
          if (i != -1) {
            mn1.mn(arrayOfByte, i);
            continue;
          } 
          i = mn1.mn();
          if (i == 0)
            return ""; 
          return str;
        } 
      } catch (FileNotFoundException fileNotFoundException1) {
      
      } catch (IOException iOException) {
      
      } finally {
        FileInputStream fileInputStream1;
        paramFile = null;
      } 
      File file = paramFile;
      mn.op("StreamUtil", "getInfoFromFile(): No files need to be read");
      return "";
    } catch (FileNotFoundException fileNotFoundException1) {
      fileNotFoundException1 = fileNotFoundException;
      iOException1 = fileNotFoundException1;
      mn.op("StreamUtil", "getInfoFromFile(): No files need to be read");
      return "";
    } catch (IOException iOException) {
      iOException = iOException2;
      iOException1 = iOException;
      mn.op("StreamUtil", "getInfoFromFile(): stream.read or new string exception");
      return "";
    } finally {
      mn((Closeable)iOException1);
    } 
  }
  
  public static String mn(InputStream paramInputStream) {
    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
    try {
      byte[] arrayOfByte = new byte[1024];
      while (true) {
        int i = paramInputStream.read(arrayOfByte);
        if (i != -1) {
          byteArrayOutputStream.write(arrayOfByte, 0, i);
          continue;
        } 
        return byteArrayOutputStream.toString("UTF-8");
      } 
    } finally {
      mn(byteArrayOutputStream);
    } 
  }
  
  public static void mn(Closeable paramCloseable) {
    if (paramCloseable != null)
      try {
        paramCloseable.close();
        return;
      } catch (IOException iOException) {
        mn.op("StreamUtil", "closeQuietly(): Exception when closing the closeable!");
      }  
  }
  
  public static void mn(File paramFile, String paramString) {
    // Byte code:
    //   0: aconst_null
    //   1: astore #4
    //   3: aconst_null
    //   4: astore #5
    //   6: aconst_null
    //   7: astore #6
    //   9: aload #6
    //   11: astore_2
    //   12: new java/io/FileOutputStream
    //   15: astore_3
    //   16: aload #6
    //   18: astore_2
    //   19: aload_3
    //   20: aload_0
    //   21: invokespecial <init> : (Ljava/io/File;)V
    //   24: aload_3
    //   25: aload_1
    //   26: ldc 'UTF-8'
    //   28: invokevirtual getBytes : (Ljava/lang/String;)[B
    //   31: invokevirtual write : ([B)V
    //   34: aload_3
    //   35: invokevirtual flush : ()V
    //   38: aload_3
    //   39: invokestatic mn : (Ljava/io/Closeable;)V
    //   42: return
    //   43: astore_0
    //   44: aload_3
    //   45: astore_2
    //   46: goto -> 93
    //   49: astore_0
    //   50: aload_3
    //   51: astore_0
    //   52: goto -> 65
    //   55: astore_0
    //   56: aload_3
    //   57: astore_0
    //   58: goto -> 79
    //   61: astore_0
    //   62: goto -> 93
    //   65: aload_0
    //   66: astore_2
    //   67: ldc 'StreamUtil'
    //   69: ldc 'saveInfoToFile(): io exc from write info to file!'
    //   71: invokestatic op : (Ljava/lang/String;Ljava/lang/String;)V
    //   74: aload_0
    //   75: invokestatic mn : (Ljava/io/Closeable;)V
    //   78: return
    //   79: aload_0
    //   80: astore_2
    //   81: ldc 'StreamUtil'
    //   83: ldc 'saveInfoToFile(): No files need to be read'
    //   85: invokestatic op : (Ljava/lang/String;Ljava/lang/String;)V
    //   88: aload_0
    //   89: invokestatic mn : (Ljava/io/Closeable;)V
    //   92: return
    //   93: aload_2
    //   94: invokestatic mn : (Ljava/io/Closeable;)V
    //   97: aload_0
    //   98: athrow
    //   99: astore_0
    //   100: aload #5
    //   102: astore_0
    //   103: goto -> 79
    //   106: astore_0
    //   107: aload #4
    //   109: astore_0
    //   110: goto -> 65
    // Exception table:
    //   from	to	target	type
    //   12	16	99	java/io/FileNotFoundException
    //   12	16	106	java/io/IOException
    //   12	16	61	finally
    //   19	24	99	java/io/FileNotFoundException
    //   19	24	106	java/io/IOException
    //   19	24	61	finally
    //   24	38	55	java/io/FileNotFoundException
    //   24	38	49	java/io/IOException
    //   24	38	43	finally
    //   67	74	61	finally
    //   81	88	61	finally
  }
  
  private static void mn(OutputStream paramOutputStream) {
    if (paramOutputStream != null)
      try {
        paramOutputStream.close();
        return;
      } catch (IOException iOException) {
        mn.op("StreamUtil", "closeStream(): Exception: close OutputStream error!");
      }  
  }
  
  public static void mn(HttpURLConnection paramHttpURLConnection) {
    try {
      paramHttpURLConnection.getInputStream().close();
    } catch (Exception exception) {
      mn.op("StreamUtil", "closeQuietly(): Exception when connHttp.getInputStream()!,There may be no network, or no INTERNET permission");
    } 
    paramHttpURLConnection.disconnect();
    mn.mn("StreamUtil", " connHttp disconnect");
  }
  
  public static byte[] mn(byte[] paramArrayOfbyte) {
    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
    Deflater deflater = new Deflater();
    deflater.setInput(paramArrayOfbyte);
    deflater.finish();
    paramArrayOfbyte = new byte[1024];
    while (!deflater.finished())
      byteArrayOutputStream.write(paramArrayOfbyte, 0, deflater.deflate(paramArrayOfbyte)); 
    paramArrayOfbyte = byteArrayOutputStream.toByteArray();
    deflater.end();
    mn(byteArrayOutputStream);
    return paramArrayOfbyte;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\b\pq.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */