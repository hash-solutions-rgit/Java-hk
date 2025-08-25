package com.google.gson.internal.bind.util;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class ISO8601Utils {
  private static final TimeZone TIMEZONE_UTC = TimeZone.getTimeZone("UTC");
  
  private static final String UTC_ID = "UTC";
  
  private static boolean checkOffset(String paramString, int paramInt, char paramChar) {
    boolean bool;
    if (paramInt < paramString.length() && paramString.charAt(paramInt) == paramChar) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public static String format(Date paramDate) {
    return format(paramDate, false, TIMEZONE_UTC);
  }
  
  public static String format(Date paramDate, boolean paramBoolean) {
    return format(paramDate, paramBoolean, TIMEZONE_UTC);
  }
  
  public static String format(Date paramDate, boolean paramBoolean, TimeZone paramTimeZone) {
    int i;
    GregorianCalendar gregorianCalendar = new GregorianCalendar(paramTimeZone, Locale.US);
    gregorianCalendar.setTime(paramDate);
    if (paramBoolean) {
      i = 4;
    } else {
      i = 0;
    } 
    if (paramTimeZone.getRawOffset() == 0) {
      j = 1;
    } else {
      j = 6;
    } 
    StringBuilder stringBuilder = new StringBuilder(19 + i + j);
    padInt(stringBuilder, gregorianCalendar.get(1), 4);
    byte b = 45;
    stringBuilder.append('-');
    padInt(stringBuilder, gregorianCalendar.get(2) + 1, 2);
    stringBuilder.append('-');
    padInt(stringBuilder, gregorianCalendar.get(5), 2);
    stringBuilder.append('T');
    padInt(stringBuilder, gregorianCalendar.get(11), 2);
    stringBuilder.append(':');
    padInt(stringBuilder, gregorianCalendar.get(12), 2);
    stringBuilder.append(':');
    padInt(stringBuilder, gregorianCalendar.get(13), 2);
    if (paramBoolean) {
      stringBuilder.append('.');
      padInt(stringBuilder, gregorianCalendar.get(14), 3);
    } 
    int j = paramTimeZone.getOffset(gregorianCalendar.getTimeInMillis());
    if (j != 0) {
      int k = j / 60000;
      i = Math.abs(k / 60);
      k = Math.abs(k % 60);
      if (j >= 0)
        b = 43; 
      stringBuilder.append(b);
      padInt(stringBuilder, i, 2);
      stringBuilder.append(':');
      padInt(stringBuilder, k, 2);
    } else {
      stringBuilder.append('Z');
    } 
    return stringBuilder.toString();
  }
  
  private static int indexOfNonDigit(String paramString, int paramInt) {
    while (paramInt < paramString.length()) {
      char c = paramString.charAt(paramInt);
      if (c < '0' || c > '9')
        return paramInt; 
      paramInt++;
    } 
    return paramString.length();
  }
  
  private static void padInt(StringBuilder paramStringBuilder, int paramInt1, int paramInt2) {
    String str = Integer.toString(paramInt1);
    for (paramInt1 = paramInt2 - str.length(); paramInt1 > 0; paramInt1--)
      paramStringBuilder.append('0'); 
    paramStringBuilder.append(str);
  }
  
  public static Date parse(String paramString, ParsePosition paramParsePosition) throws ParseException {
    // Byte code:
    //   0: aload_1
    //   1: invokevirtual getIndex : ()I
    //   4: istore_3
    //   5: iload_3
    //   6: iconst_4
    //   7: iadd
    //   8: istore #4
    //   10: aload_0
    //   11: iload_3
    //   12: iload #4
    //   14: invokestatic parseInt : (Ljava/lang/String;II)I
    //   17: istore #9
    //   19: iload #4
    //   21: istore_3
    //   22: aload_0
    //   23: iload #4
    //   25: bipush #45
    //   27: invokestatic checkOffset : (Ljava/lang/String;IC)Z
    //   30: ifeq -> 38
    //   33: iload #4
    //   35: iconst_1
    //   36: iadd
    //   37: istore_3
    //   38: iload_3
    //   39: iconst_2
    //   40: iadd
    //   41: istore #4
    //   43: aload_0
    //   44: iload_3
    //   45: iload #4
    //   47: invokestatic parseInt : (Ljava/lang/String;II)I
    //   50: istore #10
    //   52: iload #4
    //   54: istore_3
    //   55: aload_0
    //   56: iload #4
    //   58: bipush #45
    //   60: invokestatic checkOffset : (Ljava/lang/String;IC)Z
    //   63: ifeq -> 71
    //   66: iload #4
    //   68: iconst_1
    //   69: iadd
    //   70: istore_3
    //   71: iload_3
    //   72: iconst_2
    //   73: iadd
    //   74: istore #7
    //   76: aload_0
    //   77: iload_3
    //   78: iload #7
    //   80: invokestatic parseInt : (Ljava/lang/String;II)I
    //   83: istore #11
    //   85: aload_0
    //   86: iload #7
    //   88: bipush #84
    //   90: invokestatic checkOffset : (Ljava/lang/String;IC)Z
    //   93: istore #13
    //   95: iload #13
    //   97: ifne -> 139
    //   100: aload_0
    //   101: invokevirtual length : ()I
    //   104: iload #7
    //   106: if_icmpgt -> 139
    //   109: new java/util/GregorianCalendar
    //   112: astore #14
    //   114: aload #14
    //   116: iload #9
    //   118: iload #10
    //   120: iconst_1
    //   121: isub
    //   122: iload #11
    //   124: invokespecial <init> : (III)V
    //   127: aload_1
    //   128: iload #7
    //   130: invokevirtual setIndex : (I)V
    //   133: aload #14
    //   135: invokevirtual getTime : ()Ljava/util/Date;
    //   138: areturn
    //   139: iload #13
    //   141: ifeq -> 415
    //   144: iload #7
    //   146: iconst_1
    //   147: iadd
    //   148: istore_3
    //   149: iload_3
    //   150: iconst_2
    //   151: iadd
    //   152: istore #5
    //   154: aload_0
    //   155: iload_3
    //   156: iload #5
    //   158: invokestatic parseInt : (Ljava/lang/String;II)I
    //   161: istore #4
    //   163: iload #5
    //   165: istore_3
    //   166: aload_0
    //   167: iload #5
    //   169: bipush #58
    //   171: invokestatic checkOffset : (Ljava/lang/String;IC)Z
    //   174: ifeq -> 182
    //   177: iload #5
    //   179: iconst_1
    //   180: iadd
    //   181: istore_3
    //   182: iload_3
    //   183: iconst_2
    //   184: iadd
    //   185: istore #5
    //   187: aload_0
    //   188: iload_3
    //   189: iload #5
    //   191: invokestatic parseInt : (Ljava/lang/String;II)I
    //   194: istore #6
    //   196: iload #5
    //   198: istore_3
    //   199: aload_0
    //   200: iload #5
    //   202: bipush #58
    //   204: invokestatic checkOffset : (Ljava/lang/String;IC)Z
    //   207: ifeq -> 215
    //   210: iload #5
    //   212: iconst_1
    //   213: iadd
    //   214: istore_3
    //   215: aload_0
    //   216: invokevirtual length : ()I
    //   219: iload_3
    //   220: if_icmple -> 402
    //   223: aload_0
    //   224: iload_3
    //   225: invokevirtual charAt : (I)C
    //   228: istore #5
    //   230: iload #5
    //   232: bipush #90
    //   234: if_icmpeq -> 402
    //   237: iload #5
    //   239: bipush #43
    //   241: if_icmpeq -> 402
    //   244: iload #5
    //   246: bipush #45
    //   248: if_icmpeq -> 402
    //   251: iload_3
    //   252: iconst_2
    //   253: iadd
    //   254: istore #7
    //   256: aload_0
    //   257: iload_3
    //   258: iload #7
    //   260: invokestatic parseInt : (Ljava/lang/String;II)I
    //   263: istore_3
    //   264: iload_3
    //   265: istore #5
    //   267: iload_3
    //   268: bipush #59
    //   270: if_icmple -> 286
    //   273: iload_3
    //   274: istore #5
    //   276: iload_3
    //   277: bipush #63
    //   279: if_icmpge -> 286
    //   282: bipush #59
    //   284: istore #5
    //   286: aload_0
    //   287: iload #7
    //   289: bipush #46
    //   291: invokestatic checkOffset : (Ljava/lang/String;IC)Z
    //   294: ifeq -> 385
    //   297: iload #7
    //   299: iconst_1
    //   300: iadd
    //   301: istore #12
    //   303: aload_0
    //   304: iload #12
    //   306: iconst_1
    //   307: iadd
    //   308: invokestatic indexOfNonDigit : (Ljava/lang/String;I)I
    //   311: istore #7
    //   313: iload #7
    //   315: iload #12
    //   317: iconst_3
    //   318: iadd
    //   319: invokestatic min : (II)I
    //   322: istore #8
    //   324: aload_0
    //   325: iload #12
    //   327: iload #8
    //   329: invokestatic parseInt : (Ljava/lang/String;II)I
    //   332: istore_3
    //   333: iload #8
    //   335: iload #12
    //   337: isub
    //   338: istore #8
    //   340: iload #8
    //   342: iconst_1
    //   343: if_icmpeq -> 363
    //   346: iload #8
    //   348: iconst_2
    //   349: if_icmpeq -> 355
    //   352: goto -> 368
    //   355: iload_3
    //   356: bipush #10
    //   358: imul
    //   359: istore_3
    //   360: goto -> 368
    //   363: iload_3
    //   364: bipush #100
    //   366: imul
    //   367: istore_3
    //   368: iload_3
    //   369: istore #8
    //   371: iload #4
    //   373: istore_3
    //   374: iload #6
    //   376: istore #4
    //   378: iload #8
    //   380: istore #6
    //   382: goto -> 426
    //   385: iload #4
    //   387: istore_3
    //   388: iconst_0
    //   389: istore #8
    //   391: iload #6
    //   393: istore #4
    //   395: iload #8
    //   397: istore #6
    //   399: goto -> 426
    //   402: iload_3
    //   403: istore #7
    //   405: iload #4
    //   407: istore_3
    //   408: iload #6
    //   410: istore #4
    //   412: goto -> 420
    //   415: iconst_0
    //   416: istore_3
    //   417: iconst_0
    //   418: istore #4
    //   420: iconst_0
    //   421: istore #6
    //   423: iconst_0
    //   424: istore #5
    //   426: aload_0
    //   427: invokevirtual length : ()I
    //   430: iload #7
    //   432: if_icmple -> 850
    //   435: aload_0
    //   436: iload #7
    //   438: invokevirtual charAt : (I)C
    //   441: istore_2
    //   442: iload_2
    //   443: bipush #90
    //   445: if_icmpne -> 459
    //   448: getstatic com/google/gson/internal/bind/util/ISO8601Utils.TIMEZONE_UTC : Ljava/util/TimeZone;
    //   451: astore #14
    //   453: iinc #7, 1
    //   456: goto -> 759
    //   459: iload_2
    //   460: bipush #43
    //   462: if_icmpeq -> 525
    //   465: iload_2
    //   466: bipush #45
    //   468: if_icmpne -> 474
    //   471: goto -> 525
    //   474: new java/lang/IndexOutOfBoundsException
    //   477: astore #14
    //   479: new java/lang/StringBuilder
    //   482: astore #15
    //   484: aload #15
    //   486: invokespecial <init> : ()V
    //   489: aload #15
    //   491: ldc 'Invalid time zone indicator ''
    //   493: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   496: pop
    //   497: aload #15
    //   499: iload_2
    //   500: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   503: pop
    //   504: aload #15
    //   506: ldc '''
    //   508: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   511: pop
    //   512: aload #14
    //   514: aload #15
    //   516: invokevirtual toString : ()Ljava/lang/String;
    //   519: invokespecial <init> : (Ljava/lang/String;)V
    //   522: aload #14
    //   524: athrow
    //   525: aload_0
    //   526: iload #7
    //   528: invokevirtual substring : (I)Ljava/lang/String;
    //   531: astore #14
    //   533: aload #14
    //   535: invokevirtual length : ()I
    //   538: iconst_5
    //   539: if_icmplt -> 545
    //   542: goto -> 578
    //   545: new java/lang/StringBuilder
    //   548: astore #15
    //   550: aload #15
    //   552: invokespecial <init> : ()V
    //   555: aload #15
    //   557: aload #14
    //   559: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   562: pop
    //   563: aload #15
    //   565: ldc '00'
    //   567: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   570: pop
    //   571: aload #15
    //   573: invokevirtual toString : ()Ljava/lang/String;
    //   576: astore #14
    //   578: iload #7
    //   580: aload #14
    //   582: invokevirtual length : ()I
    //   585: iadd
    //   586: istore #7
    //   588: ldc '+0000'
    //   590: aload #14
    //   592: invokevirtual equals : (Ljava/lang/Object;)Z
    //   595: ifne -> 754
    //   598: ldc '+00:00'
    //   600: aload #14
    //   602: invokevirtual equals : (Ljava/lang/Object;)Z
    //   605: ifeq -> 611
    //   608: goto -> 754
    //   611: new java/lang/StringBuilder
    //   614: astore #15
    //   616: aload #15
    //   618: invokespecial <init> : ()V
    //   621: aload #15
    //   623: ldc 'GMT'
    //   625: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   628: pop
    //   629: aload #15
    //   631: aload #14
    //   633: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   636: pop
    //   637: aload #15
    //   639: invokevirtual toString : ()Ljava/lang/String;
    //   642: astore #15
    //   644: aload #15
    //   646: invokestatic getTimeZone : (Ljava/lang/String;)Ljava/util/TimeZone;
    //   649: astore #14
    //   651: aload #14
    //   653: invokevirtual getID : ()Ljava/lang/String;
    //   656: astore #16
    //   658: aload #16
    //   660: aload #15
    //   662: invokevirtual equals : (Ljava/lang/Object;)Z
    //   665: ifne -> 751
    //   668: aload #16
    //   670: ldc ':'
    //   672: ldc ''
    //   674: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   677: aload #15
    //   679: invokevirtual equals : (Ljava/lang/Object;)Z
    //   682: ifeq -> 688
    //   685: goto -> 751
    //   688: new java/lang/IndexOutOfBoundsException
    //   691: astore #17
    //   693: new java/lang/StringBuilder
    //   696: astore #16
    //   698: aload #16
    //   700: invokespecial <init> : ()V
    //   703: aload #16
    //   705: ldc 'Mismatching time zone indicator: '
    //   707: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   710: pop
    //   711: aload #16
    //   713: aload #15
    //   715: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   718: pop
    //   719: aload #16
    //   721: ldc ' given, resolves to '
    //   723: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   726: pop
    //   727: aload #16
    //   729: aload #14
    //   731: invokevirtual getID : ()Ljava/lang/String;
    //   734: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   737: pop
    //   738: aload #17
    //   740: aload #16
    //   742: invokevirtual toString : ()Ljava/lang/String;
    //   745: invokespecial <init> : (Ljava/lang/String;)V
    //   748: aload #17
    //   750: athrow
    //   751: goto -> 759
    //   754: getstatic com/google/gson/internal/bind/util/ISO8601Utils.TIMEZONE_UTC : Ljava/util/TimeZone;
    //   757: astore #14
    //   759: new java/util/GregorianCalendar
    //   762: astore #15
    //   764: aload #15
    //   766: aload #14
    //   768: invokespecial <init> : (Ljava/util/TimeZone;)V
    //   771: aload #15
    //   773: iconst_0
    //   774: invokevirtual setLenient : (Z)V
    //   777: aload #15
    //   779: iconst_1
    //   780: iload #9
    //   782: invokevirtual set : (II)V
    //   785: aload #15
    //   787: iconst_2
    //   788: iload #10
    //   790: iconst_1
    //   791: isub
    //   792: invokevirtual set : (II)V
    //   795: aload #15
    //   797: iconst_5
    //   798: iload #11
    //   800: invokevirtual set : (II)V
    //   803: aload #15
    //   805: bipush #11
    //   807: iload_3
    //   808: invokevirtual set : (II)V
    //   811: aload #15
    //   813: bipush #12
    //   815: iload #4
    //   817: invokevirtual set : (II)V
    //   820: aload #15
    //   822: bipush #13
    //   824: iload #5
    //   826: invokevirtual set : (II)V
    //   829: aload #15
    //   831: bipush #14
    //   833: iload #6
    //   835: invokevirtual set : (II)V
    //   838: aload_1
    //   839: iload #7
    //   841: invokevirtual setIndex : (I)V
    //   844: aload #15
    //   846: invokevirtual getTime : ()Ljava/util/Date;
    //   849: areturn
    //   850: new java/lang/IllegalArgumentException
    //   853: astore #14
    //   855: aload #14
    //   857: ldc 'No time zone indicator'
    //   859: invokespecial <init> : (Ljava/lang/String;)V
    //   862: aload #14
    //   864: athrow
    //   865: astore #14
    //   867: goto -> 877
    //   870: astore #14
    //   872: goto -> 877
    //   875: astore #14
    //   877: aload_0
    //   878: ifnonnull -> 886
    //   881: aconst_null
    //   882: astore_0
    //   883: goto -> 924
    //   886: new java/lang/StringBuilder
    //   889: dup
    //   890: invokespecial <init> : ()V
    //   893: astore #15
    //   895: aload #15
    //   897: bipush #34
    //   899: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   902: pop
    //   903: aload #15
    //   905: aload_0
    //   906: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   909: pop
    //   910: aload #15
    //   912: bipush #34
    //   914: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   917: pop
    //   918: aload #15
    //   920: invokevirtual toString : ()Ljava/lang/String;
    //   923: astore_0
    //   924: aload #14
    //   926: invokevirtual getMessage : ()Ljava/lang/String;
    //   929: astore #16
    //   931: aload #16
    //   933: ifnull -> 948
    //   936: aload #16
    //   938: astore #15
    //   940: aload #16
    //   942: invokevirtual isEmpty : ()Z
    //   945: ifeq -> 994
    //   948: new java/lang/StringBuilder
    //   951: dup
    //   952: invokespecial <init> : ()V
    //   955: astore #15
    //   957: aload #15
    //   959: ldc '('
    //   961: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   964: pop
    //   965: aload #15
    //   967: aload #14
    //   969: invokevirtual getClass : ()Ljava/lang/Class;
    //   972: invokevirtual getName : ()Ljava/lang/String;
    //   975: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   978: pop
    //   979: aload #15
    //   981: ldc ')'
    //   983: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   986: pop
    //   987: aload #15
    //   989: invokevirtual toString : ()Ljava/lang/String;
    //   992: astore #15
    //   994: new java/lang/StringBuilder
    //   997: dup
    //   998: invokespecial <init> : ()V
    //   1001: astore #16
    //   1003: aload #16
    //   1005: ldc 'Failed to parse date ['
    //   1007: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1010: pop
    //   1011: aload #16
    //   1013: aload_0
    //   1014: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1017: pop
    //   1018: aload #16
    //   1020: ldc ']: '
    //   1022: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1025: pop
    //   1026: aload #16
    //   1028: aload #15
    //   1030: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1033: pop
    //   1034: new java/text/ParseException
    //   1037: dup
    //   1038: aload #16
    //   1040: invokevirtual toString : ()Ljava/lang/String;
    //   1043: aload_1
    //   1044: invokevirtual getIndex : ()I
    //   1047: invokespecial <init> : (Ljava/lang/String;I)V
    //   1050: astore_0
    //   1051: aload_0
    //   1052: aload #14
    //   1054: invokevirtual initCause : (Ljava/lang/Throwable;)Ljava/lang/Throwable;
    //   1057: pop
    //   1058: aload_0
    //   1059: athrow
    // Exception table:
    //   from	to	target	type
    //   0	5	875	java/lang/IndexOutOfBoundsException
    //   0	5	870	java/lang/NumberFormatException
    //   0	5	865	java/lang/IllegalArgumentException
    //   10	19	875	java/lang/IndexOutOfBoundsException
    //   10	19	870	java/lang/NumberFormatException
    //   10	19	865	java/lang/IllegalArgumentException
    //   22	33	875	java/lang/IndexOutOfBoundsException
    //   22	33	870	java/lang/NumberFormatException
    //   22	33	865	java/lang/IllegalArgumentException
    //   43	52	875	java/lang/IndexOutOfBoundsException
    //   43	52	870	java/lang/NumberFormatException
    //   43	52	865	java/lang/IllegalArgumentException
    //   55	66	875	java/lang/IndexOutOfBoundsException
    //   55	66	870	java/lang/NumberFormatException
    //   55	66	865	java/lang/IllegalArgumentException
    //   76	95	875	java/lang/IndexOutOfBoundsException
    //   76	95	870	java/lang/NumberFormatException
    //   76	95	865	java/lang/IllegalArgumentException
    //   100	139	875	java/lang/IndexOutOfBoundsException
    //   100	139	870	java/lang/NumberFormatException
    //   100	139	865	java/lang/IllegalArgumentException
    //   154	163	875	java/lang/IndexOutOfBoundsException
    //   154	163	870	java/lang/NumberFormatException
    //   154	163	865	java/lang/IllegalArgumentException
    //   166	177	875	java/lang/IndexOutOfBoundsException
    //   166	177	870	java/lang/NumberFormatException
    //   166	177	865	java/lang/IllegalArgumentException
    //   187	196	875	java/lang/IndexOutOfBoundsException
    //   187	196	870	java/lang/NumberFormatException
    //   187	196	865	java/lang/IllegalArgumentException
    //   199	210	875	java/lang/IndexOutOfBoundsException
    //   199	210	870	java/lang/NumberFormatException
    //   199	210	865	java/lang/IllegalArgumentException
    //   215	230	875	java/lang/IndexOutOfBoundsException
    //   215	230	870	java/lang/NumberFormatException
    //   215	230	865	java/lang/IllegalArgumentException
    //   256	264	875	java/lang/IndexOutOfBoundsException
    //   256	264	870	java/lang/NumberFormatException
    //   256	264	865	java/lang/IllegalArgumentException
    //   286	297	875	java/lang/IndexOutOfBoundsException
    //   286	297	870	java/lang/NumberFormatException
    //   286	297	865	java/lang/IllegalArgumentException
    //   303	333	875	java/lang/IndexOutOfBoundsException
    //   303	333	870	java/lang/NumberFormatException
    //   303	333	865	java/lang/IllegalArgumentException
    //   426	442	875	java/lang/IndexOutOfBoundsException
    //   426	442	870	java/lang/NumberFormatException
    //   426	442	865	java/lang/IllegalArgumentException
    //   448	453	875	java/lang/IndexOutOfBoundsException
    //   448	453	870	java/lang/NumberFormatException
    //   448	453	865	java/lang/IllegalArgumentException
    //   474	525	875	java/lang/IndexOutOfBoundsException
    //   474	525	870	java/lang/NumberFormatException
    //   474	525	865	java/lang/IllegalArgumentException
    //   525	542	875	java/lang/IndexOutOfBoundsException
    //   525	542	870	java/lang/NumberFormatException
    //   525	542	865	java/lang/IllegalArgumentException
    //   545	578	875	java/lang/IndexOutOfBoundsException
    //   545	578	870	java/lang/NumberFormatException
    //   545	578	865	java/lang/IllegalArgumentException
    //   578	608	875	java/lang/IndexOutOfBoundsException
    //   578	608	870	java/lang/NumberFormatException
    //   578	608	865	java/lang/IllegalArgumentException
    //   611	685	875	java/lang/IndexOutOfBoundsException
    //   611	685	870	java/lang/NumberFormatException
    //   611	685	865	java/lang/IllegalArgumentException
    //   688	751	875	java/lang/IndexOutOfBoundsException
    //   688	751	870	java/lang/NumberFormatException
    //   688	751	865	java/lang/IllegalArgumentException
    //   754	759	875	java/lang/IndexOutOfBoundsException
    //   754	759	870	java/lang/NumberFormatException
    //   754	759	865	java/lang/IllegalArgumentException
    //   759	850	875	java/lang/IndexOutOfBoundsException
    //   759	850	870	java/lang/NumberFormatException
    //   759	850	865	java/lang/IllegalArgumentException
    //   850	865	875	java/lang/IndexOutOfBoundsException
    //   850	865	870	java/lang/NumberFormatException
    //   850	865	865	java/lang/IllegalArgumentException
  }
  
  private static int parseInt(String paramString, int paramInt1, int paramInt2) throws NumberFormatException {
    if (paramInt1 >= 0 && paramInt2 <= paramString.length() && paramInt1 <= paramInt2) {
      int i;
      int j;
      if (paramInt1 < paramInt2) {
        i = paramInt1 + 1;
        j = Character.digit(paramString.charAt(paramInt1), 10);
        if (j >= 0) {
          j = -j;
        } else {
          StringBuilder stringBuilder = new StringBuilder();
          stringBuilder.append("Invalid number: ");
          stringBuilder.append(paramString.substring(paramInt1, paramInt2));
          throw new NumberFormatException(stringBuilder.toString());
        } 
      } else {
        j = 0;
        i = paramInt1;
      } 
      while (i < paramInt2) {
        int k = Character.digit(paramString.charAt(i), 10);
        if (k >= 0) {
          j = j * 10 - k;
          i++;
          continue;
        } 
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid number: ");
        stringBuilder.append(paramString.substring(paramInt1, paramInt2));
        throw new NumberFormatException(stringBuilder.toString());
      } 
      return -j;
    } 
    throw new NumberFormatException(paramString);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\gson\internal\bin\\util\ISO8601Utils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */