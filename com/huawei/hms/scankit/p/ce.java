package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Map;

public final class ce {
  private static final bw a = new bw();
  
  private static int a(int paramInt) {
    return 2 << paramInt;
  }
  
  private static int a(bs parambs, int paramInt1, int paramInt2, boolean paramBoolean) {
    byte b;
    if (paramBoolean) {
      b = 1;
    } else {
      b = -1;
    } 
    bq bq = null;
    int i = paramInt1 - b;
    if (a(parambs, i))
      bq = parambs.a(i).c(paramInt2); 
    if (bq != null) {
      if (paramBoolean) {
        paramInt1 = bq.e();
      } else {
        paramInt1 = bq.d();
      } 
      return paramInt1;
    } 
    bq = parambs.a(paramInt1).a(paramInt2);
    if (bq != null) {
      if (paramBoolean) {
        paramInt1 = bq.d();
      } else {
        paramInt1 = bq.e();
      } 
      return paramInt1;
    } 
    if (a(parambs, i))
      bq = parambs.a(i).a(paramInt2); 
    if (bq != null) {
      if (paramBoolean) {
        paramInt1 = bq.e();
      } else {
        paramInt1 = bq.d();
      } 
      return paramInt1;
    } 
    i = 0;
    paramInt2 = paramInt1;
    paramInt1 = i;
    while (true) {
      i = paramInt2 - b;
      if (a(parambs, i)) {
        bq[] arrayOfBq = parambs.a(i).b();
        int j = arrayOfBq.length;
        for (paramInt2 = 0; paramInt2 < j; paramInt2++) {
          bq bq1 = arrayOfBq[paramInt2];
          if (bq1 != null) {
            if (paramBoolean) {
              paramInt2 = bq1.e();
            } else {
              paramInt2 = bq1.d();
            } 
            return paramInt2 + b * paramInt1 * (bq1.e() - bq1.d());
          } 
        } 
        paramInt1++;
        paramInt2 = i;
        continue;
      } 
      bp bp = parambs.e();
      if (paramBoolean) {
        paramInt1 = bp.a();
      } else {
        paramInt1 = bp.b();
      } 
      return paramInt1;
    } 
  }
  
  private static int a(int[] paramArrayOfint) {
    int j = paramArrayOfint.length;
    int i = -1;
    for (byte b = 0; b < j; b++)
      i = Math.max(i, paramArrayOfint[b]); 
    return i;
  }
  
  private static int a(int[] paramArrayOfint1, int[] paramArrayOfint2, int paramInt) throws e {
    if ((paramArrayOfint2 == null || paramArrayOfint2.length <= paramInt / 2 + 3) && paramInt >= 0 && paramInt <= 512)
      return a.a(paramArrayOfint1, paramInt, paramArrayOfint2); 
    throw e.a();
  }
  
  private static bp a(bu parambu) throws e {
    if (parambu == null)
      return null; 
    int[] arrayOfInt = parambu.c();
    if (arrayOfInt == null)
      return null; 
    int n = a(arrayOfInt);
    int m = arrayOfInt.length;
    boolean bool = false;
    int k = 0;
    int i = 0;
    while (true) {
      j = i;
      if (k < m) {
        j = arrayOfInt[k];
        i += n - j;
        if (j > 0) {
          j = i;
          break;
        } 
        k++;
        continue;
      } 
      break;
    } 
    bq[] arrayOfBq = parambu.b();
    i = 0;
    k = j;
    while (k > 0 && arrayOfBq[i] == null) {
      k--;
      i++;
    } 
    m = arrayOfInt.length - 1;
    int j = bool;
    while (true) {
      i = j;
      if (m >= 0) {
        i = j + n - arrayOfInt[m];
        if (arrayOfInt[m] > 0)
          break; 
        m--;
        j = i;
        continue;
      } 
      break;
    } 
    for (j = arrayOfBq.length - 1; i > 0 && arrayOfBq[j] == null; j--)
      i--; 
    return parambu.a().a(k, i, parambu.e());
  }
  
  private static bq a(aj paramaj, int paramInt1, int paramInt2, boolean paramBoolean, int paramInt3, int paramInt4, int paramInt5, int paramInt6) {
    paramInt3 = b(paramaj, paramInt1, paramInt2, paramBoolean, paramInt3, paramInt4);
    int[] arrayOfInt = a(paramaj, paramInt1, paramInt2, paramBoolean, paramInt3, paramInt4);
    if (arrayOfInt == null)
      return null; 
    paramInt4 = r.a(arrayOfInt);
    if (paramBoolean) {
      paramInt1 = paramInt3 + paramInt4;
    } else {
      for (paramInt1 = 0; paramInt1 < arrayOfInt.length / 2; paramInt1++) {
        paramInt2 = arrayOfInt[paramInt1];
        arrayOfInt[paramInt1] = arrayOfInt[arrayOfInt.length - 1 - paramInt1];
        arrayOfInt[arrayOfInt.length - 1 - paramInt1] = paramInt2;
      } 
      paramInt2 = paramInt3 - paramInt4;
      paramInt1 = paramInt3;
      paramInt3 = paramInt2;
    } 
    if (!a(paramInt4, paramInt5, paramInt6))
      return null; 
    paramInt2 = bz.a(arrayOfInt);
    paramInt4 = ca.a(paramInt2);
    return (paramInt4 == -1) ? null : new bq(paramInt3, paramInt1, c(paramInt2), paramInt4);
  }
  
  private static bs a(bu parambu1, bu parambu2) throws e {
    if (parambu1 == null && parambu2 == null)
      return null; 
    bn bn = b(parambu1, parambu2);
    return (bn == null) ? null : new bs(bn, bp.a(a(parambu1), a(parambu2)));
  }
  
  private static bu a(aj paramaj, bp parambp, aa paramaa, boolean paramBoolean, int paramInt1, int paramInt2) {
    bu bu = new bu(parambp, paramBoolean);
    for (byte b = 0; b < 2; b++) {
      byte b1;
      if (b == 0) {
        b1 = 1;
      } else {
        b1 = -1;
      } 
      int i = (int)paramaa.a();
      int j;
      for (j = (int)paramaa.b(); j <= parambp.d() && j >= parambp.c(); j += b1) {
        bq bq = a(paramaj, 0, paramaj.c(), paramBoolean, i, j, paramInt1, paramInt2);
        if (bq != null) {
          bu.a(j, bq);
          if (paramBoolean) {
            i = bq.d();
          } else {
            i = bq.e();
          } 
        } 
      } 
    } 
    return bu;
  }
  
  private static i a(int paramInt, int[] paramArrayOfint1, int[] paramArrayOfint2, int[] paramArrayOfint3, int[][] paramArrayOfint, Map<h, ?> paramMap) throws e {
    int i = paramArrayOfint3.length;
    int[] arrayOfInt = new int[i];
    byte b = 100;
    while (b > 0) {
      byte b1;
      for (b1 = 0; b1 < i; b1++)
        paramArrayOfint1[paramArrayOfint3[b1]] = paramArrayOfint[b1][arrayOfInt[b1]]; 
      try {
        return a(paramArrayOfint1, paramInt, paramArrayOfint2, paramMap);
      } catch (e e) {
        if (i != 0) {
          b1 = 0;
          while (b1 < i) {
            if (arrayOfInt[b1] < (paramArrayOfint[b1]).length - 1) {
              arrayOfInt[b1] = arrayOfInt[b1] + 1;
              break;
            } 
            arrayOfInt[b1] = 0;
            if (b1 != i - 1) {
              b1++;
              continue;
            } 
            throw e.a();
          } 
          b--;
          continue;
        } 
        throw e.a();
      } 
    } 
    throw e.a();
  }
  
  public static i a(aj paramaj, aa paramaa1, aa paramaa2, aa paramaa3, aa paramaa4, int paramInt1, int paramInt2, Map<h, ?> paramMap) throws e {
    bp bp1 = new bp(paramaj, paramaa1, paramaa2, paramaa3, paramaa4);
    bp bp2 = null;
    paramaa4 = null;
    int i = 1;
    while (true) {
      bu bu1;
      bu bu2;
      bp bp = bp1;
      bp1 = bp2;
      if (paramaa1 != null)
        bu1 = a(paramaj, bp, paramaa1, true, paramInt1, paramInt2); 
      if (paramaa3 != null)
        bu2 = a(paramaj, bp, paramaa3, false, paramInt1, paramInt2); 
      bs bs = a(bu1, bu2);
      if (bs != null) {
        bp bp3 = bs.e();
        if (i) {
          if (bp3 != null) {
            bp bp4;
            boolean bool;
            bu bu;
            if (bp3.c() < bp.c() || bp3.d() > bp.d()) {
              i = 0;
              bu = bu1;
              bp4 = bp3;
              continue;
            } 
            bu.a(bp);
            int k = bu.b() + 1;
            bu.a(0, (bt)bp4);
            bu.a(k, bu2);
            if (bp4 != null) {
              bool = true;
            } else {
              bool = false;
            } 
            i = paramInt2;
            paramInt2 = 1;
            int j = paramInt1;
            while (paramInt2 <= k) {
              int m;
              int n;
              int i1;
              if (bool) {
                n = paramInt2;
              } else {
                n = k - paramInt2;
              } 
              if (bu.a(n) != null) {
                i1 = j;
                m = i;
              } else {
                bt bt;
                if (n == 0 || n == k) {
                  boolean bool1;
                  if (n == 0) {
                    bool1 = true;
                  } else {
                    bool1 = false;
                  } 
                  bt = new bu(bp, bool1);
                } else {
                  bt = new bt(bp);
                } 
                bu.a(n, bt);
                int i2 = bp.c();
                byte b = -1;
                paramInt1 = -1;
                while (true) {
                  i1 = j;
                  m = i;
                  if (i2 <= bp.d()) {
                    m = a((bs)bu, n, i2, bool);
                    if (m < 0 || m > bp.b()) {
                      if (paramInt1 == b)
                        continue; 
                      m = paramInt1;
                    } 
                    bq bq = a(paramaj, bp.a(), bp.b(), bool, m, i2, j, i);
                    if (bq != null) {
                      bt.a(i2, bq);
                      j = Math.min(j, bq.c());
                      i = Math.max(i, bq.c());
                      paramInt1 = m;
                    } 
                    continue;
                  } 
                  break;
                  i2++;
                } 
              } 
              paramInt2++;
              j = i1;
              i = m;
            } 
            return a((bs)bu, paramMap);
          } 
          continue;
        } 
        continue;
      } 
      throw e.a();
    } 
  }
  
  private static i a(bs parambs, Map<h, ?> paramMap) throws e {
    bo[][] arrayOfBo = a(parambs);
    a(parambs, arrayOfBo);
    ArrayList<Integer> arrayList1 = new ArrayList();
    int[] arrayOfInt = new int[parambs.c() * parambs.b()];
    ArrayList<int[]> arrayList = new ArrayList();
    ArrayList<Integer> arrayList2 = new ArrayList();
    boolean bool = false;
    byte b;
    for (b = 0; b < parambs.c(); b++) {
      for (int j = 0; j < parambs.b(); j = k) {
        bo[] arrayOfBo1 = arrayOfBo[b];
        int k = j + 1;
        int[] arrayOfInt2 = arrayOfBo1[k].a();
        j = parambs.b() * b + j;
        if (arrayOfInt2.length == 0) {
          arrayList1.add(Integer.valueOf(j));
        } else if (arrayOfInt2.length == 1) {
          arrayOfInt[j] = arrayOfInt2[0];
        } else {
          arrayList2.add(Integer.valueOf(j));
          arrayList.add(arrayOfInt2);
        } 
      } 
    } 
    int i = arrayList.size();
    int[][] arrayOfInt1 = new int[i][];
    for (b = bool; b < i; b++)
      arrayOfInt1[b] = arrayList.get(b); 
    return a(parambs.d(), arrayOfInt, ca.a(arrayList1), ca.a(arrayList2), arrayOfInt1, paramMap);
  }
  
  private static i a(int[] paramArrayOfint1, int paramInt, int[] paramArrayOfint2, Map<h, ?> paramMap) throws e, e {
    if (paramArrayOfint1.length != 0) {
      int j = 1 << paramInt + 1;
      int k = a(paramArrayOfint1, paramArrayOfint2, j);
      a(paramArrayOfint1, j);
      i i = br.a(paramArrayOfint1, String.valueOf(paramInt), paramMap);
      i.a(Integer.valueOf(k));
      i.b(Integer.valueOf(paramArrayOfint2.length));
      return i;
    } 
    throw e.a();
  }
  
  private static void a(bs parambs, bo[][] paramArrayOfbo) throws e {
    bo bo1 = paramArrayOfbo[0][1];
    int[] arrayOfInt = bo1.a();
    int i = parambs.b() * parambs.c() - a(parambs.d());
    if (arrayOfInt.length == 0) {
      if (i >= 1 && i <= 928) {
        bo1.a(i);
      } else {
        throw e.a();
      } 
    } else if (arrayOfInt[0] != i) {
      bo1.a(i);
    } 
  }
  
  private static void a(int[] paramArrayOfint, int paramInt) throws e {
    if (paramArrayOfint.length >= 4) {
      int i = paramArrayOfint[0];
      if (i <= paramArrayOfint.length) {
        if (i == 0)
          if (paramInt < paramArrayOfint.length) {
            paramArrayOfint[0] = paramArrayOfint.length - paramInt;
          } else {
            throw e.a();
          }  
        return;
      } 
      throw e.a();
    } 
    throw e.a();
  }
  
  private static boolean a(int paramInt1, int paramInt2, int paramInt3) {
    boolean bool;
    if (paramInt2 - 2 <= paramInt1 && paramInt1 <= paramInt3 + 2) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private static boolean a(bs parambs, int paramInt) {
    boolean bool = true;
    if (paramInt < 0 || paramInt > parambs.b() + 1)
      bool = false; 
    return bool;
  }
  
  private static int[] a(aj paramaj, int paramInt1, int paramInt2, boolean paramBoolean, int paramInt3, int paramInt4) {
    byte b;
    int[] arrayOfInt = new int[8];
    if (paramBoolean) {
      b = 1;
    } else {
      b = -1;
    } 
    byte b1 = 0;
    boolean bool = paramBoolean;
    while ((paramBoolean ? (paramInt3 < paramInt2) : (paramInt3 >= paramInt1)) && b1 < 8) {
      if (paramaj.a(paramInt3, paramInt4) == bool) {
        arrayOfInt[b1] = arrayOfInt[b1] + 1;
        paramInt3 += b;
        continue;
      } 
      b1++;
      int i = bool ^ true;
    } 
    if (b1 != 8) {
      if (paramBoolean)
        paramInt1 = paramInt2; 
      if (paramInt3 != paramInt1 || b1 != 7)
        return null; 
    } 
    return arrayOfInt;
  }
  
  private static bo[][] a(bs parambs) throws e {
    bo[][] arrayOfBo = new bo[parambs.c()][parambs.b() + 2];
    byte b1;
    for (b1 = 0; b1 < arrayOfBo.length; b1++) {
      for (byte b = 0; b < (arrayOfBo[b1]).length; b++)
        arrayOfBo[b1][b] = new bo(); 
    } 
    bt[] arrayOfBt = parambs.a();
    int i = arrayOfBt.length;
    byte b2 = 0;
    b1 = 0;
    while (b2 < i) {
      bt bt = arrayOfBt[b2];
      if (bt != null)
        for (bq bq : bt.b()) {
          if (bq != null) {
            int j = bq.h();
            if (j >= 0 && j < arrayOfBo.length)
              arrayOfBo[j][b1].a(bq.g()); 
          } 
        }  
      b1++;
      b2++;
    } 
    return arrayOfBo;
  }
  
  private static int b(aj paramaj, int paramInt1, int paramInt2, boolean paramBoolean, int paramInt3, int paramInt4) {
    byte b1;
    if (paramBoolean) {
      b1 = -1;
    } else {
      b1 = 1;
    } 
    byte b2 = 0;
    int i = paramInt3;
    while (b2 < 2) {
      while ((paramBoolean ? (i >= paramInt1) : (i < paramInt2)) && paramBoolean == paramaj.a(i, paramInt4)) {
        if (Math.abs(paramInt3 - i) > 2)
          return paramInt3; 
        i += b1;
      } 
      b1 = -b1;
      int j = paramBoolean ^ true;
      b2++;
    } 
    return i;
  }
  
  private static int b(int[] paramArrayOfint) {
    return (paramArrayOfint[0] - paramArrayOfint[2] + paramArrayOfint[4] - paramArrayOfint[6] + 9) % 9;
  }
  
  private static bn b(bu parambu1, bu parambu2) throws e {
    bn bn1;
    bn bn2;
    bu bu1 = null;
    if (parambu1 != null) {
      bn1 = parambu1.d();
      if (bn1 != null) {
        if (parambu2 != null) {
          bn2 = parambu2.d();
          if (bn2 != null && bn1.a() != bn2.a() && bn1.b() != bn2.b() && bn1.c() != bn2.c())
            return null; 
        } 
        return bn1;
      } 
    } 
    if (bn2 == null) {
      parambu1 = bu1;
    } else {
      bn1 = bn2.d();
    } 
    return bn1;
  }
  
  private static int[] b(int paramInt) {
    int[] arrayOfInt = new int[8];
    int j = 0;
    for (int i = 7;; i = k) {
      int n = paramInt & 0x1;
      int m = j;
      int k = i;
      if (n != j) {
        k = i - 1;
        if (k < 0)
          return arrayOfInt; 
        m = n;
      } 
      arrayOfInt[k] = arrayOfInt[k] + 1;
      paramInt >>= 1;
      j = m;
    } 
  }
  
  private static int c(int paramInt) {
    return b(b(paramInt));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ce.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */