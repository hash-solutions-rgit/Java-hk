package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class bv {
  private static final int[] a = new int[] { 0, 4, 1, 5 };
  
  private static final int[] b = new int[] { 6, 2, 7, 3 };
  
  private static final int[] c = new int[] { 8, 1, 1, 1, 1, 1, 1, 3 };
  
  private static final int[] d = new int[] { 7, 1, 1, 3, 1, 1, 1, 2, 1 };
  
  private static boolean e = false;
  
  private static float a(int[] paramArrayOfint1, int[] paramArrayOfint2, float paramFloat) {
    int m = paramArrayOfint1.length;
    boolean bool = false;
    int j = 0;
    int k = 0;
    int i = k;
    while (j < m) {
      k += paramArrayOfint1[j];
      i += paramArrayOfint2[j];
      j++;
    } 
    if (k < i)
      return Float.POSITIVE_INFINITY; 
    float f2 = k;
    float f3 = f2 / i;
    float f1 = 0.0F;
    for (i = bool; i < m; i++) {
      j = paramArrayOfint1[i];
      float f5 = paramArrayOfint2[i] * f3;
      float f4 = j;
      if (f4 > f5) {
        f4 -= f5;
      } else {
        f4 = f5 - f4;
      } 
      if (f4 > paramFloat * f3)
        return Float.POSITIVE_INFINITY; 
      f1 += f4;
    } 
    return f1 / f2;
  }
  
  public static cb a(ah paramah, Map<h, ?> paramMap, boolean paramBoolean) throws e {
    aj aj2 = paramah.c();
    a(false);
    List<aa[]> list2 = a(paramBoolean, aj2);
    aj aj1 = aj2;
    List<aa[]> list1 = list2;
    if (list2.isEmpty()) {
      aj1 = aj2.e();
      aj1.b();
      list1 = a(paramBoolean, aj1);
      a(true);
    } 
    return new cb(aj1, list1);
  }
  
  private static List<aa[]> a(boolean paramBoolean, aj paramaj) {
    ArrayList<aa[]> arrayList = new ArrayList();
    int i = 0;
    label33: while (true) {
      int j = 0;
      boolean bool = false;
      while (i < paramaj.d()) {
        float f;
        aa[] arrayOfAa = a(paramaj, i, j);
        if (arrayOfAa[0] == null && arrayOfAa[3] == null) {
          if (!bool)
            break; 
          for (aa[] arrayOfAa1 : arrayList) {
            j = i;
            if (arrayOfAa1[1] != null)
              j = (int)Math.max(i, arrayOfAa1[1].b()); 
            i = j;
            if (arrayOfAa1[3] != null)
              i = Math.max(j, (int)arrayOfAa1[3].b()); 
          } 
          i += 5;
          continue label33;
        } 
        arrayList.add(arrayOfAa);
        if (!paramBoolean)
          break; 
        if (arrayOfAa[2] != null) {
          i = (int)arrayOfAa[2].a();
          f = arrayOfAa[2].b();
        } else {
          i = (int)arrayOfAa[4].a();
          f = arrayOfAa[4].b();
        } 
        int k = (int)f;
        j = i;
        bool = true;
        i = k;
      } 
      break;
    } 
    return (List<aa[]>)arrayList;
  }
  
  public static void a(boolean paramBoolean) {
    e = paramBoolean;
  }
  
  private static void a(aa[] paramArrayOfaa1, aa[] paramArrayOfaa2, int[] paramArrayOfint) {
    for (byte b = 0; b < paramArrayOfint.length; b++)
      paramArrayOfaa1[paramArrayOfint[b]] = paramArrayOfaa2[b]; 
  }
  
  public static boolean a() {
    return e;
  }
  
  private static int[] a(aj paramaj, int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, int[] paramArrayOfint1, int[] paramArrayOfint2) {
    Arrays.fill(paramArrayOfint2, 0, paramArrayOfint2.length, 0);
    int i;
    for (i = 0; paramaj.a(paramInt1, paramInt2) && paramInt1 > 0 && i < 3; i++)
      paramInt1--; 
    int m = paramArrayOfint1.length;
    int k = 0;
    i = paramInt1;
    int j = paramInt1;
    paramInt1 = k;
    while (j < paramInt3) {
      if (paramaj.a(j, paramInt2) != paramBoolean) {
        paramArrayOfint2[paramInt1] = paramArrayOfint2[paramInt1] + 1;
      } else {
        if (paramInt1 == m - 1) {
          if (a(paramArrayOfint2, paramArrayOfint1, 0.8F) < 0.42F)
            return new int[] { i, j }; 
          i += paramArrayOfint2[0] + paramArrayOfint2[1];
          k = paramInt1 - 1;
          System.arraycopy(paramArrayOfint2, 2, paramArrayOfint2, 0, k);
          paramArrayOfint2[k] = 0;
          paramArrayOfint2[paramInt1] = 0;
          paramInt1--;
        } else {
          paramInt1++;
        } 
        paramArrayOfint2[paramInt1] = 1;
        int n = paramBoolean ^ true;
      } 
      j++;
    } 
    return (paramInt1 == m - 1 && a(paramArrayOfint2, paramArrayOfint1, 0.8F) < 0.42F) ? new int[] { i, j - 1 } : null;
  }
  
  private static aa[] a(aj paramaj, int paramInt1, int paramInt2) {
    int i = paramaj.d();
    int j = paramaj.c();
    aa[] arrayOfAa = new aa[8];
    a(arrayOfAa, a(paramaj, i, j, paramInt1, paramInt2, c), a);
    if (arrayOfAa[4] != null) {
      paramInt2 = (int)arrayOfAa[4].a();
      paramInt1 = (int)arrayOfAa[4].b();
    } 
    a(arrayOfAa, a(paramaj, i, j, paramInt1, paramInt2, d), b);
    return arrayOfAa;
  }
  
  private static aa[] a(aj paramaj, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int[] paramArrayOfint) {
    aa[] arrayOfAa = new aa[4];
    int[] arrayOfInt = new int[paramArrayOfint.length];
    while (true) {
      if (paramInt3 < paramInt1) {
        int[] arrayOfInt1 = a(paramaj, paramInt4, paramInt3, paramInt2, false, paramArrayOfint, arrayOfInt);
        if (arrayOfInt1 != null) {
          while (paramInt3 > 0) {
            int[] arrayOfInt2 = a(paramaj, paramInt4, --paramInt3, paramInt2, false, paramArrayOfint, arrayOfInt);
            if (arrayOfInt2 != null) {
              arrayOfInt1 = arrayOfInt2;
              continue;
            } 
            paramInt3++;
          } 
          float f2 = arrayOfInt1[0];
          float f1 = paramInt3;
          arrayOfAa[0] = new aa(f2, f1);
          arrayOfAa[1] = new aa(arrayOfInt1[1], f1);
          boolean bool1 = true;
          paramInt4 = paramInt3;
          paramInt3 = bool1;
          break;
        } 
        paramInt3 += 5;
        continue;
      } 
      boolean bool = false;
      paramInt4 = paramInt3;
      paramInt3 = bool;
      break;
    } 
    int j = paramInt4 + 1;
    int i = j;
    if (paramInt3 != 0) {
      int[] arrayOfInt1 = { (int)arrayOfAa[0].a(), (int)arrayOfAa[1].a() };
      i = j;
      paramInt3 = 0;
      while (i < paramInt1) {
        j = arrayOfInt1[0];
        int[] arrayOfInt2 = a(paramaj, j, i, paramInt2, false, paramArrayOfint, arrayOfInt);
        if (arrayOfInt2 != null && Math.abs(arrayOfInt1[0] - arrayOfInt2[0]) < 5 && Math.abs(arrayOfInt1[1] - arrayOfInt2[1]) < 5) {
          arrayOfInt1 = arrayOfInt2;
          paramInt3 = 0;
        } else {
          if (paramInt3 > 25)
            break; 
          paramInt3++;
        } 
        i++;
      } 
      i -= paramInt3 + 1;
      float f2 = arrayOfInt1[0];
      float f1 = i;
      arrayOfAa[2] = new aa(f2, f1);
      arrayOfAa[3] = new aa(arrayOfInt1[1], f1);
    } 
    if (i - paramInt4 < 10)
      Arrays.fill((Object[])arrayOfAa, (Object)null); 
    return arrayOfAa;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bv.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */