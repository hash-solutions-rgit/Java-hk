package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import java.util.Map;

public class fd extends fh {
  private static int a(String paramString, int paramInt) {
    int j = paramString.length() - 1;
    int k = 0;
    int i = 1;
    while (j >= 0) {
      k += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(paramString.charAt(j)) * i;
      int m = i + 1;
      i = m;
      if (m > paramInt)
        i = 1; 
      j--;
    } 
    return k % 47;
  }
  
  private static int a(boolean[] paramArrayOfboolean, int paramInt, int[] paramArrayOfint) {
    int i = paramArrayOfint.length;
    byte b = 0;
    while (b < i) {
      boolean bool;
      if (paramArrayOfint[b] != 0) {
        bool = true;
      } else {
        bool = false;
      } 
      paramArrayOfboolean[paramInt] = bool;
      b++;
      paramInt++;
    } 
    return 9;
  }
  
  private static void a(int paramInt, int[] paramArrayOfint) {
    for (byte b = 0; b < 9; b++) {
      boolean bool = true;
      if ((1 << 8 - b & paramInt) == 0)
        bool = false; 
      paramArrayOfint[b] = bool;
    } 
  }
  
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) throws WriterException {
    if (paramf == f.d)
      return super.a(paramString, paramf, paramInt1, paramInt2, paramMap); 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Can only encode CODE_93, but got ");
    stringBuilder.append(paramf);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public boolean[] a(String paramString) {
    int i = paramString.length();
    if (i <= 80) {
      int[] arrayOfInt = new int[9];
      int j = paramString.length();
      a(ba.a[47], arrayOfInt);
      boolean[] arrayOfBoolean = new boolean[(j + 2 + 2) * 9 + 1];
      int k = 0;
      j = a(arrayOfBoolean, 0, arrayOfInt);
      while (k < i) {
        int m = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(paramString.charAt(k));
        if (m >= 0) {
          a(ba.a[m], arrayOfInt);
          j += a(arrayOfBoolean, j, arrayOfInt);
          k++;
          continue;
        } 
        throw new IllegalArgumentException("Bad contents: please check contents");
      } 
      k = a(paramString, 20);
      a(ba.a[k], arrayOfInt);
      j += a(arrayOfBoolean, j, arrayOfInt);
      StringBuilder stringBuilder1 = new StringBuilder();
      stringBuilder1.append(paramString);
      stringBuilder1.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(k));
      k = a(stringBuilder1.toString(), 15);
      a(ba.a[k], arrayOfInt);
      j += a(arrayOfBoolean, j, arrayOfInt);
      a(ba.a[47], arrayOfInt);
      arrayOfBoolean[j + a(arrayOfBoolean, j, arrayOfInt)] = true;
      return arrayOfBoolean;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Requested contents should be less than 80 digits long, but got ");
    stringBuilder.append(i);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\fd.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */