package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.List;

public class av {
  private static aw a;
  
  private static float[] b;
  
  private static ah c;
  
  private static ah d;
  
  private static float e;
  
  private static float f;
  
  private static int g;
  
  private static int h;
  
  private static int i;
  
  private static int j;
  
  private static int k;
  
  private static int l;
  
  private static float m;
  
  private static boolean n;
  
  private static aa a(float paramFloat1, float paramFloat2) {
    float[] arrayOfFloat = b;
    if (arrayOfFloat != null && arrayOfFloat.length == 5) {
      float f = -arrayOfFloat[4];
      double d4 = (paramFloat1 - arrayOfFloat[0]);
      double d1 = f;
      double d2 = Math.cos(d1);
      double d3 = (paramFloat2 - b[1]);
      double d5 = Math.sin(d1);
      arrayOfFloat = b;
      int i = (int)(d4 * d2 + d3 * d5 + arrayOfFloat[0]);
      d3 = -(paramFloat1 - arrayOfFloat[0]);
      d4 = Math.sin(d1);
      d2 = (paramFloat2 - b[1]);
      d1 = Math.cos(d1);
      arrayOfFloat = b;
      int j = (int)(d3 * d4 + d2 * d1 + arrayOfFloat[1]);
      return new aa(i - arrayOfFloat[2] + i, j - arrayOfFloat[3] + j);
    } 
    return new aa(paramFloat1, paramFloat2);
  }
  
  public static ah a() {
    return d;
  }
  
  public static List<au> a(boolean paramBoolean1, ah paramah, int paramInt, boolean paramBoolean2) throws e {
    int j = paramah.a();
    int i = paramah.b();
    byte[] arrayOfByte = paramah.d().a().a();
    b = new float[5];
    aw aw1 = new aw();
    a = aw1;
    aw1.a(paramBoolean1, arrayOfByte, i, j, paramInt, paramBoolean2);
    List<au> list = a.a;
    if (list.size() == 0) {
      b = null;
      e = 0.0F;
      f = 0.0F;
      g = 0;
      h = 0;
      i = 0;
      j = 0;
      k = 0;
      l = 0;
    } 
    return list;
  }
  
  public static void a(aj paramaj, z paramz, float paramFloat) {
    // Byte code:
    //   0: aload_1
    //   1: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   4: astore #26
    //   6: aload #26
    //   8: iconst_0
    //   9: aaload
    //   10: invokevirtual a : ()F
    //   13: fstore #9
    //   15: aload #26
    //   17: iconst_1
    //   18: aaload
    //   19: invokevirtual a : ()F
    //   22: fstore #11
    //   24: aload #26
    //   26: iconst_0
    //   27: aaload
    //   28: invokevirtual b : ()F
    //   31: fstore #12
    //   33: fload #9
    //   35: fload #11
    //   37: fcmpl
    //   38: ifle -> 48
    //   41: fload #9
    //   43: fstore #10
    //   45: goto -> 56
    //   48: fload #11
    //   50: fstore #10
    //   52: fload #9
    //   54: fstore #11
    //   56: fload #10
    //   58: fstore #9
    //   60: fload #10
    //   62: aload_0
    //   63: invokevirtual c : ()I
    //   66: iconst_1
    //   67: isub
    //   68: i2f
    //   69: fcmpl
    //   70: ifle -> 82
    //   73: aload_0
    //   74: invokevirtual c : ()I
    //   77: iconst_1
    //   78: isub
    //   79: i2f
    //   80: fstore #9
    //   82: fload #12
    //   84: fstore #10
    //   86: fload #12
    //   88: aload_0
    //   89: invokevirtual d : ()I
    //   92: iconst_1
    //   93: isub
    //   94: i2f
    //   95: fcmpl
    //   96: ifle -> 108
    //   99: aload_0
    //   100: invokevirtual d : ()I
    //   103: iconst_1
    //   104: isub
    //   105: i2f
    //   106: fstore #10
    //   108: aload_0
    //   109: invokevirtual d : ()I
    //   112: istore #23
    //   114: iload #23
    //   116: newarray int
    //   118: astore #27
    //   120: fload #11
    //   122: f2i
    //   123: istore #16
    //   125: iconst_0
    //   126: istore #15
    //   128: iload #16
    //   130: istore #17
    //   132: fload #9
    //   134: f2i
    //   135: iconst_1
    //   136: isub
    //   137: istore #19
    //   139: iload #17
    //   141: iload #19
    //   143: if_icmpge -> 203
    //   146: fload #10
    //   148: f2i
    //   149: istore #19
    //   151: aload_0
    //   152: iload #17
    //   154: iload #19
    //   156: invokevirtual a : (II)Z
    //   159: istore #25
    //   161: iload #17
    //   163: iconst_1
    //   164: iadd
    //   165: istore #18
    //   167: aload_0
    //   168: iload #18
    //   170: iload #19
    //   172: invokevirtual a : (II)Z
    //   175: istore #24
    //   177: iload #18
    //   179: istore #17
    //   181: iload #24
    //   183: iload #25
    //   185: ixor
    //   186: ifeq -> 132
    //   189: iinc #15, 1
    //   192: iload #18
    //   194: istore #17
    //   196: goto -> 132
    //   199: astore_0
    //   200: goto -> 721
    //   203: iconst_0
    //   204: istore #20
    //   206: iconst_0
    //   207: istore #17
    //   209: iload #15
    //   211: istore #18
    //   213: iconst_0
    //   214: istore #15
    //   216: iload #20
    //   218: iload #23
    //   220: if_icmpge -> 371
    //   223: iload #16
    //   225: istore #21
    //   227: iload #21
    //   229: iload #19
    //   231: if_icmpge -> 286
    //   234: aload_0
    //   235: iload #21
    //   237: iload #20
    //   239: invokevirtual a : (II)Z
    //   242: istore #25
    //   244: iload #21
    //   246: iconst_1
    //   247: iadd
    //   248: istore #22
    //   250: aload_0
    //   251: iload #22
    //   253: iload #20
    //   255: invokevirtual a : (II)Z
    //   258: istore #24
    //   260: iload #22
    //   262: istore #21
    //   264: iload #25
    //   266: iload #24
    //   268: ixor
    //   269: ifeq -> 227
    //   272: iinc #15, 1
    //   275: iload #22
    //   277: istore #21
    //   279: goto -> 227
    //   282: astore_0
    //   283: goto -> 721
    //   286: iload #15
    //   288: i2d
    //   289: dstore #5
    //   291: iload #18
    //   293: i2d
    //   294: dstore_3
    //   295: ldc 0.5
    //   297: f2d
    //   298: dstore #7
    //   300: dload #5
    //   302: dload #7
    //   304: dconst_1
    //   305: dadd
    //   306: dload_3
    //   307: dmul
    //   308: dcmpl
    //   309: ifle -> 318
    //   312: iconst_0
    //   313: istore #15
    //   315: goto -> 333
    //   318: dload #5
    //   320: dload_3
    //   321: dconst_1
    //   322: dload #7
    //   324: dsub
    //   325: dmul
    //   326: dcmpg
    //   327: ifge -> 333
    //   330: goto -> 312
    //   333: aload #27
    //   335: iload #20
    //   337: iload #15
    //   339: iastore
    //   340: iload #17
    //   342: istore #15
    //   344: aload #27
    //   346: iload #20
    //   348: iaload
    //   349: iload #17
    //   351: if_icmple -> 361
    //   354: aload #27
    //   356: iload #20
    //   358: iaload
    //   359: istore #15
    //   361: iinc #20, 1
    //   364: iload #15
    //   366: istore #17
    //   368: goto -> 213
    //   371: fload #9
    //   373: fstore #12
    //   375: iload #17
    //   377: ifgt -> 441
    //   380: aload #26
    //   382: iconst_0
    //   383: aaload
    //   384: invokevirtual b : ()F
    //   387: f2i
    //   388: bipush #10
    //   390: isub
    //   391: istore #15
    //   393: iload #15
    //   395: istore #17
    //   397: iload #15
    //   399: ifge -> 405
    //   402: iconst_0
    //   403: istore #17
    //   405: aload #26
    //   407: iconst_0
    //   408: aaload
    //   409: invokevirtual b : ()F
    //   412: f2i
    //   413: bipush #10
    //   415: iadd
    //   416: istore #16
    //   418: iload #23
    //   420: iconst_1
    //   421: isub
    //   422: istore #15
    //   424: iload #16
    //   426: iload #15
    //   428: if_icmple -> 434
    //   431: goto -> 605
    //   434: iload #16
    //   436: istore #15
    //   438: goto -> 605
    //   441: iload #23
    //   443: newarray float
    //   445: astore_0
    //   446: iconst_0
    //   447: istore #15
    //   449: iload #15
    //   451: iload #23
    //   453: if_icmpge -> 476
    //   456: aload_0
    //   457: iload #15
    //   459: aload #27
    //   461: iload #15
    //   463: iaload
    //   464: i2f
    //   465: iload #17
    //   467: i2f
    //   468: fdiv
    //   469: fastore
    //   470: iinc #15, 1
    //   473: goto -> 449
    //   476: fconst_0
    //   477: fstore #13
    //   479: iconst_0
    //   480: istore #15
    //   482: iload #15
    //   484: iload #23
    //   486: if_icmpge -> 504
    //   489: fload #13
    //   491: aload_0
    //   492: iload #15
    //   494: faload
    //   495: fadd
    //   496: fstore #13
    //   498: iinc #15, 1
    //   501: goto -> 482
    //   504: fload #13
    //   506: iload #23
    //   508: i2f
    //   509: fdiv
    //   510: fstore #14
    //   512: fload #14
    //   514: fstore #13
    //   516: fload #14
    //   518: f2d
    //   519: dconst_1
    //   520: dcmpl
    //   521: ifle -> 528
    //   524: ldc 0.99
    //   526: fstore #13
    //   528: fload #10
    //   530: f2i
    //   531: istore #16
    //   533: iload #16
    //   535: istore #15
    //   537: iload #15
    //   539: iflt -> 561
    //   542: aload_0
    //   543: iload #15
    //   545: faload
    //   546: fload #13
    //   548: fcmpg
    //   549: ifge -> 555
    //   552: goto -> 564
    //   555: iinc #15, -1
    //   558: goto -> 537
    //   561: iconst_0
    //   562: istore #15
    //   564: iload #16
    //   566: iload #23
    //   568: if_icmpge -> 598
    //   571: aload_0
    //   572: iload #16
    //   574: faload
    //   575: fload #13
    //   577: fcmpg
    //   578: ifge -> 592
    //   581: iload #15
    //   583: istore #17
    //   585: iload #16
    //   587: istore #15
    //   589: goto -> 605
    //   592: iinc #16, 1
    //   595: goto -> 564
    //   598: iload #15
    //   600: istore #17
    //   602: iconst_0
    //   603: istore #15
    //   605: iload #17
    //   607: istore #18
    //   609: iload #15
    //   611: istore #16
    //   613: fload #12
    //   615: fstore #10
    //   617: iload #17
    //   619: ifne -> 745
    //   622: iload #17
    //   624: istore #18
    //   626: iload #15
    //   628: istore #16
    //   630: fload #12
    //   632: fstore #10
    //   634: iload #15
    //   636: ifne -> 745
    //   639: aload #26
    //   641: iconst_0
    //   642: aaload
    //   643: invokevirtual b : ()F
    //   646: f2i
    //   647: bipush #10
    //   649: isub
    //   650: istore #16
    //   652: iload #16
    //   654: istore #15
    //   656: iload #16
    //   658: ifge -> 664
    //   661: iconst_0
    //   662: istore #15
    //   664: aload #26
    //   666: iconst_0
    //   667: aaload
    //   668: invokevirtual b : ()F
    //   671: fstore #10
    //   673: fload #10
    //   675: f2i
    //   676: bipush #10
    //   678: iadd
    //   679: istore #17
    //   681: iload #23
    //   683: iconst_1
    //   684: isub
    //   685: istore #19
    //   687: iload #15
    //   689: istore #18
    //   691: iload #17
    //   693: istore #16
    //   695: fload #12
    //   697: fstore #10
    //   699: iload #17
    //   701: iload #19
    //   703: if_icmple -> 745
    //   706: iload #19
    //   708: istore #16
    //   710: iload #15
    //   712: istore #18
    //   714: fload #12
    //   716: fstore #10
    //   718: goto -> 745
    //   721: aload #26
    //   723: iconst_0
    //   724: aaload
    //   725: invokevirtual b : ()F
    //   728: f2i
    //   729: istore #18
    //   731: aload #26
    //   733: iconst_0
    //   734: aaload
    //   735: invokevirtual b : ()F
    //   738: f2i
    //   739: istore #16
    //   741: fload #9
    //   743: fstore #10
    //   745: iload #18
    //   747: i2f
    //   748: fstore #9
    //   750: new com/huawei/hms/scankit/p/aa
    //   753: dup
    //   754: fload #11
    //   756: fload #9
    //   758: invokespecial <init> : (FF)V
    //   761: astore_0
    //   762: new com/huawei/hms/scankit/p/aa
    //   765: dup
    //   766: fload #10
    //   768: fload #9
    //   770: invokespecial <init> : (FF)V
    //   773: astore #26
    //   775: iload #16
    //   777: i2f
    //   778: fstore #9
    //   780: new com/huawei/hms/scankit/p/aa
    //   783: dup
    //   784: fload #10
    //   786: fload #9
    //   788: invokespecial <init> : (FF)V
    //   791: astore #29
    //   793: new com/huawei/hms/scankit/p/aa
    //   796: dup
    //   797: fload #11
    //   799: fload #9
    //   801: invokespecial <init> : (FF)V
    //   804: astore #27
    //   806: iconst_4
    //   807: anewarray com/huawei/hms/scankit/p/aa
    //   810: astore #28
    //   812: aload #28
    //   814: iconst_0
    //   815: aload_0
    //   816: aastore
    //   817: aload #28
    //   819: iconst_1
    //   820: aload #26
    //   822: aastore
    //   823: aload #28
    //   825: iconst_2
    //   826: aload #29
    //   828: aastore
    //   829: aload #28
    //   831: iconst_3
    //   832: aload #27
    //   834: aastore
    //   835: aload #28
    //   837: fload_2
    //   838: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   841: aload_1
    //   842: invokevirtual h : ()V
    //   845: aload_1
    //   846: aload #28
    //   848: invokevirtual a : ([Lcom/huawei/hms/scankit/p/aa;)V
    //   851: return
    //   852: astore_0
    //   853: goto -> 721
    // Exception table:
    //   from	to	target	type
    //   151	161	199	java/lang/IndexOutOfBoundsException
    //   167	177	199	java/lang/IndexOutOfBoundsException
    //   234	244	282	java/lang/IndexOutOfBoundsException
    //   250	260	282	java/lang/IndexOutOfBoundsException
    //   380	393	852	java/lang/IndexOutOfBoundsException
    //   405	418	852	java/lang/IndexOutOfBoundsException
    //   441	446	852	java/lang/IndexOutOfBoundsException
    //   639	652	852	java/lang/IndexOutOfBoundsException
    //   664	673	852	java/lang/IndexOutOfBoundsException
  }
  
  public static void a(boolean paramBoolean) {
    n = paramBoolean;
  }
  
  public static void a(aa[] paramArrayOfaa, float paramFloat) {
    if (paramArrayOfaa != null)
      for (byte b = 0; b < paramArrayOfaa.length; b++)
        paramArrayOfaa[b] = a(paramArrayOfaa[b].a() * paramFloat + k, paramArrayOfaa[b].b() * paramFloat + l);  
  }
  
  public static boolean a(boolean paramBoolean, ah paramah, au paramau) throws e {
    float f1;
    int i = paramah.a();
    int j = paramah.b();
    float[] arrayOfFloat = new float[4];
    arrayOfFloat[0] = paramau.e();
    arrayOfFloat[1] = paramau.f();
    arrayOfFloat[2] = paramau.c();
    arrayOfFloat[3] = paramau.d();
    e = Math.max(paramau.g(), paramau.h());
    f = Math.min(paramau.g(), paramau.h());
    float f2 = 0.0F;
    if (paramBoolean) {
      float f = paramau.j();
      f1 = f2;
      if (paramau.j() != 11.0F)
        if (paramau.j() == 0.0F) {
          f1 = f2;
        } else {
          f1 = f * 15.0F + 7.5F;
        }  
    } else {
      f2 = paramau.i();
      f1 = f2;
      if (paramau.j() == -3.0F) {
        f1 = f2;
        if (paramau.g() < paramau.h())
          f1 = f2 + 90.0F; 
      } 
      f2 = f1;
      if (f1 < 0.0F)
        f2 = f1 + 180.0F; 
      f1 = f2;
      if (paramau.j() >= -2.0F) {
        float f = Math.abs(paramau.j() * 15.0F - f2);
        f1 = f2;
        if (f < 135.0F) {
          f1 = f2;
          if (f > 45.0F)
            f1 = f2 + 90.0F; 
        } 
      } 
    } 
    m = Math.max(arrayOfFloat[2], arrayOfFloat[3]);
    i = (int)Math.max(arrayOfFloat[0] - arrayOfFloat[2] * 0.5D, 0.0D);
    j = (int)Math.max(arrayOfFloat[1] - arrayOfFloat[3] * 0.5D, 0.0D);
    g = Math.min(i - i, (int)arrayOfFloat[2]);
    i = Math.min(j - j, (int)arrayOfFloat[3]);
    h = i;
    j = g;
    if (j > 0 && i > 0) {
      byte[] arrayOfByte;
      c = paramah.a(i, j, j, i);
      f2 = (float)Math.toRadians(f1);
      double d2 = g;
      double d1 = f2;
      j = (int)(d2 * Math.abs(Math.sin(d1)) + h * Math.abs(Math.cos(d1)));
      i = (int)(h * Math.abs(Math.sin(d1)) + g * Math.abs(Math.cos(d1)));
      float[] arrayOfFloat1 = b;
      arrayOfFloat1[0] = i * 0.5F;
      arrayOfFloat1[1] = j * 0.5F;
      arrayOfFloat1[2] = (i - g) * 0.5F;
      arrayOfFloat1[3] = (j - h) * 0.5F;
      arrayOfFloat1[4] = f2;
      if (paramBoolean) {
        arrayOfByte = LoadOpencvJNIUtil.imageRotateLiteSo(c.d().a().a(), h, g, j, i, f1);
      } else {
        arrayOfByte = LoadOpencvJNIUtil.opencvRotate(c.d().a().a(), h, g, j, i, f1);
      } 
      ah ah1 = new ah(new al(new u(arrayOfByte, i, j, 0, 0, i, j, false)));
      f1 = Math.max(arrayOfFloat[2], arrayOfFloat[3]);
      f2 = Math.min(arrayOfFloat[2], arrayOfFloat[3]);
      k = (int)Math.max(i * 0.5D - f1 * 0.5D, 0.0D);
      l = (int)Math.max(j * 0.5D - f2 * 0.5D, 0.0D);
      i = Math.min(i - k, (int)f1);
      j = Math.min(j - l, (int)f2);
      d = ah1.a(k, l, i, j);
      return true;
    } 
    throw e.a("crop_w <= 0 || crop_h <= 0");
  }
  
  public static float b() {
    return e;
  }
  
  public static float c() {
    return f;
  }
  
  public static float d() {
    return m;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\av.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */