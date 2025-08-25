package com.huawei.hms.scankit.p;

public class aa {
  private final float a;
  
  private final float b;
  
  private int c = 0;
  
  public aa(float paramFloat1, float paramFloat2) {
    this.a = paramFloat1;
    this.b = paramFloat2;
  }
  
  public aa(float paramFloat1, float paramFloat2, int paramInt) {
    this.a = paramFloat1;
    this.b = paramFloat2;
    this.c = paramInt;
  }
  
  public static float a(aa paramaa1, aa paramaa2) {
    return r.a(paramaa1.a, paramaa1.b, paramaa2.a, paramaa2.b);
  }
  
  private static float a(aa paramaa1, aa paramaa2, aa paramaa3) {
    float f1 = paramaa2.a;
    float f2 = paramaa2.b;
    return (paramaa3.a - f1) * (paramaa1.b - f2) - (paramaa3.b - f2) * (paramaa1.a - f1);
  }
  
  public static void a(aa[] paramArrayOfaa) {
    boolean bool1;
    boolean bool2;
    aa aa5;
    float f2 = a(paramArrayOfaa[0], paramArrayOfaa[1]);
    float f1 = a(paramArrayOfaa[1], paramArrayOfaa[2]);
    float f3 = a(paramArrayOfaa[0], paramArrayOfaa[2]);
    int i = f1 cmp f2;
    if (i >= 0 && f1 >= f3) {
      aa2 = paramArrayOfaa[0];
      aa4 = paramArrayOfaa[1];
      aa5 = paramArrayOfaa[2];
      if (f2 > f3) {
        i = 0;
        bool2 = true;
        bool1 = true;
      } else {
        i = 0;
        bool1 = true;
        bool2 = true;
      } 
    } else if (f3 >= f1 && f3 >= f2) {
      aa2 = paramArrayOfaa[1];
      aa4 = paramArrayOfaa[0];
      aa5 = paramArrayOfaa[2];
      if (i > 0) {
        bool1 = false;
        bool2 = true;
      } else {
        bool2 = false;
        bool1 = true;
      } 
      i = 1;
    } else {
      aa2 = paramArrayOfaa[2];
      aa4 = paramArrayOfaa[0];
      aa5 = paramArrayOfaa[1];
      if (f1 > f1) {
        bool1 = false;
        bool2 = true;
      } else {
        bool2 = false;
        bool1 = true;
      } 
      i = 2;
    } 
    float[] arrayOfFloat = new float[3];
    arrayOfFloat[0] = f1;
    arrayOfFloat[1] = f3;
    arrayOfFloat[2] = f2;
    aa aa6 = aa2;
    aa aa3 = aa4;
    aa aa1 = aa5;
    if (cz.f % 2 == 0) {
      aa6 = aa2;
      aa3 = aa4;
      aa1 = aa5;
      if ((arrayOfFloat[i] / arrayOfFloat[bool1]) < 1.1D) {
        aa6 = paramArrayOfaa[bool1];
        aa3 = paramArrayOfaa[i];
        aa1 = paramArrayOfaa[bool2];
      } 
    } 
    aa aa4 = aa3;
    aa aa2 = aa1;
    if (a(aa3, aa6, aa1) < 0.0F) {
      aa2 = aa3;
      aa4 = aa1;
    } 
    paramArrayOfaa[0] = aa4;
    paramArrayOfaa[1] = aa6;
    paramArrayOfaa[2] = aa2;
  }
  
  public final float a() {
    return this.a;
  }
  
  public final float b() {
    return this.b;
  }
  
  public int c() {
    return this.c;
  }
  
  public final boolean equals(Object paramObject) {
    boolean bool = paramObject instanceof aa;
    boolean bool2 = false;
    boolean bool1 = bool2;
    if (bool) {
      paramObject = paramObject;
      bool1 = bool2;
      if (this.a == ((aa)paramObject).a) {
        bool1 = bool2;
        if (this.b == ((aa)paramObject).b)
          bool1 = true; 
      } 
    } 
    return bool1;
  }
  
  public final int hashCode() {
    return Float.floatToIntBits(this.a) * 31 + Float.floatToIntBits(this.b);
  }
  
  public final String toString() {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("(");
    stringBuilder.append(this.a);
    stringBuilder.append(',');
    stringBuilder.append(this.b);
    stringBuilder.append(')');
    return stringBuilder.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\aa.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */