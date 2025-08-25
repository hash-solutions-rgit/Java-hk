package com.huawei.hms.scankit;

import android.graphics.Bitmap;
import com.huawei.hms.scankit.p.au;
import com.huawei.hms.scankit.p.cz;
import com.huawei.hms.scankit.p.f;
import com.huawei.hms.scankit.p.q;
import com.huawei.hms.scankit.p.u;
import com.huawei.hms.scankit.p.v;
import com.huawei.hms.scankit.p.z;
import java.nio.ByteBuffer;
import java.util.List;

public class g {
  public static z a(List<f> paramList, h paramh) {
    int i = paramList.size();
    z z = null;
    if (i > 0)
      z = paramh.a(paramList, (au)null); 
    null = z;
    if (!cz.c) {
      null = z;
      if (cz.g) {
        if (z != null) {
          null = z;
          return (z.d() == null) ? paramh.a(paramList) : null;
        } 
      } else {
        return null;
      } 
    } else {
      return null;
    } 
    return paramh.a(paramList);
  }
  
  public static z a(List<au> paramList, h paramh, List<List<f>> paramList1) {
    // Byte code:
    //   0: aload_2
    //   1: iconst_0
    //   2: invokeinterface get : (I)Ljava/lang/Object;
    //   7: checkcast java/util/List
    //   10: astore #12
    //   12: aload_2
    //   13: iconst_1
    //   14: invokeinterface get : (I)Ljava/lang/Object;
    //   19: checkcast java/util/List
    //   22: astore #13
    //   24: aload_2
    //   25: iconst_2
    //   26: invokeinterface get : (I)Ljava/lang/Object;
    //   31: checkcast java/util/List
    //   34: astore #14
    //   36: aload_2
    //   37: iconst_3
    //   38: invokeinterface get : (I)Ljava/lang/Object;
    //   43: checkcast java/util/List
    //   46: astore #15
    //   48: getstatic com/huawei/hms/scankit/p/cz.h : Z
    //   51: iconst_1
    //   52: ixor
    //   53: istore #7
    //   55: aconst_null
    //   56: astore_2
    //   57: iconst_0
    //   58: istore #6
    //   60: iconst_0
    //   61: istore #8
    //   63: iload #8
    //   65: istore #9
    //   67: aload_2
    //   68: astore #11
    //   70: iload #6
    //   72: aload_0
    //   73: invokeinterface size : ()I
    //   78: if_icmpge -> 609
    //   81: iload #6
    //   83: ifle -> 93
    //   86: aload_1
    //   87: getfield a : Lcom/huawei/hms/scankit/p/p;
    //   90: invokevirtual a : ()V
    //   93: aload_0
    //   94: iload #6
    //   96: invokeinterface get : (I)Ljava/lang/Object;
    //   101: checkcast com/huawei/hms/scankit/p/au
    //   104: astore #16
    //   106: aload #16
    //   108: invokevirtual j : ()F
    //   111: fconst_0
    //   112: fcmpl
    //   113: iflt -> 121
    //   116: iconst_1
    //   117: istore_3
    //   118: goto -> 123
    //   121: iconst_0
    //   122: istore_3
    //   123: aload #16
    //   125: invokevirtual j : ()F
    //   128: ldc -1.0
    //   130: fcmpl
    //   131: ifeq -> 154
    //   134: aload #16
    //   136: invokevirtual j : ()F
    //   139: ldc -2.0
    //   141: fcmpl
    //   142: ifne -> 148
    //   145: goto -> 154
    //   148: iconst_0
    //   149: istore #4
    //   151: goto -> 157
    //   154: iconst_1
    //   155: istore #4
    //   157: aload #16
    //   159: invokevirtual j : ()F
    //   162: ldc -1.0
    //   164: fcmpl
    //   165: ifeq -> 188
    //   168: iload #4
    //   170: ifeq -> 182
    //   173: getstatic com/huawei/hms/scankit/p/cz.g : Z
    //   176: ifeq -> 182
    //   179: goto -> 188
    //   182: iconst_0
    //   183: istore #5
    //   185: goto -> 191
    //   188: iconst_1
    //   189: istore #5
    //   191: aload #16
    //   193: invokevirtual j : ()F
    //   196: ldc -3.0
    //   198: fcmpl
    //   199: ifne -> 208
    //   202: iconst_1
    //   203: istore #10
    //   205: goto -> 211
    //   208: iconst_0
    //   209: istore #10
    //   211: getstatic com/huawei/hms/scankit/p/cz.b : Z
    //   214: ifeq -> 272
    //   217: aload #16
    //   219: invokevirtual i : ()F
    //   222: fconst_1
    //   223: fcmpl
    //   224: ifne -> 232
    //   227: iconst_1
    //   228: istore_3
    //   229: goto -> 234
    //   232: iconst_0
    //   233: istore_3
    //   234: aload #16
    //   236: invokevirtual i : ()F
    //   239: fconst_2
    //   240: fcmpl
    //   241: ifne -> 250
    //   244: iconst_1
    //   245: istore #4
    //   247: goto -> 253
    //   250: iconst_0
    //   251: istore #4
    //   253: aload #16
    //   255: invokevirtual i : ()F
    //   258: fconst_2
    //   259: fcmpl
    //   260: ifne -> 269
    //   263: iconst_1
    //   264: istore #5
    //   266: goto -> 272
    //   269: iconst_0
    //   270: istore #5
    //   272: iload #8
    //   274: ifeq -> 293
    //   277: iload #9
    //   279: ifeq -> 293
    //   282: iload #7
    //   284: ifeq -> 293
    //   287: aload_2
    //   288: astore #11
    //   290: goto -> 609
    //   293: aload_1
    //   294: aload #16
    //   296: invokevirtual a : (Lcom/huawei/hms/scankit/p/au;)V
    //   299: iload #4
    //   301: ifne -> 316
    //   304: aload_2
    //   305: astore #11
    //   307: iload #9
    //   309: istore #4
    //   311: iload #5
    //   313: ifeq -> 411
    //   316: aload_2
    //   317: astore #11
    //   319: iload #9
    //   321: istore #4
    //   323: iload #9
    //   325: ifne -> 411
    //   328: aload #12
    //   330: invokeinterface size : ()I
    //   335: ifle -> 347
    //   338: aload_1
    //   339: aload #12
    //   341: aload #16
    //   343: invokevirtual a : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   346: astore_2
    //   347: aload_2
    //   348: ifnull -> 361
    //   351: aload_2
    //   352: astore #11
    //   354: aload_2
    //   355: invokevirtual d : ()Ljava/lang/String;
    //   358: ifnonnull -> 392
    //   361: aload_2
    //   362: astore #11
    //   364: aload #15
    //   366: invokeinterface size : ()I
    //   371: ifle -> 392
    //   374: aload_2
    //   375: astore #11
    //   377: iload #5
    //   379: ifeq -> 392
    //   382: aload_1
    //   383: aload #15
    //   385: aload #16
    //   387: invokevirtual e : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   390: astore #11
    //   392: aload #11
    //   394: ifnull -> 408
    //   397: aload #11
    //   399: invokevirtual d : ()Ljava/lang/String;
    //   402: ifnull -> 408
    //   405: goto -> 609
    //   408: iconst_1
    //   409: istore #4
    //   411: aload #11
    //   413: astore_2
    //   414: iload #8
    //   416: istore #5
    //   418: iload_3
    //   419: ifeq -> 512
    //   422: aload #11
    //   424: astore_2
    //   425: iload #8
    //   427: istore #5
    //   429: iload #8
    //   431: ifne -> 512
    //   434: aload #14
    //   436: invokeinterface size : ()I
    //   441: ifle -> 454
    //   444: aload_1
    //   445: aload #14
    //   447: aload #16
    //   449: invokevirtual d : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   452: astore #11
    //   454: aload #11
    //   456: ifnull -> 470
    //   459: aload #11
    //   461: astore_2
    //   462: aload #11
    //   464: invokevirtual d : ()Ljava/lang/String;
    //   467: ifnonnull -> 492
    //   470: aload #11
    //   472: astore_2
    //   473: aload #13
    //   475: invokeinterface size : ()I
    //   480: ifle -> 492
    //   483: aload_1
    //   484: aload #13
    //   486: aload #16
    //   488: invokevirtual c : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   491: astore_2
    //   492: aload_2
    //   493: ifnull -> 509
    //   496: aload_2
    //   497: invokevirtual d : ()Ljava/lang/String;
    //   500: ifnull -> 509
    //   503: aload_2
    //   504: astore #11
    //   506: goto -> 609
    //   509: iconst_1
    //   510: istore #5
    //   512: iload #7
    //   514: istore_3
    //   515: aload_2
    //   516: astore #11
    //   518: iload #10
    //   520: ifeq -> 589
    //   523: iload #7
    //   525: istore_3
    //   526: aload_2
    //   527: astore #11
    //   529: iload #7
    //   531: ifne -> 589
    //   534: aload_2
    //   535: ifnull -> 548
    //   538: aload_2
    //   539: astore #11
    //   541: aload_2
    //   542: invokevirtual d : ()Ljava/lang/String;
    //   545: ifnonnull -> 571
    //   548: aload_2
    //   549: astore #11
    //   551: aload #14
    //   553: invokeinterface size : ()I
    //   558: ifle -> 571
    //   561: aload_1
    //   562: aload #14
    //   564: aload #16
    //   566: invokevirtual d : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   569: astore #11
    //   571: aload #11
    //   573: ifnull -> 587
    //   576: aload #11
    //   578: invokevirtual d : ()Ljava/lang/String;
    //   581: ifnull -> 587
    //   584: goto -> 609
    //   587: iconst_1
    //   588: istore_3
    //   589: iinc #6, 1
    //   592: iload_3
    //   593: istore #7
    //   595: aload #11
    //   597: astore_2
    //   598: iload #5
    //   600: istore #8
    //   602: iload #4
    //   604: istore #9
    //   606: goto -> 67
    //   609: aload #11
    //   611: areturn
  }
  
  public static void a(boolean paramBoolean) {
    cz.a = paramBoolean;
  }
  
  public static z[] a(Bitmap paramBitmap, s params) {
    params.a = paramBitmap.getWidth();
    params.b = paramBitmap.getHeight();
    int[] arrayOfInt = new int[params.a * params.b];
    paramBitmap.getPixels(arrayOfInt, 0, params.a, 0, 0, params.a, params.b);
    return a((new v(params.a, params.b, arrayOfInt)).a(), params);
  }
  
  public static z[] a(ByteBuffer paramByteBuffer, s params) {
    return b(paramByteBuffer.array(), params);
  }
  
  public static z[] a(byte[] paramArrayOfbyte, s params) {
    // Byte code:
    //   0: ldc 'DecodeMultiCodes'
    //   2: ldc 'sdk version 4.0.3.301'
    //   4: invokestatic b : (Ljava/lang/String;Ljava/lang/String;)V
    //   7: invokestatic a : ()V
    //   10: aload_1
    //   11: getfield e : Z
    //   14: putstatic com/huawei/hms/scankit/p/cz.c : Z
    //   17: getstatic com/huawei/hms/scankit/p/cz.c : Z
    //   20: ifne -> 33
    //   23: aload_1
    //   24: getfield f : I
    //   27: invokestatic a : (I)V
    //   30: goto -> 37
    //   33: iconst_1
    //   34: invokestatic a : (I)V
    //   37: new java/util/ArrayList
    //   40: dup
    //   41: invokespecial <init> : ()V
    //   44: astore #8
    //   46: aconst_null
    //   47: astore #12
    //   49: aconst_null
    //   50: astore #13
    //   52: aconst_null
    //   53: astore #11
    //   55: aconst_null
    //   56: astore #10
    //   58: aconst_null
    //   59: astore #20
    //   61: aconst_null
    //   62: astore #14
    //   64: aload_1
    //   65: getfield a : I
    //   68: bipush #30
    //   70: if_icmplt -> 1628
    //   73: aload_1
    //   74: getfield b : I
    //   77: bipush #30
    //   79: if_icmplt -> 1628
    //   82: aload_1
    //   83: getfield c : I
    //   86: invokestatic a : (I)Ljava/util/List;
    //   89: astore #25
    //   91: aload #25
    //   93: iconst_0
    //   94: invokeinterface get : (I)Ljava/lang/Object;
    //   99: checkcast java/util/List
    //   102: astore #9
    //   104: aload #25
    //   106: iconst_1
    //   107: invokeinterface get : (I)Ljava/lang/Object;
    //   112: checkcast java/util/List
    //   115: astore #23
    //   117: aload #25
    //   119: iconst_2
    //   120: invokeinterface get : (I)Ljava/lang/Object;
    //   125: checkcast java/util/List
    //   128: astore #24
    //   130: aload #25
    //   132: iconst_3
    //   133: invokeinterface get : (I)Ljava/lang/Object;
    //   138: checkcast java/util/List
    //   141: astore #22
    //   143: aload_0
    //   144: ifnull -> 1623
    //   147: aload_0
    //   148: arraylength
    //   149: aload_1
    //   150: getfield a : I
    //   153: aload_1
    //   154: getfield b : I
    //   157: imul
    //   158: if_icmpge -> 164
    //   161: goto -> 1623
    //   164: aload_0
    //   165: aload_1
    //   166: invokestatic c : ([BLcom/huawei/hms/scankit/s;)Lcom/huawei/hms/scankit/p/q;
    //   169: astore_0
    //   170: aload_0
    //   171: ifnull -> 1619
    //   174: new com/huawei/hms/scankit/h
    //   177: astore #21
    //   179: aload #21
    //   181: aload_0
    //   182: invokespecial <init> : (Lcom/huawei/hms/scankit/p/q;)V
    //   185: aload #9
    //   187: aload #21
    //   189: invokestatic a : (Ljava/util/List;Lcom/huawei/hms/scankit/h;)Lcom/huawei/hms/scankit/p/z;
    //   192: astore #9
    //   194: aload #9
    //   196: ifnull -> 337
    //   199: aload #9
    //   201: astore #11
    //   203: aload #8
    //   205: astore #16
    //   207: aload #9
    //   209: astore #12
    //   211: aload #8
    //   213: astore #15
    //   215: aload #9
    //   217: astore #14
    //   219: aload #8
    //   221: astore #18
    //   223: aload #9
    //   225: astore #13
    //   227: aload #8
    //   229: astore #17
    //   231: aload #9
    //   233: astore #10
    //   235: aload #8
    //   237: astore #19
    //   239: aload #9
    //   241: invokevirtual d : ()Ljava/lang/String;
    //   244: astore #26
    //   246: aload #8
    //   248: astore_0
    //   249: aload #26
    //   251: ifnonnull -> 387
    //   254: goto -> 337
    //   257: astore_0
    //   258: iconst_0
    //   259: istore #6
    //   261: aload #16
    //   263: astore_0
    //   264: aload #11
    //   266: astore #8
    //   268: fconst_1
    //   269: fstore_2
    //   270: goto -> 1526
    //   273: astore_0
    //   274: iconst_0
    //   275: istore #6
    //   277: aload #15
    //   279: astore_0
    //   280: aload #12
    //   282: astore #8
    //   284: fconst_1
    //   285: fstore_2
    //   286: goto -> 1548
    //   289: astore_0
    //   290: iconst_0
    //   291: istore #6
    //   293: aload #18
    //   295: astore_0
    //   296: aload #14
    //   298: astore #8
    //   300: fconst_1
    //   301: fstore_2
    //   302: goto -> 1570
    //   305: astore_0
    //   306: iconst_0
    //   307: istore #6
    //   309: aload #17
    //   311: astore_0
    //   312: aload #13
    //   314: astore #8
    //   316: fconst_1
    //   317: fstore_2
    //   318: goto -> 1588
    //   321: astore_0
    //   322: iconst_0
    //   323: istore #6
    //   325: aload #19
    //   327: astore_0
    //   328: aload #10
    //   330: astore #8
    //   332: fconst_1
    //   333: fstore_2
    //   334: goto -> 1610
    //   337: aload #9
    //   339: astore #11
    //   341: aload #8
    //   343: astore #18
    //   345: aload #9
    //   347: astore #13
    //   349: aload #8
    //   351: astore #15
    //   353: aload #9
    //   355: astore #12
    //   357: aload #8
    //   359: astore #17
    //   361: aload #9
    //   363: astore #10
    //   365: aload #8
    //   367: astore #16
    //   369: aload #9
    //   371: astore #14
    //   373: aload #8
    //   375: astore #19
    //   377: aload #21
    //   379: iconst_0
    //   380: getstatic com/huawei/hms/scankit/p/cz.h : Z
    //   383: invokevirtual a : (IZ)Ljava/util/List;
    //   386: astore_0
    //   387: aload #9
    //   389: astore #11
    //   391: aload_0
    //   392: astore #18
    //   394: aload #9
    //   396: astore #13
    //   398: aload_0
    //   399: astore #15
    //   401: aload #9
    //   403: astore #12
    //   405: aload_0
    //   406: astore #17
    //   408: aload #9
    //   410: astore #10
    //   412: aload_0
    //   413: astore #16
    //   415: aload #9
    //   417: astore #14
    //   419: aload_0
    //   420: astore #19
    //   422: aload_0
    //   423: invokeinterface size : ()I
    //   428: istore #4
    //   430: iload #4
    //   432: ifle -> 483
    //   435: aload #9
    //   437: astore #11
    //   439: aload_0
    //   440: astore #16
    //   442: aload #9
    //   444: astore #12
    //   446: aload_0
    //   447: astore #15
    //   449: aload #9
    //   451: astore #14
    //   453: aload_0
    //   454: astore #18
    //   456: aload #9
    //   458: astore #13
    //   460: aload_0
    //   461: astore #17
    //   463: aload #9
    //   465: astore #10
    //   467: aload_0
    //   468: astore #19
    //   470: aload_0
    //   471: aload #21
    //   473: aload #25
    //   475: invokestatic a : (Ljava/util/List;Lcom/huawei/hms/scankit/h;Ljava/util/List;)Lcom/huawei/hms/scankit/p/z;
    //   478: astore #8
    //   480: goto -> 1162
    //   483: aload #9
    //   485: astore #11
    //   487: aload_0
    //   488: astore #18
    //   490: aload #9
    //   492: astore #13
    //   494: aload_0
    //   495: astore #15
    //   497: aload #9
    //   499: astore #12
    //   501: aload_0
    //   502: astore #17
    //   504: aload #9
    //   506: astore #10
    //   508: aload_0
    //   509: astore #16
    //   511: aload #9
    //   513: astore #14
    //   515: aload_0
    //   516: astore #19
    //   518: getstatic com/huawei/hms/scankit/p/cz.c : Z
    //   521: istore #6
    //   523: iload #6
    //   525: ifne -> 614
    //   528: aload #9
    //   530: astore #11
    //   532: aload_0
    //   533: astore #16
    //   535: aload #9
    //   537: astore #12
    //   539: aload_0
    //   540: astore #15
    //   542: aload #9
    //   544: astore #14
    //   546: aload_0
    //   547: astore #18
    //   549: aload #9
    //   551: astore #13
    //   553: aload_0
    //   554: astore #17
    //   556: aload #9
    //   558: astore #10
    //   560: aload_0
    //   561: astore #19
    //   563: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   566: ifeq -> 614
    //   569: aload #9
    //   571: astore #11
    //   573: aload_0
    //   574: astore #16
    //   576: aload #9
    //   578: astore #12
    //   580: aload_0
    //   581: astore #15
    //   583: aload #9
    //   585: astore #14
    //   587: aload_0
    //   588: astore #18
    //   590: aload #9
    //   592: astore #13
    //   594: aload_0
    //   595: astore #17
    //   597: aload #9
    //   599: astore #10
    //   601: aload_0
    //   602: astore #19
    //   604: aload #9
    //   606: astore #8
    //   608: getstatic com/huawei/hms/scankit/p/cz.b : Z
    //   611: ifeq -> 1162
    //   614: aload #9
    //   616: ifnull -> 670
    //   619: aload #9
    //   621: astore #11
    //   623: aload_0
    //   624: astore #16
    //   626: aload #9
    //   628: astore #12
    //   630: aload_0
    //   631: astore #15
    //   633: aload #9
    //   635: astore #14
    //   637: aload_0
    //   638: astore #18
    //   640: aload #9
    //   642: astore #13
    //   644: aload_0
    //   645: astore #17
    //   647: aload #9
    //   649: astore #10
    //   651: aload_0
    //   652: astore #19
    //   654: aload #9
    //   656: invokevirtual d : ()Ljava/lang/String;
    //   659: astore #25
    //   661: aload #9
    //   663: astore #8
    //   665: aload #25
    //   667: ifnonnull -> 768
    //   670: aload #9
    //   672: astore #11
    //   674: aload_0
    //   675: astore #18
    //   677: aload #9
    //   679: astore #13
    //   681: aload_0
    //   682: astore #15
    //   684: aload #9
    //   686: astore #12
    //   688: aload_0
    //   689: astore #17
    //   691: aload #9
    //   693: astore #10
    //   695: aload_0
    //   696: astore #16
    //   698: aload #9
    //   700: astore #14
    //   702: aload_0
    //   703: astore #19
    //   705: aload #24
    //   707: invokeinterface size : ()I
    //   712: istore #4
    //   714: aload #9
    //   716: astore #8
    //   718: iload #4
    //   720: ifle -> 768
    //   723: aload #9
    //   725: astore #11
    //   727: aload_0
    //   728: astore #16
    //   730: aload #9
    //   732: astore #12
    //   734: aload_0
    //   735: astore #15
    //   737: aload #9
    //   739: astore #14
    //   741: aload_0
    //   742: astore #18
    //   744: aload #9
    //   746: astore #13
    //   748: aload_0
    //   749: astore #17
    //   751: aload #9
    //   753: astore #10
    //   755: aload_0
    //   756: astore #19
    //   758: aload #21
    //   760: aload #24
    //   762: aconst_null
    //   763: invokevirtual d : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   766: astore #8
    //   768: aload #8
    //   770: ifnull -> 824
    //   773: aload #8
    //   775: astore #11
    //   777: aload_0
    //   778: astore #16
    //   780: aload #8
    //   782: astore #12
    //   784: aload_0
    //   785: astore #15
    //   787: aload #8
    //   789: astore #14
    //   791: aload_0
    //   792: astore #18
    //   794: aload #8
    //   796: astore #13
    //   798: aload_0
    //   799: astore #17
    //   801: aload #8
    //   803: astore #10
    //   805: aload_0
    //   806: astore #19
    //   808: aload #8
    //   810: invokevirtual d : ()Ljava/lang/String;
    //   813: astore #24
    //   815: aload #8
    //   817: astore #9
    //   819: aload #24
    //   821: ifnonnull -> 1008
    //   824: aload #8
    //   826: astore #11
    //   828: aload_0
    //   829: astore #18
    //   831: aload #8
    //   833: astore #13
    //   835: aload_0
    //   836: astore #15
    //   838: aload #8
    //   840: astore #12
    //   842: aload_0
    //   843: astore #17
    //   845: aload #8
    //   847: astore #10
    //   849: aload_0
    //   850: astore #16
    //   852: aload #8
    //   854: astore #14
    //   856: aload_0
    //   857: astore #19
    //   859: aload #23
    //   861: invokeinterface size : ()I
    //   866: istore #4
    //   868: aload #8
    //   870: astore #9
    //   872: iload #4
    //   874: ifle -> 1008
    //   877: aload #8
    //   879: astore #11
    //   881: aload_0
    //   882: astore #16
    //   884: aload #8
    //   886: astore #12
    //   888: aload_0
    //   889: astore #15
    //   891: aload #8
    //   893: astore #14
    //   895: aload_0
    //   896: astore #18
    //   898: aload #8
    //   900: astore #13
    //   902: aload_0
    //   903: astore #17
    //   905: aload #8
    //   907: astore #10
    //   909: aload_0
    //   910: astore #19
    //   912: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   915: ifeq -> 963
    //   918: aload #8
    //   920: astore #11
    //   922: aload_0
    //   923: astore #16
    //   925: aload #8
    //   927: astore #12
    //   929: aload_0
    //   930: astore #15
    //   932: aload #8
    //   934: astore #14
    //   936: aload_0
    //   937: astore #18
    //   939: aload #8
    //   941: astore #13
    //   943: aload_0
    //   944: astore #17
    //   946: aload #8
    //   948: astore #10
    //   950: aload_0
    //   951: astore #19
    //   953: aload #8
    //   955: astore #9
    //   957: getstatic com/huawei/hms/scankit/p/cz.c : Z
    //   960: ifeq -> 1008
    //   963: aload #8
    //   965: astore #11
    //   967: aload_0
    //   968: astore #16
    //   970: aload #8
    //   972: astore #12
    //   974: aload_0
    //   975: astore #15
    //   977: aload #8
    //   979: astore #14
    //   981: aload_0
    //   982: astore #18
    //   984: aload #8
    //   986: astore #13
    //   988: aload_0
    //   989: astore #17
    //   991: aload #8
    //   993: astore #10
    //   995: aload_0
    //   996: astore #19
    //   998: aload #21
    //   1000: aload #23
    //   1002: aconst_null
    //   1003: invokevirtual c : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   1006: astore #9
    //   1008: aload #9
    //   1010: ifnull -> 1064
    //   1013: aload #9
    //   1015: astore #11
    //   1017: aload_0
    //   1018: astore #16
    //   1020: aload #9
    //   1022: astore #12
    //   1024: aload_0
    //   1025: astore #15
    //   1027: aload #9
    //   1029: astore #14
    //   1031: aload_0
    //   1032: astore #18
    //   1034: aload #9
    //   1036: astore #13
    //   1038: aload_0
    //   1039: astore #17
    //   1041: aload #9
    //   1043: astore #10
    //   1045: aload_0
    //   1046: astore #19
    //   1048: aload #9
    //   1050: invokevirtual d : ()Ljava/lang/String;
    //   1053: astore #23
    //   1055: aload #9
    //   1057: astore #8
    //   1059: aload #23
    //   1061: ifnonnull -> 1162
    //   1064: aload #9
    //   1066: astore #11
    //   1068: aload_0
    //   1069: astore #18
    //   1071: aload #9
    //   1073: astore #13
    //   1075: aload_0
    //   1076: astore #15
    //   1078: aload #9
    //   1080: astore #12
    //   1082: aload_0
    //   1083: astore #17
    //   1085: aload #9
    //   1087: astore #10
    //   1089: aload_0
    //   1090: astore #16
    //   1092: aload #9
    //   1094: astore #14
    //   1096: aload_0
    //   1097: astore #19
    //   1099: aload #22
    //   1101: invokeinterface size : ()I
    //   1106: istore #4
    //   1108: aload #9
    //   1110: astore #8
    //   1112: iload #4
    //   1114: ifle -> 1162
    //   1117: aload #9
    //   1119: astore #11
    //   1121: aload_0
    //   1122: astore #16
    //   1124: aload #9
    //   1126: astore #12
    //   1128: aload_0
    //   1129: astore #15
    //   1131: aload #9
    //   1133: astore #14
    //   1135: aload_0
    //   1136: astore #18
    //   1138: aload #9
    //   1140: astore #13
    //   1142: aload_0
    //   1143: astore #17
    //   1145: aload #9
    //   1147: astore #10
    //   1149: aload_0
    //   1150: astore #19
    //   1152: aload #21
    //   1154: aload #22
    //   1156: aconst_null
    //   1157: invokevirtual e : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   1160: astore #8
    //   1162: aload #8
    //   1164: astore #11
    //   1166: aload_0
    //   1167: astore #18
    //   1169: aload #8
    //   1171: astore #13
    //   1173: aload_0
    //   1174: astore #15
    //   1176: aload #8
    //   1178: astore #12
    //   1180: aload_0
    //   1181: astore #17
    //   1183: aload #8
    //   1185: astore #10
    //   1187: aload_0
    //   1188: astore #16
    //   1190: aload #8
    //   1192: astore #14
    //   1194: aload_0
    //   1195: astore #19
    //   1197: aload #21
    //   1199: invokevirtual d : ()Z
    //   1202: istore #6
    //   1204: aload #21
    //   1206: invokevirtual b : ()F
    //   1209: fstore_2
    //   1210: aload #21
    //   1212: invokevirtual c : ()F
    //   1215: fstore_3
    //   1216: fload_2
    //   1217: fload_3
    //   1218: fcmpl
    //   1219: ifle -> 1251
    //   1222: aload #21
    //   1224: invokevirtual b : ()F
    //   1227: fstore_2
    //   1228: goto -> 1257
    //   1231: astore_1
    //   1232: goto -> 268
    //   1235: astore_1
    //   1236: goto -> 284
    //   1239: astore_1
    //   1240: goto -> 300
    //   1243: astore_1
    //   1244: goto -> 316
    //   1247: astore_1
    //   1248: goto -> 332
    //   1251: aload #21
    //   1253: invokevirtual c : ()F
    //   1256: fstore_2
    //   1257: aload #8
    //   1259: astore #11
    //   1261: aload_0
    //   1262: astore #10
    //   1264: iload #6
    //   1266: istore #7
    //   1268: aload #20
    //   1270: astore #9
    //   1272: fload_2
    //   1273: fstore_3
    //   1274: aload_0
    //   1275: invokeinterface size : ()I
    //   1280: ifle -> 1787
    //   1283: aload_0
    //   1284: iconst_0
    //   1285: invokeinterface get : (I)Ljava/lang/Object;
    //   1290: checkcast com/huawei/hms/scankit/p/au
    //   1293: invokevirtual e : ()F
    //   1296: f2i
    //   1297: istore #4
    //   1299: aload_0
    //   1300: iconst_0
    //   1301: invokeinterface get : (I)Ljava/lang/Object;
    //   1306: checkcast com/huawei/hms/scankit/p/au
    //   1309: invokevirtual f : ()F
    //   1312: f2i
    //   1313: istore #5
    //   1315: iload #4
    //   1317: aload_1
    //   1318: getfield a : I
    //   1321: iconst_3
    //   1322: idiv
    //   1323: if_icmple -> 1369
    //   1326: iload #4
    //   1328: aload_1
    //   1329: getfield a : I
    //   1332: iconst_2
    //   1333: imul
    //   1334: iconst_3
    //   1335: idiv
    //   1336: if_icmpge -> 1369
    //   1339: iload #5
    //   1341: aload_1
    //   1342: getfield b : I
    //   1345: iconst_3
    //   1346: idiv
    //   1347: if_icmple -> 1369
    //   1350: iload #5
    //   1352: aload_1
    //   1353: getfield b : I
    //   1356: iconst_2
    //   1357: imul
    //   1358: iconst_3
    //   1359: idiv
    //   1360: if_icmpge -> 1369
    //   1363: iconst_1
    //   1364: istore #4
    //   1366: goto -> 1372
    //   1369: iconst_0
    //   1370: istore #4
    //   1372: aload #8
    //   1374: astore #11
    //   1376: aload_0
    //   1377: astore #10
    //   1379: iload #6
    //   1381: istore #7
    //   1383: aload #20
    //   1385: astore #9
    //   1387: fload_2
    //   1388: fstore_3
    //   1389: iload #4
    //   1391: ifeq -> 1787
    //   1394: aload #21
    //   1396: invokevirtual a : ()F
    //   1399: fstore_3
    //   1400: new com/huawei/hms/scankit/p/z
    //   1403: astore_1
    //   1404: aload_1
    //   1405: fconst_1
    //   1406: invokespecial <init> : (F)V
    //   1409: aload_1
    //   1410: fload_3
    //   1411: invokevirtual a : (F)V
    //   1414: aload_1
    //   1415: aload_0
    //   1416: invokevirtual a : (Ljava/util/List;)V
    //   1419: goto -> 1771
    //   1422: astore #9
    //   1424: aload #8
    //   1426: astore #9
    //   1428: goto -> 1655
    //   1431: astore #9
    //   1433: aload #8
    //   1435: astore #9
    //   1437: goto -> 1684
    //   1440: astore #9
    //   1442: goto -> 1771
    //   1445: astore #9
    //   1447: aload #8
    //   1449: astore #9
    //   1451: goto -> 1731
    //   1454: astore #9
    //   1456: aload #8
    //   1458: astore #9
    //   1460: goto -> 1760
    //   1463: astore_1
    //   1464: goto -> 1526
    //   1467: astore_1
    //   1468: goto -> 1548
    //   1471: astore_1
    //   1472: goto -> 1570
    //   1475: astore_1
    //   1476: goto -> 1588
    //   1479: astore_1
    //   1480: goto -> 1610
    //   1483: astore_1
    //   1484: fconst_1
    //   1485: fstore_2
    //   1486: goto -> 1526
    //   1489: astore_1
    //   1490: fconst_1
    //   1491: fstore_2
    //   1492: goto -> 1548
    //   1495: astore_1
    //   1496: fconst_1
    //   1497: fstore_2
    //   1498: goto -> 1570
    //   1501: astore_1
    //   1502: fconst_1
    //   1503: fstore_2
    //   1504: goto -> 1588
    //   1507: astore_1
    //   1508: fconst_1
    //   1509: fstore_2
    //   1510: goto -> 1610
    //   1513: astore_0
    //   1514: fconst_1
    //   1515: fstore_2
    //   1516: iconst_0
    //   1517: istore #6
    //   1519: aload #18
    //   1521: astore_0
    //   1522: aload #11
    //   1524: astore #8
    //   1526: aconst_null
    //   1527: astore_1
    //   1528: aload #8
    //   1530: astore #9
    //   1532: goto -> 1655
    //   1535: astore_0
    //   1536: fconst_1
    //   1537: fstore_2
    //   1538: iconst_0
    //   1539: istore #6
    //   1541: aload #15
    //   1543: astore_0
    //   1544: aload #13
    //   1546: astore #8
    //   1548: aconst_null
    //   1549: astore_1
    //   1550: aload #8
    //   1552: astore #9
    //   1554: goto -> 1684
    //   1557: astore_0
    //   1558: fconst_1
    //   1559: fstore_2
    //   1560: iconst_0
    //   1561: istore #6
    //   1563: aload #17
    //   1565: astore_0
    //   1566: aload #12
    //   1568: astore #8
    //   1570: aconst_null
    //   1571: astore_1
    //   1572: goto -> 1771
    //   1575: astore_0
    //   1576: fconst_1
    //   1577: fstore_2
    //   1578: iconst_0
    //   1579: istore #6
    //   1581: aload #16
    //   1583: astore_0
    //   1584: aload #10
    //   1586: astore #8
    //   1588: aconst_null
    //   1589: astore_1
    //   1590: aload #8
    //   1592: astore #9
    //   1594: goto -> 1731
    //   1597: astore_0
    //   1598: fconst_1
    //   1599: fstore_2
    //   1600: iconst_0
    //   1601: istore #6
    //   1603: aload #19
    //   1605: astore_0
    //   1606: aload #14
    //   1608: astore #8
    //   1610: aconst_null
    //   1611: astore_1
    //   1612: aload #8
    //   1614: astore #9
    //   1616: goto -> 1760
    //   1619: invokestatic a : ()Lcom/huawei/hms/scankit/p/e;
    //   1622: athrow
    //   1623: iconst_0
    //   1624: anewarray com/huawei/hms/scankit/p/z
    //   1627: areturn
    //   1628: new java/lang/IllegalArgumentException
    //   1631: astore_0
    //   1632: aload_0
    //   1633: ldc 'widthOrHeight is Illeagle'
    //   1635: invokespecial <init> : (Ljava/lang/String;)V
    //   1638: aload_0
    //   1639: athrow
    //   1640: astore_0
    //   1641: fconst_1
    //   1642: fstore_2
    //   1643: aconst_null
    //   1644: astore_1
    //   1645: iconst_0
    //   1646: istore #6
    //   1648: aload #14
    //   1650: astore #9
    //   1652: aload #8
    //   1654: astore_0
    //   1655: ldc 'exception'
    //   1657: ldc 'Exception'
    //   1659: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   1662: aload #9
    //   1664: astore #8
    //   1666: goto -> 1771
    //   1669: astore_0
    //   1670: fconst_1
    //   1671: fstore_2
    //   1672: aconst_null
    //   1673: astore_1
    //   1674: iconst_0
    //   1675: istore #6
    //   1677: aload #12
    //   1679: astore #9
    //   1681: aload #8
    //   1683: astore_0
    //   1684: ldc 'exception'
    //   1686: ldc 'UnsatisfiedLinkError'
    //   1688: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   1691: aload #9
    //   1693: astore #8
    //   1695: goto -> 1771
    //   1698: astore_0
    //   1699: fconst_1
    //   1700: fstore_2
    //   1701: aconst_null
    //   1702: astore_1
    //   1703: iconst_0
    //   1704: istore #6
    //   1706: aload #8
    //   1708: astore_0
    //   1709: aload #10
    //   1711: astore #8
    //   1713: goto -> 1771
    //   1716: astore_0
    //   1717: fconst_1
    //   1718: fstore_2
    //   1719: aconst_null
    //   1720: astore_1
    //   1721: iconst_0
    //   1722: istore #6
    //   1724: aload #13
    //   1726: astore #9
    //   1728: aload #8
    //   1730: astore_0
    //   1731: ldc 'exception'
    //   1733: ldc 'UnsupportedArgumentException'
    //   1735: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   1738: aload #9
    //   1740: astore #8
    //   1742: goto -> 1771
    //   1745: astore_0
    //   1746: fconst_1
    //   1747: fstore_2
    //   1748: aconst_null
    //   1749: astore_1
    //   1750: iconst_0
    //   1751: istore #6
    //   1753: aload #11
    //   1755: astore #9
    //   1757: aload #8
    //   1759: astore_0
    //   1760: ldc 'exception'
    //   1762: ldc 'IllegalArgumentException'
    //   1764: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   1767: aload #9
    //   1769: astore #8
    //   1771: fload_2
    //   1772: fstore_3
    //   1773: aload_1
    //   1774: astore #9
    //   1776: iload #6
    //   1778: istore #7
    //   1780: aload_0
    //   1781: astore #10
    //   1783: aload #8
    //   1785: astore #11
    //   1787: aload #11
    //   1789: ifnull -> 1810
    //   1792: aload #11
    //   1794: invokevirtual d : ()Ljava/lang/String;
    //   1797: ifnull -> 1810
    //   1800: iconst_1
    //   1801: anewarray com/huawei/hms/scankit/p/z
    //   1804: dup
    //   1805: iconst_0
    //   1806: aload #11
    //   1808: aastore
    //   1809: areturn
    //   1810: iload #7
    //   1812: ifeq -> 1838
    //   1815: new com/huawei/hms/scankit/p/z
    //   1818: dup
    //   1819: fload_3
    //   1820: invokespecial <init> : (F)V
    //   1823: astore_0
    //   1824: aload_0
    //   1825: iconst_1
    //   1826: invokevirtual a : (Z)V
    //   1829: iconst_1
    //   1830: anewarray com/huawei/hms/scankit/p/z
    //   1833: dup
    //   1834: iconst_0
    //   1835: aload_0
    //   1836: aastore
    //   1837: areturn
    //   1838: aload #10
    //   1840: invokeinterface size : ()I
    //   1845: ifle -> 1863
    //   1848: aload #9
    //   1850: ifnull -> 1863
    //   1853: iconst_1
    //   1854: anewarray com/huawei/hms/scankit/p/z
    //   1857: dup
    //   1858: iconst_0
    //   1859: aload #9
    //   1861: aastore
    //   1862: areturn
    //   1863: iconst_0
    //   1864: anewarray com/huawei/hms/scankit/p/z
    //   1867: areturn
    //   1868: astore_0
    //   1869: goto -> 1746
    //   1872: astore_0
    //   1873: goto -> 1717
    //   1876: astore_0
    //   1877: goto -> 1699
    //   1880: astore_0
    //   1881: goto -> 1670
    //   1884: astore_0
    //   1885: goto -> 1641
    // Exception table:
    //   from	to	target	type
    //   64	143	1745	java/lang/IllegalArgumentException
    //   64	143	1716	java/lang/UnsupportedOperationException
    //   64	143	1698	com/huawei/hms/scankit/p/e
    //   64	143	1669	java/lang/UnsatisfiedLinkError
    //   64	143	1640	java/lang/Exception
    //   147	161	1745	java/lang/IllegalArgumentException
    //   147	161	1716	java/lang/UnsupportedOperationException
    //   147	161	1698	com/huawei/hms/scankit/p/e
    //   147	161	1669	java/lang/UnsatisfiedLinkError
    //   147	161	1640	java/lang/Exception
    //   164	170	1745	java/lang/IllegalArgumentException
    //   164	170	1716	java/lang/UnsupportedOperationException
    //   164	170	1698	com/huawei/hms/scankit/p/e
    //   164	170	1669	java/lang/UnsatisfiedLinkError
    //   164	170	1640	java/lang/Exception
    //   174	194	1745	java/lang/IllegalArgumentException
    //   174	194	1716	java/lang/UnsupportedOperationException
    //   174	194	1698	com/huawei/hms/scankit/p/e
    //   174	194	1669	java/lang/UnsatisfiedLinkError
    //   174	194	1640	java/lang/Exception
    //   239	246	321	java/lang/IllegalArgumentException
    //   239	246	305	java/lang/UnsupportedOperationException
    //   239	246	289	com/huawei/hms/scankit/p/e
    //   239	246	273	java/lang/UnsatisfiedLinkError
    //   239	246	257	java/lang/Exception
    //   377	387	1597	java/lang/IllegalArgumentException
    //   377	387	1575	java/lang/UnsupportedOperationException
    //   377	387	1557	com/huawei/hms/scankit/p/e
    //   377	387	1535	java/lang/UnsatisfiedLinkError
    //   377	387	1513	java/lang/Exception
    //   422	430	1597	java/lang/IllegalArgumentException
    //   422	430	1575	java/lang/UnsupportedOperationException
    //   422	430	1557	com/huawei/hms/scankit/p/e
    //   422	430	1535	java/lang/UnsatisfiedLinkError
    //   422	430	1513	java/lang/Exception
    //   470	480	321	java/lang/IllegalArgumentException
    //   470	480	305	java/lang/UnsupportedOperationException
    //   470	480	289	com/huawei/hms/scankit/p/e
    //   470	480	273	java/lang/UnsatisfiedLinkError
    //   470	480	257	java/lang/Exception
    //   518	523	1597	java/lang/IllegalArgumentException
    //   518	523	1575	java/lang/UnsupportedOperationException
    //   518	523	1557	com/huawei/hms/scankit/p/e
    //   518	523	1535	java/lang/UnsatisfiedLinkError
    //   518	523	1513	java/lang/Exception
    //   563	569	321	java/lang/IllegalArgumentException
    //   563	569	305	java/lang/UnsupportedOperationException
    //   563	569	289	com/huawei/hms/scankit/p/e
    //   563	569	273	java/lang/UnsatisfiedLinkError
    //   563	569	257	java/lang/Exception
    //   608	614	321	java/lang/IllegalArgumentException
    //   608	614	305	java/lang/UnsupportedOperationException
    //   608	614	289	com/huawei/hms/scankit/p/e
    //   608	614	273	java/lang/UnsatisfiedLinkError
    //   608	614	257	java/lang/Exception
    //   654	661	321	java/lang/IllegalArgumentException
    //   654	661	305	java/lang/UnsupportedOperationException
    //   654	661	289	com/huawei/hms/scankit/p/e
    //   654	661	273	java/lang/UnsatisfiedLinkError
    //   654	661	257	java/lang/Exception
    //   705	714	1597	java/lang/IllegalArgumentException
    //   705	714	1575	java/lang/UnsupportedOperationException
    //   705	714	1557	com/huawei/hms/scankit/p/e
    //   705	714	1535	java/lang/UnsatisfiedLinkError
    //   705	714	1513	java/lang/Exception
    //   758	768	321	java/lang/IllegalArgumentException
    //   758	768	305	java/lang/UnsupportedOperationException
    //   758	768	289	com/huawei/hms/scankit/p/e
    //   758	768	273	java/lang/UnsatisfiedLinkError
    //   758	768	257	java/lang/Exception
    //   808	815	321	java/lang/IllegalArgumentException
    //   808	815	305	java/lang/UnsupportedOperationException
    //   808	815	289	com/huawei/hms/scankit/p/e
    //   808	815	273	java/lang/UnsatisfiedLinkError
    //   808	815	257	java/lang/Exception
    //   859	868	1597	java/lang/IllegalArgumentException
    //   859	868	1575	java/lang/UnsupportedOperationException
    //   859	868	1557	com/huawei/hms/scankit/p/e
    //   859	868	1535	java/lang/UnsatisfiedLinkError
    //   859	868	1513	java/lang/Exception
    //   912	918	321	java/lang/IllegalArgumentException
    //   912	918	305	java/lang/UnsupportedOperationException
    //   912	918	289	com/huawei/hms/scankit/p/e
    //   912	918	273	java/lang/UnsatisfiedLinkError
    //   912	918	257	java/lang/Exception
    //   957	963	321	java/lang/IllegalArgumentException
    //   957	963	305	java/lang/UnsupportedOperationException
    //   957	963	289	com/huawei/hms/scankit/p/e
    //   957	963	273	java/lang/UnsatisfiedLinkError
    //   957	963	257	java/lang/Exception
    //   998	1008	321	java/lang/IllegalArgumentException
    //   998	1008	305	java/lang/UnsupportedOperationException
    //   998	1008	289	com/huawei/hms/scankit/p/e
    //   998	1008	273	java/lang/UnsatisfiedLinkError
    //   998	1008	257	java/lang/Exception
    //   1048	1055	321	java/lang/IllegalArgumentException
    //   1048	1055	305	java/lang/UnsupportedOperationException
    //   1048	1055	289	com/huawei/hms/scankit/p/e
    //   1048	1055	273	java/lang/UnsatisfiedLinkError
    //   1048	1055	257	java/lang/Exception
    //   1099	1108	1597	java/lang/IllegalArgumentException
    //   1099	1108	1575	java/lang/UnsupportedOperationException
    //   1099	1108	1557	com/huawei/hms/scankit/p/e
    //   1099	1108	1535	java/lang/UnsatisfiedLinkError
    //   1099	1108	1513	java/lang/Exception
    //   1152	1162	321	java/lang/IllegalArgumentException
    //   1152	1162	305	java/lang/UnsupportedOperationException
    //   1152	1162	289	com/huawei/hms/scankit/p/e
    //   1152	1162	273	java/lang/UnsatisfiedLinkError
    //   1152	1162	257	java/lang/Exception
    //   1197	1204	1597	java/lang/IllegalArgumentException
    //   1197	1204	1575	java/lang/UnsupportedOperationException
    //   1197	1204	1557	com/huawei/hms/scankit/p/e
    //   1197	1204	1535	java/lang/UnsatisfiedLinkError
    //   1197	1204	1513	java/lang/Exception
    //   1204	1216	1507	java/lang/IllegalArgumentException
    //   1204	1216	1501	java/lang/UnsupportedOperationException
    //   1204	1216	1495	com/huawei/hms/scankit/p/e
    //   1204	1216	1489	java/lang/UnsatisfiedLinkError
    //   1204	1216	1483	java/lang/Exception
    //   1222	1228	1247	java/lang/IllegalArgumentException
    //   1222	1228	1243	java/lang/UnsupportedOperationException
    //   1222	1228	1239	com/huawei/hms/scankit/p/e
    //   1222	1228	1235	java/lang/UnsatisfiedLinkError
    //   1222	1228	1231	java/lang/Exception
    //   1251	1257	1507	java/lang/IllegalArgumentException
    //   1251	1257	1501	java/lang/UnsupportedOperationException
    //   1251	1257	1495	com/huawei/hms/scankit/p/e
    //   1251	1257	1489	java/lang/UnsatisfiedLinkError
    //   1251	1257	1483	java/lang/Exception
    //   1274	1363	1479	java/lang/IllegalArgumentException
    //   1274	1363	1475	java/lang/UnsupportedOperationException
    //   1274	1363	1471	com/huawei/hms/scankit/p/e
    //   1274	1363	1467	java/lang/UnsatisfiedLinkError
    //   1274	1363	1463	java/lang/Exception
    //   1394	1409	1479	java/lang/IllegalArgumentException
    //   1394	1409	1475	java/lang/UnsupportedOperationException
    //   1394	1409	1471	com/huawei/hms/scankit/p/e
    //   1394	1409	1467	java/lang/UnsatisfiedLinkError
    //   1394	1409	1463	java/lang/Exception
    //   1409	1419	1454	java/lang/IllegalArgumentException
    //   1409	1419	1445	java/lang/UnsupportedOperationException
    //   1409	1419	1440	com/huawei/hms/scankit/p/e
    //   1409	1419	1431	java/lang/UnsatisfiedLinkError
    //   1409	1419	1422	java/lang/Exception
    //   1619	1623	1868	java/lang/IllegalArgumentException
    //   1619	1623	1872	java/lang/UnsupportedOperationException
    //   1619	1623	1876	com/huawei/hms/scankit/p/e
    //   1619	1623	1880	java/lang/UnsatisfiedLinkError
    //   1619	1623	1884	java/lang/Exception
    //   1623	1628	1868	java/lang/IllegalArgumentException
    //   1623	1628	1872	java/lang/UnsupportedOperationException
    //   1623	1628	1876	com/huawei/hms/scankit/p/e
    //   1623	1628	1880	java/lang/UnsatisfiedLinkError
    //   1623	1628	1884	java/lang/Exception
    //   1628	1640	1868	java/lang/IllegalArgumentException
    //   1628	1640	1872	java/lang/UnsupportedOperationException
    //   1628	1640	1876	com/huawei/hms/scankit/p/e
    //   1628	1640	1880	java/lang/UnsatisfiedLinkError
    //   1628	1640	1884	java/lang/Exception
  }
  
  public static List<z> b(List<au> paramList, h paramh, List<List<f>> paramList1) {
    // Byte code:
    //   0: aload_2
    //   1: iconst_0
    //   2: invokeinterface get : (I)Ljava/lang/Object;
    //   7: checkcast java/util/List
    //   10: astore #7
    //   12: aload_2
    //   13: iconst_1
    //   14: invokeinterface get : (I)Ljava/lang/Object;
    //   19: checkcast java/util/List
    //   22: astore #8
    //   24: aload_2
    //   25: iconst_2
    //   26: invokeinterface get : (I)Ljava/lang/Object;
    //   31: checkcast java/util/List
    //   34: astore #10
    //   36: aload_2
    //   37: iconst_3
    //   38: invokeinterface get : (I)Ljava/lang/Object;
    //   43: checkcast java/util/List
    //   46: astore #11
    //   48: new java/util/ArrayList
    //   51: dup
    //   52: invokespecial <init> : ()V
    //   55: astore #9
    //   57: iconst_0
    //   58: istore #5
    //   60: iload #5
    //   62: aload_0
    //   63: invokeinterface size : ()I
    //   68: if_icmpge -> 370
    //   71: aload_1
    //   72: getfield a : Lcom/huawei/hms/scankit/p/p;
    //   75: invokevirtual a : ()V
    //   78: aload_0
    //   79: iload #5
    //   81: invokeinterface get : (I)Ljava/lang/Object;
    //   86: checkcast com/huawei/hms/scankit/p/au
    //   89: astore #12
    //   91: aload #12
    //   93: invokevirtual j : ()F
    //   96: fconst_0
    //   97: fcmpl
    //   98: iflt -> 106
    //   101: iconst_1
    //   102: istore_3
    //   103: goto -> 108
    //   106: iconst_0
    //   107: istore_3
    //   108: aload #12
    //   110: invokevirtual j : ()F
    //   113: ldc -1.0
    //   115: fcmpl
    //   116: ifne -> 125
    //   119: iconst_1
    //   120: istore #4
    //   122: goto -> 128
    //   125: iconst_0
    //   126: istore #4
    //   128: getstatic com/huawei/hms/scankit/p/cz.b : Z
    //   131: ifeq -> 170
    //   134: aload #12
    //   136: invokevirtual i : ()F
    //   139: fconst_1
    //   140: fcmpl
    //   141: ifne -> 149
    //   144: iconst_1
    //   145: istore_3
    //   146: goto -> 151
    //   149: iconst_0
    //   150: istore_3
    //   151: aload #12
    //   153: invokevirtual i : ()F
    //   156: fconst_2
    //   157: fcmpl
    //   158: ifne -> 167
    //   161: iconst_1
    //   162: istore #4
    //   164: goto -> 170
    //   167: iconst_0
    //   168: istore #4
    //   170: aload_1
    //   171: aload #12
    //   173: invokevirtual a : (Lcom/huawei/hms/scankit/p/au;)V
    //   176: aconst_null
    //   177: astore_2
    //   178: aload_2
    //   179: astore #6
    //   181: iload #4
    //   183: ifeq -> 209
    //   186: aload_2
    //   187: astore #6
    //   189: aload #7
    //   191: invokeinterface size : ()I
    //   196: ifle -> 209
    //   199: aload_1
    //   200: aload #7
    //   202: aload #12
    //   204: invokevirtual b : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   207: astore #6
    //   209: aload #6
    //   211: ifnull -> 225
    //   214: aload #6
    //   216: astore_2
    //   217: aload #6
    //   219: invokevirtual d : ()Ljava/lang/String;
    //   222: ifnonnull -> 254
    //   225: aload #6
    //   227: astore_2
    //   228: iload_3
    //   229: ifeq -> 254
    //   232: aload #6
    //   234: astore_2
    //   235: aload #10
    //   237: invokeinterface size : ()I
    //   242: ifle -> 254
    //   245: aload_1
    //   246: aload #10
    //   248: aload #12
    //   250: invokevirtual d : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   253: astore_2
    //   254: aload_2
    //   255: ifnull -> 268
    //   258: aload_2
    //   259: astore #6
    //   261: aload_2
    //   262: invokevirtual d : ()Ljava/lang/String;
    //   265: ifnonnull -> 298
    //   268: aload_2
    //   269: astore #6
    //   271: iload_3
    //   272: ifeq -> 298
    //   275: aload_2
    //   276: astore #6
    //   278: aload #8
    //   280: invokeinterface size : ()I
    //   285: ifle -> 298
    //   288: aload_1
    //   289: aload #8
    //   291: aload #12
    //   293: invokevirtual c : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   296: astore #6
    //   298: aload #6
    //   300: ifnull -> 314
    //   303: aload #6
    //   305: astore_2
    //   306: aload #6
    //   308: invokevirtual d : ()Ljava/lang/String;
    //   311: ifnonnull -> 344
    //   314: aload #6
    //   316: astore_2
    //   317: iload #4
    //   319: ifeq -> 344
    //   322: aload #6
    //   324: astore_2
    //   325: aload #11
    //   327: invokeinterface size : ()I
    //   332: ifle -> 344
    //   335: aload_1
    //   336: aload #11
    //   338: aload #12
    //   340: invokevirtual e : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   343: astore_2
    //   344: aload_2
    //   345: ifnull -> 364
    //   348: aload_2
    //   349: invokevirtual d : ()Ljava/lang/String;
    //   352: ifnull -> 364
    //   355: aload #9
    //   357: aload_2
    //   358: invokeinterface add : (Ljava/lang/Object;)Z
    //   363: pop
    //   364: iinc #5, 1
    //   367: goto -> 60
    //   370: aload #9
    //   372: invokeinterface size : ()I
    //   377: ifne -> 417
    //   380: aload #7
    //   382: invokeinterface size : ()I
    //   387: ifle -> 417
    //   390: aload_1
    //   391: aload #7
    //   393: invokevirtual b : (Ljava/util/List;)Lcom/huawei/hms/scankit/p/z;
    //   396: astore_0
    //   397: aload_0
    //   398: ifnull -> 417
    //   401: aload_0
    //   402: invokevirtual d : ()Ljava/lang/String;
    //   405: ifnull -> 417
    //   408: aload #9
    //   410: aload_0
    //   411: invokeinterface add : (Ljava/lang/Object;)Z
    //   416: pop
    //   417: aload #9
    //   419: areturn
  }
  
  public static z[] b(Bitmap paramBitmap, s params) {
    params.a = paramBitmap.getWidth();
    params.b = paramBitmap.getHeight();
    int[] arrayOfInt = new int[params.a * params.b];
    paramBitmap.getPixels(arrayOfInt, 0, params.a, 0, 0, params.a, params.b);
    return b((new v(params.a, params.b, arrayOfInt)).a(), params);
  }
  
  public static z[] b(byte[] paramArrayOfbyte, s params) {
    // Byte code:
    //   0: new java/util/ArrayList
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: astore_3
    //   8: invokestatic a : ()V
    //   11: aload_1
    //   12: getfield e : Z
    //   15: putstatic com/huawei/hms/scankit/p/cz.c : Z
    //   18: iconst_1
    //   19: invokestatic a : (I)V
    //   22: aload_1
    //   23: getfield a : I
    //   26: bipush #30
    //   28: if_icmplt -> 354
    //   31: aload_1
    //   32: getfield b : I
    //   35: bipush #30
    //   37: if_icmplt -> 354
    //   40: aload_1
    //   41: getfield c : I
    //   44: invokestatic a : (I)Ljava/util/List;
    //   47: astore #8
    //   49: aload #8
    //   51: iconst_0
    //   52: invokeinterface get : (I)Ljava/lang/Object;
    //   57: checkcast java/util/List
    //   60: astore #7
    //   62: aload #8
    //   64: iconst_1
    //   65: invokeinterface get : (I)Ljava/lang/Object;
    //   70: checkcast java/util/List
    //   73: astore_2
    //   74: aload #8
    //   76: iconst_2
    //   77: invokeinterface get : (I)Ljava/lang/Object;
    //   82: checkcast java/util/List
    //   85: astore #6
    //   87: aload #8
    //   89: iconst_3
    //   90: invokeinterface get : (I)Ljava/lang/Object;
    //   95: checkcast java/util/List
    //   98: astore #4
    //   100: aload_0
    //   101: ifnull -> 349
    //   104: aload_0
    //   105: arraylength
    //   106: aload_1
    //   107: getfield a : I
    //   110: aload_1
    //   111: getfield b : I
    //   114: imul
    //   115: if_icmpge -> 121
    //   118: goto -> 349
    //   121: aload_0
    //   122: aload_1
    //   123: invokestatic c : ([BLcom/huawei/hms/scankit/s;)Lcom/huawei/hms/scankit/p/q;
    //   126: astore_0
    //   127: new com/huawei/hms/scankit/h
    //   130: astore #5
    //   132: aload #5
    //   134: aload_0
    //   135: invokespecial <init> : (Lcom/huawei/hms/scankit/p/q;)V
    //   138: aload #5
    //   140: iconst_1
    //   141: getstatic com/huawei/hms/scankit/p/cz.h : Z
    //   144: invokevirtual a : (IZ)Ljava/util/List;
    //   147: astore_0
    //   148: aload_0
    //   149: invokeinterface size : ()I
    //   154: ifle -> 169
    //   157: aload_0
    //   158: aload #5
    //   160: aload #8
    //   162: invokestatic b : (Ljava/util/List;Lcom/huawei/hms/scankit/h;Ljava/util/List;)Ljava/util/List;
    //   165: astore_0
    //   166: goto -> 415
    //   169: getstatic com/huawei/hms/scankit/p/cz.c : Z
    //   172: ifne -> 183
    //   175: aload_3
    //   176: astore_0
    //   177: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   180: ifne -> 415
    //   183: aload #7
    //   185: invokeinterface size : ()I
    //   190: ifle -> 205
    //   193: aload #5
    //   195: aload #7
    //   197: aconst_null
    //   198: invokevirtual b : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   201: astore_1
    //   202: goto -> 207
    //   205: aconst_null
    //   206: astore_1
    //   207: aload_1
    //   208: ifnull -> 220
    //   211: aload_1
    //   212: astore_0
    //   213: aload_1
    //   214: invokevirtual d : ()Ljava/lang/String;
    //   217: ifnonnull -> 241
    //   220: aload_1
    //   221: astore_0
    //   222: aload #6
    //   224: invokeinterface size : ()I
    //   229: ifle -> 241
    //   232: aload #5
    //   234: aload #6
    //   236: aconst_null
    //   237: invokevirtual d : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   240: astore_0
    //   241: aload_0
    //   242: ifnull -> 254
    //   245: aload_0
    //   246: astore_1
    //   247: aload_0
    //   248: invokevirtual d : ()Ljava/lang/String;
    //   251: ifnonnull -> 287
    //   254: aload_0
    //   255: astore_1
    //   256: aload_2
    //   257: invokeinterface size : ()I
    //   262: ifle -> 287
    //   265: getstatic com/huawei/hms/scankit/p/cz.a : Z
    //   268: ifeq -> 279
    //   271: aload_0
    //   272: astore_1
    //   273: getstatic com/huawei/hms/scankit/p/cz.c : Z
    //   276: ifeq -> 287
    //   279: aload #5
    //   281: aload_2
    //   282: aconst_null
    //   283: invokevirtual c : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   286: astore_1
    //   287: aload_1
    //   288: ifnull -> 300
    //   291: aload_1
    //   292: astore_2
    //   293: aload_1
    //   294: invokevirtual d : ()Ljava/lang/String;
    //   297: ifnonnull -> 321
    //   300: aload_1
    //   301: astore_2
    //   302: aload #4
    //   304: invokeinterface size : ()I
    //   309: ifle -> 321
    //   312: aload #5
    //   314: aload #4
    //   316: aconst_null
    //   317: invokevirtual e : (Ljava/util/List;Lcom/huawei/hms/scankit/p/au;)Lcom/huawei/hms/scankit/p/z;
    //   320: astore_2
    //   321: aload_3
    //   322: astore_0
    //   323: aload_2
    //   324: ifnull -> 415
    //   327: aload_3
    //   328: astore_0
    //   329: aload_2
    //   330: invokevirtual d : ()Ljava/lang/String;
    //   333: ifnull -> 415
    //   336: aload_3
    //   337: aload_2
    //   338: invokeinterface add : (Ljava/lang/Object;)Z
    //   343: pop
    //   344: aload_3
    //   345: astore_0
    //   346: goto -> 415
    //   349: iconst_0
    //   350: anewarray com/huawei/hms/scankit/p/z
    //   353: areturn
    //   354: new java/lang/IllegalArgumentException
    //   357: astore_0
    //   358: aload_0
    //   359: ldc 'width or Height is Illeagle'
    //   361: invokespecial <init> : (Ljava/lang/String;)V
    //   364: aload_0
    //   365: athrow
    //   366: astore_0
    //   367: ldc 'exception'
    //   369: ldc 'Exception'
    //   371: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   374: aload_3
    //   375: astore_0
    //   376: goto -> 415
    //   379: astore_0
    //   380: ldc 'exception'
    //   382: ldc 'UnsatisfiedLinkError'
    //   384: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   387: aload_3
    //   388: astore_0
    //   389: goto -> 415
    //   392: astore_0
    //   393: ldc 'exception'
    //   395: ldc 'UnsupportedArgumentException'
    //   397: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   400: aload_3
    //   401: astore_0
    //   402: goto -> 415
    //   405: astore_0
    //   406: ldc 'exception'
    //   408: ldc 'IllegalArgumentException'
    //   410: invokestatic d : (Ljava/lang/String;Ljava/lang/String;)V
    //   413: aload_3
    //   414: astore_0
    //   415: aload_0
    //   416: invokestatic a : (Ljava/util/List;)Ljava/util/List;
    //   419: astore_0
    //   420: aload_0
    //   421: invokeinterface size : ()I
    //   426: ifle -> 443
    //   429: aload_0
    //   430: iconst_0
    //   431: anewarray com/huawei/hms/scankit/p/z
    //   434: invokeinterface toArray : ([Ljava/lang/Object;)[Ljava/lang/Object;
    //   439: checkcast [Lcom/huawei/hms/scankit/p/z;
    //   442: areturn
    //   443: iconst_0
    //   444: anewarray com/huawei/hms/scankit/p/z
    //   447: areturn
    // Exception table:
    //   from	to	target	type
    //   22	100	405	java/lang/IllegalArgumentException
    //   22	100	392	java/lang/UnsupportedOperationException
    //   22	100	379	java/lang/UnsatisfiedLinkError
    //   22	100	366	java/lang/Exception
    //   104	118	405	java/lang/IllegalArgumentException
    //   104	118	392	java/lang/UnsupportedOperationException
    //   104	118	379	java/lang/UnsatisfiedLinkError
    //   104	118	366	java/lang/Exception
    //   121	166	405	java/lang/IllegalArgumentException
    //   121	166	392	java/lang/UnsupportedOperationException
    //   121	166	379	java/lang/UnsatisfiedLinkError
    //   121	166	366	java/lang/Exception
    //   169	175	405	java/lang/IllegalArgumentException
    //   169	175	392	java/lang/UnsupportedOperationException
    //   169	175	379	java/lang/UnsatisfiedLinkError
    //   169	175	366	java/lang/Exception
    //   177	183	405	java/lang/IllegalArgumentException
    //   177	183	392	java/lang/UnsupportedOperationException
    //   177	183	379	java/lang/UnsatisfiedLinkError
    //   177	183	366	java/lang/Exception
    //   183	202	405	java/lang/IllegalArgumentException
    //   183	202	392	java/lang/UnsupportedOperationException
    //   183	202	379	java/lang/UnsatisfiedLinkError
    //   183	202	366	java/lang/Exception
    //   213	220	405	java/lang/IllegalArgumentException
    //   213	220	392	java/lang/UnsupportedOperationException
    //   213	220	379	java/lang/UnsatisfiedLinkError
    //   213	220	366	java/lang/Exception
    //   222	241	405	java/lang/IllegalArgumentException
    //   222	241	392	java/lang/UnsupportedOperationException
    //   222	241	379	java/lang/UnsatisfiedLinkError
    //   222	241	366	java/lang/Exception
    //   247	254	405	java/lang/IllegalArgumentException
    //   247	254	392	java/lang/UnsupportedOperationException
    //   247	254	379	java/lang/UnsatisfiedLinkError
    //   247	254	366	java/lang/Exception
    //   256	271	405	java/lang/IllegalArgumentException
    //   256	271	392	java/lang/UnsupportedOperationException
    //   256	271	379	java/lang/UnsatisfiedLinkError
    //   256	271	366	java/lang/Exception
    //   273	279	405	java/lang/IllegalArgumentException
    //   273	279	392	java/lang/UnsupportedOperationException
    //   273	279	379	java/lang/UnsatisfiedLinkError
    //   273	279	366	java/lang/Exception
    //   279	287	405	java/lang/IllegalArgumentException
    //   279	287	392	java/lang/UnsupportedOperationException
    //   279	287	379	java/lang/UnsatisfiedLinkError
    //   279	287	366	java/lang/Exception
    //   293	300	405	java/lang/IllegalArgumentException
    //   293	300	392	java/lang/UnsupportedOperationException
    //   293	300	379	java/lang/UnsatisfiedLinkError
    //   293	300	366	java/lang/Exception
    //   302	321	405	java/lang/IllegalArgumentException
    //   302	321	392	java/lang/UnsupportedOperationException
    //   302	321	379	java/lang/UnsatisfiedLinkError
    //   302	321	366	java/lang/Exception
    //   329	344	405	java/lang/IllegalArgumentException
    //   329	344	392	java/lang/UnsupportedOperationException
    //   329	344	379	java/lang/UnsatisfiedLinkError
    //   329	344	366	java/lang/Exception
    //   349	354	405	java/lang/IllegalArgumentException
    //   349	354	392	java/lang/UnsupportedOperationException
    //   349	354	379	java/lang/UnsatisfiedLinkError
    //   349	354	366	java/lang/Exception
    //   354	366	405	java/lang/IllegalArgumentException
    //   354	366	392	java/lang/UnsupportedOperationException
    //   354	366	379	java/lang/UnsatisfiedLinkError
    //   354	366	366	java/lang/Exception
  }
  
  private static q c(byte[] paramArrayOfbyte, s params) {
    u u;
    int i = params.a;
    int j = params.b;
    if (params.d) {
      byte[] arrayOfByte = new byte[i * j];
      for (byte b = 0; b < j; b++) {
        for (byte b1 = 0; b1 < i; b1++)
          arrayOfByte[b1 * j + j - b - 1] = paramArrayOfbyte[b * i + b1]; 
      } 
      params.a = j;
      params.b = i;
      u = new u(arrayOfByte, j, i, 0, 0, j, i, false);
    } else {
      u = new u((byte[])u, i, j, 0, 0, i, j, false);
    } 
    return (q)u;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\g.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */