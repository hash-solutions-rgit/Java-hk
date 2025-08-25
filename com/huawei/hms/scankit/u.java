package com.huawei.hms.scankit;

import com.huawei.hms.scankit.p.aa;

public class u {
  public static float a(int paramInt1, int paramInt2, aa[] paramArrayOfaa) {
    // Byte code:
    //   0: aload_2
    //   1: arraylength
    //   2: iconst_3
    //   3: if_icmplt -> 990
    //   6: aload_2
    //   7: iconst_0
    //   8: aaload
    //   9: invokevirtual a : ()F
    //   12: fstore #10
    //   14: aload_2
    //   15: iconst_1
    //   16: aaload
    //   17: invokevirtual a : ()F
    //   20: fstore #7
    //   22: aload_2
    //   23: iconst_2
    //   24: aaload
    //   25: invokevirtual a : ()F
    //   28: fstore #13
    //   30: aload_2
    //   31: iconst_0
    //   32: aaload
    //   33: invokevirtual b : ()F
    //   36: fstore #11
    //   38: aload_2
    //   39: iconst_1
    //   40: aaload
    //   41: invokevirtual b : ()F
    //   44: fstore #8
    //   46: aload_2
    //   47: iconst_2
    //   48: aaload
    //   49: invokevirtual b : ()F
    //   52: fstore_3
    //   53: fload #10
    //   55: fload #11
    //   57: fload #7
    //   59: fload #8
    //   61: fload #13
    //   63: fload_3
    //   64: invokestatic a : (FFFFFF)Lcom/huawei/hms/scankit/p/aa;
    //   67: astore_2
    //   68: aload_2
    //   69: invokevirtual a : ()F
    //   72: fstore #6
    //   74: aload_2
    //   75: invokevirtual b : ()F
    //   78: fstore #4
    //   80: fload #10
    //   82: fload #7
    //   84: invokestatic max : (FF)F
    //   87: fload #13
    //   89: invokestatic max : (FF)F
    //   92: fload #6
    //   94: invokestatic max : (FF)F
    //   97: fstore #5
    //   99: fload #10
    //   101: fload #7
    //   103: invokestatic min : (FF)F
    //   106: fload #13
    //   108: invokestatic min : (FF)F
    //   111: fload #6
    //   113: invokestatic min : (FF)F
    //   116: fstore #7
    //   118: fload #11
    //   120: fload #8
    //   122: invokestatic max : (FF)F
    //   125: fload_3
    //   126: invokestatic max : (FF)F
    //   129: fload #4
    //   131: invokestatic max : (FF)F
    //   134: fstore #6
    //   136: fload #11
    //   138: fload #8
    //   140: invokestatic min : (FF)F
    //   143: fload_3
    //   144: invokestatic min : (FF)F
    //   147: fload #4
    //   149: invokestatic min : (FF)F
    //   152: fstore #8
    //   154: fload #5
    //   156: fload #7
    //   158: fsub
    //   159: fload #6
    //   161: fload #8
    //   163: fsub
    //   164: invokestatic max : (FF)F
    //   167: fstore #9
    //   169: iload_1
    //   170: iload_0
    //   171: invokestatic min : (II)I
    //   174: i2f
    //   175: ldc 0.7
    //   177: fmul
    //   178: f2i
    //   179: istore #19
    //   181: iload_0
    //   182: iload #19
    //   184: isub
    //   185: iconst_2
    //   186: idiv
    //   187: istore_0
    //   188: iload_1
    //   189: iload #19
    //   191: isub
    //   192: iconst_2
    //   193: idiv
    //   194: istore #18
    //   196: iload #19
    //   198: iload_0
    //   199: iadd
    //   200: istore_1
    //   201: iload #19
    //   203: iload #18
    //   205: iadd
    //   206: istore #21
    //   208: new android/graphics/Rect
    //   211: dup
    //   212: iload_0
    //   213: iload #18
    //   215: iload_1
    //   216: iload #21
    //   218: invokespecial <init> : (IIII)V
    //   221: astore_2
    //   222: aload_2
    //   223: getfield right : I
    //   226: aload_2
    //   227: getfield left : I
    //   230: isub
    //   231: istore #19
    //   233: iload #19
    //   235: iconst_4
    //   236: idiv
    //   237: istore #20
    //   239: new android/graphics/Rect
    //   242: dup
    //   243: iload_0
    //   244: iload #20
    //   246: iadd
    //   247: iload #18
    //   249: iload #20
    //   251: iadd
    //   252: iload_1
    //   253: iload #20
    //   255: isub
    //   256: iload #21
    //   258: iload #20
    //   260: isub
    //   261: invokespecial <init> : (IIII)V
    //   264: astore #22
    //   266: fload #8
    //   268: aload_2
    //   269: getfield top : I
    //   272: i2f
    //   273: fsub
    //   274: invokestatic abs : (F)F
    //   277: fstore #14
    //   279: fload #7
    //   281: aload_2
    //   282: getfield left : I
    //   285: i2f
    //   286: fsub
    //   287: invokestatic abs : (F)F
    //   290: fstore #15
    //   292: fload #5
    //   294: aload_2
    //   295: getfield right : I
    //   298: i2f
    //   299: fsub
    //   300: invokestatic abs : (F)F
    //   303: fstore #17
    //   305: fload #6
    //   307: aload_2
    //   308: getfield bottom : I
    //   311: i2f
    //   312: fsub
    //   313: invokestatic abs : (F)F
    //   316: fstore #16
    //   318: aload_2
    //   319: getfield left : I
    //   322: aload_2
    //   323: getfield right : I
    //   326: iadd
    //   327: i2f
    //   328: fconst_2
    //   329: fdiv
    //   330: fstore #12
    //   332: aload_2
    //   333: getfield top : I
    //   336: aload_2
    //   337: getfield bottom : I
    //   340: iadd
    //   341: i2f
    //   342: fconst_2
    //   343: fdiv
    //   344: fstore #4
    //   346: fload #10
    //   348: fload #13
    //   350: fadd
    //   351: fconst_2
    //   352: fdiv
    //   353: fstore #10
    //   355: fload #11
    //   357: fload_3
    //   358: fadd
    //   359: fconst_2
    //   360: fdiv
    //   361: fstore #11
    //   363: fload #15
    //   365: fload #17
    //   367: invokestatic min : (FF)F
    //   370: fload #14
    //   372: invokestatic min : (FF)F
    //   375: fload #16
    //   377: invokestatic min : (FF)F
    //   380: fstore_3
    //   381: ldc2_w 0.01
    //   384: fload #15
    //   386: fload_3
    //   387: fsub
    //   388: invokestatic abs : (F)F
    //   391: f2d
    //   392: dcmpl
    //   393: ifle -> 449
    //   396: fload #12
    //   398: fload #7
    //   400: fsub
    //   401: fstore_3
    //   402: fload_3
    //   403: invokestatic abs : (F)F
    //   406: f2d
    //   407: ldc2_w 0.01
    //   410: dcmpg
    //   411: ifge -> 420
    //   414: fconst_1
    //   415: fstore #4
    //   417: goto -> 626
    //   420: fload #12
    //   422: aload_2
    //   423: getfield left : I
    //   426: i2f
    //   427: fsub
    //   428: invokestatic abs : (F)F
    //   431: fconst_1
    //   432: fmul
    //   433: fstore #4
    //   435: fload_3
    //   436: invokestatic abs : (F)F
    //   439: fstore_3
    //   440: fload #4
    //   442: fload_3
    //   443: fdiv
    //   444: fstore #4
    //   446: goto -> 626
    //   449: ldc2_w 0.01
    //   452: fload #17
    //   454: fload_3
    //   455: fsub
    //   456: invokestatic abs : (F)F
    //   459: f2d
    //   460: dcmpl
    //   461: ifle -> 508
    //   464: fload #12
    //   466: fload #5
    //   468: fsub
    //   469: fstore_3
    //   470: fload_3
    //   471: invokestatic abs : (F)F
    //   474: f2d
    //   475: ldc2_w 0.01
    //   478: dcmpg
    //   479: ifge -> 485
    //   482: goto -> 414
    //   485: fload #12
    //   487: aload_2
    //   488: getfield right : I
    //   491: i2f
    //   492: fsub
    //   493: invokestatic abs : (F)F
    //   496: fconst_1
    //   497: fmul
    //   498: fstore #4
    //   500: fload_3
    //   501: invokestatic abs : (F)F
    //   504: fstore_3
    //   505: goto -> 440
    //   508: ldc2_w 0.01
    //   511: fload #14
    //   513: fload_3
    //   514: fsub
    //   515: invokestatic abs : (F)F
    //   518: f2d
    //   519: dcmpl
    //   520: ifle -> 567
    //   523: fload #4
    //   525: fload #8
    //   527: fsub
    //   528: fstore_3
    //   529: fload_3
    //   530: invokestatic abs : (F)F
    //   533: f2d
    //   534: ldc2_w 0.01
    //   537: dcmpg
    //   538: ifge -> 544
    //   541: goto -> 414
    //   544: fload #4
    //   546: aload_2
    //   547: getfield top : I
    //   550: i2f
    //   551: fsub
    //   552: invokestatic abs : (F)F
    //   555: fconst_1
    //   556: fmul
    //   557: fstore #4
    //   559: fload_3
    //   560: invokestatic abs : (F)F
    //   563: fstore_3
    //   564: goto -> 440
    //   567: ldc2_w 0.01
    //   570: fload #16
    //   572: fload_3
    //   573: fsub
    //   574: invokestatic abs : (F)F
    //   577: f2d
    //   578: dcmpl
    //   579: ifle -> 414
    //   582: fload #4
    //   584: fload #6
    //   586: fsub
    //   587: fstore_3
    //   588: fload_3
    //   589: invokestatic abs : (F)F
    //   592: f2d
    //   593: ldc2_w 0.01
    //   596: dcmpg
    //   597: ifge -> 603
    //   600: goto -> 414
    //   603: fload #4
    //   605: aload_2
    //   606: getfield bottom : I
    //   609: i2f
    //   610: fsub
    //   611: invokestatic abs : (F)F
    //   614: fconst_1
    //   615: fmul
    //   616: fstore #4
    //   618: fload_3
    //   619: invokestatic abs : (F)F
    //   622: fstore_3
    //   623: goto -> 440
    //   626: fload #7
    //   628: aload_2
    //   629: getfield left : I
    //   632: i2f
    //   633: fcmpl
    //   634: iflt -> 988
    //   637: fload #8
    //   639: aload_2
    //   640: getfield top : I
    //   643: i2f
    //   644: fcmpl
    //   645: iflt -> 988
    //   648: fload #5
    //   650: aload_2
    //   651: getfield right : I
    //   654: i2f
    //   655: fcmpg
    //   656: ifgt -> 988
    //   659: fload #6
    //   661: aload_2
    //   662: getfield bottom : I
    //   665: i2f
    //   666: fcmpg
    //   667: ifgt -> 988
    //   670: fload #7
    //   672: aload #22
    //   674: getfield left : I
    //   677: i2f
    //   678: fcmpl
    //   679: iflt -> 745
    //   682: fload #8
    //   684: aload #22
    //   686: getfield top : I
    //   689: i2f
    //   690: fcmpl
    //   691: iflt -> 745
    //   694: fload #5
    //   696: aload #22
    //   698: getfield right : I
    //   701: i2f
    //   702: fcmpg
    //   703: ifgt -> 745
    //   706: fload #6
    //   708: aload #22
    //   710: getfield bottom : I
    //   713: i2f
    //   714: fcmpg
    //   715: ifgt -> 745
    //   718: fload #9
    //   720: iload #19
    //   722: i2f
    //   723: ldc 4.0
    //   725: fdiv
    //   726: fcmpg
    //   727: ifge -> 990
    //   730: fload #4
    //   732: fconst_2
    //   733: fcmpl
    //   734: ifle -> 990
    //   737: ldc 0.8
    //   739: fstore_3
    //   740: fload #4
    //   742: fload_3
    //   743: fmul
    //   744: freturn
    //   745: fload #10
    //   747: aload_2
    //   748: getfield left : I
    //   751: i2f
    //   752: fcmpl
    //   753: ifle -> 771
    //   756: fload #10
    //   758: aload #22
    //   760: getfield left : I
    //   763: bipush #25
    //   765: iadd
    //   766: i2f
    //   767: fcmpg
    //   768: iflt -> 849
    //   771: fload #10
    //   773: aload #22
    //   775: getfield right : I
    //   778: bipush #25
    //   780: isub
    //   781: i2f
    //   782: fcmpl
    //   783: ifle -> 797
    //   786: fload #10
    //   788: aload_2
    //   789: getfield right : I
    //   792: i2f
    //   793: fcmpg
    //   794: iflt -> 849
    //   797: fload #11
    //   799: aload_2
    //   800: getfield top : I
    //   803: i2f
    //   804: fcmpl
    //   805: ifle -> 823
    //   808: fload #11
    //   810: aload #22
    //   812: getfield top : I
    //   815: bipush #25
    //   817: iadd
    //   818: i2f
    //   819: fcmpg
    //   820: iflt -> 849
    //   823: fload #11
    //   825: aload #22
    //   827: getfield bottom : I
    //   830: bipush #25
    //   832: isub
    //   833: i2f
    //   834: fcmpl
    //   835: ifle -> 863
    //   838: fload #11
    //   840: aload_2
    //   841: getfield bottom : I
    //   844: i2f
    //   845: fcmpg
    //   846: ifge -> 863
    //   849: fload #4
    //   851: ldc 1.33
    //   853: fcmpl
    //   854: ifle -> 990
    //   857: ldc 0.97
    //   859: fstore_3
    //   860: goto -> 740
    //   863: fload #10
    //   865: aload #22
    //   867: getfield left : I
    //   870: i2f
    //   871: fcmpl
    //   872: ifle -> 990
    //   875: fload #10
    //   877: aload #22
    //   879: getfield right : I
    //   882: i2f
    //   883: fcmpg
    //   884: ifge -> 990
    //   887: fload #11
    //   889: aload #22
    //   891: getfield top : I
    //   894: i2f
    //   895: fcmpl
    //   896: ifle -> 990
    //   899: fload #10
    //   901: aload #22
    //   903: getfield bottom : I
    //   906: i2f
    //   907: fcmpg
    //   908: ifge -> 990
    //   911: fload #7
    //   913: aload #22
    //   915: getfield left : I
    //   918: i2f
    //   919: fcmpg
    //   920: ifge -> 961
    //   923: fload #5
    //   925: aload #22
    //   927: getfield right : I
    //   930: i2f
    //   931: fcmpl
    //   932: ifle -> 961
    //   935: fload #8
    //   937: aload #22
    //   939: getfield top : I
    //   942: i2f
    //   943: fcmpg
    //   944: ifge -> 961
    //   947: fload #6
    //   949: aload #22
    //   951: getfield bottom : I
    //   954: i2f
    //   955: fcmpl
    //   956: ifle -> 961
    //   959: fconst_1
    //   960: freturn
    //   961: fload #4
    //   963: fconst_2
    //   964: fcmpl
    //   965: ifle -> 990
    //   968: fload #9
    //   970: iload #19
    //   972: iconst_2
    //   973: imul
    //   974: i2f
    //   975: ldc 5.0
    //   977: fdiv
    //   978: fcmpg
    //   979: ifge -> 990
    //   982: ldc 0.95
    //   984: fstore_3
    //   985: goto -> 740
    //   988: fconst_1
    //   989: freturn
    //   990: fconst_1
    //   991: freturn
  }
  
  private static aa a(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6) {
    return new aa(paramFloat1 + paramFloat5 - paramFloat3, paramFloat2 + paramFloat6 - paramFloat4);
  }
  
  public static float b(int paramInt1, int paramInt2, aa[] paramArrayOfaa) {
    // Byte code:
    //   0: aload_2
    //   1: arraylength
    //   2: iconst_3
    //   3: if_icmplt -> 593
    //   6: aload_2
    //   7: iconst_0
    //   8: aaload
    //   9: invokevirtual a : ()F
    //   12: fstore #4
    //   14: aload_2
    //   15: iconst_1
    //   16: aaload
    //   17: invokevirtual a : ()F
    //   20: fstore #9
    //   22: aload_2
    //   23: iconst_2
    //   24: aaload
    //   25: invokevirtual a : ()F
    //   28: fstore #6
    //   30: aload_2
    //   31: iconst_0
    //   32: aaload
    //   33: invokevirtual b : ()F
    //   36: fstore #7
    //   38: aload_2
    //   39: iconst_1
    //   40: aaload
    //   41: invokevirtual b : ()F
    //   44: fstore #8
    //   46: aload_2
    //   47: iconst_2
    //   48: aaload
    //   49: invokevirtual b : ()F
    //   52: fstore #5
    //   54: fload #4
    //   56: fload #9
    //   58: invokestatic max : (FF)F
    //   61: fload #6
    //   63: invokestatic max : (FF)F
    //   66: fstore_3
    //   67: fload #4
    //   69: fload #9
    //   71: invokestatic min : (FF)F
    //   74: fload #6
    //   76: invokestatic min : (FF)F
    //   79: fstore #4
    //   81: fload #7
    //   83: fload #8
    //   85: invokestatic max : (FF)F
    //   88: fload #5
    //   90: invokestatic max : (FF)F
    //   93: fstore #6
    //   95: fload #7
    //   97: fload #8
    //   99: invokestatic min : (FF)F
    //   102: fload #5
    //   104: invokestatic min : (FF)F
    //   107: fstore #14
    //   109: fload_3
    //   110: fload #4
    //   112: fsub
    //   113: fload #6
    //   115: fload #14
    //   117: fsub
    //   118: invokestatic max : (FF)F
    //   121: fstore #5
    //   123: iload_1
    //   124: iload_0
    //   125: invokestatic min : (II)I
    //   128: i2f
    //   129: ldc 0.7
    //   131: fmul
    //   132: f2i
    //   133: istore #15
    //   135: iload_0
    //   136: iload #15
    //   138: isub
    //   139: iconst_2
    //   140: idiv
    //   141: istore_0
    //   142: iload_1
    //   143: iload #15
    //   145: isub
    //   146: iconst_2
    //   147: idiv
    //   148: istore_1
    //   149: new android/graphics/Rect
    //   152: dup
    //   153: iload_0
    //   154: iload_1
    //   155: iload #15
    //   157: iload_0
    //   158: iadd
    //   159: iload #15
    //   161: iload_1
    //   162: iadd
    //   163: invokespecial <init> : (IIII)V
    //   166: astore_2
    //   167: fload #4
    //   169: aload_2
    //   170: getfield left : I
    //   173: i2f
    //   174: fcmpl
    //   175: iflt -> 593
    //   178: fload #14
    //   180: aload_2
    //   181: getfield top : I
    //   184: i2f
    //   185: fcmpl
    //   186: iflt -> 593
    //   189: fload_3
    //   190: aload_2
    //   191: getfield right : I
    //   194: i2f
    //   195: fcmpg
    //   196: ifgt -> 593
    //   199: fload #6
    //   201: aload_2
    //   202: getfield bottom : I
    //   205: i2f
    //   206: fcmpg
    //   207: ifgt -> 593
    //   210: aload_2
    //   211: getfield right : I
    //   214: istore_0
    //   215: aload_2
    //   216: getfield left : I
    //   219: istore_1
    //   220: fload #14
    //   222: aload_2
    //   223: getfield top : I
    //   226: i2f
    //   227: fsub
    //   228: invokestatic abs : (F)F
    //   231: fstore #11
    //   233: fload #4
    //   235: aload_2
    //   236: getfield left : I
    //   239: i2f
    //   240: fsub
    //   241: invokestatic abs : (F)F
    //   244: fstore #9
    //   246: fload_3
    //   247: aload_2
    //   248: getfield right : I
    //   251: i2f
    //   252: fsub
    //   253: invokestatic abs : (F)F
    //   256: fstore #12
    //   258: fload #6
    //   260: aload_2
    //   261: getfield bottom : I
    //   264: i2f
    //   265: fsub
    //   266: invokestatic abs : (F)F
    //   269: fstore #10
    //   271: aload_2
    //   272: getfield left : I
    //   275: aload_2
    //   276: getfield right : I
    //   279: iadd
    //   280: i2f
    //   281: fconst_2
    //   282: fdiv
    //   283: fstore #8
    //   285: aload_2
    //   286: getfield top : I
    //   289: aload_2
    //   290: getfield bottom : I
    //   293: iadd
    //   294: i2f
    //   295: fconst_2
    //   296: fdiv
    //   297: fstore #7
    //   299: fload #9
    //   301: fload #12
    //   303: invokestatic min : (FF)F
    //   306: fload #11
    //   308: invokestatic min : (FF)F
    //   311: fload #10
    //   313: invokestatic min : (FF)F
    //   316: fstore #13
    //   318: ldc2_w 0.01
    //   321: fload #9
    //   323: fload #13
    //   325: fsub
    //   326: invokestatic abs : (F)F
    //   329: f2d
    //   330: dcmpl
    //   331: ifle -> 386
    //   334: fload #8
    //   336: fload #4
    //   338: fsub
    //   339: fstore_3
    //   340: fload_3
    //   341: invokestatic abs : (F)F
    //   344: f2d
    //   345: ldc2_w 0.01
    //   348: dcmpg
    //   349: ifge -> 357
    //   352: fconst_1
    //   353: fstore_3
    //   354: goto -> 568
    //   357: fload #8
    //   359: aload_2
    //   360: getfield left : I
    //   363: i2f
    //   364: fsub
    //   365: invokestatic abs : (F)F
    //   368: ldc 1.2
    //   370: fmul
    //   371: fstore #4
    //   373: fload_3
    //   374: invokestatic abs : (F)F
    //   377: fstore_3
    //   378: fload #4
    //   380: fload_3
    //   381: fdiv
    //   382: fstore_3
    //   383: goto -> 568
    //   386: ldc2_w 0.01
    //   389: fload #12
    //   391: fload #13
    //   393: fsub
    //   394: invokestatic abs : (F)F
    //   397: f2d
    //   398: dcmpl
    //   399: ifle -> 446
    //   402: fload #8
    //   404: fload_3
    //   405: fsub
    //   406: fstore_3
    //   407: fload_3
    //   408: invokestatic abs : (F)F
    //   411: f2d
    //   412: ldc2_w 0.01
    //   415: dcmpg
    //   416: ifge -> 422
    //   419: goto -> 352
    //   422: fload #8
    //   424: aload_2
    //   425: getfield right : I
    //   428: i2f
    //   429: fsub
    //   430: invokestatic abs : (F)F
    //   433: ldc 1.2
    //   435: fmul
    //   436: fstore #4
    //   438: fload_3
    //   439: invokestatic abs : (F)F
    //   442: fstore_3
    //   443: goto -> 378
    //   446: ldc2_w 0.01
    //   449: fload #11
    //   451: fload #13
    //   453: fsub
    //   454: invokestatic abs : (F)F
    //   457: f2d
    //   458: dcmpl
    //   459: ifle -> 507
    //   462: fload #7
    //   464: fload #14
    //   466: fsub
    //   467: fstore_3
    //   468: fload_3
    //   469: invokestatic abs : (F)F
    //   472: f2d
    //   473: ldc2_w 0.01
    //   476: dcmpg
    //   477: ifge -> 483
    //   480: goto -> 352
    //   483: fload #7
    //   485: aload_2
    //   486: getfield top : I
    //   489: i2f
    //   490: fsub
    //   491: invokestatic abs : (F)F
    //   494: ldc 1.2
    //   496: fmul
    //   497: fstore #4
    //   499: fload_3
    //   500: invokestatic abs : (F)F
    //   503: fstore_3
    //   504: goto -> 378
    //   507: ldc2_w 0.01
    //   510: fload #10
    //   512: fload #13
    //   514: fsub
    //   515: invokestatic abs : (F)F
    //   518: f2d
    //   519: dcmpl
    //   520: ifle -> 352
    //   523: fload #7
    //   525: fload #6
    //   527: fsub
    //   528: fstore_3
    //   529: fload_3
    //   530: invokestatic abs : (F)F
    //   533: f2d
    //   534: ldc2_w 0.01
    //   537: dcmpg
    //   538: ifge -> 544
    //   541: goto -> 352
    //   544: fload #7
    //   546: aload_2
    //   547: getfield bottom : I
    //   550: i2f
    //   551: fsub
    //   552: invokestatic abs : (F)F
    //   555: ldc 1.2
    //   557: fmul
    //   558: fstore #4
    //   560: fload_3
    //   561: invokestatic abs : (F)F
    //   564: fstore_3
    //   565: goto -> 378
    //   568: fload_3
    //   569: fconst_2
    //   570: invokestatic min : (FF)F
    //   573: fstore_3
    //   574: fload #5
    //   576: iload_0
    //   577: iload_1
    //   578: isub
    //   579: iconst_1
    //   580: imul
    //   581: i2f
    //   582: fconst_2
    //   583: fdiv
    //   584: fcmpg
    //   585: ifgt -> 593
    //   588: fload_3
    //   589: ldc 0.9
    //   591: fmul
    //   592: freturn
    //   593: fconst_1
    //   594: freturn
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scanki\\u.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */