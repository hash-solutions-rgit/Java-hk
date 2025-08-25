package com.huawei.hms.scankit.p;

import java.util.Collection;
import java.util.Map;
import java.util.Vector;

public class ad {
  public static double a(aa paramaa1, aa paramaa2) {
    return Math.atan2((paramaa2.b() - paramaa1.b()), (paramaa2.a() - paramaa1.a()));
  }
  
  public static byte[] a(ah paramah, Map<h, Object> paramMap, z paramz, int[] paramArrayOfint, double[] paramArrayOfdouble) throws e {
    boolean bool;
    Collection<f> collection = null;
    if (paramah == null)
      return null; 
    if (paramMap != null)
      collection = (Collection)paramMap.get(h.b); 
    if (collection == null || collection.contains(f.k) || collection.contains(f.j)) {
      bool = true;
    } else {
      bool = false;
    } 
    if (bool && paramz != null && paramz.d() == null) {
      if (collection != null) {
        collection.clear();
        paramMap.remove(h.b);
        collection.add(paramz.g());
        paramMap.put(h.b, collection);
      } else if (paramMap != null) {
        paramMap.remove(h.b);
        collection = new Vector<f>();
        collection.add(paramz.g());
        paramMap.put(h.b, collection);
      } 
      float f2 = 3.0F / cz.e;
      float f1 = f2;
      if (f2 < 1.0F)
        f1 = 1.0F; 
      paramArrayOfdouble[5] = f1;
      return a(paramah, paramz.f(), paramArrayOfdouble, paramArrayOfint);
    } 
    paramArrayOfint[0] = paramah.a();
    paramArrayOfint[1] = paramah.b();
    return paramah.e();
  }
  
  private static byte[] a(ah paramah, aa[] paramArrayOfaa, double[] paramArrayOfdouble, int[] paramArrayOfint) throws e {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 23
    //   4: aload_3
    //   5: iconst_0
    //   6: aload_0
    //   7: invokevirtual a : ()I
    //   10: iastore
    //   11: aload_3
    //   12: iconst_1
    //   13: aload_0
    //   14: invokevirtual b : ()I
    //   17: iastore
    //   18: aload_0
    //   19: invokevirtual e : ()[B
    //   22: areturn
    //   23: aload_0
    //   24: invokevirtual a : ()I
    //   27: istore #14
    //   29: aload_0
    //   30: invokevirtual b : ()I
    //   33: istore #13
    //   35: aload_1
    //   36: arraylength
    //   37: istore #24
    //   39: iconst_0
    //   40: istore #17
    //   42: iconst_0
    //   43: istore #15
    //   45: iload #15
    //   47: istore #12
    //   49: iload #12
    //   51: istore #16
    //   53: iload #17
    //   55: iload #24
    //   57: if_icmpge -> 247
    //   60: aload_1
    //   61: iload #17
    //   63: aaload
    //   64: astore #25
    //   66: iload #14
    //   68: istore #21
    //   70: iload #13
    //   72: istore #19
    //   74: iload #15
    //   76: istore #18
    //   78: iload #12
    //   80: istore #22
    //   82: iload #16
    //   84: istore #20
    //   86: aload #25
    //   88: ifnull -> 221
    //   91: iload #15
    //   93: iconst_1
    //   94: iadd
    //   95: istore #23
    //   97: iload #14
    //   99: istore #15
    //   101: aload #25
    //   103: invokevirtual a : ()F
    //   106: f2i
    //   107: iload #14
    //   109: if_icmpge -> 120
    //   112: aload #25
    //   114: invokevirtual a : ()F
    //   117: f2i
    //   118: istore #15
    //   120: iload #13
    //   122: istore #14
    //   124: aload #25
    //   126: invokevirtual b : ()F
    //   129: f2i
    //   130: iload #13
    //   132: if_icmpge -> 143
    //   135: aload #25
    //   137: invokevirtual b : ()F
    //   140: f2i
    //   141: istore #14
    //   143: iload #12
    //   145: istore #13
    //   147: aload #25
    //   149: invokevirtual a : ()F
    //   152: f2i
    //   153: iload #12
    //   155: if_icmple -> 166
    //   158: aload #25
    //   160: invokevirtual a : ()F
    //   163: f2i
    //   164: istore #13
    //   166: iload #15
    //   168: istore #21
    //   170: iload #14
    //   172: istore #19
    //   174: iload #23
    //   176: istore #18
    //   178: iload #13
    //   180: istore #22
    //   182: iload #16
    //   184: istore #20
    //   186: aload #25
    //   188: invokevirtual b : ()F
    //   191: f2i
    //   192: iload #16
    //   194: if_icmple -> 221
    //   197: aload #25
    //   199: invokevirtual b : ()F
    //   202: f2i
    //   203: istore #20
    //   205: iload #13
    //   207: istore #22
    //   209: iload #23
    //   211: istore #18
    //   213: iload #14
    //   215: istore #19
    //   217: iload #15
    //   219: istore #21
    //   221: iinc #17, 1
    //   224: iload #21
    //   226: istore #14
    //   228: iload #19
    //   230: istore #13
    //   232: iload #18
    //   234: istore #15
    //   236: iload #22
    //   238: istore #12
    //   240: iload #20
    //   242: istore #16
    //   244: goto -> 53
    //   247: iload #15
    //   249: bipush #8
    //   251: if_icmpne -> 504
    //   254: aload_1
    //   255: iconst_4
    //   256: aaload
    //   257: invokevirtual a : ()F
    //   260: aload_1
    //   261: iconst_0
    //   262: aaload
    //   263: invokevirtual a : ()F
    //   266: fsub
    //   267: invokestatic abs : (F)F
    //   270: f2i
    //   271: istore #19
    //   273: aload_1
    //   274: iconst_1
    //   275: aaload
    //   276: invokevirtual b : ()F
    //   279: aload_1
    //   280: iconst_0
    //   281: aaload
    //   282: invokevirtual b : ()F
    //   285: fsub
    //   286: invokestatic abs : (F)F
    //   289: f2i
    //   290: istore #18
    //   292: iload #14
    //   294: iload #19
    //   296: isub
    //   297: istore #17
    //   299: iload #13
    //   301: iload #18
    //   303: isub
    //   304: istore #15
    //   306: iload #12
    //   308: iload #14
    //   310: isub
    //   311: iload #19
    //   313: iconst_2
    //   314: imul
    //   315: iadd
    //   316: istore #14
    //   318: iload #16
    //   320: iload #13
    //   322: isub
    //   323: iload #18
    //   325: iconst_2
    //   326: imul
    //   327: iadd
    //   328: istore #16
    //   330: iload #17
    //   332: ifle -> 342
    //   335: iload #17
    //   337: istore #12
    //   339: goto -> 345
    //   342: iconst_0
    //   343: istore #12
    //   345: iload #15
    //   347: ifle -> 357
    //   350: iload #15
    //   352: istore #13
    //   354: goto -> 360
    //   357: iconst_0
    //   358: istore #13
    //   360: iload #12
    //   362: iload #14
    //   364: iadd
    //   365: aload_0
    //   366: invokevirtual a : ()I
    //   369: if_icmpge -> 375
    //   372: goto -> 384
    //   375: aload_0
    //   376: invokevirtual a : ()I
    //   379: iload #12
    //   381: isub
    //   382: istore #14
    //   384: iload #13
    //   386: iload #16
    //   388: iadd
    //   389: aload_0
    //   390: invokevirtual b : ()I
    //   393: if_icmpge -> 403
    //   396: iload #16
    //   398: istore #15
    //   400: goto -> 412
    //   403: aload_0
    //   404: invokevirtual b : ()I
    //   407: iload #13
    //   409: isub
    //   410: istore #15
    //   412: aload_0
    //   413: iload #12
    //   415: iload #13
    //   417: iload #14
    //   419: iload #15
    //   421: invokevirtual a : (IIII)Lcom/huawei/hms/scankit/p/ah;
    //   424: astore #25
    //   426: aload_1
    //   427: iconst_1
    //   428: aaload
    //   429: aload_1
    //   430: iconst_0
    //   431: aaload
    //   432: invokestatic a : (Lcom/huawei/hms/scankit/p/aa;Lcom/huawei/hms/scankit/p/aa;)D
    //   435: dstore #4
    //   437: aload_2
    //   438: iconst_0
    //   439: aload_2
    //   440: iconst_0
    //   441: daload
    //   442: dload #4
    //   444: invokestatic toDegrees : (D)D
    //   447: ldc2_w 90.0
    //   450: dadd
    //   451: dadd
    //   452: dastore
    //   453: aload_2
    //   454: iconst_1
    //   455: iload #12
    //   457: i2d
    //   458: dastore
    //   459: aload_2
    //   460: iconst_2
    //   461: iload #13
    //   463: i2d
    //   464: dastore
    //   465: aload_2
    //   466: iconst_3
    //   467: iload #14
    //   469: i2d
    //   470: dastore
    //   471: aload_2
    //   472: iconst_4
    //   473: iload #15
    //   475: i2d
    //   476: dastore
    //   477: aload #25
    //   479: invokevirtual e : ()[B
    //   482: aload #25
    //   484: invokevirtual b : ()I
    //   487: aload #25
    //   489: invokevirtual a : ()I
    //   492: aload_3
    //   493: aload_2
    //   494: iconst_0
    //   495: daload
    //   496: dconst_1
    //   497: invokestatic rotateImage : ([BII[IDD)[B
    //   500: astore_1
    //   501: goto -> 1030
    //   504: aload_1
    //   505: arraylength
    //   506: bipush #8
    //   508: if_icmpne -> 648
    //   511: iload #15
    //   513: iconst_4
    //   514: if_icmpne -> 648
    //   517: aload_1
    //   518: iconst_5
    //   519: aaload
    //   520: ifnull -> 580
    //   523: aload_1
    //   524: iconst_4
    //   525: aaload
    //   526: ifnull -> 580
    //   529: aload_1
    //   530: iconst_5
    //   531: aaload
    //   532: aload_1
    //   533: iconst_4
    //   534: aaload
    //   535: invokestatic a : (Lcom/huawei/hms/scankit/p/aa;Lcom/huawei/hms/scankit/p/aa;)D
    //   538: dstore #4
    //   540: aload_2
    //   541: iconst_0
    //   542: aload_2
    //   543: iconst_0
    //   544: daload
    //   545: dload #4
    //   547: invokestatic toDegrees : (D)D
    //   550: ldc2_w 90.0
    //   553: dadd
    //   554: dadd
    //   555: dastore
    //   556: aload_0
    //   557: invokevirtual e : ()[B
    //   560: aload_0
    //   561: invokevirtual b : ()I
    //   564: aload_0
    //   565: invokevirtual a : ()I
    //   568: aload_3
    //   569: aload_2
    //   570: iconst_0
    //   571: daload
    //   572: dconst_1
    //   573: invokestatic rotateImage : ([BII[IDD)[B
    //   576: astore_1
    //   577: goto -> 1030
    //   580: aload_1
    //   581: iconst_2
    //   582: aaload
    //   583: ifnull -> 643
    //   586: aload_1
    //   587: iconst_3
    //   588: aaload
    //   589: ifnull -> 643
    //   592: aload_1
    //   593: iconst_3
    //   594: aaload
    //   595: aload_1
    //   596: iconst_2
    //   597: aaload
    //   598: invokestatic a : (Lcom/huawei/hms/scankit/p/aa;Lcom/huawei/hms/scankit/p/aa;)D
    //   601: dstore #4
    //   603: aload_2
    //   604: iconst_0
    //   605: aload_2
    //   606: iconst_0
    //   607: daload
    //   608: dload #4
    //   610: invokestatic toDegrees : (D)D
    //   613: ldc2_w 90.0
    //   616: dadd
    //   617: dadd
    //   618: dastore
    //   619: aload_0
    //   620: invokevirtual e : ()[B
    //   623: aload_0
    //   624: invokevirtual b : ()I
    //   627: aload_0
    //   628: invokevirtual a : ()I
    //   631: aload_3
    //   632: aload_2
    //   633: iconst_0
    //   634: daload
    //   635: dconst_1
    //   636: invokestatic rotateImage : ([BII[IDD)[B
    //   639: astore_1
    //   640: goto -> 1030
    //   643: aconst_null
    //   644: astore_1
    //   645: goto -> 1030
    //   648: aload_1
    //   649: iconst_0
    //   650: aaload
    //   651: invokevirtual a : ()F
    //   654: fstore #7
    //   656: aload_1
    //   657: iconst_1
    //   658: aaload
    //   659: invokevirtual a : ()F
    //   662: fstore #11
    //   664: aload_1
    //   665: iconst_2
    //   666: aaload
    //   667: invokevirtual a : ()F
    //   670: fstore #8
    //   672: aload_1
    //   673: iconst_0
    //   674: aaload
    //   675: invokevirtual b : ()F
    //   678: fstore #9
    //   680: aload_1
    //   681: iconst_1
    //   682: aaload
    //   683: invokevirtual b : ()F
    //   686: fstore #10
    //   688: aload_1
    //   689: iconst_2
    //   690: aaload
    //   691: invokevirtual b : ()F
    //   694: fstore #6
    //   696: fload #7
    //   698: fconst_0
    //   699: fcmpg
    //   700: iflt -> 1055
    //   703: fload #11
    //   705: fconst_0
    //   706: fcmpg
    //   707: iflt -> 1055
    //   710: fload #8
    //   712: fconst_0
    //   713: fcmpg
    //   714: iflt -> 1055
    //   717: fload #9
    //   719: fconst_0
    //   720: fcmpg
    //   721: iflt -> 1055
    //   724: fload #10
    //   726: fconst_0
    //   727: fcmpg
    //   728: iflt -> 1055
    //   731: fload #6
    //   733: fconst_0
    //   734: fcmpg
    //   735: iflt -> 1055
    //   738: fload #7
    //   740: aload_0
    //   741: invokevirtual a : ()I
    //   744: i2f
    //   745: fcmpl
    //   746: ifgt -> 1055
    //   749: fload #11
    //   751: aload_0
    //   752: invokevirtual a : ()I
    //   755: i2f
    //   756: fcmpl
    //   757: ifgt -> 1055
    //   760: fload #8
    //   762: aload_0
    //   763: invokevirtual a : ()I
    //   766: i2f
    //   767: fcmpl
    //   768: ifgt -> 1055
    //   771: fload #9
    //   773: aload_0
    //   774: invokevirtual b : ()I
    //   777: i2f
    //   778: fcmpl
    //   779: ifgt -> 1055
    //   782: fload #10
    //   784: aload_0
    //   785: invokevirtual b : ()I
    //   788: i2f
    //   789: fcmpl
    //   790: ifgt -> 1055
    //   793: fload #6
    //   795: aload_0
    //   796: invokevirtual b : ()I
    //   799: i2f
    //   800: fcmpl
    //   801: ifgt -> 1055
    //   804: iload #12
    //   806: iload #14
    //   808: isub
    //   809: iload #16
    //   811: iload #13
    //   813: isub
    //   814: invokestatic max : (II)I
    //   817: i2f
    //   818: fstore #10
    //   820: fload #7
    //   822: fload #8
    //   824: fadd
    //   825: f2i
    //   826: iconst_2
    //   827: idiv
    //   828: istore #12
    //   830: fload #9
    //   832: fload #6
    //   834: fadd
    //   835: f2i
    //   836: iconst_2
    //   837: idiv
    //   838: istore #13
    //   840: iload #12
    //   842: i2f
    //   843: fload #10
    //   845: fsub
    //   846: f2i
    //   847: istore #12
    //   849: iload #12
    //   851: iflt -> 857
    //   854: goto -> 860
    //   857: iconst_0
    //   858: istore #12
    //   860: iload #13
    //   862: i2f
    //   863: fload #10
    //   865: fsub
    //   866: f2i
    //   867: istore #13
    //   869: iload #13
    //   871: iflt -> 877
    //   874: goto -> 880
    //   877: iconst_0
    //   878: istore #13
    //   880: fload #10
    //   882: f2i
    //   883: iconst_2
    //   884: imul
    //   885: istore #15
    //   887: iload #12
    //   889: iload #15
    //   891: iadd
    //   892: aload_0
    //   893: invokevirtual a : ()I
    //   896: if_icmpgt -> 906
    //   899: iload #15
    //   901: istore #14
    //   903: goto -> 915
    //   906: aload_0
    //   907: invokevirtual a : ()I
    //   910: iload #12
    //   912: isub
    //   913: istore #14
    //   915: iload #13
    //   917: iload #15
    //   919: iadd
    //   920: aload_0
    //   921: invokevirtual b : ()I
    //   924: if_icmpgt -> 930
    //   927: goto -> 939
    //   930: aload_0
    //   931: invokevirtual b : ()I
    //   934: iload #13
    //   936: isub
    //   937: istore #15
    //   939: aload_0
    //   940: iload #12
    //   942: iload #13
    //   944: iload #14
    //   946: iload #15
    //   948: invokevirtual a : (IIII)Lcom/huawei/hms/scankit/p/ah;
    //   951: astore #25
    //   953: aload_1
    //   954: iconst_0
    //   955: aaload
    //   956: aload_1
    //   957: iconst_1
    //   958: aaload
    //   959: invokestatic a : (Lcom/huawei/hms/scankit/p/aa;Lcom/huawei/hms/scankit/p/aa;)D
    //   962: dstore #4
    //   964: aload_2
    //   965: iconst_0
    //   966: aload_2
    //   967: iconst_0
    //   968: daload
    //   969: dload #4
    //   971: invokestatic toDegrees : (D)D
    //   974: ldc2_w 90.0
    //   977: dadd
    //   978: dadd
    //   979: dastore
    //   980: aload_2
    //   981: iconst_1
    //   982: iload #12
    //   984: i2d
    //   985: dastore
    //   986: aload_2
    //   987: iconst_2
    //   988: iload #13
    //   990: i2d
    //   991: dastore
    //   992: aload_2
    //   993: iconst_3
    //   994: iload #14
    //   996: i2d
    //   997: dastore
    //   998: aload_2
    //   999: iconst_4
    //   1000: iload #15
    //   1002: i2d
    //   1003: dastore
    //   1004: aload #25
    //   1006: invokevirtual e : ()[B
    //   1009: aload #25
    //   1011: invokevirtual b : ()I
    //   1014: aload #25
    //   1016: invokevirtual a : ()I
    //   1019: aload_3
    //   1020: aload_2
    //   1021: iconst_0
    //   1022: daload
    //   1023: aload_2
    //   1024: iconst_5
    //   1025: daload
    //   1026: invokestatic rotateImage : ([BII[IDD)[B
    //   1029: astore_1
    //   1030: aload_1
    //   1031: ifnull -> 1036
    //   1034: aload_1
    //   1035: areturn
    //   1036: aload_3
    //   1037: iconst_0
    //   1038: aload_0
    //   1039: invokevirtual a : ()I
    //   1042: iastore
    //   1043: aload_3
    //   1044: iconst_1
    //   1045: aload_0
    //   1046: invokevirtual b : ()I
    //   1049: iastore
    //   1050: aload_0
    //   1051: invokevirtual e : ()[B
    //   1054: areturn
    //   1055: aload_3
    //   1056: iconst_0
    //   1057: aload_0
    //   1058: invokevirtual a : ()I
    //   1061: iastore
    //   1062: aload_3
    //   1063: iconst_1
    //   1064: aload_0
    //   1065: invokevirtual b : ()I
    //   1068: iastore
    //   1069: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   1072: athrow
  }
  
  public static aa[] a(aa[] paramArrayOfaa, int paramInt1, int paramInt2, double[] paramArrayOfdouble) {
    aa aa1 = null;
    if (paramArrayOfaa == null)
      return null; 
    if (paramArrayOfdouble[3] != 0.0D)
      paramInt1 = (int)paramArrayOfdouble[3]; 
    if (paramArrayOfdouble[4] != 0.0D)
      paramInt2 = (int)paramArrayOfdouble[4]; 
    double d1 = paramArrayOfdouble[5];
    aa[] arrayOfAa = new aa[paramArrayOfaa.length];
    boolean bool = false;
    double d2 = Math.toRadians(paramArrayOfdouble[0]);
    double d3 = Math.cos(d2) * d1;
    double d4 = Math.sin(d2) * d1;
    d2 = paramInt2;
    d1 = Math.abs(d4);
    double d6 = paramInt1;
    double d5 = ((d1 - d4) * d2 + (Math.abs(d3) - d3) * d6) / 2.0D;
    d1 = -d4;
    d6 = (d2 * (Math.abs(d3) - d3) + d6 * (Math.abs(d4) + d4)) / 2.0D;
    for (paramInt1 = bool; paramInt1 < paramArrayOfaa.length; paramInt1++) {
      aa aa2 = paramArrayOfaa[paramInt1];
      if (aa2 != null) {
        double d = ((aa2.a() - d5) * d3 + (d6 - aa2.b()) * d4) / (d3 * d3 - d4 * d1);
        if (d4 == 0.0D) {
          d2 = (aa2.b() - d6) / d3;
        } else {
          d2 = (aa2.a() - d5 - d3 * d) / d4;
        } 
        arrayOfAa[paramInt1] = new aa((float)(Math.round(d) + (int)paramArrayOfdouble[1]), (float)(Math.round(d2) + (int)paramArrayOfdouble[2]));
        aa1 = null;
      } else {
        arrayOfAa[paramInt1] = aa1;
      } 
    } 
    return arrayOfAa;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ad.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */