package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import java.util.Map;

public abstract class fh implements ec {
  protected static int a(boolean[] paramArrayOfboolean, int paramInt, int[] paramArrayOfint, boolean paramBoolean) {
    int j = paramArrayOfint.length;
    byte b1 = 0;
    byte b2 = 0;
    int i = paramInt;
    paramInt = b2;
    while (b1 < j) {
      int m = paramArrayOfint[b1];
      b2 = 0;
      while (b2 < m) {
        paramArrayOfboolean[i] = paramBoolean;
        b2++;
        i++;
      } 
      paramInt += m;
      int k = paramBoolean ^ true;
      b1++;
    } 
    return paramInt;
  }
  
  private static aj a(boolean[] paramArrayOfboolean, int paramInt1, int paramInt2, int paramInt3) {
    int i = paramArrayOfboolean.length;
    int j = paramInt3 + i;
    paramInt1 = Math.max(paramInt1, j);
    paramInt3 = Math.max(1, paramInt2);
    j = paramInt1 / j;
    paramInt2 = (paramInt1 - i * j) / 2;
    aj aj = new aj(paramInt1, paramInt3);
    paramInt1 = 0;
    while (paramInt1 < i) {
      if (paramArrayOfboolean[paramInt1])
        aj.a(paramInt2, 0, j, paramInt3); 
      paramInt1++;
      paramInt2 += j;
    } 
    return aj;
  }
  
  public int a() {
    return 10;
  }
  
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) throws WriterException {
    if (!paramString.isEmpty()) {
      if (paramInt1 >= 0 && paramInt2 >= 0) {
        int j = a();
        int i = j;
        if (paramMap != null) {
          i = j;
          if (paramMap.containsKey(fw.f))
            try {
              i = Integer.parseInt(paramMap.get(fw.f).toString());
            } catch (NumberFormatException numberFormatException) {
              throw new IllegalArgumentException("EncodeHintType MARGIN can not format integer");
            }  
        } 
        return a(a((String)numberFormatException), paramInt1, paramInt2, i);
      } 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("Negative size is not allowed. Input: ");
      stringBuilder.append(paramInt1);
      stringBuilder.append('x');
      stringBuilder.append(paramInt2);
      throw new IllegalArgumentException(stringBuilder.toString());
    } 
    throw new IllegalArgumentException("Found empty contents");
  }
  
  public abstract boolean[] a(String paramString);
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fh.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */