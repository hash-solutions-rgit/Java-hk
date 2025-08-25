package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

public class PathParser {
  private static final String LOGTAG = "PathParser";
  
  private static void addNode(ArrayList<PathDataNode> paramArrayList, char paramChar, float[] paramArrayOffloat) {
    paramArrayList.add(new PathDataNode(paramChar, paramArrayOffloat));
  }
  
  public static boolean canMorph(PathDataNode[] paramArrayOfPathDataNode1, PathDataNode[] paramArrayOfPathDataNode2) {
    if (paramArrayOfPathDataNode1 == null || paramArrayOfPathDataNode2 == null)
      return false; 
    if (paramArrayOfPathDataNode1.length != paramArrayOfPathDataNode2.length)
      return false; 
    for (byte b = 0; b < paramArrayOfPathDataNode1.length; b++) {
      if ((paramArrayOfPathDataNode1[b]).mType != (paramArrayOfPathDataNode2[b]).mType || (paramArrayOfPathDataNode1[b]).mParams.length != (paramArrayOfPathDataNode2[b]).mParams.length)
        return false; 
    } 
    return true;
  }
  
  static float[] copyOfRange(float[] paramArrayOffloat, int paramInt1, int paramInt2) {
    if (paramInt1 <= paramInt2) {
      int i = paramArrayOffloat.length;
      if (paramInt1 >= 0 && paramInt1 <= i) {
        paramInt2 -= paramInt1;
        i = Math.min(paramInt2, i - paramInt1);
        float[] arrayOfFloat = new float[paramInt2];
        System.arraycopy(paramArrayOffloat, paramInt1, arrayOfFloat, 0, i);
        return arrayOfFloat;
      } 
      throw new ArrayIndexOutOfBoundsException();
    } 
    throw new IllegalArgumentException();
  }
  
  public static PathDataNode[] createNodesFromPathData(String paramString) {
    if (paramString == null)
      return null; 
    ArrayList<PathDataNode> arrayList = new ArrayList();
    int j = 1;
    int i = 0;
    while (j < paramString.length()) {
      j = nextStart(paramString, j);
      String str = paramString.substring(i, j).trim();
      if (str.length() > 0) {
        float[] arrayOfFloat = getFloats(str);
        addNode(arrayList, str.charAt(0), arrayOfFloat);
      } 
      i = j;
      j++;
    } 
    if (j - i == 1 && i < paramString.length())
      addNode(arrayList, paramString.charAt(i), new float[0]); 
    return arrayList.<PathDataNode>toArray(new PathDataNode[arrayList.size()]);
  }
  
  public static Path createPathFromPathData(String paramString) {
    Path path = new Path();
    PathDataNode[] arrayOfPathDataNode = createNodesFromPathData(paramString);
    if (arrayOfPathDataNode != null)
      try {
        PathDataNode.nodesToPath(arrayOfPathDataNode, path);
        return path;
      } catch (RuntimeException runtimeException) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Error in parsing ");
        stringBuilder.append(paramString);
        throw new RuntimeException(stringBuilder.toString(), runtimeException);
      }  
    return null;
  }
  
  public static PathDataNode[] deepCopyNodes(PathDataNode[] paramArrayOfPathDataNode) {
    if (paramArrayOfPathDataNode == null)
      return null; 
    PathDataNode[] arrayOfPathDataNode = new PathDataNode[paramArrayOfPathDataNode.length];
    for (byte b = 0; b < paramArrayOfPathDataNode.length; b++)
      arrayOfPathDataNode[b] = new PathDataNode(paramArrayOfPathDataNode[b]); 
    return arrayOfPathDataNode;
  }
  
  private static void extract(String paramString, int paramInt, ExtractFloatResult paramExtractFloatResult) {
    paramExtractFloatResult.mEndWithNegOrDot = false;
    int i = paramInt;
    boolean bool1 = false;
    boolean bool3 = false;
    boolean bool2 = bool3;
    while (i < paramString.length()) {
      char c = paramString.charAt(i);
      if (c != ' ') {
        if (c != 'E' && c != 'e') {
          switch (c) {
            default:
              bool1 = false;
              break;
            case '.':
              if (!bool3) {
                bool1 = false;
                bool3 = true;
                break;
              } 
              paramExtractFloatResult.mEndWithNegOrDot = true;
            case '-':
            
            case ',':
              bool1 = false;
              bool2 = true;
              break;
          } 
        } else {
          bool1 = true;
        } 
        if (bool2)
          break; 
        continue;
      } 
      i++;
    } 
    paramExtractFloatResult.mEndPosition = i;
  }
  
  private static float[] getFloats(String paramString) {
    if (paramString.charAt(0) == 'z' || paramString.charAt(0) == 'Z')
      return new float[0]; 
    try {
      null = new float[paramString.length()];
      ExtractFloatResult extractFloatResult = new ExtractFloatResult();
      this();
      int k = paramString.length();
      int i = 1;
      int j;
      for (j = 0; i < k; j = m) {
        extract(paramString, i, extractFloatResult);
        int n = extractFloatResult.mEndPosition;
        int m = j;
        if (i < n) {
          null[j] = Float.parseFloat(paramString.substring(i, n));
          m = j + 1;
        } 
        if (extractFloatResult.mEndWithNegOrDot) {
          i = n;
          j = m;
          continue;
        } 
        i = n + 1;
      } 
      return copyOfRange(null, 0, j);
    } catch (NumberFormatException numberFormatException) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("error in parsing \"");
      stringBuilder.append(paramString);
      stringBuilder.append("\"");
      throw new RuntimeException(stringBuilder.toString(), numberFormatException);
    } 
  }
  
  public static boolean interpolatePathDataNodes(PathDataNode[] paramArrayOfPathDataNode1, PathDataNode[] paramArrayOfPathDataNode2, PathDataNode[] paramArrayOfPathDataNode3, float paramFloat) {
    if (paramArrayOfPathDataNode1 != null && paramArrayOfPathDataNode2 != null && paramArrayOfPathDataNode3 != null) {
      if (paramArrayOfPathDataNode1.length == paramArrayOfPathDataNode2.length && paramArrayOfPathDataNode2.length == paramArrayOfPathDataNode3.length) {
        boolean bool = canMorph(paramArrayOfPathDataNode2, paramArrayOfPathDataNode3);
        byte b = 0;
        if (!bool)
          return false; 
        while (b < paramArrayOfPathDataNode1.length) {
          paramArrayOfPathDataNode1[b].interpolatePathDataNode(paramArrayOfPathDataNode2[b], paramArrayOfPathDataNode3[b], paramFloat);
          b++;
        } 
        return true;
      } 
      throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes must have the same length");
    } 
    throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes cannot be null");
  }
  
  private static int nextStart(String paramString, int paramInt) {
    while (paramInt < paramString.length()) {
      char c = paramString.charAt(paramInt);
      if (((c - 65) * (c - 90) <= 0 || (c - 97) * (c - 122) <= 0) && c != 'e' && c != 'E')
        return paramInt; 
      paramInt++;
    } 
    return paramInt;
  }
  
  public static void updateNodes(PathDataNode[] paramArrayOfPathDataNode1, PathDataNode[] paramArrayOfPathDataNode2) {
    for (byte b = 0; b < paramArrayOfPathDataNode2.length; b++) {
      (paramArrayOfPathDataNode1[b]).mType = (paramArrayOfPathDataNode2[b]).mType;
      for (byte b1 = 0; b1 < (paramArrayOfPathDataNode2[b]).mParams.length; b1++)
        (paramArrayOfPathDataNode1[b]).mParams[b1] = (paramArrayOfPathDataNode2[b]).mParams[b1]; 
    } 
  }
  
  private static class ExtractFloatResult {
    int mEndPosition;
    
    boolean mEndWithNegOrDot;
  }
  
  public static class PathDataNode {
    public float[] mParams;
    
    public char mType;
    
    PathDataNode(char param1Char, float[] param1ArrayOffloat) {
      this.mType = param1Char;
      this.mParams = param1ArrayOffloat;
    }
    
    PathDataNode(PathDataNode param1PathDataNode) {
      this.mType = param1PathDataNode.mType;
      float[] arrayOfFloat = param1PathDataNode.mParams;
      this.mParams = PathParser.copyOfRange(arrayOfFloat, 0, arrayOfFloat.length);
    }
    
    private static void addCommand(Path param1Path, float[] param1ArrayOffloat1, char param1Char1, char param1Char2, float[] param1ArrayOffloat2) {
      // Byte code:
      //   0: aload_1
      //   1: iconst_0
      //   2: faload
      //   3: fstore #11
      //   5: aload_1
      //   6: iconst_1
      //   7: faload
      //   8: fstore #12
      //   10: aload_1
      //   11: iconst_2
      //   12: faload
      //   13: fstore #14
      //   15: aload_1
      //   16: iconst_3
      //   17: faload
      //   18: fstore #13
      //   20: aload_1
      //   21: iconst_4
      //   22: faload
      //   23: fstore #10
      //   25: aload_1
      //   26: iconst_5
      //   27: faload
      //   28: fstore #9
      //   30: fload #11
      //   32: fstore #5
      //   34: fload #12
      //   36: fstore #6
      //   38: fload #14
      //   40: fstore #7
      //   42: fload #13
      //   44: fstore #8
      //   46: iload_3
      //   47: lookupswitch default -> 216, 65 -> 320, 67 -> 313, 72 -> 291, 76 -> 232, 77 -> 232, 81 -> 269, 83 -> 269, 84 -> 232, 86 -> 291, 90 -> 238, 97 -> 320, 99 -> 313, 104 -> 291, 108 -> 232, 109 -> 232, 113 -> 269, 115 -> 269, 116 -> 232, 118 -> 291, 122 -> 238
      //   216: fload #13
      //   218: fstore #8
      //   220: fload #14
      //   222: fstore #7
      //   224: fload #12
      //   226: fstore #6
      //   228: fload #11
      //   230: fstore #5
      //   232: iconst_2
      //   233: istore #15
      //   235: goto -> 340
      //   238: aload_0
      //   239: invokevirtual close : ()V
      //   242: aload_0
      //   243: fload #10
      //   245: fload #9
      //   247: invokevirtual moveTo : (FF)V
      //   250: fload #10
      //   252: fstore #5
      //   254: fload #5
      //   256: fstore #7
      //   258: fload #9
      //   260: fstore #6
      //   262: fload #6
      //   264: fstore #8
      //   266: goto -> 232
      //   269: iconst_4
      //   270: istore #15
      //   272: fload #11
      //   274: fstore #5
      //   276: fload #12
      //   278: fstore #6
      //   280: fload #14
      //   282: fstore #7
      //   284: fload #13
      //   286: fstore #8
      //   288: goto -> 340
      //   291: iconst_1
      //   292: istore #15
      //   294: fload #11
      //   296: fstore #5
      //   298: fload #12
      //   300: fstore #6
      //   302: fload #14
      //   304: fstore #7
      //   306: fload #13
      //   308: fstore #8
      //   310: goto -> 340
      //   313: bipush #6
      //   315: istore #15
      //   317: goto -> 324
      //   320: bipush #7
      //   322: istore #15
      //   324: fload #13
      //   326: fstore #8
      //   328: fload #14
      //   330: fstore #7
      //   332: fload #12
      //   334: fstore #6
      //   336: fload #11
      //   338: fstore #5
      //   340: iconst_0
      //   341: istore #17
      //   343: iload_2
      //   344: istore #16
      //   346: fload #9
      //   348: fstore #11
      //   350: fload #10
      //   352: fstore #12
      //   354: iload #17
      //   356: istore_2
      //   357: iload_2
      //   358: aload #4
      //   360: arraylength
      //   361: if_icmpge -> 2088
      //   364: iload_3
      //   365: bipush #65
      //   367: if_icmpeq -> 1944
      //   370: iload_3
      //   371: bipush #67
      //   373: if_icmpeq -> 1837
      //   376: iload_3
      //   377: bipush #72
      //   379: if_icmpeq -> 1811
      //   382: iload_3
      //   383: bipush #81
      //   385: if_icmpeq -> 1724
      //   388: iload_3
      //   389: bipush #86
      //   391: if_icmpeq -> 1698
      //   394: iload_3
      //   395: bipush #97
      //   397: if_icmpeq -> 1558
      //   400: iload_3
      //   401: bipush #99
      //   403: if_icmpeq -> 1415
      //   406: iload_3
      //   407: bipush #104
      //   409: if_icmpeq -> 1387
      //   412: iload_3
      //   413: bipush #113
      //   415: if_icmpeq -> 1287
      //   418: iload_3
      //   419: bipush #118
      //   421: if_icmpeq -> 1262
      //   424: iload_3
      //   425: bipush #76
      //   427: if_icmpeq -> 1217
      //   430: iload_3
      //   431: bipush #77
      //   433: if_icmpeq -> 1147
      //   436: iload_3
      //   437: bipush #83
      //   439: if_icmpeq -> 1002
      //   442: iload_3
      //   443: bipush #84
      //   445: if_icmpeq -> 891
      //   448: iload_3
      //   449: bipush #108
      //   451: if_icmpeq -> 836
      //   454: iload_3
      //   455: bipush #109
      //   457: if_icmpeq -> 768
      //   460: iload_3
      //   461: bipush #115
      //   463: if_icmpeq -> 606
      //   466: iload_3
      //   467: bipush #116
      //   469: if_icmpeq -> 475
      //   472: goto -> 2077
      //   475: iload #16
      //   477: bipush #113
      //   479: if_icmpeq -> 515
      //   482: iload #16
      //   484: bipush #116
      //   486: if_icmpeq -> 515
      //   489: iload #16
      //   491: bipush #81
      //   493: if_icmpeq -> 515
      //   496: iload #16
      //   498: bipush #84
      //   500: if_icmpne -> 506
      //   503: goto -> 515
      //   506: fconst_0
      //   507: fstore #8
      //   509: fconst_0
      //   510: fstore #7
      //   512: goto -> 529
      //   515: fload #5
      //   517: fload #7
      //   519: fsub
      //   520: fstore #7
      //   522: fload #6
      //   524: fload #8
      //   526: fsub
      //   527: fstore #8
      //   529: iload_2
      //   530: iconst_0
      //   531: iadd
      //   532: istore #17
      //   534: aload #4
      //   536: iload #17
      //   538: faload
      //   539: fstore #9
      //   541: iload_2
      //   542: iconst_1
      //   543: iadd
      //   544: istore #16
      //   546: aload_0
      //   547: fload #7
      //   549: fload #8
      //   551: fload #9
      //   553: aload #4
      //   555: iload #16
      //   557: faload
      //   558: invokevirtual rQuadTo : (FFFF)V
      //   561: fload #5
      //   563: aload #4
      //   565: iload #17
      //   567: faload
      //   568: fadd
      //   569: fstore #9
      //   571: fload #6
      //   573: aload #4
      //   575: iload #16
      //   577: faload
      //   578: fadd
      //   579: fstore #10
      //   581: fload #8
      //   583: fload #6
      //   585: fadd
      //   586: fstore #8
      //   588: fload #7
      //   590: fload #5
      //   592: fadd
      //   593: fstore #7
      //   595: fload #10
      //   597: fstore #6
      //   599: fload #9
      //   601: fstore #5
      //   603: goto -> 472
      //   606: iload #16
      //   608: bipush #99
      //   610: if_icmpeq -> 646
      //   613: iload #16
      //   615: bipush #115
      //   617: if_icmpeq -> 646
      //   620: iload #16
      //   622: bipush #67
      //   624: if_icmpeq -> 646
      //   627: iload #16
      //   629: bipush #83
      //   631: if_icmpne -> 637
      //   634: goto -> 646
      //   637: fconst_0
      //   638: fstore #8
      //   640: fconst_0
      //   641: fstore #7
      //   643: goto -> 664
      //   646: fload #6
      //   648: fload #8
      //   650: fsub
      //   651: fstore #9
      //   653: fload #5
      //   655: fload #7
      //   657: fsub
      //   658: fstore #8
      //   660: fload #9
      //   662: fstore #7
      //   664: iload_2
      //   665: iconst_0
      //   666: iadd
      //   667: istore #16
      //   669: aload #4
      //   671: iload #16
      //   673: faload
      //   674: fstore #10
      //   676: iload_2
      //   677: iconst_1
      //   678: iadd
      //   679: istore #17
      //   681: aload #4
      //   683: iload #17
      //   685: faload
      //   686: fstore #9
      //   688: iload_2
      //   689: iconst_2
      //   690: iadd
      //   691: istore #18
      //   693: aload #4
      //   695: iload #18
      //   697: faload
      //   698: fstore #13
      //   700: iload_2
      //   701: iconst_3
      //   702: iadd
      //   703: istore #19
      //   705: aload_0
      //   706: fload #8
      //   708: fload #7
      //   710: fload #10
      //   712: fload #9
      //   714: fload #13
      //   716: aload #4
      //   718: iload #19
      //   720: faload
      //   721: invokevirtual rCubicTo : (FFFFFF)V
      //   724: aload #4
      //   726: iload #16
      //   728: faload
      //   729: fload #5
      //   731: fadd
      //   732: fstore #10
      //   734: aload #4
      //   736: iload #17
      //   738: faload
      //   739: fload #6
      //   741: fadd
      //   742: fstore #7
      //   744: fload #5
      //   746: aload #4
      //   748: iload #18
      //   750: faload
      //   751: fadd
      //   752: fstore #8
      //   754: aload #4
      //   756: iload #19
      //   758: faload
      //   759: fstore #9
      //   761: fload #10
      //   763: fstore #5
      //   765: goto -> 1532
      //   768: iload_2
      //   769: iconst_0
      //   770: iadd
      //   771: istore #16
      //   773: fload #5
      //   775: aload #4
      //   777: iload #16
      //   779: faload
      //   780: fadd
      //   781: fstore #5
      //   783: iload_2
      //   784: iconst_1
      //   785: iadd
      //   786: istore #17
      //   788: fload #6
      //   790: aload #4
      //   792: iload #17
      //   794: faload
      //   795: fadd
      //   796: fstore #6
      //   798: iload_2
      //   799: ifle -> 819
      //   802: aload_0
      //   803: aload #4
      //   805: iload #16
      //   807: faload
      //   808: aload #4
      //   810: iload #17
      //   812: faload
      //   813: invokevirtual rLineTo : (FF)V
      //   816: goto -> 472
      //   819: aload_0
      //   820: aload #4
      //   822: iload #16
      //   824: faload
      //   825: aload #4
      //   827: iload #17
      //   829: faload
      //   830: invokevirtual rMoveTo : (FF)V
      //   833: goto -> 1206
      //   836: iload_2
      //   837: iconst_0
      //   838: iadd
      //   839: istore #17
      //   841: aload #4
      //   843: iload #17
      //   845: faload
      //   846: fstore #9
      //   848: iload_2
      //   849: iconst_1
      //   850: iadd
      //   851: istore #16
      //   853: aload_0
      //   854: fload #9
      //   856: aload #4
      //   858: iload #16
      //   860: faload
      //   861: invokevirtual rLineTo : (FF)V
      //   864: fload #5
      //   866: aload #4
      //   868: iload #17
      //   870: faload
      //   871: fadd
      //   872: fstore #5
      //   874: aload #4
      //   876: iload #16
      //   878: faload
      //   879: fstore #9
      //   881: fload #6
      //   883: fload #9
      //   885: fadd
      //   886: fstore #6
      //   888: goto -> 472
      //   891: iload #16
      //   893: bipush #113
      //   895: if_icmpeq -> 927
      //   898: iload #16
      //   900: bipush #116
      //   902: if_icmpeq -> 927
      //   905: iload #16
      //   907: bipush #81
      //   909: if_icmpeq -> 927
      //   912: fload #6
      //   914: fstore #10
      //   916: fload #5
      //   918: fstore #9
      //   920: iload #16
      //   922: bipush #84
      //   924: if_icmpne -> 945
      //   927: fload #5
      //   929: fconst_2
      //   930: fmul
      //   931: fload #7
      //   933: fsub
      //   934: fstore #9
      //   936: fload #6
      //   938: fconst_2
      //   939: fmul
      //   940: fload #8
      //   942: fsub
      //   943: fstore #10
      //   945: iload_2
      //   946: iconst_0
      //   947: iadd
      //   948: istore #16
      //   950: aload #4
      //   952: iload #16
      //   954: faload
      //   955: fstore #5
      //   957: iload_2
      //   958: iconst_1
      //   959: iadd
      //   960: istore #17
      //   962: aload_0
      //   963: fload #9
      //   965: fload #10
      //   967: fload #5
      //   969: aload #4
      //   971: iload #17
      //   973: faload
      //   974: invokevirtual quadTo : (FFFF)V
      //   977: aload #4
      //   979: iload #16
      //   981: faload
      //   982: fstore #5
      //   984: aload #4
      //   986: iload #17
      //   988: faload
      //   989: fstore #6
      //   991: fload #10
      //   993: fstore #8
      //   995: fload #9
      //   997: fstore #7
      //   999: goto -> 2077
      //   1002: iload #16
      //   1004: bipush #99
      //   1006: if_icmpeq -> 1038
      //   1009: iload #16
      //   1011: bipush #115
      //   1013: if_icmpeq -> 1038
      //   1016: iload #16
      //   1018: bipush #67
      //   1020: if_icmpeq -> 1038
      //   1023: fload #6
      //   1025: fstore #10
      //   1027: fload #5
      //   1029: fstore #9
      //   1031: iload #16
      //   1033: bipush #83
      //   1035: if_icmpne -> 1056
      //   1038: fload #5
      //   1040: fconst_2
      //   1041: fmul
      //   1042: fload #7
      //   1044: fsub
      //   1045: fstore #9
      //   1047: fload #6
      //   1049: fconst_2
      //   1050: fmul
      //   1051: fload #8
      //   1053: fsub
      //   1054: fstore #10
      //   1056: iload_2
      //   1057: iconst_0
      //   1058: iadd
      //   1059: istore #16
      //   1061: aload #4
      //   1063: iload #16
      //   1065: faload
      //   1066: fstore #5
      //   1068: iload_2
      //   1069: iconst_1
      //   1070: iadd
      //   1071: istore #18
      //   1073: aload #4
      //   1075: iload #18
      //   1077: faload
      //   1078: fstore #6
      //   1080: iload_2
      //   1081: iconst_2
      //   1082: iadd
      //   1083: istore #19
      //   1085: aload #4
      //   1087: iload #19
      //   1089: faload
      //   1090: fstore #7
      //   1092: iload_2
      //   1093: iconst_3
      //   1094: iadd
      //   1095: istore #17
      //   1097: aload_0
      //   1098: fload #9
      //   1100: fload #10
      //   1102: fload #5
      //   1104: fload #6
      //   1106: fload #7
      //   1108: aload #4
      //   1110: iload #17
      //   1112: faload
      //   1113: invokevirtual cubicTo : (FFFFFF)V
      //   1116: aload #4
      //   1118: iload #16
      //   1120: faload
      //   1121: fstore #5
      //   1123: aload #4
      //   1125: iload #18
      //   1127: faload
      //   1128: fstore #7
      //   1130: aload #4
      //   1132: iload #19
      //   1134: faload
      //   1135: fstore #9
      //   1137: aload #4
      //   1139: iload #17
      //   1141: faload
      //   1142: fstore #6
      //   1144: goto -> 1543
      //   1147: iload_2
      //   1148: iconst_0
      //   1149: iadd
      //   1150: istore #16
      //   1152: aload #4
      //   1154: iload #16
      //   1156: faload
      //   1157: fstore #5
      //   1159: iload_2
      //   1160: iconst_1
      //   1161: iadd
      //   1162: istore #17
      //   1164: aload #4
      //   1166: iload #17
      //   1168: faload
      //   1169: fstore #6
      //   1171: iload_2
      //   1172: ifle -> 1192
      //   1175: aload_0
      //   1176: aload #4
      //   1178: iload #16
      //   1180: faload
      //   1181: aload #4
      //   1183: iload #17
      //   1185: faload
      //   1186: invokevirtual lineTo : (FF)V
      //   1189: goto -> 472
      //   1192: aload_0
      //   1193: aload #4
      //   1195: iload #16
      //   1197: faload
      //   1198: aload #4
      //   1200: iload #17
      //   1202: faload
      //   1203: invokevirtual moveTo : (FF)V
      //   1206: fload #6
      //   1208: fstore #11
      //   1210: fload #5
      //   1212: fstore #12
      //   1214: goto -> 2077
      //   1217: iload_2
      //   1218: iconst_0
      //   1219: iadd
      //   1220: istore #17
      //   1222: aload #4
      //   1224: iload #17
      //   1226: faload
      //   1227: fstore #5
      //   1229: iload_2
      //   1230: iconst_1
      //   1231: iadd
      //   1232: istore #16
      //   1234: aload_0
      //   1235: fload #5
      //   1237: aload #4
      //   1239: iload #16
      //   1241: faload
      //   1242: invokevirtual lineTo : (FF)V
      //   1245: aload #4
      //   1247: iload #17
      //   1249: faload
      //   1250: fstore #5
      //   1252: aload #4
      //   1254: iload #16
      //   1256: faload
      //   1257: fstore #6
      //   1259: goto -> 472
      //   1262: iload_2
      //   1263: iconst_0
      //   1264: iadd
      //   1265: istore #16
      //   1267: aload_0
      //   1268: fconst_0
      //   1269: aload #4
      //   1271: iload #16
      //   1273: faload
      //   1274: invokevirtual rLineTo : (FF)V
      //   1277: aload #4
      //   1279: iload #16
      //   1281: faload
      //   1282: fstore #9
      //   1284: goto -> 881
      //   1287: iload_2
      //   1288: iconst_0
      //   1289: iadd
      //   1290: istore #17
      //   1292: aload #4
      //   1294: iload #17
      //   1296: faload
      //   1297: fstore #8
      //   1299: iload_2
      //   1300: iconst_1
      //   1301: iadd
      //   1302: istore #16
      //   1304: aload #4
      //   1306: iload #16
      //   1308: faload
      //   1309: fstore #9
      //   1311: iload_2
      //   1312: iconst_2
      //   1313: iadd
      //   1314: istore #19
      //   1316: aload #4
      //   1318: iload #19
      //   1320: faload
      //   1321: fstore #7
      //   1323: iload_2
      //   1324: iconst_3
      //   1325: iadd
      //   1326: istore #18
      //   1328: aload_0
      //   1329: fload #8
      //   1331: fload #9
      //   1333: fload #7
      //   1335: aload #4
      //   1337: iload #18
      //   1339: faload
      //   1340: invokevirtual rQuadTo : (FFFF)V
      //   1343: aload #4
      //   1345: iload #17
      //   1347: faload
      //   1348: fload #5
      //   1350: fadd
      //   1351: fstore #10
      //   1353: aload #4
      //   1355: iload #16
      //   1357: faload
      //   1358: fload #6
      //   1360: fadd
      //   1361: fstore #7
      //   1363: fload #5
      //   1365: aload #4
      //   1367: iload #19
      //   1369: faload
      //   1370: fadd
      //   1371: fstore #8
      //   1373: aload #4
      //   1375: iload #18
      //   1377: faload
      //   1378: fstore #9
      //   1380: fload #10
      //   1382: fstore #5
      //   1384: goto -> 1532
      //   1387: iload_2
      //   1388: iconst_0
      //   1389: iadd
      //   1390: istore #16
      //   1392: aload_0
      //   1393: aload #4
      //   1395: iload #16
      //   1397: faload
      //   1398: fconst_0
      //   1399: invokevirtual rLineTo : (FF)V
      //   1402: fload #5
      //   1404: aload #4
      //   1406: iload #16
      //   1408: faload
      //   1409: fadd
      //   1410: fstore #5
      //   1412: goto -> 472
      //   1415: aload #4
      //   1417: iload_2
      //   1418: iconst_0
      //   1419: iadd
      //   1420: faload
      //   1421: fstore #9
      //   1423: aload #4
      //   1425: iload_2
      //   1426: iconst_1
      //   1427: iadd
      //   1428: faload
      //   1429: fstore #7
      //   1431: iload_2
      //   1432: iconst_2
      //   1433: iadd
      //   1434: istore #18
      //   1436: aload #4
      //   1438: iload #18
      //   1440: faload
      //   1441: fstore #13
      //   1443: iload_2
      //   1444: iconst_3
      //   1445: iadd
      //   1446: istore #19
      //   1448: aload #4
      //   1450: iload #19
      //   1452: faload
      //   1453: fstore #10
      //   1455: iload_2
      //   1456: iconst_4
      //   1457: iadd
      //   1458: istore #16
      //   1460: aload #4
      //   1462: iload #16
      //   1464: faload
      //   1465: fstore #8
      //   1467: iload_2
      //   1468: iconst_5
      //   1469: iadd
      //   1470: istore #17
      //   1472: aload_0
      //   1473: fload #9
      //   1475: fload #7
      //   1477: fload #13
      //   1479: fload #10
      //   1481: fload #8
      //   1483: aload #4
      //   1485: iload #17
      //   1487: faload
      //   1488: invokevirtual rCubicTo : (FFFFFF)V
      //   1491: aload #4
      //   1493: iload #18
      //   1495: faload
      //   1496: fload #5
      //   1498: fadd
      //   1499: fstore #10
      //   1501: aload #4
      //   1503: iload #19
      //   1505: faload
      //   1506: fload #6
      //   1508: fadd
      //   1509: fstore #7
      //   1511: fload #5
      //   1513: aload #4
      //   1515: iload #16
      //   1517: faload
      //   1518: fadd
      //   1519: fstore #8
      //   1521: aload #4
      //   1523: iload #17
      //   1525: faload
      //   1526: fstore #9
      //   1528: fload #10
      //   1530: fstore #5
      //   1532: fload #6
      //   1534: fload #9
      //   1536: fadd
      //   1537: fstore #6
      //   1539: fload #8
      //   1541: fstore #9
      //   1543: fload #7
      //   1545: fstore #8
      //   1547: fload #5
      //   1549: fstore #7
      //   1551: fload #9
      //   1553: fstore #5
      //   1555: goto -> 472
      //   1558: iload_2
      //   1559: iconst_5
      //   1560: iadd
      //   1561: istore #17
      //   1563: aload #4
      //   1565: iload #17
      //   1567: faload
      //   1568: fstore #8
      //   1570: iload_2
      //   1571: bipush #6
      //   1573: iadd
      //   1574: istore #16
      //   1576: aload #4
      //   1578: iload #16
      //   1580: faload
      //   1581: fstore #7
      //   1583: aload #4
      //   1585: iload_2
      //   1586: iconst_0
      //   1587: iadd
      //   1588: faload
      //   1589: fstore #9
      //   1591: aload #4
      //   1593: iload_2
      //   1594: iconst_1
      //   1595: iadd
      //   1596: faload
      //   1597: fstore #10
      //   1599: aload #4
      //   1601: iload_2
      //   1602: iconst_2
      //   1603: iadd
      //   1604: faload
      //   1605: fstore #13
      //   1607: aload #4
      //   1609: iload_2
      //   1610: iconst_3
      //   1611: iadd
      //   1612: faload
      //   1613: fconst_0
      //   1614: fcmpl
      //   1615: ifeq -> 1624
      //   1618: iconst_1
      //   1619: istore #20
      //   1621: goto -> 1627
      //   1624: iconst_0
      //   1625: istore #20
      //   1627: aload #4
      //   1629: iload_2
      //   1630: iconst_4
      //   1631: iadd
      //   1632: faload
      //   1633: fconst_0
      //   1634: fcmpl
      //   1635: ifeq -> 1644
      //   1638: iconst_1
      //   1639: istore #21
      //   1641: goto -> 1647
      //   1644: iconst_0
      //   1645: istore #21
      //   1647: aload_0
      //   1648: fload #5
      //   1650: fload #6
      //   1652: fload #8
      //   1654: fload #5
      //   1656: fadd
      //   1657: fload #7
      //   1659: fload #6
      //   1661: fadd
      //   1662: fload #9
      //   1664: fload #10
      //   1666: fload #13
      //   1668: iload #20
      //   1670: iload #21
      //   1672: invokestatic drawArc : (Landroid/graphics/Path;FFFFFFFZZ)V
      //   1675: fload #5
      //   1677: aload #4
      //   1679: iload #17
      //   1681: faload
      //   1682: fadd
      //   1683: fstore #5
      //   1685: fload #6
      //   1687: aload #4
      //   1689: iload #16
      //   1691: faload
      //   1692: fadd
      //   1693: fstore #6
      //   1695: goto -> 2069
      //   1698: iload_2
      //   1699: iconst_0
      //   1700: iadd
      //   1701: istore #16
      //   1703: aload_0
      //   1704: fload #5
      //   1706: aload #4
      //   1708: iload #16
      //   1710: faload
      //   1711: invokevirtual lineTo : (FF)V
      //   1714: aload #4
      //   1716: iload #16
      //   1718: faload
      //   1719: fstore #6
      //   1721: goto -> 2077
      //   1724: iload_2
      //   1725: iconst_0
      //   1726: iadd
      //   1727: istore #16
      //   1729: aload #4
      //   1731: iload #16
      //   1733: faload
      //   1734: fstore #7
      //   1736: iload_2
      //   1737: iconst_1
      //   1738: iadd
      //   1739: istore #18
      //   1741: aload #4
      //   1743: iload #18
      //   1745: faload
      //   1746: fstore #5
      //   1748: iload_2
      //   1749: iconst_2
      //   1750: iadd
      //   1751: istore #19
      //   1753: aload #4
      //   1755: iload #19
      //   1757: faload
      //   1758: fstore #6
      //   1760: iload_2
      //   1761: iconst_3
      //   1762: iadd
      //   1763: istore #17
      //   1765: aload_0
      //   1766: fload #7
      //   1768: fload #5
      //   1770: fload #6
      //   1772: aload #4
      //   1774: iload #17
      //   1776: faload
      //   1777: invokevirtual quadTo : (FFFF)V
      //   1780: aload #4
      //   1782: iload #16
      //   1784: faload
      //   1785: fstore #7
      //   1787: aload #4
      //   1789: iload #18
      //   1791: faload
      //   1792: fstore #8
      //   1794: aload #4
      //   1796: iload #19
      //   1798: faload
      //   1799: fstore #5
      //   1801: aload #4
      //   1803: iload #17
      //   1805: faload
      //   1806: fstore #6
      //   1808: goto -> 2077
      //   1811: iload_2
      //   1812: iconst_0
      //   1813: iadd
      //   1814: istore #16
      //   1816: aload_0
      //   1817: aload #4
      //   1819: iload #16
      //   1821: faload
      //   1822: fload #6
      //   1824: invokevirtual lineTo : (FF)V
      //   1827: aload #4
      //   1829: iload #16
      //   1831: faload
      //   1832: fstore #5
      //   1834: goto -> 2077
      //   1837: aload #4
      //   1839: iload_2
      //   1840: iconst_0
      //   1841: iadd
      //   1842: faload
      //   1843: fstore #8
      //   1845: aload #4
      //   1847: iload_2
      //   1848: iconst_1
      //   1849: iadd
      //   1850: faload
      //   1851: fstore #6
      //   1853: iload_2
      //   1854: iconst_2
      //   1855: iadd
      //   1856: istore #19
      //   1858: aload #4
      //   1860: iload #19
      //   1862: faload
      //   1863: fstore #9
      //   1865: iload_2
      //   1866: iconst_3
      //   1867: iadd
      //   1868: istore #17
      //   1870: aload #4
      //   1872: iload #17
      //   1874: faload
      //   1875: fstore #7
      //   1877: iload_2
      //   1878: iconst_4
      //   1879: iadd
      //   1880: istore #18
      //   1882: aload #4
      //   1884: iload #18
      //   1886: faload
      //   1887: fstore #5
      //   1889: iload_2
      //   1890: iconst_5
      //   1891: iadd
      //   1892: istore #16
      //   1894: aload_0
      //   1895: fload #8
      //   1897: fload #6
      //   1899: fload #9
      //   1901: fload #7
      //   1903: fload #5
      //   1905: aload #4
      //   1907: iload #16
      //   1909: faload
      //   1910: invokevirtual cubicTo : (FFFFFF)V
      //   1913: aload #4
      //   1915: iload #18
      //   1917: faload
      //   1918: fstore #5
      //   1920: aload #4
      //   1922: iload #16
      //   1924: faload
      //   1925: fstore #6
      //   1927: aload #4
      //   1929: iload #19
      //   1931: faload
      //   1932: fstore #7
      //   1934: aload #4
      //   1936: iload #17
      //   1938: faload
      //   1939: fstore #8
      //   1941: goto -> 2077
      //   1944: iload_2
      //   1945: iconst_5
      //   1946: iadd
      //   1947: istore #17
      //   1949: aload #4
      //   1951: iload #17
      //   1953: faload
      //   1954: fstore #7
      //   1956: iload_2
      //   1957: bipush #6
      //   1959: iadd
      //   1960: istore #16
      //   1962: aload #4
      //   1964: iload #16
      //   1966: faload
      //   1967: fstore #10
      //   1969: aload #4
      //   1971: iload_2
      //   1972: iconst_0
      //   1973: iadd
      //   1974: faload
      //   1975: fstore #13
      //   1977: aload #4
      //   1979: iload_2
      //   1980: iconst_1
      //   1981: iadd
      //   1982: faload
      //   1983: fstore #9
      //   1985: aload #4
      //   1987: iload_2
      //   1988: iconst_2
      //   1989: iadd
      //   1990: faload
      //   1991: fstore #8
      //   1993: aload #4
      //   1995: iload_2
      //   1996: iconst_3
      //   1997: iadd
      //   1998: faload
      //   1999: fconst_0
      //   2000: fcmpl
      //   2001: ifeq -> 2010
      //   2004: iconst_1
      //   2005: istore #20
      //   2007: goto -> 2013
      //   2010: iconst_0
      //   2011: istore #20
      //   2013: aload #4
      //   2015: iload_2
      //   2016: iconst_4
      //   2017: iadd
      //   2018: faload
      //   2019: fconst_0
      //   2020: fcmpl
      //   2021: ifeq -> 2030
      //   2024: iconst_1
      //   2025: istore #21
      //   2027: goto -> 2033
      //   2030: iconst_0
      //   2031: istore #21
      //   2033: aload_0
      //   2034: fload #5
      //   2036: fload #6
      //   2038: fload #7
      //   2040: fload #10
      //   2042: fload #13
      //   2044: fload #9
      //   2046: fload #8
      //   2048: iload #20
      //   2050: iload #21
      //   2052: invokestatic drawArc : (Landroid/graphics/Path;FFFFFFFZZ)V
      //   2055: aload #4
      //   2057: iload #17
      //   2059: faload
      //   2060: fstore #5
      //   2062: aload #4
      //   2064: iload #16
      //   2066: faload
      //   2067: fstore #6
      //   2069: fload #6
      //   2071: fstore #8
      //   2073: fload #5
      //   2075: fstore #7
      //   2077: iload_2
      //   2078: iload #15
      //   2080: iadd
      //   2081: istore_2
      //   2082: iload_3
      //   2083: istore #16
      //   2085: goto -> 357
      //   2088: aload_1
      //   2089: iconst_0
      //   2090: fload #5
      //   2092: fastore
      //   2093: aload_1
      //   2094: iconst_1
      //   2095: fload #6
      //   2097: fastore
      //   2098: aload_1
      //   2099: iconst_2
      //   2100: fload #7
      //   2102: fastore
      //   2103: aload_1
      //   2104: iconst_3
      //   2105: fload #8
      //   2107: fastore
      //   2108: aload_1
      //   2109: iconst_4
      //   2110: fload #12
      //   2112: fastore
      //   2113: aload_1
      //   2114: iconst_5
      //   2115: fload #11
      //   2117: fastore
      //   2118: return
    }
    
    private static void arcToBezier(Path param1Path, double param1Double1, double param1Double2, double param1Double3, double param1Double4, double param1Double5, double param1Double6, double param1Double7, double param1Double8, double param1Double9) {
      int i = (int)Math.ceil(Math.abs(param1Double9 * 4.0D / Math.PI));
      double d4 = Math.cos(param1Double7);
      double d5 = Math.sin(param1Double7);
      param1Double7 = Math.cos(param1Double8);
      double d1 = Math.sin(param1Double8);
      double d2 = -param1Double3;
      double d8 = d2 * d4;
      double d7 = param1Double4 * d5;
      d2 *= d5;
      double d9 = param1Double4 * d4;
      double d6 = param1Double9 / i;
      param1Double4 = d1 * d2 + param1Double7 * d9;
      d1 = d8 * d1 - d7 * param1Double7;
      byte b = 0;
      param1Double9 = param1Double5;
      param1Double5 = param1Double4;
      double d3 = param1Double8;
      param1Double7 = param1Double6;
      param1Double4 = d2;
      param1Double6 = param1Double9;
      d2 = d6;
      param1Double8 = d5;
      param1Double9 = d4;
      while (b < i) {
        d6 = d3 + d2;
        double d12 = Math.sin(d6);
        double d10 = Math.cos(d6);
        double d11 = param1Double1 + param1Double3 * param1Double9 * d10 - d7 * d12;
        d4 = param1Double2 + param1Double3 * param1Double8 * d10 + d9 * d12;
        d5 = d8 * d12 - d7 * d10;
        d10 = d12 * param1Double4 + d10 * d9;
        d12 = d6 - d3;
        d3 = Math.tan(d12 / 2.0D);
        d3 = Math.sin(d12) * (Math.sqrt(d3 * 3.0D * d3 + 4.0D) - 1.0D) / 3.0D;
        param1Path.rLineTo(0.0F, 0.0F);
        param1Path.cubicTo((float)(param1Double6 + d1 * d3), (float)(param1Double7 + param1Double5 * d3), (float)(d11 - d3 * d5), (float)(d4 - d3 * d10), (float)d11, (float)d4);
        b++;
        param1Double6 = d11;
        d3 = d6;
        param1Double5 = d10;
        d1 = d5;
        param1Double7 = d4;
      } 
    }
    
    private static void drawArc(Path param1Path, float param1Float1, float param1Float2, float param1Float3, float param1Float4, float param1Float5, float param1Float6, float param1Float7, boolean param1Boolean1, boolean param1Boolean2) {
      double d5 = Math.toRadians(param1Float7);
      double d10 = Math.cos(d5);
      double d8 = Math.sin(d5);
      double d7 = param1Float1;
      double d9 = param1Float2;
      double d6 = param1Float5;
      double d1 = (d7 * d10 + d9 * d8) / d6;
      double d2 = -param1Float1;
      double d11 = param1Float6;
      double d12 = (d2 * d8 + d9 * d10) / d11;
      double d3 = param1Float3;
      d2 = param1Float4;
      double d4 = (d3 * d10 + d2 * d8) / d6;
      double d13 = (-param1Float3 * d8 + d2 * d10) / d11;
      double d14 = d1 - d4;
      double d15 = d12 - d13;
      d3 = (d1 + d4) / 2.0D;
      d2 = (d12 + d13) / 2.0D;
      double d17 = d14 * d14 + d15 * d15;
      if (d17 == 0.0D) {
        Log.w("PathParser", " Points are coincident");
        return;
      } 
      double d16 = 1.0D / d17 - 0.25D;
      if (d16 < 0.0D) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Points are too far apart ");
        stringBuilder.append(d17);
        Log.w("PathParser", stringBuilder.toString());
        float f = (float)(Math.sqrt(d17) / 1.99999D);
        drawArc(param1Path, param1Float1, param1Float2, param1Float3, param1Float4, param1Float5 * f, param1Float6 * f, param1Float7, param1Boolean1, param1Boolean2);
        return;
      } 
      d16 = Math.sqrt(d16);
      d14 *= d16;
      d15 = d16 * d15;
      if (param1Boolean1 == param1Boolean2) {
        d3 -= d15;
        d2 += d14;
      } else {
        d3 += d15;
        d2 -= d14;
      } 
      d12 = Math.atan2(d12 - d2, d1 - d3);
      d4 = Math.atan2(d13 - d2, d4 - d3) - d12;
      int i = d4 cmp 0.0D;
      if (i >= 0) {
        param1Boolean1 = true;
      } else {
        param1Boolean1 = false;
      } 
      d1 = d4;
      if (param1Boolean2 != param1Boolean1)
        if (i > 0) {
          d1 = d4 - 6.283185307179586D;
        } else {
          d1 = d4 + 6.283185307179586D;
        }  
      d3 *= d6;
      d2 *= d11;
      arcToBezier(param1Path, d3 * d10 - d2 * d8, d3 * d8 + d2 * d10, d6, d11, d7, d9, d5, d12, d1);
    }
    
    public static void nodesToPath(PathDataNode[] param1ArrayOfPathDataNode, Path param1Path) {
      float[] arrayOfFloat = new float[6];
      char c = 'm';
      for (byte b = 0; b < param1ArrayOfPathDataNode.length; b++) {
        addCommand(param1Path, arrayOfFloat, c, (param1ArrayOfPathDataNode[b]).mType, (param1ArrayOfPathDataNode[b]).mParams);
        c = (param1ArrayOfPathDataNode[b]).mType;
      } 
    }
    
    public void interpolatePathDataNode(PathDataNode param1PathDataNode1, PathDataNode param1PathDataNode2, float param1Float) {
      this.mType = param1PathDataNode1.mType;
      byte b = 0;
      while (true) {
        float[] arrayOfFloat = param1PathDataNode1.mParams;
        if (b < arrayOfFloat.length) {
          this.mParams[b] = arrayOfFloat[b] * (1.0F - param1Float) + param1PathDataNode2.mParams[b] * param1Float;
          b++;
          continue;
        } 
        break;
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\core\graphics\PathParser.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */