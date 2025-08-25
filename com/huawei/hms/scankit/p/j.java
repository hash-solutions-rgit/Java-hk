package com.huawei.hms.scankit.p;

public final class j extends n {
  public aj a(aj paramaj, int paramInt1, int paramInt2, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14, float paramFloat15, float paramFloat16) throws e {
    return a(paramaj, paramInt1, paramInt2, t.a(paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramFloat8, paramFloat9, paramFloat10, paramFloat11, paramFloat12, paramFloat13, paramFloat14, paramFloat15, paramFloat16), false);
  }
  
  public aj a(aj paramaj, int paramInt1, int paramInt2, t paramt) throws e {
    if (paramInt1 > 0 && paramInt2 > 0) {
      aj aj1 = new aj(paramInt1, paramInt2);
      float[] arrayOfFloat = new float[10];
      for (byte b = 0; b < paramInt2; b++) {
        for (byte b1 = 0; b1 < paramInt1; b1++) {
          float f3 = b1;
          arrayOfFloat[0] = f3 - 0.2F + 0.5F;
          float f2 = b;
          float f1 = f2 + 0.5F;
          arrayOfFloat[1] = f1;
          arrayOfFloat[2] = f3 + 0.2F + 0.5F;
          arrayOfFloat[3] = f1;
          f3 += 0.5F;
          arrayOfFloat[4] = f3;
          arrayOfFloat[5] = f2 - 0.2F + 0.5F;
          arrayOfFloat[6] = f3;
          arrayOfFloat[7] = f2 + 0.2F + 0.5F;
          arrayOfFloat[8] = f3;
          arrayOfFloat[9] = f1;
          paramt.a(arrayOfFloat);
          int m = paramaj.c();
          int k = paramaj.d();
          byte b2 = 0;
          for (int i = 0;; i = i1) {
            int i1;
            if (b2 < 5) {
              i1 = b2 * 2;
              int i2 = (int)arrayOfFloat[i1];
              int i3 = (int)arrayOfFloat[i1 + 1];
              if (i2 < -1 || i2 > m || i3 < -1 || i3 > k) {
                i1 = i + 0;
              } else {
                i1 = i;
                try {
                  if (paramaj.a(i2, i3))
                    i1 = i + 1; 
                  b2++;
                  i = i1;
                } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                  throw e.a();
                } 
                continue;
              } 
            } else {
              if (i >= 3)
                aj1.b(b1, b); 
              break;
            } 
            b2++;
          } 
        } 
      } 
      return aj1;
    } 
    throw e.a();
  }
  
  public aj a(aj paramaj, int paramInt1, int paramInt2, t paramt, boolean paramBoolean) throws e {
    boolean bool;
    if ((cz.h && paramBoolean) || (!cz.h && !paramBoolean)) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool ? b(paramaj, paramInt1, paramInt2, paramt) : a(paramaj, paramInt1, paramInt2, paramt);
  }
  
  public aj b(aj paramaj, int paramInt1, int paramInt2, t paramt) throws e {
    if (paramInt1 > 0 && paramInt2 > 0) {
      aj aj1 = new aj(paramInt1, paramInt2);
      int i = paramInt1 * 2;
      float[] arrayOfFloat = new float[i];
      for (paramInt1 = 0; paramInt1 < paramInt2; paramInt1++) {
        float f = paramInt1;
        byte b;
        for (b = 0; b < i; b += 2) {
          arrayOfFloat[b] = (b / 2) + 0.5F;
          arrayOfFloat[b + 1] = f + 0.5F;
        } 
        paramt.a(arrayOfFloat);
        int k = paramaj.c();
        int m = paramaj.d();
        for (b = 0;; b += 2) {
          if (b < i) {
            int i2 = (int)arrayOfFloat[b];
            int i1 = (int)arrayOfFloat[b + 1];
            if (i2 < -1 || i2 > k || i1 < -1 || i1 > m) {
              aj1.b(b / 2, paramInt1);
            } else {
              try {
                if (paramaj.a(i2, i1))
                  aj1.b(b / 2, paramInt1); 
                b += 2;
              } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                throw e.a();
              } 
              continue;
            } 
          } else {
            break;
          } 
        } 
      } 
      return aj1;
    } 
    throw e.a();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\j.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */