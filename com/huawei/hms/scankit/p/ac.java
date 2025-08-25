package com.huawei.hms.scankit.p;

import java.nio.charset.Charset;
import java.util.Map;

public final class ac {
  private static final String a;
  
  private static final boolean b;
  
  static {
    boolean bool;
    String str = Charset.defaultCharset().name();
    a = str;
    if ("SJIS".equalsIgnoreCase(str) || "EUC_JP".equalsIgnoreCase(str)) {
      bool = true;
    } else {
      bool = false;
    } 
    b = bool;
  }
  
  public static String a(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, int paramInt1, int paramInt2, boolean paramBoolean4, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, int paramInt10) {
    // Byte code:
    //   0: iload_0
    //   1: istore #14
    //   3: iload_0
    //   4: ifeq -> 17
    //   7: iload_0
    //   8: istore #14
    //   10: iload_3
    //   11: ifle -> 17
    //   14: iconst_0
    //   15: istore #14
    //   17: iload_1
    //   18: istore_0
    //   19: iload_1
    //   20: ifeq -> 32
    //   23: iload_1
    //   24: istore_0
    //   25: iload #4
    //   27: ifle -> 32
    //   30: iconst_0
    //   31: istore_0
    //   32: iload #14
    //   34: ifeq -> 56
    //   37: iload #5
    //   39: ifne -> 53
    //   42: iload #6
    //   44: iload #7
    //   46: iadd
    //   47: iload #8
    //   49: iadd
    //   50: ifle -> 56
    //   53: ldc 'UTF8'
    //   55: areturn
    //   56: ldc 'SJIS'
    //   58: astore #16
    //   60: iload_0
    //   61: ifeq -> 85
    //   64: getstatic com/huawei/hms/scankit/p/ac.b : Z
    //   67: ifne -> 82
    //   70: iload #9
    //   72: iconst_3
    //   73: if_icmpge -> 82
    //   76: iload #10
    //   78: iconst_3
    //   79: if_icmplt -> 85
    //   82: ldc 'SJIS'
    //   84: areturn
    //   85: iload_2
    //   86: ifeq -> 133
    //   89: iload_0
    //   90: ifeq -> 133
    //   93: iload #9
    //   95: iconst_2
    //   96: if_icmpne -> 109
    //   99: aload #16
    //   101: astore #15
    //   103: iload #11
    //   105: iconst_2
    //   106: if_icmpeq -> 130
    //   109: iload #12
    //   111: bipush #10
    //   113: imul
    //   114: iload #13
    //   116: if_icmplt -> 126
    //   119: aload #16
    //   121: astore #15
    //   123: goto -> 130
    //   126: ldc 'ISO8859_1'
    //   128: astore #15
    //   130: aload #15
    //   132: areturn
    //   133: iload_2
    //   134: ifeq -> 150
    //   137: iload #12
    //   139: bipush #10
    //   141: imul
    //   142: iload #13
    //   144: if_icmpge -> 150
    //   147: ldc 'ISO8859_1'
    //   149: areturn
    //   150: iload_0
    //   151: ifeq -> 157
    //   154: ldc 'SJIS'
    //   156: areturn
    //   157: iload #14
    //   159: ifeq -> 165
    //   162: ldc 'UTF8'
    //   164: areturn
    //   165: iload #14
    //   167: ifne -> 184
    //   170: ldc 'UTF-8'
    //   172: getstatic com/huawei/hms/scankit/p/ac.a : Ljava/lang/String;
    //   175: invokevirtual equals : (Ljava/lang/Object;)Z
    //   178: ifeq -> 184
    //   181: ldc 'GB2312'
    //   183: areturn
    //   184: getstatic com/huawei/hms/scankit/p/ac.a : Ljava/lang/String;
    //   187: areturn
  }
  
  public static String a(byte[] paramArrayOfbyte, Map<h, ?> paramMap) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 29
    //   4: aload_1
    //   5: getstatic com/huawei/hms/scankit/p/h.f : Lcom/huawei/hms/scankit/p/h;
    //   8: invokeinterface containsKey : (Ljava/lang/Object;)Z
    //   13: ifeq -> 29
    //   16: aload_1
    //   17: getstatic com/huawei/hms/scankit/p/h.f : Lcom/huawei/hms/scankit/p/h;
    //   20: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   25: invokevirtual toString : ()Ljava/lang/String;
    //   28: areturn
    //   29: aload_0
    //   30: arraylength
    //   31: istore #10
    //   33: aload_0
    //   34: arraylength
    //   35: istore_2
    //   36: iconst_1
    //   37: istore #28
    //   39: iconst_0
    //   40: istore #14
    //   42: iload_2
    //   43: iconst_3
    //   44: if_icmple -> 77
    //   47: aload_0
    //   48: iconst_0
    //   49: baload
    //   50: bipush #-17
    //   52: if_icmpne -> 77
    //   55: aload_0
    //   56: iconst_1
    //   57: baload
    //   58: bipush #-69
    //   60: if_icmpne -> 77
    //   63: aload_0
    //   64: iconst_2
    //   65: baload
    //   66: bipush #-65
    //   68: if_icmpne -> 77
    //   71: iconst_1
    //   72: istore #25
    //   74: goto -> 80
    //   77: iconst_0
    //   78: istore #25
    //   80: iconst_1
    //   81: istore #30
    //   83: iconst_1
    //   84: istore #26
    //   86: iconst_0
    //   87: istore #16
    //   89: iconst_0
    //   90: istore #12
    //   92: iload #12
    //   94: istore_2
    //   95: iload_2
    //   96: istore_3
    //   97: iload_3
    //   98: istore #6
    //   100: iload #6
    //   102: istore #5
    //   104: iload #5
    //   106: istore #4
    //   108: iload #4
    //   110: istore #7
    //   112: iload #7
    //   114: istore #8
    //   116: iload #8
    //   118: istore #9
    //   120: iload #9
    //   122: istore #13
    //   124: iload #9
    //   126: istore #15
    //   128: iload #8
    //   130: istore #19
    //   132: iload #7
    //   134: istore #11
    //   136: iload #6
    //   138: istore #7
    //   140: iload_3
    //   141: istore #20
    //   143: iload_2
    //   144: istore #21
    //   146: iload #12
    //   148: istore #6
    //   150: iload #16
    //   152: istore #8
    //   154: iload #14
    //   156: istore #12
    //   158: iload #12
    //   160: iload #10
    //   162: if_icmpge -> 842
    //   165: iload #28
    //   167: ifne -> 180
    //   170: iload #26
    //   172: ifne -> 180
    //   175: iload #30
    //   177: ifeq -> 842
    //   180: aload_0
    //   181: iload #12
    //   183: baload
    //   184: sipush #255
    //   187: iand
    //   188: istore #24
    //   190: iload #30
    //   192: istore #27
    //   194: iload #8
    //   196: istore_2
    //   197: iload #21
    //   199: istore #14
    //   201: iload #20
    //   203: istore #16
    //   205: iload #7
    //   207: istore #17
    //   209: iload #30
    //   211: ifeq -> 415
    //   214: iload #8
    //   216: ifle -> 273
    //   219: iload #24
    //   221: sipush #128
    //   224: iand
    //   225: ifne -> 249
    //   228: iload #8
    //   230: istore_2
    //   231: iconst_0
    //   232: istore #27
    //   234: iload #21
    //   236: istore #14
    //   238: iload #20
    //   240: istore #16
    //   242: iload #7
    //   244: istore #17
    //   246: goto -> 415
    //   249: iload #8
    //   251: iconst_1
    //   252: isub
    //   253: istore_2
    //   254: iload #30
    //   256: istore #27
    //   258: iload #21
    //   260: istore #14
    //   262: iload #20
    //   264: istore #16
    //   266: iload #7
    //   268: istore #17
    //   270: goto -> 415
    //   273: iload #30
    //   275: istore #27
    //   277: iload #8
    //   279: istore_2
    //   280: iload #21
    //   282: istore #14
    //   284: iload #20
    //   286: istore #16
    //   288: iload #7
    //   290: istore #17
    //   292: iload #24
    //   294: sipush #128
    //   297: iand
    //   298: ifeq -> 415
    //   301: iload #24
    //   303: bipush #64
    //   305: iand
    //   306: ifne -> 315
    //   309: iload #8
    //   311: istore_2
    //   312: goto -> 231
    //   315: iload #8
    //   317: iconst_1
    //   318: iadd
    //   319: istore_2
    //   320: iload #24
    //   322: bipush #32
    //   324: iand
    //   325: ifne -> 349
    //   328: iload #21
    //   330: iconst_1
    //   331: iadd
    //   332: istore #14
    //   334: iload #30
    //   336: istore #27
    //   338: iload #20
    //   340: istore #16
    //   342: iload #7
    //   344: istore #17
    //   346: goto -> 415
    //   349: iinc #2, 1
    //   352: iload #24
    //   354: bipush #16
    //   356: iand
    //   357: ifne -> 381
    //   360: iload #20
    //   362: iconst_1
    //   363: iadd
    //   364: istore #16
    //   366: iload #30
    //   368: istore #27
    //   370: iload #21
    //   372: istore #14
    //   374: iload #7
    //   376: istore #17
    //   378: goto -> 415
    //   381: iload_2
    //   382: iconst_1
    //   383: iadd
    //   384: istore_3
    //   385: iload_3
    //   386: istore_2
    //   387: iload #24
    //   389: bipush #8
    //   391: iand
    //   392: ifne -> 231
    //   395: iload #7
    //   397: iconst_1
    //   398: iadd
    //   399: istore #17
    //   401: iload #20
    //   403: istore #16
    //   405: iload #21
    //   407: istore #14
    //   409: iload_3
    //   410: istore_2
    //   411: iload #30
    //   413: istore #27
    //   415: iload #28
    //   417: istore #29
    //   419: iload #19
    //   421: istore #18
    //   423: iload #28
    //   425: ifeq -> 511
    //   428: iload #24
    //   430: bipush #127
    //   432: if_icmple -> 453
    //   435: iload #24
    //   437: sipush #160
    //   440: if_icmpge -> 453
    //   443: iconst_0
    //   444: istore #29
    //   446: iload #19
    //   448: istore #18
    //   450: goto -> 511
    //   453: iload #28
    //   455: istore #29
    //   457: iload #19
    //   459: istore #18
    //   461: iload #24
    //   463: sipush #159
    //   466: if_icmple -> 511
    //   469: iload #24
    //   471: sipush #192
    //   474: if_icmplt -> 501
    //   477: iload #24
    //   479: sipush #215
    //   482: if_icmpeq -> 501
    //   485: iload #28
    //   487: istore #29
    //   489: iload #19
    //   491: istore #18
    //   493: iload #24
    //   495: sipush #247
    //   498: if_icmpne -> 511
    //   501: iload #19
    //   503: iconst_1
    //   504: iadd
    //   505: istore #18
    //   507: iload #28
    //   509: istore #29
    //   511: iload #26
    //   513: istore #28
    //   515: iload #6
    //   517: istore #7
    //   519: iload #5
    //   521: istore #19
    //   523: iload #4
    //   525: istore #22
    //   527: iload #11
    //   529: istore #23
    //   531: iload #15
    //   533: istore_3
    //   534: iload #13
    //   536: istore #9
    //   538: iload #26
    //   540: ifeq -> 782
    //   543: iload #6
    //   545: ifle -> 605
    //   548: iload #24
    //   550: bipush #64
    //   552: if_icmplt -> 756
    //   555: iload #24
    //   557: bipush #127
    //   559: if_icmpeq -> 756
    //   562: iload #24
    //   564: sipush #252
    //   567: if_icmple -> 573
    //   570: goto -> 756
    //   573: iload #6
    //   575: iconst_1
    //   576: isub
    //   577: istore #7
    //   579: iload #26
    //   581: istore #28
    //   583: iload #5
    //   585: istore #19
    //   587: iload #4
    //   589: istore #22
    //   591: iload #11
    //   593: istore #23
    //   595: iload #15
    //   597: istore_3
    //   598: iload #13
    //   600: istore #9
    //   602: goto -> 782
    //   605: iload #24
    //   607: sipush #128
    //   610: if_icmpeq -> 756
    //   613: iload #24
    //   615: sipush #160
    //   618: if_icmpeq -> 756
    //   621: iload #24
    //   623: sipush #239
    //   626: if_icmple -> 632
    //   629: goto -> 756
    //   632: iload #24
    //   634: sipush #160
    //   637: if_icmple -> 695
    //   640: iload #24
    //   642: sipush #224
    //   645: if_icmpge -> 695
    //   648: iload #11
    //   650: iconst_1
    //   651: iadd
    //   652: istore #23
    //   654: iload #13
    //   656: iconst_1
    //   657: iadd
    //   658: istore #9
    //   660: iload #9
    //   662: iload #5
    //   664: if_icmple -> 674
    //   667: iload #9
    //   669: istore #5
    //   671: goto -> 674
    //   674: iconst_0
    //   675: istore_3
    //   676: iload #26
    //   678: istore #28
    //   680: iload #6
    //   682: istore #7
    //   684: iload #5
    //   686: istore #19
    //   688: iload #4
    //   690: istore #22
    //   692: goto -> 782
    //   695: iload #24
    //   697: bipush #127
    //   699: if_icmple -> 728
    //   702: iinc #6, 1
    //   705: iload #15
    //   707: iconst_1
    //   708: iadd
    //   709: istore_3
    //   710: iload_3
    //   711: iload #4
    //   713: if_icmple -> 725
    //   716: iload_3
    //   717: istore #4
    //   719: iload #4
    //   721: istore_3
    //   722: goto -> 730
    //   725: goto -> 730
    //   728: iconst_0
    //   729: istore_3
    //   730: iconst_0
    //   731: istore #9
    //   733: iload #26
    //   735: istore #28
    //   737: iload #6
    //   739: istore #7
    //   741: iload #5
    //   743: istore #19
    //   745: iload #4
    //   747: istore #22
    //   749: iload #11
    //   751: istore #23
    //   753: goto -> 782
    //   756: iconst_0
    //   757: istore #28
    //   759: iload #13
    //   761: istore #9
    //   763: iload #15
    //   765: istore_3
    //   766: iload #11
    //   768: istore #23
    //   770: iload #4
    //   772: istore #22
    //   774: iload #5
    //   776: istore #19
    //   778: iload #6
    //   780: istore #7
    //   782: iinc #12, 1
    //   785: iload #27
    //   787: istore #30
    //   789: iload #28
    //   791: istore #26
    //   793: iload #29
    //   795: istore #28
    //   797: iload_2
    //   798: istore #8
    //   800: iload #7
    //   802: istore #6
    //   804: iload #14
    //   806: istore #21
    //   808: iload #16
    //   810: istore #20
    //   812: iload #17
    //   814: istore #7
    //   816: iload #19
    //   818: istore #5
    //   820: iload #22
    //   822: istore #4
    //   824: iload #23
    //   826: istore #11
    //   828: iload #18
    //   830: istore #19
    //   832: iload_3
    //   833: istore #15
    //   835: iload #9
    //   837: istore #13
    //   839: goto -> 158
    //   842: iload #30
    //   844: iload #26
    //   846: iload #28
    //   848: iload #8
    //   850: iload #6
    //   852: iload #25
    //   854: iload #21
    //   856: iload #20
    //   858: iload #7
    //   860: iload #5
    //   862: iload #4
    //   864: iload #11
    //   866: iload #19
    //   868: iload #10
    //   870: invokestatic a : (ZZZIIZIIIIIIII)Ljava/lang/String;
    //   873: areturn
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\ac.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */