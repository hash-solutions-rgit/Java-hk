package com.huawei.hms.scankit.p;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class cp {
  private static final b f = new b();
  
  private final aj a;
  
  private final List<co> b;
  
  private final List<co> c;
  
  private final int[] d;
  
  private final ab e;
  
  public cp(aj paramaj, ab paramab) {
    this.a = paramaj;
    this.b = new ArrayList<co>();
    this.d = new int[5];
    this.e = paramab;
    this.c = new ArrayList<co>();
  }
  
  private static double a(co paramco1, co paramco2) {
    double d1 = (paramco1.a() - paramco2.a());
    double d2 = (paramco1.b() - paramco2.b());
    return d1 * d1 + d2 * d2;
  }
  
  private float a(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    aj aj1 = this.a;
    int j = aj1.d();
    int[] arrayOfInt = a();
    int i;
    for (i = paramInt1; i >= 0 && !aj1.a(paramInt2, i) && arrayOfInt[1] <= paramInt3; i--)
      arrayOfInt[1] = arrayOfInt[1] + 1; 
    float f1 = Float.NaN;
    float f2 = f1;
    if (i >= 0)
      if (arrayOfInt[1] > paramInt3) {
        f2 = f1;
      } else {
        while (i >= 0 && aj1.a(paramInt2, i) && arrayOfInt[0] <= paramInt3) {
          arrayOfInt[0] = arrayOfInt[0] + 1;
          i--;
        } 
        if (arrayOfInt[0] > paramInt3)
          return Float.NaN; 
        for (i = paramInt1 + 1; i < j && !aj1.a(paramInt2, i) && arrayOfInt[1] <= paramInt3; i++)
          arrayOfInt[1] = arrayOfInt[1] + 1; 
        f2 = f1;
        if (i >= 0)
          if (arrayOfInt[1] > paramInt3) {
            f2 = f1;
          } else {
            while (i < j && aj1.a(paramInt2, i)) {
              arrayOfInt[2] = arrayOfInt[2] + 1;
              i++;
            } 
            paramInt1 = i;
            if (i == j)
              return Float.NaN; 
            while (paramInt1 < j && !aj1.a(paramInt2, paramInt1) && arrayOfInt[3] < paramInt3) {
              arrayOfInt[3] = arrayOfInt[3] + 1;
              paramInt1++;
            } 
            f2 = f1;
            if (paramInt1 != j)
              if (arrayOfInt[3] >= paramInt3) {
                f2 = f1;
              } else {
                while (paramInt1 < j && aj1.a(paramInt2, paramInt1) && arrayOfInt[4] < paramInt3) {
                  arrayOfInt[4] = arrayOfInt[4] + 1;
                  paramInt1++;
                } 
                if (arrayOfInt[4] >= paramInt3)
                  return Float.NaN; 
                if (Math.abs(arrayOfInt[0] + arrayOfInt[1] + arrayOfInt[2] + arrayOfInt[3] + arrayOfInt[4] - paramInt4) * 5 >= paramInt4 * 2)
                  return Float.NaN; 
                if (cz.d) {
                  if (a(arrayOfInt, true))
                    f1 = a(arrayOfInt, paramInt1); 
                  return f1;
                } 
                f2 = f1;
                if (a(arrayOfInt, false))
                  f2 = a(arrayOfInt, paramInt1); 
              }  
          }  
      }  
    return f2;
  }
  
  private float a(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
    aj aj1 = this.a;
    int j = aj1.d();
    int i;
    for (i = paramInt2; i <= paramInt3; i += paramInt3 - paramInt2) {
      int[] arrayOfInt = a();
      int k;
      for (k = paramInt1; k >= 0 && !aj1.a(i, k) && arrayOfInt[1] <= paramInt4; k--)
        arrayOfInt[1] = arrayOfInt[1] + 1; 
      if (k >= 0) {
        double d2 = arrayOfInt[1];
        double d1 = paramInt4 * 1.5D;
        if (d2 <= d1) {
          while (k >= 0 && aj1.a(i, k) && arrayOfInt[0] <= paramInt4) {
            arrayOfInt[0] = arrayOfInt[0] + 1;
            k--;
          } 
          if (arrayOfInt[0] <= paramInt4 / 2) {
            for (k = paramInt1 + 1; k < j && !aj1.a(i, k) && arrayOfInt[1] <= paramInt4; k++)
              arrayOfInt[1] = arrayOfInt[1] + 1; 
            if (k >= 0 && arrayOfInt[1] <= d1) {
              while (k < j && aj1.a(i, k)) {
                arrayOfInt[2] = arrayOfInt[2] + 1;
                k++;
              } 
              if (Math.abs(arrayOfInt[0] + arrayOfInt[1] + arrayOfInt[2] - paramInt5) * 5 < paramInt5 * 2 && d(arrayOfInt))
                return (k - arrayOfInt[1] / 2 - arrayOfInt[2]); 
            } 
          } 
        } 
      } 
    } 
    return Float.NaN;
  }
  
  private float a(int paramInt1, int paramInt2, int paramInt3, int paramInt4, boolean paramBoolean) {
    aj aj1 = this.a;
    int k = aj1.d();
    int[] arrayOfInt = a();
    int i;
    for (i = paramInt1; i >= 0 && aj1.a(paramInt2, i); i--)
      arrayOfInt[2] = arrayOfInt[2] + 1; 
    float f2 = Float.NaN;
    int j = i;
    if (i < 0)
      return Float.NaN; 
    while (j >= 0 && !aj1.a(paramInt2, j) && arrayOfInt[1] <= paramInt3) {
      arrayOfInt[1] = arrayOfInt[1] + 1;
      j--;
    } 
    float f1 = f2;
    if (j >= 0)
      if (arrayOfInt[1] > paramInt3) {
        f1 = f2;
      } else {
        while (j >= 0 && aj1.a(paramInt2, j) && arrayOfInt[0] <= paramInt3) {
          arrayOfInt[0] = arrayOfInt[0] + 1;
          j--;
        } 
        if (arrayOfInt[0] > paramInt3)
          return Float.NaN; 
        for (i = paramInt1 + 1; i < k && aj1.a(paramInt2, i); i++)
          arrayOfInt[2] = arrayOfInt[2] + 1; 
        paramInt1 = i;
        if (i == k)
          return Float.NaN; 
        while (paramInt1 < k && !aj1.a(paramInt2, paramInt1) && arrayOfInt[3] < paramInt3) {
          arrayOfInt[3] = arrayOfInt[3] + 1;
          paramInt1++;
        } 
        f1 = f2;
        if (paramInt1 != k)
          if (arrayOfInt[3] >= paramInt3) {
            f1 = f2;
          } else {
            while (paramInt1 < k && aj1.a(paramInt2, paramInt1) && arrayOfInt[4] < paramInt3) {
              arrayOfInt[4] = arrayOfInt[4] + 1;
              paramInt1++;
            } 
            if (arrayOfInt[4] >= paramInt3)
              return Float.NaN; 
            if (Math.abs(arrayOfInt[0] + arrayOfInt[1] + arrayOfInt[2] + arrayOfInt[3] + arrayOfInt[4] - paramInt4) * 5 >= paramInt4 * 2)
              return Float.NaN; 
            f1 = f2;
            if (a(arrayOfInt, paramBoolean))
              f1 = a(arrayOfInt, paramInt1); 
          }  
      }  
    return f1;
  }
  
  private static float a(int[] paramArrayOfint, int paramInt) {
    return (paramInt - paramArrayOfint[4] - paramArrayOfint[3]) - paramArrayOfint[2] / 2.0F;
  }
  
  private boolean a(int paramInt1, int paramInt2) {
    int[] arrayOfInt = a();
    int i;
    for (i = 0; paramInt1 >= i && paramInt2 >= i && this.a.a(paramInt2 - i, paramInt1 - i); i++)
      arrayOfInt[2] = arrayOfInt[2] + 1; 
    if (arrayOfInt[2] == 0)
      return false; 
    while (paramInt1 >= i && paramInt2 >= i && !this.a.a(paramInt2 - i, paramInt1 - i)) {
      arrayOfInt[1] = arrayOfInt[1] + 1;
      i++;
    } 
    if (arrayOfInt[1] == 0)
      return false; 
    while (paramInt1 >= i && paramInt2 >= i && this.a.a(paramInt2 - i, paramInt1 - i)) {
      arrayOfInt[0] = arrayOfInt[0] + 1;
      i++;
    } 
    if (arrayOfInt[0] == 0)
      return false; 
    int k = this.a.d();
    int m = this.a.c();
    int j = 1;
    while (true) {
      int n = paramInt1 + j;
      i = j;
      if (n < k) {
        int i1 = paramInt2 + j;
        i = j;
        if (i1 < m) {
          i = j;
          if (this.a.a(i1, n)) {
            arrayOfInt[2] = arrayOfInt[2] + 1;
            j++;
            continue;
          } 
        } 
      } 
      break;
    } 
    while (true) {
      int n = paramInt1 + i;
      if (n < k) {
        j = paramInt2 + i;
        if (j < m && !this.a.a(j, n)) {
          arrayOfInt[3] = arrayOfInt[3] + 1;
          i++;
          continue;
        } 
      } 
      break;
    } 
    if (arrayOfInt[3] == 0)
      return false; 
    while (true) {
      j = paramInt1 + i;
      if (j < k) {
        int n = paramInt2 + i;
        if (n < m && this.a.a(n, j)) {
          arrayOfInt[4] = arrayOfInt[4] + 1;
          i++;
          continue;
        } 
      } 
      break;
    } 
    return (arrayOfInt[4] == 0) ? false : a(arrayOfInt);
  }
  
  protected static boolean a(int[] paramArrayOfint) {
    boolean bool2 = false;
    byte b1 = 0;
    int i = 0;
    while (b1 < 5) {
      int j = paramArrayOfint[b1];
      if (j == 0)
        return false; 
      i += j;
      b1++;
    } 
    if (i < 7)
      return false; 
    float f2 = i / 7.0F;
    float f1 = 0.75F * f2;
    boolean bool1 = bool2;
    if (Math.abs(f2 - paramArrayOfint[0]) < f1) {
      bool1 = bool2;
      if (Math.abs(f2 - paramArrayOfint[1]) < f1) {
        bool1 = bool2;
        if (Math.abs(f2 * 3.0F - paramArrayOfint[2]) < 3.0F * f1) {
          bool1 = bool2;
          if (Math.abs(f2 - paramArrayOfint[3]) < f1) {
            bool1 = bool2;
            if (Math.abs(f2 - paramArrayOfint[4]) < f1)
              bool1 = true; 
          } 
        } 
      } 
    } 
    return bool1;
  }
  
  protected static boolean a(int[] paramArrayOfint, boolean paramBoolean) {
    float f1;
    boolean bool = false;
    byte b1 = 0;
    int i = 0;
    while (b1 < 5) {
      int j = paramArrayOfint[b1];
      if (j == 0)
        return false; 
      i += j;
      b1++;
    } 
    if (i < 7)
      return false; 
    float f2 = 0.5F;
    if (paramBoolean && cz.d) {
      f2 = 0.75F;
      f1 = 1.0F;
    } else {
      f1 = 3.0F;
    } 
    float f3 = i / 7.0F;
    f2 *= f3;
    paramBoolean = bool;
    if (Math.abs(f3 - paramArrayOfint[0]) < f2) {
      paramBoolean = bool;
      if (Math.abs(f3 - paramArrayOfint[1]) < f2) {
        paramBoolean = bool;
        if (Math.abs(3.0F * f3 - paramArrayOfint[2]) < f1 * f2) {
          paramBoolean = bool;
          if (Math.abs(f3 - paramArrayOfint[3]) < f2) {
            paramBoolean = bool;
            if (Math.abs(f3 - paramArrayOfint[4]) < f2)
              paramBoolean = true; 
          } 
        } 
      } 
    } 
    return paramBoolean;
  }
  
  private int[] a() {
    b(this.d);
    return this.d;
  }
  
  private co[] a(boolean paramBoolean) throws e {
    float f;
    Collections.sort(this.b, f);
    if (paramBoolean) {
      f = 0.4F;
    } else {
      f = 0.25F;
    } 
    double[] arrayOfDouble = new double[3];
    co[] arrayOfCo = new co[3];
    int i = 0;
    double d = Double.MAX_VALUE;
    label35: while (true) {
      int j = this.b.size();
      byte b1 = 2;
      if (i < j - 2) {
        co co = this.b.get(i);
        float f1 = co.d();
        j = i + 1;
        int k = j;
        double d1 = d;
        label33: while (true) {
          i = j;
          d = d1;
          if (k < this.b.size() - 1) {
            co co1 = this.b.get(k);
            double d2 = a(co, co1);
            i = k + 1;
            int m = i;
            float f2 = f1;
            byte b2 = b1;
            d = d1;
            while (true) {
              d1 = d;
              b1 = b2;
              f1 = f2;
              k = i;
              if (m < this.b.size()) {
                co co2 = this.b.get(m);
                if (co2.d() <= 1.4F * f2) {
                  arrayOfDouble[0] = d2;
                  arrayOfDouble[1] = a(co1, co2);
                  arrayOfDouble[b2] = a(co, co2);
                  Arrays.sort(arrayOfDouble);
                  d1 = Math.abs(arrayOfDouble[b2] - arrayOfDouble[1] * 2.0D) + Math.abs(arrayOfDouble[b2] - arrayOfDouble[0] * 2.0D);
                  double d3 = (arrayOfDouble[1] + arrayOfDouble[0] - arrayOfDouble[b2]) / Math.sqrt(arrayOfDouble[0]) * 2.0D * Math.sqrt(arrayOfDouble[1]);
                  if (d1 < d) {
                    if (Math.abs(d3) < f) {
                      arrayOfCo[0] = co;
                      arrayOfCo[1] = co1;
                      b1 = 2;
                      arrayOfCo[2] = co2;
                      d = d1;
                    } else {
                      b1 = 2;
                    } 
                    continue;
                  } 
                } 
                b1 = b2;
                continue;
              } 
              continue label33;
              m++;
              b2 = b1;
            } 
            break;
          } 
          continue label35;
        } 
        break;
      } 
      if (d != Double.MAX_VALUE)
        return arrayOfCo; 
      throw e.a();
    } 
  }
  
  private float b(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    aj aj1 = this.a;
    int j = aj1.d();
    int[] arrayOfInt = a();
    int i;
    for (i = paramInt1; i >= 0 && !aj1.a(paramInt2, i) && arrayOfInt[3] <= paramInt3; i--)
      arrayOfInt[3] = arrayOfInt[3] + 1; 
    float f2 = Float.NaN;
    float f1 = f2;
    if (i >= 0)
      if (arrayOfInt[3] > paramInt3) {
        f1 = f2;
      } else {
        while (i >= 0 && aj1.a(paramInt2, i) && arrayOfInt[2] <= paramInt3) {
          arrayOfInt[2] = arrayOfInt[2] + 1;
          i--;
        } 
        f1 = f2;
        if (i >= 0)
          if (arrayOfInt[2] > paramInt3) {
            f1 = f2;
          } else {
            while (i >= 0 && !aj1.a(paramInt2, i) && arrayOfInt[1] <= paramInt3) {
              arrayOfInt[1] = arrayOfInt[1] + 1;
              i--;
            } 
            f1 = f2;
            if (i >= 0)
              if (arrayOfInt[1] > paramInt3) {
                f1 = f2;
              } else {
                while (i >= 0 && aj1.a(paramInt2, i) && arrayOfInt[0] <= paramInt3) {
                  arrayOfInt[0] = arrayOfInt[0] + 1;
                  i--;
                } 
                if (arrayOfInt[0] > paramInt3)
                  return Float.NaN; 
                while (++paramInt1 < j && !aj1.a(paramInt2, paramInt1) && arrayOfInt[3] <= paramInt3) {
                  arrayOfInt[3] = arrayOfInt[3] + 1;
                  paramInt1++;
                } 
                f1 = f2;
                if (paramInt1 >= 0)
                  if (arrayOfInt[3] > paramInt3) {
                    f1 = f2;
                  } else {
                    while (paramInt1 < j && aj1.a(paramInt2, paramInt1)) {
                      arrayOfInt[4] = arrayOfInt[4] + 1;
                      paramInt1++;
                    } 
                    if (arrayOfInt[4] > paramInt3)
                      return Float.NaN; 
                    if (Math.abs(arrayOfInt[0] + arrayOfInt[1] + arrayOfInt[2] + arrayOfInt[3] + arrayOfInt[4] - paramInt4) * 5 >= paramInt4 * 2)
                      return Float.NaN; 
                    f1 = f2;
                    if (a(arrayOfInt, true))
                      f1 = a(arrayOfInt, paramInt1); 
                  }  
              }  
          }  
      }  
    return f1;
  }
  
  private float b(int paramInt1, int paramInt2, int paramInt3, int paramInt4, boolean paramBoolean) {
    aj aj1 = this.a;
    int k = aj1.c();
    int[] arrayOfInt = a();
    int i;
    for (i = paramInt1; i >= 0 && aj1.a(i, paramInt2); i--)
      arrayOfInt[2] = arrayOfInt[2] + 1; 
    float f2 = Float.NaN;
    int j = i;
    if (i < 0)
      return Float.NaN; 
    while (j >= 0 && !aj1.a(j, paramInt2) && arrayOfInt[1] <= paramInt3) {
      arrayOfInt[1] = arrayOfInt[1] + 1;
      j--;
    } 
    float f1 = f2;
    if (j >= 0)
      if (arrayOfInt[1] > paramInt3) {
        f1 = f2;
      } else {
        while (j >= 0 && aj1.a(j, paramInt2) && arrayOfInt[0] <= paramInt3) {
          arrayOfInt[0] = arrayOfInt[0] + 1;
          j--;
        } 
        if (arrayOfInt[0] > paramInt3)
          return Float.NaN; 
        while (++paramInt1 < k && aj1.a(paramInt1, paramInt2)) {
          arrayOfInt[2] = arrayOfInt[2] + 1;
          paramInt1++;
        } 
        i = paramInt1;
        if (paramInt1 == k)
          return Float.NaN; 
        while (i < k && !aj1.a(i, paramInt2) && arrayOfInt[3] < paramInt3) {
          arrayOfInt[3] = arrayOfInt[3] + 1;
          i++;
        } 
        f1 = f2;
        if (i != k)
          if (arrayOfInt[3] >= paramInt3) {
            f1 = f2;
          } else {
            while (i < k && aj1.a(i, paramInt2) && arrayOfInt[4] < paramInt3) {
              arrayOfInt[4] = arrayOfInt[4] + 1;
              i++;
            } 
            if (arrayOfInt[4] >= paramInt3)
              return Float.NaN; 
            if (Math.abs(arrayOfInt[0] + arrayOfInt[1] + arrayOfInt[2] + arrayOfInt[3] + arrayOfInt[4] - paramInt4) * 5 >= paramInt4)
              return Float.NaN; 
            f1 = f2;
            if (a(arrayOfInt, paramBoolean))
              f1 = a(arrayOfInt, i); 
          }  
      }  
    return f1;
  }
  
  private co[] b() throws e {
    co co2 = this.b.get(0);
    co co3 = this.b.get(1);
    co co1 = this.b.get(1);
    double d2 = a(co2, co3);
    double[] arrayOfDouble = new double[3];
    float f = Math.min(co2.d(), co3.d());
    Collections.sort(this.b, new c(f));
    byte b1 = 0;
    double d1;
    for (d1 = Double.MAX_VALUE; b1 < this.c.size(); d1 = d) {
      co co5 = this.c.get(b1);
      float f1 = co5.d();
      co co4 = co1;
      double d = d1;
      if (f1 <= 1.25F * f)
        if (f1 < 0.75F * f) {
          co4 = co1;
          d = d1;
        } else {
          arrayOfDouble[0] = d2;
          arrayOfDouble[1] = a(co3, co5);
          arrayOfDouble[2] = a(co2, co5);
          Arrays.sort(arrayOfDouble);
          double d3 = Math.abs(arrayOfDouble[2] - arrayOfDouble[1] * 2.0D) + Math.abs(arrayOfDouble[2] - arrayOfDouble[0] * 2.0D);
          double d4 = (arrayOfDouble[1] + arrayOfDouble[0] - arrayOfDouble[2]) / Math.sqrt(arrayOfDouble[0]) * 2.0D * Math.sqrt(arrayOfDouble[1]);
          co4 = co1;
          d = d1;
          if (d3 < d1) {
            co4 = co1;
            d = d1;
            if (Math.abs(d4) < 0.2D) {
              co4 = co5;
              d = d3;
            } 
          } 
        }  
      b1++;
      co1 = co4;
    } 
    if (d1 != Double.MAX_VALUE) {
      this.b.add(co1);
      return new co[] { this.b.get(0), this.b.get(1), this.b.get(2) };
    } 
    throw e.a();
  }
  
  private co[] c() throws e {
    int i = this.b.size();
    if (i >= 3) {
      float f = 0.0F;
      if (i > 3) {
        Iterator<co> iterator = this.b.iterator();
        float f2 = 0.0F;
        float f1;
        for (f1 = 0.0F; iterator.hasNext(); f1 += f4 * f4) {
          float f4 = ((co)iterator.next()).d();
          f2 += f4;
        } 
        float f3 = i;
        f2 /= f3;
        f1 = (float)Math.sqrt((f1 / f3 - f2 * f2));
        Collections.sort(this.b, new c(f2));
        f1 = Math.max(0.2F * f2, f1);
        for (i = 0; i < this.b.size() && this.b.size() > 3; i = j + 1) {
          int j = i;
          if (Math.abs(((co)this.b.get(i)).d() - f2) > f1) {
            this.b.remove(i);
            j = i - 1;
          } 
        } 
      } 
      if (this.b.size() > 3) {
        Iterator<co> iterator = this.b.iterator();
        float f1;
        for (f1 = f; iterator.hasNext(); f1 += ((co)iterator.next()).d());
        f1 /= this.b.size();
        Collections.sort(this.b, new a(f1));
        List<co> list = this.b;
        list.subList(3, list.size()).clear();
      } 
      double[] arrayOfDouble = new double[3];
      arrayOfDouble[0] = a((co)this.b.get(0), (co)this.b.get(1));
      arrayOfDouble[1] = a((co)this.b.get(1), (co)this.b.get(2));
      arrayOfDouble[2] = a((co)this.b.get(0), (co)this.b.get(2));
      Arrays.sort(arrayOfDouble);
      if (Math.abs((arrayOfDouble[1] + arrayOfDouble[0] - arrayOfDouble[2]) / Math.sqrt(arrayOfDouble[0]) * 2.0D * Math.sqrt(arrayOfDouble[1])) <= 0.25D)
        return new co[] { this.b.get(0), this.b.get(1), this.b.get(2) }; 
      throw e.a();
    } 
    throw e.a();
  }
  
  protected static boolean d(int[] paramArrayOfint) {
    boolean bool2 = false;
    byte b1 = 0;
    int i = 0;
    while (b1 < 3) {
      int j = paramArrayOfint[b1];
      if (j == 0)
        return false; 
      i += j;
      b1++;
    } 
    if (i < 7)
      return false; 
    float f1 = i / 7.0F;
    float f2 = 0.5F * f1;
    boolean bool1 = bool2;
    if (Math.abs(f1 - paramArrayOfint[0]) < f2) {
      bool1 = bool2;
      if (Math.abs(5.0F * f1 - paramArrayOfint[1]) < f2) {
        bool1 = bool2;
        if (Math.abs(f1 - paramArrayOfint[2]) < f2)
          bool1 = true; 
      } 
    } 
    return bool1;
  }
  
  private co[] d() throws e {
    Collections.sort(this.c, f);
    double[] arrayOfDouble = new double[3];
    co[] arrayOfCo = new co[3];
    byte b1 = 0;
    double d = Double.MAX_VALUE;
    while (b1 < this.b.size()) {
      co co = this.b.get(b1);
      float f = co.d();
      byte b2 = 0;
      while (b2 < this.c.size() - 1) {
        co co1 = this.c.get(b2);
        double d2 = (co1.d() / f);
        byte b3 = b1;
        double d1 = d;
        if (d2 <= 1.25D)
          if (d2 < 0.75D) {
            b3 = b1;
            d1 = d;
          } else {
            d2 = a(co, co1);
            if (Math.sqrt(d2) < (f * 13.0F)) {
              b3 = b1;
              d1 = d;
            } else {
              int i = b2 + 1;
              while (true) {
                b3 = b1;
                d1 = d;
                if (i < this.c.size()) {
                  co co2 = this.c.get(i);
                  d1 = (co2.d() / f);
                  if (d1 <= 1.25D && d1 >= 0.75D) {
                    arrayOfDouble[0] = d2;
                    arrayOfDouble[1] = a(co1, co2);
                    arrayOfDouble[2] = a(co, co2);
                    Arrays.sort(arrayOfDouble);
                    d1 = Math.abs(arrayOfDouble[2] - arrayOfDouble[1] * 2.0D) + Math.abs(arrayOfDouble[2] - arrayOfDouble[0] * 2.0D);
                    double d3 = (arrayOfDouble[1] + arrayOfDouble[0] - arrayOfDouble[2]) / Math.sqrt(arrayOfDouble[0]) * 2.0D * Math.sqrt(arrayOfDouble[1]);
                    if (d1 < d && Math.abs(d3) < 0.2D) {
                      arrayOfCo[0] = co;
                      arrayOfCo[1] = co1;
                      arrayOfCo[2] = co2;
                      d = d1;
                    } 
                  } 
                  i++;
                  continue;
                } 
                break;
              } 
            } 
          }  
        b2++;
        b1 = b3;
        d = d1;
      } 
      b1++;
    } 
    if (d != Double.MAX_VALUE)
      return arrayOfCo; 
    throw e.a();
  }
  
  private co[] e() throws e {
    float[] arrayOfFloat1;
    co co1;
    float[] arrayOfFloat2;
    co co2 = this.b.get(0);
    co co3 = this.b.get(1);
    if (co2.a() < co3.a()) {
      arrayOfFloat1 = new float[2];
      arrayOfFloat1[0] = co2.a();
      arrayOfFloat1[1] = co3.a();
    } else {
      arrayOfFloat1 = new float[2];
      arrayOfFloat1[0] = co3.a();
      arrayOfFloat1[1] = co2.a();
    } 
    if (co2.a() < co3.a()) {
      arrayOfFloat2 = new float[2];
      arrayOfFloat2[0] = co2.b();
      arrayOfFloat2[1] = co3.b();
    } else {
      arrayOfFloat2 = new float[2];
      arrayOfFloat2[0] = co3.b();
      arrayOfFloat2[1] = co2.b();
    } 
    float f2 = (co2.d() + co3.d()) / 2.0F;
    float f1 = (co2.d() + co3.d()) * 7.0F / 1.5F;
    if (Math.abs(arrayOfFloat1[0] - arrayOfFloat1[1]) > f1 && Math.abs(arrayOfFloat2[0] - arrayOfFloat2[1]) <= f1) {
      co1 = new co(arrayOfFloat1[0] + arrayOfFloat2[0] - arrayOfFloat2[1], arrayOfFloat2[0] + arrayOfFloat1[1] - arrayOfFloat1[0], f2, 0);
      this.b.add(co1);
    } else if (Math.abs(co1[0] - co1[1]) <= f1 && Math.abs(arrayOfFloat2[0] - arrayOfFloat2[1]) > f1) {
      if (co1[0] < co1[1]) {
        co1 = new co(co1[1] + arrayOfFloat2[0] - arrayOfFloat2[1], arrayOfFloat2[1] + co1[1] - co1[0], f2, 0);
        this.b.add(co1);
      } else {
        co1 = new co(co1[0] + arrayOfFloat2[1] - arrayOfFloat2[0], arrayOfFloat2[0] + co1[0] - co1[1], f2, 0);
        this.b.add(co1);
      } 
    } else if (Math.abs(co1[0] - co1[1]) > f1 && Math.abs(arrayOfFloat2[0] - arrayOfFloat2[1]) > f1) {
      co1 = new co((co1[0] + co1[1] + arrayOfFloat2[1] - arrayOfFloat2[0]) / 2.0F, (arrayOfFloat2[0] + arrayOfFloat2[1] + co1[0] - co1[1]) / 2.0F, f2, 0);
      this.b.add(co1);
    } 
    if (this.b.size() == 3)
      return new co[] { this.b.get(0), this.b.get(1), this.b.get(2) }; 
    throw e.a();
  }
  
  final cq a(Map<h, ?> paramMap) throws e {
    int n = this.a.d();
    int k = this.a.c();
    int j = n * 3 / 388;
    int i = j;
    if (j < 3)
      i = 3; 
    if (cz.h)
      i = 2; 
    int[] arrayOfInt = new int[5];
    int m = i - 1;
    while (m < n) {
      Object object1;
      int i1;
      b(arrayOfInt);
      int i2 = 0;
      j = 0;
      while (true) {
        i2++;
        object1 = SYNTHETIC_LOCAL_VARIABLE_9;
      } 
      if (d(arrayOfInt)) {
        i2 = k;
        i1 = j;
        j = i2;
        while (i1 > 2) {
          j -= arrayOfInt[i1];
          i1--;
        } 
        a(arrayOfInt, m, j);
        i1 = j;
      } else {
        i1 = k;
      } 
      Object object2 = object1;
      if (a(arrayOfInt, false)) {
        object2 = object1;
        if (a(arrayOfInt, m, i1, false))
          byte b1 = 2; 
      } 
      continue;
      m += j;
      i = j;
    } 
    arrayOfInt = null;
    if (this.b.size() > 2)
      arrayOfCo1 = a(true); 
    if (this.b.size() == 2) {
      if (((co)this.b.get(0)).d() > ((co)this.b.get(1)).d()) {
        i = 0;
      } else {
        i = 1;
      } 
      float f = Math.min(((co)this.b.get(0)).d(), ((co)this.b.get(1)).d());
      if ((Math.max(((co)this.b.get(0)).d(), ((co)this.b.get(1)).d()) / f) > 1.5D) {
        co co = this.b.get(i);
        this.b.clear();
        this.b.add(co);
      } 
    } 
    co[] arrayOfCo2 = arrayOfCo1;
    if (this.b.size() == 1) {
      arrayOfCo2 = arrayOfCo1;
      if (this.c.size() > 1)
        arrayOfCo2 = d(); 
    } 
    if (this.b.size() == 1 && this.c.size() == 1) {
      this.b.addAll(this.c);
      this.c.clear();
    } 
    co[] arrayOfCo1 = arrayOfCo2;
    if (this.b.size() == 2)
      try {
        arrayOfCo1 = b();
      } catch (e e) {
        co[] arrayOfCo = e();
      }  
    if (this.b.size() == 0) {
      this.b.addAll(this.c);
      if (this.b.size() < 20) {
        arrayOfCo1 = a(false);
      } else {
        arrayOfCo1 = c();
      } 
    } 
    if (arrayOfCo1 != null) {
      aa.a((aa[])arrayOfCo1);
      double d2 = a(arrayOfCo1[0], arrayOfCo1[1]);
      double d1 = a(arrayOfCo1[1], arrayOfCo1[2]);
      d2 = Math.sqrt(d2);
      d1 = Math.sqrt(d1);
      if ((this.a.d() * this.a.c()) / d2 * d1 <= 900.0D)
        return new cq(arrayOfCo1); 
      throw e.a();
    } 
    throw e.a();
  }
  
  protected final boolean a(int[] paramArrayOfint, int paramInt1, int paramInt2) {
    boolean bool = false;
    int i = paramArrayOfint[0] + paramArrayOfint[1] + paramArrayOfint[2];
    float f3 = (paramInt2 - i / 2);
    paramInt2 = (int)f3;
    float f2 = a(paramInt1, paramInt2, paramArrayOfint[1], i);
    float f1 = f2;
    if (Float.isNaN(f2)) {
      f2 = a(paramInt1, (int)(f3 - (paramArrayOfint[1] * 2 / 5)), (int)((paramArrayOfint[1] * 2 / 5) + f3), paramArrayOfint[1], i);
      f1 = f2;
      if (Float.isNaN(f2)) {
        f1 = f2;
        if (cz.d)
          f1 = b(paramInt1, paramInt2, paramArrayOfint[1], i); 
      } 
    } 
    if (!Float.isNaN(f1)) {
      f2 = i / 7.0F;
      paramInt2 = 0;
      while (true) {
        paramInt1 = bool;
        if (paramInt2 < this.c.size()) {
          co co = this.c.get(paramInt2);
          if (co.a(f2, f1, f3)) {
            this.c.set(paramInt2, co.b(f1, f3, f2));
            paramInt1 = 1;
            break;
          } 
          paramInt2++;
          continue;
        } 
        break;
      } 
      if (paramInt1 == 0) {
        co co = new co(f3, f1, f2);
        this.c.add(co);
        ab ab1 = this.e;
        if (ab1 != null)
          ab1.a(co); 
      } 
      return true;
    } 
    return false;
  }
  
  protected final boolean a(int[] paramArrayOfint, int paramInt1, int paramInt2, boolean paramBoolean) {
    boolean bool1 = false;
    boolean bool2 = false;
    int i = paramArrayOfint[0] + paramArrayOfint[1] + paramArrayOfint[2] + paramArrayOfint[3] + paramArrayOfint[4];
    paramInt2 = (int)a(paramArrayOfint, paramInt2);
    float f = a(paramInt1, paramInt2, paramArrayOfint[2], i, paramBoolean);
    if (!Float.isNaN(f)) {
      float f1 = i / 7.0F;
      paramInt1 = (int)f;
      float f2 = b(paramInt2, paramInt1, paramArrayOfint[2], i, paramBoolean);
      if (!Float.isNaN(f2) && a(paramInt1, (int)f2)) {
        if (!paramBoolean) {
          paramInt1 = 0;
          while (true) {
            paramInt2 = bool2;
            if (paramInt1 < this.b.size()) {
              co co = this.b.get(paramInt1);
              if (co.a(f1, f, f2)) {
                this.b.set(paramInt1, co.b(f, f2, f1));
                paramInt2 = 1;
                break;
              } 
              paramInt1++;
              continue;
            } 
            break;
          } 
          if (paramInt2 == 0) {
            co co = new co(f2, f, f1);
            this.b.add(co);
            ab ab1 = this.e;
            if (ab1 != null)
              ab1.a(co); 
          } 
          return true;
        } 
        paramInt2 = 0;
        while (true) {
          paramInt1 = bool1;
          if (paramInt2 < this.c.size()) {
            co co = this.c.get(paramInt2);
            if (co.a(f1, f, f2)) {
              this.c.set(paramInt2, co.b(f, f2, f1));
              paramInt1 = 1;
              break;
            } 
            paramInt2++;
            continue;
          } 
          break;
        } 
        if (paramInt1 == 0) {
          co co = new co(f2, f, f1);
          this.c.add(co);
          ab ab1 = this.e;
          if (ab1 != null)
            ab1.a(co); 
        } 
        return true;
      } 
    } 
    return false;
  }
  
  protected final void b(int[] paramArrayOfint) {
    for (byte b1 = 0; b1 < paramArrayOfint.length; b1++)
      paramArrayOfint[b1] = 0; 
  }
  
  protected final boolean b(int[] paramArrayOfint, int paramInt1, int paramInt2) {
    boolean bool = false;
    int i = paramArrayOfint[0] + paramArrayOfint[1] + paramArrayOfint[2] + paramArrayOfint[3] + paramArrayOfint[4];
    float f3 = a(paramArrayOfint, paramInt2);
    float f2 = a(paramInt1, (int)f3, paramArrayOfint[2], i, false);
    float f1 = f2;
    if (Float.isNaN(f2))
      f1 = a(paramInt1, (int)(f3 - (paramArrayOfint[2] / 2) - (paramArrayOfint[1] / 2)), (int)((paramArrayOfint[2] / 2) + f3 + (paramArrayOfint[3] / 2)), paramArrayOfint[1] + paramArrayOfint[2] + paramArrayOfint[3], i); 
    if (!Float.isNaN(f1)) {
      f2 = i / 7.0F;
      paramInt2 = 0;
      while (true) {
        paramInt1 = bool;
        if (paramInt2 < this.c.size()) {
          co co = this.c.get(paramInt2);
          if (co.a(f2, f1, f3)) {
            this.c.set(paramInt2, co.b(f1, f3, f2));
            paramInt1 = 1;
            break;
          } 
          paramInt2++;
          continue;
        } 
        break;
      } 
      if (paramInt1 == 0) {
        co co = new co(f3, f1, f2);
        this.c.add(co);
        ab ab1 = this.e;
        if (ab1 != null)
          ab1.a(co); 
      } 
      return true;
    } 
    return false;
  }
  
  protected final void c(int[] paramArrayOfint) {
    paramArrayOfint[0] = paramArrayOfint[2];
    paramArrayOfint[1] = paramArrayOfint[3];
    paramArrayOfint[2] = paramArrayOfint[4];
    paramArrayOfint[3] = 1;
    paramArrayOfint[4] = 0;
  }
  
  private static final class a implements Serializable, Comparator<co> {
    private final float a;
    
    private a(float param1Float) {
      this.a = param1Float;
    }
    
    public int a(co param1co1, co param1co2) {
      int i = Integer.compare(param1co2.c(), param1co1.c());
      return (i == 0) ? Float.compare(Math.abs(param1co1.d() - this.a), Math.abs(param1co2.d() - this.a)) : i;
    }
  }
  
  private static final class b implements Serializable, Comparator<co> {
    private b() {}
    
    public int a(co param1co1, co param1co2) {
      return Float.compare(param1co1.d(), param1co2.d());
    }
  }
  
  private static final class c implements Serializable, Comparator<co> {
    private final float a;
    
    private c(float param1Float) {
      this.a = param1Float;
    }
    
    public int a(co param1co1, co param1co2) {
      return Float.compare(Math.abs(param1co2.d() - this.a), Math.abs(param1co1.d() - this.a));
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cp.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */