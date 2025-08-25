package com.huawei.hms.scankit.p;

public final class eg {
  private static final int[] a = new int[] { 
      4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 
      10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 
      10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 
      12, 12, 12 };
  
  private static int a(int paramInt, boolean paramBoolean) {
    byte b;
    if (paramBoolean) {
      b = 88;
    } else {
      b = 112;
    } 
    return (b + paramInt * 16) * paramInt;
  }
  
  static ai a(ai paramai, int paramInt) {
    // Byte code:
    //   0: new com/huawei/hms/scankit/p/ai
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: astore #9
    //   9: aload_0
    //   10: invokevirtual a : ()I
    //   13: istore #7
    //   15: iconst_1
    //   16: iload_1
    //   17: ishl
    //   18: iconst_2
    //   19: isub
    //   20: istore #6
    //   22: iconst_0
    //   23: istore_2
    //   24: iload_2
    //   25: iload #7
    //   27: if_icmpge -> 145
    //   30: iconst_0
    //   31: istore #4
    //   33: iconst_0
    //   34: istore_3
    //   35: iload #4
    //   37: iload_1
    //   38: if_icmpge -> 87
    //   41: iload_2
    //   42: iload #4
    //   44: iadd
    //   45: istore #8
    //   47: iload #8
    //   49: iload #7
    //   51: if_icmpge -> 66
    //   54: iload_3
    //   55: istore #5
    //   57: aload_0
    //   58: iload #8
    //   60: invokevirtual a : (I)Z
    //   63: ifeq -> 78
    //   66: iload_3
    //   67: iconst_1
    //   68: iload_1
    //   69: iconst_1
    //   70: isub
    //   71: iload #4
    //   73: isub
    //   74: ishl
    //   75: ior
    //   76: istore #5
    //   78: iinc #4, 1
    //   81: iload #5
    //   83: istore_3
    //   84: goto -> 35
    //   87: iload_3
    //   88: iload #6
    //   90: iand
    //   91: istore #4
    //   93: iload #4
    //   95: iload #6
    //   97: if_icmpne -> 114
    //   100: aload #9
    //   102: iload #4
    //   104: iload_1
    //   105: invokevirtual b : (II)V
    //   108: iinc #2, -1
    //   111: goto -> 138
    //   114: iload #4
    //   116: ifne -> 131
    //   119: aload #9
    //   121: iload_3
    //   122: iconst_1
    //   123: ior
    //   124: iload_1
    //   125: invokevirtual b : (II)V
    //   128: goto -> 108
    //   131: aload #9
    //   133: iload_3
    //   134: iload_1
    //   135: invokevirtual b : (II)V
    //   138: iload_2
    //   139: iload_1
    //   140: iadd
    //   141: istore_2
    //   142: goto -> 24
    //   145: aload #9
    //   147: areturn
  }
  
  private static ai a(ai paramai, int paramInt1, int paramInt2) {
    int i = paramai.a() / paramInt2;
    y y = new y(a(paramInt2));
    int j = paramInt1 / paramInt2;
    int[] arrayOfInt = b(paramai, paramInt2, j);
    y.a(arrayOfInt, j - i);
    ai ai1 = new ai();
    i = 0;
    ai1.b(0, paramInt1 % paramInt2);
    j = arrayOfInt.length;
    for (paramInt1 = i; paramInt1 < j; paramInt1++)
      ai1.b(arrayOfInt[paramInt1], paramInt2); 
    return ai1;
  }
  
  static ai a(boolean paramBoolean, int paramInt1, int paramInt2) {
    ai ai = new ai();
    if (paramBoolean) {
      ai.b(paramInt1 - 1, 2);
      ai.b(paramInt2 - 1, 6);
      ai = a(ai, 28, 4);
    } else {
      ai.b(paramInt1 - 1, 5);
      ai.b(paramInt2 - 1, 11);
      ai = a(ai, 40, 4);
    } 
    return ai;
  }
  
  public static ee a(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: new com/huawei/hms/scankit/p/eh
    //   3: dup
    //   4: aload_0
    //   5: invokespecial <init> : ([B)V
    //   8: invokevirtual a : ()Lcom/huawei/hms/scankit/p/ai;
    //   11: astore #15
    //   13: aload #15
    //   15: invokevirtual a : ()I
    //   18: iload_1
    //   19: imul
    //   20: bipush #100
    //   22: idiv
    //   23: bipush #11
    //   25: iadd
    //   26: istore #7
    //   28: aload #15
    //   30: invokevirtual a : ()I
    //   33: istore #6
    //   35: bipush #32
    //   37: istore_1
    //   38: iload_2
    //   39: ifeq -> 234
    //   42: iload_2
    //   43: ifge -> 52
    //   46: iconst_1
    //   47: istore #12
    //   49: goto -> 55
    //   52: iconst_0
    //   53: istore #12
    //   55: iload_2
    //   56: invokestatic abs : (I)I
    //   59: istore #4
    //   61: iload #12
    //   63: ifeq -> 68
    //   66: iconst_4
    //   67: istore_1
    //   68: iload #4
    //   70: iload_1
    //   71: if_icmpgt -> 202
    //   74: iload #4
    //   76: iload #12
    //   78: invokestatic a : (IZ)I
    //   81: istore #5
    //   83: getstatic com/huawei/hms/scankit/p/eg.a : [I
    //   86: iload #4
    //   88: iaload
    //   89: istore #6
    //   91: aload #15
    //   93: iload #6
    //   95: invokestatic a : (Lcom/huawei/hms/scankit/p/ai;I)Lcom/huawei/hms/scankit/p/ai;
    //   98: astore #14
    //   100: aload #14
    //   102: invokevirtual a : ()I
    //   105: iload #7
    //   107: iadd
    //   108: iload #5
    //   110: iload #5
    //   112: iload #6
    //   114: irem
    //   115: isub
    //   116: if_icmpgt -> 187
    //   119: aload #14
    //   121: astore_0
    //   122: iload #12
    //   124: istore #13
    //   126: iload #5
    //   128: istore_3
    //   129: iload #4
    //   131: istore_1
    //   132: iload #6
    //   134: istore_2
    //   135: iload #12
    //   137: ifeq -> 392
    //   140: aload #14
    //   142: invokevirtual a : ()I
    //   145: iload #6
    //   147: bipush #64
    //   149: imul
    //   150: if_icmpgt -> 172
    //   153: aload #14
    //   155: astore_0
    //   156: iload #12
    //   158: istore #13
    //   160: iload #5
    //   162: istore_3
    //   163: iload #4
    //   165: istore_1
    //   166: iload #6
    //   168: istore_2
    //   169: goto -> 392
    //   172: new java/lang/IllegalArgumentException
    //   175: astore_0
    //   176: aload_0
    //   177: ldc 'Data to large for user specified layer'
    //   179: invokespecial <init> : (Ljava/lang/String;)V
    //   182: aload_0
    //   183: athrow
    //   184: astore_0
    //   185: aload_0
    //   186: athrow
    //   187: new java/lang/IllegalArgumentException
    //   190: astore_0
    //   191: aload_0
    //   192: ldc 'Data to large for user specified layer'
    //   194: invokespecial <init> : (Ljava/lang/String;)V
    //   197: aload_0
    //   198: athrow
    //   199: astore_0
    //   200: aload_0
    //   201: athrow
    //   202: new java/lang/IllegalArgumentException
    //   205: astore_0
    //   206: aload_0
    //   207: getstatic java/util/Locale.ENGLISH : Ljava/util/Locale;
    //   210: ldc 'Illegal value %s for layers'
    //   212: iconst_1
    //   213: anewarray java/lang/Object
    //   216: dup
    //   217: iconst_0
    //   218: iload_2
    //   219: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   222: aastore
    //   223: invokestatic format : (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    //   226: invokespecial <init> : (Ljava/lang/String;)V
    //   229: aload_0
    //   230: athrow
    //   231: astore_0
    //   232: aload_0
    //   233: athrow
    //   234: aconst_null
    //   235: astore_0
    //   236: iconst_0
    //   237: istore_2
    //   238: iconst_0
    //   239: istore #4
    //   241: iload_2
    //   242: bipush #32
    //   244: if_icmpgt -> 1048
    //   247: iload_2
    //   248: iconst_3
    //   249: if_icmpgt -> 258
    //   252: iconst_1
    //   253: istore #12
    //   255: goto -> 261
    //   258: iconst_0
    //   259: istore #12
    //   261: iload #12
    //   263: ifeq -> 273
    //   266: iload_2
    //   267: iconst_1
    //   268: iadd
    //   269: istore_3
    //   270: goto -> 275
    //   273: iload_2
    //   274: istore_3
    //   275: iload_3
    //   276: iload #12
    //   278: invokestatic a : (IZ)I
    //   281: istore #5
    //   283: iload #6
    //   285: iload #7
    //   287: iadd
    //   288: iload #5
    //   290: if_icmple -> 299
    //   293: aload_0
    //   294: astore #14
    //   296: goto -> 1039
    //   299: aload_0
    //   300: ifnull -> 316
    //   303: iload #4
    //   305: istore_1
    //   306: iload #4
    //   308: getstatic com/huawei/hms/scankit/p/eg.a : [I
    //   311: iload_3
    //   312: iaload
    //   313: if_icmpeq -> 329
    //   316: getstatic com/huawei/hms/scankit/p/eg.a : [I
    //   319: iload_3
    //   320: iaload
    //   321: istore_1
    //   322: aload #15
    //   324: iload_1
    //   325: invokestatic a : (Lcom/huawei/hms/scankit/p/ai;I)Lcom/huawei/hms/scankit/p/ai;
    //   328: astore_0
    //   329: iload #12
    //   331: ifeq -> 354
    //   334: aload_0
    //   335: invokevirtual a : ()I
    //   338: iload_1
    //   339: bipush #64
    //   341: imul
    //   342: if_icmple -> 354
    //   345: aload_0
    //   346: astore #14
    //   348: iload_1
    //   349: istore #4
    //   351: goto -> 1039
    //   354: aload_0
    //   355: astore #14
    //   357: iload_1
    //   358: istore #4
    //   360: aload_0
    //   361: invokevirtual a : ()I
    //   364: iload #7
    //   366: iadd
    //   367: iload #5
    //   369: iload #5
    //   371: iload_1
    //   372: irem
    //   373: isub
    //   374: if_icmpgt -> 1039
    //   377: iload_3
    //   378: istore #4
    //   380: iload #5
    //   382: istore_3
    //   383: iload_1
    //   384: istore_2
    //   385: iload #4
    //   387: istore_1
    //   388: iload #12
    //   390: istore #13
    //   392: aload_0
    //   393: iload_3
    //   394: iload_2
    //   395: invokestatic a : (Lcom/huawei/hms/scankit/p/ai;II)Lcom/huawei/hms/scankit/p/ai;
    //   398: astore #14
    //   400: aload_0
    //   401: ifnull -> 414
    //   404: aload_0
    //   405: invokevirtual a : ()I
    //   408: iload_2
    //   409: idiv
    //   410: istore_2
    //   411: goto -> 416
    //   414: iconst_0
    //   415: istore_2
    //   416: iload #13
    //   418: iload_1
    //   419: iload_2
    //   420: invokestatic a : (ZII)Lcom/huawei/hms/scankit/p/ai;
    //   423: astore #16
    //   425: iload #13
    //   427: ifeq -> 436
    //   430: bipush #11
    //   432: istore_3
    //   433: goto -> 439
    //   436: bipush #14
    //   438: istore_3
    //   439: iload_3
    //   440: iload_1
    //   441: iconst_4
    //   442: imul
    //   443: iadd
    //   444: istore #8
    //   446: iload #8
    //   448: newarray int
    //   450: astore #15
    //   452: iload #13
    //   454: ifeq -> 482
    //   457: iconst_0
    //   458: istore_3
    //   459: iload_3
    //   460: iload #8
    //   462: if_icmpge -> 476
    //   465: aload #15
    //   467: iload_3
    //   468: iload_3
    //   469: iastore
    //   470: iinc #3, 1
    //   473: goto -> 459
    //   476: iload #8
    //   478: istore_3
    //   479: goto -> 568
    //   482: iload #8
    //   484: iconst_2
    //   485: idiv
    //   486: istore #6
    //   488: iload #8
    //   490: iconst_1
    //   491: iadd
    //   492: iload #6
    //   494: iconst_1
    //   495: isub
    //   496: bipush #15
    //   498: idiv
    //   499: iconst_2
    //   500: imul
    //   501: iadd
    //   502: istore #5
    //   504: iload #5
    //   506: iconst_2
    //   507: idiv
    //   508: istore #7
    //   510: iconst_0
    //   511: istore #4
    //   513: iload #5
    //   515: istore_3
    //   516: iload #4
    //   518: iload #6
    //   520: if_icmpge -> 568
    //   523: iload #4
    //   525: bipush #15
    //   527: idiv
    //   528: iload #4
    //   530: iadd
    //   531: istore_3
    //   532: aload #15
    //   534: iload #6
    //   536: iload #4
    //   538: isub
    //   539: iconst_1
    //   540: isub
    //   541: iload #7
    //   543: iload_3
    //   544: isub
    //   545: iconst_1
    //   546: isub
    //   547: iastore
    //   548: aload #15
    //   550: iload #6
    //   552: iload #4
    //   554: iadd
    //   555: iload_3
    //   556: iload #7
    //   558: iadd
    //   559: iconst_1
    //   560: iadd
    //   561: iastore
    //   562: iinc #4, 1
    //   565: goto -> 513
    //   568: new com/huawei/hms/scankit/p/aj
    //   571: dup
    //   572: iload_3
    //   573: invokespecial <init> : (I)V
    //   576: astore_0
    //   577: iconst_0
    //   578: istore #5
    //   580: iconst_0
    //   581: istore #4
    //   583: iload #5
    //   585: iload_1
    //   586: if_icmpge -> 868
    //   589: iload #13
    //   591: ifeq -> 601
    //   594: bipush #9
    //   596: istore #6
    //   598: goto -> 605
    //   601: bipush #12
    //   603: istore #6
    //   605: iload_1
    //   606: iload #5
    //   608: isub
    //   609: iconst_4
    //   610: imul
    //   611: iload #6
    //   613: iadd
    //   614: istore #9
    //   616: iconst_0
    //   617: istore #6
    //   619: iconst_0
    //   620: istore #7
    //   622: iload #6
    //   624: iload #9
    //   626: if_icmpge -> 852
    //   629: iload #6
    //   631: iconst_2
    //   632: imul
    //   633: istore #10
    //   635: iload #7
    //   637: iconst_2
    //   638: if_icmpge -> 846
    //   641: aload #14
    //   643: iload #4
    //   645: iload #10
    //   647: iadd
    //   648: iload #7
    //   650: iadd
    //   651: invokevirtual a : (I)Z
    //   654: ifeq -> 683
    //   657: iload #5
    //   659: iconst_2
    //   660: imul
    //   661: istore #11
    //   663: aload_0
    //   664: aload #15
    //   666: iload #11
    //   668: iload #7
    //   670: iadd
    //   671: iaload
    //   672: aload #15
    //   674: iload #11
    //   676: iload #6
    //   678: iadd
    //   679: iaload
    //   680: invokevirtual b : (II)V
    //   683: aload #14
    //   685: iload #9
    //   687: iconst_2
    //   688: imul
    //   689: iload #4
    //   691: iadd
    //   692: iload #10
    //   694: iadd
    //   695: iload #7
    //   697: iadd
    //   698: invokevirtual a : (I)Z
    //   701: ifeq -> 735
    //   704: iload #5
    //   706: iconst_2
    //   707: imul
    //   708: istore #11
    //   710: aload_0
    //   711: aload #15
    //   713: iload #11
    //   715: iload #6
    //   717: iadd
    //   718: iaload
    //   719: aload #15
    //   721: iload #8
    //   723: iconst_1
    //   724: isub
    //   725: iload #11
    //   727: isub
    //   728: iload #7
    //   730: isub
    //   731: iaload
    //   732: invokevirtual b : (II)V
    //   735: aload #14
    //   737: iload #9
    //   739: iconst_4
    //   740: imul
    //   741: iload #4
    //   743: iadd
    //   744: iload #10
    //   746: iadd
    //   747: iload #7
    //   749: iadd
    //   750: invokevirtual a : (I)Z
    //   753: ifeq -> 787
    //   756: iload #8
    //   758: iconst_1
    //   759: isub
    //   760: iload #5
    //   762: iconst_2
    //   763: imul
    //   764: isub
    //   765: istore #11
    //   767: aload_0
    //   768: aload #15
    //   770: iload #11
    //   772: iload #7
    //   774: isub
    //   775: iaload
    //   776: aload #15
    //   778: iload #11
    //   780: iload #6
    //   782: isub
    //   783: iaload
    //   784: invokevirtual b : (II)V
    //   787: aload #14
    //   789: iload #9
    //   791: bipush #6
    //   793: imul
    //   794: iload #4
    //   796: iadd
    //   797: iload #10
    //   799: iadd
    //   800: iload #7
    //   802: iadd
    //   803: invokevirtual a : (I)Z
    //   806: ifeq -> 840
    //   809: iload #5
    //   811: iconst_2
    //   812: imul
    //   813: istore #11
    //   815: aload_0
    //   816: aload #15
    //   818: iload #8
    //   820: iconst_1
    //   821: isub
    //   822: iload #11
    //   824: isub
    //   825: iload #6
    //   827: isub
    //   828: iaload
    //   829: aload #15
    //   831: iload #11
    //   833: iload #7
    //   835: iadd
    //   836: iaload
    //   837: invokevirtual b : (II)V
    //   840: iinc #7, 1
    //   843: goto -> 635
    //   846: iinc #6, 1
    //   849: goto -> 619
    //   852: iload #4
    //   854: iload #9
    //   856: bipush #8
    //   858: imul
    //   859: iadd
    //   860: istore #4
    //   862: iinc #5, 1
    //   865: goto -> 583
    //   868: aload_0
    //   869: iload #13
    //   871: iload_3
    //   872: aload #16
    //   874: invokestatic a : (Lcom/huawei/hms/scankit/p/aj;ZILcom/huawei/hms/scankit/p/ai;)V
    //   877: iload #13
    //   879: ifeq -> 893
    //   882: aload_0
    //   883: iload_3
    //   884: iconst_2
    //   885: idiv
    //   886: iconst_5
    //   887: invokestatic a : (Lcom/huawei/hms/scankit/p/aj;II)V
    //   890: goto -> 996
    //   893: iload_3
    //   894: iconst_2
    //   895: idiv
    //   896: istore #7
    //   898: aload_0
    //   899: iload #7
    //   901: bipush #7
    //   903: invokestatic a : (Lcom/huawei/hms/scankit/p/aj;II)V
    //   906: iconst_0
    //   907: istore #5
    //   909: iconst_0
    //   910: istore #4
    //   912: iload #5
    //   914: iload #8
    //   916: iconst_2
    //   917: idiv
    //   918: iconst_1
    //   919: isub
    //   920: if_icmpge -> 996
    //   923: iload #7
    //   925: iconst_1
    //   926: iand
    //   927: istore #6
    //   929: iload #6
    //   931: iload_3
    //   932: if_icmpge -> 987
    //   935: iload #7
    //   937: iload #4
    //   939: isub
    //   940: istore #10
    //   942: aload_0
    //   943: iload #10
    //   945: iload #6
    //   947: invokevirtual b : (II)V
    //   950: iload #7
    //   952: iload #4
    //   954: iadd
    //   955: istore #9
    //   957: aload_0
    //   958: iload #9
    //   960: iload #6
    //   962: invokevirtual b : (II)V
    //   965: aload_0
    //   966: iload #6
    //   968: iload #10
    //   970: invokevirtual b : (II)V
    //   973: aload_0
    //   974: iload #6
    //   976: iload #9
    //   978: invokevirtual b : (II)V
    //   981: iinc #6, 2
    //   984: goto -> 929
    //   987: iinc #5, 15
    //   990: iinc #4, 16
    //   993: goto -> 912
    //   996: new com/huawei/hms/scankit/p/ee
    //   999: dup
    //   1000: invokespecial <init> : ()V
    //   1003: astore #14
    //   1005: aload #14
    //   1007: iload #13
    //   1009: invokevirtual a : (Z)V
    //   1012: aload #14
    //   1014: iload_3
    //   1015: invokevirtual a : (I)V
    //   1018: aload #14
    //   1020: iload_1
    //   1021: invokevirtual b : (I)V
    //   1024: aload #14
    //   1026: iload_2
    //   1027: invokevirtual c : (I)V
    //   1030: aload #14
    //   1032: aload_0
    //   1033: invokevirtual a : (Lcom/huawei/hms/scankit/p/aj;)V
    //   1036: aload #14
    //   1038: areturn
    //   1039: iinc #2, 1
    //   1042: aload #14
    //   1044: astore_0
    //   1045: goto -> 241
    //   1048: new java/lang/IllegalArgumentException
    //   1051: astore_0
    //   1052: aload_0
    //   1053: ldc 'Data too large for an Aztec code'
    //   1055: invokespecial <init> : (Ljava/lang/String;)V
    //   1058: aload_0
    //   1059: athrow
    //   1060: astore_0
    //   1061: aload_0
    //   1062: athrow
    // Exception table:
    //   from	to	target	type
    //   172	184	184	java/lang/Exception
    //   187	199	199	java/lang/Exception
    //   202	231	231	java/lang/Exception
    //   1048	1060	1060	java/lang/Exception
  }
  
  private static l a(int paramInt) {
    if (paramInt != 4) {
      if (paramInt != 6) {
        if (paramInt != 8) {
          if (paramInt != 10) {
            if (paramInt == 12)
              return l.a; 
            try {
              IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
              StringBuilder stringBuilder = new StringBuilder();
              this();
              stringBuilder.append("Unsupported word size ");
              stringBuilder.append(paramInt);
              this(stringBuilder.toString());
              throw illegalArgumentException;
            } catch (Exception exception) {
              throw exception;
            } 
          } 
          return l.b;
        } 
        return l.g;
      } 
      return l.c;
    } 
    return l.d;
  }
  
  private static void a(aj paramaj, int paramInt1, int paramInt2) {
    int i = 0;
    while (i < paramInt2) {
      int m = paramInt1 - i;
      int k = m;
      while (true) {
        int n = paramInt1 + i;
        if (k <= n) {
          paramaj.b(k, m);
          paramaj.b(k, n);
          paramaj.b(m, k);
          paramaj.b(n, k);
          k++;
          continue;
        } 
        i += 2;
      } 
    } 
    int j = paramInt1 - paramInt2;
    paramaj.b(j, j);
    i = j + 1;
    paramaj.b(i, j);
    paramaj.b(j, i);
    paramInt1 += paramInt2;
    paramaj.b(paramInt1, j);
    paramaj.b(paramInt1, i);
    paramaj.b(paramInt1, paramInt1 - 1);
  }
  
  private static void a(aj paramaj, boolean paramBoolean, int paramInt, ai paramai) {
    int j = paramInt / 2;
    paramInt = 0;
    int i = 0;
    if (paramBoolean) {
      for (paramInt = i; paramInt < 7; paramInt++) {
        i = j - 3 + paramInt;
        if (paramai.a(paramInt))
          paramaj.b(i, j - 5); 
        if (paramai.a(paramInt + 7))
          paramaj.b(j + 5, i); 
        if (paramai.a(20 - paramInt))
          paramaj.b(i, j + 5); 
        if (paramai.a(27 - paramInt))
          paramaj.b(j - 5, i); 
      } 
    } else {
      while (paramInt < 10) {
        i = j - 5 + paramInt + paramInt / 5;
        if (paramai.a(paramInt))
          paramaj.b(i, j - 7); 
        if (paramai.a(paramInt + 10))
          paramaj.b(j + 7, i); 
        if (paramai.a(29 - paramInt))
          paramaj.b(i, j + 7); 
        if (paramai.a(39 - paramInt))
          paramaj.b(j - 7, i); 
        paramInt++;
      } 
    } 
  }
  
  private static int[] b(ai paramai, int paramInt1, int paramInt2) {
    int[] arrayOfInt = new int[paramInt2];
    int i = paramai.a() / paramInt1;
    for (paramInt2 = 0; paramInt2 < i; paramInt2++) {
      byte b = 0;
      int j = 0;
      while (b < paramInt1) {
        byte b1;
        if (paramai.a(paramInt2 * paramInt1 + b)) {
          b1 = 1 << paramInt1 - b - 1;
        } else {
          b1 = 0;
        } 
        j |= b1;
        b++;
      } 
      arrayOfInt[paramInt2] = j;
    } 
    return arrayOfInt;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\eg.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */