package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.R;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;

public class KeyTrigger extends Key {
  public static final int KEY_TYPE = 5;
  
  static final String NAME = "KeyTrigger";
  
  private static final String TAG = "KeyTrigger";
  
  RectF mCollisionRect = new RectF();
  
  private String mCross = null;
  
  private int mCurveFit = -1;
  
  private Method mFireCross;
  
  private boolean mFireCrossReset = true;
  
  private float mFireLastPos;
  
  private Method mFireNegativeCross;
  
  private boolean mFireNegativeReset = true;
  
  private Method mFirePositiveCross;
  
  private boolean mFirePositiveReset = true;
  
  private float mFireThreshold = Float.NaN;
  
  private String mNegativeCross = null;
  
  private String mPositiveCross = null;
  
  private boolean mPostLayout = false;
  
  RectF mTargetRect = new RectF();
  
  private int mTriggerCollisionId = UNSET;
  
  private View mTriggerCollisionView = null;
  
  private int mTriggerID = UNSET;
  
  private int mTriggerReceiver = UNSET;
  
  float mTriggerSlack = 0.1F;
  
  private void setUpRect(RectF paramRectF, View paramView, boolean paramBoolean) {
    paramRectF.top = paramView.getTop();
    paramRectF.bottom = paramView.getBottom();
    paramRectF.left = paramView.getLeft();
    paramRectF.right = paramView.getRight();
    if (paramBoolean)
      paramView.getMatrix().mapRect(paramRectF); 
  }
  
  public void addValues(HashMap<String, SplineSet> paramHashMap) {}
  
  public void conditionallyFire(float paramFloat, View paramView) {
    // Byte code:
    //   0: aload_0
    //   1: getfield mTriggerCollisionId : I
    //   4: istore #6
    //   6: getstatic androidx/constraintlayout/motion/widget/KeyTrigger.UNSET : I
    //   9: istore #5
    //   11: iconst_1
    //   12: istore #7
    //   14: iload #6
    //   16: iload #5
    //   18: if_icmpeq -> 195
    //   21: aload_0
    //   22: getfield mTriggerCollisionView : Landroid/view/View;
    //   25: ifnonnull -> 46
    //   28: aload_0
    //   29: aload_2
    //   30: invokevirtual getParent : ()Landroid/view/ViewParent;
    //   33: checkcast android/view/ViewGroup
    //   36: aload_0
    //   37: getfield mTriggerCollisionId : I
    //   40: invokevirtual findViewById : (I)Landroid/view/View;
    //   43: putfield mTriggerCollisionView : Landroid/view/View;
    //   46: aload_0
    //   47: aload_0
    //   48: getfield mCollisionRect : Landroid/graphics/RectF;
    //   51: aload_0
    //   52: getfield mTriggerCollisionView : Landroid/view/View;
    //   55: aload_0
    //   56: getfield mPostLayout : Z
    //   59: invokespecial setUpRect : (Landroid/graphics/RectF;Landroid/view/View;Z)V
    //   62: aload_0
    //   63: aload_0
    //   64: getfield mTargetRect : Landroid/graphics/RectF;
    //   67: aload_2
    //   68: aload_0
    //   69: getfield mPostLayout : Z
    //   72: invokespecial setUpRect : (Landroid/graphics/RectF;Landroid/view/View;Z)V
    //   75: aload_0
    //   76: getfield mCollisionRect : Landroid/graphics/RectF;
    //   79: aload_0
    //   80: getfield mTargetRect : Landroid/graphics/RectF;
    //   83: invokevirtual intersect : (Landroid/graphics/RectF;)Z
    //   86: ifeq -> 142
    //   89: aload_0
    //   90: getfield mFireCrossReset : Z
    //   93: ifeq -> 107
    //   96: aload_0
    //   97: iconst_0
    //   98: putfield mFireCrossReset : Z
    //   101: iconst_1
    //   102: istore #5
    //   104: goto -> 110
    //   107: iconst_0
    //   108: istore #5
    //   110: aload_0
    //   111: getfield mFirePositiveReset : Z
    //   114: ifeq -> 128
    //   117: aload_0
    //   118: iconst_0
    //   119: putfield mFirePositiveReset : Z
    //   122: iconst_1
    //   123: istore #7
    //   125: goto -> 131
    //   128: iconst_0
    //   129: istore #7
    //   131: aload_0
    //   132: iconst_1
    //   133: putfield mFireNegativeReset : Z
    //   136: iconst_0
    //   137: istore #6
    //   139: goto -> 403
    //   142: aload_0
    //   143: getfield mFireCrossReset : Z
    //   146: ifne -> 160
    //   149: aload_0
    //   150: iconst_1
    //   151: putfield mFireCrossReset : Z
    //   154: iconst_1
    //   155: istore #5
    //   157: goto -> 163
    //   160: iconst_0
    //   161: istore #5
    //   163: aload_0
    //   164: getfield mFireNegativeReset : Z
    //   167: ifeq -> 181
    //   170: aload_0
    //   171: iconst_0
    //   172: putfield mFireNegativeReset : Z
    //   175: iconst_1
    //   176: istore #6
    //   178: goto -> 184
    //   181: iconst_0
    //   182: istore #6
    //   184: aload_0
    //   185: iconst_1
    //   186: putfield mFirePositiveReset : Z
    //   189: iconst_0
    //   190: istore #7
    //   192: goto -> 403
    //   195: aload_0
    //   196: getfield mFireCrossReset : Z
    //   199: ifeq -> 233
    //   202: aload_0
    //   203: getfield mFireThreshold : F
    //   206: fstore_3
    //   207: fload_1
    //   208: fload_3
    //   209: fsub
    //   210: aload_0
    //   211: getfield mFireLastPos : F
    //   214: fload_3
    //   215: fsub
    //   216: fmul
    //   217: fconst_0
    //   218: fcmpg
    //   219: ifge -> 255
    //   222: aload_0
    //   223: iconst_0
    //   224: putfield mFireCrossReset : Z
    //   227: iconst_1
    //   228: istore #5
    //   230: goto -> 258
    //   233: fload_1
    //   234: aload_0
    //   235: getfield mFireThreshold : F
    //   238: fsub
    //   239: invokestatic abs : (F)F
    //   242: aload_0
    //   243: getfield mTriggerSlack : F
    //   246: fcmpl
    //   247: ifle -> 255
    //   250: aload_0
    //   251: iconst_1
    //   252: putfield mFireCrossReset : Z
    //   255: iconst_0
    //   256: istore #5
    //   258: aload_0
    //   259: getfield mFireNegativeReset : Z
    //   262: ifeq -> 307
    //   265: aload_0
    //   266: getfield mFireThreshold : F
    //   269: fstore #4
    //   271: fload_1
    //   272: fload #4
    //   274: fsub
    //   275: fstore_3
    //   276: aload_0
    //   277: getfield mFireLastPos : F
    //   280: fload #4
    //   282: fsub
    //   283: fload_3
    //   284: fmul
    //   285: fconst_0
    //   286: fcmpg
    //   287: ifge -> 329
    //   290: fload_3
    //   291: fconst_0
    //   292: fcmpg
    //   293: ifge -> 329
    //   296: aload_0
    //   297: iconst_0
    //   298: putfield mFireNegativeReset : Z
    //   301: iconst_1
    //   302: istore #6
    //   304: goto -> 332
    //   307: fload_1
    //   308: aload_0
    //   309: getfield mFireThreshold : F
    //   312: fsub
    //   313: invokestatic abs : (F)F
    //   316: aload_0
    //   317: getfield mTriggerSlack : F
    //   320: fcmpl
    //   321: ifle -> 329
    //   324: aload_0
    //   325: iconst_1
    //   326: putfield mFireNegativeReset : Z
    //   329: iconst_0
    //   330: istore #6
    //   332: aload_0
    //   333: getfield mFirePositiveReset : Z
    //   336: ifeq -> 378
    //   339: aload_0
    //   340: getfield mFireThreshold : F
    //   343: fstore_3
    //   344: fload_1
    //   345: fload_3
    //   346: fsub
    //   347: fstore #4
    //   349: aload_0
    //   350: getfield mFireLastPos : F
    //   353: fload_3
    //   354: fsub
    //   355: fload #4
    //   357: fmul
    //   358: fconst_0
    //   359: fcmpg
    //   360: ifge -> 400
    //   363: fload #4
    //   365: fconst_0
    //   366: fcmpl
    //   367: ifle -> 400
    //   370: aload_0
    //   371: iconst_0
    //   372: putfield mFirePositiveReset : Z
    //   375: goto -> 403
    //   378: fload_1
    //   379: aload_0
    //   380: getfield mFireThreshold : F
    //   383: fsub
    //   384: invokestatic abs : (F)F
    //   387: aload_0
    //   388: getfield mTriggerSlack : F
    //   391: fcmpl
    //   392: ifle -> 400
    //   395: aload_0
    //   396: iconst_1
    //   397: putfield mFirePositiveReset : Z
    //   400: iconst_0
    //   401: istore #7
    //   403: aload_0
    //   404: fload_1
    //   405: putfield mFireLastPos : F
    //   408: iload #6
    //   410: ifne -> 423
    //   413: iload #5
    //   415: ifne -> 423
    //   418: iload #7
    //   420: ifeq -> 440
    //   423: aload_2
    //   424: invokevirtual getParent : ()Landroid/view/ViewParent;
    //   427: checkcast androidx/constraintlayout/motion/widget/MotionLayout
    //   430: aload_0
    //   431: getfield mTriggerID : I
    //   434: iload #7
    //   436: fload_1
    //   437: invokevirtual fireTrigger : (IZF)V
    //   440: aload_0
    //   441: getfield mTriggerReceiver : I
    //   444: getstatic androidx/constraintlayout/motion/widget/KeyTrigger.UNSET : I
    //   447: if_icmpne -> 453
    //   450: goto -> 468
    //   453: aload_2
    //   454: invokevirtual getParent : ()Landroid/view/ViewParent;
    //   457: checkcast androidx/constraintlayout/motion/widget/MotionLayout
    //   460: aload_0
    //   461: getfield mTriggerReceiver : I
    //   464: invokevirtual findViewById : (I)Landroid/view/View;
    //   467: astore_2
    //   468: iload #6
    //   470: ifeq -> 683
    //   473: aload_0
    //   474: getfield mNegativeCross : Ljava/lang/String;
    //   477: ifnull -> 683
    //   480: aload_0
    //   481: getfield mFireNegativeCross : Ljava/lang/reflect/Method;
    //   484: ifnonnull -> 588
    //   487: aload_0
    //   488: aload_2
    //   489: invokevirtual getClass : ()Ljava/lang/Class;
    //   492: aload_0
    //   493: getfield mNegativeCross : Ljava/lang/String;
    //   496: iconst_0
    //   497: anewarray java/lang/Class
    //   500: invokevirtual getMethod : (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    //   503: putfield mFireNegativeCross : Ljava/lang/reflect/Method;
    //   506: goto -> 588
    //   509: astore #8
    //   511: new java/lang/StringBuilder
    //   514: dup
    //   515: invokespecial <init> : ()V
    //   518: astore #8
    //   520: aload #8
    //   522: ldc 'Could not find method "'
    //   524: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   527: pop
    //   528: aload #8
    //   530: aload_0
    //   531: getfield mNegativeCross : Ljava/lang/String;
    //   534: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   537: pop
    //   538: aload #8
    //   540: ldc '"on class '
    //   542: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   545: pop
    //   546: aload #8
    //   548: aload_2
    //   549: invokevirtual getClass : ()Ljava/lang/Class;
    //   552: invokevirtual getSimpleName : ()Ljava/lang/String;
    //   555: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   558: pop
    //   559: aload #8
    //   561: ldc ' '
    //   563: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   566: pop
    //   567: aload #8
    //   569: aload_2
    //   570: invokestatic getName : (Landroid/view/View;)Ljava/lang/String;
    //   573: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   576: pop
    //   577: ldc 'KeyTrigger'
    //   579: aload #8
    //   581: invokevirtual toString : ()Ljava/lang/String;
    //   584: invokestatic e : (Ljava/lang/String;Ljava/lang/String;)I
    //   587: pop
    //   588: aload_0
    //   589: getfield mFireNegativeCross : Ljava/lang/reflect/Method;
    //   592: aload_2
    //   593: iconst_0
    //   594: anewarray java/lang/Object
    //   597: invokevirtual invoke : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    //   600: pop
    //   601: goto -> 683
    //   604: astore #8
    //   606: new java/lang/StringBuilder
    //   609: dup
    //   610: invokespecial <init> : ()V
    //   613: astore #8
    //   615: aload #8
    //   617: ldc 'Exception in call "'
    //   619: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   622: pop
    //   623: aload #8
    //   625: aload_0
    //   626: getfield mNegativeCross : Ljava/lang/String;
    //   629: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   632: pop
    //   633: aload #8
    //   635: ldc '"on class '
    //   637: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   640: pop
    //   641: aload #8
    //   643: aload_2
    //   644: invokevirtual getClass : ()Ljava/lang/Class;
    //   647: invokevirtual getSimpleName : ()Ljava/lang/String;
    //   650: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   653: pop
    //   654: aload #8
    //   656: ldc ' '
    //   658: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   661: pop
    //   662: aload #8
    //   664: aload_2
    //   665: invokestatic getName : (Landroid/view/View;)Ljava/lang/String;
    //   668: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   671: pop
    //   672: ldc 'KeyTrigger'
    //   674: aload #8
    //   676: invokevirtual toString : ()Ljava/lang/String;
    //   679: invokestatic e : (Ljava/lang/String;Ljava/lang/String;)I
    //   682: pop
    //   683: iload #7
    //   685: ifeq -> 898
    //   688: aload_0
    //   689: getfield mPositiveCross : Ljava/lang/String;
    //   692: ifnull -> 898
    //   695: aload_0
    //   696: getfield mFirePositiveCross : Ljava/lang/reflect/Method;
    //   699: ifnonnull -> 803
    //   702: aload_0
    //   703: aload_2
    //   704: invokevirtual getClass : ()Ljava/lang/Class;
    //   707: aload_0
    //   708: getfield mPositiveCross : Ljava/lang/String;
    //   711: iconst_0
    //   712: anewarray java/lang/Class
    //   715: invokevirtual getMethod : (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    //   718: putfield mFirePositiveCross : Ljava/lang/reflect/Method;
    //   721: goto -> 803
    //   724: astore #8
    //   726: new java/lang/StringBuilder
    //   729: dup
    //   730: invokespecial <init> : ()V
    //   733: astore #8
    //   735: aload #8
    //   737: ldc 'Could not find method "'
    //   739: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   742: pop
    //   743: aload #8
    //   745: aload_0
    //   746: getfield mPositiveCross : Ljava/lang/String;
    //   749: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   752: pop
    //   753: aload #8
    //   755: ldc '"on class '
    //   757: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   760: pop
    //   761: aload #8
    //   763: aload_2
    //   764: invokevirtual getClass : ()Ljava/lang/Class;
    //   767: invokevirtual getSimpleName : ()Ljava/lang/String;
    //   770: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   773: pop
    //   774: aload #8
    //   776: ldc ' '
    //   778: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   781: pop
    //   782: aload #8
    //   784: aload_2
    //   785: invokestatic getName : (Landroid/view/View;)Ljava/lang/String;
    //   788: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   791: pop
    //   792: ldc 'KeyTrigger'
    //   794: aload #8
    //   796: invokevirtual toString : ()Ljava/lang/String;
    //   799: invokestatic e : (Ljava/lang/String;Ljava/lang/String;)I
    //   802: pop
    //   803: aload_0
    //   804: getfield mFirePositiveCross : Ljava/lang/reflect/Method;
    //   807: aload_2
    //   808: iconst_0
    //   809: anewarray java/lang/Object
    //   812: invokevirtual invoke : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    //   815: pop
    //   816: goto -> 898
    //   819: astore #8
    //   821: new java/lang/StringBuilder
    //   824: dup
    //   825: invokespecial <init> : ()V
    //   828: astore #8
    //   830: aload #8
    //   832: ldc 'Exception in call "'
    //   834: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   837: pop
    //   838: aload #8
    //   840: aload_0
    //   841: getfield mPositiveCross : Ljava/lang/String;
    //   844: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   847: pop
    //   848: aload #8
    //   850: ldc '"on class '
    //   852: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   855: pop
    //   856: aload #8
    //   858: aload_2
    //   859: invokevirtual getClass : ()Ljava/lang/Class;
    //   862: invokevirtual getSimpleName : ()Ljava/lang/String;
    //   865: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   868: pop
    //   869: aload #8
    //   871: ldc ' '
    //   873: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   876: pop
    //   877: aload #8
    //   879: aload_2
    //   880: invokestatic getName : (Landroid/view/View;)Ljava/lang/String;
    //   883: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   886: pop
    //   887: ldc 'KeyTrigger'
    //   889: aload #8
    //   891: invokevirtual toString : ()Ljava/lang/String;
    //   894: invokestatic e : (Ljava/lang/String;Ljava/lang/String;)I
    //   897: pop
    //   898: iload #5
    //   900: ifeq -> 1113
    //   903: aload_0
    //   904: getfield mCross : Ljava/lang/String;
    //   907: ifnull -> 1113
    //   910: aload_0
    //   911: getfield mFireCross : Ljava/lang/reflect/Method;
    //   914: ifnonnull -> 1018
    //   917: aload_0
    //   918: aload_2
    //   919: invokevirtual getClass : ()Ljava/lang/Class;
    //   922: aload_0
    //   923: getfield mCross : Ljava/lang/String;
    //   926: iconst_0
    //   927: anewarray java/lang/Class
    //   930: invokevirtual getMethod : (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    //   933: putfield mFireCross : Ljava/lang/reflect/Method;
    //   936: goto -> 1018
    //   939: astore #8
    //   941: new java/lang/StringBuilder
    //   944: dup
    //   945: invokespecial <init> : ()V
    //   948: astore #8
    //   950: aload #8
    //   952: ldc 'Could not find method "'
    //   954: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   957: pop
    //   958: aload #8
    //   960: aload_0
    //   961: getfield mCross : Ljava/lang/String;
    //   964: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   967: pop
    //   968: aload #8
    //   970: ldc '"on class '
    //   972: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   975: pop
    //   976: aload #8
    //   978: aload_2
    //   979: invokevirtual getClass : ()Ljava/lang/Class;
    //   982: invokevirtual getSimpleName : ()Ljava/lang/String;
    //   985: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   988: pop
    //   989: aload #8
    //   991: ldc ' '
    //   993: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   996: pop
    //   997: aload #8
    //   999: aload_2
    //   1000: invokestatic getName : (Landroid/view/View;)Ljava/lang/String;
    //   1003: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1006: pop
    //   1007: ldc 'KeyTrigger'
    //   1009: aload #8
    //   1011: invokevirtual toString : ()Ljava/lang/String;
    //   1014: invokestatic e : (Ljava/lang/String;Ljava/lang/String;)I
    //   1017: pop
    //   1018: aload_0
    //   1019: getfield mFireCross : Ljava/lang/reflect/Method;
    //   1022: aload_2
    //   1023: iconst_0
    //   1024: anewarray java/lang/Object
    //   1027: invokevirtual invoke : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    //   1030: pop
    //   1031: goto -> 1113
    //   1034: astore #8
    //   1036: new java/lang/StringBuilder
    //   1039: dup
    //   1040: invokespecial <init> : ()V
    //   1043: astore #8
    //   1045: aload #8
    //   1047: ldc 'Exception in call "'
    //   1049: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1052: pop
    //   1053: aload #8
    //   1055: aload_0
    //   1056: getfield mCross : Ljava/lang/String;
    //   1059: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1062: pop
    //   1063: aload #8
    //   1065: ldc '"on class '
    //   1067: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1070: pop
    //   1071: aload #8
    //   1073: aload_2
    //   1074: invokevirtual getClass : ()Ljava/lang/Class;
    //   1077: invokevirtual getSimpleName : ()Ljava/lang/String;
    //   1080: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1083: pop
    //   1084: aload #8
    //   1086: ldc ' '
    //   1088: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1091: pop
    //   1092: aload #8
    //   1094: aload_2
    //   1095: invokestatic getName : (Landroid/view/View;)Ljava/lang/String;
    //   1098: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1101: pop
    //   1102: ldc 'KeyTrigger'
    //   1104: aload #8
    //   1106: invokevirtual toString : ()Ljava/lang/String;
    //   1109: invokestatic e : (Ljava/lang/String;Ljava/lang/String;)I
    //   1112: pop
    //   1113: return
    // Exception table:
    //   from	to	target	type
    //   487	506	509	java/lang/NoSuchMethodException
    //   588	601	604	java/lang/Exception
    //   702	721	724	java/lang/NoSuchMethodException
    //   803	816	819	java/lang/Exception
    //   917	936	939	java/lang/NoSuchMethodException
    //   1018	1031	1034	java/lang/Exception
  }
  
  public void getAttributeNames(HashSet<String> paramHashSet) {}
  
  int getCurveFit() {
    return this.mCurveFit;
  }
  
  public void load(Context paramContext, AttributeSet paramAttributeSet) {
    Loader.read(this, paramContext.obtainStyledAttributes(paramAttributeSet, R.styleable.KeyTrigger), paramContext);
  }
  
  public void setValue(String paramString, Object paramObject) {}
  
  private static class Loader {
    private static final int COLLISION = 9;
    
    private static final int CROSS = 4;
    
    private static final int FRAME_POS = 8;
    
    private static final int NEGATIVE_CROSS = 1;
    
    private static final int POSITIVE_CROSS = 2;
    
    private static final int POST_LAYOUT = 10;
    
    private static final int TARGET_ID = 7;
    
    private static final int TRIGGER_ID = 6;
    
    private static final int TRIGGER_RECEIVER = 11;
    
    private static final int TRIGGER_SLACK = 5;
    
    private static SparseIntArray mAttrMap;
    
    static {
      SparseIntArray sparseIntArray = new SparseIntArray();
      mAttrMap = sparseIntArray;
      sparseIntArray.append(R.styleable.KeyTrigger_framePosition, 8);
      mAttrMap.append(R.styleable.KeyTrigger_onCross, 4);
      mAttrMap.append(R.styleable.KeyTrigger_onNegativeCross, 1);
      mAttrMap.append(R.styleable.KeyTrigger_onPositiveCross, 2);
      mAttrMap.append(R.styleable.KeyTrigger_motionTarget, 7);
      mAttrMap.append(R.styleable.KeyTrigger_triggerId, 6);
      mAttrMap.append(R.styleable.KeyTrigger_triggerSlack, 5);
      mAttrMap.append(R.styleable.KeyTrigger_motion_triggerOnCollision, 9);
      mAttrMap.append(R.styleable.KeyTrigger_motion_postLayoutCollision, 10);
      mAttrMap.append(R.styleable.KeyTrigger_triggerReceiver, 11);
    }
    
    public static void read(KeyTrigger param1KeyTrigger, TypedArray param1TypedArray, Context param1Context) {
      int i = param1TypedArray.getIndexCount();
      for (byte b = 0;; b++) {
        if (b < i) {
          StringBuilder stringBuilder;
          int j = param1TypedArray.getIndex(b);
          switch (mAttrMap.get(j)) {
            default:
              stringBuilder = new StringBuilder();
              stringBuilder.append("unused attribute 0x");
              stringBuilder.append(Integer.toHexString(j));
              stringBuilder.append("   ");
              stringBuilder.append(mAttrMap.get(j));
              Log.e("KeyTrigger", stringBuilder.toString());
              b++;
              continue;
            case 11:
              KeyTrigger.access$702(param1KeyTrigger, param1TypedArray.getResourceId(j, param1KeyTrigger.mTriggerReceiver));
            case 10:
              KeyTrigger.access$602(param1KeyTrigger, param1TypedArray.getBoolean(j, param1KeyTrigger.mPostLayout));
              break;
            case 9:
              KeyTrigger.access$502(param1KeyTrigger, param1TypedArray.getResourceId(j, param1KeyTrigger.mTriggerCollisionId));
              break;
            case 8:
              param1KeyTrigger.mFramePosition = param1TypedArray.getInteger(j, param1KeyTrigger.mFramePosition);
              KeyTrigger.access$002(param1KeyTrigger, (param1KeyTrigger.mFramePosition + 0.5F) / 100.0F);
              break;
            case 7:
              if (MotionLayout.IS_IN_EDIT_MODE) {
                param1KeyTrigger.mTargetId = param1TypedArray.getResourceId(j, param1KeyTrigger.mTargetId);
                if (param1KeyTrigger.mTargetId == -1)
                  param1KeyTrigger.mTargetString = param1TypedArray.getString(j); 
                break;
              } 
              if ((param1TypedArray.peekValue(j)).type == 3) {
                param1KeyTrigger.mTargetString = param1TypedArray.getString(j);
                break;
              } 
              param1KeyTrigger.mTargetId = param1TypedArray.getResourceId(j, param1KeyTrigger.mTargetId);
              break;
            case 6:
              KeyTrigger.access$402(param1KeyTrigger, param1TypedArray.getResourceId(j, param1KeyTrigger.mTriggerID));
              break;
            case 5:
              param1KeyTrigger.mTriggerSlack = param1TypedArray.getFloat(j, param1KeyTrigger.mTriggerSlack);
              break;
            case 4:
              KeyTrigger.access$302(param1KeyTrigger, param1TypedArray.getString(j));
              break;
            case 2:
              KeyTrigger.access$202(param1KeyTrigger, param1TypedArray.getString(j));
              break;
            case 1:
              KeyTrigger.access$102(param1KeyTrigger, param1TypedArray.getString(j));
              break;
          } 
        } else {
          break;
        } 
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\constraintlayout\motion\widget\KeyTrigger.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */