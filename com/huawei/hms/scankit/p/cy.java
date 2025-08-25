package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.List;

public class cy {
  public static List<List<f>> a(int paramInt) {
    int i = paramInt;
    if (paramInt <= 0)
      i = 8191; 
    ArrayList<f> arrayList1 = new ArrayList();
    ArrayList<f> arrayList3 = new ArrayList();
    ArrayList<f> arrayList4 = new ArrayList();
    ArrayList<f> arrayList2 = new ArrayList();
    if (i > 0) {
      f[] arrayOfF = new f[13];
      f f = f.e;
      boolean bool = false;
      arrayOfF[0] = f;
      arrayOfF[1] = f.c;
      arrayOfF[2] = f.d;
      arrayOfF[3] = f.b;
      arrayOfF[4] = f.f;
      arrayOfF[5] = f.h;
      arrayOfF[6] = f.g;
      arrayOfF[7] = f.i;
      arrayOfF[8] = f.k;
      arrayOfF[9] = f.l;
      arrayOfF[10] = f.m;
      arrayOfF[11] = f.j;
      arrayOfF[12] = f.a;
      int[] arrayOfInt = new int[13];
      arrayOfInt[0] = 1;
      arrayOfInt[1] = 2;
      arrayOfInt[2] = 4;
      arrayOfInt[3] = 8;
      arrayOfInt[4] = 16;
      arrayOfInt[5] = 32;
      arrayOfInt[6] = 64;
      arrayOfInt[7] = 128;
      arrayOfInt[8] = 256;
      arrayOfInt[9] = 512;
      arrayOfInt[10] = 1024;
      arrayOfInt[11] = 2048;
      arrayOfInt[12] = 4096;
      if ((arrayOfInt[8] & i) != 0)
        arrayList1.add(arrayOfF[8]); 
      paramInt = bool;
      if ((arrayOfInt[11] & i) != 0) {
        arrayList4.add(arrayOfF[11]);
        paramInt = bool;
      } 
      while (paramInt < 13) {
        if ((arrayOfInt[paramInt] & i) != 0 && paramInt != 8 && paramInt != 11)
          if (paramInt == 4 || paramInt == 12) {
            arrayList2.add(arrayOfF[paramInt]);
          } else {
            arrayList3.add(arrayOfF[paramInt]);
          }  
        paramInt++;
      } 
    } 
    ArrayList<ArrayList<f>> arrayList = new ArrayList();
    arrayList.add(arrayList1);
    arrayList.add(arrayList3);
    arrayList.add(arrayList4);
    arrayList.add(arrayList2);
    return (List)arrayList;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */