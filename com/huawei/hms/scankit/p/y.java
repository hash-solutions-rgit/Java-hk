package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.List;

public final class y {
  private final l a;
  
  private final List<m> b;
  
  public y(l paraml) {
    this.a = paraml;
    ArrayList<m> arrayList = new ArrayList();
    this.b = arrayList;
    arrayList.add(new m(paraml, new int[] { 1 }));
  }
  
  private m a(int paramInt) {
    if (paramInt >= this.b.size()) {
      List<m> list = this.b;
      m m = list.get(list.size() - 1);
      for (int i = this.b.size(); i <= paramInt; i++) {
        l l1 = this.a;
        m = m.b(new m(l1, new int[] { 1, l1.a(i - 1 + l1.d()) }));
        this.b.add(m);
      } 
    } 
    return this.b.get(paramInt);
  }
  
  public void a(int[] paramArrayOfint, int paramInt) {
    if (paramInt != 0) {
      int i = paramArrayOfint.length - paramInt;
      if (i > 0) {
        m m = a(paramInt);
        int[] arrayOfInt = new int[i];
        System.arraycopy(paramArrayOfint, 0, arrayOfInt, 0, i);
        arrayOfInt = (new m(this.a, arrayOfInt)).a(paramInt, 1).c(m)[1].a();
        int j = paramInt - arrayOfInt.length;
        for (paramInt = 0; paramInt < j; paramInt++)
          paramArrayOfint[i + paramInt] = 0; 
        System.arraycopy(arrayOfInt, 0, paramArrayOfint, i + j, arrayOfInt.length);
        return;
      } 
      try {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
        this("No data bytes provided");
        throw illegalArgumentException;
      } catch (Exception exception) {
        throw exception;
      } 
    } 
    try {
      IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
      this("No error correction bytes");
      throw illegalArgumentException;
    } catch (Exception exception) {
      throw exception;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\y.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */