package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.ChainRun;
import androidx.constraintlayout.solver.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class ConstraintWidget {
  public static final int ANCHOR_BASELINE = 4;
  
  public static final int ANCHOR_BOTTOM = 3;
  
  public static final int ANCHOR_LEFT = 0;
  
  public static final int ANCHOR_RIGHT = 1;
  
  public static final int ANCHOR_TOP = 2;
  
  private static final boolean AUTOTAG_CENTER = false;
  
  public static final int BOTH = 2;
  
  public static final int CHAIN_PACKED = 2;
  
  public static final int CHAIN_SPREAD = 0;
  
  public static final int CHAIN_SPREAD_INSIDE = 1;
  
  public static float DEFAULT_BIAS = 0.5F;
  
  static final int DIMENSION_HORIZONTAL = 0;
  
  static final int DIMENSION_VERTICAL = 1;
  
  protected static final int DIRECT = 2;
  
  public static final int GONE = 8;
  
  public static final int HORIZONTAL = 0;
  
  public static final int INVISIBLE = 4;
  
  public static final int MATCH_CONSTRAINT_PERCENT = 2;
  
  public static final int MATCH_CONSTRAINT_RATIO = 3;
  
  public static final int MATCH_CONSTRAINT_RATIO_RESOLVED = 4;
  
  public static final int MATCH_CONSTRAINT_SPREAD = 0;
  
  public static final int MATCH_CONSTRAINT_WRAP = 1;
  
  protected static final int SOLVER = 1;
  
  public static final int UNKNOWN = -1;
  
  private static final boolean USE_WRAP_DIMENSION_FOR_SPREAD = false;
  
  public static final int VERTICAL = 1;
  
  public static final int VISIBLE = 0;
  
  private static final int WRAP = -2;
  
  private boolean OPTIMIZE_WRAP = false;
  
  private boolean OPTIMIZE_WRAP_ON_RESOLVED = true;
  
  private boolean hasBaseline = false;
  
  public ChainRun horizontalChainRun;
  
  public int horizontalGroup;
  
  public HorizontalWidgetRun horizontalRun = null;
  
  private boolean inPlaceholder;
  
  public boolean[] isTerminalWidget = new boolean[] { true, true };
  
  protected ArrayList<ConstraintAnchor> mAnchors;
  
  public ConstraintAnchor mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
  
  int mBaselineDistance;
  
  public ConstraintAnchor mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
  
  boolean mBottomHasCentered;
  
  public ConstraintAnchor mCenter;
  
  ConstraintAnchor mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
  
  ConstraintAnchor mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
  
  private float mCircleConstraintAngle = 0.0F;
  
  private Object mCompanionWidget;
  
  private int mContainerItemSkip;
  
  private String mDebugName;
  
  public float mDimensionRatio;
  
  protected int mDimensionRatioSide;
  
  int mDistToBottom;
  
  int mDistToLeft;
  
  int mDistToRight;
  
  int mDistToTop;
  
  boolean mGroupsToSolver;
  
  int mHeight;
  
  float mHorizontalBiasPercent;
  
  boolean mHorizontalChainFixedPosition;
  
  int mHorizontalChainStyle;
  
  ConstraintWidget mHorizontalNextWidget;
  
  public int mHorizontalResolution = -1;
  
  boolean mHorizontalWrapVisited;
  
  private boolean mInVirtuaLayout = false;
  
  public boolean mIsHeightWrapContent;
  
  private boolean[] mIsInBarrier;
  
  public boolean mIsWidthWrapContent;
  
  private int mLastHorizontalMeasureSpec = 0;
  
  private int mLastVerticalMeasureSpec = 0;
  
  public ConstraintAnchor mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
  
  boolean mLeftHasCentered;
  
  public ConstraintAnchor[] mListAnchors;
  
  public DimensionBehaviour[] mListDimensionBehaviors;
  
  protected ConstraintWidget[] mListNextMatchConstraintsWidget;
  
  public int mMatchConstraintDefaultHeight = 0;
  
  public int mMatchConstraintDefaultWidth = 0;
  
  public int mMatchConstraintMaxHeight = 0;
  
  public int mMatchConstraintMaxWidth = 0;
  
  public int mMatchConstraintMinHeight = 0;
  
  public int mMatchConstraintMinWidth = 0;
  
  public float mMatchConstraintPercentHeight = 1.0F;
  
  public float mMatchConstraintPercentWidth = 1.0F;
  
  private int[] mMaxDimension = new int[] { Integer.MAX_VALUE, Integer.MAX_VALUE };
  
  private boolean mMeasureRequested = true;
  
  protected int mMinHeight;
  
  protected int mMinWidth;
  
  protected ConstraintWidget[] mNextChainWidget;
  
  protected int mOffsetX;
  
  protected int mOffsetY;
  
  public ConstraintWidget mParent;
  
  int mRelX;
  
  int mRelY;
  
  float mResolvedDimensionRatio = 1.0F;
  
  int mResolvedDimensionRatioSide = -1;
  
  boolean mResolvedHasRatio = false;
  
  public int[] mResolvedMatchConstraintDefault = new int[2];
  
  public ConstraintAnchor mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
  
  boolean mRightHasCentered;
  
  public ConstraintAnchor mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
  
  boolean mTopHasCentered;
  
  private String mType;
  
  float mVerticalBiasPercent;
  
  boolean mVerticalChainFixedPosition;
  
  int mVerticalChainStyle;
  
  ConstraintWidget mVerticalNextWidget;
  
  public int mVerticalResolution = -1;
  
  boolean mVerticalWrapVisited;
  
  private int mVisibility;
  
  public float[] mWeight;
  
  int mWidth;
  
  protected int mX;
  
  protected int mY;
  
  public boolean measured = false;
  
  private boolean resolvedHorizontal = false;
  
  private boolean resolvedVertical = false;
  
  public WidgetRun[] run = new WidgetRun[2];
  
  public ChainRun verticalChainRun;
  
  public int verticalGroup;
  
  public VerticalWidgetRun verticalRun = null;
  
  public ConstraintWidget() {
    ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
    this.mCenter = constraintAnchor;
    this.mListAnchors = new ConstraintAnchor[] { this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor };
    this.mAnchors = new ArrayList<ConstraintAnchor>();
    this.mIsInBarrier = new boolean[2];
    this.mListDimensionBehaviors = new DimensionBehaviour[] { DimensionBehaviour.FIXED, DimensionBehaviour.FIXED };
    this.mParent = null;
    this.mWidth = 0;
    this.mHeight = 0;
    this.mDimensionRatio = 0.0F;
    this.mDimensionRatioSide = -1;
    this.mX = 0;
    this.mY = 0;
    this.mRelX = 0;
    this.mRelY = 0;
    this.mOffsetX = 0;
    this.mOffsetY = 0;
    this.mBaselineDistance = 0;
    float f = DEFAULT_BIAS;
    this.mHorizontalBiasPercent = f;
    this.mVerticalBiasPercent = f;
    this.mContainerItemSkip = 0;
    this.mVisibility = 0;
    this.mDebugName = null;
    this.mType = null;
    this.mGroupsToSolver = false;
    this.mHorizontalChainStyle = 0;
    this.mVerticalChainStyle = 0;
    this.mWeight = new float[] { -1.0F, -1.0F };
    this.mListNextMatchConstraintsWidget = new ConstraintWidget[] { null, null };
    this.mNextChainWidget = new ConstraintWidget[] { null, null };
    this.mHorizontalNextWidget = null;
    this.mVerticalNextWidget = null;
    this.horizontalGroup = -1;
    this.verticalGroup = -1;
    addAnchors();
  }
  
  public ConstraintWidget(int paramInt1, int paramInt2) {
    this(0, 0, paramInt1, paramInt2);
  }
  
  public ConstraintWidget(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
    this.mCenter = constraintAnchor;
    this.mListAnchors = new ConstraintAnchor[] { this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor };
    this.mAnchors = new ArrayList<ConstraintAnchor>();
    this.mIsInBarrier = new boolean[2];
    this.mListDimensionBehaviors = new DimensionBehaviour[] { DimensionBehaviour.FIXED, DimensionBehaviour.FIXED };
    this.mParent = null;
    this.mWidth = 0;
    this.mHeight = 0;
    this.mDimensionRatio = 0.0F;
    this.mDimensionRatioSide = -1;
    this.mX = 0;
    this.mY = 0;
    this.mRelX = 0;
    this.mRelY = 0;
    this.mOffsetX = 0;
    this.mOffsetY = 0;
    this.mBaselineDistance = 0;
    float f = DEFAULT_BIAS;
    this.mHorizontalBiasPercent = f;
    this.mVerticalBiasPercent = f;
    this.mContainerItemSkip = 0;
    this.mVisibility = 0;
    this.mDebugName = null;
    this.mType = null;
    this.mGroupsToSolver = false;
    this.mHorizontalChainStyle = 0;
    this.mVerticalChainStyle = 0;
    this.mWeight = new float[] { -1.0F, -1.0F };
    this.mListNextMatchConstraintsWidget = new ConstraintWidget[] { null, null };
    this.mNextChainWidget = new ConstraintWidget[] { null, null };
    this.mHorizontalNextWidget = null;
    this.mVerticalNextWidget = null;
    this.horizontalGroup = -1;
    this.verticalGroup = -1;
    this.mX = paramInt1;
    this.mY = paramInt2;
    this.mWidth = paramInt3;
    this.mHeight = paramInt4;
    addAnchors();
  }
  
  public ConstraintWidget(String paramString) {
    ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
    this.mCenter = constraintAnchor;
    this.mListAnchors = new ConstraintAnchor[] { this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor };
    this.mAnchors = new ArrayList<ConstraintAnchor>();
    this.mIsInBarrier = new boolean[2];
    this.mListDimensionBehaviors = new DimensionBehaviour[] { DimensionBehaviour.FIXED, DimensionBehaviour.FIXED };
    this.mParent = null;
    this.mWidth = 0;
    this.mHeight = 0;
    this.mDimensionRatio = 0.0F;
    this.mDimensionRatioSide = -1;
    this.mX = 0;
    this.mY = 0;
    this.mRelX = 0;
    this.mRelY = 0;
    this.mOffsetX = 0;
    this.mOffsetY = 0;
    this.mBaselineDistance = 0;
    float f = DEFAULT_BIAS;
    this.mHorizontalBiasPercent = f;
    this.mVerticalBiasPercent = f;
    this.mContainerItemSkip = 0;
    this.mVisibility = 0;
    this.mDebugName = null;
    this.mType = null;
    this.mGroupsToSolver = false;
    this.mHorizontalChainStyle = 0;
    this.mVerticalChainStyle = 0;
    this.mWeight = new float[] { -1.0F, -1.0F };
    this.mListNextMatchConstraintsWidget = new ConstraintWidget[] { null, null };
    this.mNextChainWidget = new ConstraintWidget[] { null, null };
    this.mHorizontalNextWidget = null;
    this.mVerticalNextWidget = null;
    this.horizontalGroup = -1;
    this.verticalGroup = -1;
    addAnchors();
    setDebugName(paramString);
  }
  
  public ConstraintWidget(String paramString, int paramInt1, int paramInt2) {
    this(paramInt1, paramInt2);
    setDebugName(paramString);
  }
  
  public ConstraintWidget(String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    this(paramInt1, paramInt2, paramInt3, paramInt4);
    setDebugName(paramString);
  }
  
  private void addAnchors() {
    this.mAnchors.add(this.mLeft);
    this.mAnchors.add(this.mTop);
    this.mAnchors.add(this.mRight);
    this.mAnchors.add(this.mBottom);
    this.mAnchors.add(this.mCenterX);
    this.mAnchors.add(this.mCenterY);
    this.mAnchors.add(this.mCenter);
    this.mAnchors.add(this.mBaseline);
  }
  
  private void applyConstraints(LinearSystem paramLinearSystem, boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, SolverVariable paramSolverVariable1, SolverVariable paramSolverVariable2, DimensionBehaviour paramDimensionBehaviour, boolean paramBoolean5, ConstraintAnchor paramConstraintAnchor1, ConstraintAnchor paramConstraintAnchor2, int paramInt1, int paramInt2, int paramInt3, int paramInt4, float paramFloat1, boolean paramBoolean6, boolean paramBoolean7, boolean paramBoolean8, boolean paramBoolean9, boolean paramBoolean10, int paramInt5, int paramInt6, int paramInt7, int paramInt8, float paramFloat2, boolean paramBoolean11) {
    // Byte code:
    //   0: aload_1
    //   1: aload #10
    //   3: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   6: astore #38
    //   8: aload_1
    //   9: aload #11
    //   11: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   14: astore #35
    //   16: aload_1
    //   17: aload #10
    //   19: invokevirtual getTarget : ()Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   22: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   25: astore #39
    //   27: aload_1
    //   28: aload #11
    //   30: invokevirtual getTarget : ()Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   33: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   36: astore #37
    //   38: invokestatic getMetrics : ()Landroidx/constraintlayout/solver/Metrics;
    //   41: ifnull -> 61
    //   44: invokestatic getMetrics : ()Landroidx/constraintlayout/solver/Metrics;
    //   47: astore #36
    //   49: aload #36
    //   51: aload #36
    //   53: getfield nonresolvedWidgets : J
    //   56: lconst_1
    //   57: ladd
    //   58: putfield nonresolvedWidgets : J
    //   61: aload #10
    //   63: invokevirtual isConnected : ()Z
    //   66: istore #32
    //   68: aload #11
    //   70: invokevirtual isConnected : ()Z
    //   73: istore #33
    //   75: aload_0
    //   76: getfield mCenter : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   79: invokevirtual isConnected : ()Z
    //   82: istore #34
    //   84: iload #33
    //   86: ifeq -> 98
    //   89: iload #32
    //   91: iconst_1
    //   92: iadd
    //   93: istore #28
    //   95: goto -> 102
    //   98: iload #32
    //   100: istore #28
    //   102: iload #28
    //   104: istore #31
    //   106: iload #34
    //   108: ifeq -> 117
    //   111: iload #28
    //   113: iconst_1
    //   114: iadd
    //   115: istore #31
    //   117: iload #17
    //   119: ifeq -> 128
    //   122: iconst_3
    //   123: istore #30
    //   125: goto -> 132
    //   128: iload #22
    //   130: istore #30
    //   132: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour : [I
    //   135: aload #8
    //   137: invokevirtual ordinal : ()I
    //   140: iaload
    //   141: istore #22
    //   143: iload #22
    //   145: iconst_1
    //   146: if_icmpeq -> 167
    //   149: iload #22
    //   151: iconst_2
    //   152: if_icmpeq -> 167
    //   155: iload #22
    //   157: iconst_3
    //   158: if_icmpeq -> 167
    //   161: iload #22
    //   163: iconst_4
    //   164: if_icmpeq -> 173
    //   167: iconst_0
    //   168: istore #22
    //   170: goto -> 182
    //   173: iload #30
    //   175: iconst_4
    //   176: if_icmpeq -> 167
    //   179: iconst_1
    //   180: istore #22
    //   182: aload_0
    //   183: getfield mVisibility : I
    //   186: bipush #8
    //   188: if_icmpne -> 200
    //   191: iconst_0
    //   192: istore #13
    //   194: iconst_0
    //   195: istore #22
    //   197: goto -> 200
    //   200: iload #27
    //   202: ifeq -> 263
    //   205: iload #32
    //   207: ifne -> 231
    //   210: iload #33
    //   212: ifne -> 231
    //   215: iload #34
    //   217: ifne -> 231
    //   220: aload_1
    //   221: aload #38
    //   223: iload #12
    //   225: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   228: goto -> 260
    //   231: iload #32
    //   233: ifeq -> 260
    //   236: iload #33
    //   238: ifne -> 260
    //   241: aload_1
    //   242: aload #38
    //   244: aload #39
    //   246: aload #10
    //   248: invokevirtual getMargin : ()I
    //   251: bipush #8
    //   253: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   256: pop
    //   257: goto -> 263
    //   260: goto -> 263
    //   263: iload #22
    //   265: ifne -> 355
    //   268: iload #9
    //   270: ifeq -> 323
    //   273: aload_1
    //   274: aload #35
    //   276: aload #38
    //   278: iconst_0
    //   279: iconst_3
    //   280: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   283: pop
    //   284: iload #14
    //   286: ifle -> 301
    //   289: aload_1
    //   290: aload #35
    //   292: aload #38
    //   294: iload #14
    //   296: bipush #8
    //   298: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   301: iload #15
    //   303: ldc 2147483647
    //   305: if_icmpge -> 336
    //   308: aload_1
    //   309: aload #35
    //   311: aload #38
    //   313: iload #15
    //   315: bipush #8
    //   317: invokevirtual addLowerThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   320: goto -> 336
    //   323: aload_1
    //   324: aload #35
    //   326: aload #38
    //   328: iload #13
    //   330: bipush #8
    //   332: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   335: pop
    //   336: iload #24
    //   338: istore #12
    //   340: iload #25
    //   342: istore #15
    //   344: iload #22
    //   346: istore #29
    //   348: iload #12
    //   350: istore #28
    //   352: goto -> 804
    //   355: iload #31
    //   357: iconst_2
    //   358: if_icmpeq -> 431
    //   361: iload #17
    //   363: ifne -> 431
    //   366: iload #30
    //   368: iconst_1
    //   369: if_icmpeq -> 377
    //   372: iload #30
    //   374: ifne -> 431
    //   377: iload #24
    //   379: iload #13
    //   381: invokestatic max : (II)I
    //   384: istore #13
    //   386: iload #13
    //   388: istore #12
    //   390: iload #25
    //   392: ifle -> 404
    //   395: iload #25
    //   397: iload #13
    //   399: invokestatic min : (II)I
    //   402: istore #12
    //   404: aload_1
    //   405: aload #35
    //   407: aload #38
    //   409: iload #12
    //   411: bipush #8
    //   413: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   416: pop
    //   417: iload #24
    //   419: istore #12
    //   421: iload #25
    //   423: istore #15
    //   425: iconst_0
    //   426: istore #29
    //   428: goto -> 348
    //   431: iload #24
    //   433: bipush #-2
    //   435: if_icmpne -> 445
    //   438: iload #13
    //   440: istore #12
    //   442: goto -> 449
    //   445: iload #24
    //   447: istore #12
    //   449: iload #25
    //   451: bipush #-2
    //   453: if_icmpne -> 463
    //   456: iload #13
    //   458: istore #15
    //   460: goto -> 467
    //   463: iload #25
    //   465: istore #15
    //   467: iload #13
    //   469: istore #24
    //   471: iload #13
    //   473: ifle -> 489
    //   476: iload #13
    //   478: istore #24
    //   480: iload #30
    //   482: iconst_1
    //   483: if_icmpeq -> 489
    //   486: iconst_0
    //   487: istore #24
    //   489: iload #24
    //   491: istore #13
    //   493: iload #12
    //   495: ifle -> 519
    //   498: aload_1
    //   499: aload #35
    //   501: aload #38
    //   503: iload #12
    //   505: bipush #8
    //   507: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   510: iload #24
    //   512: iload #12
    //   514: invokestatic max : (II)I
    //   517: istore #13
    //   519: iload #15
    //   521: ifle -> 575
    //   524: iload_3
    //   525: ifeq -> 540
    //   528: iload #30
    //   530: iconst_1
    //   531: if_icmpne -> 540
    //   534: iconst_0
    //   535: istore #24
    //   537: goto -> 543
    //   540: iconst_1
    //   541: istore #24
    //   543: iload #24
    //   545: ifeq -> 563
    //   548: aload_1
    //   549: aload #35
    //   551: aload #38
    //   553: iload #15
    //   555: bipush #8
    //   557: invokevirtual addLowerThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   560: goto -> 563
    //   563: iload #13
    //   565: iload #15
    //   567: invokestatic min : (II)I
    //   570: istore #13
    //   572: goto -> 575
    //   575: iload #30
    //   577: iconst_1
    //   578: if_icmpne -> 660
    //   581: iload_3
    //   582: ifeq -> 601
    //   585: aload_1
    //   586: aload #35
    //   588: aload #38
    //   590: iload #13
    //   592: bipush #8
    //   594: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   597: pop
    //   598: goto -> 657
    //   601: iload #19
    //   603: ifeq -> 633
    //   606: aload_1
    //   607: aload #35
    //   609: aload #38
    //   611: iload #13
    //   613: iconst_5
    //   614: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   617: pop
    //   618: aload_1
    //   619: aload #35
    //   621: aload #38
    //   623: iload #13
    //   625: bipush #8
    //   627: invokevirtual addLowerThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   630: goto -> 657
    //   633: aload_1
    //   634: aload #35
    //   636: aload #38
    //   638: iload #13
    //   640: iconst_5
    //   641: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   644: pop
    //   645: aload_1
    //   646: aload #35
    //   648: aload #38
    //   650: iload #13
    //   652: bipush #8
    //   654: invokevirtual addLowerThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   657: goto -> 344
    //   660: iload #30
    //   662: iconst_2
    //   663: if_icmpne -> 793
    //   666: aload #10
    //   668: invokevirtual getType : ()Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   671: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   674: if_acmpeq -> 726
    //   677: aload #10
    //   679: invokevirtual getType : ()Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   682: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   685: if_acmpne -> 691
    //   688: goto -> 726
    //   691: aload_1
    //   692: aload_0
    //   693: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   696: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   699: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   702: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   705: astore #8
    //   707: aload_1
    //   708: aload_0
    //   709: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   712: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   715: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   718: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   721: astore #36
    //   723: goto -> 758
    //   726: aload_1
    //   727: aload_0
    //   728: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   731: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   734: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   737: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   740: astore #8
    //   742: aload_1
    //   743: aload_0
    //   744: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   747: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   750: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   753: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   756: astore #36
    //   758: aload_1
    //   759: invokevirtual createRow : ()Landroidx/constraintlayout/solver/ArrayRow;
    //   762: astore #40
    //   764: aload_1
    //   765: aload #40
    //   767: aload #35
    //   769: aload #38
    //   771: aload #36
    //   773: aload #8
    //   775: fload #26
    //   777: invokevirtual createRowDimensionRatio : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;F)Landroidx/constraintlayout/solver/ArrayRow;
    //   780: invokevirtual addConstraint : (Landroidx/constraintlayout/solver/ArrayRow;)V
    //   783: iconst_0
    //   784: istore #29
    //   786: iload #12
    //   788: istore #28
    //   790: goto -> 804
    //   793: iconst_1
    //   794: istore #5
    //   796: iload #22
    //   798: istore #29
    //   800: iload #12
    //   802: istore #28
    //   804: iload #27
    //   806: ifeq -> 2221
    //   809: iload #19
    //   811: ifeq -> 817
    //   814: goto -> 2221
    //   817: iload #32
    //   819: ifne -> 835
    //   822: iload #33
    //   824: ifne -> 835
    //   827: iload #34
    //   829: ifne -> 835
    //   832: goto -> 845
    //   835: iload #32
    //   837: ifeq -> 851
    //   840: iload #33
    //   842: ifne -> 851
    //   845: iconst_0
    //   846: istore #4
    //   848: goto -> 2119
    //   851: iload #32
    //   853: ifne -> 952
    //   856: iload #33
    //   858: ifeq -> 952
    //   861: aload_1
    //   862: aload #35
    //   864: aload #37
    //   866: aload #11
    //   868: invokevirtual getMargin : ()I
    //   871: ineg
    //   872: bipush #8
    //   874: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   877: pop
    //   878: iload_3
    //   879: ifeq -> 845
    //   882: aload_0
    //   883: getfield OPTIMIZE_WRAP : Z
    //   886: ifeq -> 939
    //   889: aload #38
    //   891: getfield isFinalValue : Z
    //   894: ifeq -> 939
    //   897: aload_0
    //   898: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   901: astore #8
    //   903: aload #8
    //   905: ifnull -> 939
    //   908: aload #8
    //   910: checkcast androidx/constraintlayout/solver/widgets/ConstraintWidgetContainer
    //   913: astore #6
    //   915: iload_2
    //   916: ifeq -> 929
    //   919: aload #6
    //   921: aload #10
    //   923: invokevirtual addHorizontalWrapMinVariable : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;)V
    //   926: goto -> 2116
    //   929: aload #6
    //   931: aload #10
    //   933: invokevirtual addVerticalWrapMinVariable : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;)V
    //   936: goto -> 2116
    //   939: aload_1
    //   940: aload #38
    //   942: aload #6
    //   944: iconst_0
    //   945: iconst_5
    //   946: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   949: goto -> 2116
    //   952: iload #32
    //   954: ifeq -> 2116
    //   957: iload #33
    //   959: ifeq -> 2116
    //   962: aload #10
    //   964: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   967: getfield mOwner : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   970: astore #8
    //   972: aload #11
    //   974: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   977: getfield mOwner : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   980: astore #36
    //   982: aload_0
    //   983: invokevirtual getParent : ()Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   986: astore #40
    //   988: bipush #6
    //   990: istore #31
    //   992: iload #29
    //   994: ifeq -> 1419
    //   997: iload #30
    //   999: ifne -> 1142
    //   1002: iload #15
    //   1004: ifne -> 1083
    //   1007: iload #28
    //   1009: ifne -> 1083
    //   1012: aload #39
    //   1014: getfield isFinalValue : Z
    //   1017: ifeq -> 1062
    //   1020: aload #37
    //   1022: getfield isFinalValue : Z
    //   1025: ifeq -> 1062
    //   1028: aload_1
    //   1029: aload #38
    //   1031: aload #39
    //   1033: aload #10
    //   1035: invokevirtual getMargin : ()I
    //   1038: bipush #8
    //   1040: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   1043: pop
    //   1044: aload_1
    //   1045: aload #35
    //   1047: aload #37
    //   1049: aload #11
    //   1051: invokevirtual getMargin : ()I
    //   1054: ineg
    //   1055: bipush #8
    //   1057: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   1060: pop
    //   1061: return
    //   1062: iconst_0
    //   1063: istore #24
    //   1065: iload #24
    //   1067: istore #22
    //   1069: iconst_1
    //   1070: istore #12
    //   1072: bipush #8
    //   1074: istore #15
    //   1076: bipush #8
    //   1078: istore #13
    //   1080: goto -> 1098
    //   1083: iconst_0
    //   1084: istore #12
    //   1086: iconst_1
    //   1087: istore #24
    //   1089: iconst_1
    //   1090: istore #22
    //   1092: iconst_5
    //   1093: istore #15
    //   1095: iconst_5
    //   1096: istore #13
    //   1098: aload #8
    //   1100: instanceof androidx/constraintlayout/solver/widgets/Barrier
    //   1103: ifne -> 1120
    //   1106: aload #36
    //   1108: instanceof androidx/constraintlayout/solver/widgets/Barrier
    //   1111: ifeq -> 1117
    //   1114: goto -> 1120
    //   1117: goto -> 1123
    //   1120: iconst_4
    //   1121: istore #13
    //   1123: iload #15
    //   1125: istore #25
    //   1127: bipush #6
    //   1129: istore #15
    //   1131: iload #12
    //   1133: istore #23
    //   1135: iload #25
    //   1137: istore #12
    //   1139: goto -> 1529
    //   1142: iload #30
    //   1144: iconst_1
    //   1145: if_icmpne -> 1179
    //   1148: bipush #6
    //   1150: istore #12
    //   1152: iconst_0
    //   1153: istore #23
    //   1155: iconst_4
    //   1156: istore #13
    //   1158: iconst_1
    //   1159: istore #24
    //   1161: iconst_1
    //   1162: istore #22
    //   1164: bipush #8
    //   1166: istore #25
    //   1168: iload #12
    //   1170: istore #15
    //   1172: iload #25
    //   1174: istore #12
    //   1176: goto -> 1529
    //   1179: iload #30
    //   1181: iconst_3
    //   1182: if_icmpne -> 1410
    //   1185: aload_0
    //   1186: getfield mResolvedDimensionRatioSide : I
    //   1189: iconst_m1
    //   1190: if_icmpne -> 1227
    //   1193: iload #20
    //   1195: ifeq -> 1214
    //   1198: iload_3
    //   1199: ifeq -> 1208
    //   1202: iconst_5
    //   1203: istore #12
    //   1205: goto -> 1218
    //   1208: iconst_4
    //   1209: istore #12
    //   1211: goto -> 1218
    //   1214: bipush #8
    //   1216: istore #12
    //   1218: iconst_1
    //   1219: istore #23
    //   1221: iconst_5
    //   1222: istore #13
    //   1224: goto -> 1158
    //   1227: iload #17
    //   1229: ifeq -> 1305
    //   1232: iload #23
    //   1234: iconst_2
    //   1235: if_icmpeq -> 1253
    //   1238: iload #23
    //   1240: iconst_1
    //   1241: if_icmpne -> 1247
    //   1244: goto -> 1253
    //   1247: iconst_0
    //   1248: istore #12
    //   1250: goto -> 1256
    //   1253: iconst_1
    //   1254: istore #12
    //   1256: iload #12
    //   1258: ifne -> 1271
    //   1261: bipush #8
    //   1263: istore #13
    //   1265: iconst_5
    //   1266: istore #12
    //   1268: goto -> 1277
    //   1271: iconst_5
    //   1272: istore #13
    //   1274: iconst_4
    //   1275: istore #12
    //   1277: iload #13
    //   1279: istore #25
    //   1281: bipush #6
    //   1283: istore #15
    //   1285: iconst_1
    //   1286: istore #24
    //   1288: iconst_1
    //   1289: istore #22
    //   1291: iconst_1
    //   1292: istore #23
    //   1294: iload #12
    //   1296: istore #13
    //   1298: iload #25
    //   1300: istore #12
    //   1302: goto -> 1529
    //   1305: iload #15
    //   1307: ifle -> 1325
    //   1310: iconst_1
    //   1311: istore #24
    //   1313: iconst_1
    //   1314: istore #22
    //   1316: iconst_1
    //   1317: istore #23
    //   1319: iconst_5
    //   1320: istore #13
    //   1322: goto -> 1522
    //   1325: iload #15
    //   1327: ifne -> 1398
    //   1330: iload #28
    //   1332: ifne -> 1398
    //   1335: iload #20
    //   1337: ifne -> 1356
    //   1340: iconst_1
    //   1341: istore #24
    //   1343: iconst_1
    //   1344: istore #22
    //   1346: iconst_1
    //   1347: istore #23
    //   1349: bipush #8
    //   1351: istore #13
    //   1353: goto -> 1522
    //   1356: aload #8
    //   1358: aload #40
    //   1360: if_acmpeq -> 1376
    //   1363: aload #36
    //   1365: aload #40
    //   1367: if_acmpeq -> 1376
    //   1370: iconst_4
    //   1371: istore #12
    //   1373: goto -> 1379
    //   1376: iconst_5
    //   1377: istore #12
    //   1379: bipush #6
    //   1381: istore #15
    //   1383: iconst_1
    //   1384: istore #24
    //   1386: iconst_1
    //   1387: istore #22
    //   1389: iconst_1
    //   1390: istore #23
    //   1392: iconst_4
    //   1393: istore #13
    //   1395: goto -> 1529
    //   1398: iconst_1
    //   1399: istore #24
    //   1401: iconst_1
    //   1402: istore #22
    //   1404: iconst_1
    //   1405: istore #23
    //   1407: goto -> 1519
    //   1410: iconst_0
    //   1411: istore #24
    //   1413: iconst_0
    //   1414: istore #22
    //   1416: goto -> 1516
    //   1419: aload #39
    //   1421: getfield isFinalValue : Z
    //   1424: ifeq -> 1510
    //   1427: aload #37
    //   1429: getfield isFinalValue : Z
    //   1432: ifeq -> 1510
    //   1435: aload_1
    //   1436: aload #38
    //   1438: aload #39
    //   1440: aload #10
    //   1442: invokevirtual getMargin : ()I
    //   1445: fload #16
    //   1447: aload #37
    //   1449: aload #35
    //   1451: aload #11
    //   1453: invokevirtual getMargin : ()I
    //   1456: bipush #8
    //   1458: invokevirtual addCentering : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;IFLandroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   1461: iload_3
    //   1462: ifeq -> 1509
    //   1465: iload #5
    //   1467: ifeq -> 1509
    //   1470: aload #11
    //   1472: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1475: ifnull -> 1488
    //   1478: aload #11
    //   1480: invokevirtual getMargin : ()I
    //   1483: istore #12
    //   1485: goto -> 1491
    //   1488: iconst_0
    //   1489: istore #12
    //   1491: aload #37
    //   1493: aload #7
    //   1495: if_acmpeq -> 1509
    //   1498: aload_1
    //   1499: aload #7
    //   1501: aload #35
    //   1503: iload #12
    //   1505: iconst_5
    //   1506: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   1509: return
    //   1510: iconst_1
    //   1511: istore #24
    //   1513: iconst_1
    //   1514: istore #22
    //   1516: iconst_0
    //   1517: istore #23
    //   1519: iconst_4
    //   1520: istore #13
    //   1522: bipush #6
    //   1524: istore #15
    //   1526: iconst_5
    //   1527: istore #12
    //   1529: iload #22
    //   1531: ifeq -> 1557
    //   1534: aload #39
    //   1536: aload #37
    //   1538: if_acmpne -> 1557
    //   1541: aload #8
    //   1543: aload #40
    //   1545: if_acmpeq -> 1557
    //   1548: iconst_0
    //   1549: istore #22
    //   1551: iconst_0
    //   1552: istore #25
    //   1554: goto -> 1560
    //   1557: iconst_1
    //   1558: istore #25
    //   1560: iload #24
    //   1562: ifeq -> 1651
    //   1565: iload #29
    //   1567: ifne -> 1610
    //   1570: iload #18
    //   1572: ifne -> 1610
    //   1575: iload #20
    //   1577: ifne -> 1610
    //   1580: aload #39
    //   1582: aload #6
    //   1584: if_acmpne -> 1610
    //   1587: aload #37
    //   1589: aload #7
    //   1591: if_acmpne -> 1610
    //   1594: iconst_0
    //   1595: istore_3
    //   1596: bipush #8
    //   1598: istore #24
    //   1600: iconst_0
    //   1601: istore #15
    //   1603: bipush #8
    //   1605: istore #12
    //   1607: goto -> 1618
    //   1610: iload #15
    //   1612: istore #24
    //   1614: iload #25
    //   1616: istore #15
    //   1618: aload_1
    //   1619: aload #38
    //   1621: aload #39
    //   1623: aload #10
    //   1625: invokevirtual getMargin : ()I
    //   1628: fload #16
    //   1630: aload #37
    //   1632: aload #35
    //   1634: aload #11
    //   1636: invokevirtual getMargin : ()I
    //   1639: iload #24
    //   1641: invokevirtual addCentering : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;IFLandroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   1644: iload #15
    //   1646: istore #25
    //   1648: goto -> 1651
    //   1651: aload_0
    //   1652: getfield mVisibility : I
    //   1655: bipush #8
    //   1657: if_icmpne -> 1669
    //   1660: aload #11
    //   1662: invokevirtual hasDependents : ()Z
    //   1665: ifne -> 1669
    //   1668: return
    //   1669: iload #22
    //   1671: ifeq -> 1747
    //   1674: iload_3
    //   1675: ifeq -> 1713
    //   1678: aload #39
    //   1680: aload #37
    //   1682: if_acmpeq -> 1713
    //   1685: iload #29
    //   1687: ifne -> 1713
    //   1690: aload #8
    //   1692: instanceof androidx/constraintlayout/solver/widgets/Barrier
    //   1695: ifne -> 1706
    //   1698: aload #36
    //   1700: instanceof androidx/constraintlayout/solver/widgets/Barrier
    //   1703: ifeq -> 1713
    //   1706: bipush #6
    //   1708: istore #12
    //   1710: goto -> 1713
    //   1713: aload_1
    //   1714: aload #38
    //   1716: aload #39
    //   1718: aload #10
    //   1720: invokevirtual getMargin : ()I
    //   1723: iload #12
    //   1725: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   1728: aload_1
    //   1729: aload #35
    //   1731: aload #37
    //   1733: aload #11
    //   1735: invokevirtual getMargin : ()I
    //   1738: ineg
    //   1739: iload #12
    //   1741: invokevirtual addLowerThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   1744: goto -> 1747
    //   1747: iload_3
    //   1748: ifeq -> 1786
    //   1751: iload #21
    //   1753: ifeq -> 1786
    //   1756: aload #8
    //   1758: instanceof androidx/constraintlayout/solver/widgets/Barrier
    //   1761: ifne -> 1786
    //   1764: aload #36
    //   1766: instanceof androidx/constraintlayout/solver/widgets/Barrier
    //   1769: ifne -> 1786
    //   1772: bipush #6
    //   1774: istore #12
    //   1776: bipush #6
    //   1778: istore #15
    //   1780: iconst_1
    //   1781: istore #25
    //   1783: goto -> 1794
    //   1786: iload #12
    //   1788: istore #15
    //   1790: iload #13
    //   1792: istore #12
    //   1794: iload #25
    //   1796: ifeq -> 1997
    //   1799: iload #23
    //   1801: ifeq -> 1904
    //   1804: iload #20
    //   1806: ifeq -> 1814
    //   1809: iload #4
    //   1811: ifeq -> 1904
    //   1814: iload #31
    //   1816: istore #13
    //   1818: aload #8
    //   1820: aload #40
    //   1822: if_acmpeq -> 1843
    //   1825: aload #36
    //   1827: aload #40
    //   1829: if_acmpne -> 1839
    //   1832: iload #31
    //   1834: istore #13
    //   1836: goto -> 1843
    //   1839: iload #12
    //   1841: istore #13
    //   1843: aload #8
    //   1845: instanceof androidx/constraintlayout/solver/widgets/Guideline
    //   1848: ifne -> 1859
    //   1851: aload #36
    //   1853: instanceof androidx/constraintlayout/solver/widgets/Guideline
    //   1856: ifeq -> 1862
    //   1859: iconst_5
    //   1860: istore #13
    //   1862: aload #8
    //   1864: instanceof androidx/constraintlayout/solver/widgets/Barrier
    //   1867: ifne -> 1878
    //   1870: aload #36
    //   1872: instanceof androidx/constraintlayout/solver/widgets/Barrier
    //   1875: ifeq -> 1881
    //   1878: iconst_5
    //   1879: istore #13
    //   1881: iload #20
    //   1883: ifeq -> 1892
    //   1886: iconst_5
    //   1887: istore #13
    //   1889: goto -> 1892
    //   1892: iload #13
    //   1894: iload #12
    //   1896: invokestatic max : (II)I
    //   1899: istore #13
    //   1901: goto -> 1908
    //   1904: iload #12
    //   1906: istore #13
    //   1908: iload #13
    //   1910: istore #12
    //   1912: iload_3
    //   1913: ifeq -> 1964
    //   1916: iload #15
    //   1918: iload #13
    //   1920: invokestatic min : (II)I
    //   1923: istore #13
    //   1925: iload #13
    //   1927: istore #12
    //   1929: iload #17
    //   1931: ifeq -> 1964
    //   1934: iload #13
    //   1936: istore #12
    //   1938: iload #20
    //   1940: ifne -> 1964
    //   1943: aload #8
    //   1945: aload #40
    //   1947: if_acmpeq -> 1961
    //   1950: iload #13
    //   1952: istore #12
    //   1954: aload #36
    //   1956: aload #40
    //   1958: if_acmpne -> 1964
    //   1961: iconst_4
    //   1962: istore #12
    //   1964: aload_1
    //   1965: aload #38
    //   1967: aload #39
    //   1969: aload #10
    //   1971: invokevirtual getMargin : ()I
    //   1974: iload #12
    //   1976: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   1979: pop
    //   1980: aload_1
    //   1981: aload #35
    //   1983: aload #37
    //   1985: aload #11
    //   1987: invokevirtual getMargin : ()I
    //   1990: ineg
    //   1991: iload #12
    //   1993: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   1996: pop
    //   1997: iload_3
    //   1998: ifeq -> 2039
    //   2001: aload #6
    //   2003: aload #39
    //   2005: if_acmpne -> 2018
    //   2008: aload #10
    //   2010: invokevirtual getMargin : ()I
    //   2013: istore #12
    //   2015: goto -> 2021
    //   2018: iconst_0
    //   2019: istore #12
    //   2021: aload #39
    //   2023: aload #6
    //   2025: if_acmpeq -> 2039
    //   2028: aload_1
    //   2029: aload #38
    //   2031: aload #6
    //   2033: iload #12
    //   2035: iconst_5
    //   2036: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   2039: iload_3
    //   2040: ifeq -> 2106
    //   2043: iload #29
    //   2045: ifeq -> 2106
    //   2048: aload #35
    //   2050: astore #6
    //   2052: iload #14
    //   2054: ifne -> 2106
    //   2057: iload #28
    //   2059: ifne -> 2106
    //   2062: iload #29
    //   2064: ifeq -> 2090
    //   2067: iload #30
    //   2069: iconst_3
    //   2070: if_icmpne -> 2090
    //   2073: iconst_0
    //   2074: istore #12
    //   2076: aload_1
    //   2077: aload #6
    //   2079: aload #38
    //   2081: iconst_0
    //   2082: bipush #8
    //   2084: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   2087: goto -> 2126
    //   2090: iconst_0
    //   2091: istore #12
    //   2093: aload_1
    //   2094: aload #6
    //   2096: aload #38
    //   2098: iconst_0
    //   2099: iconst_5
    //   2100: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   2103: goto -> 2126
    //   2106: aload #35
    //   2108: astore #6
    //   2110: iconst_0
    //   2111: istore #12
    //   2113: goto -> 2126
    //   2116: iconst_0
    //   2117: istore #4
    //   2119: iconst_0
    //   2120: istore #12
    //   2122: aload #35
    //   2124: astore #6
    //   2126: iload_3
    //   2127: ifeq -> 2220
    //   2130: iload #5
    //   2132: ifeq -> 2220
    //   2135: aload #11
    //   2137: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2140: ifnull -> 2150
    //   2143: aload #11
    //   2145: invokevirtual getMargin : ()I
    //   2148: istore #12
    //   2150: aload #37
    //   2152: aload #7
    //   2154: if_acmpeq -> 2220
    //   2157: aload_0
    //   2158: getfield OPTIMIZE_WRAP : Z
    //   2161: ifeq -> 2209
    //   2164: aload #35
    //   2166: getfield isFinalValue : Z
    //   2169: ifeq -> 2209
    //   2172: aload_0
    //   2173: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   2176: astore #6
    //   2178: aload #6
    //   2180: ifnull -> 2209
    //   2183: aload #6
    //   2185: checkcast androidx/constraintlayout/solver/widgets/ConstraintWidgetContainer
    //   2188: astore_1
    //   2189: iload_2
    //   2190: ifeq -> 2202
    //   2193: aload_1
    //   2194: aload #11
    //   2196: invokevirtual addHorizontalWrapMaxVariable : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;)V
    //   2199: goto -> 2208
    //   2202: aload_1
    //   2203: aload #11
    //   2205: invokevirtual addVerticalWrapMaxVariable : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;)V
    //   2208: return
    //   2209: aload_1
    //   2210: aload #7
    //   2212: aload #35
    //   2214: iload #12
    //   2216: iconst_5
    //   2217: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   2220: return
    //   2221: iload #31
    //   2223: iconst_2
    //   2224: if_icmpge -> 2363
    //   2227: iload_3
    //   2228: ifeq -> 2363
    //   2231: iload #5
    //   2233: ifeq -> 2363
    //   2236: aload_1
    //   2237: aload #38
    //   2239: aload #6
    //   2241: iconst_0
    //   2242: bipush #8
    //   2244: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   2247: iload_2
    //   2248: ifne -> 2270
    //   2251: aload_0
    //   2252: getfield mBaseline : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2255: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2258: ifnonnull -> 2264
    //   2261: goto -> 2270
    //   2264: iconst_0
    //   2265: istore #12
    //   2267: goto -> 2273
    //   2270: iconst_1
    //   2271: istore #12
    //   2273: iload_2
    //   2274: ifne -> 2347
    //   2277: aload_0
    //   2278: getfield mBaseline : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2281: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2284: ifnull -> 2347
    //   2287: aload_0
    //   2288: getfield mBaseline : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2291: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2294: getfield mOwner : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   2297: astore #6
    //   2299: aload #6
    //   2301: getfield mDimensionRatio : F
    //   2304: fconst_0
    //   2305: fcmpl
    //   2306: ifeq -> 2341
    //   2309: aload #6
    //   2311: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   2314: iconst_0
    //   2315: aaload
    //   2316: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   2319: if_acmpne -> 2341
    //   2322: aload #6
    //   2324: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   2327: iconst_1
    //   2328: aaload
    //   2329: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   2332: if_acmpne -> 2341
    //   2335: iconst_1
    //   2336: istore #12
    //   2338: goto -> 2347
    //   2341: iconst_0
    //   2342: istore #12
    //   2344: goto -> 2347
    //   2347: iload #12
    //   2349: ifeq -> 2363
    //   2352: aload_1
    //   2353: aload #7
    //   2355: aload #35
    //   2357: iconst_0
    //   2358: bipush #8
    //   2360: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   2363: return
  }
  
  private boolean isChainHead(int paramInt) {
    paramInt *= 2;
    ConstraintAnchor constraintAnchor = (this.mListAnchors[paramInt]).mTarget;
    null = true;
    if (constraintAnchor != null) {
      constraintAnchor = (this.mListAnchors[paramInt]).mTarget.mTarget;
      ConstraintAnchor[] arrayOfConstraintAnchor = this.mListAnchors;
      if (constraintAnchor != arrayOfConstraintAnchor[paramInt])
        if ((arrayOfConstraintAnchor[++paramInt]).mTarget != null && (this.mListAnchors[paramInt]).mTarget.mTarget == this.mListAnchors[paramInt])
          return null;  
    } 
    return false;
  }
  
  public void addChildrenToSolverByDependency(ConstraintWidgetContainer paramConstraintWidgetContainer, LinearSystem paramLinearSystem, HashSet<ConstraintWidget> paramHashSet, int paramInt, boolean paramBoolean) {
    if (paramBoolean) {
      if (!paramHashSet.contains(this))
        return; 
      Optimizer.checkMatchParent(paramConstraintWidgetContainer, paramLinearSystem, this);
      paramHashSet.remove(this);
      addToSolver(paramLinearSystem, paramConstraintWidgetContainer.optimizeFor(64));
    } 
    if (paramInt == 0) {
      HashSet<ConstraintAnchor> hashSet = this.mLeft.getDependents();
      if (hashSet != null) {
        Iterator<ConstraintAnchor> iterator = hashSet.iterator();
        while (iterator.hasNext())
          ((ConstraintAnchor)iterator.next()).mOwner.addChildrenToSolverByDependency(paramConstraintWidgetContainer, paramLinearSystem, paramHashSet, paramInt, true); 
      } 
      hashSet = this.mRight.getDependents();
      if (hashSet != null) {
        Iterator<ConstraintAnchor> iterator = hashSet.iterator();
        while (iterator.hasNext())
          ((ConstraintAnchor)iterator.next()).mOwner.addChildrenToSolverByDependency(paramConstraintWidgetContainer, paramLinearSystem, paramHashSet, paramInt, true); 
      } 
    } else {
      HashSet<ConstraintAnchor> hashSet = this.mTop.getDependents();
      if (hashSet != null) {
        Iterator<ConstraintAnchor> iterator = hashSet.iterator();
        while (iterator.hasNext())
          ((ConstraintAnchor)iterator.next()).mOwner.addChildrenToSolverByDependency(paramConstraintWidgetContainer, paramLinearSystem, paramHashSet, paramInt, true); 
      } 
      hashSet = this.mBottom.getDependents();
      if (hashSet != null) {
        Iterator<ConstraintAnchor> iterator = hashSet.iterator();
        while (iterator.hasNext())
          ((ConstraintAnchor)iterator.next()).mOwner.addChildrenToSolverByDependency(paramConstraintWidgetContainer, paramLinearSystem, paramHashSet, paramInt, true); 
      } 
      hashSet = this.mBaseline.getDependents();
      if (hashSet != null) {
        Iterator<ConstraintAnchor> iterator = hashSet.iterator();
        while (true) {
          if (iterator.hasNext()) {
            ConstraintWidget constraintWidget = ((ConstraintAnchor)iterator.next()).mOwner;
            try {
              constraintWidget.addChildrenToSolverByDependency(paramConstraintWidgetContainer, paramLinearSystem, paramHashSet, paramInt, true);
            } finally {}
            continue;
          } 
          return;
        } 
      } 
    } 
  }
  
  boolean addFirst() {
    return (this instanceof VirtualLayout || this instanceof Guideline);
  }
  
  public void addToSolver(LinearSystem paramLinearSystem, boolean paramBoolean) {
    // Byte code:
    //   0: aload_1
    //   1: aload_0
    //   2: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   5: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   8: astore #27
    //   10: aload_1
    //   11: aload_0
    //   12: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   15: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   18: astore #26
    //   20: aload_1
    //   21: aload_0
    //   22: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   25: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   28: astore #28
    //   30: aload_1
    //   31: aload_0
    //   32: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   35: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   38: astore #29
    //   40: aload_1
    //   41: aload_0
    //   42: getfield mBaseline : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   45: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   48: astore #30
    //   50: aload_0
    //   51: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   54: astore #24
    //   56: aload #24
    //   58: ifnull -> 132
    //   61: aload #24
    //   63: ifnull -> 85
    //   66: aload #24
    //   68: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   71: iconst_0
    //   72: aaload
    //   73: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.WRAP_CONTENT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   76: if_acmpne -> 85
    //   79: iconst_1
    //   80: istore #11
    //   82: goto -> 88
    //   85: iconst_0
    //   86: istore #11
    //   88: aload_0
    //   89: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   92: astore #24
    //   94: aload #24
    //   96: ifnull -> 118
    //   99: aload #24
    //   101: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   104: iconst_1
    //   105: aaload
    //   106: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.WRAP_CONTENT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   109: if_acmpne -> 118
    //   112: iconst_1
    //   113: istore #12
    //   115: goto -> 121
    //   118: iconst_0
    //   119: istore #12
    //   121: iload #11
    //   123: istore #13
    //   125: iload #12
    //   127: istore #14
    //   129: goto -> 138
    //   132: iconst_0
    //   133: istore #13
    //   135: iconst_0
    //   136: istore #14
    //   138: aload_0
    //   139: getfield mVisibility : I
    //   142: bipush #8
    //   144: if_icmpne -> 175
    //   147: aload_0
    //   148: invokevirtual hasDependencies : ()Z
    //   151: ifne -> 175
    //   154: aload_0
    //   155: getfield mIsInBarrier : [Z
    //   158: astore #24
    //   160: aload #24
    //   162: iconst_0
    //   163: baload
    //   164: ifne -> 175
    //   167: aload #24
    //   169: iconst_1
    //   170: baload
    //   171: ifne -> 175
    //   174: return
    //   175: aload_0
    //   176: getfield resolvedHorizontal : Z
    //   179: istore #11
    //   181: iload #11
    //   183: ifne -> 193
    //   186: aload_0
    //   187: getfield resolvedVertical : Z
    //   190: ifeq -> 441
    //   193: iload #11
    //   195: ifeq -> 291
    //   198: aload_1
    //   199: aload #27
    //   201: aload_0
    //   202: getfield mX : I
    //   205: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   208: aload_1
    //   209: aload #26
    //   211: aload_0
    //   212: getfield mX : I
    //   215: aload_0
    //   216: getfield mWidth : I
    //   219: iadd
    //   220: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   223: iload #13
    //   225: ifeq -> 291
    //   228: aload_0
    //   229: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   232: astore #24
    //   234: aload #24
    //   236: ifnull -> 291
    //   239: aload_0
    //   240: getfield OPTIMIZE_WRAP_ON_RESOLVED : Z
    //   243: ifeq -> 274
    //   246: aload #24
    //   248: checkcast androidx/constraintlayout/solver/widgets/ConstraintWidgetContainer
    //   251: astore #24
    //   253: aload #24
    //   255: aload_0
    //   256: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   259: invokevirtual addVerticalWrapMinVariable : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;)V
    //   262: aload #24
    //   264: aload_0
    //   265: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   268: invokevirtual addHorizontalWrapMaxVariable : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;)V
    //   271: goto -> 291
    //   274: aload_1
    //   275: aload_1
    //   276: aload #24
    //   278: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   281: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   284: aload #26
    //   286: iconst_0
    //   287: iconst_5
    //   288: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   291: aload_0
    //   292: getfield resolvedVertical : Z
    //   295: ifeq -> 416
    //   298: aload_1
    //   299: aload #28
    //   301: aload_0
    //   302: getfield mY : I
    //   305: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   308: aload_1
    //   309: aload #29
    //   311: aload_0
    //   312: getfield mY : I
    //   315: aload_0
    //   316: getfield mHeight : I
    //   319: iadd
    //   320: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   323: aload_0
    //   324: getfield mBaseline : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   327: invokevirtual hasDependents : ()Z
    //   330: ifeq -> 348
    //   333: aload_1
    //   334: aload #30
    //   336: aload_0
    //   337: getfield mY : I
    //   340: aload_0
    //   341: getfield mBaselineDistance : I
    //   344: iadd
    //   345: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   348: iload #14
    //   350: ifeq -> 416
    //   353: aload_0
    //   354: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   357: astore #24
    //   359: aload #24
    //   361: ifnull -> 416
    //   364: aload_0
    //   365: getfield OPTIMIZE_WRAP_ON_RESOLVED : Z
    //   368: ifeq -> 399
    //   371: aload #24
    //   373: checkcast androidx/constraintlayout/solver/widgets/ConstraintWidgetContainer
    //   376: astore #24
    //   378: aload #24
    //   380: aload_0
    //   381: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   384: invokevirtual addVerticalWrapMinVariable : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;)V
    //   387: aload #24
    //   389: aload_0
    //   390: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   393: invokevirtual addVerticalWrapMaxVariable : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;)V
    //   396: goto -> 416
    //   399: aload_1
    //   400: aload_1
    //   401: aload #24
    //   403: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   406: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   409: aload #29
    //   411: iconst_0
    //   412: iconst_5
    //   413: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   416: aload_0
    //   417: getfield resolvedHorizontal : Z
    //   420: ifeq -> 441
    //   423: aload_0
    //   424: getfield resolvedVertical : Z
    //   427: ifeq -> 441
    //   430: aload_0
    //   431: iconst_0
    //   432: putfield resolvedHorizontal : Z
    //   435: aload_0
    //   436: iconst_0
    //   437: putfield resolvedVertical : Z
    //   440: return
    //   441: getstatic androidx/constraintlayout/solver/LinearSystem.sMetrics : Landroidx/constraintlayout/solver/Metrics;
    //   444: ifnull -> 464
    //   447: getstatic androidx/constraintlayout/solver/LinearSystem.sMetrics : Landroidx/constraintlayout/solver/Metrics;
    //   450: astore #24
    //   452: aload #24
    //   454: aload #24
    //   456: getfield widgets : J
    //   459: lconst_1
    //   460: ladd
    //   461: putfield widgets : J
    //   464: iload_2
    //   465: ifeq -> 739
    //   468: aload_0
    //   469: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   472: astore #24
    //   474: aload #24
    //   476: ifnull -> 739
    //   479: aload_0
    //   480: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   483: ifnull -> 739
    //   486: aload #24
    //   488: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   491: getfield resolved : Z
    //   494: ifeq -> 739
    //   497: aload_0
    //   498: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   501: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   504: getfield resolved : Z
    //   507: ifeq -> 739
    //   510: aload_0
    //   511: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   514: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   517: getfield resolved : Z
    //   520: ifeq -> 739
    //   523: aload_0
    //   524: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   527: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   530: getfield resolved : Z
    //   533: ifeq -> 739
    //   536: getstatic androidx/constraintlayout/solver/LinearSystem.sMetrics : Landroidx/constraintlayout/solver/Metrics;
    //   539: ifnull -> 559
    //   542: getstatic androidx/constraintlayout/solver/LinearSystem.sMetrics : Landroidx/constraintlayout/solver/Metrics;
    //   545: astore #24
    //   547: aload #24
    //   549: aload #24
    //   551: getfield graphSolved : J
    //   554: lconst_1
    //   555: ladd
    //   556: putfield graphSolved : J
    //   559: aload_1
    //   560: aload #27
    //   562: aload_0
    //   563: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   566: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   569: getfield value : I
    //   572: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   575: aload_1
    //   576: aload #26
    //   578: aload_0
    //   579: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   582: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   585: getfield value : I
    //   588: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   591: aload_1
    //   592: aload #28
    //   594: aload_0
    //   595: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   598: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   601: getfield value : I
    //   604: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   607: aload_1
    //   608: aload #29
    //   610: aload_0
    //   611: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   614: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   617: getfield value : I
    //   620: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   623: aload_1
    //   624: aload #30
    //   626: aload_0
    //   627: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   630: getfield baseline : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   633: getfield value : I
    //   636: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   639: aload_0
    //   640: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   643: ifnull -> 728
    //   646: iload #13
    //   648: ifeq -> 687
    //   651: aload_0
    //   652: getfield isTerminalWidget : [Z
    //   655: iconst_0
    //   656: baload
    //   657: ifeq -> 687
    //   660: aload_0
    //   661: invokevirtual isInHorizontalChain : ()Z
    //   664: ifne -> 687
    //   667: aload_1
    //   668: aload_1
    //   669: aload_0
    //   670: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   673: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   676: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   679: aload #26
    //   681: iconst_0
    //   682: bipush #8
    //   684: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   687: iload #14
    //   689: ifeq -> 728
    //   692: aload_0
    //   693: getfield isTerminalWidget : [Z
    //   696: iconst_1
    //   697: baload
    //   698: ifeq -> 728
    //   701: aload_0
    //   702: invokevirtual isInVerticalChain : ()Z
    //   705: ifne -> 728
    //   708: aload_1
    //   709: aload_1
    //   710: aload_0
    //   711: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   714: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   717: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   720: aload #29
    //   722: iconst_0
    //   723: bipush #8
    //   725: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   728: aload_0
    //   729: iconst_0
    //   730: putfield resolvedHorizontal : Z
    //   733: aload_0
    //   734: iconst_0
    //   735: putfield resolvedVertical : Z
    //   738: return
    //   739: getstatic androidx/constraintlayout/solver/LinearSystem.sMetrics : Landroidx/constraintlayout/solver/Metrics;
    //   742: ifnull -> 762
    //   745: getstatic androidx/constraintlayout/solver/LinearSystem.sMetrics : Landroidx/constraintlayout/solver/Metrics;
    //   748: astore #24
    //   750: aload #24
    //   752: aload #24
    //   754: getfield linearSolved : J
    //   757: lconst_1
    //   758: ladd
    //   759: putfield linearSolved : J
    //   762: aload_0
    //   763: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   766: ifnull -> 963
    //   769: aload_0
    //   770: iconst_0
    //   771: invokespecial isChainHead : (I)Z
    //   774: ifeq -> 795
    //   777: aload_0
    //   778: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   781: checkcast androidx/constraintlayout/solver/widgets/ConstraintWidgetContainer
    //   784: aload_0
    //   785: iconst_0
    //   786: invokevirtual addChain : (Landroidx/constraintlayout/solver/widgets/ConstraintWidget;I)V
    //   789: iconst_1
    //   790: istore #11
    //   792: goto -> 801
    //   795: aload_0
    //   796: invokevirtual isInHorizontalChain : ()Z
    //   799: istore #11
    //   801: aload_0
    //   802: iconst_1
    //   803: invokespecial isChainHead : (I)Z
    //   806: ifeq -> 827
    //   809: aload_0
    //   810: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   813: checkcast androidx/constraintlayout/solver/widgets/ConstraintWidgetContainer
    //   816: aload_0
    //   817: iconst_1
    //   818: invokevirtual addChain : (Landroidx/constraintlayout/solver/widgets/ConstraintWidget;I)V
    //   821: iconst_1
    //   822: istore #12
    //   824: goto -> 833
    //   827: aload_0
    //   828: invokevirtual isInVerticalChain : ()Z
    //   831: istore #12
    //   833: iload #11
    //   835: ifne -> 891
    //   838: iload #13
    //   840: ifeq -> 891
    //   843: aload_0
    //   844: getfield mVisibility : I
    //   847: bipush #8
    //   849: if_icmpeq -> 891
    //   852: aload_0
    //   853: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   856: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   859: ifnonnull -> 891
    //   862: aload_0
    //   863: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   866: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   869: ifnonnull -> 891
    //   872: aload_1
    //   873: aload_1
    //   874: aload_0
    //   875: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   878: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   881: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   884: aload #26
    //   886: iconst_0
    //   887: iconst_1
    //   888: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   891: iload #12
    //   893: ifne -> 956
    //   896: iload #14
    //   898: ifeq -> 956
    //   901: aload_0
    //   902: getfield mVisibility : I
    //   905: bipush #8
    //   907: if_icmpeq -> 956
    //   910: aload_0
    //   911: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   914: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   917: ifnonnull -> 956
    //   920: aload_0
    //   921: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   924: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   927: ifnonnull -> 956
    //   930: aload_0
    //   931: getfield mBaseline : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   934: ifnonnull -> 956
    //   937: aload_1
    //   938: aload_1
    //   939: aload_0
    //   940: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   943: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   946: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   949: aload #29
    //   951: iconst_0
    //   952: iconst_1
    //   953: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   956: iload #11
    //   958: istore #15
    //   960: goto -> 969
    //   963: iconst_0
    //   964: istore #12
    //   966: iconst_0
    //   967: istore #15
    //   969: aload_0
    //   970: getfield mWidth : I
    //   973: istore #5
    //   975: aload_0
    //   976: getfield mMinWidth : I
    //   979: istore #6
    //   981: iload #5
    //   983: istore #4
    //   985: iload #5
    //   987: iload #6
    //   989: if_icmpge -> 996
    //   992: iload #6
    //   994: istore #4
    //   996: aload_0
    //   997: getfield mHeight : I
    //   1000: istore #6
    //   1002: aload_0
    //   1003: getfield mMinHeight : I
    //   1006: istore #7
    //   1008: iload #6
    //   1010: istore #5
    //   1012: iload #6
    //   1014: iload #7
    //   1016: if_icmpge -> 1023
    //   1019: iload #7
    //   1021: istore #5
    //   1023: aload_0
    //   1024: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1027: iconst_0
    //   1028: aaload
    //   1029: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1032: if_acmpeq -> 1041
    //   1035: iconst_1
    //   1036: istore #11
    //   1038: goto -> 1044
    //   1041: iconst_0
    //   1042: istore #11
    //   1044: aload_0
    //   1045: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1048: iconst_1
    //   1049: aaload
    //   1050: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1053: if_acmpeq -> 1062
    //   1056: iconst_1
    //   1057: istore #16
    //   1059: goto -> 1065
    //   1062: iconst_0
    //   1063: istore #16
    //   1065: aload_0
    //   1066: aload_0
    //   1067: getfield mDimensionRatioSide : I
    //   1070: putfield mResolvedDimensionRatioSide : I
    //   1073: aload_0
    //   1074: getfield mDimensionRatio : F
    //   1077: fstore_3
    //   1078: aload_0
    //   1079: fload_3
    //   1080: putfield mResolvedDimensionRatio : F
    //   1083: aload_0
    //   1084: getfield mMatchConstraintDefaultWidth : I
    //   1087: istore #7
    //   1089: aload_0
    //   1090: getfield mMatchConstraintDefaultHeight : I
    //   1093: istore #8
    //   1095: fload_3
    //   1096: fconst_0
    //   1097: fcmpl
    //   1098: ifle -> 1446
    //   1101: aload_0
    //   1102: getfield mVisibility : I
    //   1105: bipush #8
    //   1107: if_icmpeq -> 1446
    //   1110: aload_0
    //   1111: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1114: iconst_0
    //   1115: aaload
    //   1116: astore #24
    //   1118: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1121: astore #25
    //   1123: iload #7
    //   1125: istore #6
    //   1127: aload #24
    //   1129: aload #25
    //   1131: if_acmpne -> 1146
    //   1134: iload #7
    //   1136: istore #6
    //   1138: iload #7
    //   1140: ifne -> 1146
    //   1143: iconst_3
    //   1144: istore #6
    //   1146: iload #8
    //   1148: istore #7
    //   1150: aload_0
    //   1151: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1154: iconst_1
    //   1155: aaload
    //   1156: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1159: if_acmpne -> 1174
    //   1162: iload #8
    //   1164: istore #7
    //   1166: iload #8
    //   1168: ifne -> 1174
    //   1171: iconst_3
    //   1172: istore #7
    //   1174: aload_0
    //   1175: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1178: iconst_0
    //   1179: aaload
    //   1180: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1183: if_acmpne -> 1225
    //   1186: aload_0
    //   1187: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1190: iconst_1
    //   1191: aaload
    //   1192: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1195: if_acmpne -> 1225
    //   1198: iload #6
    //   1200: iconst_3
    //   1201: if_icmpne -> 1225
    //   1204: iload #7
    //   1206: iconst_3
    //   1207: if_icmpne -> 1225
    //   1210: aload_0
    //   1211: iload #13
    //   1213: iload #14
    //   1215: iload #11
    //   1217: iload #16
    //   1219: invokevirtual setupDimensionRatio : (ZZZZ)V
    //   1222: goto -> 1416
    //   1225: aload_0
    //   1226: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1229: iconst_0
    //   1230: aaload
    //   1231: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1234: if_acmpne -> 1325
    //   1237: iload #6
    //   1239: iconst_3
    //   1240: if_icmpne -> 1325
    //   1243: aload_0
    //   1244: iconst_0
    //   1245: putfield mResolvedDimensionRatioSide : I
    //   1248: aload_0
    //   1249: getfield mResolvedDimensionRatio : F
    //   1252: aload_0
    //   1253: getfield mHeight : I
    //   1256: i2f
    //   1257: fmul
    //   1258: f2i
    //   1259: istore #4
    //   1261: aload_0
    //   1262: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1265: iconst_1
    //   1266: aaload
    //   1267: astore #24
    //   1269: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1272: astore #25
    //   1274: aload #24
    //   1276: aload #25
    //   1278: if_acmpeq -> 1295
    //   1281: iconst_4
    //   1282: istore #8
    //   1284: iload #7
    //   1286: istore #6
    //   1288: iload #8
    //   1290: istore #7
    //   1292: goto -> 1450
    //   1295: iload #6
    //   1297: istore #8
    //   1299: iload #5
    //   1301: istore #6
    //   1303: iconst_1
    //   1304: istore #11
    //   1306: iload #4
    //   1308: istore #5
    //   1310: iload #6
    //   1312: istore #4
    //   1314: iload #7
    //   1316: istore #6
    //   1318: iload #8
    //   1320: istore #7
    //   1322: goto -> 1465
    //   1325: aload_0
    //   1326: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1329: iconst_1
    //   1330: aaload
    //   1331: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1334: if_acmpne -> 1416
    //   1337: iload #7
    //   1339: iconst_3
    //   1340: if_icmpne -> 1416
    //   1343: aload_0
    //   1344: iconst_1
    //   1345: putfield mResolvedDimensionRatioSide : I
    //   1348: aload_0
    //   1349: getfield mDimensionRatioSide : I
    //   1352: iconst_m1
    //   1353: if_icmpne -> 1366
    //   1356: aload_0
    //   1357: fconst_1
    //   1358: aload_0
    //   1359: getfield mResolvedDimensionRatio : F
    //   1362: fdiv
    //   1363: putfield mResolvedDimensionRatio : F
    //   1366: aload_0
    //   1367: getfield mResolvedDimensionRatio : F
    //   1370: aload_0
    //   1371: getfield mWidth : I
    //   1374: i2f
    //   1375: fmul
    //   1376: f2i
    //   1377: istore #8
    //   1379: aload_0
    //   1380: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1383: iconst_0
    //   1384: aaload
    //   1385: astore #24
    //   1387: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1390: astore #25
    //   1392: aload #24
    //   1394: aload #25
    //   1396: if_acmpeq -> 1413
    //   1399: iload #6
    //   1401: istore #7
    //   1403: iconst_4
    //   1404: istore #6
    //   1406: iload #4
    //   1408: istore #5
    //   1410: goto -> 1458
    //   1413: goto -> 1420
    //   1416: iload #5
    //   1418: istore #8
    //   1420: iload #6
    //   1422: istore #9
    //   1424: iload #7
    //   1426: istore #6
    //   1428: iconst_1
    //   1429: istore #11
    //   1431: iload #4
    //   1433: istore #5
    //   1435: iload #8
    //   1437: istore #4
    //   1439: iload #9
    //   1441: istore #7
    //   1443: goto -> 1465
    //   1446: iload #8
    //   1448: istore #6
    //   1450: iload #5
    //   1452: istore #8
    //   1454: iload #4
    //   1456: istore #5
    //   1458: iconst_0
    //   1459: istore #11
    //   1461: iload #8
    //   1463: istore #4
    //   1465: aload_0
    //   1466: getfield mResolvedMatchConstraintDefault : [I
    //   1469: astore #24
    //   1471: aload #24
    //   1473: iconst_0
    //   1474: iload #7
    //   1476: iastore
    //   1477: aload #24
    //   1479: iconst_1
    //   1480: iload #6
    //   1482: iastore
    //   1483: aload_0
    //   1484: iload #11
    //   1486: putfield mResolvedHasRatio : Z
    //   1489: iload #11
    //   1491: ifeq -> 1517
    //   1494: aload_0
    //   1495: getfield mResolvedDimensionRatioSide : I
    //   1498: istore #8
    //   1500: iload #8
    //   1502: ifeq -> 1511
    //   1505: iload #8
    //   1507: iconst_m1
    //   1508: if_icmpne -> 1517
    //   1511: iconst_1
    //   1512: istore #17
    //   1514: goto -> 1520
    //   1517: iconst_0
    //   1518: istore #17
    //   1520: iload #11
    //   1522: ifeq -> 1549
    //   1525: aload_0
    //   1526: getfield mResolvedDimensionRatioSide : I
    //   1529: istore #8
    //   1531: iload #8
    //   1533: iconst_1
    //   1534: if_icmpeq -> 1543
    //   1537: iload #8
    //   1539: iconst_m1
    //   1540: if_icmpne -> 1549
    //   1543: iconst_1
    //   1544: istore #16
    //   1546: goto -> 1552
    //   1549: iconst_0
    //   1550: istore #16
    //   1552: aload_0
    //   1553: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1556: iconst_0
    //   1557: aaload
    //   1558: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.WRAP_CONTENT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1561: if_acmpne -> 1577
    //   1564: aload_0
    //   1565: instanceof androidx/constraintlayout/solver/widgets/ConstraintWidgetContainer
    //   1568: ifeq -> 1577
    //   1571: iconst_1
    //   1572: istore #18
    //   1574: goto -> 1580
    //   1577: iconst_0
    //   1578: istore #18
    //   1580: iload #18
    //   1582: ifeq -> 1591
    //   1585: iconst_0
    //   1586: istore #5
    //   1588: goto -> 1591
    //   1591: aload_0
    //   1592: getfield mCenter : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1595: invokevirtual isConnected : ()Z
    //   1598: iconst_1
    //   1599: ixor
    //   1600: istore #20
    //   1602: aload_0
    //   1603: getfield mIsInBarrier : [Z
    //   1606: astore #24
    //   1608: aload #24
    //   1610: iconst_0
    //   1611: baload
    //   1612: istore #22
    //   1614: aload #24
    //   1616: iconst_1
    //   1617: baload
    //   1618: istore #21
    //   1620: aload_0
    //   1621: getfield mHorizontalResolution : I
    //   1624: iconst_2
    //   1625: if_icmpeq -> 1960
    //   1628: aload_0
    //   1629: getfield resolvedHorizontal : Z
    //   1632: ifne -> 1960
    //   1635: iload_2
    //   1636: ifeq -> 1764
    //   1639: aload_0
    //   1640: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   1643: astore #24
    //   1645: aload #24
    //   1647: ifnull -> 1764
    //   1650: aload #24
    //   1652: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   1655: getfield resolved : Z
    //   1658: ifeq -> 1764
    //   1661: aload_0
    //   1662: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   1665: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   1668: getfield resolved : Z
    //   1671: ifne -> 1677
    //   1674: goto -> 1764
    //   1677: iload_2
    //   1678: ifeq -> 1960
    //   1681: aload_1
    //   1682: aload #27
    //   1684: aload_0
    //   1685: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   1688: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   1691: getfield value : I
    //   1694: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   1697: aload_1
    //   1698: aload #26
    //   1700: aload_0
    //   1701: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   1704: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   1707: getfield value : I
    //   1710: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   1713: aload_0
    //   1714: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   1717: ifnull -> 1960
    //   1720: iload #13
    //   1722: ifeq -> 1960
    //   1725: aload_0
    //   1726: getfield isTerminalWidget : [Z
    //   1729: iconst_0
    //   1730: baload
    //   1731: ifeq -> 1960
    //   1734: aload_0
    //   1735: invokevirtual isInHorizontalChain : ()Z
    //   1738: ifne -> 1960
    //   1741: aload_1
    //   1742: aload_1
    //   1743: aload_0
    //   1744: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   1747: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1750: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   1753: aload #26
    //   1755: iconst_0
    //   1756: bipush #8
    //   1758: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   1761: goto -> 1960
    //   1764: aload_0
    //   1765: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   1768: astore #24
    //   1770: aload #24
    //   1772: ifnull -> 1789
    //   1775: aload_1
    //   1776: aload #24
    //   1778: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1781: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   1784: astore #24
    //   1786: goto -> 1792
    //   1789: aconst_null
    //   1790: astore #24
    //   1792: aload_0
    //   1793: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   1796: astore #25
    //   1798: aload #25
    //   1800: ifnull -> 1817
    //   1803: aload_1
    //   1804: aload #25
    //   1806: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1809: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   1812: astore #25
    //   1814: goto -> 1820
    //   1817: aconst_null
    //   1818: astore #25
    //   1820: aload_0
    //   1821: getfield isTerminalWidget : [Z
    //   1824: iconst_0
    //   1825: baload
    //   1826: istore #23
    //   1828: aload_0
    //   1829: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1832: astore #31
    //   1834: aload #31
    //   1836: iconst_0
    //   1837: aaload
    //   1838: astore #33
    //   1840: aload_0
    //   1841: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1844: astore #34
    //   1846: aload_0
    //   1847: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   1850: astore #32
    //   1852: aload_0
    //   1853: getfield mX : I
    //   1856: istore #9
    //   1858: aload_0
    //   1859: getfield mMinWidth : I
    //   1862: istore #8
    //   1864: aload_0
    //   1865: getfield mMaxDimension : [I
    //   1868: iconst_0
    //   1869: iaload
    //   1870: istore #10
    //   1872: aload_0
    //   1873: getfield mHorizontalBiasPercent : F
    //   1876: fstore_3
    //   1877: aload #31
    //   1879: iconst_1
    //   1880: aaload
    //   1881: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   1884: if_acmpne -> 1893
    //   1887: iconst_1
    //   1888: istore #19
    //   1890: goto -> 1896
    //   1893: iconst_0
    //   1894: istore #19
    //   1896: aload_0
    //   1897: aload_1
    //   1898: iconst_1
    //   1899: iload #13
    //   1901: iload #14
    //   1903: iload #23
    //   1905: aload #25
    //   1907: aload #24
    //   1909: aload #33
    //   1911: iload #18
    //   1913: aload #34
    //   1915: aload #32
    //   1917: iload #9
    //   1919: iload #5
    //   1921: iload #8
    //   1923: iload #10
    //   1925: fload_3
    //   1926: iload #17
    //   1928: iload #19
    //   1930: iload #15
    //   1932: iload #12
    //   1934: iload #22
    //   1936: iload #7
    //   1938: iload #6
    //   1940: aload_0
    //   1941: getfield mMatchConstraintMinWidth : I
    //   1944: aload_0
    //   1945: getfield mMatchConstraintMaxWidth : I
    //   1948: aload_0
    //   1949: getfield mMatchConstraintPercentWidth : F
    //   1952: iload #20
    //   1954: invokespecial applyConstraints : (Landroidx/constraintlayout/solver/LinearSystem;ZZZZLandroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;ZLandroidx/constraintlayout/solver/widgets/ConstraintAnchor;Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;IIIIFZZZZZIIIIFZ)V
    //   1957: goto -> 1960
    //   1960: iload_2
    //   1961: ifeq -> 2118
    //   1964: aload_0
    //   1965: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   1968: astore #24
    //   1970: aload #24
    //   1972: ifnull -> 2115
    //   1975: aload #24
    //   1977: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   1980: getfield resolved : Z
    //   1983: ifeq -> 2115
    //   1986: aload_0
    //   1987: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   1990: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   1993: getfield resolved : Z
    //   1996: ifeq -> 2115
    //   1999: aload_0
    //   2000: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   2003: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   2006: getfield value : I
    //   2009: istore #5
    //   2011: aload_1
    //   2012: aload #28
    //   2014: iload #5
    //   2016: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   2019: aload_0
    //   2020: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   2023: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   2026: getfield value : I
    //   2029: istore #5
    //   2031: aload_1
    //   2032: aload #29
    //   2034: iload #5
    //   2036: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   2039: aload_1
    //   2040: aload #30
    //   2042: aload_0
    //   2043: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   2046: getfield baseline : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   2049: getfield value : I
    //   2052: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;I)V
    //   2055: aload_0
    //   2056: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   2059: astore #24
    //   2061: aload #24
    //   2063: ifnull -> 2109
    //   2066: iload #12
    //   2068: ifne -> 2109
    //   2071: iload #14
    //   2073: ifeq -> 2109
    //   2076: aload_0
    //   2077: getfield isTerminalWidget : [Z
    //   2080: iconst_1
    //   2081: baload
    //   2082: ifeq -> 2106
    //   2085: aload_1
    //   2086: aload_1
    //   2087: aload #24
    //   2089: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2092: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   2095: aload #29
    //   2097: iconst_0
    //   2098: bipush #8
    //   2100: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   2103: goto -> 2109
    //   2106: goto -> 2109
    //   2109: iconst_0
    //   2110: istore #5
    //   2112: goto -> 2121
    //   2115: goto -> 2118
    //   2118: iconst_1
    //   2119: istore #5
    //   2121: aload_0
    //   2122: getfield mVerticalResolution : I
    //   2125: iconst_2
    //   2126: if_icmpne -> 2135
    //   2129: iconst_0
    //   2130: istore #5
    //   2132: goto -> 2135
    //   2135: iload #5
    //   2137: ifeq -> 2507
    //   2140: aload_0
    //   2141: getfield resolvedVertical : Z
    //   2144: ifne -> 2507
    //   2147: aload_0
    //   2148: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   2151: iconst_1
    //   2152: aaload
    //   2153: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.WRAP_CONTENT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   2156: if_acmpne -> 2171
    //   2159: aload_0
    //   2160: instanceof androidx/constraintlayout/solver/widgets/ConstraintWidgetContainer
    //   2163: ifeq -> 2171
    //   2166: iconst_1
    //   2167: istore_2
    //   2168: goto -> 2173
    //   2171: iconst_0
    //   2172: istore_2
    //   2173: iload_2
    //   2174: ifeq -> 2180
    //   2177: iconst_0
    //   2178: istore #4
    //   2180: aload_0
    //   2181: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   2184: astore #24
    //   2186: aload #24
    //   2188: ifnull -> 2205
    //   2191: aload_1
    //   2192: aload #24
    //   2194: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2197: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   2200: astore #24
    //   2202: goto -> 2208
    //   2205: aconst_null
    //   2206: astore #24
    //   2208: aload_0
    //   2209: getfield mParent : Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   2212: astore #25
    //   2214: aload #25
    //   2216: ifnull -> 2233
    //   2219: aload_1
    //   2220: aload #25
    //   2222: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2225: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   2228: astore #25
    //   2230: goto -> 2236
    //   2233: aconst_null
    //   2234: astore #25
    //   2236: aload_0
    //   2237: getfield mBaselineDistance : I
    //   2240: ifgt -> 2252
    //   2243: aload_0
    //   2244: getfield mVisibility : I
    //   2247: bipush #8
    //   2249: if_icmpne -> 2364
    //   2252: aload_0
    //   2253: getfield mBaseline : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2256: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2259: ifnull -> 2325
    //   2262: aload_1
    //   2263: aload #30
    //   2265: aload #28
    //   2267: aload_0
    //   2268: invokevirtual getBaselineDistance : ()I
    //   2271: bipush #8
    //   2273: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   2276: pop
    //   2277: aload_1
    //   2278: aload #30
    //   2280: aload_1
    //   2281: aload_0
    //   2282: getfield mBaseline : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2285: getfield mTarget : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2288: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   2291: iconst_0
    //   2292: bipush #8
    //   2294: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   2297: pop
    //   2298: iload #14
    //   2300: ifeq -> 2319
    //   2303: aload_1
    //   2304: aload #24
    //   2306: aload_1
    //   2307: aload_0
    //   2308: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2311: invokevirtual createObjectVariable : (Ljava/lang/Object;)Landroidx/constraintlayout/solver/SolverVariable;
    //   2314: iconst_0
    //   2315: iconst_5
    //   2316: invokevirtual addGreaterThan : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)V
    //   2319: iconst_0
    //   2320: istore #17
    //   2322: goto -> 2368
    //   2325: aload_0
    //   2326: getfield mVisibility : I
    //   2329: bipush #8
    //   2331: if_icmpne -> 2349
    //   2334: aload_1
    //   2335: aload #30
    //   2337: aload #28
    //   2339: iconst_0
    //   2340: bipush #8
    //   2342: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   2345: pop
    //   2346: goto -> 2364
    //   2349: aload_1
    //   2350: aload #30
    //   2352: aload #28
    //   2354: aload_0
    //   2355: invokevirtual getBaselineDistance : ()I
    //   2358: bipush #8
    //   2360: invokevirtual addEquality : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;II)Landroidx/constraintlayout/solver/ArrayRow;
    //   2363: pop
    //   2364: iload #20
    //   2366: istore #17
    //   2368: aload_0
    //   2369: getfield isTerminalWidget : [Z
    //   2372: iconst_1
    //   2373: baload
    //   2374: istore #19
    //   2376: aload_0
    //   2377: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   2380: astore #31
    //   2382: aload #31
    //   2384: iconst_1
    //   2385: aaload
    //   2386: astore #33
    //   2388: aload_0
    //   2389: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2392: astore #30
    //   2394: aload_0
    //   2395: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2398: astore #32
    //   2400: aload_0
    //   2401: getfield mY : I
    //   2404: istore #8
    //   2406: aload_0
    //   2407: getfield mMinHeight : I
    //   2410: istore #9
    //   2412: aload_0
    //   2413: getfield mMaxDimension : [I
    //   2416: iconst_1
    //   2417: iaload
    //   2418: istore #5
    //   2420: aload_0
    //   2421: getfield mVerticalBiasPercent : F
    //   2424: fstore_3
    //   2425: aload #31
    //   2427: iconst_0
    //   2428: aaload
    //   2429: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   2432: if_acmpne -> 2441
    //   2435: iconst_1
    //   2436: istore #18
    //   2438: goto -> 2444
    //   2441: iconst_0
    //   2442: istore #18
    //   2444: aload_0
    //   2445: aload_1
    //   2446: iconst_0
    //   2447: iload #14
    //   2449: iload #13
    //   2451: iload #19
    //   2453: aload #25
    //   2455: aload #24
    //   2457: aload #33
    //   2459: iload_2
    //   2460: aload #30
    //   2462: aload #32
    //   2464: iload #8
    //   2466: iload #4
    //   2468: iload #9
    //   2470: iload #5
    //   2472: fload_3
    //   2473: iload #16
    //   2475: iload #18
    //   2477: iload #12
    //   2479: iload #15
    //   2481: iload #21
    //   2483: iload #6
    //   2485: iload #7
    //   2487: aload_0
    //   2488: getfield mMatchConstraintMinHeight : I
    //   2491: aload_0
    //   2492: getfield mMatchConstraintMaxHeight : I
    //   2495: aload_0
    //   2496: getfield mMatchConstraintPercentHeight : F
    //   2499: iload #17
    //   2501: invokespecial applyConstraints : (Landroidx/constraintlayout/solver/LinearSystem;ZZZZLandroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;ZLandroidx/constraintlayout/solver/widgets/ConstraintAnchor;Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;IIIIFZZZZZIIIIFZ)V
    //   2504: goto -> 2507
    //   2507: iload #11
    //   2509: ifeq -> 2562
    //   2512: aload_0
    //   2513: getfield mResolvedDimensionRatioSide : I
    //   2516: iconst_1
    //   2517: if_icmpne -> 2541
    //   2520: aload_1
    //   2521: aload #29
    //   2523: aload #28
    //   2525: aload #26
    //   2527: aload #27
    //   2529: aload_0
    //   2530: getfield mResolvedDimensionRatio : F
    //   2533: bipush #8
    //   2535: invokevirtual addRatio : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;FI)V
    //   2538: goto -> 2562
    //   2541: aload_1
    //   2542: aload #26
    //   2544: aload #27
    //   2546: aload #29
    //   2548: aload #28
    //   2550: aload_0
    //   2551: getfield mResolvedDimensionRatio : F
    //   2554: bipush #8
    //   2556: invokevirtual addRatio : (Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;Landroidx/constraintlayout/solver/SolverVariable;FI)V
    //   2559: goto -> 2562
    //   2562: aload_0
    //   2563: getfield mCenter : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2566: invokevirtual isConnected : ()Z
    //   2569: ifeq -> 2607
    //   2572: aload_1
    //   2573: aload_0
    //   2574: aload_0
    //   2575: getfield mCenter : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2578: invokevirtual getTarget : ()Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2581: invokevirtual getOwner : ()Landroidx/constraintlayout/solver/widgets/ConstraintWidget;
    //   2584: aload_0
    //   2585: getfield mCircleConstraintAngle : F
    //   2588: ldc_w 90.0
    //   2591: fadd
    //   2592: f2d
    //   2593: invokestatic toRadians : (D)D
    //   2596: d2f
    //   2597: aload_0
    //   2598: getfield mCenter : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   2601: invokevirtual getMargin : ()I
    //   2604: invokevirtual addCenterPoint : (Landroidx/constraintlayout/solver/widgets/ConstraintWidget;Landroidx/constraintlayout/solver/widgets/ConstraintWidget;FI)V
    //   2607: aload_0
    //   2608: iconst_0
    //   2609: putfield resolvedHorizontal : Z
    //   2612: aload_0
    //   2613: iconst_0
    //   2614: putfield resolvedVertical : Z
    //   2617: return
  }
  
  public boolean allowedInBarrier() {
    boolean bool;
    if (this.mVisibility != 8) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public void connect(ConstraintAnchor.Type paramType1, ConstraintWidget paramConstraintWidget, ConstraintAnchor.Type paramType2) {
    connect(paramType1, paramConstraintWidget, paramType2, 0);
  }
  
  public void connect(ConstraintAnchor.Type paramType1, ConstraintWidget paramConstraintWidget, ConstraintAnchor.Type paramType2, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   4: if_acmpne -> 361
    //   7: aload_3
    //   8: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   11: if_acmpne -> 248
    //   14: aload_0
    //   15: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   18: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   21: astore #7
    //   23: aload_0
    //   24: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   27: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   30: astore_1
    //   31: aload_0
    //   32: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   35: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   38: astore #6
    //   40: aload_0
    //   41: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   44: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   47: astore_3
    //   48: iconst_1
    //   49: istore #5
    //   51: aload #7
    //   53: ifnull -> 64
    //   56: aload #7
    //   58: invokevirtual isConnected : ()Z
    //   61: ifne -> 75
    //   64: aload_1
    //   65: ifnull -> 81
    //   68: aload_1
    //   69: invokevirtual isConnected : ()Z
    //   72: ifeq -> 81
    //   75: iconst_0
    //   76: istore #4
    //   78: goto -> 108
    //   81: aload_0
    //   82: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   85: aload_2
    //   86: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   89: iconst_0
    //   90: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;Landroidx/constraintlayout/solver/widgets/ConstraintWidget;Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;I)V
    //   93: aload_0
    //   94: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   97: aload_2
    //   98: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   101: iconst_0
    //   102: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;Landroidx/constraintlayout/solver/widgets/ConstraintWidget;Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;I)V
    //   105: iconst_1
    //   106: istore #4
    //   108: aload #6
    //   110: ifnull -> 121
    //   113: aload #6
    //   115: invokevirtual isConnected : ()Z
    //   118: ifne -> 132
    //   121: aload_3
    //   122: ifnull -> 138
    //   125: aload_3
    //   126: invokevirtual isConnected : ()Z
    //   129: ifeq -> 138
    //   132: iconst_0
    //   133: istore #5
    //   135: goto -> 162
    //   138: aload_0
    //   139: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   142: aload_2
    //   143: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   146: iconst_0
    //   147: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;Landroidx/constraintlayout/solver/widgets/ConstraintWidget;Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;I)V
    //   150: aload_0
    //   151: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   154: aload_2
    //   155: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   158: iconst_0
    //   159: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;Landroidx/constraintlayout/solver/widgets/ConstraintWidget;Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;I)V
    //   162: iload #4
    //   164: ifeq -> 194
    //   167: iload #5
    //   169: ifeq -> 194
    //   172: aload_0
    //   173: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   176: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   179: aload_2
    //   180: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   183: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   186: iconst_0
    //   187: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   190: pop
    //   191: goto -> 897
    //   194: iload #4
    //   196: ifeq -> 221
    //   199: aload_0
    //   200: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_X : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   203: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   206: aload_2
    //   207: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_X : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   210: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   213: iconst_0
    //   214: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   217: pop
    //   218: goto -> 897
    //   221: iload #5
    //   223: ifeq -> 897
    //   226: aload_0
    //   227: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_Y : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   230: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   233: aload_2
    //   234: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_Y : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   237: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   240: iconst_0
    //   241: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   244: pop
    //   245: goto -> 897
    //   248: aload_3
    //   249: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   252: if_acmpeq -> 319
    //   255: aload_3
    //   256: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   259: if_acmpne -> 265
    //   262: goto -> 319
    //   265: aload_3
    //   266: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   269: if_acmpeq -> 279
    //   272: aload_3
    //   273: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   276: if_acmpne -> 897
    //   279: aload_0
    //   280: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   283: aload_2
    //   284: aload_3
    //   285: iconst_0
    //   286: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;Landroidx/constraintlayout/solver/widgets/ConstraintWidget;Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;I)V
    //   289: aload_0
    //   290: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   293: aload_2
    //   294: aload_3
    //   295: iconst_0
    //   296: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;Landroidx/constraintlayout/solver/widgets/ConstraintWidget;Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;I)V
    //   299: aload_0
    //   300: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   303: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   306: aload_2
    //   307: aload_3
    //   308: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   311: iconst_0
    //   312: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   315: pop
    //   316: goto -> 897
    //   319: aload_0
    //   320: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   323: aload_2
    //   324: aload_3
    //   325: iconst_0
    //   326: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;Landroidx/constraintlayout/solver/widgets/ConstraintWidget;Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;I)V
    //   329: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   332: astore_1
    //   333: aload_0
    //   334: aload_1
    //   335: aload_2
    //   336: aload_3
    //   337: iconst_0
    //   338: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;Landroidx/constraintlayout/solver/widgets/ConstraintWidget;Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;I)V
    //   341: aload_0
    //   342: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   345: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   348: aload_2
    //   349: aload_3
    //   350: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   353: iconst_0
    //   354: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   357: pop
    //   358: goto -> 897
    //   361: aload_1
    //   362: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_X : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   365: if_acmpne -> 434
    //   368: aload_3
    //   369: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   372: if_acmpeq -> 382
    //   375: aload_3
    //   376: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   379: if_acmpne -> 434
    //   382: aload_0
    //   383: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   386: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   389: astore_1
    //   390: aload_2
    //   391: aload_3
    //   392: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   395: astore_3
    //   396: aload_0
    //   397: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   400: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   403: astore_2
    //   404: aload_1
    //   405: aload_3
    //   406: iconst_0
    //   407: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   410: pop
    //   411: aload_2
    //   412: aload_3
    //   413: iconst_0
    //   414: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   417: pop
    //   418: aload_0
    //   419: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_X : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   422: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   425: aload_3
    //   426: iconst_0
    //   427: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   430: pop
    //   431: goto -> 897
    //   434: aload_1
    //   435: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_Y : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   438: if_acmpne -> 503
    //   441: aload_3
    //   442: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   445: if_acmpeq -> 455
    //   448: aload_3
    //   449: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   452: if_acmpne -> 503
    //   455: aload_2
    //   456: aload_3
    //   457: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   460: astore_1
    //   461: aload_0
    //   462: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   465: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   468: aload_1
    //   469: iconst_0
    //   470: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   473: pop
    //   474: aload_0
    //   475: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   478: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   481: aload_1
    //   482: iconst_0
    //   483: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   486: pop
    //   487: aload_0
    //   488: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_Y : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   491: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   494: aload_1
    //   495: iconst_0
    //   496: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   499: pop
    //   500: goto -> 897
    //   503: aload_1
    //   504: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_X : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   507: if_acmpne -> 575
    //   510: aload_3
    //   511: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_X : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   514: if_acmpne -> 575
    //   517: aload_0
    //   518: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   521: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   524: aload_2
    //   525: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   528: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   531: iconst_0
    //   532: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   535: pop
    //   536: aload_0
    //   537: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   540: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   543: aload_2
    //   544: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   547: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   550: iconst_0
    //   551: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   554: pop
    //   555: aload_0
    //   556: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_X : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   559: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   562: aload_2
    //   563: aload_3
    //   564: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   567: iconst_0
    //   568: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   571: pop
    //   572: goto -> 897
    //   575: aload_1
    //   576: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_Y : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   579: if_acmpne -> 647
    //   582: aload_3
    //   583: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_Y : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   586: if_acmpne -> 647
    //   589: aload_0
    //   590: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   593: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   596: aload_2
    //   597: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   600: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   603: iconst_0
    //   604: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   607: pop
    //   608: aload_0
    //   609: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   612: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   615: aload_2
    //   616: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   619: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   622: iconst_0
    //   623: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   626: pop
    //   627: aload_0
    //   628: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_Y : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   631: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   634: aload_2
    //   635: aload_3
    //   636: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   639: iconst_0
    //   640: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   643: pop
    //   644: goto -> 897
    //   647: aload_0
    //   648: aload_1
    //   649: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   652: astore #6
    //   654: aload_2
    //   655: aload_3
    //   656: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   659: astore_2
    //   660: aload #6
    //   662: aload_2
    //   663: invokevirtual isValidConnection : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;)Z
    //   666: ifeq -> 897
    //   669: aload_1
    //   670: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BASELINE : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   673: if_acmpne -> 714
    //   676: aload_0
    //   677: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   680: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   683: astore_3
    //   684: aload_0
    //   685: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   688: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   691: astore_1
    //   692: aload_3
    //   693: ifnull -> 700
    //   696: aload_3
    //   697: invokevirtual reset : ()V
    //   700: aload_1
    //   701: ifnull -> 708
    //   704: aload_1
    //   705: invokevirtual reset : ()V
    //   708: iconst_0
    //   709: istore #5
    //   711: goto -> 888
    //   714: aload_1
    //   715: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.TOP : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   718: if_acmpeq -> 812
    //   721: aload_1
    //   722: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BOTTOM : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   725: if_acmpne -> 731
    //   728: goto -> 812
    //   731: aload_1
    //   732: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.LEFT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   735: if_acmpeq -> 749
    //   738: iload #4
    //   740: istore #5
    //   742: aload_1
    //   743: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.RIGHT : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   746: if_acmpne -> 888
    //   749: aload_0
    //   750: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   753: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   756: astore_3
    //   757: aload_3
    //   758: invokevirtual getTarget : ()Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   761: aload_2
    //   762: if_acmpeq -> 769
    //   765: aload_3
    //   766: invokevirtual reset : ()V
    //   769: aload_0
    //   770: aload_1
    //   771: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   774: invokevirtual getOpposite : ()Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   777: astore_1
    //   778: aload_0
    //   779: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_X : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   782: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   785: astore_3
    //   786: iload #4
    //   788: istore #5
    //   790: aload_3
    //   791: invokevirtual isConnected : ()Z
    //   794: ifeq -> 888
    //   797: aload_1
    //   798: invokevirtual reset : ()V
    //   801: aload_3
    //   802: invokevirtual reset : ()V
    //   805: iload #4
    //   807: istore #5
    //   809: goto -> 888
    //   812: aload_0
    //   813: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.BASELINE : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   816: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   819: astore_3
    //   820: aload_3
    //   821: ifnull -> 828
    //   824: aload_3
    //   825: invokevirtual reset : ()V
    //   828: aload_0
    //   829: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   832: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   835: astore_3
    //   836: aload_3
    //   837: invokevirtual getTarget : ()Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   840: aload_2
    //   841: if_acmpeq -> 848
    //   844: aload_3
    //   845: invokevirtual reset : ()V
    //   848: aload_0
    //   849: aload_1
    //   850: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   853: invokevirtual getOpposite : ()Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   856: astore_3
    //   857: aload_0
    //   858: getstatic androidx/constraintlayout/solver/widgets/ConstraintAnchor$Type.CENTER_Y : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;
    //   861: invokevirtual getAnchor : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   864: astore_1
    //   865: iload #4
    //   867: istore #5
    //   869: aload_1
    //   870: invokevirtual isConnected : ()Z
    //   873: ifeq -> 888
    //   876: aload_3
    //   877: invokevirtual reset : ()V
    //   880: aload_1
    //   881: invokevirtual reset : ()V
    //   884: iload #4
    //   886: istore #5
    //   888: aload #6
    //   890: aload_2
    //   891: iload #5
    //   893: invokevirtual connect : (Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;I)Z
    //   896: pop
    //   897: return
    //   898: astore_1
    //   899: aload_1
    //   900: athrow
    // Exception table:
    //   from	to	target	type
    //   333	341	898	finally
  }
  
  public void connect(ConstraintAnchor paramConstraintAnchor1, ConstraintAnchor paramConstraintAnchor2, int paramInt) {
    if (paramConstraintAnchor1.getOwner() == this)
      connect(paramConstraintAnchor1.getType(), paramConstraintAnchor2.getOwner(), paramConstraintAnchor2.getType(), paramInt); 
  }
  
  public void connectCircularConstraint(ConstraintWidget paramConstraintWidget, float paramFloat, int paramInt) {
    immediateConnect(ConstraintAnchor.Type.CENTER, paramConstraintWidget, ConstraintAnchor.Type.CENTER, paramInt, 0);
    this.mCircleConstraintAngle = paramFloat;
  }
  
  public void copy(ConstraintWidget paramConstraintWidget, HashMap<ConstraintWidget, ConstraintWidget> paramHashMap) {
    int[] arrayOfInt1;
    ConstraintWidget constraintWidget1;
    this.mHorizontalResolution = paramConstraintWidget.mHorizontalResolution;
    this.mVerticalResolution = paramConstraintWidget.mVerticalResolution;
    this.mMatchConstraintDefaultWidth = paramConstraintWidget.mMatchConstraintDefaultWidth;
    this.mMatchConstraintDefaultHeight = paramConstraintWidget.mMatchConstraintDefaultHeight;
    int[] arrayOfInt2 = this.mResolvedMatchConstraintDefault;
    int[] arrayOfInt3 = paramConstraintWidget.mResolvedMatchConstraintDefault;
    arrayOfInt2[0] = arrayOfInt3[0];
    arrayOfInt2[1] = arrayOfInt3[1];
    this.mMatchConstraintMinWidth = paramConstraintWidget.mMatchConstraintMinWidth;
    this.mMatchConstraintMaxWidth = paramConstraintWidget.mMatchConstraintMaxWidth;
    this.mMatchConstraintMinHeight = paramConstraintWidget.mMatchConstraintMinHeight;
    this.mMatchConstraintMaxHeight = paramConstraintWidget.mMatchConstraintMaxHeight;
    this.mMatchConstraintPercentHeight = paramConstraintWidget.mMatchConstraintPercentHeight;
    this.mIsWidthWrapContent = paramConstraintWidget.mIsWidthWrapContent;
    this.mIsHeightWrapContent = paramConstraintWidget.mIsHeightWrapContent;
    this.mResolvedDimensionRatioSide = paramConstraintWidget.mResolvedDimensionRatioSide;
    this.mResolvedDimensionRatio = paramConstraintWidget.mResolvedDimensionRatio;
    arrayOfInt2 = paramConstraintWidget.mMaxDimension;
    this.mMaxDimension = Arrays.copyOf(arrayOfInt2, arrayOfInt2.length);
    this.mCircleConstraintAngle = paramConstraintWidget.mCircleConstraintAngle;
    this.hasBaseline = paramConstraintWidget.hasBaseline;
    this.inPlaceholder = paramConstraintWidget.inPlaceholder;
    this.mLeft.reset();
    this.mTop.reset();
    this.mRight.reset();
    this.mBottom.reset();
    this.mBaseline.reset();
    this.mCenterX.reset();
    this.mCenterY.reset();
    this.mCenter.reset();
    this.mListDimensionBehaviors = Arrays.<DimensionBehaviour>copyOf(this.mListDimensionBehaviors, 2);
    ConstraintWidget constraintWidget3 = this.mParent;
    arrayOfInt3 = null;
    if (constraintWidget3 == null) {
      constraintWidget3 = null;
    } else {
      constraintWidget3 = paramHashMap.get(paramConstraintWidget.mParent);
    } 
    this.mParent = constraintWidget3;
    this.mWidth = paramConstraintWidget.mWidth;
    this.mHeight = paramConstraintWidget.mHeight;
    this.mDimensionRatio = paramConstraintWidget.mDimensionRatio;
    this.mDimensionRatioSide = paramConstraintWidget.mDimensionRatioSide;
    this.mX = paramConstraintWidget.mX;
    this.mY = paramConstraintWidget.mY;
    this.mRelX = paramConstraintWidget.mRelX;
    this.mRelY = paramConstraintWidget.mRelY;
    this.mOffsetX = paramConstraintWidget.mOffsetX;
    this.mOffsetY = paramConstraintWidget.mOffsetY;
    this.mBaselineDistance = paramConstraintWidget.mBaselineDistance;
    this.mMinWidth = paramConstraintWidget.mMinWidth;
    this.mMinHeight = paramConstraintWidget.mMinHeight;
    this.mHorizontalBiasPercent = paramConstraintWidget.mHorizontalBiasPercent;
    this.mVerticalBiasPercent = paramConstraintWidget.mVerticalBiasPercent;
    this.mCompanionWidget = paramConstraintWidget.mCompanionWidget;
    this.mContainerItemSkip = paramConstraintWidget.mContainerItemSkip;
    this.mVisibility = paramConstraintWidget.mVisibility;
    this.mDebugName = paramConstraintWidget.mDebugName;
    this.mType = paramConstraintWidget.mType;
    this.mDistToTop = paramConstraintWidget.mDistToTop;
    this.mDistToLeft = paramConstraintWidget.mDistToLeft;
    this.mDistToRight = paramConstraintWidget.mDistToRight;
    this.mDistToBottom = paramConstraintWidget.mDistToBottom;
    this.mLeftHasCentered = paramConstraintWidget.mLeftHasCentered;
    this.mRightHasCentered = paramConstraintWidget.mRightHasCentered;
    this.mTopHasCentered = paramConstraintWidget.mTopHasCentered;
    this.mBottomHasCentered = paramConstraintWidget.mBottomHasCentered;
    this.mHorizontalWrapVisited = paramConstraintWidget.mHorizontalWrapVisited;
    this.mVerticalWrapVisited = paramConstraintWidget.mVerticalWrapVisited;
    this.mHorizontalChainStyle = paramConstraintWidget.mHorizontalChainStyle;
    this.mVerticalChainStyle = paramConstraintWidget.mVerticalChainStyle;
    this.mHorizontalChainFixedPosition = paramConstraintWidget.mHorizontalChainFixedPosition;
    this.mVerticalChainFixedPosition = paramConstraintWidget.mVerticalChainFixedPosition;
    float[] arrayOfFloat1 = this.mWeight;
    float[] arrayOfFloat2 = paramConstraintWidget.mWeight;
    arrayOfFloat1[0] = arrayOfFloat2[0];
    arrayOfFloat1[1] = arrayOfFloat2[1];
    ConstraintWidget[] arrayOfConstraintWidget2 = this.mListNextMatchConstraintsWidget;
    ConstraintWidget[] arrayOfConstraintWidget1 = paramConstraintWidget.mListNextMatchConstraintsWidget;
    arrayOfConstraintWidget2[0] = arrayOfConstraintWidget1[0];
    arrayOfConstraintWidget2[1] = arrayOfConstraintWidget1[1];
    arrayOfConstraintWidget1 = this.mNextChainWidget;
    arrayOfConstraintWidget2 = paramConstraintWidget.mNextChainWidget;
    arrayOfConstraintWidget1[0] = arrayOfConstraintWidget2[0];
    arrayOfConstraintWidget1[1] = arrayOfConstraintWidget2[1];
    ConstraintWidget constraintWidget2 = paramConstraintWidget.mHorizontalNextWidget;
    if (constraintWidget2 == null) {
      constraintWidget2 = null;
    } else {
      constraintWidget2 = paramHashMap.get(constraintWidget2);
    } 
    this.mHorizontalNextWidget = constraintWidget2;
    paramConstraintWidget = paramConstraintWidget.mVerticalNextWidget;
    if (paramConstraintWidget == null) {
      arrayOfInt1 = arrayOfInt3;
    } else {
      constraintWidget1 = paramHashMap.get(arrayOfInt1);
    } 
    this.mVerticalNextWidget = constraintWidget1;
  }
  
  public void createObjectVariables(LinearSystem paramLinearSystem) {
    paramLinearSystem.createObjectVariable(this.mLeft);
    paramLinearSystem.createObjectVariable(this.mTop);
    paramLinearSystem.createObjectVariable(this.mRight);
    paramLinearSystem.createObjectVariable(this.mBottom);
    if (this.mBaselineDistance > 0)
      paramLinearSystem.createObjectVariable(this.mBaseline); 
  }
  
  public void ensureMeasureRequested() {
    this.mMeasureRequested = true;
  }
  
  public void ensureWidgetRuns() {
    if (this.horizontalRun == null)
      this.horizontalRun = new HorizontalWidgetRun(this); 
    if (this.verticalRun == null)
      this.verticalRun = new VerticalWidgetRun(this); 
  }
  
  public ConstraintAnchor getAnchor(ConstraintAnchor.Type paramType) {
    switch (paramType) {
      default:
        throw new AssertionError(paramType.name());
      case null:
        return null;
      case null:
        return this.mCenterY;
      case null:
        return this.mCenterX;
      case null:
        return this.mCenter;
      case null:
        return this.mBaseline;
      case null:
        return this.mBottom;
      case null:
        return this.mRight;
      case null:
        return this.mTop;
      case null:
        break;
    } 
    return this.mLeft;
  }
  
  public ArrayList<ConstraintAnchor> getAnchors() {
    return this.mAnchors;
  }
  
  public int getBaselineDistance() {
    return this.mBaselineDistance;
  }
  
  public float getBiasPercent(int paramInt) {
    return (paramInt == 0) ? this.mHorizontalBiasPercent : ((paramInt == 1) ? this.mVerticalBiasPercent : -1.0F);
  }
  
  public int getBottom() {
    return getY() + this.mHeight;
  }
  
  public Object getCompanionWidget() {
    return this.mCompanionWidget;
  }
  
  public int getContainerItemSkip() {
    return this.mContainerItemSkip;
  }
  
  public String getDebugName() {
    return this.mDebugName;
  }
  
  public DimensionBehaviour getDimensionBehaviour(int paramInt) {
    return (paramInt == 0) ? getHorizontalDimensionBehaviour() : ((paramInt == 1) ? getVerticalDimensionBehaviour() : null);
  }
  
  public float getDimensionRatio() {
    return this.mDimensionRatio;
  }
  
  public int getDimensionRatioSide() {
    return this.mDimensionRatioSide;
  }
  
  public boolean getHasBaseline() {
    return this.hasBaseline;
  }
  
  public int getHeight() {
    return (this.mVisibility == 8) ? 0 : this.mHeight;
  }
  
  public float getHorizontalBiasPercent() {
    return this.mHorizontalBiasPercent;
  }
  
  public ConstraintWidget getHorizontalChainControlWidget() {
    boolean bool = isInHorizontalChain();
    ConstraintWidget constraintWidget = null;
    if (bool) {
      constraintWidget = this;
      ConstraintWidget constraintWidget1 = null;
      while (true) {
        if (constraintWidget1 == null && constraintWidget != null) {
          ConstraintWidget constraintWidget2;
          ConstraintAnchor constraintAnchor2;
          ConstraintAnchor constraintAnchor1 = constraintWidget.getAnchor(ConstraintAnchor.Type.LEFT);
          if (constraintAnchor1 == null) {
            constraintAnchor1 = null;
          } else {
            constraintAnchor1 = constraintAnchor1.getTarget();
          } 
          if (constraintAnchor1 == null) {
            constraintAnchor1 = null;
          } else {
            constraintWidget2 = constraintAnchor1.getOwner();
          } 
          if (constraintWidget2 == getParent())
            break; 
          if (constraintWidget2 == null) {
            constraintAnchor2 = null;
          } else {
            constraintAnchor2 = constraintWidget2.getAnchor(ConstraintAnchor.Type.RIGHT).getTarget();
          } 
          if (constraintAnchor2 != null && constraintAnchor2.getOwner() != constraintWidget) {
            constraintWidget1 = constraintWidget;
            continue;
          } 
          constraintWidget = constraintWidget2;
          continue;
        } 
        constraintWidget = constraintWidget1;
        break;
      } 
    } 
    return constraintWidget;
  }
  
  public int getHorizontalChainStyle() {
    return this.mHorizontalChainStyle;
  }
  
  public DimensionBehaviour getHorizontalDimensionBehaviour() {
    return this.mListDimensionBehaviors[0];
  }
  
  public int getHorizontalMargin() {
    ConstraintAnchor constraintAnchor = this.mLeft;
    int i = 0;
    if (constraintAnchor != null)
      i = 0 + constraintAnchor.mMargin; 
    constraintAnchor = this.mRight;
    int j = i;
    if (constraintAnchor != null)
      j = i + constraintAnchor.mMargin; 
    return j;
  }
  
  public int getLastHorizontalMeasureSpec() {
    return this.mLastHorizontalMeasureSpec;
  }
  
  public int getLastVerticalMeasureSpec() {
    return this.mLastVerticalMeasureSpec;
  }
  
  public int getLeft() {
    return getX();
  }
  
  public int getLength(int paramInt) {
    return (paramInt == 0) ? getWidth() : ((paramInt == 1) ? getHeight() : 0);
  }
  
  public int getMaxHeight() {
    return this.mMaxDimension[1];
  }
  
  public int getMaxWidth() {
    return this.mMaxDimension[0];
  }
  
  public int getMinHeight() {
    return this.mMinHeight;
  }
  
  public int getMinWidth() {
    return this.mMinWidth;
  }
  
  public ConstraintWidget getNextChainMember(int paramInt) {
    if (paramInt == 0) {
      if (this.mRight.mTarget != null) {
        ConstraintAnchor constraintAnchor2 = this.mRight.mTarget.mTarget;
        ConstraintAnchor constraintAnchor1 = this.mRight;
        if (constraintAnchor2 == constraintAnchor1)
          return constraintAnchor1.mTarget.mOwner; 
      } 
    } else if (paramInt == 1 && this.mBottom.mTarget != null) {
      ConstraintAnchor constraintAnchor1 = this.mBottom.mTarget.mTarget;
      ConstraintAnchor constraintAnchor2 = this.mBottom;
      if (constraintAnchor1 == constraintAnchor2)
        return constraintAnchor2.mTarget.mOwner; 
    } 
    return null;
  }
  
  public int getOptimizerWrapHeight() {
    int i = this.mHeight;
    int j = i;
    if (this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
      if (this.mMatchConstraintDefaultHeight == 1) {
        i = Math.max(this.mMatchConstraintMinHeight, i);
      } else {
        i = this.mMatchConstraintMinHeight;
        if (i > 0) {
          this.mHeight = i;
        } else {
          i = 0;
        } 
      } 
      int k = this.mMatchConstraintMaxHeight;
      j = i;
      if (k > 0) {
        j = i;
        if (k < i)
          j = k; 
      } 
    } 
    return j;
  }
  
  public int getOptimizerWrapWidth() {
    int i = this.mWidth;
    int j = i;
    if (this.mListDimensionBehaviors[0] == DimensionBehaviour.MATCH_CONSTRAINT) {
      if (this.mMatchConstraintDefaultWidth == 1) {
        i = Math.max(this.mMatchConstraintMinWidth, i);
      } else {
        i = this.mMatchConstraintMinWidth;
        if (i > 0) {
          this.mWidth = i;
        } else {
          i = 0;
        } 
      } 
      int k = this.mMatchConstraintMaxWidth;
      j = i;
      if (k > 0) {
        j = i;
        if (k < i)
          j = k; 
      } 
    } 
    return j;
  }
  
  public ConstraintWidget getParent() {
    return this.mParent;
  }
  
  public ConstraintWidget getPreviousChainMember(int paramInt) {
    if (paramInt == 0) {
      if (this.mLeft.mTarget != null) {
        ConstraintAnchor constraintAnchor1 = this.mLeft.mTarget.mTarget;
        ConstraintAnchor constraintAnchor2 = this.mLeft;
        if (constraintAnchor1 == constraintAnchor2)
          return constraintAnchor2.mTarget.mOwner; 
      } 
    } else if (paramInt == 1 && this.mTop.mTarget != null) {
      ConstraintAnchor constraintAnchor2 = this.mTop.mTarget.mTarget;
      ConstraintAnchor constraintAnchor1 = this.mTop;
      if (constraintAnchor2 == constraintAnchor1)
        return constraintAnchor1.mTarget.mOwner; 
    } 
    return null;
  }
  
  int getRelativePositioning(int paramInt) {
    return (paramInt == 0) ? this.mRelX : ((paramInt == 1) ? this.mRelY : 0);
  }
  
  public int getRight() {
    return getX() + this.mWidth;
  }
  
  protected int getRootX() {
    return this.mX + this.mOffsetX;
  }
  
  protected int getRootY() {
    return this.mY + this.mOffsetY;
  }
  
  public WidgetRun getRun(int paramInt) {
    return (WidgetRun)((paramInt == 0) ? this.horizontalRun : ((paramInt == 1) ? this.verticalRun : null));
  }
  
  public int getTop() {
    return getY();
  }
  
  public String getType() {
    return this.mType;
  }
  
  public float getVerticalBiasPercent() {
    return this.mVerticalBiasPercent;
  }
  
  public ConstraintWidget getVerticalChainControlWidget() {
    boolean bool = isInVerticalChain();
    ConstraintWidget constraintWidget = null;
    if (bool) {
      constraintWidget = this;
      ConstraintWidget constraintWidget1 = null;
      while (true) {
        if (constraintWidget1 == null && constraintWidget != null) {
          ConstraintWidget constraintWidget2;
          ConstraintAnchor constraintAnchor2;
          ConstraintAnchor constraintAnchor1 = constraintWidget.getAnchor(ConstraintAnchor.Type.TOP);
          if (constraintAnchor1 == null) {
            constraintAnchor1 = null;
          } else {
            constraintAnchor1 = constraintAnchor1.getTarget();
          } 
          if (constraintAnchor1 == null) {
            constraintAnchor1 = null;
          } else {
            constraintWidget2 = constraintAnchor1.getOwner();
          } 
          if (constraintWidget2 == getParent())
            break; 
          if (constraintWidget2 == null) {
            constraintAnchor2 = null;
          } else {
            constraintAnchor2 = constraintWidget2.getAnchor(ConstraintAnchor.Type.BOTTOM).getTarget();
          } 
          if (constraintAnchor2 != null && constraintAnchor2.getOwner() != constraintWidget) {
            constraintWidget1 = constraintWidget;
            continue;
          } 
          constraintWidget = constraintWidget2;
          continue;
        } 
        constraintWidget = constraintWidget1;
        break;
      } 
    } 
    return constraintWidget;
  }
  
  public int getVerticalChainStyle() {
    return this.mVerticalChainStyle;
  }
  
  public DimensionBehaviour getVerticalDimensionBehaviour() {
    return this.mListDimensionBehaviors[1];
  }
  
  public int getVerticalMargin() {
    ConstraintAnchor constraintAnchor = this.mLeft;
    int i = 0;
    if (constraintAnchor != null)
      i = 0 + this.mTop.mMargin; 
    int j = i;
    if (this.mRight != null)
      j = i + this.mBottom.mMargin; 
    return j;
  }
  
  public int getVisibility() {
    return this.mVisibility;
  }
  
  public int getWidth() {
    return (this.mVisibility == 8) ? 0 : this.mWidth;
  }
  
  public int getX() {
    ConstraintWidget constraintWidget = this.mParent;
    return (constraintWidget != null && constraintWidget instanceof ConstraintWidgetContainer) ? (((ConstraintWidgetContainer)constraintWidget).mPaddingLeft + this.mX) : this.mX;
  }
  
  public int getY() {
    ConstraintWidget constraintWidget = this.mParent;
    return (constraintWidget != null && constraintWidget instanceof ConstraintWidgetContainer) ? (((ConstraintWidgetContainer)constraintWidget).mPaddingTop + this.mY) : this.mY;
  }
  
  public boolean hasBaseline() {
    return this.hasBaseline;
  }
  
  public boolean hasDanglingDimension(int paramInt) {
    byte b1;
    byte b2;
    boolean bool1 = true;
    boolean bool2 = true;
    if (paramInt == 0) {
      if (this.mLeft.mTarget != null) {
        paramInt = 1;
      } else {
        paramInt = 0;
      } 
      if (this.mRight.mTarget != null) {
        b1 = 1;
      } else {
        b1 = 0;
      } 
      if (paramInt + b1 < 2) {
        bool1 = bool2;
      } else {
        bool1 = false;
      } 
      return bool1;
    } 
    if (this.mTop.mTarget != null) {
      paramInt = 1;
    } else {
      paramInt = 0;
    } 
    if (this.mBottom.mTarget != null) {
      b1 = 1;
    } else {
      b1 = 0;
    } 
    if (this.mBaseline.mTarget != null) {
      b2 = 1;
    } else {
      b2 = 0;
    } 
    if (paramInt + b1 + b2 >= 2)
      bool1 = false; 
    return bool1;
  }
  
  public boolean hasDependencies() {
    int i = this.mAnchors.size();
    for (byte b = 0; b < i; b++) {
      if (((ConstraintAnchor)this.mAnchors.get(b)).hasDependents())
        return true; 
    } 
    return false;
  }
  
  public void immediateConnect(ConstraintAnchor.Type paramType1, ConstraintWidget paramConstraintWidget, ConstraintAnchor.Type paramType2, int paramInt1, int paramInt2) {
    getAnchor(paramType1).connect(paramConstraintWidget.getAnchor(paramType2), paramInt1, paramInt2, true);
  }
  
  public boolean isHeightWrapContent() {
    return this.mIsHeightWrapContent;
  }
  
  public boolean isInHorizontalChain() {
    return ((this.mLeft.mTarget != null && this.mLeft.mTarget.mTarget == this.mLeft) || (this.mRight.mTarget != null && this.mRight.mTarget.mTarget == this.mRight));
  }
  
  public boolean isInPlaceholder() {
    return this.inPlaceholder;
  }
  
  public boolean isInVerticalChain() {
    return ((this.mTop.mTarget != null && this.mTop.mTarget.mTarget == this.mTop) || (this.mBottom.mTarget != null && this.mBottom.mTarget.mTarget == this.mBottom));
  }
  
  public boolean isInVirtualLayout() {
    return this.mInVirtuaLayout;
  }
  
  public boolean isMeasureRequested() {
    boolean bool;
    if (this.mMeasureRequested && this.mVisibility != 8) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isResolvedHorizontally() {
    return (this.resolvedHorizontal || (this.mLeft.hasFinalValue() && this.mRight.hasFinalValue()));
  }
  
  public boolean isResolvedVertically() {
    return (this.resolvedVertical || (this.mTop.hasFinalValue() && this.mBottom.hasFinalValue()));
  }
  
  public boolean isRoot() {
    boolean bool;
    if (this.mParent == null) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isSpreadHeight() {
    int i = this.mMatchConstraintDefaultHeight;
    boolean bool = true;
    if (i != 0 || this.mDimensionRatio != 0.0F || this.mMatchConstraintMinHeight != 0 || this.mMatchConstraintMaxHeight != 0 || this.mListDimensionBehaviors[1] != DimensionBehaviour.MATCH_CONSTRAINT)
      bool = false; 
    return bool;
  }
  
  public boolean isSpreadWidth() {
    int i = this.mMatchConstraintDefaultWidth;
    boolean bool2 = false;
    boolean bool1 = bool2;
    if (i == 0) {
      bool1 = bool2;
      if (this.mDimensionRatio == 0.0F) {
        bool1 = bool2;
        if (this.mMatchConstraintMinWidth == 0) {
          bool1 = bool2;
          if (this.mMatchConstraintMaxWidth == 0) {
            bool1 = bool2;
            if (this.mListDimensionBehaviors[0] == DimensionBehaviour.MATCH_CONSTRAINT)
              bool1 = true; 
          } 
        } 
      } 
    } 
    return bool1;
  }
  
  public boolean isWidthWrapContent() {
    return this.mIsWidthWrapContent;
  }
  
  public boolean oppositeDimensionDependsOn(int paramInt) {
    boolean bool1;
    boolean bool2 = true;
    if (paramInt == 0) {
      bool1 = true;
    } else {
      bool1 = false;
    } 
    DimensionBehaviour[] arrayOfDimensionBehaviour = this.mListDimensionBehaviors;
    DimensionBehaviour dimensionBehaviour1 = arrayOfDimensionBehaviour[paramInt];
    DimensionBehaviour dimensionBehaviour2 = arrayOfDimensionBehaviour[bool1];
    if (dimensionBehaviour1 != DimensionBehaviour.MATCH_CONSTRAINT || dimensionBehaviour2 != DimensionBehaviour.MATCH_CONSTRAINT)
      bool2 = false; 
    return bool2;
  }
  
  public boolean oppositeDimensionsTied() {
    DimensionBehaviour[] arrayOfDimensionBehaviour = this.mListDimensionBehaviors;
    boolean bool2 = false;
    boolean bool1 = bool2;
    if (arrayOfDimensionBehaviour[0] == DimensionBehaviour.MATCH_CONSTRAINT) {
      bool1 = bool2;
      if (this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT)
        bool1 = true; 
    } 
    return bool1;
  }
  
  public void reset() {
    this.mLeft.reset();
    this.mTop.reset();
    this.mRight.reset();
    this.mBottom.reset();
    this.mBaseline.reset();
    this.mCenterX.reset();
    this.mCenterY.reset();
    this.mCenter.reset();
    this.mParent = null;
    this.mCircleConstraintAngle = 0.0F;
    this.mWidth = 0;
    this.mHeight = 0;
    this.mDimensionRatio = 0.0F;
    this.mDimensionRatioSide = -1;
    this.mX = 0;
    this.mY = 0;
    this.mOffsetX = 0;
    this.mOffsetY = 0;
    this.mBaselineDistance = 0;
    this.mMinWidth = 0;
    this.mMinHeight = 0;
    float f = DEFAULT_BIAS;
    this.mHorizontalBiasPercent = f;
    this.mVerticalBiasPercent = f;
    this.mListDimensionBehaviors[0] = DimensionBehaviour.FIXED;
    this.mListDimensionBehaviors[1] = DimensionBehaviour.FIXED;
    this.mCompanionWidget = null;
    this.mContainerItemSkip = 0;
    this.mVisibility = 0;
    this.mType = null;
    this.mHorizontalWrapVisited = false;
    this.mVerticalWrapVisited = false;
    this.mHorizontalChainStyle = 0;
    this.mVerticalChainStyle = 0;
    this.mHorizontalChainFixedPosition = false;
    this.mVerticalChainFixedPosition = false;
    float[] arrayOfFloat = this.mWeight;
    arrayOfFloat[0] = -1.0F;
    arrayOfFloat[1] = -1.0F;
    this.mHorizontalResolution = -1;
    this.mVerticalResolution = -1;
    int[] arrayOfInt = this.mMaxDimension;
    arrayOfInt[0] = Integer.MAX_VALUE;
    arrayOfInt[1] = Integer.MAX_VALUE;
    this.mMatchConstraintDefaultWidth = 0;
    this.mMatchConstraintDefaultHeight = 0;
    this.mMatchConstraintPercentWidth = 1.0F;
    this.mMatchConstraintPercentHeight = 1.0F;
    this.mMatchConstraintMaxWidth = Integer.MAX_VALUE;
    this.mMatchConstraintMaxHeight = Integer.MAX_VALUE;
    this.mMatchConstraintMinWidth = 0;
    this.mMatchConstraintMinHeight = 0;
    this.mResolvedHasRatio = false;
    this.mResolvedDimensionRatioSide = -1;
    this.mResolvedDimensionRatio = 1.0F;
    this.mGroupsToSolver = false;
    boolean[] arrayOfBoolean = this.isTerminalWidget;
    arrayOfBoolean[0] = true;
    arrayOfBoolean[1] = true;
    this.mInVirtuaLayout = false;
    arrayOfBoolean = this.mIsInBarrier;
    arrayOfBoolean[0] = false;
    arrayOfBoolean[1] = false;
    this.mMeasureRequested = true;
  }
  
  public void resetAllConstraints() {
    resetAnchors();
    setVerticalBiasPercent(DEFAULT_BIAS);
    setHorizontalBiasPercent(DEFAULT_BIAS);
  }
  
  public void resetAnchor(ConstraintAnchor paramConstraintAnchor) {
    if (getParent() != null && getParent() instanceof ConstraintWidgetContainer && ((ConstraintWidgetContainer)getParent()).handlesInternalConstraints())
      return; 
    ConstraintAnchor constraintAnchor1 = getAnchor(ConstraintAnchor.Type.LEFT);
    ConstraintAnchor constraintAnchor5 = getAnchor(ConstraintAnchor.Type.RIGHT);
    ConstraintAnchor constraintAnchor3 = getAnchor(ConstraintAnchor.Type.TOP);
    ConstraintAnchor constraintAnchor7 = getAnchor(ConstraintAnchor.Type.BOTTOM);
    ConstraintAnchor constraintAnchor4 = getAnchor(ConstraintAnchor.Type.CENTER);
    ConstraintAnchor constraintAnchor2 = getAnchor(ConstraintAnchor.Type.CENTER_X);
    ConstraintAnchor constraintAnchor6 = getAnchor(ConstraintAnchor.Type.CENTER_Y);
    if (paramConstraintAnchor == constraintAnchor4) {
      if (constraintAnchor1.isConnected() && constraintAnchor5.isConnected() && constraintAnchor1.getTarget() == constraintAnchor5.getTarget()) {
        constraintAnchor1.reset();
        constraintAnchor5.reset();
      } 
      if (constraintAnchor3.isConnected() && constraintAnchor7.isConnected() && constraintAnchor3.getTarget() == constraintAnchor7.getTarget()) {
        constraintAnchor3.reset();
        constraintAnchor7.reset();
      } 
      this.mHorizontalBiasPercent = 0.5F;
      this.mVerticalBiasPercent = 0.5F;
    } else if (paramConstraintAnchor == constraintAnchor2) {
      if (constraintAnchor1.isConnected() && constraintAnchor5.isConnected() && constraintAnchor1.getTarget().getOwner() == constraintAnchor5.getTarget().getOwner()) {
        constraintAnchor1.reset();
        constraintAnchor5.reset();
      } 
      this.mHorizontalBiasPercent = 0.5F;
    } else if (paramConstraintAnchor == constraintAnchor6) {
      if (constraintAnchor3.isConnected() && constraintAnchor7.isConnected() && constraintAnchor3.getTarget().getOwner() == constraintAnchor7.getTarget().getOwner()) {
        constraintAnchor3.reset();
        constraintAnchor7.reset();
      } 
      this.mVerticalBiasPercent = 0.5F;
    } else if (paramConstraintAnchor == constraintAnchor1 || paramConstraintAnchor == constraintAnchor5) {
      if (constraintAnchor1.isConnected() && constraintAnchor1.getTarget() == constraintAnchor5.getTarget())
        constraintAnchor4.reset(); 
    } else if ((paramConstraintAnchor == constraintAnchor3 || paramConstraintAnchor == constraintAnchor7) && constraintAnchor3.isConnected() && constraintAnchor3.getTarget() == constraintAnchor7.getTarget()) {
      constraintAnchor4.reset();
    } 
    paramConstraintAnchor.reset();
  }
  
  public void resetAnchors() {
    ConstraintWidget constraintWidget = getParent();
    if (constraintWidget != null && constraintWidget instanceof ConstraintWidgetContainer && ((ConstraintWidgetContainer)getParent()).handlesInternalConstraints())
      return; 
    byte b = 0;
    int i = this.mAnchors.size();
    while (b < i) {
      ((ConstraintAnchor)this.mAnchors.get(b)).reset();
      b++;
    } 
  }
  
  public void resetFinalResolution() {
    byte b = 0;
    this.resolvedHorizontal = false;
    this.resolvedVertical = false;
    int i = this.mAnchors.size();
    while (b < i) {
      ((ConstraintAnchor)this.mAnchors.get(b)).resetFinalResolution();
      b++;
    } 
  }
  
  public void resetSolverVariables(Cache paramCache) {
    this.mLeft.resetSolverVariable(paramCache);
    this.mTop.resetSolverVariable(paramCache);
    this.mRight.resetSolverVariable(paramCache);
    this.mBottom.resetSolverVariable(paramCache);
    this.mBaseline.resetSolverVariable(paramCache);
    this.mCenter.resetSolverVariable(paramCache);
    this.mCenterX.resetSolverVariable(paramCache);
    this.mCenterY.resetSolverVariable(paramCache);
  }
  
  public void setBaselineDistance(int paramInt) {
    boolean bool;
    this.mBaselineDistance = paramInt;
    if (paramInt > 0) {
      bool = true;
    } else {
      bool = false;
    } 
    this.hasBaseline = bool;
  }
  
  public void setCompanionWidget(Object paramObject) {
    this.mCompanionWidget = paramObject;
  }
  
  public void setContainerItemSkip(int paramInt) {
    if (paramInt >= 0) {
      this.mContainerItemSkip = paramInt;
    } else {
      this.mContainerItemSkip = 0;
    } 
  }
  
  public void setDebugName(String paramString) {
    this.mDebugName = paramString;
  }
  
  public void setDebugSolverName(LinearSystem paramLinearSystem, String paramString) {
    this.mDebugName = paramString;
    SolverVariable solverVariable5 = paramLinearSystem.createObjectVariable(this.mLeft);
    SolverVariable solverVariable4 = paramLinearSystem.createObjectVariable(this.mTop);
    SolverVariable solverVariable3 = paramLinearSystem.createObjectVariable(this.mRight);
    SolverVariable solverVariable2 = paramLinearSystem.createObjectVariable(this.mBottom);
    StringBuilder stringBuilder4 = new StringBuilder();
    stringBuilder4.append(paramString);
    stringBuilder4.append(".left");
    solverVariable5.setName(stringBuilder4.toString());
    stringBuilder4 = new StringBuilder();
    stringBuilder4.append(paramString);
    stringBuilder4.append(".top");
    solverVariable4.setName(stringBuilder4.toString());
    StringBuilder stringBuilder3 = new StringBuilder();
    stringBuilder3.append(paramString);
    stringBuilder3.append(".right");
    solverVariable3.setName(stringBuilder3.toString());
    StringBuilder stringBuilder2 = new StringBuilder();
    stringBuilder2.append(paramString);
    stringBuilder2.append(".bottom");
    solverVariable2.setName(stringBuilder2.toString());
    SolverVariable solverVariable1 = paramLinearSystem.createObjectVariable(this.mBaseline);
    StringBuilder stringBuilder1 = new StringBuilder();
    stringBuilder1.append(paramString);
    stringBuilder1.append(".baseline");
    solverVariable1.setName(stringBuilder1.toString());
  }
  
  public void setDimension(int paramInt1, int paramInt2) {
    this.mWidth = paramInt1;
    int i = this.mMinWidth;
    if (paramInt1 < i)
      this.mWidth = i; 
    this.mHeight = paramInt2;
    paramInt1 = this.mMinHeight;
    if (paramInt2 < paramInt1)
      this.mHeight = paramInt1; 
  }
  
  public void setDimensionRatio(float paramFloat, int paramInt) {
    this.mDimensionRatio = paramFloat;
    this.mDimensionRatioSide = paramInt;
  }
  
  public void setDimensionRatio(String paramString) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 261
    //   4: aload_1
    //   5: invokevirtual length : ()I
    //   8: ifne -> 14
    //   11: goto -> 261
    //   14: iconst_m1
    //   15: istore #6
    //   17: aload_1
    //   18: invokevirtual length : ()I
    //   21: istore #8
    //   23: aload_1
    //   24: bipush #44
    //   26: invokevirtual indexOf : (I)I
    //   29: istore #9
    //   31: iconst_0
    //   32: istore #7
    //   34: iload #6
    //   36: istore #4
    //   38: iload #7
    //   40: istore #5
    //   42: iload #9
    //   44: ifle -> 114
    //   47: iload #6
    //   49: istore #4
    //   51: iload #7
    //   53: istore #5
    //   55: iload #9
    //   57: iload #8
    //   59: iconst_1
    //   60: isub
    //   61: if_icmpge -> 114
    //   64: aload_1
    //   65: iconst_0
    //   66: iload #9
    //   68: invokevirtual substring : (II)Ljava/lang/String;
    //   71: astore #10
    //   73: aload #10
    //   75: ldc_w 'W'
    //   78: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
    //   81: ifeq -> 90
    //   84: iconst_0
    //   85: istore #4
    //   87: goto -> 108
    //   90: iload #6
    //   92: istore #4
    //   94: aload #10
    //   96: ldc_w 'H'
    //   99: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
    //   102: ifeq -> 108
    //   105: iconst_1
    //   106: istore #4
    //   108: iload #9
    //   110: iconst_1
    //   111: iadd
    //   112: istore #5
    //   114: aload_1
    //   115: bipush #58
    //   117: invokevirtual indexOf : (I)I
    //   120: istore #6
    //   122: iload #6
    //   124: iflt -> 219
    //   127: iload #6
    //   129: iload #8
    //   131: iconst_1
    //   132: isub
    //   133: if_icmpge -> 219
    //   136: aload_1
    //   137: iload #5
    //   139: iload #6
    //   141: invokevirtual substring : (II)Ljava/lang/String;
    //   144: astore #10
    //   146: aload_1
    //   147: iload #6
    //   149: iconst_1
    //   150: iadd
    //   151: invokevirtual substring : (I)Ljava/lang/String;
    //   154: astore_1
    //   155: aload #10
    //   157: invokevirtual length : ()I
    //   160: ifle -> 241
    //   163: aload_1
    //   164: invokevirtual length : ()I
    //   167: ifle -> 241
    //   170: aload #10
    //   172: invokestatic parseFloat : (Ljava/lang/String;)F
    //   175: fstore_2
    //   176: aload_1
    //   177: invokestatic parseFloat : (Ljava/lang/String;)F
    //   180: fstore_3
    //   181: fload_2
    //   182: fconst_0
    //   183: fcmpl
    //   184: ifle -> 241
    //   187: fload_3
    //   188: fconst_0
    //   189: fcmpl
    //   190: ifle -> 241
    //   193: iload #4
    //   195: iconst_1
    //   196: if_icmpne -> 209
    //   199: fload_3
    //   200: fload_2
    //   201: fdiv
    //   202: invokestatic abs : (F)F
    //   205: fstore_2
    //   206: goto -> 243
    //   209: fload_2
    //   210: fload_3
    //   211: fdiv
    //   212: invokestatic abs : (F)F
    //   215: fstore_2
    //   216: goto -> 243
    //   219: aload_1
    //   220: iload #5
    //   222: invokevirtual substring : (I)Ljava/lang/String;
    //   225: astore_1
    //   226: aload_1
    //   227: invokevirtual length : ()I
    //   230: ifle -> 241
    //   233: aload_1
    //   234: invokestatic parseFloat : (Ljava/lang/String;)F
    //   237: fstore_2
    //   238: goto -> 243
    //   241: fconst_0
    //   242: fstore_2
    //   243: fload_2
    //   244: fconst_0
    //   245: fcmpl
    //   246: ifle -> 260
    //   249: aload_0
    //   250: fload_2
    //   251: putfield mDimensionRatio : F
    //   254: aload_0
    //   255: iload #4
    //   257: putfield mDimensionRatioSide : I
    //   260: return
    //   261: aload_0
    //   262: fconst_0
    //   263: putfield mDimensionRatio : F
    //   266: return
    //   267: astore_1
    //   268: goto -> 241
    // Exception table:
    //   from	to	target	type
    //   170	181	267	java/lang/NumberFormatException
    //   199	206	267	java/lang/NumberFormatException
    //   209	216	267	java/lang/NumberFormatException
    //   233	238	267	java/lang/NumberFormatException
  }
  
  public void setFinalBaseline(int paramInt) {
    if (!this.hasBaseline)
      return; 
    int i = paramInt - this.mBaselineDistance;
    int j = this.mHeight;
    this.mY = i;
    this.mTop.setFinalValue(i);
    this.mBottom.setFinalValue(j + i);
    this.mBaseline.setFinalValue(paramInt);
    this.resolvedVertical = true;
  }
  
  public void setFinalFrame(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6) {
    setFrame(paramInt1, paramInt2, paramInt3, paramInt4);
    setBaselineDistance(paramInt5);
    if (paramInt6 == 0) {
      this.resolvedHorizontal = true;
      this.resolvedVertical = false;
    } else if (paramInt6 == 1) {
      this.resolvedHorizontal = false;
      this.resolvedVertical = true;
    } else if (paramInt6 == 2) {
      this.resolvedHorizontal = true;
      this.resolvedVertical = true;
    } else {
      this.resolvedHorizontal = false;
      this.resolvedVertical = false;
    } 
  }
  
  public void setFinalHorizontal(int paramInt1, int paramInt2) {
    this.mLeft.setFinalValue(paramInt1);
    this.mRight.setFinalValue(paramInt2);
    this.mX = paramInt1;
    this.mWidth = paramInt2 - paramInt1;
    this.resolvedHorizontal = true;
  }
  
  public void setFinalLeft(int paramInt) {
    this.mLeft.setFinalValue(paramInt);
    this.mX = paramInt;
  }
  
  public void setFinalTop(int paramInt) {
    this.mTop.setFinalValue(paramInt);
    this.mY = paramInt;
  }
  
  public void setFinalVertical(int paramInt1, int paramInt2) {
    this.mTop.setFinalValue(paramInt1);
    this.mBottom.setFinalValue(paramInt2);
    this.mY = paramInt1;
    this.mHeight = paramInt2 - paramInt1;
    if (this.hasBaseline)
      this.mBaseline.setFinalValue(paramInt1 + this.mBaselineDistance); 
    this.resolvedVertical = true;
  }
  
  public void setFrame(int paramInt1, int paramInt2, int paramInt3) {
    if (paramInt3 == 0) {
      setHorizontalDimension(paramInt1, paramInt2);
    } else if (paramInt3 == 1) {
      setVerticalDimension(paramInt1, paramInt2);
    } 
  }
  
  public void setFrame(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    int i = paramInt3 - paramInt1;
    paramInt3 = paramInt4 - paramInt2;
    this.mX = paramInt1;
    this.mY = paramInt2;
    if (this.mVisibility == 8) {
      this.mWidth = 0;
      this.mHeight = 0;
      return;
    } 
    paramInt1 = i;
    if (this.mListDimensionBehaviors[0] == DimensionBehaviour.FIXED) {
      paramInt2 = this.mWidth;
      paramInt1 = i;
      if (i < paramInt2)
        paramInt1 = paramInt2; 
    } 
    paramInt2 = paramInt3;
    if (this.mListDimensionBehaviors[1] == DimensionBehaviour.FIXED) {
      paramInt4 = this.mHeight;
      paramInt2 = paramInt3;
      if (paramInt3 < paramInt4)
        paramInt2 = paramInt4; 
    } 
    this.mWidth = paramInt1;
    this.mHeight = paramInt2;
    paramInt3 = this.mMinHeight;
    if (paramInt2 < paramInt3)
      this.mHeight = paramInt3; 
    paramInt2 = this.mMinWidth;
    if (paramInt1 < paramInt2)
      this.mWidth = paramInt2; 
  }
  
  public void setGoneMargin(ConstraintAnchor.Type paramType, int paramInt) {
    int i = null.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[paramType.ordinal()];
    if (i != 1) {
      if (i != 2) {
        if (i != 3) {
          if (i == 4)
            this.mBottom.mGoneMargin = paramInt; 
        } else {
          this.mRight.mGoneMargin = paramInt;
        } 
      } else {
        this.mTop.mGoneMargin = paramInt;
      } 
    } else {
      this.mLeft.mGoneMargin = paramInt;
    } 
  }
  
  public void setHasBaseline(boolean paramBoolean) {
    this.hasBaseline = paramBoolean;
  }
  
  public void setHeight(int paramInt) {
    this.mHeight = paramInt;
    int i = this.mMinHeight;
    if (paramInt < i)
      this.mHeight = i; 
  }
  
  public void setHeightWrapContent(boolean paramBoolean) {
    this.mIsHeightWrapContent = paramBoolean;
  }
  
  public void setHorizontalBiasPercent(float paramFloat) {
    this.mHorizontalBiasPercent = paramFloat;
  }
  
  public void setHorizontalChainStyle(int paramInt) {
    this.mHorizontalChainStyle = paramInt;
  }
  
  public void setHorizontalDimension(int paramInt1, int paramInt2) {
    this.mX = paramInt1;
    paramInt2 -= paramInt1;
    this.mWidth = paramInt2;
    paramInt1 = this.mMinWidth;
    if (paramInt2 < paramInt1)
      this.mWidth = paramInt1; 
  }
  
  public void setHorizontalDimensionBehaviour(DimensionBehaviour paramDimensionBehaviour) {
    this.mListDimensionBehaviors[0] = paramDimensionBehaviour;
  }
  
  public void setHorizontalMatchStyle(int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
    this.mMatchConstraintDefaultWidth = paramInt1;
    this.mMatchConstraintMinWidth = paramInt2;
    paramInt2 = paramInt3;
    if (paramInt3 == Integer.MAX_VALUE)
      paramInt2 = 0; 
    this.mMatchConstraintMaxWidth = paramInt2;
    this.mMatchConstraintPercentWidth = paramFloat;
    if (paramFloat > 0.0F && paramFloat < 1.0F && paramInt1 == 0)
      this.mMatchConstraintDefaultWidth = 2; 
  }
  
  public void setHorizontalWeight(float paramFloat) {
    this.mWeight[0] = paramFloat;
  }
  
  protected void setInBarrier(int paramInt, boolean paramBoolean) {
    this.mIsInBarrier[paramInt] = paramBoolean;
  }
  
  public void setInPlaceholder(boolean paramBoolean) {
    this.inPlaceholder = paramBoolean;
  }
  
  public void setInVirtualLayout(boolean paramBoolean) {
    this.mInVirtuaLayout = paramBoolean;
  }
  
  public void setLastMeasureSpec(int paramInt1, int paramInt2) {
    this.mLastHorizontalMeasureSpec = paramInt1;
    this.mLastVerticalMeasureSpec = paramInt2;
    setMeasureRequested(false);
  }
  
  public void setLength(int paramInt1, int paramInt2) {
    if (paramInt2 == 0) {
      setWidth(paramInt1);
    } else if (paramInt2 == 1) {
      setHeight(paramInt1);
    } 
  }
  
  public void setMaxHeight(int paramInt) {
    this.mMaxDimension[1] = paramInt;
  }
  
  public void setMaxWidth(int paramInt) {
    this.mMaxDimension[0] = paramInt;
  }
  
  public void setMeasureRequested(boolean paramBoolean) {
    this.mMeasureRequested = paramBoolean;
  }
  
  public void setMinHeight(int paramInt) {
    if (paramInt < 0) {
      this.mMinHeight = 0;
    } else {
      this.mMinHeight = paramInt;
    } 
  }
  
  public void setMinWidth(int paramInt) {
    if (paramInt < 0) {
      this.mMinWidth = 0;
    } else {
      this.mMinWidth = paramInt;
    } 
  }
  
  public void setOffset(int paramInt1, int paramInt2) {
    this.mOffsetX = paramInt1;
    this.mOffsetY = paramInt2;
  }
  
  public void setOrigin(int paramInt1, int paramInt2) {
    this.mX = paramInt1;
    this.mY = paramInt2;
  }
  
  public void setParent(ConstraintWidget paramConstraintWidget) {
    this.mParent = paramConstraintWidget;
  }
  
  void setRelativePositioning(int paramInt1, int paramInt2) {
    if (paramInt2 == 0) {
      this.mRelX = paramInt1;
    } else if (paramInt2 == 1) {
      this.mRelY = paramInt1;
    } 
  }
  
  public void setType(String paramString) {
    this.mType = paramString;
  }
  
  public void setVerticalBiasPercent(float paramFloat) {
    this.mVerticalBiasPercent = paramFloat;
  }
  
  public void setVerticalChainStyle(int paramInt) {
    this.mVerticalChainStyle = paramInt;
  }
  
  public void setVerticalDimension(int paramInt1, int paramInt2) {
    this.mY = paramInt1;
    paramInt2 -= paramInt1;
    this.mHeight = paramInt2;
    paramInt1 = this.mMinHeight;
    if (paramInt2 < paramInt1)
      this.mHeight = paramInt1; 
  }
  
  public void setVerticalDimensionBehaviour(DimensionBehaviour paramDimensionBehaviour) {
    this.mListDimensionBehaviors[1] = paramDimensionBehaviour;
  }
  
  public void setVerticalMatchStyle(int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
    this.mMatchConstraintDefaultHeight = paramInt1;
    this.mMatchConstraintMinHeight = paramInt2;
    paramInt2 = paramInt3;
    if (paramInt3 == Integer.MAX_VALUE)
      paramInt2 = 0; 
    this.mMatchConstraintMaxHeight = paramInt2;
    this.mMatchConstraintPercentHeight = paramFloat;
    if (paramFloat > 0.0F && paramFloat < 1.0F && paramInt1 == 0)
      this.mMatchConstraintDefaultHeight = 2; 
  }
  
  public void setVerticalWeight(float paramFloat) {
    this.mWeight[1] = paramFloat;
  }
  
  public void setVisibility(int paramInt) {
    this.mVisibility = paramInt;
  }
  
  public void setWidth(int paramInt) {
    this.mWidth = paramInt;
    int i = this.mMinWidth;
    if (paramInt < i)
      this.mWidth = i; 
  }
  
  public void setWidthWrapContent(boolean paramBoolean) {
    this.mIsWidthWrapContent = paramBoolean;
  }
  
  public void setX(int paramInt) {
    this.mX = paramInt;
  }
  
  public void setY(int paramInt) {
    this.mY = paramInt;
  }
  
  public void setupDimensionRatio(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4) {
    if (this.mResolvedDimensionRatioSide == -1)
      if (paramBoolean3 && !paramBoolean4) {
        this.mResolvedDimensionRatioSide = 0;
      } else if (!paramBoolean3 && paramBoolean4) {
        this.mResolvedDimensionRatioSide = 1;
        if (this.mDimensionRatioSide == -1)
          this.mResolvedDimensionRatio = 1.0F / this.mResolvedDimensionRatio; 
      }  
    if (this.mResolvedDimensionRatioSide == 0 && (!this.mTop.isConnected() || !this.mBottom.isConnected())) {
      this.mResolvedDimensionRatioSide = 1;
    } else if (this.mResolvedDimensionRatioSide == 1 && (!this.mLeft.isConnected() || !this.mRight.isConnected())) {
      this.mResolvedDimensionRatioSide = 0;
    } 
    if (this.mResolvedDimensionRatioSide == -1 && (!this.mTop.isConnected() || !this.mBottom.isConnected() || !this.mLeft.isConnected() || !this.mRight.isConnected()))
      if (this.mTop.isConnected() && this.mBottom.isConnected()) {
        this.mResolvedDimensionRatioSide = 0;
      } else if (this.mLeft.isConnected() && this.mRight.isConnected()) {
        this.mResolvedDimensionRatio = 1.0F / this.mResolvedDimensionRatio;
        this.mResolvedDimensionRatioSide = 1;
      }  
    if (this.mResolvedDimensionRatioSide == -1) {
      int i = this.mMatchConstraintMinWidth;
      if (i > 0 && this.mMatchConstraintMinHeight == 0) {
        this.mResolvedDimensionRatioSide = 0;
      } else if (i == 0 && this.mMatchConstraintMinHeight > 0) {
        this.mResolvedDimensionRatio = 1.0F / this.mResolvedDimensionRatio;
        this.mResolvedDimensionRatioSide = 1;
      } 
    } 
  }
  
  public String toString() {
    StringBuilder stringBuilder = new StringBuilder();
    String str1 = this.mType;
    String str2 = "";
    if (str1 != null) {
      StringBuilder stringBuilder1 = new StringBuilder();
      stringBuilder1.append("type: ");
      stringBuilder1.append(this.mType);
      stringBuilder1.append(" ");
      String str = stringBuilder1.toString();
    } else {
      str1 = "";
    } 
    stringBuilder.append(str1);
    str1 = str2;
    if (this.mDebugName != null) {
      StringBuilder stringBuilder1 = new StringBuilder();
      stringBuilder1.append("id: ");
      stringBuilder1.append(this.mDebugName);
      stringBuilder1.append(" ");
      str1 = stringBuilder1.toString();
    } 
    stringBuilder.append(str1);
    stringBuilder.append("(");
    stringBuilder.append(this.mX);
    stringBuilder.append(", ");
    stringBuilder.append(this.mY);
    stringBuilder.append(") - (");
    stringBuilder.append(this.mWidth);
    stringBuilder.append(" x ");
    stringBuilder.append(this.mHeight);
    stringBuilder.append(")");
    return stringBuilder.toString();
  }
  
  public void updateFromRuns(boolean paramBoolean1, boolean paramBoolean2) {
    // Byte code:
    //   0: iload_1
    //   1: aload_0
    //   2: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   5: invokevirtual isResolved : ()Z
    //   8: iand
    //   9: istore #9
    //   11: iload_2
    //   12: aload_0
    //   13: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   16: invokevirtual isResolved : ()Z
    //   19: iand
    //   20: istore #8
    //   22: aload_0
    //   23: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   26: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   29: getfield value : I
    //   32: istore #5
    //   34: aload_0
    //   35: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   38: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   41: getfield value : I
    //   44: istore_3
    //   45: aload_0
    //   46: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   49: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   52: getfield value : I
    //   55: istore #6
    //   57: aload_0
    //   58: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   61: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   64: getfield value : I
    //   67: istore #7
    //   69: iload #6
    //   71: iload #5
    //   73: isub
    //   74: iflt -> 146
    //   77: iload #7
    //   79: iload_3
    //   80: isub
    //   81: iflt -> 146
    //   84: iload #5
    //   86: ldc_w -2147483648
    //   89: if_icmpeq -> 146
    //   92: iload #5
    //   94: ldc 2147483647
    //   96: if_icmpeq -> 146
    //   99: iload_3
    //   100: ldc_w -2147483648
    //   103: if_icmpeq -> 146
    //   106: iload_3
    //   107: ldc 2147483647
    //   109: if_icmpeq -> 146
    //   112: iload #6
    //   114: ldc_w -2147483648
    //   117: if_icmpeq -> 146
    //   120: iload #6
    //   122: ldc 2147483647
    //   124: if_icmpeq -> 146
    //   127: iload #7
    //   129: ldc_w -2147483648
    //   132: if_icmpeq -> 146
    //   135: iload #7
    //   137: istore #4
    //   139: iload #7
    //   141: ldc 2147483647
    //   143: if_icmpne -> 168
    //   146: iconst_0
    //   147: istore #7
    //   149: iconst_0
    //   150: istore #5
    //   152: iload #5
    //   154: istore_3
    //   155: iload_3
    //   156: istore #4
    //   158: iload_3
    //   159: istore #6
    //   161: iload #5
    //   163: istore_3
    //   164: iload #7
    //   166: istore #5
    //   168: iload #6
    //   170: iload #5
    //   172: isub
    //   173: istore #6
    //   175: iload #4
    //   177: iload_3
    //   178: isub
    //   179: istore #4
    //   181: iload #9
    //   183: ifeq -> 192
    //   186: aload_0
    //   187: iload #5
    //   189: putfield mX : I
    //   192: iload #8
    //   194: ifeq -> 202
    //   197: aload_0
    //   198: iload_3
    //   199: putfield mY : I
    //   202: aload_0
    //   203: getfield mVisibility : I
    //   206: bipush #8
    //   208: if_icmpne -> 222
    //   211: aload_0
    //   212: iconst_0
    //   213: putfield mWidth : I
    //   216: aload_0
    //   217: iconst_0
    //   218: putfield mHeight : I
    //   221: return
    //   222: iload #9
    //   224: ifeq -> 284
    //   227: iload #6
    //   229: istore_3
    //   230: aload_0
    //   231: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   234: iconst_0
    //   235: aaload
    //   236: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.FIXED : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   239: if_acmpne -> 261
    //   242: aload_0
    //   243: getfield mWidth : I
    //   246: istore #5
    //   248: iload #6
    //   250: istore_3
    //   251: iload #6
    //   253: iload #5
    //   255: if_icmpge -> 261
    //   258: iload #5
    //   260: istore_3
    //   261: aload_0
    //   262: iload_3
    //   263: putfield mWidth : I
    //   266: aload_0
    //   267: getfield mMinWidth : I
    //   270: istore #5
    //   272: iload_3
    //   273: iload #5
    //   275: if_icmpge -> 284
    //   278: aload_0
    //   279: iload #5
    //   281: putfield mWidth : I
    //   284: iload #8
    //   286: ifeq -> 346
    //   289: iload #4
    //   291: istore_3
    //   292: aload_0
    //   293: getfield mListDimensionBehaviors : [Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   296: iconst_1
    //   297: aaload
    //   298: getstatic androidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour.FIXED : Landroidx/constraintlayout/solver/widgets/ConstraintWidget$DimensionBehaviour;
    //   301: if_acmpne -> 323
    //   304: aload_0
    //   305: getfield mHeight : I
    //   308: istore #5
    //   310: iload #4
    //   312: istore_3
    //   313: iload #4
    //   315: iload #5
    //   317: if_icmpge -> 323
    //   320: iload #5
    //   322: istore_3
    //   323: aload_0
    //   324: iload_3
    //   325: putfield mHeight : I
    //   328: aload_0
    //   329: getfield mMinHeight : I
    //   332: istore #4
    //   334: iload_3
    //   335: iload #4
    //   337: if_icmpge -> 346
    //   340: aload_0
    //   341: iload #4
    //   343: putfield mHeight : I
    //   346: return
  }
  
  public void updateFromSolver(LinearSystem paramLinearSystem, boolean paramBoolean) {
    // Byte code:
    //   0: aload_1
    //   1: aload_0
    //   2: getfield mLeft : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   5: invokevirtual getObjectVariableValue : (Ljava/lang/Object;)I
    //   8: istore #4
    //   10: aload_1
    //   11: aload_0
    //   12: getfield mTop : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   15: invokevirtual getObjectVariableValue : (Ljava/lang/Object;)I
    //   18: istore #8
    //   20: aload_1
    //   21: aload_0
    //   22: getfield mRight : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   25: invokevirtual getObjectVariableValue : (Ljava/lang/Object;)I
    //   28: istore #6
    //   30: aload_1
    //   31: aload_0
    //   32: getfield mBottom : Landroidx/constraintlayout/solver/widgets/ConstraintAnchor;
    //   35: invokevirtual getObjectVariableValue : (Ljava/lang/Object;)I
    //   38: istore #7
    //   40: iload #4
    //   42: istore #5
    //   44: iload #6
    //   46: istore_3
    //   47: iload_2
    //   48: ifeq -> 127
    //   51: aload_0
    //   52: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   55: astore_1
    //   56: iload #4
    //   58: istore #5
    //   60: iload #6
    //   62: istore_3
    //   63: aload_1
    //   64: ifnull -> 127
    //   67: iload #4
    //   69: istore #5
    //   71: iload #6
    //   73: istore_3
    //   74: aload_1
    //   75: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   78: getfield resolved : Z
    //   81: ifeq -> 127
    //   84: iload #4
    //   86: istore #5
    //   88: iload #6
    //   90: istore_3
    //   91: aload_0
    //   92: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   95: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   98: getfield resolved : Z
    //   101: ifeq -> 127
    //   104: aload_0
    //   105: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   108: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   111: getfield value : I
    //   114: istore #5
    //   116: aload_0
    //   117: getfield horizontalRun : Landroidx/constraintlayout/solver/widgets/analyzer/HorizontalWidgetRun;
    //   120: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   123: getfield value : I
    //   126: istore_3
    //   127: iload #8
    //   129: istore #6
    //   131: iload #7
    //   133: istore #4
    //   135: iload_2
    //   136: ifeq -> 219
    //   139: aload_0
    //   140: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   143: astore_1
    //   144: iload #8
    //   146: istore #6
    //   148: iload #7
    //   150: istore #4
    //   152: aload_1
    //   153: ifnull -> 219
    //   156: iload #8
    //   158: istore #6
    //   160: iload #7
    //   162: istore #4
    //   164: aload_1
    //   165: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   168: getfield resolved : Z
    //   171: ifeq -> 219
    //   174: iload #8
    //   176: istore #6
    //   178: iload #7
    //   180: istore #4
    //   182: aload_0
    //   183: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   186: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   189: getfield resolved : Z
    //   192: ifeq -> 219
    //   195: aload_0
    //   196: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   199: getfield start : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   202: getfield value : I
    //   205: istore #6
    //   207: aload_0
    //   208: getfield verticalRun : Landroidx/constraintlayout/solver/widgets/analyzer/VerticalWidgetRun;
    //   211: getfield end : Landroidx/constraintlayout/solver/widgets/analyzer/DependencyNode;
    //   214: getfield value : I
    //   217: istore #4
    //   219: iload_3
    //   220: iload #5
    //   222: isub
    //   223: iflt -> 303
    //   226: iload #4
    //   228: iload #6
    //   230: isub
    //   231: iflt -> 303
    //   234: iload #5
    //   236: ldc_w -2147483648
    //   239: if_icmpeq -> 303
    //   242: iload #5
    //   244: ldc 2147483647
    //   246: if_icmpeq -> 303
    //   249: iload #6
    //   251: ldc_w -2147483648
    //   254: if_icmpeq -> 303
    //   257: iload #6
    //   259: ldc 2147483647
    //   261: if_icmpeq -> 303
    //   264: iload_3
    //   265: ldc_w -2147483648
    //   268: if_icmpeq -> 303
    //   271: iload_3
    //   272: ldc 2147483647
    //   274: if_icmpeq -> 303
    //   277: iload #4
    //   279: ldc_w -2147483648
    //   282: if_icmpeq -> 303
    //   285: iload #5
    //   287: istore #7
    //   289: iload_3
    //   290: istore #8
    //   292: iload #4
    //   294: istore #5
    //   296: iload #4
    //   298: ldc 2147483647
    //   300: if_icmpne -> 318
    //   303: iconst_0
    //   304: istore #5
    //   306: iconst_0
    //   307: istore #7
    //   309: iload #7
    //   311: istore_3
    //   312: iload_3
    //   313: istore #8
    //   315: iload_3
    //   316: istore #6
    //   318: aload_0
    //   319: iload #7
    //   321: iload #6
    //   323: iload #8
    //   325: iload #5
    //   327: invokevirtual setFrame : (IIII)V
    //   330: return
  }
  
  public enum DimensionBehaviour {
    FIXED, MATCH_CONSTRAINT, MATCH_PARENT, WRAP_CONTENT;
    
    private static final DimensionBehaviour[] $VALUES;
    
    static {
      DimensionBehaviour dimensionBehaviour3 = new DimensionBehaviour("FIXED", 0);
      FIXED = dimensionBehaviour3;
      DimensionBehaviour dimensionBehaviour2 = new DimensionBehaviour("WRAP_CONTENT", 1);
      WRAP_CONTENT = dimensionBehaviour2;
      DimensionBehaviour dimensionBehaviour4 = new DimensionBehaviour("MATCH_CONSTRAINT", 2);
      MATCH_CONSTRAINT = dimensionBehaviour4;
      DimensionBehaviour dimensionBehaviour1 = new DimensionBehaviour("MATCH_PARENT", 3);
      MATCH_PARENT = dimensionBehaviour1;
      $VALUES = new DimensionBehaviour[] { dimensionBehaviour3, dimensionBehaviour2, dimensionBehaviour4, dimensionBehaviour1 };
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\constraintlayout\solver\widgets\ConstraintWidget.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */