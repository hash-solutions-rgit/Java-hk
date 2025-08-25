package com.huawei.hianalytics.mn.no.rs;

import android.text.TextUtils;
import com.huawei.hianalytics.mn.no.b.pq;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.StrictHostnameVerifier;

public abstract class no {
  public static op mn(String paramString, byte[] paramArrayOfbyte, Map<String, String> paramMap) {
    return mn(paramString, paramArrayOfbyte, paramMap, "POST");
  }
  
  public static op mn(String paramString1, byte[] paramArrayOfbyte, Map<String, String> paramMap, String paramString2) {
    // Byte code:
    //   0: aload_0
    //   1: invokestatic isEmpty : (Ljava/lang/CharSequence;)Z
    //   4: ifeq -> 19
    //   7: new com/huawei/hianalytics/mn/no/rs/op
    //   10: dup
    //   11: bipush #-100
    //   13: ldc ''
    //   15: invokespecial <init> : (ILjava/lang/String;)V
    //   18: areturn
    //   19: bipush #-102
    //   21: istore #4
    //   23: aconst_null
    //   24: astore #16
    //   26: aconst_null
    //   27: astore #15
    //   29: aconst_null
    //   30: astore #20
    //   32: aconst_null
    //   33: astore #14
    //   35: aconst_null
    //   36: astore #18
    //   38: aconst_null
    //   39: astore #19
    //   41: aconst_null
    //   42: astore #21
    //   44: aconst_null
    //   45: astore #11
    //   47: aconst_null
    //   48: astore #17
    //   50: aload_0
    //   51: aload_1
    //   52: arraylength
    //   53: aload_2
    //   54: aload_3
    //   55: invokestatic mn : (Ljava/lang/String;ILjava/util/Map;Ljava/lang/String;)Ljava/net/HttpURLConnection;
    //   58: astore_0
    //   59: aload_0
    //   60: ifnonnull -> 93
    //   63: new com/huawei/hianalytics/mn/no/rs/op
    //   66: dup
    //   67: bipush #-101
    //   69: ldc ''
    //   71: invokespecial <init> : (ILjava/lang/String;)V
    //   74: astore_1
    //   75: aconst_null
    //   76: invokestatic mn : (Ljava/io/Closeable;)V
    //   79: aconst_null
    //   80: invokestatic mn : (Ljava/io/Closeable;)V
    //   83: aload_0
    //   84: ifnull -> 91
    //   87: aload_0
    //   88: invokestatic mn : (Ljava/net/HttpURLConnection;)V
    //   91: aload_1
    //   92: areturn
    //   93: aload_0
    //   94: invokevirtual getOutputStream : ()Ljava/io/OutputStream;
    //   97: astore_2
    //   98: aload #21
    //   100: astore_3
    //   101: aload_0
    //   102: astore #11
    //   104: aload_2
    //   105: astore #12
    //   107: new java/io/BufferedOutputStream
    //   110: astore #13
    //   112: aload #21
    //   114: astore_3
    //   115: aload_0
    //   116: astore #11
    //   118: aload_2
    //   119: astore #12
    //   121: aload #13
    //   123: aload_2
    //   124: invokespecial <init> : (Ljava/io/OutputStream;)V
    //   127: iload #4
    //   129: istore #9
    //   131: iload #4
    //   133: istore #5
    //   135: iload #4
    //   137: istore #6
    //   139: iload #4
    //   141: istore #7
    //   143: iload #4
    //   145: istore #10
    //   147: iload #4
    //   149: istore #8
    //   151: aload #13
    //   153: aload_1
    //   154: invokevirtual write : ([B)V
    //   157: iload #4
    //   159: istore #9
    //   161: iload #4
    //   163: istore #5
    //   165: iload #4
    //   167: istore #6
    //   169: iload #4
    //   171: istore #7
    //   173: iload #4
    //   175: istore #10
    //   177: iload #4
    //   179: istore #8
    //   181: aload #13
    //   183: invokevirtual flush : ()V
    //   186: iload #4
    //   188: istore #9
    //   190: iload #4
    //   192: istore #5
    //   194: iload #4
    //   196: istore #6
    //   198: iload #4
    //   200: istore #7
    //   202: iload #4
    //   204: istore #10
    //   206: iload #4
    //   208: istore #8
    //   210: aload_0
    //   211: invokevirtual getResponseCode : ()I
    //   214: istore #4
    //   216: iload #4
    //   218: istore #9
    //   220: iload #4
    //   222: istore #5
    //   224: iload #4
    //   226: istore #6
    //   228: iload #4
    //   230: istore #7
    //   232: iload #4
    //   234: istore #10
    //   236: iload #4
    //   238: istore #8
    //   240: new com/huawei/hianalytics/mn/no/rs/op
    //   243: dup
    //   244: iload #4
    //   246: aload_0
    //   247: invokestatic no : (Ljava/net/HttpURLConnection;)Ljava/lang/String;
    //   250: invokespecial <init> : (ILjava/lang/String;)V
    //   253: astore_1
    //   254: aload #13
    //   256: invokestatic mn : (Ljava/io/Closeable;)V
    //   259: aload_2
    //   260: invokestatic mn : (Ljava/io/Closeable;)V
    //   263: aload_0
    //   264: ifnull -> 271
    //   267: aload_0
    //   268: invokestatic mn : (Ljava/net/HttpURLConnection;)V
    //   271: aload_1
    //   272: areturn
    //   273: astore_1
    //   274: aload #13
    //   276: astore_3
    //   277: aload_0
    //   278: astore #11
    //   280: aload_1
    //   281: astore_0
    //   282: goto -> 894
    //   285: astore_1
    //   286: aload #13
    //   288: astore_1
    //   289: iload #9
    //   291: istore #4
    //   293: goto -> 457
    //   296: astore_1
    //   297: aload #13
    //   299: astore_1
    //   300: iload #5
    //   302: istore #4
    //   304: goto -> 520
    //   307: astore_1
    //   308: aload #13
    //   310: astore_1
    //   311: iload #6
    //   313: istore #4
    //   315: goto -> 583
    //   318: astore_1
    //   319: aload #13
    //   321: astore_1
    //   322: iload #7
    //   324: istore #4
    //   326: goto -> 646
    //   329: astore_1
    //   330: aload #13
    //   332: astore_1
    //   333: iload #10
    //   335: istore #4
    //   337: goto -> 709
    //   340: astore_1
    //   341: aload #13
    //   343: astore_1
    //   344: iload #8
    //   346: istore #4
    //   348: goto -> 772
    //   351: astore_1
    //   352: aload #13
    //   354: astore_1
    //   355: goto -> 835
    //   358: astore_1
    //   359: aconst_null
    //   360: astore_2
    //   361: aload #11
    //   363: astore_3
    //   364: aload_0
    //   365: astore #11
    //   367: aload_1
    //   368: astore_0
    //   369: goto -> 894
    //   372: astore_1
    //   373: aconst_null
    //   374: astore_2
    //   375: aload #17
    //   377: astore_1
    //   378: goto -> 457
    //   381: astore_1
    //   382: aconst_null
    //   383: astore_2
    //   384: aload #16
    //   386: astore_1
    //   387: goto -> 520
    //   390: astore_1
    //   391: aconst_null
    //   392: astore_2
    //   393: aload #15
    //   395: astore_1
    //   396: goto -> 583
    //   399: astore_1
    //   400: aconst_null
    //   401: astore_2
    //   402: aload #20
    //   404: astore_1
    //   405: goto -> 646
    //   408: astore_1
    //   409: aconst_null
    //   410: astore_2
    //   411: aload #14
    //   413: astore_1
    //   414: goto -> 709
    //   417: astore_1
    //   418: aconst_null
    //   419: astore_2
    //   420: aload #18
    //   422: astore_1
    //   423: goto -> 772
    //   426: astore_1
    //   427: aconst_null
    //   428: astore_2
    //   429: aload #19
    //   431: astore_1
    //   432: goto -> 835
    //   435: astore_0
    //   436: aconst_null
    //   437: astore_1
    //   438: aconst_null
    //   439: astore_2
    //   440: aload #11
    //   442: astore_3
    //   443: aload_1
    //   444: astore #11
    //   446: goto -> 894
    //   449: astore_0
    //   450: aconst_null
    //   451: astore_0
    //   452: aconst_null
    //   453: astore_2
    //   454: aload #17
    //   456: astore_1
    //   457: aload_1
    //   458: astore_3
    //   459: aload_0
    //   460: astore #11
    //   462: aload_2
    //   463: astore #12
    //   465: ldc 'HttpClient'
    //   467: ldc 'events PostRequest(byte[]): IOException occurred.'
    //   469: invokestatic op : (Ljava/lang/String;Ljava/lang/String;)V
    //   472: aload_1
    //   473: astore_3
    //   474: aload_0
    //   475: astore #11
    //   477: aload_2
    //   478: astore #12
    //   480: new com/huawei/hianalytics/mn/no/rs/op
    //   483: dup
    //   484: iload #4
    //   486: ldc ''
    //   488: invokespecial <init> : (ILjava/lang/String;)V
    //   491: astore #13
    //   493: aload_1
    //   494: invokestatic mn : (Ljava/io/Closeable;)V
    //   497: aload_2
    //   498: invokestatic mn : (Ljava/io/Closeable;)V
    //   501: aload_0
    //   502: ifnull -> 509
    //   505: aload_0
    //   506: invokestatic mn : (Ljava/net/HttpURLConnection;)V
    //   509: aload #13
    //   511: areturn
    //   512: astore_0
    //   513: aconst_null
    //   514: astore_0
    //   515: aconst_null
    //   516: astore_2
    //   517: aload #16
    //   519: astore_1
    //   520: aload_1
    //   521: astore_3
    //   522: aload_0
    //   523: astore #11
    //   525: aload_2
    //   526: astore #12
    //   528: ldc 'HttpClient'
    //   530: ldc 'No address associated with hostname or No network'
    //   532: invokestatic op : (Ljava/lang/String;Ljava/lang/String;)V
    //   535: aload_1
    //   536: astore_3
    //   537: aload_0
    //   538: astore #11
    //   540: aload_2
    //   541: astore #12
    //   543: new com/huawei/hianalytics/mn/no/rs/op
    //   546: dup
    //   547: iload #4
    //   549: ldc ''
    //   551: invokespecial <init> : (ILjava/lang/String;)V
    //   554: astore #13
    //   556: aload_1
    //   557: invokestatic mn : (Ljava/io/Closeable;)V
    //   560: aload_2
    //   561: invokestatic mn : (Ljava/io/Closeable;)V
    //   564: aload_0
    //   565: ifnull -> 572
    //   568: aload_0
    //   569: invokestatic mn : (Ljava/net/HttpURLConnection;)V
    //   572: aload #13
    //   574: areturn
    //   575: astore_0
    //   576: aconst_null
    //   577: astore_0
    //   578: aconst_null
    //   579: astore_2
    //   580: aload #15
    //   582: astore_1
    //   583: aload_1
    //   584: astore_3
    //   585: aload_0
    //   586: astore #11
    //   588: aload_2
    //   589: astore #12
    //   591: ldc 'HttpClient'
    //   593: ldc 'Network is unreachable or Connection refused'
    //   595: invokestatic op : (Ljava/lang/String;Ljava/lang/String;)V
    //   598: aload_1
    //   599: astore_3
    //   600: aload_0
    //   601: astore #11
    //   603: aload_2
    //   604: astore #12
    //   606: new com/huawei/hianalytics/mn/no/rs/op
    //   609: dup
    //   610: iload #4
    //   612: ldc ''
    //   614: invokespecial <init> : (ILjava/lang/String;)V
    //   617: astore #13
    //   619: aload_1
    //   620: invokestatic mn : (Ljava/io/Closeable;)V
    //   623: aload_2
    //   624: invokestatic mn : (Ljava/io/Closeable;)V
    //   627: aload_0
    //   628: ifnull -> 635
    //   631: aload_0
    //   632: invokestatic mn : (Ljava/net/HttpURLConnection;)V
    //   635: aload #13
    //   637: areturn
    //   638: astore_0
    //   639: aconst_null
    //   640: astore_0
    //   641: aconst_null
    //   642: astore_2
    //   643: aload #20
    //   645: astore_1
    //   646: aload_1
    //   647: astore_3
    //   648: aload_0
    //   649: astore #11
    //   651: aload_2
    //   652: astore #12
    //   654: ldc 'HttpClient'
    //   656: ldc 'Chain validation failed,Certificate expired'
    //   658: invokestatic op : (Ljava/lang/String;Ljava/lang/String;)V
    //   661: aload_1
    //   662: astore_3
    //   663: aload_0
    //   664: astore #11
    //   666: aload_2
    //   667: astore #12
    //   669: new com/huawei/hianalytics/mn/no/rs/op
    //   672: dup
    //   673: iload #4
    //   675: ldc ''
    //   677: invokespecial <init> : (ILjava/lang/String;)V
    //   680: astore #13
    //   682: aload_1
    //   683: invokestatic mn : (Ljava/io/Closeable;)V
    //   686: aload_2
    //   687: invokestatic mn : (Ljava/io/Closeable;)V
    //   690: aload_0
    //   691: ifnull -> 698
    //   694: aload_0
    //   695: invokestatic mn : (Ljava/net/HttpURLConnection;)V
    //   698: aload #13
    //   700: areturn
    //   701: astore_0
    //   702: aconst_null
    //   703: astore_0
    //   704: aconst_null
    //   705: astore_2
    //   706: aload #14
    //   708: astore_1
    //   709: aload_1
    //   710: astore_3
    //   711: aload_0
    //   712: astore #11
    //   714: aload_2
    //   715: astore #12
    //   717: ldc 'HttpClient'
    //   719: ldc 'Certificate has not been verified,Request is restricted!'
    //   721: invokestatic op : (Ljava/lang/String;Ljava/lang/String;)V
    //   724: aload_1
    //   725: astore_3
    //   726: aload_0
    //   727: astore #11
    //   729: aload_2
    //   730: astore #12
    //   732: new com/huawei/hianalytics/mn/no/rs/op
    //   735: dup
    //   736: iload #4
    //   738: ldc ''
    //   740: invokespecial <init> : (ILjava/lang/String;)V
    //   743: astore #13
    //   745: aload_1
    //   746: invokestatic mn : (Ljava/io/Closeable;)V
    //   749: aload_2
    //   750: invokestatic mn : (Ljava/io/Closeable;)V
    //   753: aload_0
    //   754: ifnull -> 761
    //   757: aload_0
    //   758: invokestatic mn : (Ljava/net/HttpURLConnection;)V
    //   761: aload #13
    //   763: areturn
    //   764: astore_0
    //   765: aconst_null
    //   766: astore_0
    //   767: aconst_null
    //   768: astore_2
    //   769: aload #18
    //   771: astore_1
    //   772: aload_1
    //   773: astore_3
    //   774: aload_0
    //   775: astore #11
    //   777: aload_2
    //   778: astore #12
    //   780: ldc 'HttpClient'
    //   782: ldc 'SecurityException with HttpClient. Please check INTERNET permission.'
    //   784: invokestatic op : (Ljava/lang/String;Ljava/lang/String;)V
    //   787: aload_1
    //   788: astore_3
    //   789: aload_0
    //   790: astore #11
    //   792: aload_2
    //   793: astore #12
    //   795: new com/huawei/hianalytics/mn/no/rs/op
    //   798: dup
    //   799: iload #4
    //   801: ldc ''
    //   803: invokespecial <init> : (ILjava/lang/String;)V
    //   806: astore #13
    //   808: aload_1
    //   809: invokestatic mn : (Ljava/io/Closeable;)V
    //   812: aload_2
    //   813: invokestatic mn : (Ljava/io/Closeable;)V
    //   816: aload_0
    //   817: ifnull -> 824
    //   820: aload_0
    //   821: invokestatic mn : (Ljava/net/HttpURLConnection;)V
    //   824: aload #13
    //   826: areturn
    //   827: astore_0
    //   828: aconst_null
    //   829: astore_0
    //   830: aconst_null
    //   831: astore_2
    //   832: aload #19
    //   834: astore_1
    //   835: aload_1
    //   836: astore_3
    //   837: aload_0
    //   838: astore #11
    //   840: aload_2
    //   841: astore #12
    //   843: ldc 'HttpClient'
    //   845: ldc 'PostRequest(byte[]): No ssl socket factory set!'
    //   847: invokestatic op : (Ljava/lang/String;Ljava/lang/String;)V
    //   850: aload_1
    //   851: astore_3
    //   852: aload_0
    //   853: astore #11
    //   855: aload_2
    //   856: astore #12
    //   858: new com/huawei/hianalytics/mn/no/rs/op
    //   861: dup
    //   862: bipush #-101
    //   864: ldc ''
    //   866: invokespecial <init> : (ILjava/lang/String;)V
    //   869: astore #13
    //   871: aload_1
    //   872: invokestatic mn : (Ljava/io/Closeable;)V
    //   875: aload_2
    //   876: invokestatic mn : (Ljava/io/Closeable;)V
    //   879: aload_0
    //   880: ifnull -> 887
    //   883: aload_0
    //   884: invokestatic mn : (Ljava/net/HttpURLConnection;)V
    //   887: aload #13
    //   889: areturn
    //   890: astore_0
    //   891: aload #12
    //   893: astore_2
    //   894: aload_3
    //   895: invokestatic mn : (Ljava/io/Closeable;)V
    //   898: aload_2
    //   899: invokestatic mn : (Ljava/io/Closeable;)V
    //   902: aload #11
    //   904: ifnull -> 912
    //   907: aload #11
    //   909: invokestatic mn : (Ljava/net/HttpURLConnection;)V
    //   912: aload_0
    //   913: athrow
    //   914: astore_1
    //   915: aload #19
    //   917: astore_1
    //   918: goto -> 835
    //   921: astore_1
    //   922: aload #18
    //   924: astore_1
    //   925: goto -> 772
    //   928: astore_1
    //   929: aload #14
    //   931: astore_1
    //   932: goto -> 709
    //   935: astore_1
    //   936: aload #20
    //   938: astore_1
    //   939: goto -> 646
    //   942: astore_1
    //   943: aload #15
    //   945: astore_1
    //   946: goto -> 583
    //   949: astore_1
    //   950: aload #16
    //   952: astore_1
    //   953: goto -> 520
    //   956: astore_1
    //   957: aload #17
    //   959: astore_1
    //   960: goto -> 457
    // Exception table:
    //   from	to	target	type
    //   50	59	827	com/huawei/hianalytics/mn/no/rs/no$mn
    //   50	59	764	java/lang/SecurityException
    //   50	59	701	javax/net/ssl/SSLPeerUnverifiedException
    //   50	59	638	javax/net/ssl/SSLHandshakeException
    //   50	59	575	java/net/ConnectException
    //   50	59	512	java/net/UnknownHostException
    //   50	59	449	java/io/IOException
    //   50	59	435	finally
    //   63	75	426	com/huawei/hianalytics/mn/no/rs/no$mn
    //   63	75	417	java/lang/SecurityException
    //   63	75	408	javax/net/ssl/SSLPeerUnverifiedException
    //   63	75	399	javax/net/ssl/SSLHandshakeException
    //   63	75	390	java/net/ConnectException
    //   63	75	381	java/net/UnknownHostException
    //   63	75	372	java/io/IOException
    //   63	75	358	finally
    //   93	98	426	com/huawei/hianalytics/mn/no/rs/no$mn
    //   93	98	417	java/lang/SecurityException
    //   93	98	408	javax/net/ssl/SSLPeerUnverifiedException
    //   93	98	399	javax/net/ssl/SSLHandshakeException
    //   93	98	390	java/net/ConnectException
    //   93	98	381	java/net/UnknownHostException
    //   93	98	372	java/io/IOException
    //   93	98	358	finally
    //   107	112	914	com/huawei/hianalytics/mn/no/rs/no$mn
    //   107	112	921	java/lang/SecurityException
    //   107	112	928	javax/net/ssl/SSLPeerUnverifiedException
    //   107	112	935	javax/net/ssl/SSLHandshakeException
    //   107	112	942	java/net/ConnectException
    //   107	112	949	java/net/UnknownHostException
    //   107	112	956	java/io/IOException
    //   107	112	890	finally
    //   121	127	914	com/huawei/hianalytics/mn/no/rs/no$mn
    //   121	127	921	java/lang/SecurityException
    //   121	127	928	javax/net/ssl/SSLPeerUnverifiedException
    //   121	127	935	javax/net/ssl/SSLHandshakeException
    //   121	127	942	java/net/ConnectException
    //   121	127	949	java/net/UnknownHostException
    //   121	127	956	java/io/IOException
    //   121	127	890	finally
    //   151	157	351	com/huawei/hianalytics/mn/no/rs/no$mn
    //   151	157	340	java/lang/SecurityException
    //   151	157	329	javax/net/ssl/SSLPeerUnverifiedException
    //   151	157	318	javax/net/ssl/SSLHandshakeException
    //   151	157	307	java/net/ConnectException
    //   151	157	296	java/net/UnknownHostException
    //   151	157	285	java/io/IOException
    //   151	157	273	finally
    //   181	186	351	com/huawei/hianalytics/mn/no/rs/no$mn
    //   181	186	340	java/lang/SecurityException
    //   181	186	329	javax/net/ssl/SSLPeerUnverifiedException
    //   181	186	318	javax/net/ssl/SSLHandshakeException
    //   181	186	307	java/net/ConnectException
    //   181	186	296	java/net/UnknownHostException
    //   181	186	285	java/io/IOException
    //   181	186	273	finally
    //   210	216	351	com/huawei/hianalytics/mn/no/rs/no$mn
    //   210	216	340	java/lang/SecurityException
    //   210	216	329	javax/net/ssl/SSLPeerUnverifiedException
    //   210	216	318	javax/net/ssl/SSLHandshakeException
    //   210	216	307	java/net/ConnectException
    //   210	216	296	java/net/UnknownHostException
    //   210	216	285	java/io/IOException
    //   210	216	273	finally
    //   240	254	351	com/huawei/hianalytics/mn/no/rs/no$mn
    //   240	254	340	java/lang/SecurityException
    //   240	254	329	javax/net/ssl/SSLPeerUnverifiedException
    //   240	254	318	javax/net/ssl/SSLHandshakeException
    //   240	254	307	java/net/ConnectException
    //   240	254	296	java/net/UnknownHostException
    //   240	254	285	java/io/IOException
    //   240	254	273	finally
    //   465	472	890	finally
    //   480	493	890	finally
    //   528	535	890	finally
    //   543	556	890	finally
    //   591	598	890	finally
    //   606	619	890	finally
    //   654	661	890	finally
    //   669	682	890	finally
    //   717	724	890	finally
    //   732	745	890	finally
    //   780	787	890	finally
    //   795	808	890	finally
    //   843	850	890	finally
    //   858	871	890	finally
  }
  
  private static HttpURLConnection mn(String paramString1, int paramInt, Map<String, String> paramMap, String paramString2) {
    if (TextUtils.isEmpty(paramString1)) {
      com.huawei.hianalytics.mn.no.qr.mn.pq("HttpClient", "CreateConnection: invalid urlPath.");
      return null;
    } 
    HttpURLConnection httpURLConnection = (HttpURLConnection)(new URL(paramString1)).openConnection();
    mn(httpURLConnection);
    httpURLConnection.setRequestMethod(paramString2);
    httpURLConnection.setConnectTimeout(15000);
    httpURLConnection.setReadTimeout(15000);
    httpURLConnection.setDoOutput(true);
    httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
    httpURLConnection.setRequestProperty("Content-Length", String.valueOf(paramInt));
    httpURLConnection.setRequestProperty("Connection", "close");
    if (paramMap != null && paramMap.size() > 0)
      for (Map.Entry<String, String> entry : paramMap.entrySet()) {
        String str = (String)entry.getKey();
        if (str != null && !TextUtils.isEmpty(str))
          httpURLConnection.setRequestProperty(str, (String)entry.getValue()); 
      }  
    return httpURLConnection;
  }
  
  private static void mn(HttpURLConnection paramHttpURLConnection) {
    if (paramHttpURLConnection instanceof javax.net.ssl.HttpsURLConnection) {
      paramHttpURLConnection = paramHttpURLConnection;
      SocketFactory socketFactory = mn.mn(com.huawei.hianalytics.mn.mn.no.a());
      if (socketFactory != null && socketFactory instanceof SSLSocketFactory) {
        paramHttpURLConnection.setSSLSocketFactory((SSLSocketFactory)socketFactory);
        paramHttpURLConnection.setHostnameVerifier((HostnameVerifier)new StrictHostnameVerifier());
        return;
      } 
      throw new mn("No ssl socket factory set");
    } 
  }
  
  private static String no(HttpURLConnection paramHttpURLConnection) {
    InputStream inputStream2 = null;
    InputStream inputStream1 = null;
    try {
      InputStream inputStream = paramHttpURLConnection.getInputStream();
      inputStream1 = inputStream;
      inputStream2 = inputStream;
      String str = pq.mn(inputStream);
      pq.mn(inputStream);
      return str;
    } catch (IOException iOException) {
      inputStream1 = inputStream2;
      com.huawei.hianalytics.mn.no.qr.mn.op("HttpClient", "When Response Content From Connection inputStream operation exception! ".concat(String.valueOf(paramHttpURLConnection.getResponseCode())));
      pq.mn(inputStream2);
      return "";
    } finally {}
    pq.mn(inputStream1);
    throw paramHttpURLConnection;
  }
  
  static class mn extends Exception {
    mn(String param1String) {
      super(param1String);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\rs\no.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */