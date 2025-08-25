package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import java.nio.charset.Charset;
import java.util.Map;

public final class fl implements ec {
  private static aj a(fq paramfq, String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4) throws WriterException {
    paramfq.a(paramString, paramInt1);
    byte[][] arrayOfByte = paramfq.a().a(1, 4);
    paramInt1 = paramInt2 / (arrayOfByte[0]).length;
    paramInt2 = paramInt3 / arrayOfByte.length;
    if (paramInt1 >= paramInt2)
      paramInt1 = paramInt2; 
    return (paramInt1 > 1) ? a(paramfq.a().a(paramInt1, paramInt1 * 4), paramInt4) : a(arrayOfByte, paramInt4);
  }
  
  private static aj a(byte[][] paramArrayOfbyte, int paramInt) {
    int j = (paramArrayOfbyte[0]).length;
    int i = paramInt * 2;
    aj aj = new aj(j + i, paramArrayOfbyte.length + i);
    aj.a();
    i = aj.d() - paramInt - 1;
    j = 0;
    while (j < paramArrayOfbyte.length) {
      byte[] arrayOfByte = paramArrayOfbyte[j];
      for (byte b = 0; b < (paramArrayOfbyte[0]).length; b++) {
        if (arrayOfByte[b] == 1)
          aj.b(b + paramInt, i); 
      } 
      j++;
      i--;
    } 
    return aj;
  }
  
  private static byte[][] a(byte[][] paramArrayOfbyte) {
    byte[][] arrayOfByte = new byte[(paramArrayOfbyte[0]).length][paramArrayOfbyte.length];
    for (byte b = 0; b < paramArrayOfbyte.length; b++) {
      int i = paramArrayOfbyte.length - b - 1;
      if (i > 0 && i < paramArrayOfbyte.length)
        for (byte b1 = 0; b1 < (paramArrayOfbyte[0]).length; b1++)
          arrayOfByte[b1][i] = paramArrayOfbyte[b][b1];  
    } 
    return arrayOfByte;
  }
  
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) throws WriterException {
    fp fp;
    if (paramf == f.j) {
      fq fq = new fq();
      int i = 30;
      int j = 2;
      int m = j;
      int k = i;
      if (paramMap != null) {
        if (paramMap.containsKey(fw.g))
          fq.a(Boolean.valueOf(paramMap.get(fw.g).toString()).booleanValue()); 
        if (paramMap.containsKey(fw.h))
          fq.a(fo.valueOf(paramMap.get(fw.h).toString())); 
        if (paramMap.containsKey(fw.i)) {
          fp = (fp)paramMap.get(fw.i);
          fq.a(fp.b(), fp.a(), fp.d(), fp.c());
        } 
        if (paramMap.containsKey(fw.f))
          try {
            i = Integer.parseInt(paramMap.get(fw.f).toString());
          } catch (Exception null) {
            throw exception;
          }  
        if (paramMap.containsKey(fw.a))
          try {
            j = Integer.parseInt(paramMap.get(fw.a).toString());
          } catch (Exception exception) {
            throw exception;
          }  
        m = j;
        k = i;
        if (paramMap.containsKey(fw.b)) {
          fq.a(Charset.forName(paramMap.get(fw.b).toString()));
          k = i;
          m = j;
        } 
      } 
      return a(fq, (String)exception, m, paramInt1, paramInt2, k);
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Can only encode PDF_417, but got ");
    stringBuilder.append(fp);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fl.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */