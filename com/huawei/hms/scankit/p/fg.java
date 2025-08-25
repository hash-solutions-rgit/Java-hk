package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import java.util.Map;

public final class fg extends fh {
  private static final int[] a = new int[] { 1, 1, 1, 1 };
  
  private static final int[] b = new int[] { 3, 1, 1 };
  
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) throws WriterException {
    if (paramf == f.i)
      return super.a(paramString, paramf, paramInt1, paramInt2, paramMap); 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Can only encode ITF, but got ");
    stringBuilder.append(paramf);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public boolean[] a(String paramString) {
    int i = paramString.length();
    if (i % 2 == 0) {
      if (i <= 80) {
        boolean[] arrayOfBoolean = new boolean[i * 9 + 9];
        int j = a(arrayOfBoolean, 0, a, true);
        for (byte b = 0; b < i; b += 2) {
          int m = Character.digit(paramString.charAt(b), 10);
          int k = Character.digit(paramString.charAt(b + 1), 10);
          int[] arrayOfInt = new int[10];
          for (byte b1 = 0; b1 < 5; b1++) {
            int n = b1 * 2;
            arrayOfInt[n] = bd.a[m][b1];
            arrayOfInt[n + 1] = bd.a[k][b1];
          } 
          j += a(arrayOfBoolean, j, arrayOfInt, true);
        } 
        a(arrayOfBoolean, j, b, true);
        return arrayOfBoolean;
      } 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("Requested contents should be less than 80 digits long, but got ");
      stringBuilder.append(i);
      throw new IllegalArgumentException(stringBuilder.toString());
    } 
    throw new IllegalArgumentException("The length of the input should be even");
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fg.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */