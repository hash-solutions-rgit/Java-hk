package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import java.util.ArrayList;

public class Chain {
  private static final boolean DEBUG = false;
  
  public static final boolean USE_CHAIN_OPTIMIZATION = false;
  
  static void applyChainConstraints(ConstraintWidgetContainer paramConstraintWidgetContainer, LinearSystem paramLinearSystem, int paramInt1, int paramInt2, ChainHead paramChainHead) {
    // Byte code:
    //   0: aload #4
    //   2: getfield mFirst : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   5: astore #26
    //   7: aload #4
    //   9: getfield mLast : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   12: astore #23
    //   14: aload #4
    //   16: getfield mFirstVisibleWidget : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   19: astore #20
    //   21: aload #4
    //   23: getfield mLastVisibleWidget : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   26: astore #24
    //   28: aload #4
    //   30: getfield mHead : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   33: astore #18
    //   35: aload #4
    //   37: getfield mTotalWeight : F
    //   40: fstore #5
    //   42: aload #4
    //   44: getfield mFirstMatchConstraintWidget : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   47: astore #17
    //   49: aload #4
    //   51: getfield mLastMatchConstraintWidget : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   54: astore #17
    //   56: aload_0
    //   57: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   60: iload_2
    //   61: aaload
    //   62: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.WRAP_CONTENT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   65: if_acmpne -> 74
    //   68: iconst_1
    //   69: istore #12
    //   71: goto -> 77
    //   74: iconst_0
    //   75: istore #12
    //   77: iload_2
    //   78: ifne -> 136
    //   81: aload #18
    //   83: getfield mHorizontalChainStyle : I
    //   86: ifne -> 95
    //   89: iconst_1
    //   90: istore #8
    //   92: goto -> 98
    //   95: iconst_0
    //   96: istore #8
    //   98: aload #18
    //   100: getfield mHorizontalChainStyle : I
    //   103: iconst_1
    //   104: if_icmpne -> 113
    //   107: iconst_1
    //   108: istore #9
    //   110: goto -> 116
    //   113: iconst_0
    //   114: istore #9
    //   116: iload #8
    //   118: istore #10
    //   120: iload #9
    //   122: istore #11
    //   124: aload #18
    //   126: getfield mHorizontalChainStyle : I
    //   129: iconst_2
    //   130: if_icmpne -> 198
    //   133: goto -> 188
    //   136: aload #18
    //   138: getfield mVerticalChainStyle : I
    //   141: ifne -> 150
    //   144: iconst_1
    //   145: istore #8
    //   147: goto -> 153
    //   150: iconst_0
    //   151: istore #8
    //   153: aload #18
    //   155: getfield mVerticalChainStyle : I
    //   158: iconst_1
    //   159: if_icmpne -> 168
    //   162: iconst_1
    //   163: istore #9
    //   165: goto -> 171
    //   168: iconst_0
    //   169: istore #9
    //   171: iload #8
    //   173: istore #10
    //   175: iload #9
    //   177: istore #11
    //   179: aload #18
    //   181: getfield mVerticalChainStyle : I
    //   184: iconst_2
    //   185: if_icmpne -> 198
    //   188: iconst_1
    //   189: istore #13
    //   191: iload #8
    //   193: istore #10
    //   195: goto -> 205
    //   198: iconst_0
    //   199: istore #13
    //   201: iload #11
    //   203: istore #9
    //   205: aload #26
    //   207: astore #19
    //   209: iconst_0
    //   210: istore #8
    //   212: iload #9
    //   214: istore #11
    //   216: aconst_null
    //   217: astore #25
    //   219: aconst_null
    //   220: astore #21
    //   222: iload #8
    //   224: ifne -> 631
    //   227: aload #19
    //   229: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   232: iload_3
    //   233: aaload
    //   234: astore #17
    //   236: iload #13
    //   238: ifeq -> 247
    //   241: iconst_1
    //   242: istore #9
    //   244: goto -> 250
    //   247: iconst_4
    //   248: istore #9
    //   250: aload #17
    //   252: invokevirtual getMargin : ()I
    //   255: istore #16
    //   257: aload #19
    //   259: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   262: iload_2
    //   263: aaload
    //   264: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   267: if_acmpne -> 286
    //   270: aload #19
    //   272: getfield mResolvedMatchConstraintDefault : [I
    //   275: iload_2
    //   276: iaload
    //   277: ifne -> 286
    //   280: iconst_1
    //   281: istore #15
    //   283: goto -> 289
    //   286: iconst_0
    //   287: istore #15
    //   289: iload #16
    //   291: istore #14
    //   293: aload #17
    //   295: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   298: ifnull -> 325
    //   301: iload #16
    //   303: istore #14
    //   305: aload #19
    //   307: aload #26
    //   309: if_acmpeq -> 325
    //   312: iload #16
    //   314: aload #17
    //   316: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   319: invokevirtual getMargin : ()I
    //   322: iadd
    //   323: istore #14
    //   325: iload #13
    //   327: ifeq -> 351
    //   330: aload #19
    //   332: aload #26
    //   334: if_acmpeq -> 351
    //   337: aload #19
    //   339: aload #20
    //   341: if_acmpeq -> 351
    //   344: bipush #8
    //   346: istore #9
    //   348: goto -> 351
    //   351: aload #17
    //   353: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   356: ifnull -> 452
    //   359: aload #19
    //   361: aload #20
    //   363: if_acmpne -> 390
    //   366: aload_1
    //   367: aload #17
    //   369: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   372: aload #17
    //   374: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   377: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   380: iload #14
    //   382: bipush #6
    //   384: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   387: goto -> 411
    //   390: aload_1
    //   391: aload #17
    //   393: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   396: aload #17
    //   398: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   401: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   404: iload #14
    //   406: bipush #8
    //   408: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   411: iload #15
    //   413: ifeq -> 427
    //   416: iload #13
    //   418: ifne -> 427
    //   421: iconst_5
    //   422: istore #9
    //   424: goto -> 427
    //   427: aload_1
    //   428: aload #17
    //   430: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   433: aload #17
    //   435: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   438: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   441: iload #14
    //   443: iload #9
    //   445: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   448: pop
    //   449: goto -> 452
    //   452: iload #12
    //   454: ifeq -> 537
    //   457: aload #19
    //   459: invokevirtual getVisibility : ()I
    //   462: bipush #8
    //   464: if_icmpeq -> 511
    //   467: aload #19
    //   469: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   472: iload_2
    //   473: aaload
    //   474: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   477: if_acmpne -> 511
    //   480: aload_1
    //   481: aload #19
    //   483: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   486: iload_3
    //   487: iconst_1
    //   488: iadd
    //   489: aaload
    //   490: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   493: aload #19
    //   495: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   498: iload_3
    //   499: aaload
    //   500: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   503: iconst_0
    //   504: iconst_5
    //   505: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   508: goto -> 511
    //   511: aload_1
    //   512: aload #19
    //   514: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   517: iload_3
    //   518: aaload
    //   519: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   522: aload_0
    //   523: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   526: iload_3
    //   527: aaload
    //   528: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   531: iconst_0
    //   532: bipush #8
    //   534: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   537: aload #19
    //   539: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   542: iload_3
    //   543: iconst_1
    //   544: iadd
    //   545: aaload
    //   546: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   549: astore #22
    //   551: aload #21
    //   553: astore #17
    //   555: aload #22
    //   557: ifnull -> 613
    //   560: aload #22
    //   562: getfield mOwner : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   565: astore #22
    //   567: aload #21
    //   569: astore #17
    //   571: aload #22
    //   573: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   576: iload_3
    //   577: aaload
    //   578: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   581: ifnull -> 613
    //   584: aload #22
    //   586: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   589: iload_3
    //   590: aaload
    //   591: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   594: getfield mOwner : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   597: aload #19
    //   599: if_acmpeq -> 609
    //   602: aload #21
    //   604: astore #17
    //   606: goto -> 613
    //   609: aload #22
    //   611: astore #17
    //   613: aload #17
    //   615: ifnull -> 625
    //   618: aload #17
    //   620: astore #19
    //   622: goto -> 628
    //   625: iconst_1
    //   626: istore #8
    //   628: goto -> 216
    //   631: aload #24
    //   633: ifnull -> 827
    //   636: aload #23
    //   638: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   641: astore #17
    //   643: iload_3
    //   644: iconst_1
    //   645: iadd
    //   646: istore #9
    //   648: aload #17
    //   650: iload #9
    //   652: aaload
    //   653: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   656: ifnull -> 827
    //   659: aload #24
    //   661: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   664: iload #9
    //   666: aaload
    //   667: astore #17
    //   669: aload #24
    //   671: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   674: iload_2
    //   675: aaload
    //   676: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   679: if_acmpne -> 698
    //   682: aload #24
    //   684: getfield mResolvedMatchConstraintDefault : [I
    //   687: iload_2
    //   688: iaload
    //   689: ifne -> 698
    //   692: iconst_1
    //   693: istore #8
    //   695: goto -> 701
    //   698: iconst_0
    //   699: istore #8
    //   701: iload #8
    //   703: ifeq -> 751
    //   706: iload #13
    //   708: ifne -> 751
    //   711: aload #17
    //   713: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   716: getfield mOwner : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   719: aload_0
    //   720: if_acmpne -> 751
    //   723: aload_1
    //   724: aload #17
    //   726: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   729: aload #17
    //   731: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   734: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   737: aload #17
    //   739: invokevirtual getMargin : ()I
    //   742: ineg
    //   743: iconst_5
    //   744: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   747: pop
    //   748: goto -> 793
    //   751: iload #13
    //   753: ifeq -> 793
    //   756: aload #17
    //   758: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   761: getfield mOwner : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   764: aload_0
    //   765: if_acmpne -> 793
    //   768: aload_1
    //   769: aload #17
    //   771: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   774: aload #17
    //   776: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   779: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   782: aload #17
    //   784: invokevirtual getMargin : ()I
    //   787: ineg
    //   788: iconst_4
    //   789: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   792: pop
    //   793: aload_1
    //   794: aload #17
    //   796: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   799: aload #23
    //   801: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   804: iload #9
    //   806: aaload
    //   807: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   810: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   813: aload #17
    //   815: invokevirtual getMargin : ()I
    //   818: ineg
    //   819: bipush #6
    //   821: invokevirtual addLowerThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   824: goto -> 827
    //   827: iload #12
    //   829: ifeq -> 877
    //   832: aload_0
    //   833: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   836: astore_0
    //   837: iload_3
    //   838: iconst_1
    //   839: iadd
    //   840: istore #8
    //   842: aload_1
    //   843: aload_0
    //   844: iload #8
    //   846: aaload
    //   847: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   850: aload #23
    //   852: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   855: iload #8
    //   857: aaload
    //   858: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   861: aload #23
    //   863: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   866: iload #8
    //   868: aaload
    //   869: invokevirtual getMargin : ()I
    //   872: bipush #8
    //   874: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   877: aload #4
    //   879: getfield mWeightedMatchConstraintsWidgets : Ljava/util/ArrayList;
    //   882: astore_0
    //   883: aload_0
    //   884: ifnull -> 1176
    //   887: aload_0
    //   888: invokevirtual size : ()I
    //   891: istore #9
    //   893: iload #9
    //   895: iconst_1
    //   896: if_icmple -> 1176
    //   899: aload #4
    //   901: getfield mHasUndefinedWeights : Z
    //   904: ifeq -> 926
    //   907: aload #4
    //   909: getfield mHasComplexMatchWeights : Z
    //   912: ifne -> 926
    //   915: aload #4
    //   917: getfield mWidgetsMatchCount : I
    //   920: i2f
    //   921: fstore #6
    //   923: goto -> 930
    //   926: fload #5
    //   928: fstore #6
    //   930: fconst_0
    //   931: fstore #7
    //   933: aconst_null
    //   934: astore #17
    //   936: iconst_0
    //   937: istore #8
    //   939: iload #8
    //   941: iload #9
    //   943: if_icmpge -> 1176
    //   946: aload_0
    //   947: iload #8
    //   949: invokevirtual get : (I)Ljava/lang/Object;
    //   952: checkcast androidx/constraintlayout/solver/widgets/ConstraintWidget
    //   955: astore #19
    //   957: aload #19
    //   959: getfield mWeight : [F
    //   962: iload_2
    //   963: faload
    //   964: fstore #5
    //   966: fload #5
    //   968: fconst_0
    //   969: fcmpg
    //   970: ifge -> 1019
    //   973: aload #4
    //   975: getfield mHasComplexMatchWeights : Z
    //   978: ifeq -> 1013
    //   981: aload_1
    //   982: aload #19
    //   984: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   987: iload_3
    //   988: iconst_1
    //   989: iadd
    //   990: aaload
    //   991: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   994: aload #19
    //   996: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   999: iload_3
    //   1000: aaload
    //   1001: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1004: iconst_0
    //   1005: iconst_4
    //   1006: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   1009: pop
    //   1010: goto -> 1056
    //   1013: fconst_1
    //   1014: fstore #5
    //   1016: goto -> 1019
    //   1019: fload #5
    //   1021: fconst_0
    //   1022: fcmpl
    //   1023: ifne -> 1063
    //   1026: aload_1
    //   1027: aload #19
    //   1029: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1032: iload_3
    //   1033: iconst_1
    //   1034: iadd
    //   1035: aaload
    //   1036: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1039: aload #19
    //   1041: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1044: iload_3
    //   1045: aaload
    //   1046: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1049: iconst_0
    //   1050: bipush #8
    //   1052: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   1055: pop
    //   1056: fload #7
    //   1058: fstore #5
    //   1060: goto -> 1166
    //   1063: aload #17
    //   1065: ifnull -> 1162
    //   1068: aload #17
    //   1070: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1073: iload_3
    //   1074: aaload
    //   1075: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1078: astore #21
    //   1080: aload #17
    //   1082: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1085: astore #17
    //   1087: iload_3
    //   1088: iconst_1
    //   1089: iadd
    //   1090: istore #12
    //   1092: aload #17
    //   1094: iload #12
    //   1096: aaload
    //   1097: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1100: astore #17
    //   1102: aload #19
    //   1104: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1107: iload_3
    //   1108: aaload
    //   1109: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1112: astore #27
    //   1114: aload #19
    //   1116: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1119: iload #12
    //   1121: aaload
    //   1122: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1125: astore #28
    //   1127: aload_1
    //   1128: invokevirtual createRow : ()Landroidx/constraintlayout/solver/ArrayRow;
    //   1131: astore #22
    //   1133: aload #22
    //   1135: fload #7
    //   1137: fload #6
    //   1139: fload #5
    //   1141: aload #21
    //   1143: aload #17
    //   1145: aload #27
    //   1147: aload #28
    //   1149: invokevirtual createRowEqualMatchDimensions : (FFFLandroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;)Landroidx/constraintlayout/solver/ArrayRow;
    //   1152: pop
    //   1153: aload_1
    //   1154: aload #22
    //   1156: invokevirtual addConstraint : (Landroidx/constraintlayout/solver/ArrayRow;)V
    //   1159: goto -> 1162
    //   1162: aload #19
    //   1164: astore #17
    //   1166: iinc #8, 1
    //   1169: fload #5
    //   1171: fstore #7
    //   1173: goto -> 939
    //   1176: aload #20
    //   1178: ifnull -> 1353
    //   1181: aload #20
    //   1183: aload #24
    //   1185: if_acmpeq -> 1193
    //   1188: iload #13
    //   1190: ifeq -> 1353
    //   1193: aload #26
    //   1195: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1198: iload_3
    //   1199: aaload
    //   1200: astore_0
    //   1201: aload #23
    //   1203: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1206: astore #4
    //   1208: iload_3
    //   1209: iconst_1
    //   1210: iadd
    //   1211: istore #8
    //   1213: aload #4
    //   1215: iload #8
    //   1217: aaload
    //   1218: astore #4
    //   1220: aload_0
    //   1221: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1224: ifnull -> 1238
    //   1227: aload_0
    //   1228: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1231: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1234: astore_0
    //   1235: goto -> 1240
    //   1238: aconst_null
    //   1239: astore_0
    //   1240: aload #4
    //   1242: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1245: ifnull -> 1261
    //   1248: aload #4
    //   1250: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1253: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1256: astore #4
    //   1258: goto -> 1264
    //   1261: aconst_null
    //   1262: astore #4
    //   1264: aload #20
    //   1266: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1269: iload_3
    //   1270: aaload
    //   1271: astore #19
    //   1273: aload #24
    //   1275: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1278: iload #8
    //   1280: aaload
    //   1281: astore #17
    //   1283: aload_0
    //   1284: ifnull -> 2428
    //   1287: aload #4
    //   1289: ifnull -> 2428
    //   1292: iload_2
    //   1293: ifne -> 1306
    //   1296: aload #18
    //   1298: getfield mHorizontalBiasPercent : F
    //   1301: fstore #5
    //   1303: goto -> 1313
    //   1306: aload #18
    //   1308: getfield mVerticalBiasPercent : F
    //   1311: fstore #5
    //   1313: aload #19
    //   1315: invokevirtual getMargin : ()I
    //   1318: istore #8
    //   1320: aload #17
    //   1322: invokevirtual getMargin : ()I
    //   1325: istore_2
    //   1326: aload_1
    //   1327: aload #19
    //   1329: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1332: aload_0
    //   1333: iload #8
    //   1335: fload #5
    //   1337: aload #4
    //   1339: aload #17
    //   1341: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1344: iload_2
    //   1345: bipush #7
    //   1347: invokevirtual addCentering : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;IFLandroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   1350: goto -> 2428
    //   1353: iload #10
    //   1355: ifeq -> 1845
    //   1358: aload #20
    //   1360: ifnull -> 1845
    //   1363: aload #4
    //   1365: getfield mWidgetsMatchCount : I
    //   1368: ifle -> 1390
    //   1371: aload #4
    //   1373: getfield mWidgetsCount : I
    //   1376: aload #4
    //   1378: getfield mWidgetsMatchCount : I
    //   1381: if_icmpne -> 1390
    //   1384: iconst_1
    //   1385: istore #12
    //   1387: goto -> 1393
    //   1390: iconst_0
    //   1391: istore #12
    //   1393: aload #20
    //   1395: astore #4
    //   1397: aload #4
    //   1399: astore #19
    //   1401: aload #4
    //   1403: ifnull -> 2428
    //   1406: aload #4
    //   1408: getfield mNextChainWidget : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   1411: iload_2
    //   1412: aaload
    //   1413: astore #17
    //   1415: aload #17
    //   1417: ifnull -> 1442
    //   1420: aload #17
    //   1422: invokevirtual getVisibility : ()I
    //   1425: bipush #8
    //   1427: if_icmpne -> 1442
    //   1430: aload #17
    //   1432: getfield mNextChainWidget : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   1435: iload_2
    //   1436: aaload
    //   1437: astore #17
    //   1439: goto -> 1415
    //   1442: aload #17
    //   1444: ifnonnull -> 1460
    //   1447: aload #4
    //   1449: aload #24
    //   1451: if_acmpne -> 1457
    //   1454: goto -> 1460
    //   1457: goto -> 1824
    //   1460: aload #4
    //   1462: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1465: iload_3
    //   1466: aaload
    //   1467: astore #21
    //   1469: aload #21
    //   1471: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1474: astore #27
    //   1476: aload #21
    //   1478: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1481: ifnull -> 1497
    //   1484: aload #21
    //   1486: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1489: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1492: astore #18
    //   1494: goto -> 1500
    //   1497: aconst_null
    //   1498: astore #18
    //   1500: aload #19
    //   1502: aload #4
    //   1504: if_acmpeq -> 1523
    //   1507: aload #19
    //   1509: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1512: iload_3
    //   1513: iconst_1
    //   1514: iadd
    //   1515: aaload
    //   1516: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1519: astore_0
    //   1520: goto -> 1575
    //   1523: aload #18
    //   1525: astore_0
    //   1526: aload #4
    //   1528: aload #20
    //   1530: if_acmpne -> 1575
    //   1533: aload #18
    //   1535: astore_0
    //   1536: aload #19
    //   1538: aload #4
    //   1540: if_acmpne -> 1575
    //   1543: aload #26
    //   1545: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1548: iload_3
    //   1549: aaload
    //   1550: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1553: ifnull -> 1573
    //   1556: aload #26
    //   1558: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1561: iload_3
    //   1562: aaload
    //   1563: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1566: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1569: astore_0
    //   1570: goto -> 1575
    //   1573: aconst_null
    //   1574: astore_0
    //   1575: aload #21
    //   1577: invokevirtual getMargin : ()I
    //   1580: istore #13
    //   1582: aload #4
    //   1584: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1587: astore #18
    //   1589: iload_3
    //   1590: iconst_1
    //   1591: iadd
    //   1592: istore #14
    //   1594: aload #18
    //   1596: iload #14
    //   1598: aaload
    //   1599: invokevirtual getMargin : ()I
    //   1602: istore #9
    //   1604: aload #17
    //   1606: ifnull -> 1641
    //   1609: aload #17
    //   1611: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1614: iload_3
    //   1615: aaload
    //   1616: astore #21
    //   1618: aload #21
    //   1620: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1623: astore #18
    //   1625: aload #4
    //   1627: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1630: iload #14
    //   1632: aaload
    //   1633: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1636: astore #22
    //   1638: goto -> 1685
    //   1641: aload #23
    //   1643: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1646: iload #14
    //   1648: aaload
    //   1649: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1652: astore #21
    //   1654: aload #21
    //   1656: ifnull -> 1669
    //   1659: aload #21
    //   1661: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1664: astore #18
    //   1666: goto -> 1672
    //   1669: aconst_null
    //   1670: astore #18
    //   1672: aload #4
    //   1674: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1677: iload #14
    //   1679: aaload
    //   1680: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1683: astore #22
    //   1685: iload #9
    //   1687: istore #8
    //   1689: aload #21
    //   1691: ifnull -> 1704
    //   1694: iload #9
    //   1696: aload #21
    //   1698: invokevirtual getMargin : ()I
    //   1701: iadd
    //   1702: istore #8
    //   1704: iload #13
    //   1706: istore #9
    //   1708: aload #19
    //   1710: ifnull -> 1729
    //   1713: iload #13
    //   1715: aload #19
    //   1717: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1720: iload #14
    //   1722: aaload
    //   1723: invokevirtual getMargin : ()I
    //   1726: iadd
    //   1727: istore #9
    //   1729: aload #27
    //   1731: ifnull -> 1457
    //   1734: aload_0
    //   1735: ifnull -> 1457
    //   1738: aload #18
    //   1740: ifnull -> 1457
    //   1743: aload #22
    //   1745: ifnull -> 1457
    //   1748: aload #4
    //   1750: aload #20
    //   1752: if_acmpne -> 1767
    //   1755: aload #20
    //   1757: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1760: iload_3
    //   1761: aaload
    //   1762: invokevirtual getMargin : ()I
    //   1765: istore #9
    //   1767: aload #4
    //   1769: aload #24
    //   1771: if_acmpne -> 1790
    //   1774: aload #24
    //   1776: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1779: iload #14
    //   1781: aaload
    //   1782: invokevirtual getMargin : ()I
    //   1785: istore #8
    //   1787: goto -> 1790
    //   1790: iload #12
    //   1792: ifeq -> 1802
    //   1795: bipush #8
    //   1797: istore #13
    //   1799: goto -> 1805
    //   1802: iconst_5
    //   1803: istore #13
    //   1805: aload_1
    //   1806: aload #27
    //   1808: aload_0
    //   1809: iload #9
    //   1811: ldc 0.5
    //   1813: aload #18
    //   1815: aload #22
    //   1817: iload #8
    //   1819: iload #13
    //   1821: invokevirtual addCentering : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;IFLandroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   1824: aload #4
    //   1826: invokevirtual getVisibility : ()I
    //   1829: bipush #8
    //   1831: if_icmpeq -> 1838
    //   1834: aload #4
    //   1836: astore #19
    //   1838: aload #17
    //   1840: astore #4
    //   1842: goto -> 1401
    //   1845: bipush #8
    //   1847: istore #8
    //   1849: iload #11
    //   1851: ifeq -> 2428
    //   1854: aload #20
    //   1856: ifnull -> 2428
    //   1859: aload #4
    //   1861: getfield mWidgetsMatchCount : I
    //   1864: ifle -> 1886
    //   1867: aload #4
    //   1869: getfield mWidgetsCount : I
    //   1872: aload #4
    //   1874: getfield mWidgetsMatchCount : I
    //   1877: if_icmpne -> 1886
    //   1880: iconst_1
    //   1881: istore #9
    //   1883: goto -> 1889
    //   1886: iconst_0
    //   1887: istore #9
    //   1889: aload #20
    //   1891: astore #4
    //   1893: aload #4
    //   1895: astore #17
    //   1897: aload #4
    //   1899: ifnull -> 2268
    //   1902: aload #4
    //   1904: getfield mNextChainWidget : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   1907: iload_2
    //   1908: aaload
    //   1909: astore_0
    //   1910: aload_0
    //   1911: ifnull -> 1933
    //   1914: aload_0
    //   1915: invokevirtual getVisibility : ()I
    //   1918: iload #8
    //   1920: if_icmpne -> 1933
    //   1923: aload_0
    //   1924: getfield mNextChainWidget : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   1927: iload_2
    //   1928: aaload
    //   1929: astore_0
    //   1930: goto -> 1910
    //   1933: aload #4
    //   1935: aload #20
    //   1937: if_acmpeq -> 2241
    //   1940: aload #4
    //   1942: aload #24
    //   1944: if_acmpeq -> 2241
    //   1947: aload_0
    //   1948: ifnull -> 2241
    //   1951: aload_0
    //   1952: aload #24
    //   1954: if_acmpne -> 1962
    //   1957: aconst_null
    //   1958: astore_0
    //   1959: goto -> 1962
    //   1962: aload #4
    //   1964: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1967: iload_3
    //   1968: aaload
    //   1969: astore #18
    //   1971: aload #18
    //   1973: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1976: astore #27
    //   1978: aload #18
    //   1980: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1983: ifnull -> 1996
    //   1986: aload #18
    //   1988: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1991: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1994: astore #19
    //   1996: aload #17
    //   1998: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2001: astore #19
    //   2003: iload_3
    //   2004: iconst_1
    //   2005: iadd
    //   2006: istore #14
    //   2008: aload #19
    //   2010: iload #14
    //   2012: aaload
    //   2013: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2016: astore #28
    //   2018: aload #18
    //   2020: invokevirtual getMargin : ()I
    //   2023: istore #13
    //   2025: aload #4
    //   2027: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2030: iload #14
    //   2032: aaload
    //   2033: invokevirtual getMargin : ()I
    //   2036: istore #12
    //   2038: aload_0
    //   2039: ifnull -> 2084
    //   2042: aload_0
    //   2043: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2046: iload_3
    //   2047: aaload
    //   2048: astore #19
    //   2050: aload #19
    //   2052: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2055: astore #21
    //   2057: aload #19
    //   2059: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2062: ifnull -> 2078
    //   2065: aload #19
    //   2067: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2070: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2073: astore #18
    //   2075: goto -> 2132
    //   2078: aconst_null
    //   2079: astore #18
    //   2081: goto -> 2132
    //   2084: aload #24
    //   2086: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2089: iload_3
    //   2090: aaload
    //   2091: astore #22
    //   2093: aload #22
    //   2095: ifnull -> 2108
    //   2098: aload #22
    //   2100: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2103: astore #19
    //   2105: goto -> 2111
    //   2108: aconst_null
    //   2109: astore #19
    //   2111: aload #4
    //   2113: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2116: iload #14
    //   2118: aaload
    //   2119: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2122: astore #18
    //   2124: aload #19
    //   2126: astore #21
    //   2128: aload #22
    //   2130: astore #19
    //   2132: iload #12
    //   2134: istore #8
    //   2136: aload #19
    //   2138: ifnull -> 2151
    //   2141: iload #12
    //   2143: aload #19
    //   2145: invokevirtual getMargin : ()I
    //   2148: iadd
    //   2149: istore #8
    //   2151: iload #13
    //   2153: istore #12
    //   2155: aload #17
    //   2157: ifnull -> 2176
    //   2160: iload #13
    //   2162: aload #17
    //   2164: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2167: iload #14
    //   2169: aaload
    //   2170: invokevirtual getMargin : ()I
    //   2173: iadd
    //   2174: istore #12
    //   2176: iload #9
    //   2178: ifeq -> 2188
    //   2181: bipush #8
    //   2183: istore #13
    //   2185: goto -> 2191
    //   2188: iconst_4
    //   2189: istore #13
    //   2191: aload #27
    //   2193: ifnull -> 2234
    //   2196: aload #28
    //   2198: ifnull -> 2234
    //   2201: aload #21
    //   2203: ifnull -> 2234
    //   2206: aload #18
    //   2208: ifnull -> 2234
    //   2211: aload_1
    //   2212: aload #27
    //   2214: aload #28
    //   2216: iload #12
    //   2218: ldc 0.5
    //   2220: aload #21
    //   2222: aload #18
    //   2224: iload #8
    //   2226: iload #13
    //   2228: invokevirtual addCentering : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;IFLandroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   2231: goto -> 2234
    //   2234: bipush #8
    //   2236: istore #8
    //   2238: goto -> 2241
    //   2241: aload #4
    //   2243: invokevirtual getVisibility : ()I
    //   2246: iload #8
    //   2248: if_icmpeq -> 2254
    //   2251: goto -> 2258
    //   2254: aload #17
    //   2256: astore #4
    //   2258: aload #4
    //   2260: astore #17
    //   2262: aload_0
    //   2263: astore #4
    //   2265: goto -> 1897
    //   2268: aload #20
    //   2270: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2273: iload_3
    //   2274: aaload
    //   2275: astore_0
    //   2276: aload #26
    //   2278: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2281: iload_3
    //   2282: aaload
    //   2283: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2286: astore #4
    //   2288: aload #24
    //   2290: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2293: astore #17
    //   2295: iload_3
    //   2296: iconst_1
    //   2297: iadd
    //   2298: istore_2
    //   2299: aload #17
    //   2301: iload_2
    //   2302: aaload
    //   2303: astore #18
    //   2305: aload #23
    //   2307: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2310: iload_2
    //   2311: aaload
    //   2312: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2315: astore #17
    //   2317: aload #4
    //   2319: ifnull -> 2394
    //   2322: aload #20
    //   2324: aload #24
    //   2326: if_acmpeq -> 2351
    //   2329: aload_1
    //   2330: aload_0
    //   2331: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2334: aload #4
    //   2336: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2339: aload_0
    //   2340: invokevirtual getMargin : ()I
    //   2343: iconst_5
    //   2344: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   2347: pop
    //   2348: goto -> 2394
    //   2351: aload #17
    //   2353: ifnull -> 2394
    //   2356: aload_1
    //   2357: aload_0
    //   2358: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2361: aload #4
    //   2363: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2366: aload_0
    //   2367: invokevirtual getMargin : ()I
    //   2370: ldc 0.5
    //   2372: aload #18
    //   2374: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2377: aload #17
    //   2379: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2382: aload #18
    //   2384: invokevirtual getMargin : ()I
    //   2387: iconst_5
    //   2388: invokevirtual addCentering : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;IFLandroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   2391: goto -> 2394
    //   2394: aload #17
    //   2396: ifnull -> 2428
    //   2399: aload #20
    //   2401: aload #24
    //   2403: if_acmpeq -> 2428
    //   2406: aload_1
    //   2407: aload #18
    //   2409: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2412: aload #17
    //   2414: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2417: aload #18
    //   2419: invokevirtual getMargin : ()I
    //   2422: ineg
    //   2423: iconst_5
    //   2424: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   2427: pop
    //   2428: iload #10
    //   2430: ifne -> 2438
    //   2433: iload #11
    //   2435: ifeq -> 2648
    //   2438: aload #20
    //   2440: ifnull -> 2648
    //   2443: aload #20
    //   2445: aload #24
    //   2447: if_acmpeq -> 2648
    //   2450: aload #20
    //   2452: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2455: iload_3
    //   2456: aaload
    //   2457: astore #18
    //   2459: aload #24
    //   2461: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2464: astore_0
    //   2465: iload_3
    //   2466: iconst_1
    //   2467: iadd
    //   2468: istore_2
    //   2469: aload_0
    //   2470: iload_2
    //   2471: aaload
    //   2472: astore #17
    //   2474: aload #18
    //   2476: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2479: ifnull -> 2495
    //   2482: aload #18
    //   2484: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2487: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2490: astore #4
    //   2492: goto -> 2498
    //   2495: aconst_null
    //   2496: astore #4
    //   2498: aload #17
    //   2500: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2503: ifnull -> 2518
    //   2506: aload #17
    //   2508: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2511: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2514: astore_0
    //   2515: goto -> 2520
    //   2518: aconst_null
    //   2519: astore_0
    //   2520: aload #23
    //   2522: aload #24
    //   2524: if_acmpeq -> 2559
    //   2527: aload #23
    //   2529: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2532: iload_2
    //   2533: aaload
    //   2534: astore #19
    //   2536: aload #25
    //   2538: astore_0
    //   2539: aload #19
    //   2541: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2544: ifnull -> 2556
    //   2547: aload #19
    //   2549: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2552: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2555: astore_0
    //   2556: goto -> 2559
    //   2559: aload #20
    //   2561: aload #24
    //   2563: if_acmpne -> 2584
    //   2566: aload #20
    //   2568: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2571: iload_3
    //   2572: aaload
    //   2573: astore #18
    //   2575: aload #20
    //   2577: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2580: iload_2
    //   2581: aaload
    //   2582: astore #17
    //   2584: aload #4
    //   2586: ifnull -> 2648
    //   2589: aload_0
    //   2590: ifnull -> 2648
    //   2593: aload #18
    //   2595: invokevirtual getMargin : ()I
    //   2598: istore_3
    //   2599: aload #24
    //   2601: ifnonnull -> 2611
    //   2604: aload #23
    //   2606: astore #19
    //   2608: goto -> 2615
    //   2611: aload #24
    //   2613: astore #19
    //   2615: aload #19
    //   2617: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2620: iload_2
    //   2621: aaload
    //   2622: invokevirtual getMargin : ()I
    //   2625: istore_2
    //   2626: aload_1
    //   2627: aload #18
    //   2629: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2632: aload #4
    //   2634: iload_3
    //   2635: ldc 0.5
    //   2637: aload_0
    //   2638: aload #17
    //   2640: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   2643: iload_2
    //   2644: iconst_5
    //   2645: invokevirtual addCentering : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;IFLandroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   2648: return
  }
  
  public static void applyChainConstraints(ConstraintWidgetContainer paramConstraintWidgetContainer, LinearSystem paramLinearSystem, ArrayList<ConstraintWidget> paramArrayList, int paramInt) {
    byte b1;
    int i;
    ChainHead[] arrayOfChainHead;
    byte b2 = 0;
    if (paramInt == 0) {
      i = paramConstraintWidgetContainer.mHorizontalChainsSize;
      arrayOfChainHead = paramConstraintWidgetContainer.mHorizontalChainsArray;
      b1 = 0;
    } else {
      i = paramConstraintWidgetContainer.mVerticalChainsSize;
      arrayOfChainHead = paramConstraintWidgetContainer.mVerticalChainsArray;
      b1 = 2;
    } 
    while (b2 < i) {
      ChainHead chainHead = arrayOfChainHead[b2];
      chainHead.define();
      if (paramArrayList == null || (paramArrayList != null && paramArrayList.contains(chainHead.mFirst)))
        applyChainConstraints(paramConstraintWidgetContainer, paramLinearSystem, paramInt, b1, chainHead); 
      b2++;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\constraintlayout\solver\widgets\Chain.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */