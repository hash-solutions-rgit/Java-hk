package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.IOUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.lang.ref.SoftReference;
import java.nio.charset.Charset;

public final class SerializeWriter extends Writer {
  private static final ThreadLocal<SoftReference<char[]>> bufLocal = new ThreadLocal<SoftReference<char[]>>();
  
  protected char[] buf;
  
  protected int count;
  
  private int features;
  
  private final Writer writer;
  
  public SerializeWriter() {
    this((Writer)null);
  }
  
  public SerializeWriter(int paramInt) {
    this((Writer)null, paramInt);
  }
  
  public SerializeWriter(Writer paramWriter) {
    this.writer = paramWriter;
    this.features = JSON.DEFAULT_GENERATE_FEATURE;
    ThreadLocal<SoftReference<char[]>> threadLocal = bufLocal;
    SoftReference<char[]> softReference = threadLocal.get();
    if (softReference != null) {
      this.buf = softReference.get();
      threadLocal.set(null);
    } 
    if (this.buf == null)
      this.buf = new char[1024]; 
  }
  
  public SerializeWriter(Writer paramWriter, int paramInt) {
    this.writer = paramWriter;
    if (paramInt > 0) {
      this.buf = new char[paramInt];
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Negative initial size: ");
    stringBuilder.append(paramInt);
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public SerializeWriter(Writer paramWriter, SerializerFeature... paramVarArgs) {
    this.writer = paramWriter;
    ThreadLocal<SoftReference<char[]>> threadLocal = bufLocal;
    SoftReference<char[]> softReference = threadLocal.get();
    if (softReference != null) {
      this.buf = softReference.get();
      threadLocal.set(null);
    } 
    if (this.buf == null)
      this.buf = new char[1024]; 
    int j = paramVarArgs.length;
    byte b = 0;
    int i = 0;
    while (b < j) {
      i |= paramVarArgs[b].getMask();
      b++;
    } 
    this.features = i;
  }
  
  public SerializeWriter(SerializerFeature... paramVarArgs) {
    this((Writer)null, paramVarArgs);
  }
  
  static final boolean isSpecial(char paramChar, int paramInt) {
    return (paramChar == ' ') ? false : ((paramChar == '/' && SerializerFeature.isEnabled(paramInt, SerializerFeature.WriteSlashAsSpecial)) ? true : ((paramChar > '#' && paramChar != '\\') ? false : ((paramChar <= '\037' || paramChar == '\\' || paramChar == '"'))));
  }
  
  private void writeFieldValueStringWithDoubleQuote(char paramChar, String paramString1, String paramString2, boolean paramBoolean) {
    // Byte code:
    //   0: aload_2
    //   1: invokevirtual length : ()I
    //   4: istore #6
    //   6: aload_0
    //   7: getfield count : I
    //   10: istore #7
    //   12: aload_3
    //   13: ifnonnull -> 32
    //   16: iload #7
    //   18: iload #6
    //   20: bipush #8
    //   22: iadd
    //   23: iadd
    //   24: istore #7
    //   26: iconst_4
    //   27: istore #5
    //   29: goto -> 51
    //   32: aload_3
    //   33: invokevirtual length : ()I
    //   36: istore #5
    //   38: iload #7
    //   40: iload #6
    //   42: iload #5
    //   44: iadd
    //   45: bipush #6
    //   47: iadd
    //   48: iadd
    //   49: istore #7
    //   51: aload_0
    //   52: getfield buf : [C
    //   55: arraylength
    //   56: istore #8
    //   58: iconst_0
    //   59: istore #10
    //   61: iload #7
    //   63: iload #8
    //   65: if_icmple -> 104
    //   68: aload_0
    //   69: getfield writer : Ljava/io/Writer;
    //   72: ifnull -> 98
    //   75: aload_0
    //   76: iload_1
    //   77: invokevirtual write : (C)V
    //   80: aload_0
    //   81: aload_2
    //   82: bipush #58
    //   84: iload #4
    //   86: invokespecial writeStringWithDoubleQuote : (Ljava/lang/String;CZ)V
    //   89: aload_0
    //   90: aload_3
    //   91: iconst_0
    //   92: iload #4
    //   94: invokespecial writeStringWithDoubleQuote : (Ljava/lang/String;CZ)V
    //   97: return
    //   98: aload_0
    //   99: iload #7
    //   101: invokevirtual expandCapacity : (I)V
    //   104: aload_0
    //   105: getfield buf : [C
    //   108: astore #18
    //   110: aload_0
    //   111: getfield count : I
    //   114: istore #9
    //   116: aload #18
    //   118: iload #9
    //   120: iload_1
    //   121: castore
    //   122: iload #9
    //   124: iconst_2
    //   125: iadd
    //   126: istore #8
    //   128: iload #8
    //   130: iload #6
    //   132: iadd
    //   133: istore #11
    //   135: aload #18
    //   137: iload #9
    //   139: iconst_1
    //   140: iadd
    //   141: bipush #34
    //   143: castore
    //   144: aload_2
    //   145: iconst_0
    //   146: iload #6
    //   148: aload #18
    //   150: iload #8
    //   152: invokevirtual getChars : (II[CI)V
    //   155: aload_0
    //   156: iload #7
    //   158: putfield count : I
    //   161: aload_0
    //   162: getfield buf : [C
    //   165: astore_2
    //   166: aload_2
    //   167: iload #11
    //   169: bipush #34
    //   171: castore
    //   172: iload #11
    //   174: iconst_1
    //   175: iadd
    //   176: istore #8
    //   178: iload #8
    //   180: iconst_1
    //   181: iadd
    //   182: istore #6
    //   184: aload_2
    //   185: iload #8
    //   187: bipush #58
    //   189: castore
    //   190: aload_3
    //   191: ifnonnull -> 233
    //   194: iload #6
    //   196: iconst_1
    //   197: iadd
    //   198: istore #5
    //   200: aload_2
    //   201: iload #6
    //   203: bipush #110
    //   205: castore
    //   206: iload #5
    //   208: iconst_1
    //   209: iadd
    //   210: istore #6
    //   212: aload_2
    //   213: iload #5
    //   215: bipush #117
    //   217: castore
    //   218: aload_2
    //   219: iload #6
    //   221: bipush #108
    //   223: castore
    //   224: aload_2
    //   225: iload #6
    //   227: iconst_1
    //   228: iadd
    //   229: bipush #108
    //   231: castore
    //   232: return
    //   233: iload #6
    //   235: iconst_1
    //   236: iadd
    //   237: istore #16
    //   239: aload_2
    //   240: iload #6
    //   242: bipush #34
    //   244: castore
    //   245: iload #16
    //   247: iload #5
    //   249: iadd
    //   250: istore #17
    //   252: aload_3
    //   253: iconst_0
    //   254: iload #5
    //   256: aload_2
    //   257: iload #16
    //   259: invokevirtual getChars : (II[CI)V
    //   262: iload #4
    //   264: ifeq -> 1325
    //   267: aload_0
    //   268: getstatic com/alibaba/fastjson/serializer/SerializerFeature.DisableCheckSpecialChar : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   271: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   274: ifne -> 1325
    //   277: iconst_m1
    //   278: istore #6
    //   280: iconst_m1
    //   281: istore #8
    //   283: iload #16
    //   285: istore #5
    //   287: iconst_0
    //   288: istore #9
    //   290: iload #5
    //   292: iload #17
    //   294: if_icmpge -> 595
    //   297: aload_0
    //   298: getfield buf : [C
    //   301: iload #5
    //   303: caload
    //   304: istore_1
    //   305: iload_1
    //   306: sipush #8232
    //   309: if_icmpne -> 383
    //   312: iload #10
    //   314: iconst_1
    //   315: iadd
    //   316: istore #9
    //   318: iload #7
    //   320: iconst_4
    //   321: iadd
    //   322: istore #11
    //   324: iload #11
    //   326: istore #7
    //   328: iload #9
    //   330: istore #8
    //   332: iload #6
    //   334: istore #10
    //   336: iload #6
    //   338: iconst_m1
    //   339: if_icmpne -> 357
    //   342: iload #9
    //   344: istore #8
    //   346: iload #11
    //   348: istore #7
    //   350: iload #5
    //   352: istore #6
    //   354: goto -> 361
    //   357: iload #10
    //   359: istore #6
    //   361: iload #5
    //   363: istore #15
    //   365: iload_1
    //   366: istore #11
    //   368: iload #7
    //   370: istore #12
    //   372: iload #8
    //   374: istore #13
    //   376: iload #6
    //   378: istore #14
    //   380: goto -> 569
    //   383: iload_1
    //   384: bipush #93
    //   386: if_icmplt -> 472
    //   389: iload #9
    //   391: istore #11
    //   393: iload #7
    //   395: istore #12
    //   397: iload #10
    //   399: istore #13
    //   401: iload #6
    //   403: istore #14
    //   405: iload #8
    //   407: istore #15
    //   409: iload_1
    //   410: bipush #127
    //   412: if_icmplt -> 569
    //   415: iload #9
    //   417: istore #11
    //   419: iload #7
    //   421: istore #12
    //   423: iload #10
    //   425: istore #13
    //   427: iload #6
    //   429: istore #14
    //   431: iload #8
    //   433: istore #15
    //   435: iload_1
    //   436: sipush #160
    //   439: if_icmpgt -> 569
    //   442: iload #6
    //   444: istore #9
    //   446: iload #6
    //   448: iconst_m1
    //   449: if_icmpne -> 456
    //   452: iload #5
    //   454: istore #9
    //   456: iload #10
    //   458: iconst_1
    //   459: iadd
    //   460: istore #8
    //   462: iinc #7, 4
    //   465: iload #9
    //   467: istore #10
    //   469: goto -> 357
    //   472: iload #9
    //   474: istore #11
    //   476: iload #7
    //   478: istore #12
    //   480: iload #10
    //   482: istore #13
    //   484: iload #6
    //   486: istore #14
    //   488: iload #8
    //   490: istore #15
    //   492: iload_1
    //   493: aload_0
    //   494: getfield features : I
    //   497: invokestatic isSpecial : (CI)Z
    //   500: ifeq -> 569
    //   503: iload #10
    //   505: iconst_1
    //   506: iadd
    //   507: istore #11
    //   509: iload #7
    //   511: istore #9
    //   513: iload_1
    //   514: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   517: arraylength
    //   518: if_icmpge -> 540
    //   521: iload #7
    //   523: istore #9
    //   525: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   528: iload_1
    //   529: baload
    //   530: iconst_4
    //   531: if_icmpne -> 540
    //   534: iload #7
    //   536: iconst_4
    //   537: iadd
    //   538: istore #9
    //   540: iload #9
    //   542: istore #7
    //   544: iload #11
    //   546: istore #8
    //   548: iload #6
    //   550: istore #10
    //   552: iload #6
    //   554: iconst_m1
    //   555: if_icmpne -> 357
    //   558: iload #9
    //   560: istore #7
    //   562: iload #11
    //   564: istore #8
    //   566: goto -> 350
    //   569: iinc #5, 1
    //   572: iload #11
    //   574: istore #9
    //   576: iload #12
    //   578: istore #7
    //   580: iload #13
    //   582: istore #10
    //   584: iload #14
    //   586: istore #6
    //   588: iload #15
    //   590: istore #8
    //   592: goto -> 290
    //   595: iload #10
    //   597: ifle -> 1325
    //   600: iload #7
    //   602: iload #10
    //   604: iadd
    //   605: istore #5
    //   607: iload #5
    //   609: aload_0
    //   610: getfield buf : [C
    //   613: arraylength
    //   614: if_icmple -> 623
    //   617: aload_0
    //   618: iload #5
    //   620: invokevirtual expandCapacity : (I)V
    //   623: aload_0
    //   624: iload #5
    //   626: putfield count : I
    //   629: iload #10
    //   631: iconst_1
    //   632: if_icmpne -> 941
    //   635: iload #9
    //   637: sipush #8232
    //   640: if_icmpne -> 728
    //   643: iload #8
    //   645: iconst_1
    //   646: iadd
    //   647: istore #5
    //   649: aload_0
    //   650: getfield buf : [C
    //   653: astore_2
    //   654: aload_2
    //   655: iload #5
    //   657: aload_2
    //   658: iload #8
    //   660: bipush #6
    //   662: iadd
    //   663: iload #17
    //   665: iload #8
    //   667: isub
    //   668: iconst_1
    //   669: isub
    //   670: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   673: aload_0
    //   674: getfield buf : [C
    //   677: astore_2
    //   678: aload_2
    //   679: iload #8
    //   681: bipush #92
    //   683: castore
    //   684: aload_2
    //   685: iload #5
    //   687: bipush #117
    //   689: castore
    //   690: iinc #5, 1
    //   693: aload_2
    //   694: iload #5
    //   696: bipush #50
    //   698: castore
    //   699: iinc #5, 1
    //   702: aload_2
    //   703: iload #5
    //   705: bipush #48
    //   707: castore
    //   708: iinc #5, 1
    //   711: aload_2
    //   712: iload #5
    //   714: bipush #50
    //   716: castore
    //   717: aload_2
    //   718: iload #5
    //   720: iconst_1
    //   721: iadd
    //   722: bipush #56
    //   724: castore
    //   725: goto -> 1325
    //   728: iload #9
    //   730: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   733: arraylength
    //   734: if_icmpge -> 888
    //   737: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   740: iload #9
    //   742: baload
    //   743: iconst_4
    //   744: if_icmpne -> 888
    //   747: iload #8
    //   749: iconst_1
    //   750: iadd
    //   751: istore #5
    //   753: aload_0
    //   754: getfield buf : [C
    //   757: astore_2
    //   758: aload_2
    //   759: iload #5
    //   761: aload_2
    //   762: iload #8
    //   764: bipush #6
    //   766: iadd
    //   767: iload #17
    //   769: iload #8
    //   771: isub
    //   772: iconst_1
    //   773: isub
    //   774: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   777: aload_0
    //   778: getfield buf : [C
    //   781: astore_2
    //   782: aload_2
    //   783: iload #8
    //   785: bipush #92
    //   787: castore
    //   788: iload #5
    //   790: iconst_1
    //   791: iadd
    //   792: istore #6
    //   794: aload_2
    //   795: iload #5
    //   797: bipush #117
    //   799: castore
    //   800: iload #6
    //   802: iconst_1
    //   803: iadd
    //   804: istore #5
    //   806: aload_2
    //   807: iload #6
    //   809: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   812: iload #9
    //   814: bipush #12
    //   816: iushr
    //   817: bipush #15
    //   819: iand
    //   820: caload
    //   821: castore
    //   822: aload_0
    //   823: getfield buf : [C
    //   826: astore_2
    //   827: iload #5
    //   829: iconst_1
    //   830: iadd
    //   831: istore #6
    //   833: aload_2
    //   834: iload #5
    //   836: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   839: iload #9
    //   841: bipush #8
    //   843: iushr
    //   844: bipush #15
    //   846: iand
    //   847: caload
    //   848: castore
    //   849: aload_0
    //   850: getfield buf : [C
    //   853: iload #6
    //   855: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   858: iload #9
    //   860: iconst_4
    //   861: iushr
    //   862: bipush #15
    //   864: iand
    //   865: caload
    //   866: castore
    //   867: aload_0
    //   868: getfield buf : [C
    //   871: iload #6
    //   873: iconst_1
    //   874: iadd
    //   875: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   878: iload #9
    //   880: bipush #15
    //   882: iand
    //   883: caload
    //   884: castore
    //   885: goto -> 1325
    //   888: iload #8
    //   890: iconst_1
    //   891: iadd
    //   892: istore #5
    //   894: aload_0
    //   895: getfield buf : [C
    //   898: astore_2
    //   899: aload_2
    //   900: iload #5
    //   902: aload_2
    //   903: iload #8
    //   905: iconst_2
    //   906: iadd
    //   907: iload #17
    //   909: iload #8
    //   911: isub
    //   912: iconst_1
    //   913: isub
    //   914: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   917: aload_0
    //   918: getfield buf : [C
    //   921: astore_2
    //   922: aload_2
    //   923: iload #8
    //   925: bipush #92
    //   927: castore
    //   928: aload_2
    //   929: iload #5
    //   931: getstatic com/alibaba/fastjson/util/IOUtils.replaceChars : [C
    //   934: iload #9
    //   936: caload
    //   937: castore
    //   938: goto -> 1325
    //   941: iload #10
    //   943: iconst_1
    //   944: if_icmple -> 1325
    //   947: iload #6
    //   949: iload #16
    //   951: isub
    //   952: istore #7
    //   954: iload #6
    //   956: istore #5
    //   958: iload #7
    //   960: istore #6
    //   962: iload #6
    //   964: aload_3
    //   965: invokevirtual length : ()I
    //   968: if_icmpge -> 1325
    //   971: aload_3
    //   972: iload #6
    //   974: invokevirtual charAt : (I)C
    //   977: istore_1
    //   978: iload_1
    //   979: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   982: arraylength
    //   983: if_icmpge -> 994
    //   986: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   989: iload_1
    //   990: baload
    //   991: ifne -> 1010
    //   994: iload_1
    //   995: bipush #47
    //   997: if_icmpne -> 1174
    //   1000: aload_0
    //   1001: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteSlashAsSpecial : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   1004: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   1007: ifeq -> 1174
    //   1010: aload_0
    //   1011: getfield buf : [C
    //   1014: astore_2
    //   1015: iload #5
    //   1017: iconst_1
    //   1018: iadd
    //   1019: istore #7
    //   1021: aload_2
    //   1022: iload #5
    //   1024: bipush #92
    //   1026: castore
    //   1027: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   1030: iload_1
    //   1031: baload
    //   1032: iconst_4
    //   1033: if_icmpne -> 1151
    //   1036: aload_0
    //   1037: getfield buf : [C
    //   1040: astore_2
    //   1041: iload #7
    //   1043: iconst_1
    //   1044: iadd
    //   1045: istore #8
    //   1047: aload_2
    //   1048: iload #7
    //   1050: bipush #117
    //   1052: castore
    //   1053: iload #8
    //   1055: iconst_1
    //   1056: iadd
    //   1057: istore #5
    //   1059: aload_2
    //   1060: iload #8
    //   1062: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1065: iload_1
    //   1066: bipush #12
    //   1068: iushr
    //   1069: bipush #15
    //   1071: iand
    //   1072: caload
    //   1073: castore
    //   1074: aload_0
    //   1075: getfield buf : [C
    //   1078: astore_2
    //   1079: iload #5
    //   1081: iconst_1
    //   1082: iadd
    //   1083: istore #7
    //   1085: aload_2
    //   1086: iload #5
    //   1088: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1091: iload_1
    //   1092: bipush #8
    //   1094: iushr
    //   1095: bipush #15
    //   1097: iand
    //   1098: caload
    //   1099: castore
    //   1100: aload_0
    //   1101: getfield buf : [C
    //   1104: astore_2
    //   1105: iload #7
    //   1107: iconst_1
    //   1108: iadd
    //   1109: istore #8
    //   1111: aload_2
    //   1112: iload #7
    //   1114: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1117: iload_1
    //   1118: iconst_4
    //   1119: iushr
    //   1120: bipush #15
    //   1122: iand
    //   1123: caload
    //   1124: castore
    //   1125: aload_0
    //   1126: getfield buf : [C
    //   1129: astore_2
    //   1130: iload #8
    //   1132: iconst_1
    //   1133: iadd
    //   1134: istore #5
    //   1136: aload_2
    //   1137: iload #8
    //   1139: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1142: iload_1
    //   1143: bipush #15
    //   1145: iand
    //   1146: caload
    //   1147: castore
    //   1148: goto -> 1305
    //   1151: aload_0
    //   1152: getfield buf : [C
    //   1155: astore_2
    //   1156: iload #7
    //   1158: iconst_1
    //   1159: iadd
    //   1160: istore #5
    //   1162: aload_2
    //   1163: iload #7
    //   1165: getstatic com/alibaba/fastjson/util/IOUtils.replaceChars : [C
    //   1168: iload_1
    //   1169: caload
    //   1170: castore
    //   1171: goto -> 1305
    //   1174: iload_1
    //   1175: sipush #8232
    //   1178: if_icmpne -> 1308
    //   1181: aload_0
    //   1182: getfield buf : [C
    //   1185: astore_2
    //   1186: iload #5
    //   1188: iconst_1
    //   1189: iadd
    //   1190: istore #7
    //   1192: aload_2
    //   1193: iload #5
    //   1195: bipush #92
    //   1197: castore
    //   1198: iload #7
    //   1200: iconst_1
    //   1201: iadd
    //   1202: istore #5
    //   1204: aload_2
    //   1205: iload #7
    //   1207: bipush #117
    //   1209: castore
    //   1210: iload #5
    //   1212: iconst_1
    //   1213: iadd
    //   1214: istore #7
    //   1216: aload_2
    //   1217: iload #5
    //   1219: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1222: iload_1
    //   1223: bipush #12
    //   1225: iushr
    //   1226: bipush #15
    //   1228: iand
    //   1229: caload
    //   1230: castore
    //   1231: aload_0
    //   1232: getfield buf : [C
    //   1235: astore_2
    //   1236: iload #7
    //   1238: iconst_1
    //   1239: iadd
    //   1240: istore #5
    //   1242: aload_2
    //   1243: iload #7
    //   1245: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1248: iload_1
    //   1249: bipush #8
    //   1251: iushr
    //   1252: bipush #15
    //   1254: iand
    //   1255: caload
    //   1256: castore
    //   1257: aload_0
    //   1258: getfield buf : [C
    //   1261: astore_2
    //   1262: iload #5
    //   1264: iconst_1
    //   1265: iadd
    //   1266: istore #7
    //   1268: aload_2
    //   1269: iload #5
    //   1271: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1274: iload_1
    //   1275: iconst_4
    //   1276: iushr
    //   1277: bipush #15
    //   1279: iand
    //   1280: caload
    //   1281: castore
    //   1282: aload_0
    //   1283: getfield buf : [C
    //   1286: astore_2
    //   1287: iload #7
    //   1289: iconst_1
    //   1290: iadd
    //   1291: istore #5
    //   1293: aload_2
    //   1294: iload #7
    //   1296: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1299: iload_1
    //   1300: bipush #15
    //   1302: iand
    //   1303: caload
    //   1304: castore
    //   1305: goto -> 1319
    //   1308: aload_0
    //   1309: getfield buf : [C
    //   1312: iload #5
    //   1314: iload_1
    //   1315: castore
    //   1316: iinc #5, 1
    //   1319: iinc #6, 1
    //   1322: goto -> 962
    //   1325: aload_0
    //   1326: getfield buf : [C
    //   1329: aload_0
    //   1330: getfield count : I
    //   1333: iconst_1
    //   1334: isub
    //   1335: bipush #34
    //   1337: castore
    //   1338: return
  }
  
  private void writeKeyWithDoubleQuoteIfHasSpecial(String paramString) {
    char[] arrayOfChar;
    byte[] arrayOfByte = IOUtils.specicalFlags_doubleQuotes;
    int m = paramString.length();
    int i = this.count;
    int j = 1;
    int i1 = i + m + 1;
    i = this.buf.length;
    int k = 0;
    if (i1 > i) {
      if (this.writer != null) {
        if (m == 0) {
          write('"');
          write('"');
          write(':');
          return;
        } 
        i = 0;
        while (true) {
          if (i < m) {
            char c = paramString.charAt(i);
            if (c < arrayOfByte.length && arrayOfByte[c] != 0) {
              i = j;
              break;
            } 
            i++;
            continue;
          } 
          i = 0;
          break;
        } 
        j = k;
        if (i != 0) {
          write('"');
          j = k;
        } 
        while (j < m) {
          char c = paramString.charAt(j);
          if (c < arrayOfByte.length && arrayOfByte[c] != 0) {
            write('\\');
            write(IOUtils.replaceChars[c]);
          } else {
            write(c);
          } 
          j++;
        } 
        if (i != 0)
          write('"'); 
        write(':');
        return;
      } 
      expandCapacity(i1);
    } 
    if (m == 0) {
      i = this.count;
      if (i + 3 > this.buf.length)
        expandCapacity(i + 3); 
      arrayOfChar = this.buf;
      j = this.count;
      i = j + 1;
      this.count = i;
      arrayOfChar[j] = '"';
      j = i + 1;
      this.count = j;
      arrayOfChar[i] = '"';
      this.count = j + 1;
      arrayOfChar[j] = ':';
      return;
    } 
    int i2 = this.count;
    int n = i2 + m;
    arrayOfChar.getChars(0, m, this.buf, i2);
    this.count = i1;
    i = i2;
    boolean bool = false;
    while (i < n) {
      arrayOfChar = this.buf;
      char c = arrayOfChar[i];
      m = i;
      boolean bool1 = bool;
      j = i1;
      k = n;
      if (c < arrayOfByte.length) {
        m = i;
        bool1 = bool;
        j = i1;
        k = n;
        if (arrayOfByte[c] != 0)
          if (!bool) {
            j = i1 + 3;
            if (j > arrayOfChar.length)
              expandCapacity(j); 
            this.count = j;
            arrayOfChar = this.buf;
            k = i + 1;
            System.arraycopy(arrayOfChar, k, arrayOfChar, i + 3, n - i - 1);
            arrayOfChar = this.buf;
            System.arraycopy(arrayOfChar, 0, arrayOfChar, 1, i);
            arrayOfChar = this.buf;
            arrayOfChar[i2] = '"';
            arrayOfChar[k] = '\\';
            m = k + 1;
            arrayOfChar[m] = IOUtils.replaceChars[c];
            k = n + 2;
            this.buf[this.count - 2] = '"';
            bool1 = true;
          } else {
            j = i1 + 1;
            if (j > arrayOfChar.length)
              expandCapacity(j); 
            this.count = j;
            arrayOfChar = this.buf;
            m = i + 1;
            System.arraycopy(arrayOfChar, m, arrayOfChar, i + 2, n - i);
            arrayOfChar = this.buf;
            arrayOfChar[i] = '\\';
            arrayOfChar[m] = IOUtils.replaceChars[c];
            k = n + 1;
            bool1 = bool;
          }  
      } 
      i = m + 1;
      bool = bool1;
      i1 = j;
      n = k;
    } 
    this.buf[this.count - 1] = ':';
  }
  
  private void writeKeyWithSingleQuoteIfHasSpecial(String paramString) {
    char[] arrayOfChar;
    byte[] arrayOfByte = IOUtils.specicalFlags_singleQuotes;
    int m = paramString.length();
    int i = this.count;
    int j = 1;
    int i1 = i + m + 1;
    i = this.buf.length;
    int k = 0;
    if (i1 > i) {
      if (this.writer != null) {
        if (m == 0) {
          write('\'');
          write('\'');
          write(':');
          return;
        } 
        i = 0;
        while (true) {
          if (i < m) {
            char c = paramString.charAt(i);
            if (c < arrayOfByte.length && arrayOfByte[c] != 0) {
              i = j;
              break;
            } 
            i++;
            continue;
          } 
          i = 0;
          break;
        } 
        j = k;
        if (i != 0) {
          write('\'');
          j = k;
        } 
        while (j < m) {
          char c = paramString.charAt(j);
          if (c < arrayOfByte.length && arrayOfByte[c] != 0) {
            write('\\');
            write(IOUtils.replaceChars[c]);
          } else {
            write(c);
          } 
          j++;
        } 
        if (i != 0)
          write('\''); 
        write(':');
        return;
      } 
      expandCapacity(i1);
    } 
    if (m == 0) {
      i = this.count;
      if (i + 3 > this.buf.length)
        expandCapacity(i + 3); 
      arrayOfChar = this.buf;
      j = this.count;
      i = j + 1;
      this.count = i;
      arrayOfChar[j] = '\'';
      j = i + 1;
      this.count = j;
      arrayOfChar[i] = '\'';
      this.count = j + 1;
      arrayOfChar[j] = ':';
      return;
    } 
    int i2 = this.count;
    int n = i2 + m;
    arrayOfChar.getChars(0, m, this.buf, i2);
    this.count = i1;
    i = i2;
    boolean bool = false;
    while (i < n) {
      arrayOfChar = this.buf;
      char c = arrayOfChar[i];
      j = i;
      boolean bool1 = bool;
      k = i1;
      m = n;
      if (c < arrayOfByte.length) {
        j = i;
        bool1 = bool;
        k = i1;
        m = n;
        if (arrayOfByte[c] != 0)
          if (!bool) {
            k = i1 + 3;
            if (k > arrayOfChar.length)
              expandCapacity(k); 
            this.count = k;
            arrayOfChar = this.buf;
            j = i + 1;
            System.arraycopy(arrayOfChar, j, arrayOfChar, i + 3, n - i - 1);
            arrayOfChar = this.buf;
            System.arraycopy(arrayOfChar, 0, arrayOfChar, 1, i);
            arrayOfChar = this.buf;
            arrayOfChar[i2] = '\'';
            arrayOfChar[j] = '\\';
            arrayOfChar[++j] = IOUtils.replaceChars[c];
            m = n + 2;
            this.buf[this.count - 2] = '\'';
            bool1 = true;
          } else {
            k = i1 + 1;
            if (k > arrayOfChar.length)
              expandCapacity(k); 
            this.count = k;
            arrayOfChar = this.buf;
            j = i + 1;
            System.arraycopy(arrayOfChar, j, arrayOfChar, i + 2, n - i);
            arrayOfChar = this.buf;
            arrayOfChar[i] = '\\';
            arrayOfChar[j] = IOUtils.replaceChars[c];
            m = n + 1;
            bool1 = bool;
          }  
      } 
      i = j + 1;
      bool = bool1;
      i1 = k;
      n = m;
    } 
    this.buf[i1 - 1] = ':';
  }
  
  private void writeStringWithDoubleQuote(String paramString, char paramChar) {
    writeStringWithDoubleQuote(paramString, paramChar, true);
  }
  
  private void writeStringWithDoubleQuote(String paramString, char paramChar, boolean paramBoolean) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 18
    //   4: aload_0
    //   5: invokevirtual writeNull : ()V
    //   8: iload_2
    //   9: ifeq -> 17
    //   12: aload_0
    //   13: iload_2
    //   14: invokevirtual write : (C)V
    //   17: return
    //   18: aload_1
    //   19: invokevirtual length : ()I
    //   22: istore #7
    //   24: aload_0
    //   25: getfield count : I
    //   28: iload #7
    //   30: iadd
    //   31: iconst_2
    //   32: iadd
    //   33: istore #6
    //   35: iload #6
    //   37: istore #5
    //   39: iload_2
    //   40: ifeq -> 49
    //   43: iload #6
    //   45: iconst_1
    //   46: iadd
    //   47: istore #5
    //   49: iload #5
    //   51: aload_0
    //   52: getfield buf : [C
    //   55: arraylength
    //   56: if_icmple -> 416
    //   59: aload_0
    //   60: getfield writer : Ljava/io/Writer;
    //   63: ifnull -> 410
    //   66: aload_0
    //   67: bipush #34
    //   69: invokevirtual write : (C)V
    //   72: iconst_0
    //   73: istore #5
    //   75: iload #5
    //   77: aload_1
    //   78: invokevirtual length : ()I
    //   81: if_icmpge -> 394
    //   84: aload_1
    //   85: iload #5
    //   87: invokevirtual charAt : (I)C
    //   90: istore #4
    //   92: aload_0
    //   93: getstatic com/alibaba/fastjson/serializer/SerializerFeature.BrowserCompatible : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   96: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   99: ifeq -> 328
    //   102: iload #4
    //   104: bipush #8
    //   106: if_icmpeq -> 309
    //   109: iload #4
    //   111: bipush #12
    //   113: if_icmpeq -> 309
    //   116: iload #4
    //   118: bipush #10
    //   120: if_icmpeq -> 309
    //   123: iload #4
    //   125: bipush #13
    //   127: if_icmpeq -> 309
    //   130: iload #4
    //   132: bipush #9
    //   134: if_icmpeq -> 309
    //   137: iload #4
    //   139: bipush #34
    //   141: if_icmpeq -> 309
    //   144: iload #4
    //   146: bipush #47
    //   148: if_icmpeq -> 309
    //   151: iload #4
    //   153: bipush #92
    //   155: if_icmpne -> 161
    //   158: goto -> 309
    //   161: iload #4
    //   163: bipush #32
    //   165: if_icmpge -> 227
    //   168: aload_0
    //   169: bipush #92
    //   171: invokevirtual write : (C)V
    //   174: aload_0
    //   175: bipush #117
    //   177: invokevirtual write : (C)V
    //   180: aload_0
    //   181: bipush #48
    //   183: invokevirtual write : (C)V
    //   186: aload_0
    //   187: bipush #48
    //   189: invokevirtual write : (C)V
    //   192: getstatic com/alibaba/fastjson/util/IOUtils.ASCII_CHARS : [C
    //   195: astore #19
    //   197: iload #4
    //   199: iconst_2
    //   200: imul
    //   201: istore #6
    //   203: aload_0
    //   204: aload #19
    //   206: iload #6
    //   208: caload
    //   209: invokevirtual write : (C)V
    //   212: aload_0
    //   213: getstatic com/alibaba/fastjson/util/IOUtils.ASCII_CHARS : [C
    //   216: iload #6
    //   218: iconst_1
    //   219: iadd
    //   220: caload
    //   221: invokevirtual write : (C)V
    //   224: goto -> 388
    //   227: iload #4
    //   229: bipush #127
    //   231: if_icmplt -> 382
    //   234: aload_0
    //   235: bipush #92
    //   237: invokevirtual write : (C)V
    //   240: aload_0
    //   241: bipush #117
    //   243: invokevirtual write : (C)V
    //   246: aload_0
    //   247: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   250: iload #4
    //   252: bipush #12
    //   254: iushr
    //   255: bipush #15
    //   257: iand
    //   258: caload
    //   259: invokevirtual write : (C)V
    //   262: aload_0
    //   263: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   266: iload #4
    //   268: bipush #8
    //   270: iushr
    //   271: bipush #15
    //   273: iand
    //   274: caload
    //   275: invokevirtual write : (C)V
    //   278: aload_0
    //   279: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   282: iload #4
    //   284: iconst_4
    //   285: iushr
    //   286: bipush #15
    //   288: iand
    //   289: caload
    //   290: invokevirtual write : (C)V
    //   293: aload_0
    //   294: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   297: iload #4
    //   299: bipush #15
    //   301: iand
    //   302: caload
    //   303: invokevirtual write : (C)V
    //   306: goto -> 388
    //   309: aload_0
    //   310: bipush #92
    //   312: invokevirtual write : (C)V
    //   315: aload_0
    //   316: getstatic com/alibaba/fastjson/util/IOUtils.replaceChars : [C
    //   319: iload #4
    //   321: caload
    //   322: invokevirtual write : (C)V
    //   325: goto -> 388
    //   328: iload #4
    //   330: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   333: arraylength
    //   334: if_icmpge -> 346
    //   337: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   340: iload #4
    //   342: baload
    //   343: ifne -> 363
    //   346: iload #4
    //   348: bipush #47
    //   350: if_icmpne -> 382
    //   353: aload_0
    //   354: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteSlashAsSpecial : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   357: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   360: ifeq -> 382
    //   363: aload_0
    //   364: bipush #92
    //   366: invokevirtual write : (C)V
    //   369: aload_0
    //   370: getstatic com/alibaba/fastjson/util/IOUtils.replaceChars : [C
    //   373: iload #4
    //   375: caload
    //   376: invokevirtual write : (C)V
    //   379: goto -> 388
    //   382: aload_0
    //   383: iload #4
    //   385: invokevirtual write : (C)V
    //   388: iinc #5, 1
    //   391: goto -> 75
    //   394: aload_0
    //   395: bipush #34
    //   397: invokevirtual write : (C)V
    //   400: iload_2
    //   401: ifeq -> 409
    //   404: aload_0
    //   405: iload_2
    //   406: invokevirtual write : (C)V
    //   409: return
    //   410: aload_0
    //   411: iload #5
    //   413: invokevirtual expandCapacity : (I)V
    //   416: aload_0
    //   417: getfield count : I
    //   420: istore #6
    //   422: iload #6
    //   424: iconst_1
    //   425: iadd
    //   426: istore #11
    //   428: iload #11
    //   430: iload #7
    //   432: iadd
    //   433: istore #17
    //   435: aload_0
    //   436: getfield buf : [C
    //   439: astore #19
    //   441: aload #19
    //   443: iload #6
    //   445: bipush #34
    //   447: castore
    //   448: iconst_0
    //   449: istore #9
    //   451: aload_1
    //   452: iconst_0
    //   453: iload #7
    //   455: aload #19
    //   457: iload #11
    //   459: invokevirtual getChars : (II[CI)V
    //   462: aload_0
    //   463: iload #5
    //   465: putfield count : I
    //   468: aload_0
    //   469: getstatic com/alibaba/fastjson/serializer/SerializerFeature.BrowserCompatible : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   472: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   475: istore #18
    //   477: iconst_m1
    //   478: istore #6
    //   480: iload #18
    //   482: ifeq -> 1145
    //   485: iload #11
    //   487: istore #7
    //   489: iload #5
    //   491: istore #9
    //   493: iload #7
    //   495: istore #5
    //   497: iload #5
    //   499: iload #17
    //   501: if_icmpge -> 637
    //   504: aload_0
    //   505: getfield buf : [C
    //   508: iload #5
    //   510: caload
    //   511: istore #10
    //   513: iload #10
    //   515: bipush #34
    //   517: if_icmpeq -> 609
    //   520: iload #10
    //   522: bipush #47
    //   524: if_icmpeq -> 609
    //   527: iload #10
    //   529: bipush #92
    //   531: if_icmpne -> 537
    //   534: goto -> 609
    //   537: iload #10
    //   539: bipush #8
    //   541: if_icmpeq -> 609
    //   544: iload #10
    //   546: bipush #12
    //   548: if_icmpeq -> 609
    //   551: iload #10
    //   553: bipush #10
    //   555: if_icmpeq -> 609
    //   558: iload #10
    //   560: bipush #13
    //   562: if_icmpeq -> 609
    //   565: iload #10
    //   567: bipush #9
    //   569: if_icmpne -> 575
    //   572: goto -> 609
    //   575: iload #10
    //   577: bipush #32
    //   579: if_icmpge -> 591
    //   582: iload #9
    //   584: iconst_5
    //   585: iadd
    //   586: istore #6
    //   588: goto -> 615
    //   591: iload #9
    //   593: istore #8
    //   595: iload #6
    //   597: istore #7
    //   599: iload #10
    //   601: bipush #127
    //   603: if_icmplt -> 623
    //   606: goto -> 582
    //   609: iload #9
    //   611: iconst_1
    //   612: iadd
    //   613: istore #6
    //   615: iload #5
    //   617: istore #7
    //   619: iload #6
    //   621: istore #8
    //   623: iinc #5, 1
    //   626: iload #8
    //   628: istore #9
    //   630: iload #7
    //   632: istore #6
    //   634: goto -> 497
    //   637: iload #9
    //   639: aload_0
    //   640: getfield buf : [C
    //   643: arraylength
    //   644: if_icmple -> 653
    //   647: aload_0
    //   648: iload #9
    //   650: invokevirtual expandCapacity : (I)V
    //   653: aload_0
    //   654: iload #9
    //   656: putfield count : I
    //   659: iload #17
    //   661: istore #7
    //   663: iload #6
    //   665: iload #11
    //   667: if_icmplt -> 1098
    //   670: aload_0
    //   671: getfield buf : [C
    //   674: astore_1
    //   675: aload_1
    //   676: iload #6
    //   678: caload
    //   679: istore #4
    //   681: iload #4
    //   683: bipush #8
    //   685: if_icmpeq -> 1037
    //   688: iload #4
    //   690: bipush #12
    //   692: if_icmpeq -> 1037
    //   695: iload #4
    //   697: bipush #10
    //   699: if_icmpeq -> 1037
    //   702: iload #4
    //   704: bipush #13
    //   706: if_icmpeq -> 1037
    //   709: iload #4
    //   711: bipush #9
    //   713: if_icmpne -> 719
    //   716: goto -> 1037
    //   719: iload #4
    //   721: bipush #34
    //   723: if_icmpeq -> 993
    //   726: iload #4
    //   728: bipush #47
    //   730: if_icmpeq -> 993
    //   733: iload #4
    //   735: bipush #92
    //   737: if_icmpne -> 743
    //   740: goto -> 993
    //   743: iload #4
    //   745: bipush #32
    //   747: if_icmpge -> 860
    //   750: iload #6
    //   752: iconst_1
    //   753: iadd
    //   754: istore #5
    //   756: aload_1
    //   757: iload #5
    //   759: aload_1
    //   760: iload #6
    //   762: bipush #6
    //   764: iadd
    //   765: iload #7
    //   767: iload #6
    //   769: isub
    //   770: iconst_1
    //   771: isub
    //   772: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   775: aload_0
    //   776: getfield buf : [C
    //   779: astore #19
    //   781: aload #19
    //   783: iload #6
    //   785: bipush #92
    //   787: castore
    //   788: aload #19
    //   790: iload #5
    //   792: bipush #117
    //   794: castore
    //   795: aload #19
    //   797: iload #6
    //   799: iconst_2
    //   800: iadd
    //   801: bipush #48
    //   803: castore
    //   804: aload #19
    //   806: iload #6
    //   808: iconst_3
    //   809: iadd
    //   810: bipush #48
    //   812: castore
    //   813: getstatic com/alibaba/fastjson/util/IOUtils.ASCII_CHARS : [C
    //   816: astore_1
    //   817: iload #4
    //   819: iconst_2
    //   820: imul
    //   821: istore #5
    //   823: aload #19
    //   825: iload #6
    //   827: iconst_4
    //   828: iadd
    //   829: aload_1
    //   830: iload #5
    //   832: caload
    //   833: castore
    //   834: aload_0
    //   835: getfield buf : [C
    //   838: iload #6
    //   840: iconst_5
    //   841: iadd
    //   842: getstatic com/alibaba/fastjson/util/IOUtils.ASCII_CHARS : [C
    //   845: iload #5
    //   847: iconst_1
    //   848: iadd
    //   849: caload
    //   850: castore
    //   851: iload #7
    //   853: iconst_5
    //   854: iadd
    //   855: istore #5
    //   857: goto -> 1088
    //   860: iload #7
    //   862: istore #5
    //   864: iload #4
    //   866: bipush #127
    //   868: if_icmplt -> 1088
    //   871: iload #6
    //   873: iconst_1
    //   874: iadd
    //   875: istore #5
    //   877: aload_1
    //   878: iload #5
    //   880: aload_1
    //   881: iload #6
    //   883: bipush #6
    //   885: iadd
    //   886: iload #7
    //   888: iload #6
    //   890: isub
    //   891: iconst_1
    //   892: isub
    //   893: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   896: aload_0
    //   897: getfield buf : [C
    //   900: astore_1
    //   901: aload_1
    //   902: iload #6
    //   904: bipush #92
    //   906: castore
    //   907: aload_1
    //   908: iload #5
    //   910: bipush #117
    //   912: castore
    //   913: aload_1
    //   914: iload #6
    //   916: iconst_2
    //   917: iadd
    //   918: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   921: iload #4
    //   923: bipush #12
    //   925: iushr
    //   926: bipush #15
    //   928: iand
    //   929: caload
    //   930: castore
    //   931: aload_0
    //   932: getfield buf : [C
    //   935: iload #6
    //   937: iconst_3
    //   938: iadd
    //   939: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   942: iload #4
    //   944: bipush #8
    //   946: iushr
    //   947: bipush #15
    //   949: iand
    //   950: caload
    //   951: castore
    //   952: aload_0
    //   953: getfield buf : [C
    //   956: iload #6
    //   958: iconst_4
    //   959: iadd
    //   960: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   963: iload #4
    //   965: iconst_4
    //   966: iushr
    //   967: bipush #15
    //   969: iand
    //   970: caload
    //   971: castore
    //   972: aload_0
    //   973: getfield buf : [C
    //   976: iload #6
    //   978: iconst_5
    //   979: iadd
    //   980: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   983: iload #4
    //   985: bipush #15
    //   987: iand
    //   988: caload
    //   989: castore
    //   990: goto -> 851
    //   993: iload #6
    //   995: iconst_1
    //   996: iadd
    //   997: istore #5
    //   999: aload_1
    //   1000: iload #5
    //   1002: aload_1
    //   1003: iload #6
    //   1005: iconst_2
    //   1006: iadd
    //   1007: iload #7
    //   1009: iload #6
    //   1011: isub
    //   1012: iconst_1
    //   1013: isub
    //   1014: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   1017: aload_0
    //   1018: getfield buf : [C
    //   1021: astore_1
    //   1022: aload_1
    //   1023: iload #6
    //   1025: bipush #92
    //   1027: castore
    //   1028: aload_1
    //   1029: iload #5
    //   1031: iload #4
    //   1033: castore
    //   1034: goto -> 1082
    //   1037: iload #6
    //   1039: iconst_1
    //   1040: iadd
    //   1041: istore #5
    //   1043: aload_1
    //   1044: iload #5
    //   1046: aload_1
    //   1047: iload #6
    //   1049: iconst_2
    //   1050: iadd
    //   1051: iload #7
    //   1053: iload #6
    //   1055: isub
    //   1056: iconst_1
    //   1057: isub
    //   1058: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   1061: aload_0
    //   1062: getfield buf : [C
    //   1065: astore_1
    //   1066: aload_1
    //   1067: iload #6
    //   1069: bipush #92
    //   1071: castore
    //   1072: aload_1
    //   1073: iload #5
    //   1075: getstatic com/alibaba/fastjson/util/IOUtils.replaceChars : [C
    //   1078: iload #4
    //   1080: caload
    //   1081: castore
    //   1082: iload #7
    //   1084: iconst_1
    //   1085: iadd
    //   1086: istore #5
    //   1088: iinc #6, -1
    //   1091: iload #5
    //   1093: istore #7
    //   1095: goto -> 663
    //   1098: iload_2
    //   1099: ifeq -> 1131
    //   1102: aload_0
    //   1103: getfield buf : [C
    //   1106: astore_1
    //   1107: aload_0
    //   1108: getfield count : I
    //   1111: istore #5
    //   1113: aload_1
    //   1114: iload #5
    //   1116: iconst_2
    //   1117: isub
    //   1118: bipush #34
    //   1120: castore
    //   1121: aload_1
    //   1122: iload #5
    //   1124: iconst_1
    //   1125: isub
    //   1126: iload_2
    //   1127: castore
    //   1128: goto -> 1144
    //   1131: aload_0
    //   1132: getfield buf : [C
    //   1135: aload_0
    //   1136: getfield count : I
    //   1139: iconst_1
    //   1140: isub
    //   1141: bipush #34
    //   1143: castore
    //   1144: return
    //   1145: iload_3
    //   1146: ifeq -> 2241
    //   1149: iconst_0
    //   1150: istore #12
    //   1152: iconst_m1
    //   1153: istore #6
    //   1155: iconst_m1
    //   1156: istore #8
    //   1158: iload #11
    //   1160: istore #10
    //   1162: iload #5
    //   1164: istore #7
    //   1166: iload #10
    //   1168: istore #5
    //   1170: iload #5
    //   1172: iload #17
    //   1174: if_icmpge -> 1466
    //   1177: aload_0
    //   1178: getfield buf : [C
    //   1181: iload #5
    //   1183: caload
    //   1184: istore #4
    //   1186: iload #4
    //   1188: sipush #8232
    //   1191: if_icmpne -> 1255
    //   1194: iinc #12, 1
    //   1197: iload #7
    //   1199: iconst_4
    //   1200: iadd
    //   1201: istore #9
    //   1203: iload #9
    //   1205: istore #7
    //   1207: iload #6
    //   1209: istore #10
    //   1211: iload #12
    //   1213: istore #8
    //   1215: iload #6
    //   1217: iconst_m1
    //   1218: if_icmpne -> 1236
    //   1221: iload #12
    //   1223: istore #8
    //   1225: iload #9
    //   1227: istore #7
    //   1229: iload #5
    //   1231: istore #10
    //   1233: goto -> 1236
    //   1236: iload #5
    //   1238: istore #15
    //   1240: iload #4
    //   1242: istore #14
    //   1244: iload #7
    //   1246: istore #13
    //   1248: iload #8
    //   1250: istore #16
    //   1252: goto -> 1440
    //   1255: iload #4
    //   1257: bipush #93
    //   1259: if_icmplt -> 1343
    //   1262: iload #7
    //   1264: istore #13
    //   1266: iload #9
    //   1268: istore #14
    //   1270: iload #6
    //   1272: istore #10
    //   1274: iload #8
    //   1276: istore #15
    //   1278: iload #12
    //   1280: istore #16
    //   1282: iload #4
    //   1284: bipush #127
    //   1286: if_icmplt -> 1440
    //   1289: iload #7
    //   1291: istore #13
    //   1293: iload #9
    //   1295: istore #14
    //   1297: iload #6
    //   1299: istore #10
    //   1301: iload #8
    //   1303: istore #15
    //   1305: iload #12
    //   1307: istore #16
    //   1309: iload #4
    //   1311: sipush #160
    //   1314: if_icmpgt -> 1440
    //   1317: iload #6
    //   1319: istore #10
    //   1321: iload #6
    //   1323: iconst_m1
    //   1324: if_icmpne -> 1331
    //   1327: iload #5
    //   1329: istore #10
    //   1331: iload #12
    //   1333: iconst_1
    //   1334: iadd
    //   1335: istore #8
    //   1337: iinc #7, 4
    //   1340: goto -> 1236
    //   1343: iload #7
    //   1345: istore #13
    //   1347: iload #9
    //   1349: istore #14
    //   1351: iload #6
    //   1353: istore #10
    //   1355: iload #8
    //   1357: istore #15
    //   1359: iload #12
    //   1361: istore #16
    //   1363: iload #4
    //   1365: aload_0
    //   1366: getfield features : I
    //   1369: invokestatic isSpecial : (CI)Z
    //   1372: ifeq -> 1440
    //   1375: iinc #12, 1
    //   1378: iload #7
    //   1380: istore #9
    //   1382: iload #4
    //   1384: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   1387: arraylength
    //   1388: if_icmpge -> 1411
    //   1391: iload #7
    //   1393: istore #9
    //   1395: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   1398: iload #4
    //   1400: baload
    //   1401: iconst_4
    //   1402: if_icmpne -> 1411
    //   1405: iload #7
    //   1407: iconst_4
    //   1408: iadd
    //   1409: istore #9
    //   1411: iload #9
    //   1413: istore #7
    //   1415: iload #6
    //   1417: istore #10
    //   1419: iload #12
    //   1421: istore #8
    //   1423: iload #6
    //   1425: iconst_m1
    //   1426: if_icmpne -> 1236
    //   1429: iload #9
    //   1431: istore #7
    //   1433: iload #12
    //   1435: istore #8
    //   1437: goto -> 1229
    //   1440: iinc #5, 1
    //   1443: iload #13
    //   1445: istore #7
    //   1447: iload #14
    //   1449: istore #9
    //   1451: iload #10
    //   1453: istore #6
    //   1455: iload #15
    //   1457: istore #8
    //   1459: iload #16
    //   1461: istore #12
    //   1463: goto -> 1170
    //   1466: iload #12
    //   1468: ifle -> 2241
    //   1471: iload #7
    //   1473: iload #12
    //   1475: iadd
    //   1476: istore #5
    //   1478: iload #5
    //   1480: aload_0
    //   1481: getfield buf : [C
    //   1484: arraylength
    //   1485: if_icmple -> 1494
    //   1488: aload_0
    //   1489: iload #5
    //   1491: invokevirtual expandCapacity : (I)V
    //   1494: aload_0
    //   1495: iload #5
    //   1497: putfield count : I
    //   1500: iload #12
    //   1502: iconst_1
    //   1503: if_icmpne -> 1812
    //   1506: iload #9
    //   1508: sipush #8232
    //   1511: if_icmpne -> 1599
    //   1514: iload #8
    //   1516: iconst_1
    //   1517: iadd
    //   1518: istore #5
    //   1520: aload_0
    //   1521: getfield buf : [C
    //   1524: astore_1
    //   1525: aload_1
    //   1526: iload #5
    //   1528: aload_1
    //   1529: iload #8
    //   1531: bipush #6
    //   1533: iadd
    //   1534: iload #17
    //   1536: iload #8
    //   1538: isub
    //   1539: iconst_1
    //   1540: isub
    //   1541: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   1544: aload_0
    //   1545: getfield buf : [C
    //   1548: astore_1
    //   1549: aload_1
    //   1550: iload #8
    //   1552: bipush #92
    //   1554: castore
    //   1555: aload_1
    //   1556: iload #5
    //   1558: bipush #117
    //   1560: castore
    //   1561: iinc #5, 1
    //   1564: aload_1
    //   1565: iload #5
    //   1567: bipush #50
    //   1569: castore
    //   1570: iinc #5, 1
    //   1573: aload_1
    //   1574: iload #5
    //   1576: bipush #48
    //   1578: castore
    //   1579: iinc #5, 1
    //   1582: aload_1
    //   1583: iload #5
    //   1585: bipush #50
    //   1587: castore
    //   1588: aload_1
    //   1589: iload #5
    //   1591: iconst_1
    //   1592: iadd
    //   1593: bipush #56
    //   1595: castore
    //   1596: goto -> 2241
    //   1599: iload #9
    //   1601: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   1604: arraylength
    //   1605: if_icmpge -> 1759
    //   1608: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   1611: iload #9
    //   1613: baload
    //   1614: iconst_4
    //   1615: if_icmpne -> 1759
    //   1618: iload #8
    //   1620: iconst_1
    //   1621: iadd
    //   1622: istore #5
    //   1624: aload_0
    //   1625: getfield buf : [C
    //   1628: astore_1
    //   1629: aload_1
    //   1630: iload #5
    //   1632: aload_1
    //   1633: iload #8
    //   1635: bipush #6
    //   1637: iadd
    //   1638: iload #17
    //   1640: iload #8
    //   1642: isub
    //   1643: iconst_1
    //   1644: isub
    //   1645: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   1648: aload_0
    //   1649: getfield buf : [C
    //   1652: astore_1
    //   1653: aload_1
    //   1654: iload #8
    //   1656: bipush #92
    //   1658: castore
    //   1659: iload #5
    //   1661: iconst_1
    //   1662: iadd
    //   1663: istore #6
    //   1665: aload_1
    //   1666: iload #5
    //   1668: bipush #117
    //   1670: castore
    //   1671: iload #6
    //   1673: iconst_1
    //   1674: iadd
    //   1675: istore #5
    //   1677: aload_1
    //   1678: iload #6
    //   1680: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1683: iload #9
    //   1685: bipush #12
    //   1687: iushr
    //   1688: bipush #15
    //   1690: iand
    //   1691: caload
    //   1692: castore
    //   1693: aload_0
    //   1694: getfield buf : [C
    //   1697: astore_1
    //   1698: iload #5
    //   1700: iconst_1
    //   1701: iadd
    //   1702: istore #6
    //   1704: aload_1
    //   1705: iload #5
    //   1707: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1710: iload #9
    //   1712: bipush #8
    //   1714: iushr
    //   1715: bipush #15
    //   1717: iand
    //   1718: caload
    //   1719: castore
    //   1720: aload_0
    //   1721: getfield buf : [C
    //   1724: iload #6
    //   1726: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1729: iload #9
    //   1731: iconst_4
    //   1732: iushr
    //   1733: bipush #15
    //   1735: iand
    //   1736: caload
    //   1737: castore
    //   1738: aload_0
    //   1739: getfield buf : [C
    //   1742: iload #6
    //   1744: iconst_1
    //   1745: iadd
    //   1746: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1749: iload #9
    //   1751: bipush #15
    //   1753: iand
    //   1754: caload
    //   1755: castore
    //   1756: goto -> 2241
    //   1759: iload #8
    //   1761: iconst_1
    //   1762: iadd
    //   1763: istore #5
    //   1765: aload_0
    //   1766: getfield buf : [C
    //   1769: astore_1
    //   1770: aload_1
    //   1771: iload #5
    //   1773: aload_1
    //   1774: iload #8
    //   1776: iconst_2
    //   1777: iadd
    //   1778: iload #17
    //   1780: iload #8
    //   1782: isub
    //   1783: iconst_1
    //   1784: isub
    //   1785: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   1788: aload_0
    //   1789: getfield buf : [C
    //   1792: astore_1
    //   1793: aload_1
    //   1794: iload #8
    //   1796: bipush #92
    //   1798: castore
    //   1799: aload_1
    //   1800: iload #5
    //   1802: getstatic com/alibaba/fastjson/util/IOUtils.replaceChars : [C
    //   1805: iload #9
    //   1807: caload
    //   1808: castore
    //   1809: goto -> 2241
    //   1812: iload #12
    //   1814: iconst_1
    //   1815: if_icmple -> 2241
    //   1818: iload #6
    //   1820: iload #11
    //   1822: isub
    //   1823: istore #7
    //   1825: iload #6
    //   1827: istore #5
    //   1829: iload #7
    //   1831: istore #6
    //   1833: iload #6
    //   1835: aload_1
    //   1836: invokevirtual length : ()I
    //   1839: if_icmpge -> 2241
    //   1842: aload_1
    //   1843: iload #6
    //   1845: invokevirtual charAt : (I)C
    //   1848: istore #4
    //   1850: iload #4
    //   1852: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   1855: arraylength
    //   1856: if_icmpge -> 1874
    //   1859: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   1862: iload #4
    //   1864: baload
    //   1865: ifne -> 1871
    //   1868: goto -> 1874
    //   1871: goto -> 1891
    //   1874: iload #4
    //   1876: bipush #47
    //   1878: if_icmpne -> 2074
    //   1881: aload_0
    //   1882: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteSlashAsSpecial : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   1885: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   1888: ifeq -> 2074
    //   1891: aload_0
    //   1892: getfield buf : [C
    //   1895: astore #19
    //   1897: iload #5
    //   1899: iconst_1
    //   1900: iadd
    //   1901: istore #7
    //   1903: aload #19
    //   1905: iload #5
    //   1907: bipush #92
    //   1909: castore
    //   1910: getstatic com/alibaba/fastjson/util/IOUtils.specicalFlags_doubleQuotes : [B
    //   1913: iload #4
    //   1915: baload
    //   1916: iconst_4
    //   1917: if_icmpne -> 2048
    //   1920: aload_0
    //   1921: getfield buf : [C
    //   1924: astore #19
    //   1926: iload #7
    //   1928: iconst_1
    //   1929: iadd
    //   1930: istore #5
    //   1932: aload #19
    //   1934: iload #7
    //   1936: bipush #117
    //   1938: castore
    //   1939: iload #5
    //   1941: iconst_1
    //   1942: iadd
    //   1943: istore #7
    //   1945: aload #19
    //   1947: iload #5
    //   1949: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1952: iload #4
    //   1954: bipush #12
    //   1956: iushr
    //   1957: bipush #15
    //   1959: iand
    //   1960: caload
    //   1961: castore
    //   1962: aload_0
    //   1963: getfield buf : [C
    //   1966: astore #19
    //   1968: iload #7
    //   1970: iconst_1
    //   1971: iadd
    //   1972: istore #5
    //   1974: aload #19
    //   1976: iload #7
    //   1978: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   1981: iload #4
    //   1983: bipush #8
    //   1985: iushr
    //   1986: bipush #15
    //   1988: iand
    //   1989: caload
    //   1990: castore
    //   1991: aload_0
    //   1992: getfield buf : [C
    //   1995: astore #19
    //   1997: iload #5
    //   1999: iconst_1
    //   2000: iadd
    //   2001: istore #7
    //   2003: aload #19
    //   2005: iload #5
    //   2007: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   2010: iload #4
    //   2012: iconst_4
    //   2013: iushr
    //   2014: bipush #15
    //   2016: iand
    //   2017: caload
    //   2018: castore
    //   2019: aload_0
    //   2020: getfield buf : [C
    //   2023: astore #19
    //   2025: iload #7
    //   2027: iconst_1
    //   2028: iadd
    //   2029: istore #5
    //   2031: aload #19
    //   2033: iload #7
    //   2035: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   2038: iload #4
    //   2040: bipush #15
    //   2042: iand
    //   2043: caload
    //   2044: castore
    //   2045: goto -> 2071
    //   2048: aload_0
    //   2049: getfield buf : [C
    //   2052: astore #19
    //   2054: iload #7
    //   2056: iconst_1
    //   2057: iadd
    //   2058: istore #5
    //   2060: aload #19
    //   2062: iload #7
    //   2064: getstatic com/alibaba/fastjson/util/IOUtils.replaceChars : [C
    //   2067: iload #4
    //   2069: caload
    //   2070: castore
    //   2071: goto -> 2235
    //   2074: iload #4
    //   2076: sipush #8232
    //   2079: if_icmpne -> 2223
    //   2082: aload_0
    //   2083: getfield buf : [C
    //   2086: astore #19
    //   2088: iload #5
    //   2090: iconst_1
    //   2091: iadd
    //   2092: istore #7
    //   2094: aload #19
    //   2096: iload #5
    //   2098: bipush #92
    //   2100: castore
    //   2101: iload #7
    //   2103: iconst_1
    //   2104: iadd
    //   2105: istore #5
    //   2107: aload #19
    //   2109: iload #7
    //   2111: bipush #117
    //   2113: castore
    //   2114: iload #5
    //   2116: iconst_1
    //   2117: iadd
    //   2118: istore #7
    //   2120: aload #19
    //   2122: iload #5
    //   2124: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   2127: iload #4
    //   2129: bipush #12
    //   2131: iushr
    //   2132: bipush #15
    //   2134: iand
    //   2135: caload
    //   2136: castore
    //   2137: aload_0
    //   2138: getfield buf : [C
    //   2141: astore #19
    //   2143: iload #7
    //   2145: iconst_1
    //   2146: iadd
    //   2147: istore #5
    //   2149: aload #19
    //   2151: iload #7
    //   2153: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   2156: iload #4
    //   2158: bipush #8
    //   2160: iushr
    //   2161: bipush #15
    //   2163: iand
    //   2164: caload
    //   2165: castore
    //   2166: aload_0
    //   2167: getfield buf : [C
    //   2170: astore #19
    //   2172: iload #5
    //   2174: iconst_1
    //   2175: iadd
    //   2176: istore #7
    //   2178: aload #19
    //   2180: iload #5
    //   2182: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   2185: iload #4
    //   2187: iconst_4
    //   2188: iushr
    //   2189: bipush #15
    //   2191: iand
    //   2192: caload
    //   2193: castore
    //   2194: aload_0
    //   2195: getfield buf : [C
    //   2198: astore #19
    //   2200: iload #7
    //   2202: iconst_1
    //   2203: iadd
    //   2204: istore #5
    //   2206: aload #19
    //   2208: iload #7
    //   2210: getstatic com/alibaba/fastjson/util/IOUtils.DIGITS : [C
    //   2213: iload #4
    //   2215: bipush #15
    //   2217: iand
    //   2218: caload
    //   2219: castore
    //   2220: goto -> 2235
    //   2223: aload_0
    //   2224: getfield buf : [C
    //   2227: iload #5
    //   2229: iload #4
    //   2231: castore
    //   2232: iinc #5, 1
    //   2235: iinc #6, 1
    //   2238: goto -> 1833
    //   2241: iload_2
    //   2242: ifeq -> 2274
    //   2245: aload_0
    //   2246: getfield buf : [C
    //   2249: astore_1
    //   2250: aload_0
    //   2251: getfield count : I
    //   2254: istore #5
    //   2256: aload_1
    //   2257: iload #5
    //   2259: iconst_2
    //   2260: isub
    //   2261: bipush #34
    //   2263: castore
    //   2264: aload_1
    //   2265: iload #5
    //   2267: iconst_1
    //   2268: isub
    //   2269: iload_2
    //   2270: castore
    //   2271: goto -> 2287
    //   2274: aload_0
    //   2275: getfield buf : [C
    //   2278: aload_0
    //   2279: getfield count : I
    //   2282: iconst_1
    //   2283: isub
    //   2284: bipush #34
    //   2286: castore
    //   2287: return
  }
  
  private void writeStringWithSingleQuote(String paramString) {
    // Byte code:
    //   0: iconst_0
    //   1: istore #8
    //   3: iconst_0
    //   4: istore_3
    //   5: aload_1
    //   6: ifnonnull -> 51
    //   9: aload_0
    //   10: getfield count : I
    //   13: iconst_4
    //   14: iadd
    //   15: istore_3
    //   16: iload_3
    //   17: aload_0
    //   18: getfield buf : [C
    //   21: arraylength
    //   22: if_icmple -> 30
    //   25: aload_0
    //   26: iload_3
    //   27: invokevirtual expandCapacity : (I)V
    //   30: ldc 'null'
    //   32: iconst_0
    //   33: iconst_4
    //   34: aload_0
    //   35: getfield buf : [C
    //   38: aload_0
    //   39: getfield count : I
    //   42: invokevirtual getChars : (II[CI)V
    //   45: aload_0
    //   46: iload_3
    //   47: putfield count : I
    //   50: return
    //   51: aload_1
    //   52: invokevirtual length : ()I
    //   55: istore #4
    //   57: aload_0
    //   58: getfield count : I
    //   61: iload #4
    //   63: iadd
    //   64: iconst_2
    //   65: iadd
    //   66: istore #13
    //   68: iload #13
    //   70: aload_0
    //   71: getfield buf : [C
    //   74: arraylength
    //   75: if_icmple -> 184
    //   78: aload_0
    //   79: getfield writer : Ljava/io/Writer;
    //   82: ifnull -> 178
    //   85: aload_0
    //   86: bipush #39
    //   88: invokevirtual write : (C)V
    //   91: iload_3
    //   92: aload_1
    //   93: invokevirtual length : ()I
    //   96: if_icmpge -> 171
    //   99: aload_1
    //   100: iload_3
    //   101: invokevirtual charAt : (I)C
    //   104: istore_2
    //   105: iload_2
    //   106: bipush #13
    //   108: if_icmple -> 150
    //   111: iload_2
    //   112: bipush #92
    //   114: if_icmpeq -> 150
    //   117: iload_2
    //   118: bipush #39
    //   120: if_icmpeq -> 150
    //   123: iload_2
    //   124: bipush #47
    //   126: if_icmpne -> 142
    //   129: aload_0
    //   130: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteSlashAsSpecial : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   133: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   136: ifeq -> 142
    //   139: goto -> 150
    //   142: aload_0
    //   143: iload_2
    //   144: invokevirtual write : (C)V
    //   147: goto -> 165
    //   150: aload_0
    //   151: bipush #92
    //   153: invokevirtual write : (C)V
    //   156: aload_0
    //   157: getstatic com/alibaba/fastjson/util/IOUtils.replaceChars : [C
    //   160: iload_2
    //   161: caload
    //   162: invokevirtual write : (C)V
    //   165: iinc #3, 1
    //   168: goto -> 91
    //   171: aload_0
    //   172: bipush #39
    //   174: invokevirtual write : (C)V
    //   177: return
    //   178: aload_0
    //   179: iload #13
    //   181: invokevirtual expandCapacity : (I)V
    //   184: aload_0
    //   185: getfield count : I
    //   188: istore_3
    //   189: iload_3
    //   190: iconst_1
    //   191: iadd
    //   192: istore #10
    //   194: iload #10
    //   196: iload #4
    //   198: iadd
    //   199: istore #12
    //   201: aload_0
    //   202: getfield buf : [C
    //   205: astore #14
    //   207: aload #14
    //   209: iload_3
    //   210: bipush #39
    //   212: castore
    //   213: aload_1
    //   214: iconst_0
    //   215: iload #4
    //   217: aload #14
    //   219: iload #10
    //   221: invokevirtual getChars : (II[CI)V
    //   224: aload_0
    //   225: iload #13
    //   227: putfield count : I
    //   230: iconst_m1
    //   231: istore #4
    //   233: iconst_0
    //   234: istore #5
    //   236: iload #10
    //   238: istore_3
    //   239: iload_3
    //   240: iload #12
    //   242: if_icmpge -> 346
    //   245: aload_0
    //   246: getfield buf : [C
    //   249: iload_3
    //   250: caload
    //   251: istore #11
    //   253: iload #11
    //   255: bipush #13
    //   257: if_icmple -> 315
    //   260: iload #11
    //   262: bipush #92
    //   264: if_icmpeq -> 315
    //   267: iload #11
    //   269: bipush #39
    //   271: if_icmpeq -> 315
    //   274: iload #8
    //   276: istore #9
    //   278: iload #5
    //   280: istore #7
    //   282: iload #4
    //   284: istore #6
    //   286: iload #11
    //   288: bipush #47
    //   290: if_icmpne -> 328
    //   293: iload #8
    //   295: istore #9
    //   297: iload #5
    //   299: istore #7
    //   301: iload #4
    //   303: istore #6
    //   305: aload_0
    //   306: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteSlashAsSpecial : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   309: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   312: ifeq -> 328
    //   315: iload #8
    //   317: iconst_1
    //   318: iadd
    //   319: istore #9
    //   321: iload_3
    //   322: istore #6
    //   324: iload #11
    //   326: istore #7
    //   328: iinc #3, 1
    //   331: iload #9
    //   333: istore #8
    //   335: iload #7
    //   337: istore #5
    //   339: iload #6
    //   341: istore #4
    //   343: goto -> 239
    //   346: iload #13
    //   348: iload #8
    //   350: iadd
    //   351: istore_3
    //   352: iload_3
    //   353: aload_0
    //   354: getfield buf : [C
    //   357: arraylength
    //   358: if_icmple -> 366
    //   361: aload_0
    //   362: iload_3
    //   363: invokevirtual expandCapacity : (I)V
    //   366: aload_0
    //   367: iload_3
    //   368: putfield count : I
    //   371: iload #8
    //   373: iconst_1
    //   374: if_icmpne -> 427
    //   377: aload_0
    //   378: getfield buf : [C
    //   381: astore_1
    //   382: iload #4
    //   384: iconst_1
    //   385: iadd
    //   386: istore_3
    //   387: aload_1
    //   388: iload_3
    //   389: aload_1
    //   390: iload #4
    //   392: iconst_2
    //   393: iadd
    //   394: iload #12
    //   396: iload #4
    //   398: isub
    //   399: iconst_1
    //   400: isub
    //   401: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   404: aload_0
    //   405: getfield buf : [C
    //   408: astore_1
    //   409: aload_1
    //   410: iload #4
    //   412: bipush #92
    //   414: castore
    //   415: aload_1
    //   416: iload_3
    //   417: getstatic com/alibaba/fastjson/util/IOUtils.replaceChars : [C
    //   420: iload #5
    //   422: caload
    //   423: castore
    //   424: goto -> 617
    //   427: iload #8
    //   429: iconst_1
    //   430: if_icmple -> 617
    //   433: aload_0
    //   434: getfield buf : [C
    //   437: astore_1
    //   438: iload #4
    //   440: iconst_1
    //   441: iadd
    //   442: istore #6
    //   444: aload_1
    //   445: iload #6
    //   447: aload_1
    //   448: iload #4
    //   450: iconst_2
    //   451: iadd
    //   452: iload #12
    //   454: iload #4
    //   456: isub
    //   457: iconst_1
    //   458: isub
    //   459: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   462: aload_0
    //   463: getfield buf : [C
    //   466: astore_1
    //   467: aload_1
    //   468: iload #4
    //   470: bipush #92
    //   472: castore
    //   473: aload_1
    //   474: iload #6
    //   476: getstatic com/alibaba/fastjson/util/IOUtils.replaceChars : [C
    //   479: iload #5
    //   481: caload
    //   482: castore
    //   483: iload #12
    //   485: iconst_1
    //   486: iadd
    //   487: istore_3
    //   488: iload #6
    //   490: iconst_2
    //   491: isub
    //   492: istore #4
    //   494: iload #4
    //   496: iload #10
    //   498: if_icmplt -> 617
    //   501: aload_0
    //   502: getfield buf : [C
    //   505: iload #4
    //   507: caload
    //   508: istore #6
    //   510: iload #6
    //   512: bipush #13
    //   514: if_icmple -> 554
    //   517: iload #6
    //   519: bipush #92
    //   521: if_icmpeq -> 554
    //   524: iload #6
    //   526: bipush #39
    //   528: if_icmpeq -> 554
    //   531: iload_3
    //   532: istore #5
    //   534: iload #6
    //   536: bipush #47
    //   538: if_icmpne -> 608
    //   541: iload_3
    //   542: istore #5
    //   544: aload_0
    //   545: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteSlashAsSpecial : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   548: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   551: ifeq -> 608
    //   554: aload_0
    //   555: getfield buf : [C
    //   558: astore_1
    //   559: iload #4
    //   561: iconst_1
    //   562: iadd
    //   563: istore #5
    //   565: aload_1
    //   566: iload #5
    //   568: aload_1
    //   569: iload #4
    //   571: iconst_2
    //   572: iadd
    //   573: iload_3
    //   574: iload #4
    //   576: isub
    //   577: iconst_1
    //   578: isub
    //   579: invokestatic arraycopy : (Ljava/lang/Object;ILjava/lang/Object;II)V
    //   582: aload_0
    //   583: getfield buf : [C
    //   586: astore_1
    //   587: aload_1
    //   588: iload #4
    //   590: bipush #92
    //   592: castore
    //   593: aload_1
    //   594: iload #5
    //   596: getstatic com/alibaba/fastjson/util/IOUtils.replaceChars : [C
    //   599: iload #6
    //   601: caload
    //   602: castore
    //   603: iload_3
    //   604: iconst_1
    //   605: iadd
    //   606: istore #5
    //   608: iinc #4, -1
    //   611: iload #5
    //   613: istore_3
    //   614: goto -> 494
    //   617: aload_0
    //   618: getfield buf : [C
    //   621: aload_0
    //   622: getfield count : I
    //   625: iconst_1
    //   626: isub
    //   627: bipush #39
    //   629: castore
    //   630: return
  }
  
  public SerializeWriter append(char paramChar) {
    write(paramChar);
    return this;
  }
  
  public SerializeWriter append(CharSequence paramCharSequence) {
    if (paramCharSequence == null) {
      paramCharSequence = "null";
    } else {
      paramCharSequence = paramCharSequence.toString();
    } 
    write((String)paramCharSequence, 0, paramCharSequence.length());
    return this;
  }
  
  public SerializeWriter append(CharSequence paramCharSequence, int paramInt1, int paramInt2) {
    CharSequence charSequence = paramCharSequence;
    if (paramCharSequence == null)
      charSequence = "null"; 
    paramCharSequence = charSequence.subSequence(paramInt1, paramInt2).toString();
    write((String)paramCharSequence, 0, paramCharSequence.length());
    return this;
  }
  
  public void close() {
    if (this.writer != null && this.count > 0)
      flush(); 
    if (this.buf.length <= 8192)
      bufLocal.set((SoftReference)new SoftReference<char>(this.buf)); 
    this.buf = null;
  }
  
  public void config(SerializerFeature paramSerializerFeature, boolean paramBoolean) {
    if (paramBoolean) {
      int i = this.features;
      this.features = paramSerializerFeature.getMask() | i;
    } else {
      int i = this.features;
      this.features = (paramSerializerFeature.getMask() ^ 0xFFFFFFFF) & i;
    } 
  }
  
  public void expandCapacity(int paramInt) {
    char[] arrayOfChar2 = this.buf;
    int i = arrayOfChar2.length * 3 / 2 + 1;
    if (i >= paramInt)
      paramInt = i; 
    char[] arrayOfChar1 = new char[paramInt];
    System.arraycopy(arrayOfChar2, 0, arrayOfChar1, 0, this.count);
    this.buf = arrayOfChar1;
  }
  
  public void flush() {
    Writer writer = this.writer;
    if (writer == null)
      return; 
    try {
      writer.write(this.buf, 0, this.count);
      this.writer.flush();
      this.count = 0;
      return;
    } catch (IOException iOException) {
      throw new JSONException(iOException.getMessage(), iOException);
    } 
  }
  
  public int getBufferLength() {
    return this.buf.length;
  }
  
  public boolean isEnabled(SerializerFeature paramSerializerFeature) {
    return SerializerFeature.isEnabled(this.features, paramSerializerFeature);
  }
  
  public void reset() {
    this.count = 0;
  }
  
  public int size() {
    return this.count;
  }
  
  public byte[] toBytes(String paramString) {
    if (this.writer == null) {
      String str = paramString;
      if (paramString == null)
        str = "UTF-8"; 
      try {
        paramString = new String();
        this(this.buf, 0, this.count);
        return paramString.getBytes(str);
      } catch (UnsupportedEncodingException unsupportedEncodingException) {
        throw new JSONException("toBytes error", unsupportedEncodingException);
      } 
    } 
    throw new UnsupportedOperationException("writer not null");
  }
  
  public char[] toCharArray() {
    if (this.writer == null) {
      int i = this.count;
      char[] arrayOfChar = new char[i];
      System.arraycopy(this.buf, 0, arrayOfChar, 0, i);
      return arrayOfChar;
    } 
    throw new UnsupportedOperationException("writer not null");
  }
  
  public String toString() {
    return new String(this.buf, 0, this.count);
  }
  
  public void write(char paramChar) {
    int j = this.count;
    int i = 1;
    if (++j > this.buf.length)
      if (this.writer == null) {
        expandCapacity(j);
      } else {
        flush();
        this.buf[this.count] = paramChar;
        this.count = i;
      }  
    i = j;
    this.buf[this.count] = paramChar;
    this.count = i;
  }
  
  public void write(int paramInt) {
    int j = this.count;
    int i = 1;
    if (++j > this.buf.length)
      if (this.writer == null) {
        expandCapacity(j);
      } else {
        flush();
        this.buf[this.count] = (char)paramInt;
        this.count = i;
      }  
    i = j;
    this.buf[this.count] = (char)paramInt;
    this.count = i;
  }
  
  public void write(String paramString) {
    if (paramString == null) {
      writeNull();
      return;
    } 
    write(paramString, 0, paramString.length());
  }
  
  public void write(String paramString, int paramInt1, int paramInt2) {
    int m = this.count + paramInt2;
    int i = m;
    int j = paramInt1;
    int k = paramInt2;
    if (m > this.buf.length) {
      i = paramInt1;
      j = paramInt2;
      if (this.writer == null) {
        expandCapacity(m);
        i = m;
        j = paramInt1;
        k = paramInt2;
      } else {
        while (true) {
          char[] arrayOfChar = this.buf;
          paramInt2 = arrayOfChar.length;
          paramInt1 = this.count;
          k = paramInt2 - paramInt1;
          paramInt2 = i + k;
          paramString.getChars(i, paramInt2, arrayOfChar, paramInt1);
          this.count = this.buf.length;
          flush();
          paramInt1 = j - k;
          if (paramInt1 <= this.buf.length) {
            i = paramInt1;
            j = paramInt2;
            k = paramInt1;
            break;
          } 
          i = paramInt2;
          j = paramInt1;
        } 
      } 
    } 
    paramString.getChars(j, k + j, this.buf, this.count);
    this.count = i;
  }
  
  public void write(boolean paramBoolean) {
    if (paramBoolean) {
      write("true");
    } else {
      write("false");
    } 
  }
  
  public void write(char[] paramArrayOfchar, int paramInt1, int paramInt2) {
    if (paramInt1 >= 0 && paramInt1 <= paramArrayOfchar.length && paramInt2 >= 0) {
      int i = paramInt1 + paramInt2;
      if (i <= paramArrayOfchar.length && i >= 0) {
        if (paramInt2 == 0)
          return; 
        int m = this.count + paramInt2;
        int k = m;
        int j = paramInt1;
        i = paramInt2;
        if (m > this.buf.length) {
          j = paramInt1;
          i = paramInt2;
          if (this.writer == null) {
            expandCapacity(m);
            k = m;
            j = paramInt1;
            i = paramInt2;
          } else {
            while (true) {
              char[] arrayOfChar = this.buf;
              paramInt2 = arrayOfChar.length;
              paramInt1 = this.count;
              paramInt2 -= paramInt1;
              System.arraycopy(paramArrayOfchar, j, arrayOfChar, paramInt1, paramInt2);
              this.count = this.buf.length;
              flush();
              paramInt1 = i - paramInt2;
              paramInt2 = j + paramInt2;
              j = paramInt2;
              i = paramInt1;
              if (paramInt1 <= this.buf.length) {
                k = paramInt1;
                i = paramInt1;
                j = paramInt2;
                break;
              } 
            } 
          } 
        } 
        System.arraycopy(paramArrayOfchar, j, this.buf, this.count, i);
        this.count = k;
        return;
      } 
    } 
    throw new IndexOutOfBoundsException();
  }
  
  public void writeByteArray(byte[] paramArrayOfbyte) {
    // Byte code:
    //   0: aload_1
    //   1: arraylength
    //   2: istore #9
    //   4: aload_0
    //   5: getstatic com/alibaba/fastjson/serializer/SerializerFeature.UseSingleQuotes : Lcom/alibaba/fastjson/serializer/SerializerFeature;
    //   8: invokevirtual isEnabled : (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
    //   11: istore #13
    //   13: iload #13
    //   15: ifeq -> 24
    //   18: bipush #39
    //   20: istore_2
    //   21: goto -> 27
    //   24: bipush #34
    //   26: istore_2
    //   27: iload #9
    //   29: ifne -> 54
    //   32: iload #13
    //   34: ifeq -> 44
    //   37: ldc_w ''''
    //   40: astore_1
    //   41: goto -> 48
    //   44: ldc_w '""'
    //   47: astore_1
    //   48: aload_0
    //   49: aload_1
    //   50: invokevirtual write : (Ljava/lang/String;)V
    //   53: return
    //   54: getstatic com/alibaba/fastjson/util/Base64.CA : [C
    //   57: astore #14
    //   59: iload #9
    //   61: iconst_3
    //   62: idiv
    //   63: iconst_3
    //   64: imul
    //   65: istore #8
    //   67: iload #9
    //   69: iconst_1
    //   70: isub
    //   71: istore #7
    //   73: iload #7
    //   75: iconst_3
    //   76: idiv
    //   77: istore #4
    //   79: aload_0
    //   80: getfield count : I
    //   83: istore #11
    //   85: iload #4
    //   87: iconst_1
    //   88: iadd
    //   89: iconst_2
    //   90: ishl
    //   91: iload #11
    //   93: iadd
    //   94: iconst_2
    //   95: iadd
    //   96: istore #10
    //   98: aload_0
    //   99: getfield buf : [C
    //   102: arraylength
    //   103: istore #4
    //   105: iconst_0
    //   106: istore #6
    //   108: iconst_0
    //   109: istore #5
    //   111: iload #10
    //   113: iload #4
    //   115: if_icmple -> 378
    //   118: aload_0
    //   119: getfield writer : Ljava/io/Writer;
    //   122: ifnull -> 372
    //   125: aload_0
    //   126: iload_2
    //   127: invokevirtual write : (C)V
    //   130: iconst_0
    //   131: istore #4
    //   133: iload #4
    //   135: iload #8
    //   137: if_icmpge -> 253
    //   140: iload #4
    //   142: iconst_1
    //   143: iadd
    //   144: istore #6
    //   146: aload_1
    //   147: iload #4
    //   149: baload
    //   150: istore #10
    //   152: iload #6
    //   154: iconst_1
    //   155: iadd
    //   156: istore #4
    //   158: iload #10
    //   160: sipush #255
    //   163: iand
    //   164: bipush #16
    //   166: ishl
    //   167: aload_1
    //   168: iload #6
    //   170: baload
    //   171: sipush #255
    //   174: iand
    //   175: bipush #8
    //   177: ishl
    //   178: ior
    //   179: aload_1
    //   180: iload #4
    //   182: baload
    //   183: sipush #255
    //   186: iand
    //   187: ior
    //   188: istore #6
    //   190: aload_0
    //   191: aload #14
    //   193: iload #6
    //   195: bipush #18
    //   197: iushr
    //   198: bipush #63
    //   200: iand
    //   201: caload
    //   202: invokevirtual write : (C)V
    //   205: aload_0
    //   206: aload #14
    //   208: iload #6
    //   210: bipush #12
    //   212: iushr
    //   213: bipush #63
    //   215: iand
    //   216: caload
    //   217: invokevirtual write : (C)V
    //   220: aload_0
    //   221: aload #14
    //   223: iload #6
    //   225: bipush #6
    //   227: iushr
    //   228: bipush #63
    //   230: iand
    //   231: caload
    //   232: invokevirtual write : (C)V
    //   235: aload_0
    //   236: aload #14
    //   238: iload #6
    //   240: bipush #63
    //   242: iand
    //   243: caload
    //   244: invokevirtual write : (C)V
    //   247: iinc #4, 1
    //   250: goto -> 133
    //   253: iload #9
    //   255: iload #8
    //   257: isub
    //   258: istore #6
    //   260: iload #6
    //   262: ifle -> 366
    //   265: aload_1
    //   266: iload #8
    //   268: baload
    //   269: istore #8
    //   271: iload #5
    //   273: istore #4
    //   275: iload #6
    //   277: iconst_2
    //   278: if_icmpne -> 293
    //   281: aload_1
    //   282: iload #7
    //   284: baload
    //   285: sipush #255
    //   288: iand
    //   289: iconst_2
    //   290: ishl
    //   291: istore #4
    //   293: iload #8
    //   295: sipush #255
    //   298: iand
    //   299: bipush #10
    //   301: ishl
    //   302: iload #4
    //   304: ior
    //   305: istore #4
    //   307: aload_0
    //   308: aload #14
    //   310: iload #4
    //   312: bipush #12
    //   314: ishr
    //   315: caload
    //   316: invokevirtual write : (C)V
    //   319: aload_0
    //   320: aload #14
    //   322: iload #4
    //   324: bipush #6
    //   326: iushr
    //   327: bipush #63
    //   329: iand
    //   330: caload
    //   331: invokevirtual write : (C)V
    //   334: iload #6
    //   336: iconst_2
    //   337: if_icmpne -> 352
    //   340: aload #14
    //   342: iload #4
    //   344: bipush #63
    //   346: iand
    //   347: caload
    //   348: istore_3
    //   349: goto -> 355
    //   352: bipush #61
    //   354: istore_3
    //   355: aload_0
    //   356: iload_3
    //   357: invokevirtual write : (C)V
    //   360: aload_0
    //   361: bipush #61
    //   363: invokevirtual write : (C)V
    //   366: aload_0
    //   367: iload_2
    //   368: invokevirtual write : (C)V
    //   371: return
    //   372: aload_0
    //   373: iload #10
    //   375: invokevirtual expandCapacity : (I)V
    //   378: aload_0
    //   379: iload #10
    //   381: putfield count : I
    //   384: aload_0
    //   385: getfield buf : [C
    //   388: astore #15
    //   390: iload #11
    //   392: iconst_1
    //   393: iadd
    //   394: istore #4
    //   396: aload #15
    //   398: iload #11
    //   400: iload_2
    //   401: castore
    //   402: iconst_0
    //   403: istore #5
    //   405: iload #5
    //   407: iload #8
    //   409: if_icmpge -> 559
    //   412: iload #5
    //   414: iconst_1
    //   415: iadd
    //   416: istore #11
    //   418: aload_1
    //   419: iload #5
    //   421: baload
    //   422: istore #12
    //   424: iload #11
    //   426: iconst_1
    //   427: iadd
    //   428: istore #5
    //   430: iload #12
    //   432: sipush #255
    //   435: iand
    //   436: bipush #16
    //   438: ishl
    //   439: aload_1
    //   440: iload #11
    //   442: baload
    //   443: sipush #255
    //   446: iand
    //   447: bipush #8
    //   449: ishl
    //   450: ior
    //   451: aload_1
    //   452: iload #5
    //   454: baload
    //   455: sipush #255
    //   458: iand
    //   459: ior
    //   460: istore #11
    //   462: aload_0
    //   463: getfield buf : [C
    //   466: astore #15
    //   468: iload #4
    //   470: iconst_1
    //   471: iadd
    //   472: istore #12
    //   474: aload #15
    //   476: iload #4
    //   478: aload #14
    //   480: iload #11
    //   482: bipush #18
    //   484: iushr
    //   485: bipush #63
    //   487: iand
    //   488: caload
    //   489: castore
    //   490: iload #12
    //   492: iconst_1
    //   493: iadd
    //   494: istore #4
    //   496: aload #15
    //   498: iload #12
    //   500: aload #14
    //   502: iload #11
    //   504: bipush #12
    //   506: iushr
    //   507: bipush #63
    //   509: iand
    //   510: caload
    //   511: castore
    //   512: iload #4
    //   514: iconst_1
    //   515: iadd
    //   516: istore #12
    //   518: aload #15
    //   520: iload #4
    //   522: aload #14
    //   524: iload #11
    //   526: bipush #6
    //   528: iushr
    //   529: bipush #63
    //   531: iand
    //   532: caload
    //   533: castore
    //   534: iload #12
    //   536: iconst_1
    //   537: iadd
    //   538: istore #4
    //   540: aload #15
    //   542: iload #12
    //   544: aload #14
    //   546: iload #11
    //   548: bipush #63
    //   550: iand
    //   551: caload
    //   552: castore
    //   553: iinc #5, 1
    //   556: goto -> 405
    //   559: iload #9
    //   561: iload #8
    //   563: isub
    //   564: istore #5
    //   566: iload #5
    //   568: ifle -> 685
    //   571: aload_1
    //   572: iload #8
    //   574: baload
    //   575: istore #8
    //   577: iload #6
    //   579: istore #4
    //   581: iload #5
    //   583: iconst_2
    //   584: if_icmpne -> 599
    //   587: aload_1
    //   588: iload #7
    //   590: baload
    //   591: sipush #255
    //   594: iand
    //   595: iconst_2
    //   596: ishl
    //   597: istore #4
    //   599: iload #8
    //   601: sipush #255
    //   604: iand
    //   605: bipush #10
    //   607: ishl
    //   608: iload #4
    //   610: ior
    //   611: istore #4
    //   613: aload_0
    //   614: getfield buf : [C
    //   617: astore_1
    //   618: aload_1
    //   619: iload #10
    //   621: iconst_5
    //   622: isub
    //   623: aload #14
    //   625: iload #4
    //   627: bipush #12
    //   629: ishr
    //   630: caload
    //   631: castore
    //   632: aload_1
    //   633: iload #10
    //   635: iconst_4
    //   636: isub
    //   637: aload #14
    //   639: iload #4
    //   641: bipush #6
    //   643: iushr
    //   644: bipush #63
    //   646: iand
    //   647: caload
    //   648: castore
    //   649: iload #5
    //   651: iconst_2
    //   652: if_icmpne -> 667
    //   655: aload #14
    //   657: iload #4
    //   659: bipush #63
    //   661: iand
    //   662: caload
    //   663: istore_3
    //   664: goto -> 670
    //   667: bipush #61
    //   669: istore_3
    //   670: aload_1
    //   671: iload #10
    //   673: iconst_3
    //   674: isub
    //   675: iload_3
    //   676: castore
    //   677: aload_1
    //   678: iload #10
    //   680: iconst_2
    //   681: isub
    //   682: bipush #61
    //   684: castore
    //   685: aload_0
    //   686: getfield buf : [C
    //   689: iload #10
    //   691: iconst_1
    //   692: isub
    //   693: iload_2
    //   694: castore
    //   695: return
  }
  
  public void writeFieldName(String paramString) {
    writeFieldName(paramString, false);
  }
  
  public void writeFieldName(String paramString, boolean paramBoolean) {
    if (paramString == null) {
      write("null:");
      return;
    } 
    if (isEnabled(SerializerFeature.UseSingleQuotes)) {
      if (isEnabled(SerializerFeature.QuoteFieldNames)) {
        writeStringWithSingleQuote(paramString);
        write(':');
      } else {
        writeKeyWithSingleQuoteIfHasSpecial(paramString);
      } 
    } else if (isEnabled(SerializerFeature.QuoteFieldNames)) {
      writeStringWithDoubleQuote(paramString, ':', paramBoolean);
    } else {
      writeKeyWithDoubleQuoteIfHasSpecial(paramString);
    } 
  }
  
  public void writeFieldValue(char paramChar, String paramString, long paramLong) {
    byte b;
    if (paramLong == Long.MIN_VALUE || !isEnabled(SerializerFeature.QuoteFieldNames)) {
      writeFieldValue1(paramChar, paramString, paramLong);
      return;
    } 
    if (isEnabled(SerializerFeature.UseSingleQuotes)) {
      b = 39;
    } else {
      b = 34;
    } 
    if (paramLong < 0L) {
      i = IOUtils.stringSize(-paramLong) + 1;
    } else {
      i = IOUtils.stringSize(paramLong);
    } 
    int j = paramString.length();
    int k = this.count + j + 4 + i;
    if (k > this.buf.length) {
      if (this.writer != null) {
        write(paramChar);
        writeFieldName(paramString);
        writeLong(paramLong);
        return;
      } 
      expandCapacity(k);
    } 
    int i = this.count;
    this.count = k;
    char[] arrayOfChar2 = this.buf;
    arrayOfChar2[i] = paramChar;
    k = i + j + 1;
    arrayOfChar2[i + 1] = b;
    paramString.getChars(0, j, arrayOfChar2, i + 2);
    char[] arrayOfChar1 = this.buf;
    arrayOfChar1[k + 1] = b;
    arrayOfChar1[k + 2] = ':';
    IOUtils.getChars(paramLong, this.count, arrayOfChar1);
  }
  
  public void writeFieldValue(char paramChar, String paramString1, String paramString2) {
    if (isEnabled(SerializerFeature.QuoteFieldNames)) {
      if (isEnabled(SerializerFeature.UseSingleQuotes)) {
        write(paramChar);
        writeFieldName(paramString1);
        if (paramString2 == null) {
          writeNull();
        } else {
          writeString(paramString2);
        } 
      } else if (isEnabled(SerializerFeature.BrowserCompatible)) {
        write(paramChar);
        writeStringWithDoubleQuote(paramString1, ':');
        writeStringWithDoubleQuote(paramString2, false);
      } else {
        writeFieldValueStringWithDoubleQuote(paramChar, paramString1, paramString2, true);
      } 
    } else {
      write(paramChar);
      writeFieldName(paramString1);
      if (paramString2 == null) {
        writeNull();
      } else {
        writeString(paramString2);
      } 
    } 
  }
  
  public void writeFieldValue1(char paramChar, String paramString, long paramLong) {
    write(paramChar);
    writeFieldName(paramString);
    writeLong(paramLong);
  }
  
  public void writeInt(int paramInt) {
    int i;
    if (paramInt == Integer.MIN_VALUE) {
      write("-2147483648");
      return;
    } 
    if (paramInt < 0) {
      i = IOUtils.stringSize(-paramInt) + 1;
    } else {
      i = IOUtils.stringSize(paramInt);
    } 
    int j = this.count + i;
    if (j > this.buf.length)
      if (this.writer == null) {
        expandCapacity(j);
      } else {
        char[] arrayOfChar = new char[i];
        IOUtils.getChars(paramInt, i, arrayOfChar);
        write(arrayOfChar, 0, i);
        return;
      }  
    IOUtils.getChars(paramInt, j, this.buf);
    this.count = j;
  }
  
  public void writeLong(long paramLong) {
    int i;
    if (paramLong == Long.MIN_VALUE) {
      write("-9223372036854775808");
      return;
    } 
    if (paramLong < 0L) {
      i = IOUtils.stringSize(-paramLong) + 1;
    } else {
      i = IOUtils.stringSize(paramLong);
    } 
    int j = this.count + i;
    if (j > this.buf.length)
      if (this.writer == null) {
        expandCapacity(j);
      } else {
        char[] arrayOfChar = new char[i];
        IOUtils.getChars(paramLong, i, arrayOfChar);
        write(arrayOfChar, 0, i);
        return;
      }  
    IOUtils.getChars(paramLong, j, this.buf);
    this.count = j;
  }
  
  public void writeLongAndChar(long paramLong, char paramChar) throws IOException {
    if (paramLong == Long.MIN_VALUE) {
      write("-9223372036854775808");
      write(paramChar);
      return;
    } 
    if (paramLong < 0L) {
      i = IOUtils.stringSize(-paramLong) + 1;
    } else {
      i = IOUtils.stringSize(paramLong);
    } 
    int j = this.count + i;
    int i = j + 1;
    if (i > this.buf.length) {
      if (this.writer != null) {
        writeLong(paramLong);
        write(paramChar);
        return;
      } 
      expandCapacity(i);
    } 
    IOUtils.getChars(paramLong, j, this.buf);
    this.buf[j] = paramChar;
    this.count = i;
  }
  
  public void writeNull() {
    write("null");
  }
  
  public void writeString(String paramString) {
    if (isEnabled(SerializerFeature.UseSingleQuotes)) {
      writeStringWithSingleQuote(paramString);
    } else {
      writeStringWithDoubleQuote(paramString, false);
    } 
  }
  
  public void writeTo(OutputStream paramOutputStream, String paramString) throws IOException {
    writeTo(paramOutputStream, Charset.forName(paramString));
  }
  
  public void writeTo(OutputStream paramOutputStream, Charset paramCharset) throws IOException {
    if (this.writer == null) {
      paramOutputStream.write((new String(this.buf, 0, this.count)).getBytes(paramCharset.name()));
      return;
    } 
    throw new UnsupportedOperationException("writer not null");
  }
  
  public void writeTo(Writer paramWriter) throws IOException {
    if (this.writer == null) {
      paramWriter.write(this.buf, 0, this.count);
      return;
    } 
    throw new UnsupportedOperationException("writer not null");
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\alibaba\fastjson\serializer\SerializeWriter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */