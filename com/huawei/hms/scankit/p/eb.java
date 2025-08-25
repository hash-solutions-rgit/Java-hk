package com.huawei.hms.scankit.p;

import android.graphics.Bitmap;
import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import java.util.Map;

public final class eb implements ec {
  public Bitmap a(String paramString, int paramInt1, int paramInt2, int paramInt3, HmsBuildBitmapOption paramHmsBuildBitmapOption) throws WriterException {
    // Byte code:
    //   0: aload_1
    //   1: iload_2
    //   2: iload_3
    //   3: iload #4
    //   5: aload #5
    //   7: invokestatic a : (Ljava/lang/String;IIILcom/huawei/hms/ml/scan/HmsBuildBitmapOption;)Landroid/os/Bundle;
    //   10: astore #22
    //   12: aconst_null
    //   13: astore #19
    //   15: aconst_null
    //   16: astore #21
    //   18: aconst_null
    //   19: astore #20
    //   21: iload_3
    //   22: ifle -> 1038
    //   25: iload #4
    //   27: ifle -> 1038
    //   30: iload_3
    //   31: sipush #5120
    //   34: if_icmpgt -> 1038
    //   37: iload #4
    //   39: sipush #5120
    //   42: if_icmpgt -> 1038
    //   45: aload_1
    //   46: invokestatic isEmpty : (Ljava/lang/CharSequence;)Z
    //   49: ifne -> 1019
    //   52: aload_1
    //   53: invokevirtual length : ()I
    //   56: sipush #2953
    //   59: if_icmpgt -> 1000
    //   62: iload_2
    //   63: getstatic com/huawei/hms/ml/scan/HmsScan.QRCODE_SCAN_TYPE : I
    //   66: if_icmpne -> 75
    //   69: iconst_1
    //   70: istore #10
    //   72: goto -> 158
    //   75: iload_2
    //   76: getstatic com/huawei/hms/ml/scan/HmsScan.PDF417_SCAN_TYPE : I
    //   79: if_icmpne -> 91
    //   82: iload_3
    //   83: bipush #30
    //   85: idiv
    //   86: istore #10
    //   88: goto -> 158
    //   91: iload_2
    //   92: getstatic com/huawei/hms/ml/scan/HmsScan.EAN13_SCAN_TYPE : I
    //   95: if_icmpeq -> 154
    //   98: iload_2
    //   99: getstatic com/huawei/hms/ml/scan/HmsScan.EAN8_SCAN_TYPE : I
    //   102: if_icmpeq -> 154
    //   105: iload_2
    //   106: getstatic com/huawei/hms/ml/scan/HmsScan.CODE39_SCAN_TYPE : I
    //   109: if_icmpeq -> 154
    //   112: iload_2
    //   113: getstatic com/huawei/hms/ml/scan/HmsScan.CODE93_SCAN_TYPE : I
    //   116: if_icmpeq -> 154
    //   119: iload_2
    //   120: getstatic com/huawei/hms/ml/scan/HmsScan.CODE128_SCAN_TYPE : I
    //   123: if_icmpeq -> 154
    //   126: iload_2
    //   127: getstatic com/huawei/hms/ml/scan/HmsScan.CODABAR_SCAN_TYPE : I
    //   130: if_icmpeq -> 154
    //   133: iload_2
    //   134: getstatic com/huawei/hms/ml/scan/HmsScan.ITF14_SCAN_TYPE : I
    //   137: if_icmpeq -> 154
    //   140: iload_2
    //   141: getstatic com/huawei/hms/ml/scan/HmsScan.UPCCODE_A_SCAN_TYPE : I
    //   144: if_icmpeq -> 154
    //   147: iload_2
    //   148: getstatic com/huawei/hms/ml/scan/HmsScan.UPCCODE_E_SCAN_TYPE : I
    //   151: if_icmpne -> 69
    //   154: bipush #6
    //   156: istore #10
    //   158: ldc -16777216
    //   160: istore #14
    //   162: ldc -197381
    //   164: istore #13
    //   166: getstatic com/huawei/hms/scankit/p/cn.a : Lcom/huawei/hms/scankit/p/cn;
    //   169: invokevirtual toString : ()Ljava/lang/String;
    //   172: astore #16
    //   174: iload #10
    //   176: istore #15
    //   178: iload #14
    //   180: istore #11
    //   182: iload #13
    //   184: istore #12
    //   186: aload #5
    //   188: ifnull -> 293
    //   191: aload #5
    //   193: getfield margin : I
    //   196: iconst_1
    //   197: if_icmpne -> 203
    //   200: goto -> 210
    //   203: aload #5
    //   205: getfield margin : I
    //   208: istore #10
    //   210: aload #5
    //   212: getfield bimapColor : I
    //   215: iconst_m1
    //   216: if_icmpne -> 226
    //   219: iload #14
    //   221: istore #11
    //   223: goto -> 233
    //   226: aload #5
    //   228: getfield bimapColor : I
    //   231: istore #11
    //   233: aload #5
    //   235: getfield bitmapBackgroundColor : I
    //   238: iconst_m1
    //   239: if_icmpne -> 249
    //   242: iload #13
    //   244: istore #12
    //   246: goto -> 256
    //   249: aload #5
    //   251: getfield bitmapBackgroundColor : I
    //   254: istore #12
    //   256: aload #5
    //   258: getfield QRErrorCorrection : Lcom/huawei/hms/ml/scan/HmsBuildBitmapOption$ErrorCorrectionLevel;
    //   261: ifnonnull -> 275
    //   264: getstatic com/huawei/hms/scankit/p/cn.a : Lcom/huawei/hms/scankit/p/cn;
    //   267: invokevirtual toString : ()Ljava/lang/String;
    //   270: astore #5
    //   272: goto -> 285
    //   275: aload #5
    //   277: getfield QRErrorCorrection : Lcom/huawei/hms/ml/scan/HmsBuildBitmapOption$ErrorCorrectionLevel;
    //   280: getfield value : Ljava/lang/String;
    //   283: astore #5
    //   285: aload #5
    //   287: astore #16
    //   289: iload #10
    //   291: istore #15
    //   293: new java/util/Hashtable
    //   296: dup
    //   297: invokespecial <init> : ()V
    //   300: astore #23
    //   302: aload #23
    //   304: getstatic com/huawei/hms/scankit/p/fw.b : Lcom/huawei/hms/scankit/p/fw;
    //   307: ldc 'utf-8'
    //   309: invokevirtual put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   312: pop
    //   313: aload #23
    //   315: getstatic com/huawei/hms/scankit/p/fw.f : Lcom/huawei/hms/scankit/p/fw;
    //   318: iload #15
    //   320: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   323: invokevirtual put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   326: pop
    //   327: iload_2
    //   328: getstatic com/huawei/hms/ml/scan/HmsScan.AZTEC_SCAN_TYPE : I
    //   331: if_icmpne -> 344
    //   334: getstatic com/huawei/hms/scankit/p/f.a : Lcom/huawei/hms/scankit/p/f;
    //   337: astore #5
    //   339: iconst_0
    //   340: istore_2
    //   341: goto -> 558
    //   344: iload_2
    //   345: getstatic com/huawei/hms/ml/scan/HmsScan.DATAMATRIX_SCAN_TYPE : I
    //   348: if_icmpne -> 359
    //   351: getstatic com/huawei/hms/scankit/p/f.f : Lcom/huawei/hms/scankit/p/f;
    //   354: astore #5
    //   356: goto -> 339
    //   359: iload_2
    //   360: getstatic com/huawei/hms/ml/scan/HmsScan.PDF417_SCAN_TYPE : I
    //   363: if_icmpne -> 389
    //   366: getstatic com/huawei/hms/scankit/p/f.j : Lcom/huawei/hms/scankit/p/f;
    //   369: astore #5
    //   371: aload #23
    //   373: getstatic com/huawei/hms/scankit/p/fw.a : Lcom/huawei/hms/scankit/p/fw;
    //   376: iconst_2
    //   377: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   380: invokevirtual put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   383: pop
    //   384: iconst_1
    //   385: istore_2
    //   386: goto -> 558
    //   389: iload_2
    //   390: getstatic com/huawei/hms/ml/scan/HmsScan.QRCODE_SCAN_TYPE : I
    //   393: if_icmpne -> 415
    //   396: getstatic com/huawei/hms/scankit/p/f.k : Lcom/huawei/hms/scankit/p/f;
    //   399: astore #5
    //   401: aload #23
    //   403: getstatic com/huawei/hms/scankit/p/fw.a : Lcom/huawei/hms/scankit/p/fw;
    //   406: aload #16
    //   408: invokevirtual put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   411: pop
    //   412: goto -> 339
    //   415: iload_2
    //   416: getstatic com/huawei/hms/ml/scan/HmsScan.CODABAR_SCAN_TYPE : I
    //   419: if_icmpne -> 430
    //   422: getstatic com/huawei/hms/scankit/p/f.b : Lcom/huawei/hms/scankit/p/f;
    //   425: astore #5
    //   427: goto -> 384
    //   430: iload_2
    //   431: getstatic com/huawei/hms/ml/scan/HmsScan.CODE39_SCAN_TYPE : I
    //   434: if_icmpne -> 445
    //   437: getstatic com/huawei/hms/scankit/p/f.c : Lcom/huawei/hms/scankit/p/f;
    //   440: astore #5
    //   442: goto -> 384
    //   445: iload_2
    //   446: getstatic com/huawei/hms/ml/scan/HmsScan.CODE93_SCAN_TYPE : I
    //   449: if_icmpne -> 460
    //   452: getstatic com/huawei/hms/scankit/p/f.d : Lcom/huawei/hms/scankit/p/f;
    //   455: astore #5
    //   457: goto -> 384
    //   460: iload_2
    //   461: getstatic com/huawei/hms/ml/scan/HmsScan.CODE128_SCAN_TYPE : I
    //   464: if_icmpne -> 475
    //   467: getstatic com/huawei/hms/scankit/p/f.e : Lcom/huawei/hms/scankit/p/f;
    //   470: astore #5
    //   472: goto -> 384
    //   475: iload_2
    //   476: getstatic com/huawei/hms/ml/scan/HmsScan.EAN8_SCAN_TYPE : I
    //   479: if_icmpne -> 490
    //   482: getstatic com/huawei/hms/scankit/p/f.g : Lcom/huawei/hms/scankit/p/f;
    //   485: astore #5
    //   487: goto -> 384
    //   490: iload_2
    //   491: getstatic com/huawei/hms/ml/scan/HmsScan.EAN13_SCAN_TYPE : I
    //   494: if_icmpne -> 505
    //   497: getstatic com/huawei/hms/scankit/p/f.h : Lcom/huawei/hms/scankit/p/f;
    //   500: astore #5
    //   502: goto -> 384
    //   505: iload_2
    //   506: getstatic com/huawei/hms/ml/scan/HmsScan.ITF14_SCAN_TYPE : I
    //   509: if_icmpne -> 520
    //   512: getstatic com/huawei/hms/scankit/p/f.i : Lcom/huawei/hms/scankit/p/f;
    //   515: astore #5
    //   517: goto -> 384
    //   520: iload_2
    //   521: getstatic com/huawei/hms/ml/scan/HmsScan.UPCCODE_A_SCAN_TYPE : I
    //   524: if_icmpne -> 535
    //   527: getstatic com/huawei/hms/scankit/p/f.l : Lcom/huawei/hms/scankit/p/f;
    //   530: astore #5
    //   532: goto -> 384
    //   535: iload_2
    //   536: getstatic com/huawei/hms/ml/scan/HmsScan.UPCCODE_E_SCAN_TYPE : I
    //   539: if_icmpne -> 550
    //   542: getstatic com/huawei/hms/scankit/p/f.m : Lcom/huawei/hms/scankit/p/f;
    //   545: astore #5
    //   547: goto -> 384
    //   550: getstatic com/huawei/hms/scankit/p/f.k : Lcom/huawei/hms/scankit/p/f;
    //   553: astore #5
    //   555: goto -> 339
    //   558: aload #20
    //   560: astore #16
    //   562: aload #19
    //   564: astore #17
    //   566: aload #21
    //   568: astore #18
    //   570: aload_0
    //   571: aload_1
    //   572: aload #5
    //   574: iload_3
    //   575: iload #4
    //   577: aload #23
    //   579: invokevirtual a : (Ljava/lang/String;Lcom/huawei/hms/scankit/p/f;IILjava/util/Map;)Lcom/huawei/hms/scankit/p/aj;
    //   582: astore_1
    //   583: aload_1
    //   584: ifnonnull -> 589
    //   587: aconst_null
    //   588: areturn
    //   589: aload #20
    //   591: astore #16
    //   593: aload #19
    //   595: astore #17
    //   597: aload #21
    //   599: astore #18
    //   601: aload_1
    //   602: invokevirtual c : ()I
    //   605: istore #14
    //   607: aload #20
    //   609: astore #16
    //   611: aload #19
    //   613: astore #17
    //   615: aload #21
    //   617: astore #18
    //   619: aload_1
    //   620: invokevirtual d : ()I
    //   623: istore #15
    //   625: aload #20
    //   627: astore #16
    //   629: aload #19
    //   631: astore #17
    //   633: aload #21
    //   635: astore #18
    //   637: iload #14
    //   639: iload #15
    //   641: imul
    //   642: newarray int
    //   644: astore #23
    //   646: iconst_0
    //   647: istore #10
    //   649: iload #10
    //   651: iload #15
    //   653: if_icmpge -> 730
    //   656: iconst_0
    //   657: istore #13
    //   659: iload #13
    //   661: iload #14
    //   663: if_icmpge -> 724
    //   666: aload #20
    //   668: astore #16
    //   670: aload #19
    //   672: astore #17
    //   674: aload #21
    //   676: astore #18
    //   678: aload_1
    //   679: iload #13
    //   681: iload #10
    //   683: invokevirtual a : (II)Z
    //   686: ifeq -> 705
    //   689: aload #23
    //   691: iload #10
    //   693: iload #14
    //   695: imul
    //   696: iload #13
    //   698: iadd
    //   699: iload #11
    //   701: iastore
    //   702: goto -> 718
    //   705: aload #23
    //   707: iload #10
    //   709: iload #14
    //   711: imul
    //   712: iload #13
    //   714: iadd
    //   715: iload #12
    //   717: iastore
    //   718: iinc #13, 1
    //   721: goto -> 659
    //   724: iinc #10, 1
    //   727: goto -> 649
    //   730: aload #20
    //   732: astore #16
    //   734: aload #19
    //   736: astore #17
    //   738: aload #21
    //   740: astore #18
    //   742: iload #14
    //   744: iload #15
    //   746: getstatic android/graphics/Bitmap$Config.ARGB_8888 : Landroid/graphics/Bitmap$Config;
    //   749: invokestatic createBitmap : (IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;
    //   752: astore_1
    //   753: aload_1
    //   754: astore #16
    //   756: aload_1
    //   757: astore #17
    //   759: aload_1
    //   760: astore #18
    //   762: aload_1
    //   763: aload #23
    //   765: iconst_0
    //   766: iload #14
    //   768: iconst_0
    //   769: iconst_0
    //   770: iload #14
    //   772: iload #15
    //   774: invokevirtual setPixels : ([IIIIIII)V
    //   777: iload #14
    //   779: i2f
    //   780: fstore #6
    //   782: fload #6
    //   784: iload_3
    //   785: i2f
    //   786: fdiv
    //   787: fstore #9
    //   789: iload #15
    //   791: i2f
    //   792: fstore #8
    //   794: fload #8
    //   796: iload #4
    //   798: i2f
    //   799: fdiv
    //   800: fstore #7
    //   802: fload #9
    //   804: fconst_1
    //   805: fcmpl
    //   806: ifeq -> 880
    //   809: fload #7
    //   811: fconst_1
    //   812: fcmpl
    //   813: ifeq -> 880
    //   816: iload_2
    //   817: ifne -> 823
    //   820: goto -> 880
    //   823: fload #9
    //   825: fload #7
    //   827: fcmpl
    //   828: ifle -> 855
    //   831: aload_1
    //   832: astore #16
    //   834: aload_1
    //   835: astore #17
    //   837: aload_1
    //   838: astore #18
    //   840: aload_1
    //   841: iload_3
    //   842: fload #8
    //   844: fload #9
    //   846: fdiv
    //   847: f2i
    //   848: invokestatic a : (Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    //   851: astore_1
    //   852: goto -> 896
    //   855: aload_1
    //   856: astore #16
    //   858: aload_1
    //   859: astore #17
    //   861: aload_1
    //   862: astore #18
    //   864: aload_1
    //   865: fload #6
    //   867: fload #7
    //   869: fdiv
    //   870: f2i
    //   871: iload #4
    //   873: invokestatic a : (Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    //   876: astore_1
    //   877: goto -> 896
    //   880: aload_1
    //   881: astore #16
    //   883: aload_1
    //   884: astore #17
    //   886: aload_1
    //   887: astore #18
    //   889: ldc 'MultiFormatWriter'
    //   891: ldc 'wMultiple == 1f || hMultiple == 1f || !reFormFlag'
    //   893: invokestatic a : (Ljava/lang/String;Ljava/lang/String;)V
    //   896: aload_1
    //   897: ifnull -> 910
    //   900: iconst_0
    //   901: aload_1
    //   902: aload #22
    //   904: invokestatic a : (ILandroid/graphics/Bitmap;Landroid/os/Bundle;)V
    //   907: goto -> 919
    //   910: sipush #-1015
    //   913: aload_1
    //   914: aload #22
    //   916: invokestatic a : (ILandroid/graphics/Bitmap;Landroid/os/Bundle;)V
    //   919: aload_1
    //   920: areturn
    //   921: astore_1
    //   922: sipush #-1013
    //   925: aload #16
    //   927: aload #22
    //   929: invokestatic a : (ILandroid/graphics/Bitmap;Landroid/os/Bundle;)V
    //   932: new com/huawei/hms/hmsscankit/WriterException
    //   935: dup
    //   936: aload_1
    //   937: invokevirtual getMessage : ()Ljava/lang/String;
    //   940: aload #5
    //   942: invokevirtual toString : ()Ljava/lang/String;
    //   945: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;)V
    //   948: athrow
    //   949: astore_1
    //   950: sipush #-1016
    //   953: aload #17
    //   955: aload #22
    //   957: invokestatic a : (ILandroid/graphics/Bitmap;Landroid/os/Bundle;)V
    //   960: new com/huawei/hms/hmsscankit/WriterException
    //   963: dup
    //   964: aload_1
    //   965: invokevirtual getMessage : ()Ljava/lang/String;
    //   968: aload #5
    //   970: invokevirtual toString : ()Ljava/lang/String;
    //   973: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;)V
    //   976: athrow
    //   977: astore_1
    //   978: sipush #-1014
    //   981: aload #18
    //   983: aload #22
    //   985: invokestatic a : (ILandroid/graphics/Bitmap;Landroid/os/Bundle;)V
    //   988: new com/huawei/hms/hmsscankit/WriterException
    //   991: dup
    //   992: aload_1
    //   993: invokevirtual getMessage : ()Ljava/lang/String;
    //   996: invokespecial <init> : (Ljava/lang/String;)V
    //   999: athrow
    //   1000: sipush #-1012
    //   1003: aconst_null
    //   1004: aload #22
    //   1006: invokestatic a : (ILandroid/graphics/Bitmap;Landroid/os/Bundle;)V
    //   1009: new com/huawei/hms/hmsscankit/WriterException
    //   1012: dup
    //   1013: ldc 'IllegalArgumentException:contents.length > 2953'
    //   1015: invokespecial <init> : (Ljava/lang/String;)V
    //   1018: athrow
    //   1019: sipush #-1011
    //   1022: aconst_null
    //   1023: aload #22
    //   1025: invokestatic a : (ILandroid/graphics/Bitmap;Landroid/os/Bundle;)V
    //   1028: new com/huawei/hms/hmsscankit/WriterException
    //   1031: dup
    //   1032: ldc 'Content is empty'
    //   1034: invokespecial <init> : (Ljava/lang/String;)V
    //   1037: athrow
    //   1038: sipush #-1010
    //   1041: aconst_null
    //   1042: aload #22
    //   1044: invokestatic a : (ILandroid/graphics/Bitmap;Landroid/os/Bundle;)V
    //   1047: new com/huawei/hms/hmsscankit/WriterException
    //   1050: dup
    //   1051: ldc 'IllegalArgumentException:width & height should >0 & <5120'
    //   1053: invokespecial <init> : (Ljava/lang/String;)V
    //   1056: athrow
    // Exception table:
    //   from	to	target	type
    //   570	583	977	java/lang/OutOfMemoryError
    //   570	583	949	java/lang/IllegalArgumentException
    //   570	583	921	java/lang/Exception
    //   601	607	977	java/lang/OutOfMemoryError
    //   601	607	949	java/lang/IllegalArgumentException
    //   601	607	921	java/lang/Exception
    //   619	625	977	java/lang/OutOfMemoryError
    //   619	625	949	java/lang/IllegalArgumentException
    //   619	625	921	java/lang/Exception
    //   637	646	977	java/lang/OutOfMemoryError
    //   637	646	949	java/lang/IllegalArgumentException
    //   637	646	921	java/lang/Exception
    //   678	689	977	java/lang/OutOfMemoryError
    //   678	689	949	java/lang/IllegalArgumentException
    //   678	689	921	java/lang/Exception
    //   742	753	977	java/lang/OutOfMemoryError
    //   742	753	949	java/lang/IllegalArgumentException
    //   742	753	921	java/lang/Exception
    //   762	777	977	java/lang/OutOfMemoryError
    //   762	777	949	java/lang/IllegalArgumentException
    //   762	777	921	java/lang/Exception
    //   840	852	977	java/lang/OutOfMemoryError
    //   840	852	949	java/lang/IllegalArgumentException
    //   840	852	921	java/lang/Exception
    //   864	877	977	java/lang/OutOfMemoryError
    //   864	877	949	java/lang/IllegalArgumentException
    //   864	877	921	java/lang/Exception
    //   889	896	977	java/lang/OutOfMemoryError
    //   889	896	949	java/lang/IllegalArgumentException
    //   889	896	921	java/lang/Exception
  }
  
  public aj a(String paramString, f paramf, int paramInt1, int paramInt2, Map<fw, ?> paramMap) throws WriterException {
    StringBuilder stringBuilder;
    ed ed;
    el el;
    fa fa;
    fl fl;
    fg fg;
    fb fb;
    fd fd;
    fc fc;
    ft ft;
    fi fi;
    fe fe;
    fk fk;
    switch (null.a[paramf.ordinal()]) {
      default:
        stringBuilder = new StringBuilder();
        stringBuilder.append("No encoder available for format ");
        stringBuilder.append(paramf);
        throw new IllegalArgumentException(stringBuilder.toString());
      case 13:
        ed = new ed();
        return ed.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
      case 12:
        el = new el();
        return el.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
      case 11:
        fa = new fa();
        return fa.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
      case 10:
        fl = new fl();
        return fl.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
      case 9:
        fg = new fg();
        return fg.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
      case 8:
        fb = new fb();
        return fb.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
      case 7:
        fd = new fd();
        return fd.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
      case 6:
        fc = new fc();
        return fc.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
      case 5:
        ft = new ft();
        return ft.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
      case 4:
        fi = new fi();
        return fi.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
      case 3:
        fe = new fe();
        return fe.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
      case 2:
        fk = new fk();
        return fk.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
      case 1:
        break;
    } 
    ff ff = new ff();
    return ff.a((String)stringBuilder, paramf, paramInt1, paramInt2, paramMap);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\eb.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */