package com.huawei.hms.scankit;

import com.huawei.hms.scankit.p.aa;
import com.huawei.hms.scankit.p.ad;
import com.huawei.hms.scankit.p.ag;
import com.huawei.hms.scankit.p.ah;
import com.huawei.hms.scankit.p.aj;
import com.huawei.hms.scankit.p.al;
import com.huawei.hms.scankit.p.am;
import com.huawei.hms.scankit.p.au;
import com.huawei.hms.scankit.p.av;
import com.huawei.hms.scankit.p.cz;
import com.huawei.hms.scankit.p.e;
import com.huawei.hms.scankit.p.f;
import com.huawei.hms.scankit.p.h;
import com.huawei.hms.scankit.p.p;
import com.huawei.hms.scankit.p.q;
import com.huawei.hms.scankit.p.s;
import com.huawei.hms.scankit.p.u;
import com.huawei.hms.scankit.p.z;
import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class h {
  public p a;
  
  private q b;
  
  private ah c;
  
  private ah d;
  
  private ah e;
  
  private boolean f = false;
  
  private float g = 1.0F;
  
  private float h = 1.0F;
  
  private float i = 1.778F;
  
  h(q paramq) {
    this.b = paramq;
    this.c = new ah((ag)new al(this.b));
    this.d = new ah((ag)new am(this.b));
    this.a = new p();
  }
  
  public static aj a(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
    byte[] arrayOfByte = LoadOpencvJNIUtil.adaptivebinary(paramArrayOfbyte, paramInt2, paramInt1);
    aj aj = new aj(paramInt1, paramInt2);
    for (byte b = 0; b < paramInt2; b++) {
      for (byte b1 = 0; b1 < paramInt1; b1++) {
        if (arrayOfByte[b * paramInt1 + b1] == 0)
          aj.b(b1, b); 
      } 
    } 
    return aj;
  }
  
  private z a(ah paramah, Map<h, Object> paramMap, z paramz, double[] paramArrayOfdouble) throws e {
    if (paramah == null)
      return null; 
    s s = new s();
    int[] arrayOfInt = new int[2];
    arrayOfInt[0] = 0;
    arrayOfInt[1] = 0;
    u u = new u(ad.a(paramah, paramMap, paramz, arrayOfInt, paramArrayOfdouble), arrayOfInt[0], arrayOfInt[1], 0, 0, arrayOfInt[0], arrayOfInt[1], false);
    ah ah1 = new ah((ag)new al((q)u));
    try {
      z z1 = s.a(ah1, paramMap);
      if (z1 != null) {
        try {
          if (z1.d() != null) {
            aa[] arrayOfAa = ad.a(z1.f(), paramah.a(), paramah.b(), paramArrayOfdouble);
            z1.h();
            z1.b(arrayOfAa);
            return z1;
          } 
          throw e.a();
        } catch (e e) {
          z z2 = z1;
        } 
      } else {
        throw e.a();
      } 
    } catch (e e) {}
    ah ah2 = new ah((ag)new am((q)u));
    try {
      z z1 = s.a(ah2, paramMap);
      if (z1 != null) {
        paramz = z1;
        if (z1.d() != null) {
          paramz = z1;
          aa[] arrayOfAa = ad.a(z1.f(), paramah.a(), paramah.b(), paramArrayOfdouble);
          paramz = z1;
          z1.h();
          paramz = z1;
          z1.b(arrayOfAa);
          return z1;
        } 
      } 
      paramz = z1;
      throw e.a();
    } catch (e e) {
      ah2.a(a(u.a(), u.b(), u.c()));
      try {
        z z1 = s.a(ah2, paramMap);
        if (z1 != null) {
          paramz = z1;
          if (z1.d() != null) {
            paramz = z1;
            aa[] arrayOfAa = ad.a(z1.f(), paramah.a(), paramah.b(), paramArrayOfdouble);
            paramz = z1;
            z1.h();
            paramz = z1;
            z1.b(arrayOfAa);
            return z1;
          } 
        } 
        paramz = z1;
        throw e.a();
      } catch (e e1) {
        return paramz;
      } 
    } 
  }
  
  private z a(z paramz, float paramFloat, int paramInt1, int paramInt2) {
    if (paramz != null && (paramz.f()).length == 4 && (paramFloat != 1.0F || paramInt1 != 0 || paramInt2 != 0)) {
      aa[] arrayOfAa = new aa[4];
      for (byte b = 0; b < 4; b++)
        arrayOfAa[b] = new aa(paramz.f()[b].a() * paramFloat + paramInt1, paramz.f()[b].b() * paramFloat + paramInt2); 
      paramz.h();
      paramz.a(arrayOfAa);
    } 
    return paramz;
  }
  
  public float a() throws e {
    // Byte code:
    //   0: aload_0
    //   1: getfield e : Lcom/huawei/hms/scankit/p/ah;
    //   4: astore #7
    //   6: aload #7
    //   8: ifnull -> 50
    //   11: aload #7
    //   13: invokevirtual d : ()Lcom/huawei/hms/scankit/p/ag;
    //   16: ifnonnull -> 32
    //   19: aload_0
    //   20: getfield e : Lcom/huawei/hms/scankit/p/ah;
    //   23: invokevirtual d : ()Lcom/huawei/hms/scankit/p/ag;
    //   26: invokevirtual a : ()Lcom/huawei/hms/scankit/p/q;
    //   29: ifnull -> 50
    //   32: aload_0
    //   33: getfield e : Lcom/huawei/hms/scankit/p/ah;
    //   36: invokevirtual d : ()Lcom/huawei/hms/scankit/p/ag;
    //   39: invokevirtual a : ()Lcom/huawei/hms/scankit/p/q;
    //   42: invokevirtual a : ()[B
    //   45: astore #7
    //   47: goto -> 53
    //   50: aconst_null
    //   51: astore #7
    //   53: aload #7
    //   55: ifnonnull -> 60
    //   58: fconst_1
    //   59: freturn
    //   60: lconst_0
    //   61: lstore #5
    //   63: aload_0
    //   64: getfield e : Lcom/huawei/hms/scankit/p/ah;
    //   67: invokevirtual a : ()I
    //   70: istore_3
    //   71: aload_0
    //   72: getfield e : Lcom/huawei/hms/scankit/p/ah;
    //   75: invokevirtual b : ()I
    //   78: istore #4
    //   80: iload #4
    //   82: iconst_4
    //   83: idiv
    //   84: istore_1
    //   85: iload_1
    //   86: iload #4
    //   88: iconst_3
    //   89: imul
    //   90: iconst_4
    //   91: idiv
    //   92: if_icmpge -> 138
    //   95: iload_3
    //   96: iconst_4
    //   97: idiv
    //   98: istore_2
    //   99: iload_2
    //   100: iload_3
    //   101: iconst_3
    //   102: imul
    //   103: iconst_4
    //   104: idiv
    //   105: if_icmpge -> 132
    //   108: lload #5
    //   110: aload #7
    //   112: iload_1
    //   113: iload_3
    //   114: imul
    //   115: iload_2
    //   116: iadd
    //   117: baload
    //   118: sipush #255
    //   121: iand
    //   122: i2l
    //   123: ladd
    //   124: lstore #5
    //   126: iinc #2, 1
    //   129: goto -> 99
    //   132: iinc #1, 1
    //   135: goto -> 85
    //   138: lload #5
    //   140: aload #7
    //   142: arraylength
    //   143: i2l
    //   144: ldiv
    //   145: ldc2_w 4
    //   148: lmul
    //   149: l2f
    //   150: freturn
  }
  
  public z a(List<f> paramList) {
    s s = new s();
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    hashMap.put(h.b, paramList);
    List<f> list1 = null;
    List list = null;
    paramList = list1;
    try {
      q q1 = this.b;
      if (q1 != null) {
        paramList = list1;
        am am = new am();
        paramList = list1;
        this(q1);
        paramList = list1;
        ah ah1 = new ah();
        paramList = list1;
        this((ag)am);
        paramList = list;
        try {
          z z2 = s.a(ah1, hashMap);
          if (z2 != null) {
            z z = z2;
            if (z2.d() != null) {
              z = z2;
              return a(z2, 1.0F, 0, 0);
            } 
          } 
          z z1 = z2;
          if (!cz.c && z2 != null) {
            z1 = z2;
            if (z2.f() != null) {
              z1 = z2;
              if ((z2.f()).length >= 3) {
                z1 = z2;
                a(z2, 1.0F, 0, 0);
                z1 = z2;
                float f = u.a(this.b.b(), this.b.c(), z2.f());
                z1 = z2;
                if (Math.abs(1.0F - f) > 0.001D) {
                  z1 = z2;
                  this.g = f;
                  z1 = z2;
                  this.f = true;
                  return z2;
                } 
              } 
            } 
          } 
          z1 = z2;
          throw e.a();
        } catch (e e) {
          throw e.a();
        } 
      } 
      paramList = list1;
      throw e.a();
    } catch (e e) {
      return (z)paramList;
    } 
  }
  
  public z a(List<f> paramList, au paramau) {
    z z;
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    hashMap.put(h.b, paramList);
    if (paramau != null) {
      try {
        z = a((Map)hashMap);
      } catch (e e) {
        e = null;
      } 
    } else {
      z = b((Map)hashMap);
    } 
    return z;
  }
  
  public z a(Map<h, Object> paramMap) throws e {
    // Byte code:
    //   0: new com/huawei/hms/scankit/p/s
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: astore #8
    //   9: aload_0
    //   10: getfield e : Lcom/huawei/hms/scankit/p/ah;
    //   13: invokevirtual d : ()Lcom/huawei/hms/scankit/p/ag;
    //   16: invokevirtual a : ()Lcom/huawei/hms/scankit/p/q;
    //   19: astore #5
    //   21: aload #5
    //   23: ifnull -> 497
    //   26: iconst_1
    //   27: putstatic com/huawei/hms/scankit/p/cz.d : Z
    //   30: aload #5
    //   32: invokevirtual b : ()I
    //   35: aload #5
    //   37: invokevirtual c : ()I
    //   40: if_icmple -> 53
    //   43: aload #5
    //   45: invokevirtual b : ()I
    //   48: istore #4
    //   50: goto -> 60
    //   53: aload #5
    //   55: invokevirtual c : ()I
    //   58: istore #4
    //   60: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   63: ifeq -> 120
    //   66: iload #4
    //   68: sipush #500
    //   71: if_icmple -> 120
    //   74: iload #4
    //   76: i2f
    //   77: ldc 500.0
    //   79: fdiv
    //   80: fstore_3
    //   81: fload_3
    //   82: fstore_2
    //   83: fload_3
    //   84: fconst_1
    //   85: fcmpg
    //   86: ifge -> 91
    //   89: fconst_1
    //   90: fstore_2
    //   91: aload_0
    //   92: getfield a : Lcom/huawei/hms/scankit/p/p;
    //   95: new com/huawei/hms/scankit/p/ah
    //   98: dup
    //   99: new com/huawei/hms/scankit/p/al
    //   102: dup
    //   103: aload #5
    //   105: invokespecial <init> : (Lcom/huawei/hms/scankit/p/q;)V
    //   108: invokespecial <init> : (Lcom/huawei/hms/scankit/p/ag;)V
    //   111: fload_2
    //   112: invokevirtual f : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   115: astore #7
    //   117: goto -> 140
    //   120: new com/huawei/hms/scankit/p/ah
    //   123: dup
    //   124: new com/huawei/hms/scankit/p/am
    //   127: dup
    //   128: aload #5
    //   130: invokespecial <init> : (Lcom/huawei/hms/scankit/p/q;)V
    //   133: invokespecial <init> : (Lcom/huawei/hms/scankit/p/ag;)V
    //   136: astore #7
    //   138: fconst_1
    //   139: fstore_2
    //   140: aload #8
    //   142: aload #7
    //   144: aload_1
    //   145: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;)Lcom/huawei/hms/scankit/p/z;
    //   148: astore #6
    //   150: aload #6
    //   152: ifnull -> 175
    //   155: aload #6
    //   157: invokevirtual d : ()Ljava/lang/String;
    //   160: ifnull -> 175
    //   163: aload #6
    //   165: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   168: fload_2
    //   169: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   172: aload #6
    //   174: areturn
    //   175: getstatic com/huawei/hms/scankit/p/cz.c : Z
    //   178: ifne -> 260
    //   181: aload #6
    //   183: ifnull -> 260
    //   186: aload #6
    //   188: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   191: ifnull -> 260
    //   194: aload #6
    //   196: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   199: arraylength
    //   200: iconst_3
    //   201: if_icmplt -> 260
    //   204: aload #6
    //   206: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   209: fload_2
    //   210: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   213: aload_0
    //   214: getfield b : Lcom/huawei/hms/scankit/p/q;
    //   217: invokevirtual b : ()I
    //   220: aload_0
    //   221: getfield b : Lcom/huawei/hms/scankit/p/q;
    //   224: invokevirtual c : ()I
    //   227: aload #6
    //   229: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   232: invokestatic a : (II[Lcom/huawei/hms/scankit/p/aa;)F
    //   235: fstore_3
    //   236: fconst_1
    //   237: fload_3
    //   238: fsub
    //   239: invokestatic abs : (F)F
    //   242: f2d
    //   243: ldc2_w 0.001
    //   246: dcmpl
    //   247: ifle -> 260
    //   250: aload_0
    //   251: fload_3
    //   252: putfield g : F
    //   255: aload_0
    //   256: iconst_1
    //   257: putfield f : Z
    //   260: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   263: athrow
    //   264: astore #5
    //   266: aconst_null
    //   267: astore #6
    //   269: aload #6
    //   271: astore #5
    //   273: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   276: ifeq -> 357
    //   279: aload #6
    //   281: astore #5
    //   283: getstatic com/huawei/hms/scankit/p/cz.b : Z
    //   286: ifne -> 357
    //   289: aload #6
    //   291: astore #5
    //   293: aload #6
    //   295: ifnull -> 357
    //   298: aload #6
    //   300: astore #5
    //   302: aload #6
    //   304: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   307: ifnull -> 357
    //   310: aload #6
    //   312: astore #5
    //   314: aload #6
    //   316: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   319: arraylength
    //   320: iconst_3
    //   321: if_icmplt -> 357
    //   324: aload #7
    //   326: aload #7
    //   328: invokevirtual e : ()[B
    //   331: aload #7
    //   333: invokevirtual a : ()I
    //   336: aload #7
    //   338: invokevirtual b : ()I
    //   341: invokestatic a : ([BII)Lcom/huawei/hms/scankit/p/aj;
    //   344: invokevirtual a : (Lcom/huawei/hms/scankit/p/aj;)V
    //   347: aload #8
    //   349: aload #7
    //   351: aload_1
    //   352: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;)Lcom/huawei/hms/scankit/p/z;
    //   355: astore #5
    //   357: getstatic com/huawei/hms/scankit/p/cz.c : Z
    //   360: ifne -> 442
    //   363: aload #5
    //   365: ifnull -> 442
    //   368: aload #5
    //   370: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   373: ifnull -> 442
    //   376: aload #5
    //   378: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   381: arraylength
    //   382: iconst_3
    //   383: if_icmplt -> 442
    //   386: aload #5
    //   388: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   391: fload_2
    //   392: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   395: aload_0
    //   396: getfield b : Lcom/huawei/hms/scankit/p/q;
    //   399: invokevirtual b : ()I
    //   402: aload_0
    //   403: getfield b : Lcom/huawei/hms/scankit/p/q;
    //   406: invokevirtual c : ()I
    //   409: aload #5
    //   411: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   414: invokestatic a : (II[Lcom/huawei/hms/scankit/p/aa;)F
    //   417: fstore_2
    //   418: fconst_1
    //   419: fload_2
    //   420: fsub
    //   421: invokestatic abs : (F)F
    //   424: f2d
    //   425: ldc2_w 0.001
    //   428: dcmpl
    //   429: ifle -> 442
    //   432: aload_0
    //   433: fload_2
    //   434: putfield g : F
    //   437: aload_0
    //   438: iconst_1
    //   439: putfield f : Z
    //   442: aload #5
    //   444: astore #6
    //   446: aload #5
    //   448: ifnonnull -> 494
    //   451: aload #5
    //   453: astore #6
    //   455: getstatic com/huawei/hms/scankit/p/cz.c : Z
    //   458: ifne -> 494
    //   461: aload #5
    //   463: astore #6
    //   465: getstatic com/huawei/hms/scankit/p/cz.h : Z
    //   468: ifeq -> 494
    //   471: aload #7
    //   473: aload #7
    //   475: invokevirtual c : ()Lcom/huawei/hms/scankit/p/aj;
    //   478: invokevirtual f : ()Lcom/huawei/hms/scankit/p/aj;
    //   481: invokevirtual a : (Lcom/huawei/hms/scankit/p/aj;)V
    //   484: aload #8
    //   486: aload #7
    //   488: aload_1
    //   489: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;)Lcom/huawei/hms/scankit/p/z;
    //   492: astore #6
    //   494: aload #6
    //   496: areturn
    //   497: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   500: athrow
    //   501: astore #5
    //   503: goto -> 269
    // Exception table:
    //   from	to	target	type
    //   140	150	264	com/huawei/hms/scankit/p/e
    //   155	172	501	com/huawei/hms/scankit/p/e
    //   175	181	501	com/huawei/hms/scankit/p/e
    //   186	260	501	com/huawei/hms/scankit/p/e
    //   260	264	501	com/huawei/hms/scankit/p/e
  }
  
  public List<au> a(int paramInt, boolean paramBoolean) {
    ArrayList<au> arrayList2 = new ArrayList();
    ArrayList<au> arrayList1 = arrayList2;
    try {
      if (cz.a)
        List list = av.a(cz.b, this.c, paramInt, paramBoolean); 
    } catch (e e) {
      arrayList1 = arrayList2;
    } 
    return arrayList1;
  }
  
  public void a(au paramau) {
    try {
      if (cz.a) {
        av.a(cz.b, this.c, paramau);
        this.e = av.a();
      } 
    } catch (e e) {}
  }
  
  public float b() {
    return this.g;
  }
  
  public z b(List<f> paramList) {
    // Byte code:
    //   0: new com/huawei/hms/scankit/p/s
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: astore #7
    //   9: new java/util/HashMap
    //   12: dup
    //   13: invokespecial <init> : ()V
    //   16: astore #6
    //   18: aload #6
    //   20: getstatic com/huawei/hms/scankit/p/h.b : Lcom/huawei/hms/scankit/p/h;
    //   23: aload_1
    //   24: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   29: pop
    //   30: aconst_null
    //   31: astore #5
    //   33: aload #5
    //   35: astore_1
    //   36: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   39: ifeq -> 151
    //   42: aload #5
    //   44: astore_1
    //   45: aload_0
    //   46: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   49: invokevirtual a : ()I
    //   52: sipush #500
    //   55: if_icmpgt -> 74
    //   58: aload #5
    //   60: astore_1
    //   61: aload_0
    //   62: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   65: invokevirtual b : ()I
    //   68: sipush #500
    //   71: if_icmple -> 151
    //   74: aload #5
    //   76: astore_1
    //   77: aload_0
    //   78: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   81: invokevirtual a : ()I
    //   84: aload_0
    //   85: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   88: invokevirtual b : ()I
    //   91: if_icmple -> 108
    //   94: aload #5
    //   96: astore_1
    //   97: aload_0
    //   98: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   101: invokevirtual a : ()I
    //   104: istore_3
    //   105: goto -> 119
    //   108: aload #5
    //   110: astore_1
    //   111: aload_0
    //   112: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   115: invokevirtual b : ()I
    //   118: istore_3
    //   119: iload_3
    //   120: i2f
    //   121: ldc 500.0
    //   123: fdiv
    //   124: fstore_2
    //   125: aload #5
    //   127: astore_1
    //   128: aload_0
    //   129: getfield a : Lcom/huawei/hms/scankit/p/p;
    //   132: aload_0
    //   133: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   136: fload_2
    //   137: invokevirtual e : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   140: invokevirtual d : ()Lcom/huawei/hms/scankit/p/ag;
    //   143: invokevirtual a : ()Lcom/huawei/hms/scankit/p/q;
    //   146: astore #4
    //   148: goto -> 162
    //   151: aload #5
    //   153: astore_1
    //   154: aload_0
    //   155: getfield b : Lcom/huawei/hms/scankit/p/q;
    //   158: astore #4
    //   160: fconst_1
    //   161: fstore_2
    //   162: aload #4
    //   164: ifnull -> 254
    //   167: aload #5
    //   169: astore_1
    //   170: new com/huawei/hms/scankit/p/ah
    //   173: astore #9
    //   175: aload #5
    //   177: astore_1
    //   178: new com/huawei/hms/scankit/p/al
    //   181: astore #8
    //   183: aload #5
    //   185: astore_1
    //   186: aload #8
    //   188: aload #4
    //   190: invokespecial <init> : (Lcom/huawei/hms/scankit/p/q;)V
    //   193: aload #5
    //   195: astore_1
    //   196: aload #9
    //   198: aload #8
    //   200: invokespecial <init> : (Lcom/huawei/hms/scankit/p/ag;)V
    //   203: aload #5
    //   205: astore_1
    //   206: aload #7
    //   208: aload #9
    //   210: aload #6
    //   212: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;)Lcom/huawei/hms/scankit/p/z;
    //   215: astore #5
    //   217: aload #5
    //   219: astore #4
    //   221: aload #5
    //   223: ifnull -> 261
    //   226: aload #5
    //   228: astore #4
    //   230: aload #5
    //   232: astore_1
    //   233: aload #5
    //   235: invokevirtual d : ()Ljava/lang/String;
    //   238: ifnull -> 261
    //   241: aload #5
    //   243: astore_1
    //   244: aload_0
    //   245: aload #5
    //   247: fload_2
    //   248: iconst_0
    //   249: iconst_0
    //   250: invokespecial a : (Lcom/huawei/hms/scankit/p/z;FII)Lcom/huawei/hms/scankit/p/z;
    //   253: areturn
    //   254: aload #5
    //   256: astore_1
    //   257: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   260: athrow
    //   261: aload #4
    //   263: areturn
    //   264: astore #4
    //   266: aload_1
    //   267: astore #4
    //   269: goto -> 261
    // Exception table:
    //   from	to	target	type
    //   36	42	264	com/huawei/hms/scankit/p/e
    //   45	58	264	com/huawei/hms/scankit/p/e
    //   61	74	264	com/huawei/hms/scankit/p/e
    //   77	94	264	com/huawei/hms/scankit/p/e
    //   97	105	264	com/huawei/hms/scankit/p/e
    //   111	119	264	com/huawei/hms/scankit/p/e
    //   128	148	264	com/huawei/hms/scankit/p/e
    //   154	160	264	com/huawei/hms/scankit/p/e
    //   170	175	264	com/huawei/hms/scankit/p/e
    //   178	183	264	com/huawei/hms/scankit/p/e
    //   186	193	264	com/huawei/hms/scankit/p/e
    //   196	203	264	com/huawei/hms/scankit/p/e
    //   206	217	264	com/huawei/hms/scankit/p/e
    //   233	241	264	com/huawei/hms/scankit/p/e
    //   244	254	264	com/huawei/hms/scankit/p/e
    //   257	261	264	com/huawei/hms/scankit/p/e
  }
  
  public z b(List<f> paramList, au paramau) {
    // Byte code:
    //   0: new java/util/HashMap
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: astore #13
    //   9: aload #13
    //   11: getstatic com/huawei/hms/scankit/p/h.b : Lcom/huawei/hms/scankit/p/h;
    //   14: aload_1
    //   15: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   20: pop
    //   21: aconst_null
    //   22: astore #9
    //   24: aconst_null
    //   25: astore #12
    //   27: aload_2
    //   28: ifnull -> 73
    //   31: aload #9
    //   33: astore_1
    //   34: aload_0
    //   35: getfield e : Lcom/huawei/hms/scankit/p/ah;
    //   38: invokevirtual a : ()I
    //   41: istore #5
    //   43: aload #9
    //   45: astore_1
    //   46: aload_0
    //   47: getfield e : Lcom/huawei/hms/scankit/p/ah;
    //   50: invokevirtual b : ()I
    //   53: istore #4
    //   55: aload #9
    //   57: astore_1
    //   58: aload_0
    //   59: getfield e : Lcom/huawei/hms/scankit/p/ah;
    //   62: invokevirtual d : ()Lcom/huawei/hms/scankit/p/ag;
    //   65: invokevirtual a : ()Lcom/huawei/hms/scankit/p/q;
    //   68: astore #10
    //   70: goto -> 106
    //   73: aload #9
    //   75: astore_1
    //   76: aload_0
    //   77: getfield b : Lcom/huawei/hms/scankit/p/q;
    //   80: invokevirtual b : ()I
    //   83: istore #5
    //   85: aload #9
    //   87: astore_1
    //   88: aload_0
    //   89: getfield b : Lcom/huawei/hms/scankit/p/q;
    //   92: invokevirtual c : ()I
    //   95: istore #4
    //   97: aload #9
    //   99: astore_1
    //   100: aload_0
    //   101: getfield b : Lcom/huawei/hms/scankit/p/q;
    //   104: astore #10
    //   106: aload #9
    //   108: astore_1
    //   109: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   112: ifeq -> 322
    //   115: aload #9
    //   117: astore_1
    //   118: aload_0
    //   119: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   122: invokevirtual a : ()I
    //   125: sipush #800
    //   128: if_icmpgt -> 147
    //   131: aload #9
    //   133: astore_1
    //   134: aload_0
    //   135: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   138: invokevirtual b : ()I
    //   141: sipush #800
    //   144: if_icmple -> 322
    //   147: aload #9
    //   149: astore_1
    //   150: aload_0
    //   151: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   154: invokevirtual a : ()I
    //   157: aload_0
    //   158: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   161: invokevirtual b : ()I
    //   164: if_icmple -> 182
    //   167: aload #9
    //   169: astore_1
    //   170: aload_0
    //   171: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   174: invokevirtual a : ()I
    //   177: istore #6
    //   179: goto -> 194
    //   182: aload #9
    //   184: astore_1
    //   185: aload_0
    //   186: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   189: invokevirtual b : ()I
    //   192: istore #6
    //   194: iload #6
    //   196: i2f
    //   197: ldc 800.0
    //   199: fdiv
    //   200: fstore_3
    //   201: aload #9
    //   203: astore_1
    //   204: aload #10
    //   206: invokevirtual b : ()I
    //   209: i2f
    //   210: fload_3
    //   211: fdiv
    //   212: f2i
    //   213: istore #7
    //   215: aload #9
    //   217: astore_1
    //   218: aload #10
    //   220: invokevirtual c : ()I
    //   223: i2f
    //   224: fload_3
    //   225: fdiv
    //   226: f2i
    //   227: istore #6
    //   229: aload #9
    //   231: astore_1
    //   232: getstatic com/huawei/hms/scankit/p/cz.b : Z
    //   235: ifeq -> 261
    //   238: aload #9
    //   240: astore_1
    //   241: aload #10
    //   243: invokevirtual a : ()[B
    //   246: iload #4
    //   248: iload #5
    //   250: iload #6
    //   252: iload #7
    //   254: invokestatic imageResizeLiteSo : ([BIIII)[B
    //   257: astore_2
    //   258: goto -> 281
    //   261: aload #9
    //   263: astore_1
    //   264: aload #10
    //   266: invokevirtual a : ()[B
    //   269: iload #4
    //   271: iload #5
    //   273: iload #6
    //   275: iload #7
    //   277: invokestatic opencvImageResize : ([BIIII)[B
    //   280: astore_2
    //   281: aload_2
    //   282: ifnull -> 316
    //   285: aload #9
    //   287: astore_1
    //   288: new com/huawei/hms/scankit/p/u
    //   291: astore #10
    //   293: aload #9
    //   295: astore_1
    //   296: aload #10
    //   298: aload_2
    //   299: iload #7
    //   301: iload #6
    //   303: iconst_0
    //   304: iconst_0
    //   305: iload #7
    //   307: iload #6
    //   309: iconst_0
    //   310: invokespecial <init> : ([BIIIIIIZ)V
    //   313: goto -> 324
    //   316: aconst_null
    //   317: astore #10
    //   319: goto -> 324
    //   322: fconst_1
    //   323: fstore_3
    //   324: aload #10
    //   326: ifnull -> 927
    //   329: aload #9
    //   331: astore_1
    //   332: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   335: ifeq -> 417
    //   338: aload #9
    //   340: astore_1
    //   341: getstatic com/huawei/hms/scankit/p/cz.b : Z
    //   344: ifne -> 417
    //   347: aload #9
    //   349: astore_1
    //   350: aload #10
    //   352: invokevirtual a : ()[B
    //   355: aload #10
    //   357: invokevirtual b : ()I
    //   360: aload #10
    //   362: invokevirtual c : ()I
    //   365: invokestatic a : ([BII)Lcom/huawei/hms/scankit/p/aj;
    //   368: astore_2
    //   369: aload #9
    //   371: astore_1
    //   372: new com/huawei/hms/scankit/p/al
    //   375: astore #14
    //   377: aload #9
    //   379: astore_1
    //   380: aload #14
    //   382: aload #10
    //   384: invokespecial <init> : (Lcom/huawei/hms/scankit/p/q;)V
    //   387: aload #9
    //   389: astore_1
    //   390: new com/huawei/hms/scankit/p/ah
    //   393: astore #11
    //   395: aload #9
    //   397: astore_1
    //   398: aload #11
    //   400: aload #14
    //   402: invokespecial <init> : (Lcom/huawei/hms/scankit/p/ag;)V
    //   405: aload #9
    //   407: astore_1
    //   408: aload #11
    //   410: aload_2
    //   411: invokevirtual a : (Lcom/huawei/hms/scankit/p/aj;)V
    //   414: goto -> 446
    //   417: aload #9
    //   419: astore_1
    //   420: new com/huawei/hms/scankit/p/al
    //   423: astore_2
    //   424: aload #9
    //   426: astore_1
    //   427: aload_2
    //   428: aload #10
    //   430: invokespecial <init> : (Lcom/huawei/hms/scankit/p/q;)V
    //   433: aload #9
    //   435: astore_1
    //   436: new com/huawei/hms/scankit/p/ah
    //   439: dup
    //   440: aload_2
    //   441: invokespecial <init> : (Lcom/huawei/hms/scankit/p/ag;)V
    //   444: astore #11
    //   446: aload #9
    //   448: astore_1
    //   449: new com/huawei/hms/scankit/p/s
    //   452: astore #14
    //   454: aload #9
    //   456: astore_1
    //   457: aload #14
    //   459: invokespecial <init> : ()V
    //   462: aload #12
    //   464: astore #9
    //   466: aload #14
    //   468: aload #11
    //   470: aload #13
    //   472: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;)Lcom/huawei/hms/scankit/p/z;
    //   475: astore_1
    //   476: aload_1
    //   477: ifnull -> 503
    //   480: aload_1
    //   481: astore #9
    //   483: aload_1
    //   484: invokevirtual d : ()Ljava/lang/String;
    //   487: ifnull -> 503
    //   490: aload_1
    //   491: astore #9
    //   493: aload_1
    //   494: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   497: fload_3
    //   498: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   501: aload_1
    //   502: areturn
    //   503: aload_1
    //   504: astore #9
    //   506: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   509: athrow
    //   510: astore_1
    //   511: aload #9
    //   513: astore_2
    //   514: aload #9
    //   516: astore_1
    //   517: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   520: ifeq -> 742
    //   523: aload #9
    //   525: astore_1
    //   526: getstatic com/huawei/hms/scankit/p/cz.b : Z
    //   529: istore #8
    //   531: aload #9
    //   533: astore_2
    //   534: iload #8
    //   536: ifne -> 742
    //   539: new com/huawei/hms/scankit/p/al
    //   542: astore_1
    //   543: aload_1
    //   544: aload #10
    //   546: invokespecial <init> : (Lcom/huawei/hms/scankit/p/q;)V
    //   549: new com/huawei/hms/scankit/p/ah
    //   552: astore_2
    //   553: aload_2
    //   554: aload_1
    //   555: invokespecial <init> : (Lcom/huawei/hms/scankit/p/ag;)V
    //   558: aload #9
    //   560: astore_1
    //   561: aload #14
    //   563: aload_2
    //   564: aload #13
    //   566: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;)Lcom/huawei/hms/scankit/p/z;
    //   569: astore #12
    //   571: aload #12
    //   573: astore #9
    //   575: aload_2
    //   576: astore #11
    //   578: aload #12
    //   580: ifnull -> 624
    //   583: aload #12
    //   585: astore_1
    //   586: aload #12
    //   588: astore #9
    //   590: aload_2
    //   591: astore #11
    //   593: aload #12
    //   595: invokevirtual d : ()Ljava/lang/String;
    //   598: ifnull -> 624
    //   601: aload #12
    //   603: astore_1
    //   604: aload #12
    //   606: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   609: fload_3
    //   610: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   613: aload #12
    //   615: areturn
    //   616: astore #9
    //   618: aload_2
    //   619: astore #11
    //   621: aload_1
    //   622: astore #9
    //   624: aload #9
    //   626: astore_2
    //   627: aload #9
    //   629: ifnull -> 742
    //   632: aload #9
    //   634: astore_2
    //   635: aload #9
    //   637: astore_1
    //   638: aload #9
    //   640: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   643: ifnull -> 742
    //   646: aload #9
    //   648: astore_2
    //   649: aload #9
    //   651: astore_1
    //   652: aload #9
    //   654: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   657: arraylength
    //   658: iconst_3
    //   659: if_icmplt -> 742
    //   662: aload #9
    //   664: astore_1
    //   665: aload_0
    //   666: aload #11
    //   668: aload #13
    //   670: aload #9
    //   672: bipush #6
    //   674: newarray double
    //   676: dup
    //   677: iconst_0
    //   678: dconst_0
    //   679: dastore
    //   680: dup
    //   681: iconst_1
    //   682: dconst_0
    //   683: dastore
    //   684: dup
    //   685: iconst_2
    //   686: dconst_0
    //   687: dastore
    //   688: dup
    //   689: iconst_3
    //   690: dconst_0
    //   691: dastore
    //   692: dup
    //   693: iconst_4
    //   694: dconst_0
    //   695: dastore
    //   696: dup
    //   697: iconst_5
    //   698: dconst_1
    //   699: dastore
    //   700: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;Lcom/huawei/hms/scankit/p/z;[D)Lcom/huawei/hms/scankit/p/z;
    //   703: astore #9
    //   705: aload #9
    //   707: astore_2
    //   708: aload #9
    //   710: ifnull -> 742
    //   713: aload #9
    //   715: astore_2
    //   716: aload #9
    //   718: astore_1
    //   719: aload #9
    //   721: invokevirtual d : ()Ljava/lang/String;
    //   724: ifnull -> 742
    //   727: aload #9
    //   729: astore_1
    //   730: aload #9
    //   732: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   735: fload_3
    //   736: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   739: aload #9
    //   741: areturn
    //   742: aload_2
    //   743: astore_1
    //   744: new com/huawei/hms/scankit/p/am
    //   747: astore #9
    //   749: aload_2
    //   750: astore_1
    //   751: aload #9
    //   753: aload #10
    //   755: invokespecial <init> : (Lcom/huawei/hms/scankit/p/q;)V
    //   758: aload_2
    //   759: astore_1
    //   760: new com/huawei/hms/scankit/p/ah
    //   763: astore #10
    //   765: aload_2
    //   766: astore_1
    //   767: aload #10
    //   769: aload #9
    //   771: invokespecial <init> : (Lcom/huawei/hms/scankit/p/ag;)V
    //   774: aload #14
    //   776: aload #10
    //   778: aload #13
    //   780: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;)Lcom/huawei/hms/scankit/p/z;
    //   783: astore_1
    //   784: aload_1
    //   785: ifnull -> 809
    //   788: aload_1
    //   789: astore_2
    //   790: aload_1
    //   791: invokevirtual d : ()Ljava/lang/String;
    //   794: ifnull -> 809
    //   797: aload_1
    //   798: astore_2
    //   799: aload_1
    //   800: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   803: fload_3
    //   804: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   807: aload_1
    //   808: areturn
    //   809: aload_1
    //   810: astore_2
    //   811: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   814: athrow
    //   815: astore_1
    //   816: aload_2
    //   817: astore #9
    //   819: aload_2
    //   820: astore_1
    //   821: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   824: ifeq -> 934
    //   827: aload_2
    //   828: astore #9
    //   830: aload_2
    //   831: astore_1
    //   832: getstatic com/huawei/hms/scankit/p/cz.b : Z
    //   835: ifne -> 934
    //   838: aload_2
    //   839: astore #9
    //   841: aload_2
    //   842: ifnull -> 934
    //   845: aload_2
    //   846: astore #9
    //   848: aload_2
    //   849: astore_1
    //   850: aload_2
    //   851: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   854: ifnull -> 934
    //   857: aload_2
    //   858: astore #9
    //   860: aload_2
    //   861: astore_1
    //   862: aload_2
    //   863: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   866: arraylength
    //   867: iconst_3
    //   868: if_icmplt -> 934
    //   871: aload_2
    //   872: astore_1
    //   873: aload_0
    //   874: aload #10
    //   876: aload #13
    //   878: aload_2
    //   879: bipush #6
    //   881: newarray double
    //   883: dup
    //   884: iconst_0
    //   885: dconst_0
    //   886: dastore
    //   887: dup
    //   888: iconst_1
    //   889: dconst_0
    //   890: dastore
    //   891: dup
    //   892: iconst_2
    //   893: dconst_0
    //   894: dastore
    //   895: dup
    //   896: iconst_3
    //   897: dconst_0
    //   898: dastore
    //   899: dup
    //   900: iconst_4
    //   901: dconst_0
    //   902: dastore
    //   903: dup
    //   904: iconst_5
    //   905: dconst_1
    //   906: dastore
    //   907: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;Lcom/huawei/hms/scankit/p/z;[D)Lcom/huawei/hms/scankit/p/z;
    //   910: astore #9
    //   912: aload #9
    //   914: astore_1
    //   915: aload #9
    //   917: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   920: fload_3
    //   921: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   924: goto -> 934
    //   927: aload #9
    //   929: astore_1
    //   930: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   933: athrow
    //   934: aload #9
    //   936: areturn
    //   937: astore_2
    //   938: aload_1
    //   939: astore #9
    //   941: goto -> 934
    //   944: astore_1
    //   945: aload #9
    //   947: astore_1
    //   948: goto -> 621
    //   951: astore_2
    //   952: aload_1
    //   953: astore_2
    //   954: goto -> 742
    // Exception table:
    //   from	to	target	type
    //   34	43	937	com/huawei/hms/scankit/p/e
    //   46	55	937	com/huawei/hms/scankit/p/e
    //   58	70	937	com/huawei/hms/scankit/p/e
    //   76	85	937	com/huawei/hms/scankit/p/e
    //   88	97	937	com/huawei/hms/scankit/p/e
    //   100	106	937	com/huawei/hms/scankit/p/e
    //   109	115	937	com/huawei/hms/scankit/p/e
    //   118	131	937	com/huawei/hms/scankit/p/e
    //   134	147	937	com/huawei/hms/scankit/p/e
    //   150	167	937	com/huawei/hms/scankit/p/e
    //   170	179	937	com/huawei/hms/scankit/p/e
    //   185	194	937	com/huawei/hms/scankit/p/e
    //   204	215	937	com/huawei/hms/scankit/p/e
    //   218	229	937	com/huawei/hms/scankit/p/e
    //   232	238	937	com/huawei/hms/scankit/p/e
    //   241	258	937	com/huawei/hms/scankit/p/e
    //   264	281	937	com/huawei/hms/scankit/p/e
    //   288	293	937	com/huawei/hms/scankit/p/e
    //   296	313	937	com/huawei/hms/scankit/p/e
    //   332	338	937	com/huawei/hms/scankit/p/e
    //   341	347	937	com/huawei/hms/scankit/p/e
    //   350	369	937	com/huawei/hms/scankit/p/e
    //   372	377	937	com/huawei/hms/scankit/p/e
    //   380	387	937	com/huawei/hms/scankit/p/e
    //   390	395	937	com/huawei/hms/scankit/p/e
    //   398	405	937	com/huawei/hms/scankit/p/e
    //   408	414	937	com/huawei/hms/scankit/p/e
    //   420	424	937	com/huawei/hms/scankit/p/e
    //   427	433	937	com/huawei/hms/scankit/p/e
    //   436	446	937	com/huawei/hms/scankit/p/e
    //   449	454	937	com/huawei/hms/scankit/p/e
    //   457	462	937	com/huawei/hms/scankit/p/e
    //   466	476	510	com/huawei/hms/scankit/p/e
    //   483	490	510	com/huawei/hms/scankit/p/e
    //   493	501	510	com/huawei/hms/scankit/p/e
    //   506	510	510	com/huawei/hms/scankit/p/e
    //   517	523	937	com/huawei/hms/scankit/p/e
    //   526	531	937	com/huawei/hms/scankit/p/e
    //   539	558	944	com/huawei/hms/scankit/p/e
    //   561	571	616	com/huawei/hms/scankit/p/e
    //   593	601	616	com/huawei/hms/scankit/p/e
    //   604	613	616	com/huawei/hms/scankit/p/e
    //   638	646	937	com/huawei/hms/scankit/p/e
    //   652	662	937	com/huawei/hms/scankit/p/e
    //   665	705	951	com/huawei/hms/scankit/p/e
    //   719	727	951	com/huawei/hms/scankit/p/e
    //   730	739	951	com/huawei/hms/scankit/p/e
    //   744	749	937	com/huawei/hms/scankit/p/e
    //   751	758	937	com/huawei/hms/scankit/p/e
    //   760	765	937	com/huawei/hms/scankit/p/e
    //   767	774	937	com/huawei/hms/scankit/p/e
    //   774	784	815	com/huawei/hms/scankit/p/e
    //   790	797	815	com/huawei/hms/scankit/p/e
    //   799	807	815	com/huawei/hms/scankit/p/e
    //   811	815	815	com/huawei/hms/scankit/p/e
    //   821	827	937	com/huawei/hms/scankit/p/e
    //   832	838	937	com/huawei/hms/scankit/p/e
    //   850	857	937	com/huawei/hms/scankit/p/e
    //   862	871	937	com/huawei/hms/scankit/p/e
    //   873	912	937	com/huawei/hms/scankit/p/e
    //   915	924	937	com/huawei/hms/scankit/p/e
    //   930	934	937	com/huawei/hms/scankit/p/e
  }
  
  public z b(Map<h, Object> paramMap) throws e {
    float f;
    al al1;
    ah ah1;
    q q1;
    s s = new s();
    if (cz.a && (this.c.a() > 800 || this.c.b() > 800)) {
      int i;
      if (this.c.a() > this.c.b()) {
        i = this.c.a();
      } else {
        i = this.c.b();
      } 
      f = i / 800.0F;
      if (this.c.a() > this.c.b() * this.i || this.c.b() > this.c.a() * this.i) {
        if (this.c.a() < this.c.b()) {
          i = this.c.a();
        } else {
          i = this.c.b();
        } 
        f = i / 860.0F;
      } 
      q1 = this.a.c(this.c, f).d().a();
    } else {
      q1 = this.b;
      f = 1.0F;
    } 
    if (q1 != null) {
      if (cz.a && !cz.b) {
        aj aj = a(q1.a(), q1.b(), q1.c());
        ah1 = new ah((ag)new al(q1));
        ah1.a(aj);
      } else {
        ah1 = new ah((ag)new al(q1));
      } 
      try {
        al1 = (al)s.a(ah1, paramMap);
        if (al1 != null)
          try {
            if (al1.d() != null)
              return a((z)al1, f, 0, 0); 
          } catch (e null) {
            e1 = null;
          }  
        if (al1 != null && al1.f() != null && (al1.f()).length >= 3) {
          z z = new z(null, null, al1.f(), f.k);
        } else {
          e1 = null;
        } 
        try {
          if (!cz.c && al1 != null && al1.f() != null && (al1.f()).length >= 3) {
            a((z)al1, f, 0, 0);
            float f1 = u.a(this.b.b(), this.b.c(), al1.f());
            if (Math.abs(1.0F - f1) > 0.001D) {
              this.g = f1;
              this.f = true;
            } 
          } 
          throw e.a();
        } catch (e null) {}
      } catch (e e1) {
        al1 = null;
        e1 = null;
      } 
    } else {
      throw e.a();
    } 
    al al2 = al1;
    if (cz.a) {
      al2 = al1;
      if (!cz.b) {
        try {
          z z1;
          z z2;
          al2 = new al();
          this(q1);
          ah ah3 = new ah();
          this((ag)al2);
          e e = e1;
          try {
            z z4;
            z z5 = s.a(ah3, paramMap);
            if (z5 != null) {
              e = e1;
              if (z5.d() != null) {
                e = e1;
                return a(z5, f, 0, 0);
              } 
            } 
            e e3 = e1;
            if (z5 != null) {
              e3 = e1;
              e = e1;
              if (z5.f() != null) {
                e3 = e1;
                e = e1;
                if ((z5.f()).length >= 3) {
                  e = e1;
                  z4 = new z();
                  e = e1;
                  this(null, null, z5.f(), f.k);
                } 
              } 
            } 
            z3 = z4;
            if (!cz.c && z5 != null) {
              z3 = z4;
              if (z5.f() != null) {
                z3 = z4;
                if ((z5.f()).length >= 3) {
                  z3 = z4;
                  a(z5, f, 0, 0);
                  z3 = z4;
                  float f1 = u.a(this.b.b(), this.b.c(), z5.f());
                  z3 = z4;
                  if (Math.abs(1.0F - f1) > 0.001D) {
                    z3 = z4;
                    this.g = f1;
                    z3 = z4;
                    this.f = true;
                  } 
                } 
              } 
            } 
            z2 = z5;
            z1 = z4;
          } catch (e e3) {
            ah1 = ah3;
            z1 = z3;
            ah3 = ah1;
          } 
          z z3 = z2;
          if (z1 != null) {
            z3 = z2;
            if (z1.f() != null) {
              z3 = z2;
              if ((z1.f()).length >= 3) {
                z z = a(ah3, paramMap, z1, new double[] { 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D });
                a(z, f, 0, 0);
                z3 = z;
                if (!cz.c) {
                  z3 = z;
                  if (z != null) {
                    z3 = z;
                    if (z.f() != null) {
                      z3 = z;
                      if ((z.f()).length >= 3) {
                        z3 = z;
                        if (z.d() == null) {
                          f = u.a(this.b.b(), this.b.c(), z.f());
                          z3 = z;
                          if (Math.abs(1.0F - f) > 0.001D) {
                            this.g = f;
                            this.f = true;
                            z3 = z;
                          } 
                        } 
                      } 
                    } 
                  } 
                } 
              } 
            } 
          } 
          return z3;
        } catch (e e2) {}
      } else {
        return (z)e2;
      } 
    } else {
      return (z)e2;
    } 
    ah ah2 = ah1;
  }
  
  public float c() {
    return this.h;
  }
  
  public z c(List<f> paramList, au paramau) {
    z z;
    s s = new s();
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    hashMap.put(h.b, paramList);
    if (cz.c)
      hashMap.put(h.c, Boolean.valueOf(cz.c)); 
    paramList = null;
    if (paramau != null) {
      try {
        z z1 = s.a(this.c, this.e, hashMap, this.a);
        z = z1;
      } catch (e e) {}
    } else {
      z z1 = s.a(this.c, null, hashMap, this.a);
      z = z1;
    } 
    return z;
  }
  
  public z d(List<f> paramList, au paramau) {
    // Byte code:
    //   0: new com/huawei/hms/scankit/p/s
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: astore #8
    //   9: new java/util/HashMap
    //   12: dup
    //   13: invokespecial <init> : ()V
    //   16: astore #9
    //   18: aload #9
    //   20: getstatic com/huawei/hms/scankit/p/h.b : Lcom/huawei/hms/scankit/p/h;
    //   23: aload_1
    //   24: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   29: pop
    //   30: fconst_1
    //   31: fstore #4
    //   33: aconst_null
    //   34: astore_1
    //   35: aconst_null
    //   36: astore #7
    //   38: aload_2
    //   39: ifnull -> 182
    //   42: fload #4
    //   44: fstore #5
    //   46: aload_0
    //   47: getfield e : Lcom/huawei/hms/scankit/p/ah;
    //   50: astore_2
    //   51: aload_2
    //   52: ifnull -> 134
    //   55: fload #4
    //   57: fstore #5
    //   59: aload_2
    //   60: invokevirtual a : ()I
    //   63: aload_0
    //   64: getfield e : Lcom/huawei/hms/scankit/p/ah;
    //   67: invokevirtual b : ()I
    //   70: invokestatic min : (II)I
    //   73: istore #6
    //   75: iload #6
    //   77: sipush #800
    //   80: if_icmple -> 103
    //   83: iload #6
    //   85: i2f
    //   86: ldc 800.0
    //   88: fdiv
    //   89: fstore #5
    //   91: fload #5
    //   93: fstore_3
    //   94: fload #5
    //   96: ldc_w 1.25
    //   99: fcmpg
    //   100: ifge -> 105
    //   103: fconst_1
    //   104: fstore_3
    //   105: aload #7
    //   107: astore_2
    //   108: fload_3
    //   109: fstore #5
    //   111: aload #8
    //   113: aload_0
    //   114: getfield a : Lcom/huawei/hms/scankit/p/p;
    //   117: aload_0
    //   118: getfield e : Lcom/huawei/hms/scankit/p/ah;
    //   121: fload_3
    //   122: invokevirtual d : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   125: aload #9
    //   127: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;)Lcom/huawei/hms/scankit/p/z;
    //   130: astore_1
    //   131: goto -> 154
    //   134: fload #4
    //   136: fstore #5
    //   138: aload #8
    //   140: aload_0
    //   141: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   144: aload #9
    //   146: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;)Lcom/huawei/hms/scankit/p/z;
    //   149: astore_2
    //   150: aload_2
    //   151: astore_1
    //   152: fconst_1
    //   153: fstore_3
    //   154: aload_1
    //   155: astore_2
    //   156: fload_3
    //   157: fstore #5
    //   159: aload_1
    //   160: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   163: fload_3
    //   164: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   167: fload #4
    //   169: fstore_3
    //   170: goto -> 289
    //   173: astore_1
    //   174: fload #5
    //   176: fstore_3
    //   177: aload_2
    //   178: astore_1
    //   179: goto -> 289
    //   182: fload #4
    //   184: fstore #5
    //   186: aload_0
    //   187: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   190: invokevirtual a : ()I
    //   193: aload_0
    //   194: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   197: invokevirtual b : ()I
    //   200: invokestatic min : (II)I
    //   203: istore #6
    //   205: fload #4
    //   207: fstore_3
    //   208: iload #6
    //   210: sipush #1080
    //   213: if_icmple -> 238
    //   216: iload #6
    //   218: i2f
    //   219: ldc_w 1080.0
    //   222: fdiv
    //   223: fstore_3
    //   224: fload_3
    //   225: ldc_w 1.25
    //   228: fcmpg
    //   229: ifge -> 238
    //   232: fload #4
    //   234: fstore_3
    //   235: goto -> 238
    //   238: aload #8
    //   240: aload_0
    //   241: getfield a : Lcom/huawei/hms/scankit/p/p;
    //   244: aload_0
    //   245: getfield c : Lcom/huawei/hms/scankit/p/ah;
    //   248: fload_3
    //   249: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   252: aload #9
    //   254: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;)Lcom/huawei/hms/scankit/p/z;
    //   257: astore_2
    //   258: aload_2
    //   259: astore_1
    //   260: goto -> 289
    //   263: astore_2
    //   264: fload_3
    //   265: fstore #5
    //   267: aload #8
    //   269: aload_0
    //   270: getfield a : Lcom/huawei/hms/scankit/p/p;
    //   273: aload_0
    //   274: getfield d : Lcom/huawei/hms/scankit/p/ah;
    //   277: fload_3
    //   278: invokevirtual b : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   281: aload #9
    //   283: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;Ljava/util/Map;)Lcom/huawei/hms/scankit/p/z;
    //   286: astore_2
    //   287: aload_2
    //   288: astore_1
    //   289: aload_0
    //   290: aload_1
    //   291: fload_3
    //   292: iconst_0
    //   293: iconst_0
    //   294: invokespecial a : (Lcom/huawei/hms/scankit/p/z;FII)Lcom/huawei/hms/scankit/p/z;
    //   297: areturn
    //   298: astore_2
    //   299: fload #5
    //   301: fstore_3
    //   302: goto -> 289
    // Exception table:
    //   from	to	target	type
    //   46	51	298	com/huawei/hms/scankit/p/e
    //   59	75	298	com/huawei/hms/scankit/p/e
    //   111	131	173	com/huawei/hms/scankit/p/e
    //   138	150	298	com/huawei/hms/scankit/p/e
    //   159	167	173	com/huawei/hms/scankit/p/e
    //   186	205	298	com/huawei/hms/scankit/p/e
    //   238	258	263	com/huawei/hms/scankit/p/e
    //   267	287	298	com/huawei/hms/scankit/p/e
  }
  
  public boolean d() {
    return this.f;
  }
  
  public z e(List<f> paramList, au paramau) {
    z z;
    s s = new s();
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    hashMap.put(h.b, paramList);
    paramList = null;
    if (paramau != null) {
      z z1;
      List<f> list = paramList;
      try {
        z z2 = s.a(this.c, this.d, this.e, hashMap, this.a);
        z = z2;
        z1 = z2;
      } catch (e e) {
        z = z1;
      } 
    } else {
      e e1 = e;
      z z1 = s.a(this.c, this.d, null, (Map)z, this.a);
      z = z1;
      z z2 = z1;
    } 
    return z;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\h.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */