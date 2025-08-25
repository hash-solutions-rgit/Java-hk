package com.huawei.hms.scankit.p;

import java.util.Map;

public class cm {
  private final aj a;
  
  private ab b;
  
  public cm(aj paramaj) {
    this.a = paramaj;
  }
  
  private float a(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    float f2 = b(paramInt1, paramInt2, paramInt3, paramInt4);
    paramInt3 = paramInt1 - paramInt3 - paramInt1;
    boolean bool = false;
    if (paramInt3 < 0) {
      f1 = paramInt1 / (paramInt1 - paramInt3);
      paramInt3 = 0;
    } else if (paramInt3 >= this.a.c()) {
      f1 = (this.a.c() - 1 - paramInt1) / (paramInt3 - paramInt1);
      paramInt3 = this.a.c() - 1;
    } else {
      f1 = 1.0F;
    } 
    float f3 = paramInt2;
    paramInt4 = (int)(f3 - (paramInt4 - paramInt2) * f1);
    if (paramInt4 < 0) {
      f1 = f3 / (paramInt2 - paramInt4);
      paramInt4 = bool;
    } else if (paramInt4 >= this.a.d()) {
      f1 = (this.a.d() - 1 - paramInt2) / (paramInt4 - paramInt2);
      paramInt4 = this.a.d() - 1;
    } else {
      f1 = 1.0F;
    } 
    float f1 = b(paramInt1, paramInt2, (int)(paramInt1 + (paramInt3 - paramInt1) * f1), paramInt4);
    return (Math.max(f2, f1) > Math.min(f2, f1) * 1.5D) ? Float.NaN : (f2 + f1 - 1.0F);
  }
  
  private float a(aa paramaa1, aa paramaa2) {
    float f1 = a((int)paramaa1.a(), (int)paramaa1.b(), (int)paramaa2.a(), (int)paramaa2.b());
    float f2 = a((int)paramaa2.a(), (int)paramaa2.b(), (int)paramaa1.a(), (int)paramaa1.b());
    return Float.isNaN(f1) ? (f2 / 7.0F) : (Float.isNaN(f2) ? (f1 / 7.0F) : ((f1 + f2) / 14.0F));
  }
  
  private static int a(aa paramaa1, aa paramaa2, aa paramaa3, float paramFloat) throws e {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: invokestatic a : (Lcom/huawei/hms/scankit/p/aa;Lcom/huawei/hms/scankit/p/aa;)F
    //   5: fload_3
    //   6: fdiv
    //   7: invokestatic a : (F)I
    //   10: aload_0
    //   11: aload_2
    //   12: invokestatic a : (Lcom/huawei/hms/scankit/p/aa;Lcom/huawei/hms/scankit/p/aa;)F
    //   15: fload_3
    //   16: fdiv
    //   17: invokestatic a : (F)I
    //   20: iadd
    //   21: iconst_2
    //   22: idiv
    //   23: bipush #7
    //   25: iadd
    //   26: istore #4
    //   28: iload #4
    //   30: iconst_3
    //   31: iand
    //   32: istore #6
    //   34: iload #4
    //   36: istore #5
    //   38: iload #6
    //   40: ifeq -> 141
    //   43: iload #4
    //   45: istore #5
    //   47: iload #6
    //   49: iconst_2
    //   50: if_icmpeq -> 132
    //   53: iload #6
    //   55: iconst_3
    //   56: if_icmpeq -> 62
    //   59: goto -> 147
    //   62: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   65: athrow
    //   66: astore #7
    //   68: aload_0
    //   69: aload_1
    //   70: invokestatic a : (Lcom/huawei/hms/scankit/p/aa;Lcom/huawei/hms/scankit/p/aa;)F
    //   73: fload_3
    //   74: fdiv
    //   75: f2i
    //   76: aload_0
    //   77: aload_2
    //   78: invokestatic a : (Lcom/huawei/hms/scankit/p/aa;Lcom/huawei/hms/scankit/p/aa;)F
    //   81: fload_3
    //   82: fdiv
    //   83: f2i
    //   84: iadd
    //   85: iconst_2
    //   86: idiv
    //   87: bipush #7
    //   89: iadd
    //   90: istore #4
    //   92: iload #4
    //   94: iconst_3
    //   95: iand
    //   96: istore #6
    //   98: iload #4
    //   100: istore #5
    //   102: iload #6
    //   104: ifeq -> 141
    //   107: iload #4
    //   109: istore #5
    //   111: iload #6
    //   113: iconst_2
    //   114: if_icmpeq -> 132
    //   117: iload #6
    //   119: iconst_3
    //   120: if_icmpeq -> 126
    //   123: goto -> 147
    //   126: iinc #4, 2
    //   129: goto -> 147
    //   132: iload #5
    //   134: iconst_1
    //   135: isub
    //   136: istore #4
    //   138: goto -> 147
    //   141: iload #5
    //   143: iconst_1
    //   144: iadd
    //   145: istore #4
    //   147: iload #4
    //   149: ireturn
    // Exception table:
    //   from	to	target	type
    //   0	28	66	com/huawei/hms/scankit/p/e
    //   62	66	66	com/huawei/hms/scankit/p/e
  }
  
  private aa a(aa paramaa) {
    float f2 = paramaa.a();
    float f3 = paramaa.b();
    int i = this.a.c();
    int j = this.a.d();
    float f1 = f2;
    if (f2 < 0.0F)
      f1 = 0.0F; 
    float f4 = (i - 1);
    f2 = f1;
    if (f1 > f4)
      f2 = f4; 
    f1 = f3;
    if (f3 < 0.0F)
      f1 = 0.0F; 
    f4 = (j - 1);
    f3 = f1;
    if (f1 > f4)
      f3 = f4; 
    return new aa(f2, f3);
  }
  
  private static aj a(aj paramaj, t paramt, int paramInt) throws e {
    return n.a().a(paramaj, paramInt, paramInt, paramt, true);
  }
  
  private k a(co paramco1, co paramco2, co paramco3, float paramFloat) throws e {
    aa[] arrayOfAa1;
    aa[] arrayOfAa2;
    int j = a(paramco1, paramco2, paramco3, paramFloat);
    cv cv1 = cv.a(j);
    int i = cv1.d();
    int k = (cv1.b()).length;
    cv cv2 = null;
    cv1 = cv2;
    if (k > 0) {
      float f5 = paramco2.a();
      float f4 = paramco1.a();
      float f1 = paramco3.a();
      float f6 = paramco2.b();
      float f7 = paramco1.b();
      float f2 = paramco3.b();
      float f3 = 1.0F - 3.0F / (i - 7);
      k = (int)(paramco1.a() + (f5 - f4 + f1 - paramco1.a()) * f3);
      int m = (int)(paramco1.b() + f3 * (f6 - f7 + f2 - paramco1.b()));
      i = 4;
      while (true) {
        if (i <= 16) {
          f1 = i;
          try {
            cf cf = a(paramFloat, k, m, f1);
            break;
          } catch (e e) {
            i <<= 1;
            continue;
          } 
        } 
        cv1 = null;
        break;
      } 
      if (cv1 != null && r.a(k, m, cv1.a(), cv1.b()) > 4.0F * paramFloat)
        cv1 = cv2; 
    } 
    t t = a(paramco1, paramco2, paramco3, (aa)cv1, j);
    aj aj1 = a(this.a, t, j);
    if (cv1 == null) {
      arrayOfAa2 = new aa[3];
      arrayOfAa2[0] = paramco3;
      arrayOfAa2[1] = paramco1;
      arrayOfAa2[2] = paramco2;
      arrayOfAa1 = arrayOfAa2;
    } else {
      arrayOfAa1 = new aa[] { paramco3, (aa)arrayOfAa1, paramco2, (aa)arrayOfAa2 };
    } 
    float[] arrayOfFloat = new float[8];
    arrayOfFloat[0] = 0.0F;
    arrayOfFloat[1] = 0.0F;
    float f = j;
    arrayOfFloat[2] = f;
    arrayOfFloat[3] = 0.0F;
    arrayOfFloat[4] = f;
    arrayOfFloat[5] = f;
    arrayOfFloat[6] = 0.0F;
    arrayOfFloat[7] = f;
    t.a(arrayOfFloat);
    aa aa2 = new aa(arrayOfFloat[0], arrayOfFloat[1]);
    aa aa1 = new aa(arrayOfFloat[2], arrayOfFloat[3]);
    aa aa3 = new aa(arrayOfFloat[4], arrayOfFloat[5]);
    return new k(aj1, arrayOfAa1, new aa[] { a(new aa(arrayOfFloat[6], arrayOfFloat[7])), a(aa2), a(aa1), a(aa3) }paramFloat);
  }
  
  private static t a(aa paramaa1, aa paramaa2, aa paramaa3, aa paramaa4, int paramInt) {
    float f1;
    float f2;
    float f3;
    float f4 = paramInt - 3.5F;
    if (paramaa4 != null) {
      f1 = paramaa4.a();
      float f = paramaa4.b();
      f2 = f4 - 3.0F;
      f3 = f;
    } else {
      float f6 = paramaa2.a();
      float f7 = paramaa1.a();
      f1 = paramaa3.a();
      f3 = paramaa2.b();
      f2 = paramaa1.b();
      float f5 = paramaa3.b();
      f1 = f6 - f7 + f1;
      f3 = f3 - f2 + f5;
      f5 = f4;
      f2 = f5;
    } 
    return t.a(3.5F, 3.5F, f4, 3.5F, f2, f2, 3.5F, f4, paramaa1.a(), paramaa1.b(), paramaa2.a(), paramaa2.b(), f1, f3, paramaa3.a(), paramaa3.b());
  }
  
  private float b(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    // Byte code:
    //   0: iload #4
    //   2: iload_2
    //   3: isub
    //   4: invokestatic abs : (I)I
    //   7: iload_3
    //   8: iload_1
    //   9: isub
    //   10: invokestatic abs : (I)I
    //   13: if_icmple -> 22
    //   16: iconst_1
    //   17: istore #5
    //   19: goto -> 25
    //   22: iconst_0
    //   23: istore #5
    //   25: iload #5
    //   27: ifeq -> 50
    //   30: iload_2
    //   31: istore #6
    //   33: iload_3
    //   34: istore #7
    //   36: iload #4
    //   38: istore_2
    //   39: iload #6
    //   41: istore_3
    //   42: iload_1
    //   43: istore #4
    //   45: iload_2
    //   46: istore_1
    //   47: goto -> 65
    //   50: iload_1
    //   51: istore #6
    //   53: iload_3
    //   54: istore_1
    //   55: iload #4
    //   57: istore #7
    //   59: iload_2
    //   60: istore #4
    //   62: iload #6
    //   64: istore_3
    //   65: iload_1
    //   66: iload_3
    //   67: isub
    //   68: invokestatic abs : (I)I
    //   71: istore #16
    //   73: iload #7
    //   75: iload #4
    //   77: isub
    //   78: invokestatic abs : (I)I
    //   81: istore #15
    //   83: iload #16
    //   85: ineg
    //   86: iconst_2
    //   87: idiv
    //   88: istore #12
    //   90: iconst_m1
    //   91: istore #9
    //   93: iload_3
    //   94: iload_1
    //   95: if_icmpge -> 104
    //   98: iconst_1
    //   99: istore #8
    //   101: goto -> 107
    //   104: iconst_m1
    //   105: istore #8
    //   107: iload #4
    //   109: iload #7
    //   111: if_icmpge -> 117
    //   114: iconst_1
    //   115: istore #9
    //   117: iload_1
    //   118: iload #8
    //   120: iadd
    //   121: istore #10
    //   123: iload_3
    //   124: istore_1
    //   125: iload #4
    //   127: istore_2
    //   128: iconst_0
    //   129: istore #6
    //   131: iload #5
    //   133: istore #11
    //   135: iload_1
    //   136: iload #10
    //   138: if_icmpeq -> 285
    //   141: iload #11
    //   143: ifeq -> 152
    //   146: iload_2
    //   147: istore #13
    //   149: goto -> 155
    //   152: iload_1
    //   153: istore #13
    //   155: iload #11
    //   157: ifeq -> 166
    //   160: iload_1
    //   161: istore #14
    //   163: goto -> 169
    //   166: iload_2
    //   167: istore #14
    //   169: iload #6
    //   171: iconst_1
    //   172: if_icmpne -> 181
    //   175: iconst_1
    //   176: istore #17
    //   178: goto -> 184
    //   181: iconst_0
    //   182: istore #17
    //   184: iload #6
    //   186: istore #5
    //   188: iload #17
    //   190: aload_0
    //   191: getfield a : Lcom/huawei/hms/scankit/p/aj;
    //   194: iload #13
    //   196: iload #14
    //   198: invokevirtual a : (II)Z
    //   201: if_icmpne -> 225
    //   204: iload #6
    //   206: iconst_2
    //   207: if_icmpne -> 219
    //   210: iload_1
    //   211: iload_2
    //   212: iload_3
    //   213: iload #4
    //   215: invokestatic a : (IIII)F
    //   218: freturn
    //   219: iload #6
    //   221: iconst_1
    //   222: iadd
    //   223: istore #5
    //   225: iload #12
    //   227: iload #15
    //   229: iadd
    //   230: istore #12
    //   232: iload #12
    //   234: istore #6
    //   236: iload_2
    //   237: istore #13
    //   239: iload #12
    //   241: ifle -> 266
    //   244: iload_2
    //   245: iload #7
    //   247: if_icmpne -> 253
    //   250: goto -> 289
    //   253: iload_2
    //   254: iload #9
    //   256: iadd
    //   257: istore #13
    //   259: iload #12
    //   261: iload #16
    //   263: isub
    //   264: istore #6
    //   266: iload_1
    //   267: iload #8
    //   269: iadd
    //   270: istore_1
    //   271: iload #6
    //   273: istore #12
    //   275: iload #13
    //   277: istore_2
    //   278: iload #5
    //   280: istore #6
    //   282: goto -> 135
    //   285: iload #6
    //   287: istore #5
    //   289: iload #5
    //   291: iconst_2
    //   292: if_icmpne -> 306
    //   295: iload #10
    //   297: iload #7
    //   299: iload_3
    //   300: iload #4
    //   302: invokestatic a : (IIII)F
    //   305: freturn
    //   306: ldc NaN
    //   308: freturn
  }
  
  protected final float a(aa paramaa1, aa paramaa2, aa paramaa3) {
    return (a(paramaa1, paramaa2) + a(paramaa1, paramaa3)) / 2.0F;
  }
  
  protected final cf a(float paramFloat1, int paramInt1, int paramInt2, float paramFloat2) throws e {
    int j = (int)(paramFloat2 * paramFloat1);
    int i = Math.max(0, paramInt1 - j);
    int k = Math.min(this.a.c() - 1, paramInt1 + j) - i;
    float f = k;
    paramFloat2 = 3.0F * paramFloat1;
    if (f >= paramFloat2) {
      paramInt1 = Math.max(0, paramInt2 - j);
      paramInt2 = Math.min(this.a.d() - 1, paramInt2 + j) - paramInt1;
      if (paramInt2 >= paramFloat2)
        return (new cg(this.a, i, paramInt1, k, paramInt2, paramFloat1, this.b)).a(); 
      throw e.a();
    } 
    throw e.a();
  }
  
  protected final k a(cq paramcq) throws e {
    co co2 = paramcq.b();
    co co3 = paramcq.c();
    co co1 = paramcq.a();
    try {
      float f = a(co2, co3, co1);
      if (f >= 1.0F)
        return a(co2, co3, co1, f); 
      throw e.a();
    } catch (e e) {
      float f = (co2.d() + co3.d() + co1.d()) / 3.0F;
      if (f >= 1.0F)
        return a(co2, co3, co1, f); 
      throw e.a();
    } 
  }
  
  public final k a(Map<h, ?> paramMap) throws e, e {
    ab ab1;
    if (paramMap == null) {
      ab1 = null;
    } else {
      ab1 = (ab)paramMap.get(h.h);
    } 
    this.b = ab1;
    return a((new cp(this.a, this.b)).a(paramMap));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\cm.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */