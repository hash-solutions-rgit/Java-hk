package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import java.util.Map;

public final class fc extends fh {
  private static void a(int paramInt, int[] paramArrayOfint) {
    for (byte b = 0; b < 9; b++) {
      byte b1 = 1;
      if ((1 << 8 - b & paramInt) != 0)
        b1 = 2; 
      paramArrayOfint[b] = b1;
    } 
  }
  
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) throws WriterException {
    if (paramf == f.c)
      return super.a(paramString, paramf, paramInt1, paramInt2, paramMap); 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Can only encode CODE_39, but got ");
    stringBuilder.append(paramf);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public boolean[] a(String paramString) {
    int i = paramString.length();
    if (i <= 80) {
      int[] arrayOfInt1 = new int[9];
      int k = i + 25;
      int j = 0;
      while (j < i) {
        int m = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(paramString.charAt(j));
        if (m >= 0) {
          a(az.a[m], arrayOfInt1);
          for (m = 0; m < 9; m++)
            k += arrayOfInt1[m]; 
          j++;
          continue;
        } 
        throw new IllegalArgumentException("Bad contents: error contents");
      } 
      boolean[] arrayOfBoolean = new boolean[k];
      a(148, arrayOfInt1);
      j = a(arrayOfBoolean, 0, arrayOfInt1, true);
      int[] arrayOfInt2 = new int[1];
      arrayOfInt2[0] = 1;
      k = j + a(arrayOfBoolean, j, arrayOfInt2, false);
      for (j = 0; j < i; j++) {
        int m = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(paramString.charAt(j));
        a(az.a[m], arrayOfInt1);
        k += a(arrayOfBoolean, k, arrayOfInt1, true);
        k += a(arrayOfBoolean, k, arrayOfInt2, false);
      } 
      a(148, arrayOfInt1);
      a(arrayOfBoolean, k, arrayOfInt1, true);
      return arrayOfBoolean;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Requested contents should be less than 80 digits long, but got ");
    stringBuilder.append(i);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fc.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */