package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import java.util.HashMap;

public class Barrier extends HelperWidget {
  public static final int BOTTOM = 3;
  
  public static final int LEFT = 0;
  
  public static final int RIGHT = 1;
  
  public static final int TOP = 2;
  
  private static final boolean USE_RELAX_GONE = false;
  
  private static final boolean USE_RESOLUTION = true;
  
  private boolean mAllowsGoneWidget = true;
  
  private int mBarrierType = 0;
  
  private int mMargin = 0;
  
  boolean resolved = false;
  
  public Barrier() {}
  
  public Barrier(String paramString) {
    setDebugName(paramString);
  }
  
  public void addToSolver(LinearSystem paramLinearSystem, boolean paramBoolean) {
    // Byte code:
    //   0: aload_0
    //   1: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   4: iconst_0
    //   5: aload_0
    //   6: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   9: aastore
    //   10: aload_0
    //   11: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   14: iconst_2
    //   15: aload_0
    //   16: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   19: aastore
    //   20: aload_0
    //   21: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   24: iconst_1
    //   25: aload_0
    //   26: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   29: aastore
    //   30: aload_0
    //   31: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   34: iconst_3
    //   35: aload_0
    //   36: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   39: aastore
    //   40: iconst_0
    //   41: istore_3
    //   42: iload_3
    //   43: aload_0
    //   44: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   47: arraylength
    //   48: if_icmpge -> 76
    //   51: aload_0
    //   52: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   55: iload_3
    //   56: aaload
    //   57: aload_1
    //   58: aload_0
    //   59: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   62: iload_3
    //   63: aaload
    //   64: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   67: putfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   70: iinc #3, 1
    //   73: goto -> 42
    //   76: aload_0
    //   77: getfield mBarrierType : I
    //   80: istore_3
    //   81: iload_3
    //   82: iflt -> 1029
    //   85: iload_3
    //   86: iconst_4
    //   87: if_icmpge -> 1029
    //   90: aload_0
    //   91: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   94: aload_0
    //   95: getfield mBarrierType : I
    //   98: aaload
    //   99: astore #7
    //   101: aload_0
    //   102: getfield resolved : Z
    //   105: ifne -> 113
    //   108: aload_0
    //   109: invokevirtual allSolved : ()Z
    //   112: pop
    //   113: aload_0
    //   114: getfield resolved : Z
    //   117: ifeq -> 216
    //   120: aload_0
    //   121: iconst_0
    //   122: putfield resolved : Z
    //   125: aload_0
    //   126: getfield mBarrierType : I
    //   129: istore_3
    //   130: iload_3
    //   131: ifeq -> 185
    //   134: iload_3
    //   135: iconst_1
    //   136: if_icmpne -> 142
    //   139: goto -> 185
    //   142: iload_3
    //   143: iconst_2
    //   144: if_icmpeq -> 152
    //   147: iload_3
    //   148: iconst_3
    //   149: if_icmpne -> 215
    //   152: aload_1
    //   153: aload_0
    //   154: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   157: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   160: aload_0
    //   161: getfield mY : I
    //   164: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   167: aload_1
    //   168: aload_0
    //   169: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   172: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   175: aload_0
    //   176: getfield mY : I
    //   179: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   182: goto -> 215
    //   185: aload_1
    //   186: aload_0
    //   187: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   190: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   193: aload_0
    //   194: getfield mX : I
    //   197: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   200: aload_1
    //   201: aload_0
    //   202: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   205: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   208: aload_0
    //   209: getfield mX : I
    //   212: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   215: return
    //   216: iconst_0
    //   217: istore_3
    //   218: iload_3
    //   219: aload_0
    //   220: getfield mWidgetsCount : I
    //   223: if_icmpge -> 367
    //   226: aload_0
    //   227: getfield mWidgets : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   230: iload_3
    //   231: aaload
    //   232: astore #8
    //   234: aload_0
    //   235: getfield mAllowsGoneWidget : Z
    //   238: ifne -> 252
    //   241: aload #8
    //   243: invokevirtual allowedInBarrier : ()Z
    //   246: ifne -> 252
    //   249: goto -> 361
    //   252: aload_0
    //   253: getfield mBarrierType : I
    //   256: istore #4
    //   258: iload #4
    //   260: ifeq -> 269
    //   263: iload #4
    //   265: iconst_1
    //   266: if_icmpne -> 307
    //   269: aload #8
    //   271: invokevirtual getHorizontalDimensionBehaviour : ()Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   274: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   277: if_acmpne -> 307
    //   280: aload #8
    //   282: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   285: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   288: ifnull -> 307
    //   291: aload #8
    //   293: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   296: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   299: ifnull -> 307
    //   302: iconst_1
    //   303: istore_2
    //   304: goto -> 369
    //   307: aload_0
    //   308: getfield mBarrierType : I
    //   311: istore #4
    //   313: iload #4
    //   315: iconst_2
    //   316: if_icmpeq -> 325
    //   319: iload #4
    //   321: iconst_3
    //   322: if_icmpne -> 361
    //   325: aload #8
    //   327: invokevirtual getVerticalDimensionBehaviour : ()Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   330: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   333: if_acmpne -> 361
    //   336: aload #8
    //   338: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   341: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   344: ifnull -> 361
    //   347: aload #8
    //   349: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   352: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   355: ifnull -> 361
    //   358: goto -> 302
    //   361: iinc #3, 1
    //   364: goto -> 218
    //   367: iconst_0
    //   368: istore_2
    //   369: aload_0
    //   370: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   373: invokevirtual hasCenteredDependents : ()Z
    //   376: ifne -> 397
    //   379: aload_0
    //   380: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   383: invokevirtual hasCenteredDependents : ()Z
    //   386: ifeq -> 392
    //   389: goto -> 397
    //   392: iconst_0
    //   393: istore_3
    //   394: goto -> 399
    //   397: iconst_1
    //   398: istore_3
    //   399: aload_0
    //   400: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   403: invokevirtual hasCenteredDependents : ()Z
    //   406: ifne -> 428
    //   409: aload_0
    //   410: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   413: invokevirtual hasCenteredDependents : ()Z
    //   416: ifeq -> 422
    //   419: goto -> 428
    //   422: iconst_0
    //   423: istore #4
    //   425: goto -> 431
    //   428: iconst_1
    //   429: istore #4
    //   431: iload_2
    //   432: ifne -> 488
    //   435: aload_0
    //   436: getfield mBarrierType : I
    //   439: istore #5
    //   441: iload #5
    //   443: ifne -> 450
    //   446: iload_3
    //   447: ifne -> 482
    //   450: iload #5
    //   452: iconst_2
    //   453: if_icmpne -> 461
    //   456: iload #4
    //   458: ifne -> 482
    //   461: iload #5
    //   463: iconst_1
    //   464: if_icmpne -> 471
    //   467: iload_3
    //   468: ifne -> 482
    //   471: iload #5
    //   473: iconst_3
    //   474: if_icmpne -> 488
    //   477: iload #4
    //   479: ifeq -> 488
    //   482: iconst_1
    //   483: istore #4
    //   485: goto -> 491
    //   488: iconst_0
    //   489: istore #4
    //   491: iconst_5
    //   492: istore_3
    //   493: iload #4
    //   495: ifne -> 500
    //   498: iconst_4
    //   499: istore_3
    //   500: iconst_0
    //   501: istore #4
    //   503: iload #4
    //   505: aload_0
    //   506: getfield mWidgetsCount : I
    //   509: if_icmpge -> 716
    //   512: aload_0
    //   513: getfield mWidgets : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   516: iload #4
    //   518: aaload
    //   519: astore #9
    //   521: aload_0
    //   522: getfield mAllowsGoneWidget : Z
    //   525: ifne -> 539
    //   528: aload #9
    //   530: invokevirtual allowedInBarrier : ()Z
    //   533: ifne -> 539
    //   536: goto -> 710
    //   539: aload_1
    //   540: aload #9
    //   542: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   545: aload_0
    //   546: getfield mBarrierType : I
    //   549: aaload
    //   550: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   553: astore #8
    //   555: aload #9
    //   557: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   560: aload_0
    //   561: getfield mBarrierType : I
    //   564: aaload
    //   565: aload #8
    //   567: putfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   570: aload #9
    //   572: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   575: aload_0
    //   576: getfield mBarrierType : I
    //   579: aaload
    //   580: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   583: ifnull -> 626
    //   586: aload #9
    //   588: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   591: aload_0
    //   592: getfield mBarrierType : I
    //   595: aaload
    //   596: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   599: getfield mOwner : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   602: aload_0
    //   603: if_acmpne -> 626
    //   606: aload #9
    //   608: getfield mListAnchors : [Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   611: aload_0
    //   612: getfield mBarrierType : I
    //   615: aaload
    //   616: getfield mMargin : I
    //   619: iconst_0
    //   620: iadd
    //   621: istore #5
    //   623: goto -> 629
    //   626: iconst_0
    //   627: istore #5
    //   629: aload_0
    //   630: getfield mBarrierType : I
    //   633: istore #6
    //   635: iload #6
    //   637: ifeq -> 671
    //   640: iload #6
    //   642: iconst_2
    //   643: if_icmpne -> 649
    //   646: goto -> 671
    //   649: aload_1
    //   650: aload #7
    //   652: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   655: aload #8
    //   657: aload_0
    //   658: getfield mMargin : I
    //   661: iload #5
    //   663: iadd
    //   664: iload_2
    //   665: invokevirtual addGreaterBarrier : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;IZ)V
    //   668: goto -> 690
    //   671: aload_1
    //   672: aload #7
    //   674: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   677: aload #8
    //   679: aload_0
    //   680: getfield mMargin : I
    //   683: iload #5
    //   685: isub
    //   686: iload_2
    //   687: invokevirtual addLowerBarrier : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;IZ)V
    //   690: aload_1
    //   691: aload #7
    //   693: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   696: aload #8
    //   698: aload_0
    //   699: getfield mMargin : I
    //   702: iload #5
    //   704: iadd
    //   705: iload_3
    //   706: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   709: pop
    //   710: iinc #4, 1
    //   713: goto -> 503
    //   716: aload_0
    //   717: getfield mBarrierType : I
    //   720: istore_3
    //   721: iload_3
    //   722: ifne -> 798
    //   725: aload_1
    //   726: aload_0
    //   727: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   730: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   733: aload_0
    //   734: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   737: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   740: iconst_0
    //   741: bipush #8
    //   743: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   746: pop
    //   747: aload_1
    //   748: aload_0
    //   749: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   752: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   755: aload_0
    //   756: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   759: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   762: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   765: iconst_0
    //   766: iconst_4
    //   767: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   770: pop
    //   771: aload_1
    //   772: aload_0
    //   773: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   776: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   779: aload_0
    //   780: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   783: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   786: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   789: iconst_0
    //   790: iconst_0
    //   791: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   794: pop
    //   795: goto -> 1029
    //   798: iload_3
    //   799: iconst_1
    //   800: if_icmpne -> 876
    //   803: aload_1
    //   804: aload_0
    //   805: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   808: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   811: aload_0
    //   812: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   815: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   818: iconst_0
    //   819: bipush #8
    //   821: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   824: pop
    //   825: aload_1
    //   826: aload_0
    //   827: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   830: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   833: aload_0
    //   834: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   837: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   840: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   843: iconst_0
    //   844: iconst_4
    //   845: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   848: pop
    //   849: aload_1
    //   850: aload_0
    //   851: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   854: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   857: aload_0
    //   858: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   861: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   864: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   867: iconst_0
    //   868: iconst_0
    //   869: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   872: pop
    //   873: goto -> 1029
    //   876: iload_3
    //   877: iconst_2
    //   878: if_icmpne -> 954
    //   881: aload_1
    //   882: aload_0
    //   883: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   886: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   889: aload_0
    //   890: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   893: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   896: iconst_0
    //   897: bipush #8
    //   899: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   902: pop
    //   903: aload_1
    //   904: aload_0
    //   905: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   908: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   911: aload_0
    //   912: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   915: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   918: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   921: iconst_0
    //   922: iconst_4
    //   923: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   926: pop
    //   927: aload_1
    //   928: aload_0
    //   929: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   932: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   935: aload_0
    //   936: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   939: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   942: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   945: iconst_0
    //   946: iconst_0
    //   947: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   950: pop
    //   951: goto -> 1029
    //   954: iload_3
    //   955: iconst_3
    //   956: if_icmpne -> 1029
    //   959: aload_1
    //   960: aload_0
    //   961: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   964: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   967: aload_0
    //   968: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   971: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   974: iconst_0
    //   975: bipush #8
    //   977: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   980: pop
    //   981: aload_1
    //   982: aload_0
    //   983: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   986: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   989: aload_0
    //   990: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   993: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   996: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   999: iconst_0
    //   1000: iconst_4
    //   1001: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   1004: pop
    //   1005: aload_1
    //   1006: aload_0
    //   1007: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1010: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1013: aload_0
    //   1014: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   1017: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1020: getfield mSolverVariable : Landroidx/constraintlayout/solver/SolverVariable;
    //   1023: iconst_0
    //   1024: iconst_0
    //   1025: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   1028: pop
    //   1029: return
  }
  
  public boolean allSolved() {
    // Byte code:
    //   0: iconst_0
    //   1: istore #5
    //   3: iconst_0
    //   4: istore_1
    //   5: iconst_1
    //   6: istore_2
    //   7: iload_1
    //   8: aload_0
    //   9: getfield mWidgetsCount : I
    //   12: if_icmpge -> 111
    //   15: aload_0
    //   16: getfield mWidgets : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   19: iload_1
    //   20: aaload
    //   21: astore #7
    //   23: aload_0
    //   24: getfield mAllowsGoneWidget : Z
    //   27: ifne -> 43
    //   30: aload #7
    //   32: invokevirtual allowedInBarrier : ()Z
    //   35: ifne -> 43
    //   38: iload_2
    //   39: istore_3
    //   40: goto -> 103
    //   43: aload_0
    //   44: getfield mBarrierType : I
    //   47: istore_3
    //   48: iload_3
    //   49: ifeq -> 57
    //   52: iload_3
    //   53: iconst_1
    //   54: if_icmpne -> 70
    //   57: aload #7
    //   59: invokevirtual isResolvedHorizontally : ()Z
    //   62: ifne -> 70
    //   65: iconst_0
    //   66: istore_3
    //   67: goto -> 103
    //   70: aload_0
    //   71: getfield mBarrierType : I
    //   74: istore #4
    //   76: iload #4
    //   78: iconst_2
    //   79: if_icmpeq -> 90
    //   82: iload_2
    //   83: istore_3
    //   84: iload #4
    //   86: iconst_3
    //   87: if_icmpne -> 103
    //   90: iload_2
    //   91: istore_3
    //   92: aload #7
    //   94: invokevirtual isResolvedVertically : ()Z
    //   97: ifne -> 103
    //   100: goto -> 65
    //   103: iinc #1, 1
    //   106: iload_3
    //   107: istore_2
    //   108: goto -> 7
    //   111: iload_2
    //   112: ifeq -> 429
    //   115: aload_0
    //   116: getfield mWidgetsCount : I
    //   119: ifle -> 429
    //   122: iconst_0
    //   123: istore_1
    //   124: iconst_0
    //   125: istore #4
    //   127: iload #5
    //   129: aload_0
    //   130: getfield mWidgetsCount : I
    //   133: if_icmpge -> 383
    //   136: aload_0
    //   137: getfield mWidgets : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   140: iload #5
    //   142: aaload
    //   143: astore #7
    //   145: aload_0
    //   146: getfield mAllowsGoneWidget : Z
    //   149: ifne -> 163
    //   152: aload #7
    //   154: invokevirtual allowedInBarrier : ()Z
    //   157: ifne -> 163
    //   160: goto -> 377
    //   163: iload_1
    //   164: istore_3
    //   165: iload #4
    //   167: istore_2
    //   168: iload #4
    //   170: ifne -> 258
    //   173: aload_0
    //   174: getfield mBarrierType : I
    //   177: istore_2
    //   178: iload_2
    //   179: ifne -> 197
    //   182: aload #7
    //   184: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   187: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   190: invokevirtual getFinalValue : ()I
    //   193: istore_1
    //   194: goto -> 254
    //   197: iload_2
    //   198: iconst_1
    //   199: if_icmpne -> 217
    //   202: aload #7
    //   204: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   207: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   210: invokevirtual getFinalValue : ()I
    //   213: istore_1
    //   214: goto -> 254
    //   217: iload_2
    //   218: iconst_2
    //   219: if_icmpne -> 237
    //   222: aload #7
    //   224: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   227: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   230: invokevirtual getFinalValue : ()I
    //   233: istore_1
    //   234: goto -> 254
    //   237: iload_2
    //   238: iconst_3
    //   239: if_icmpne -> 254
    //   242: aload #7
    //   244: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   247: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   250: invokevirtual getFinalValue : ()I
    //   253: istore_1
    //   254: iconst_1
    //   255: istore_2
    //   256: iload_1
    //   257: istore_3
    //   258: aload_0
    //   259: getfield mBarrierType : I
    //   262: istore #6
    //   264: iload #6
    //   266: ifne -> 291
    //   269: iload_3
    //   270: aload #7
    //   272: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   275: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   278: invokevirtual getFinalValue : ()I
    //   281: invokestatic min : (II)I
    //   284: istore_1
    //   285: iload_2
    //   286: istore #4
    //   288: goto -> 377
    //   291: iload #6
    //   293: iconst_1
    //   294: if_icmpne -> 319
    //   297: iload_3
    //   298: aload #7
    //   300: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   303: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   306: invokevirtual getFinalValue : ()I
    //   309: invokestatic max : (II)I
    //   312: istore_1
    //   313: iload_2
    //   314: istore #4
    //   316: goto -> 377
    //   319: iload #6
    //   321: iconst_2
    //   322: if_icmpne -> 347
    //   325: iload_3
    //   326: aload #7
    //   328: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   331: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   334: invokevirtual getFinalValue : ()I
    //   337: invokestatic min : (II)I
    //   340: istore_1
    //   341: iload_2
    //   342: istore #4
    //   344: goto -> 377
    //   347: iload_3
    //   348: istore_1
    //   349: iload_2
    //   350: istore #4
    //   352: iload #6
    //   354: iconst_3
    //   355: if_icmpne -> 377
    //   358: iload_3
    //   359: aload #7
    //   361: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   364: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   367: invokevirtual getFinalValue : ()I
    //   370: invokestatic max : (II)I
    //   373: istore_1
    //   374: iload_2
    //   375: istore #4
    //   377: iinc #5, 1
    //   380: goto -> 127
    //   383: iload_1
    //   384: aload_0
    //   385: getfield mMargin : I
    //   388: iadd
    //   389: istore_2
    //   390: aload_0
    //   391: getfield mBarrierType : I
    //   394: istore_1
    //   395: iload_1
    //   396: ifeq -> 416
    //   399: iload_1
    //   400: iconst_1
    //   401: if_icmpne -> 407
    //   404: goto -> 416
    //   407: aload_0
    //   408: iload_2
    //   409: iload_2
    //   410: invokevirtual setFinalVertical : (II)V
    //   413: goto -> 422
    //   416: aload_0
    //   417: iload_2
    //   418: iload_2
    //   419: invokevirtual setFinalHorizontal : (II)V
    //   422: aload_0
    //   423: iconst_1
    //   424: putfield resolved : Z
    //   427: iconst_1
    //   428: ireturn
    //   429: iconst_0
    //   430: ireturn
  }
  
  public boolean allowedInBarrier() {
    return true;
  }
  
  public boolean allowsGoneWidget() {
    return this.mAllowsGoneWidget;
  }
  
  public void copy(ConstraintWidget paramConstraintWidget, HashMap<ConstraintWidget, ConstraintWidget> paramHashMap) {
    super.copy(paramConstraintWidget, paramHashMap);
    paramConstraintWidget = paramConstraintWidget;
    this.mBarrierType = ((Barrier)paramConstraintWidget).mBarrierType;
    this.mAllowsGoneWidget = ((Barrier)paramConstraintWidget).mAllowsGoneWidget;
    this.mMargin = ((Barrier)paramConstraintWidget).mMargin;
  }
  
  public int getBarrierType() {
    return this.mBarrierType;
  }
  
  public int getMargin() {
    return this.mMargin;
  }
  
  public int getOrientation() {
    int i = this.mBarrierType;
    return (i != 0 && i != 1) ? ((i != 2 && i != 3) ? -1 : 1) : 0;
  }
  
  public boolean isResolvedHorizontally() {
    return this.resolved;
  }
  
  public boolean isResolvedVertically() {
    return this.resolved;
  }
  
  protected void markWidgets() {
    for (byte b = 0; b < this.mWidgetsCount; b++) {
      ConstraintWidget constraintWidget = this.mWidgets[b];
      int i = this.mBarrierType;
      if (i == 0 || i == 1) {
        constraintWidget.setInBarrier(0, true);
      } else if (i == 2 || i == 3) {
        constraintWidget.setInBarrier(1, true);
      } 
    } 
  }
  
  public void setAllowsGoneWidget(boolean paramBoolean) {
    this.mAllowsGoneWidget = paramBoolean;
  }
  
  public void setBarrierType(int paramInt) {
    this.mBarrierType = paramInt;
  }
  
  public void setMargin(int paramInt) {
    this.mMargin = paramInt;
  }
  
  public String toString() {
    StringBuilder stringBuilder1 = new StringBuilder();
    stringBuilder1.append("[Barrier] ");
    stringBuilder1.append(getDebugName());
    stringBuilder1.append(" {");
    String str = stringBuilder1.toString();
    for (byte b = 0; b < this.mWidgetsCount; b++) {
      ConstraintWidget constraintWidget = this.mWidgets[b];
      String str1 = str;
      if (b > 0) {
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(str);
        stringBuilder3.append(", ");
        str1 = stringBuilder3.toString();
      } 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(str1);
      stringBuilder.append(constraintWidget.getDebugName());
      str = stringBuilder.toString();
    } 
    StringBuilder stringBuilder2 = new StringBuilder();
    stringBuilder2.append(str);
    stringBuilder2.append("}");
    return stringBuilder2.toString();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\constraintlayout\solver\widgets\Barrier.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */