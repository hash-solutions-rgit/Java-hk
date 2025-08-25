package com.huawei.hms.scankit.p;

final class bp {
  private final aj a;
  
  private final aa b;
  
  private final aa c;
  
  private final aa d;
  
  private final aa e;
  
  private final int f;
  
  private final int g;
  
  private final int h;
  
  private final int i;
  
  bp(aj paramaj, aa paramaa1, aa paramaa2, aa paramaa3, aa paramaa4) throws e {
    boolean bool1;
    boolean bool2 = false;
    if (paramaa1 == null || paramaa2 == null) {
      bool1 = true;
    } else {
      bool1 = false;
    } 
    if (paramaa3 == null || paramaa4 == null)
      bool2 = true; 
    if (!bool1 || !bool2) {
      aa aa1;
      aa aa2;
      if (bool1) {
        aa1 = new aa(0.0F, paramaa3.b());
        aa2 = new aa(0.0F, paramaa4.b());
      } else {
        aa1 = paramaa1;
        aa2 = paramaa2;
        if (bool2) {
          paramaa3 = new aa((paramaj.c() - 1), paramaa1.b());
          paramaa4 = new aa((paramaj.c() - 1), paramaa2.b());
          aa2 = paramaa2;
          aa1 = paramaa1;
        } 
      } 
      this.a = paramaj;
      this.b = aa1;
      this.c = aa2;
      this.d = paramaa3;
      this.e = paramaa4;
      this.f = (int)Math.min(aa1.a(), aa2.a());
      this.g = (int)Math.max(paramaa3.a(), paramaa4.a());
      this.h = (int)Math.min(aa1.b(), paramaa3.b());
      this.i = (int)Math.max(aa2.b(), paramaa4.b());
      return;
    } 
    throw e.a();
  }
  
  bp(bp parambp) {
    this.a = parambp.a;
    this.b = parambp.b;
    this.c = parambp.c;
    this.d = parambp.d;
    this.e = parambp.e;
    this.f = parambp.f;
    this.g = parambp.g;
    this.h = parambp.h;
    this.i = parambp.i;
  }
  
  static bp a(bp parambp1, bp parambp2) throws e {
    return (parambp1 == null) ? parambp2 : ((parambp2 == null) ? parambp1 : new bp(parambp1.a, parambp1.b, parambp1.c, parambp2.d, parambp2.e));
  }
  
  int a() {
    return this.f;
  }
  
  bp a(int paramInt1, int paramInt2, boolean paramBoolean) throws e {
    // Byte code:
    //   0: aload_0
    //   1: getfield b : Lcom/huawei/hms/scankit/p/aa;
    //   4: astore #5
    //   6: aload_0
    //   7: getfield c : Lcom/huawei/hms/scankit/p/aa;
    //   10: astore #6
    //   12: aload_0
    //   13: getfield d : Lcom/huawei/hms/scankit/p/aa;
    //   16: astore #7
    //   18: aload_0
    //   19: getfield e : Lcom/huawei/hms/scankit/p/aa;
    //   22: astore #9
    //   24: iload_1
    //   25: ifle -> 101
    //   28: iload_3
    //   29: ifeq -> 39
    //   32: aload #5
    //   34: astore #8
    //   36: goto -> 43
    //   39: aload #7
    //   41: astore #8
    //   43: aload #8
    //   45: invokevirtual b : ()F
    //   48: f2i
    //   49: iload_1
    //   50: isub
    //   51: istore #4
    //   53: iload #4
    //   55: istore_1
    //   56: iload #4
    //   58: ifge -> 63
    //   61: iconst_0
    //   62: istore_1
    //   63: new com/huawei/hms/scankit/p/aa
    //   66: dup
    //   67: aload #8
    //   69: invokevirtual a : ()F
    //   72: iload_1
    //   73: i2f
    //   74: invokespecial <init> : (FF)V
    //   77: astore #8
    //   79: iload_3
    //   80: ifeq -> 90
    //   83: aload #8
    //   85: astore #5
    //   87: goto -> 101
    //   90: aload #8
    //   92: astore #7
    //   94: aload #5
    //   96: astore #8
    //   98: goto -> 105
    //   101: aload #5
    //   103: astore #8
    //   105: iload_2
    //   106: ifle -> 194
    //   109: iload_3
    //   110: ifeq -> 122
    //   113: aload_0
    //   114: getfield c : Lcom/huawei/hms/scankit/p/aa;
    //   117: astore #5
    //   119: goto -> 128
    //   122: aload_0
    //   123: getfield e : Lcom/huawei/hms/scankit/p/aa;
    //   126: astore #5
    //   128: aload #5
    //   130: invokevirtual b : ()F
    //   133: f2i
    //   134: iload_2
    //   135: iadd
    //   136: istore_2
    //   137: iload_2
    //   138: istore_1
    //   139: iload_2
    //   140: aload_0
    //   141: getfield a : Lcom/huawei/hms/scankit/p/aj;
    //   144: invokevirtual d : ()I
    //   147: if_icmplt -> 160
    //   150: aload_0
    //   151: getfield a : Lcom/huawei/hms/scankit/p/aj;
    //   154: invokevirtual d : ()I
    //   157: iconst_1
    //   158: isub
    //   159: istore_1
    //   160: new com/huawei/hms/scankit/p/aa
    //   163: dup
    //   164: aload #5
    //   166: invokevirtual a : ()F
    //   169: iload_1
    //   170: i2f
    //   171: invokespecial <init> : (FF)V
    //   174: astore #5
    //   176: iload_3
    //   177: ifeq -> 183
    //   180: goto -> 198
    //   183: aload #6
    //   185: astore #9
    //   187: aload #5
    //   189: astore #6
    //   191: goto -> 206
    //   194: aload #6
    //   196: astore #5
    //   198: aload #9
    //   200: astore #6
    //   202: aload #5
    //   204: astore #9
    //   206: new com/huawei/hms/scankit/p/bp
    //   209: dup
    //   210: aload_0
    //   211: getfield a : Lcom/huawei/hms/scankit/p/aj;
    //   214: aload #8
    //   216: aload #9
    //   218: aload #7
    //   220: aload #6
    //   222: invokespecial <init> : (Lcom/huawei/hms/scankit/p/aj;Lcom/huawei/hms/scankit/p/aa;Lcom/huawei/hms/scankit/p/aa;Lcom/huawei/hms/scankit/p/aa;Lcom/huawei/hms/scankit/p/aa;)V
    //   225: areturn
  }
  
  int b() {
    return this.g;
  }
  
  int c() {
    return this.h;
  }
  
  int d() {
    return this.i;
  }
  
  aa e() {
    return this.b;
  }
  
  aa f() {
    return this.d;
  }
  
  aa g() {
    return this.c;
  }
  
  aa h() {
    return this.e;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\bp.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */