package com.huawei.hianalytics.mn.no.st;

import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.no.b.pq;
import com.huawei.hianalytics.mn.no.mn.no;
import java.io.File;
import java.io.IOException;

public class mn {
  private String mn = no.a().getFilesDir().getPath();
  
  private String mn(String paramString) {
    File file = new File(no(paramString), "hianalytics_".concat(String.valueOf(paramString)));
    if (mn(file))
      return pq.mn(file); 
    String str = no.mn().no(no.mn.no);
    pq.mn(file, str);
    return str;
  }
  
  private void mn(String paramString1, String paramString2) {
    File file2 = new File(no(paramString1));
    File file1 = new File(no(paramString1), "hianalytics_".concat(String.valueOf(paramString1)));
    if (!file2.exists() && file2.mkdirs())
      com.huawei.hianalytics.mn.no.qr.mn.no("ComponentManager", "file directory is mkdirs"); 
    if (mn(file1)) {
      pq.mn(file1, paramString2);
      return;
    } 
    com.huawei.hianalytics.mn.no.qr.mn.op("ComponentManager", "refreshComponent():file is not found,and file is create failed");
  }
  
  private boolean mn(File paramFile) {
    if (paramFile.exists())
      return true; 
    try {
      return paramFile.createNewFile();
    } catch (IOException iOException) {
      com.huawei.hianalytics.mn.no.qr.mn.op("ComponentManager", "create new file error!");
      return false;
    } 
  }
  
  private char[] mn(String paramString1, String paramString2, String paramString3, String paramString4) {
    byte[] arrayOfByte1 = no.mn().no(paramString1);
    byte[] arrayOfByte2 = no.mn().no(paramString2);
    byte[] arrayOfByte3 = no.mn().no(paramString3);
    byte[] arrayOfByte4 = no.mn().no(paramString4);
    int i = arrayOfByte1.length;
    int j = i;
    if (i > arrayOfByte2.length)
      j = arrayOfByte2.length; 
    i = j;
    if (j > arrayOfByte3.length)
      i = arrayOfByte3.length; 
    j = i;
    if (i > arrayOfByte4.length)
      j = arrayOfByte4.length; 
    char[] arrayOfChar = new char[j];
    for (i = 0; i < j; i++)
      arrayOfChar[i] = (char)(arrayOfByte1[i] ^ arrayOfByte2[i] ^ arrayOfByte3[i] ^ arrayOfByte4[i]); 
    return arrayOfChar;
  }
  
  private String no(String paramString) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(this.mn);
    stringBuilder.append("/hms/component/".replace("component", paramString));
    return stringBuilder.toString();
  }
  
  private boolean no() {
    long l = com.huawei.hianalytics.mn.no.uv.mn.no(no.a(), "Privacy_MY", "assemblyFlash", -1L);
    if (-1L == l) {
      com.huawei.hianalytics.mn.no.qr.mn.no("ComponentManager", "First init components");
      return true;
    } 
    return (System.currentTimeMillis() - l > 31536000000L);
  }
  
  private String op() {
    return "f6040d0e807aaec325ecf44823765544e92905158169f694b282bf17388632cf95a83bae7d2d235c1f039b0df1dcca5fda619b6f7f459f2ff8d70ddb7b601592fe29fcae58c028f319b3b12495e67aa5390942a997a8cb572c8030b2df5c2b622608bea02b0c3e5d4dff3f72c9e3204049a45c0760cd3604af8d57f0e0c693cc";
  }
  
  public String mn() {
    String str1;
    String str2;
    String str3;
    String str4;
    String str5 = op();
    if (no()) {
      com.huawei.hianalytics.mn.no.qr.mn.no("ComponentManager", "refresh components");
      str3 = no.mn().no(no.mn.no);
      mn("aprpap", str3);
      str4 = no.mn().no(no.mn.no);
      mn("febdoc", str4);
      str2 = no.mn().no(no.mn.no);
      mn("marfil", str2);
      str1 = no.mn().no(no.mn.no);
      mn("maywnj", str1);
      com.huawei.hianalytics.mn.no.uv.mn.mn(no.a(), "Privacy_MY", "assemblyFlash", System.currentTimeMillis());
    } else {
      str3 = mn("aprpap");
      str4 = mn("febdoc");
      str2 = mn("marfil");
      str1 = mn("maywnj");
    } 
    char[] arrayOfChar = mn(str3, str4, str2, str5);
    byte[] arrayOfByte = no.mn().no(str1);
    return no.mn().mn(arrayOfChar, arrayOfByte);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\st\mn.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */