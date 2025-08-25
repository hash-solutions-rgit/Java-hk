package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import com.huawei.hms.scankit.util.b;
import java.util.ArrayList;
import java.util.List;

public class aw {
  public List<au> a = new ArrayList<au>();
  
  private int b = 0;
  
  public void a(boolean paramBoolean1, byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean2) {
    float[] arrayOfFloat;
    if (paramBoolean1) {
      arrayOfFloat = LoadOpencvJNIUtil.multiBarcodeDetectLiteSo(paramArrayOfbyte, paramInt1, paramInt2);
    } else {
      arrayOfFloat = LoadOpencvJNIUtil.multiBarcodeDetect((byte[])arrayOfFloat, paramInt1, paramInt2, paramInt3, paramBoolean2);
    } 
    paramInt1 = 0;
    if (arrayOfFloat != null) {
      this.b = arrayOfFloat.length / 10;
    } else {
      this.b = 0;
    } 
    while (paramInt1 < this.b) {
      int i = paramInt1 * 10;
      if (b.a(arrayOfFloat, i)) {
        int j = i + 1;
        if (b.a(arrayOfFloat, j)) {
          int k = i + 2;
          if (b.a(arrayOfFloat, k)) {
            paramInt3 = i + 3;
            if (b.a(arrayOfFloat, paramInt3)) {
              paramInt2 = i + 4;
              if (b.a(arrayOfFloat, paramInt2)) {
                int m = i + 5;
                if (b.a(arrayOfFloat, m)) {
                  int n = i + 6;
                  if (b.a(arrayOfFloat, n)) {
                    int i1 = i + 7;
                    if (b.a(arrayOfFloat, i1)) {
                      int i2 = i + 8;
                      if (b.a(arrayOfFloat, i2)) {
                        int i3 = i + 9;
                        if (b.a(arrayOfFloat, i3)) {
                          au au = new au(arrayOfFloat[i], arrayOfFloat[j], arrayOfFloat[k], arrayOfFloat[paramInt3], arrayOfFloat[paramInt2], arrayOfFloat[m], arrayOfFloat[n], arrayOfFloat[i1], arrayOfFloat[i2], arrayOfFloat[i3]);
                          this.a.add(au);
                        } 
                      } 
                    } 
                  } 
                } 
              } 
            } 
          } 
        } 
      } 
      paramInt1++;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\aw.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */