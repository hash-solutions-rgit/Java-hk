package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public final class s implements w {
  private Map<h, ?> a;
  
  private w[] b;
  
  private int c = 1080;
  
  private int d = 500;
  
  private int e = 250;
  
  private float f = 1.0F;
  
  private z a(ah paramah) throws e {
    w[] arrayOfW = this.b;
    if (arrayOfW != null) {
      int i = arrayOfW.length;
      byte b = 0;
      while (b < i) {
        w w1 = arrayOfW[b];
        try {
          z z = w1.a(paramah, this.a);
          if (z != null && z.f() != null) {
            aa[] arrayOfAa = z.f();
            int k = arrayOfAa.length;
            byte b1 = 0;
            int j;
            for (j = 0; b1 < k; j = m) {
              int m = j;
              if (arrayOfAa[b1] != null)
                m = j + 1; 
              b1++;
            } 
            if (j == 0 && z.g() == f.j)
              throw e.a(); 
          } 
          return z;
        } catch (e e) {
          b++;
        } 
      } 
    } 
    throw e.a();
  }
  
  public static boolean a(z paramz, float paramFloat1, float paramFloat2) {
    double d = (Math.abs(paramz.f()[0].a() - paramz.f()[1].a()) / paramFloat1);
    return ((d < 0.55D && paramFloat2 > 1.5D) || d < 0.3D);
  }
  
  public static boolean b(z paramz, float paramFloat1, float paramFloat2) {
    return ((Math.abs(paramz.f()[0].a() - paramz.f()[1].a()) / paramFloat1) < 0.75D);
  }
  
  public z a(ah paramah1, ah paramah2, ah paramah3, Map<h, ?> paramMap, p paramp) throws e {
    z z;
    a(paramMap);
    if (paramah3 != null) {
      z = a(paramah3, paramp);
    } else {
      z = a((ah)z, paramah2, paramp);
    } 
    return z;
  }
  
  public z a(ah paramah1, ah paramah2, p paramp) throws e {
    // Byte code:
    //   0: aload_1
    //   1: invokevirtual a : ()I
    //   4: istore #9
    //   6: aload_1
    //   7: invokevirtual b : ()I
    //   10: istore #8
    //   12: iload #9
    //   14: iload #8
    //   16: if_icmpge -> 26
    //   19: iload #9
    //   21: istore #8
    //   23: goto -> 26
    //   26: iload #8
    //   28: i2f
    //   29: fstore #4
    //   31: fconst_1
    //   32: fstore #5
    //   34: fload #4
    //   36: fconst_1
    //   37: fmul
    //   38: fstore #7
    //   40: fload #7
    //   42: aload_0
    //   43: getfield c : I
    //   46: i2f
    //   47: fdiv
    //   48: fstore #6
    //   50: fload #6
    //   52: fstore #4
    //   54: fload #6
    //   56: aload_0
    //   57: getfield f : F
    //   60: fcmpg
    //   61: ifge -> 67
    //   64: fconst_1
    //   65: fstore #4
    //   67: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   70: ifeq -> 85
    //   73: aload_3
    //   74: aload_1
    //   75: fload #4
    //   77: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   80: astore #16
    //   82: goto -> 111
    //   85: fload #4
    //   87: ldc 1.5
    //   89: fcmpl
    //   90: ifle -> 105
    //   93: aload_3
    //   94: aload_1
    //   95: fload #4
    //   97: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   100: astore #16
    //   102: goto -> 111
    //   105: aload_1
    //   106: astore #16
    //   108: fconst_1
    //   109: fstore #4
    //   111: aconst_null
    //   112: astore #22
    //   114: aconst_null
    //   115: astore #19
    //   117: aconst_null
    //   118: astore #17
    //   120: aconst_null
    //   121: astore #20
    //   123: aconst_null
    //   124: astore #23
    //   126: aconst_null
    //   127: astore #21
    //   129: aconst_null
    //   130: astore #18
    //   132: iconst_1
    //   133: istore #10
    //   135: iconst_0
    //   136: istore #11
    //   138: iconst_0
    //   139: istore #9
    //   141: iconst_0
    //   142: istore #14
    //   144: iconst_0
    //   145: istore #12
    //   147: iconst_0
    //   148: istore #13
    //   150: aload #23
    //   152: astore #15
    //   154: iload #14
    //   156: istore #8
    //   158: getstatic com/huawei/hms/scankit/p/cz.b : Z
    //   161: ifne -> 356
    //   164: aload #23
    //   166: astore #15
    //   168: iload #14
    //   170: istore #8
    //   172: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   175: ifeq -> 356
    //   178: aload #23
    //   180: astore #15
    //   182: iload #14
    //   184: istore #8
    //   186: aload_0
    //   187: aload #16
    //   189: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/z;
    //   192: astore #16
    //   194: aload #16
    //   196: ifnull -> 236
    //   199: aload #23
    //   201: astore #15
    //   203: iload #14
    //   205: istore #8
    //   207: aload #16
    //   209: invokevirtual d : ()Ljava/lang/String;
    //   212: ifnull -> 236
    //   215: aload #23
    //   217: astore #15
    //   219: iload #14
    //   221: istore #8
    //   223: aload #16
    //   225: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   228: fload #4
    //   230: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   233: aload #16
    //   235: areturn
    //   236: aload #22
    //   238: astore_1
    //   239: iload #13
    //   241: istore #9
    //   243: aload #23
    //   245: astore #15
    //   247: iload #14
    //   249: istore #8
    //   251: getstatic com/huawei/hms/scankit/p/cz.c : Z
    //   254: ifne -> 345
    //   257: aload #22
    //   259: astore_1
    //   260: iload #13
    //   262: istore #9
    //   264: aload #16
    //   266: ifnull -> 345
    //   269: aload #22
    //   271: astore_1
    //   272: iload #13
    //   274: istore #9
    //   276: aload #23
    //   278: astore #15
    //   280: iload #14
    //   282: istore #8
    //   284: aload #16
    //   286: invokevirtual d : ()Ljava/lang/String;
    //   289: ifnonnull -> 345
    //   292: aload #23
    //   294: astore #15
    //   296: iload #14
    //   298: istore #8
    //   300: aload #16
    //   302: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   305: arraylength
    //   306: istore #11
    //   308: aload #22
    //   310: astore_1
    //   311: iload #13
    //   313: istore #9
    //   315: iload #11
    //   317: iconst_3
    //   318: if_icmplt -> 345
    //   321: aload #16
    //   323: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   326: invokevirtual clone : ()Ljava/lang/Object;
    //   329: checkcast [Lcom/huawei/hms/scankit/p/aa;
    //   332: astore_1
    //   333: iconst_1
    //   334: istore #9
    //   336: goto -> 345
    //   339: iconst_1
    //   340: istore #8
    //   342: goto -> 695
    //   345: aload_1
    //   346: astore #15
    //   348: iload #9
    //   350: istore #8
    //   352: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   355: athrow
    //   356: aload_0
    //   357: aload_3
    //   358: aload #16
    //   360: invokevirtual b : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/ah;
    //   363: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/z;
    //   366: astore #18
    //   368: aload #18
    //   370: ifnull -> 410
    //   373: aload #21
    //   375: astore #15
    //   377: iload #12
    //   379: istore #8
    //   381: aload #18
    //   383: invokevirtual d : ()Ljava/lang/String;
    //   386: ifnull -> 410
    //   389: aload #21
    //   391: astore #15
    //   393: iload #12
    //   395: istore #8
    //   397: aload #18
    //   399: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   402: fload #4
    //   404: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   407: aload #18
    //   409: areturn
    //   410: aload #19
    //   412: astore #16
    //   414: iload #11
    //   416: istore #9
    //   418: aload #21
    //   420: astore #15
    //   422: iload #12
    //   424: istore #8
    //   426: getstatic com/huawei/hms/scankit/p/cz.c : Z
    //   429: ifne -> 530
    //   432: aload #19
    //   434: astore #16
    //   436: iload #11
    //   438: istore #9
    //   440: aload #18
    //   442: ifnull -> 530
    //   445: aload #19
    //   447: astore #16
    //   449: iload #11
    //   451: istore #9
    //   453: aload #21
    //   455: astore #15
    //   457: iload #12
    //   459: istore #8
    //   461: aload #18
    //   463: invokevirtual d : ()Ljava/lang/String;
    //   466: ifnonnull -> 530
    //   469: aload #21
    //   471: astore #15
    //   473: iload #12
    //   475: istore #8
    //   477: aload #18
    //   479: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   482: arraylength
    //   483: istore #12
    //   485: aload #19
    //   487: astore #16
    //   489: iload #11
    //   491: istore #9
    //   493: iload #12
    //   495: iconst_3
    //   496: if_icmplt -> 530
    //   499: aload #18
    //   501: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   504: invokevirtual clone : ()Ljava/lang/Object;
    //   507: checkcast [Lcom/huawei/hms/scankit/p/aa;
    //   510: astore #16
    //   512: iconst_1
    //   513: istore #9
    //   515: goto -> 530
    //   518: astore #15
    //   520: iconst_1
    //   521: istore #8
    //   523: aload #17
    //   525: astore #15
    //   527: goto -> 542
    //   530: aload #16
    //   532: astore #15
    //   534: iload #9
    //   536: istore #8
    //   538: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   541: athrow
    //   542: aload #18
    //   544: astore #16
    //   546: goto -> 562
    //   549: astore #15
    //   551: aconst_null
    //   552: astore #15
    //   554: iload #9
    //   556: istore #8
    //   558: aload #20
    //   560: astore #16
    //   562: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   565: ifeq -> 691
    //   568: fload #7
    //   570: aload_0
    //   571: getfield d : I
    //   574: i2f
    //   575: fdiv
    //   576: fstore #6
    //   578: fload #6
    //   580: fstore #4
    //   582: fload #6
    //   584: aload_0
    //   585: getfield f : F
    //   588: fcmpg
    //   589: ifge -> 595
    //   592: fconst_1
    //   593: fstore #4
    //   595: aload_0
    //   596: aload_3
    //   597: aload_3
    //   598: aload_1
    //   599: fload #4
    //   601: invokevirtual g : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   604: invokevirtual d : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/ah;
    //   607: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/z;
    //   610: astore_1
    //   611: aload_1
    //   612: ifnull -> 633
    //   615: aload_1
    //   616: invokevirtual d : ()Ljava/lang/String;
    //   619: ifnull -> 633
    //   622: aload_1
    //   623: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   626: fload #4
    //   628: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   631: aload_1
    //   632: areturn
    //   633: getstatic com/huawei/hms/scankit/p/cz.c : Z
    //   636: ifne -> 687
    //   639: aload_1
    //   640: ifnull -> 687
    //   643: aload_1
    //   644: invokevirtual d : ()Ljava/lang/String;
    //   647: ifnonnull -> 687
    //   650: aload_1
    //   651: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   654: arraylength
    //   655: istore #9
    //   657: iload #9
    //   659: iconst_3
    //   660: if_icmplt -> 687
    //   663: aload_1
    //   664: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   667: invokevirtual clone : ()Ljava/lang/Object;
    //   670: checkcast [Lcom/huawei/hms/scankit/p/aa;
    //   673: astore_1
    //   674: aload_1
    //   675: astore #15
    //   677: iconst_1
    //   678: istore #8
    //   680: goto -> 687
    //   683: astore_1
    //   684: goto -> 339
    //   687: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   690: athrow
    //   691: goto -> 807
    //   694: astore_1
    //   695: fload #7
    //   697: aload_0
    //   698: getfield c : I
    //   701: i2f
    //   702: fdiv
    //   703: fstore #4
    //   705: fload #4
    //   707: aload_0
    //   708: getfield f : F
    //   711: fcmpg
    //   712: ifge -> 722
    //   715: fload #5
    //   717: fstore #4
    //   719: goto -> 722
    //   722: aload_0
    //   723: aload_3
    //   724: aload_2
    //   725: fload #4
    //   727: invokevirtual b : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   730: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/z;
    //   733: astore_1
    //   734: aload_1
    //   735: ifnull -> 756
    //   738: aload_1
    //   739: invokevirtual d : ()Ljava/lang/String;
    //   742: ifnull -> 756
    //   745: aload_1
    //   746: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   749: fload #4
    //   751: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   754: aload_1
    //   755: areturn
    //   756: getstatic com/huawei/hms/scankit/p/cz.c : Z
    //   759: ifne -> 804
    //   762: aload_1
    //   763: ifnull -> 804
    //   766: aload_1
    //   767: invokevirtual d : ()Ljava/lang/String;
    //   770: ifnonnull -> 804
    //   773: aload_1
    //   774: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   777: arraylength
    //   778: iconst_3
    //   779: if_icmplt -> 804
    //   782: aload_1
    //   783: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   786: invokevirtual clone : ()Ljava/lang/Object;
    //   789: checkcast [Lcom/huawei/hms/scankit/p/aa;
    //   792: astore #15
    //   794: aload_1
    //   795: astore #16
    //   797: iload #10
    //   799: istore #8
    //   801: goto -> 807
    //   804: aload_1
    //   805: astore #16
    //   807: aload #16
    //   809: ifnull -> 842
    //   812: iload #8
    //   814: ifeq -> 829
    //   817: aload #16
    //   819: invokevirtual h : ()V
    //   822: aload #16
    //   824: aload #15
    //   826: invokevirtual b : ([Lcom/huawei/hms/scankit/p/aa;)V
    //   829: aload #16
    //   831: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   834: fload #4
    //   836: invokestatic a : ([Lcom/huawei/hms/scankit/p/aa;F)V
    //   839: aload #16
    //   841: areturn
    //   842: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   845: athrow
    //   846: astore_1
    //   847: goto -> 695
    //   850: astore_1
    //   851: aload #18
    //   853: astore #15
    //   855: goto -> 339
    //   858: astore #16
    //   860: goto -> 542
    // Exception table:
    //   from	to	target	type
    //   158	164	846	com/huawei/hms/scankit/p/e
    //   172	178	846	com/huawei/hms/scankit/p/e
    //   186	194	846	com/huawei/hms/scankit/p/e
    //   207	215	846	com/huawei/hms/scankit/p/e
    //   223	233	846	com/huawei/hms/scankit/p/e
    //   251	257	846	com/huawei/hms/scankit/p/e
    //   284	292	846	com/huawei/hms/scankit/p/e
    //   300	308	846	com/huawei/hms/scankit/p/e
    //   321	333	850	com/huawei/hms/scankit/p/e
    //   352	356	846	com/huawei/hms/scankit/p/e
    //   356	368	549	com/huawei/hms/scankit/p/e
    //   381	389	858	com/huawei/hms/scankit/p/e
    //   397	407	858	com/huawei/hms/scankit/p/e
    //   426	432	858	com/huawei/hms/scankit/p/e
    //   461	469	858	com/huawei/hms/scankit/p/e
    //   477	485	858	com/huawei/hms/scankit/p/e
    //   499	512	518	com/huawei/hms/scankit/p/e
    //   538	542	858	com/huawei/hms/scankit/p/e
    //   562	578	694	com/huawei/hms/scankit/p/e
    //   582	592	694	com/huawei/hms/scankit/p/e
    //   595	611	694	com/huawei/hms/scankit/p/e
    //   615	631	694	com/huawei/hms/scankit/p/e
    //   633	639	694	com/huawei/hms/scankit/p/e
    //   643	657	694	com/huawei/hms/scankit/p/e
    //   663	674	683	com/huawei/hms/scankit/p/e
    //   687	691	846	com/huawei/hms/scankit/p/e
  }
  
  public z a(ah paramah1, ah paramah2, Map<h, Object> paramMap, p paramp) throws e {
    // Byte code:
    //   0: aload_3
    //   1: getstatic com/huawei/hms/scankit/p/h.c : Lcom/huawei/hms/scankit/p/h;
    //   4: invokeinterface containsKey : (Ljava/lang/Object;)Z
    //   9: istore #14
    //   11: fconst_1
    //   12: fstore #8
    //   14: iconst_1
    //   15: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   18: astore #18
    //   20: aload_2
    //   21: ifnull -> 435
    //   24: invokestatic c : ()F
    //   27: fconst_0
    //   28: fcmpl
    //   29: ifle -> 44
    //   32: invokestatic b : ()F
    //   35: invokestatic c : ()F
    //   38: fdiv
    //   39: fstore #7
    //   41: goto -> 47
    //   44: fconst_1
    //   45: fstore #7
    //   47: aload_2
    //   48: invokevirtual a : ()I
    //   51: istore #13
    //   53: aload_2
    //   54: invokevirtual b : ()I
    //   57: istore #12
    //   59: invokestatic d : ()F
    //   62: fstore #10
    //   64: iload #13
    //   66: iload #12
    //   68: if_icmpge -> 78
    //   71: iload #13
    //   73: istore #12
    //   75: goto -> 78
    //   78: iload #12
    //   80: i2f
    //   81: fconst_1
    //   82: fmul
    //   83: fstore #11
    //   85: aload_0
    //   86: getfield d : I
    //   89: istore #12
    //   91: fload #11
    //   93: iload #12
    //   95: i2f
    //   96: fdiv
    //   97: fstore #9
    //   99: fload #9
    //   101: fstore #5
    //   103: fload #9
    //   105: fstore #6
    //   107: fload #9
    //   109: aload_0
    //   110: getfield f : F
    //   113: fcmpg
    //   114: ifge -> 120
    //   117: fconst_1
    //   118: fstore #5
    //   120: fload #5
    //   122: fstore #6
    //   124: aload #4
    //   126: aload_2
    //   127: fload #5
    //   129: invokevirtual g : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   132: astore #16
    //   134: aload_0
    //   135: aload_3
    //   136: invokevirtual a : (Ljava/util/Map;)V
    //   139: aload_0
    //   140: aload #16
    //   142: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/z;
    //   145: astore #15
    //   147: fload #10
    //   149: fload #5
    //   151: fdiv
    //   152: fstore #6
    //   154: aload #15
    //   156: fload #6
    //   158: fload #7
    //   160: invokestatic b : (Lcom/huawei/hms/scankit/p/z;FF)Z
    //   163: ifeq -> 170
    //   166: iconst_1
    //   167: invokestatic a : (Z)V
    //   170: aload #15
    //   172: fload #6
    //   174: fload #7
    //   176: invokestatic a : (Lcom/huawei/hms/scankit/p/z;FF)Z
    //   179: ifne -> 185
    //   182: goto -> 417
    //   185: iconst_1
    //   186: invokestatic a : (Z)V
    //   189: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   192: athrow
    //   193: astore #15
    //   195: aload_1
    //   196: astore #15
    //   198: fload #6
    //   200: fstore #5
    //   202: goto -> 213
    //   205: astore #15
    //   207: aload_1
    //   208: astore #15
    //   210: fconst_1
    //   211: fstore #5
    //   213: aconst_null
    //   214: astore #17
    //   216: aload #15
    //   218: astore #16
    //   220: aload #17
    //   222: astore #15
    //   224: getstatic com/huawei/hms/scankit/p/cz.g : Z
    //   227: ifeq -> 417
    //   230: fload #11
    //   232: aload_0
    //   233: getfield e : I
    //   236: i2f
    //   237: fdiv
    //   238: fstore #5
    //   240: fload #5
    //   242: aload_0
    //   243: getfield f : F
    //   246: fcmpg
    //   247: ifge -> 257
    //   250: fload #8
    //   252: fstore #5
    //   254: goto -> 257
    //   257: aload #4
    //   259: aload_2
    //   260: fload #5
    //   262: invokevirtual h : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   265: astore #16
    //   267: aload_0
    //   268: aload_3
    //   269: invokevirtual a : (Ljava/util/Map;)V
    //   272: aload_3
    //   273: getstatic com/huawei/hms/scankit/p/h.d : Lcom/huawei/hms/scankit/p/h;
    //   276: iconst_2
    //   277: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   280: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   285: pop
    //   286: aload_0
    //   287: aload #4
    //   289: aload #16
    //   291: invokevirtual e : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/ah;
    //   294: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/z;
    //   297: astore #15
    //   299: fload #10
    //   301: fload #5
    //   303: fdiv
    //   304: fstore #6
    //   306: aload #15
    //   308: fload #6
    //   310: fload #7
    //   312: invokestatic b : (Lcom/huawei/hms/scankit/p/z;FF)Z
    //   315: ifeq -> 322
    //   318: iconst_1
    //   319: invokestatic a : (Z)V
    //   322: aload #15
    //   324: fload #6
    //   326: fload #7
    //   328: invokestatic a : (Lcom/huawei/hms/scankit/p/z;FF)Z
    //   331: ifne -> 337
    //   334: goto -> 417
    //   337: iconst_1
    //   338: invokestatic a : (Z)V
    //   341: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   344: athrow
    //   345: astore_2
    //   346: aload_3
    //   347: getstatic com/huawei/hms/scankit/p/h.d : Lcom/huawei/hms/scankit/p/h;
    //   350: aload #18
    //   352: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   357: pop
    //   358: aload_0
    //   359: aload #4
    //   361: aload #16
    //   363: invokevirtual f : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/ah;
    //   366: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/z;
    //   369: astore #15
    //   371: fload #10
    //   373: fload #5
    //   375: fdiv
    //   376: fstore #6
    //   378: aload #15
    //   380: fload #6
    //   382: fload #7
    //   384: invokestatic b : (Lcom/huawei/hms/scankit/p/z;FF)Z
    //   387: ifeq -> 394
    //   390: iconst_1
    //   391: invokestatic a : (Z)V
    //   394: aload #15
    //   396: fload #6
    //   398: fload #7
    //   400: invokestatic a : (Lcom/huawei/hms/scankit/p/z;FF)Z
    //   403: ifne -> 409
    //   406: goto -> 334
    //   409: iconst_1
    //   410: invokestatic a : (Z)V
    //   413: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   416: athrow
    //   417: iconst_0
    //   418: istore #12
    //   420: aload #15
    //   422: astore_2
    //   423: aload #16
    //   425: astore #15
    //   427: goto -> 682
    //   430: astore_1
    //   431: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   434: athrow
    //   435: iload #14
    //   437: ifne -> 453
    //   440: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   443: ifne -> 449
    //   446: goto -> 453
    //   449: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   452: athrow
    //   453: aload_1
    //   454: invokevirtual a : ()I
    //   457: istore #13
    //   459: aload_1
    //   460: invokevirtual b : ()I
    //   463: istore #12
    //   465: iload #13
    //   467: iload #12
    //   469: if_icmpge -> 479
    //   472: iload #13
    //   474: istore #12
    //   476: goto -> 479
    //   479: iload #12
    //   481: i2f
    //   482: fconst_1
    //   483: fmul
    //   484: aload_0
    //   485: getfield c : I
    //   488: i2f
    //   489: fdiv
    //   490: fstore #5
    //   492: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   495: ifeq -> 513
    //   498: aload #4
    //   500: aload_1
    //   501: fload #5
    //   503: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   506: astore_2
    //   507: aload_2
    //   508: astore #15
    //   510: goto -> 540
    //   513: fload #5
    //   515: ldc 1.5
    //   517: fcmpl
    //   518: ifle -> 533
    //   521: aload #4
    //   523: aload_1
    //   524: fload #5
    //   526: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;F)Lcom/huawei/hms/scankit/p/ah;
    //   529: astore_2
    //   530: goto -> 507
    //   533: aload_1
    //   534: astore #15
    //   536: fload #8
    //   538: fstore #5
    //   540: aload_0
    //   541: aload_3
    //   542: invokevirtual a : (Ljava/util/Map;)V
    //   545: getstatic com/huawei/hms/scankit/p/cz.b : Z
    //   548: ifne -> 584
    //   551: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   554: ifeq -> 584
    //   557: aload_3
    //   558: getstatic com/huawei/hms/scankit/p/h.d : Lcom/huawei/hms/scankit/p/h;
    //   561: iconst_0
    //   562: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   565: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   570: pop
    //   571: aload_0
    //   572: aload #15
    //   574: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/z;
    //   577: astore_2
    //   578: iconst_0
    //   579: istore #12
    //   581: goto -> 682
    //   584: iconst_0
    //   585: istore #12
    //   587: iload #12
    //   589: iconst_2
    //   590: if_icmpge -> 677
    //   593: iload #12
    //   595: iconst_1
    //   596: if_icmpne -> 622
    //   599: aload #15
    //   601: invokestatic a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/ah;
    //   604: astore_2
    //   605: aload_0
    //   606: aload #4
    //   608: aload_2
    //   609: invokevirtual c : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/ah;
    //   612: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/z;
    //   615: astore_2
    //   616: iconst_1
    //   617: istore #12
    //   619: goto -> 682
    //   622: aload_0
    //   623: aload #4
    //   625: aload #15
    //   627: invokevirtual b : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/ah;
    //   630: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/z;
    //   633: astore_2
    //   634: goto -> 578
    //   637: astore_2
    //   638: getstatic com/huawei/hms/scankit/p/cz.g : Z
    //   641: ifeq -> 671
    //   644: aload_3
    //   645: getstatic com/huawei/hms/scankit/p/h.d : Lcom/huawei/hms/scankit/p/h;
    //   648: aload #18
    //   650: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   655: pop
    //   656: aload_0
    //   657: aload #4
    //   659: aload #15
    //   661: invokevirtual a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/ah;
    //   664: invokespecial a : (Lcom/huawei/hms/scankit/p/ah;)Lcom/huawei/hms/scankit/p/z;
    //   667: astore_2
    //   668: goto -> 578
    //   671: iinc #12, 1
    //   674: goto -> 587
    //   677: iconst_0
    //   678: istore #12
    //   680: aconst_null
    //   681: astore_2
    //   682: aload_2
    //   683: ifnull -> 769
    //   686: aload #15
    //   688: invokevirtual c : ()Lcom/huawei/hms/scankit/p/aj;
    //   691: aload_2
    //   692: fload #5
    //   694: invokestatic a : (Lcom/huawei/hms/scankit/p/aj;Lcom/huawei/hms/scankit/p/z;F)V
    //   697: iload #12
    //   699: ifeq -> 767
    //   702: aload_2
    //   703: invokevirtual f : ()[Lcom/huawei/hms/scankit/p/aa;
    //   706: astore_3
    //   707: aload_3
    //   708: ifnull -> 767
    //   711: iconst_0
    //   712: istore #12
    //   714: iload #12
    //   716: aload_3
    //   717: arraylength
    //   718: if_icmpge -> 767
    //   721: aload_3
    //   722: iload #12
    //   724: aaload
    //   725: ifnull -> 761
    //   728: aload_3
    //   729: iload #12
    //   731: new com/huawei/hms/scankit/p/aa
    //   734: dup
    //   735: aload_3
    //   736: iload #12
    //   738: aaload
    //   739: invokevirtual b : ()F
    //   742: aload_1
    //   743: invokevirtual b : ()I
    //   746: iconst_1
    //   747: isub
    //   748: i2f
    //   749: aload_3
    //   750: iload #12
    //   752: aaload
    //   753: invokevirtual a : ()F
    //   756: fsub
    //   757: invokespecial <init> : (FF)V
    //   760: aastore
    //   761: iinc #12, 1
    //   764: goto -> 714
    //   767: aload_2
    //   768: areturn
    //   769: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   772: athrow
    //   773: astore #15
    //   775: aload #16
    //   777: astore #15
    //   779: goto -> 213
    //   782: astore #17
    //   784: goto -> 224
    //   787: astore_2
    //   788: goto -> 671
    // Exception table:
    //   from	to	target	type
    //   47	64	430	com/huawei/hms/scankit/p/e
    //   85	91	205	com/huawei/hms/scankit/p/e
    //   107	117	193	com/huawei/hms/scankit/p/e
    //   124	134	193	com/huawei/hms/scankit/p/e
    //   134	147	773	com/huawei/hms/scankit/p/e
    //   154	170	782	com/huawei/hms/scankit/p/e
    //   170	182	782	com/huawei/hms/scankit/p/e
    //   185	189	782	com/huawei/hms/scankit/p/e
    //   189	193	773	com/huawei/hms/scankit/p/e
    //   224	250	430	com/huawei/hms/scankit/p/e
    //   257	272	430	com/huawei/hms/scankit/p/e
    //   272	299	345	com/huawei/hms/scankit/p/e
    //   306	322	345	com/huawei/hms/scankit/p/e
    //   322	334	345	com/huawei/hms/scankit/p/e
    //   337	345	345	com/huawei/hms/scankit/p/e
    //   346	371	430	com/huawei/hms/scankit/p/e
    //   378	394	430	com/huawei/hms/scankit/p/e
    //   394	406	430	com/huawei/hms/scankit/p/e
    //   409	417	430	com/huawei/hms/scankit/p/e
    //   605	616	787	com/huawei/hms/scankit/p/e
    //   622	634	637	com/huawei/hms/scankit/p/e
    //   638	668	787	com/huawei/hms/scankit/p/e
  }
  
  public z a(ah paramah, p paramp) throws e {
    e e1;
    boolean bool = true;
    e e2 = null;
    ah ah1 = null;
    ah ah3 = null;
    ah ah4 = null;
    int m = 0;
    int k = 0;
    int j = 0;
    ah ah2 = ah1;
    int i = m;
    try {
      aa[] arrayOfAa;
      int n = paramah.a();
      ah2 = ah1;
      i = m;
      m = paramah.b();
      if (n < m) {
        i = n;
      } else {
        i = m;
      } 
      float f = i * 1.0F;
      ah1 = ah3;
      n = k;
      try {
        aa[] arrayOfAa1;
        float f2 = f / this.d;
        float f1 = f2;
        ah1 = ah3;
        n = k;
        if (f2 < this.f)
          f1 = 1.0F; 
        ah1 = ah3;
        n = k;
        ah2 = paramp.g(paramah, f1);
        ah1 = ah3;
        n = k;
        a(this.a);
        ah1 = ah3;
        n = k;
        z z = a(ah2);
        if (z != null) {
          ah1 = ah3;
          n = k;
          if (z.d() != null) {
            ah1 = ah3;
            n = k;
            av.a(z.f(), f1);
            return z;
          } 
        } 
        ah2 = ah4;
        i = j;
        ah1 = ah3;
        n = k;
        if (!cz.c) {
          ah2 = ah4;
          i = j;
          if (z != null) {
            ah2 = ah4;
            i = j;
            ah1 = ah3;
            n = k;
            if (z.d() == null) {
              ah1 = ah3;
              n = k;
              k = (z.f()).length;
              ah2 = ah4;
              i = j;
              if (k >= 3)
                try {
                  arrayOfAa1 = (aa[])z.f().clone();
                  i = 1;
                } catch (e e) {
                  n = 1;
                  e = e2;
                }  
            } 
          } 
        } 
        arrayOfAa = arrayOfAa1;
        n = i;
        throw e.a();
      } catch (e e) {
        aa[] arrayOfAa1 = arrayOfAa;
        i = n;
        float f2 = f / this.e;
        float f1 = f2;
        arrayOfAa1 = arrayOfAa;
        i = n;
        if (f2 < this.f)
          f1 = 1.0F; 
        arrayOfAa1 = arrayOfAa;
        i = n;
        ah3 = paramp.h(paramah, f1);
        arrayOfAa1 = arrayOfAa;
        i = n;
        a(this.a);
        arrayOfAa1 = arrayOfAa;
        i = n;
        try {
          z z = a(paramp.e(ah3));
          if (z != null) {
            arrayOfAa1 = arrayOfAa;
            i = n;
            if (z.d() != null) {
              arrayOfAa1 = arrayOfAa;
              i = n;
              av.a(z.f(), f1);
              return z;
            } 
          } 
          aa[] arrayOfAa2 = arrayOfAa;
          j = n;
          arrayOfAa1 = arrayOfAa;
          i = n;
          if (!cz.c) {
            arrayOfAa2 = arrayOfAa;
            j = n;
            if (z != null) {
              arrayOfAa2 = arrayOfAa;
              j = n;
              arrayOfAa1 = arrayOfAa;
              i = n;
              if (z.d() == null) {
                arrayOfAa1 = arrayOfAa;
                i = n;
                k = (z.f()).length;
                arrayOfAa2 = arrayOfAa;
                j = n;
                if (k >= 3)
                  try {
                    arrayOfAa2 = (aa[])z.f().clone();
                    j = 1;
                  } catch (e null) {
                    n = 1;
                  }  
              } 
            } 
          } 
          arrayOfAa1 = arrayOfAa2;
          i = j;
          throw e.a();
        } catch (e e4) {
          aa[] arrayOfAa3 = arrayOfAa1;
          n = i;
          arrayOfAa1 = arrayOfAa3;
          i = n;
          z z = a(paramp.f(ah3));
          if (z != null) {
            arrayOfAa1 = arrayOfAa3;
            i = n;
            if (z.d() != null) {
              arrayOfAa1 = arrayOfAa3;
              i = n;
              av.a(z.f(), f1);
              return z;
            } 
          } 
          aa[] arrayOfAa2 = arrayOfAa3;
          j = n;
          arrayOfAa1 = arrayOfAa3;
          i = n;
          if (!cz.c) {
            arrayOfAa2 = arrayOfAa3;
            j = n;
            if (z != null) {
              arrayOfAa2 = arrayOfAa3;
              j = n;
              arrayOfAa1 = arrayOfAa3;
              i = n;
              if (z.d() == null) {
                arrayOfAa1 = arrayOfAa3;
                i = n;
                k = (z.f()).length;
                arrayOfAa2 = arrayOfAa3;
                j = n;
                if (k >= 3)
                  try {
                    arrayOfAa2 = (aa[])z.f().clone();
                    j = 1;
                  } catch (e e3) {
                    i = 1;
                  }  
              } 
            } 
          } 
          e1 = e3;
          i = j;
        } 
      } 
      throw e.a();
    } catch (e e3) {
      aa[] arrayOfAa;
      e e4 = e1;
      z z = a(new ah(new am(paramah.d().a())));
      if (z != null && z.d() != null) {
        av.a(z.f(), 1.0F);
        return z;
      } 
      if (!cz.c && z != null && z.d() == null && (z.f()).length >= 3) {
        arrayOfAa = (aa[])z.f().clone();
        i = bool;
      } 
      if (z != null) {
        if (i != 0) {
          z.h();
          z.b(arrayOfAa);
        } 
        av.a(z.f(), 1.0F);
        return z;
      } 
      throw e.a();
    } 
  }
  
  public z a(ah paramah, Map<h, ?> paramMap) throws e {
    a(paramMap);
    return a(paramah);
  }
  
  public void a(Map<h, ?> paramMap) {
    Collection collection;
    this.a = paramMap;
    if (paramMap == null) {
      collection = null;
    } else {
      collection = (Collection)paramMap.get(h.b);
    } 
    ArrayList<be> arrayList = new ArrayList();
    if (collection != null) {
      boolean bool;
      if (collection.contains(f.l) || collection.contains(f.m) || collection.contains(f.h) || collection.contains(f.g) || collection.contains(f.b) || collection.contains(f.c) || collection.contains(f.d) || collection.contains(f.e) || collection.contains(f.i)) {
        bool = true;
      } else {
        bool = false;
      } 
      if (bool)
        arrayList.add(new be(paramMap)); 
      if (collection.contains(f.k))
        arrayList.add(new cu()); 
      if (collection.contains(f.f))
        arrayList.add(new ap()); 
      if (collection.contains(f.a))
        arrayList.add(new b()); 
      if (collection.contains(f.j))
        arrayList.add(new cc()); 
    } 
    this.b = arrayList.<w>toArray(new w[arrayList.size()]);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\s.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */