package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParser;

public abstract class Visibility extends Transition {
  public static final int MODE_IN = 1;
  
  public static final int MODE_OUT = 2;
  
  private static final String PROPNAME_PARENT = "android:visibility:parent";
  
  private static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
  
  static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
  
  private static final String[] sTransitionProperties = new String[] { "android:visibility:visibility", "android:visibility:parent" };
  
  private int mMode = 3;
  
  public Visibility() {}
  
  public Visibility(Context paramContext, AttributeSet paramAttributeSet) {
    super(paramContext, paramAttributeSet);
    TypedArray typedArray = paramContext.obtainStyledAttributes(paramAttributeSet, Styleable.VISIBILITY_TRANSITION);
    int i = TypedArrayUtils.getNamedInt(typedArray, (XmlPullParser)paramAttributeSet, "transitionVisibilityMode", 0, 0);
    typedArray.recycle();
    if (i != 0)
      setMode(i); 
  }
  
  private void captureValues(TransitionValues paramTransitionValues) {
    int i = paramTransitionValues.view.getVisibility();
    paramTransitionValues.values.put("android:visibility:visibility", Integer.valueOf(i));
    paramTransitionValues.values.put("android:visibility:parent", paramTransitionValues.view.getParent());
    int[] arrayOfInt = new int[2];
    paramTransitionValues.view.getLocationOnScreen(arrayOfInt);
    paramTransitionValues.values.put("android:visibility:screenLocation", arrayOfInt);
  }
  
  private VisibilityInfo getVisibilityChangeInfo(TransitionValues paramTransitionValues1, TransitionValues paramTransitionValues2) {
    VisibilityInfo visibilityInfo = new VisibilityInfo();
    visibilityInfo.mVisibilityChange = false;
    visibilityInfo.mFadeIn = false;
    if (paramTransitionValues1 != null && paramTransitionValues1.values.containsKey("android:visibility:visibility")) {
      visibilityInfo.mStartVisibility = ((Integer)paramTransitionValues1.values.get("android:visibility:visibility")).intValue();
      visibilityInfo.mStartParent = (ViewGroup)paramTransitionValues1.values.get("android:visibility:parent");
    } else {
      visibilityInfo.mStartVisibility = -1;
      visibilityInfo.mStartParent = null;
    } 
    if (paramTransitionValues2 != null && paramTransitionValues2.values.containsKey("android:visibility:visibility")) {
      visibilityInfo.mEndVisibility = ((Integer)paramTransitionValues2.values.get("android:visibility:visibility")).intValue();
      visibilityInfo.mEndParent = (ViewGroup)paramTransitionValues2.values.get("android:visibility:parent");
    } else {
      visibilityInfo.mEndVisibility = -1;
      visibilityInfo.mEndParent = null;
    } 
    if (paramTransitionValues1 != null && paramTransitionValues2 != null) {
      if (visibilityInfo.mStartVisibility == visibilityInfo.mEndVisibility && visibilityInfo.mStartParent == visibilityInfo.mEndParent)
        return visibilityInfo; 
      if (visibilityInfo.mStartVisibility != visibilityInfo.mEndVisibility) {
        if (visibilityInfo.mStartVisibility == 0) {
          visibilityInfo.mFadeIn = false;
          visibilityInfo.mVisibilityChange = true;
        } else if (visibilityInfo.mEndVisibility == 0) {
          visibilityInfo.mFadeIn = true;
          visibilityInfo.mVisibilityChange = true;
        } 
      } else if (visibilityInfo.mEndParent == null) {
        visibilityInfo.mFadeIn = false;
        visibilityInfo.mVisibilityChange = true;
      } else if (visibilityInfo.mStartParent == null) {
        visibilityInfo.mFadeIn = true;
        visibilityInfo.mVisibilityChange = true;
      } 
    } else if (paramTransitionValues1 == null && visibilityInfo.mEndVisibility == 0) {
      visibilityInfo.mFadeIn = true;
      visibilityInfo.mVisibilityChange = true;
    } else if (paramTransitionValues2 == null && visibilityInfo.mStartVisibility == 0) {
      visibilityInfo.mFadeIn = false;
      visibilityInfo.mVisibilityChange = true;
    } 
    return visibilityInfo;
  }
  
  public void captureEndValues(TransitionValues paramTransitionValues) {
    captureValues(paramTransitionValues);
  }
  
  public void captureStartValues(TransitionValues paramTransitionValues) {
    captureValues(paramTransitionValues);
  }
  
  public Animator createAnimator(ViewGroup paramViewGroup, TransitionValues paramTransitionValues1, TransitionValues paramTransitionValues2) {
    VisibilityInfo visibilityInfo = getVisibilityChangeInfo(paramTransitionValues1, paramTransitionValues2);
    return (visibilityInfo.mVisibilityChange && (visibilityInfo.mStartParent != null || visibilityInfo.mEndParent != null)) ? (visibilityInfo.mFadeIn ? onAppear(paramViewGroup, paramTransitionValues1, visibilityInfo.mStartVisibility, paramTransitionValues2, visibilityInfo.mEndVisibility) : onDisappear(paramViewGroup, paramTransitionValues1, visibilityInfo.mStartVisibility, paramTransitionValues2, visibilityInfo.mEndVisibility)) : null;
  }
  
  public int getMode() {
    return this.mMode;
  }
  
  public String[] getTransitionProperties() {
    return sTransitionProperties;
  }
  
  public boolean isTransitionRequired(TransitionValues paramTransitionValues1, TransitionValues paramTransitionValues2) {
    boolean bool = false;
    if (paramTransitionValues1 == null && paramTransitionValues2 == null)
      return false; 
    if (paramTransitionValues1 != null && paramTransitionValues2 != null && paramTransitionValues2.values.containsKey("android:visibility:visibility") != paramTransitionValues1.values.containsKey("android:visibility:visibility"))
      return false; 
    VisibilityInfo visibilityInfo = getVisibilityChangeInfo(paramTransitionValues1, paramTransitionValues2);
    null = bool;
    if (visibilityInfo.mVisibilityChange) {
      if (visibilityInfo.mStartVisibility != 0) {
        null = bool;
        return (visibilityInfo.mEndVisibility == 0) ? true : null;
      } 
    } else {
      return null;
    } 
    return true;
  }
  
  public boolean isVisible(TransitionValues paramTransitionValues) {
    boolean bool2 = false;
    if (paramTransitionValues == null)
      return false; 
    int i = ((Integer)paramTransitionValues.values.get("android:visibility:visibility")).intValue();
    View view = (View)paramTransitionValues.values.get("android:visibility:parent");
    boolean bool1 = bool2;
    if (i == 0) {
      bool1 = bool2;
      if (view != null)
        bool1 = true; 
    } 
    return bool1;
  }
  
  public Animator onAppear(ViewGroup paramViewGroup, View paramView, TransitionValues paramTransitionValues1, TransitionValues paramTransitionValues2) {
    return null;
  }
  
  public Animator onAppear(ViewGroup paramViewGroup, TransitionValues paramTransitionValues1, int paramInt1, TransitionValues paramTransitionValues2, int paramInt2) {
    if ((this.mMode & 0x1) != 1 || paramTransitionValues2 == null)
      return null; 
    if (paramTransitionValues1 == null) {
      View view = (View)paramTransitionValues2.view.getParent();
      if ((getVisibilityChangeInfo(getMatchedTransitionValues(view, false), getTransitionValues(view, false))).mVisibilityChange)
        return null; 
    } 
    return onAppear(paramViewGroup, paramTransitionValues2.view, paramTransitionValues1, paramTransitionValues2);
  }
  
  public Animator onDisappear(ViewGroup paramViewGroup, View paramView, TransitionValues paramTransitionValues1, TransitionValues paramTransitionValues2) {
    return null;
  }
  
  public Animator onDisappear(ViewGroup paramViewGroup, TransitionValues paramTransitionValues1, int paramInt1, TransitionValues paramTransitionValues2, int paramInt2) {
    // Byte code:
    //   0: aload_0
    //   1: getfield mMode : I
    //   4: iconst_2
    //   5: iand
    //   6: iconst_2
    //   7: if_icmpeq -> 12
    //   10: aconst_null
    //   11: areturn
    //   12: aload_2
    //   13: ifnonnull -> 18
    //   16: aconst_null
    //   17: areturn
    //   18: aload_2
    //   19: getfield view : Landroid/view/View;
    //   22: astore #10
    //   24: aload #4
    //   26: ifnull -> 39
    //   29: aload #4
    //   31: getfield view : Landroid/view/View;
    //   34: astore #8
    //   36: goto -> 42
    //   39: aconst_null
    //   40: astore #8
    //   42: aload #10
    //   44: getstatic androidx/transition/R$id.save_overlay_view : I
    //   47: invokevirtual getTag : (I)Ljava/lang/Object;
    //   50: checkcast android/view/View
    //   53: astore #7
    //   55: aload #7
    //   57: ifnull -> 68
    //   60: aconst_null
    //   61: astore #8
    //   63: iconst_1
    //   64: istore_3
    //   65: goto -> 287
    //   68: aload #8
    //   70: ifnull -> 112
    //   73: aload #8
    //   75: invokevirtual getParent : ()Landroid/view/ViewParent;
    //   78: ifnonnull -> 84
    //   81: goto -> 112
    //   84: iload #5
    //   86: iconst_4
    //   87: if_icmpne -> 93
    //   90: goto -> 100
    //   93: aload #10
    //   95: aload #8
    //   97: if_acmpne -> 125
    //   100: aload #8
    //   102: astore #7
    //   104: iconst_0
    //   105: istore_3
    //   106: aconst_null
    //   107: astore #8
    //   109: goto -> 133
    //   112: aload #8
    //   114: ifnull -> 125
    //   117: aconst_null
    //   118: astore #7
    //   120: iconst_0
    //   121: istore_3
    //   122: goto -> 133
    //   125: aconst_null
    //   126: astore #8
    //   128: aconst_null
    //   129: astore #7
    //   131: iconst_1
    //   132: istore_3
    //   133: aload #8
    //   135: astore #9
    //   137: iload_3
    //   138: ifeq -> 277
    //   141: aload #10
    //   143: invokevirtual getParent : ()Landroid/view/ViewParent;
    //   146: ifnonnull -> 152
    //   149: goto -> 264
    //   152: aload #8
    //   154: astore #9
    //   156: aload #10
    //   158: invokevirtual getParent : ()Landroid/view/ViewParent;
    //   161: instanceof android/view/View
    //   164: ifeq -> 277
    //   167: aload #10
    //   169: invokevirtual getParent : ()Landroid/view/ViewParent;
    //   172: checkcast android/view/View
    //   175: astore #11
    //   177: aload_0
    //   178: aload_0
    //   179: aload #11
    //   181: iconst_1
    //   182: invokevirtual getTransitionValues : (Landroid/view/View;Z)Landroidx/transition/TransitionValues;
    //   185: aload_0
    //   186: aload #11
    //   188: iconst_1
    //   189: invokevirtual getMatchedTransitionValues : (Landroid/view/View;Z)Landroidx/transition/TransitionValues;
    //   192: invokespecial getVisibilityChangeInfo : (Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroidx/transition/Visibility$VisibilityInfo;
    //   195: getfield mVisibilityChange : Z
    //   198: ifne -> 214
    //   201: aload_1
    //   202: aload #10
    //   204: aload #11
    //   206: invokestatic copyViewImage : (Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)Landroid/view/View;
    //   209: astore #9
    //   211: goto -> 277
    //   214: aload #11
    //   216: invokevirtual getId : ()I
    //   219: istore_3
    //   220: aload #8
    //   222: astore #9
    //   224: aload #11
    //   226: invokevirtual getParent : ()Landroid/view/ViewParent;
    //   229: ifnonnull -> 277
    //   232: aload #8
    //   234: astore #9
    //   236: iload_3
    //   237: iconst_m1
    //   238: if_icmpeq -> 277
    //   241: aload #8
    //   243: astore #9
    //   245: aload_1
    //   246: iload_3
    //   247: invokevirtual findViewById : (I)Landroid/view/View;
    //   250: ifnull -> 277
    //   253: aload #8
    //   255: astore #9
    //   257: aload_0
    //   258: getfield mCanRemoveViews : Z
    //   261: ifeq -> 277
    //   264: aload #7
    //   266: astore #8
    //   268: iconst_0
    //   269: istore_3
    //   270: aload #10
    //   272: astore #7
    //   274: goto -> 287
    //   277: iconst_0
    //   278: istore_3
    //   279: aload #7
    //   281: astore #8
    //   283: aload #9
    //   285: astore #7
    //   287: aload #7
    //   289: ifnull -> 445
    //   292: iload_3
    //   293: ifne -> 382
    //   296: aload_2
    //   297: getfield values : Ljava/util/Map;
    //   300: ldc 'android:visibility:screenLocation'
    //   302: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   307: checkcast [I
    //   310: astore #8
    //   312: aload #8
    //   314: iconst_0
    //   315: iaload
    //   316: istore #5
    //   318: aload #8
    //   320: iconst_1
    //   321: iaload
    //   322: istore #6
    //   324: iconst_2
    //   325: newarray int
    //   327: astore #8
    //   329: aload_1
    //   330: aload #8
    //   332: invokevirtual getLocationOnScreen : ([I)V
    //   335: aload #7
    //   337: iload #5
    //   339: aload #8
    //   341: iconst_0
    //   342: iaload
    //   343: isub
    //   344: aload #7
    //   346: invokevirtual getLeft : ()I
    //   349: isub
    //   350: invokevirtual offsetLeftAndRight : (I)V
    //   353: aload #7
    //   355: iload #6
    //   357: aload #8
    //   359: iconst_1
    //   360: iaload
    //   361: isub
    //   362: aload #7
    //   364: invokevirtual getTop : ()I
    //   367: isub
    //   368: invokevirtual offsetTopAndBottom : (I)V
    //   371: aload_1
    //   372: invokestatic getOverlay : (Landroid/view/ViewGroup;)Landroidx/transition/ViewGroupOverlayImpl;
    //   375: aload #7
    //   377: invokeinterface add : (Landroid/view/View;)V
    //   382: aload_0
    //   383: aload_1
    //   384: aload #7
    //   386: aload_2
    //   387: aload #4
    //   389: invokevirtual onDisappear : (Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroid/animation/Animator;
    //   392: astore_2
    //   393: iload_3
    //   394: ifne -> 443
    //   397: aload_2
    //   398: ifnonnull -> 415
    //   401: aload_1
    //   402: invokestatic getOverlay : (Landroid/view/ViewGroup;)Landroidx/transition/ViewGroupOverlayImpl;
    //   405: aload #7
    //   407: invokeinterface remove : (Landroid/view/View;)V
    //   412: goto -> 443
    //   415: aload #10
    //   417: getstatic androidx/transition/R$id.save_overlay_view : I
    //   420: aload #7
    //   422: invokevirtual setTag : (ILjava/lang/Object;)V
    //   425: aload_0
    //   426: new androidx/transition/Visibility$1
    //   429: dup
    //   430: aload_0
    //   431: aload_1
    //   432: aload #7
    //   434: aload #10
    //   436: invokespecial <init> : (Landroidx/transition/Visibility;Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)V
    //   439: invokevirtual addListener : (Landroidx/transition/Transition$TransitionListener;)Landroidx/transition/Transition;
    //   442: pop
    //   443: aload_2
    //   444: areturn
    //   445: aload #8
    //   447: ifnull -> 517
    //   450: aload #8
    //   452: invokevirtual getVisibility : ()I
    //   455: istore_3
    //   456: aload #8
    //   458: iconst_0
    //   459: invokestatic setTransitionVisibility : (Landroid/view/View;I)V
    //   462: aload_0
    //   463: aload_1
    //   464: aload #8
    //   466: aload_2
    //   467: aload #4
    //   469: invokevirtual onDisappear : (Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroid/animation/Animator;
    //   472: astore_1
    //   473: aload_1
    //   474: ifnull -> 509
    //   477: new androidx/transition/Visibility$DisappearListener
    //   480: dup
    //   481: aload #8
    //   483: iload #5
    //   485: iconst_1
    //   486: invokespecial <init> : (Landroid/view/View;IZ)V
    //   489: astore_2
    //   490: aload_1
    //   491: aload_2
    //   492: invokevirtual addListener : (Landroid/animation/Animator$AnimatorListener;)V
    //   495: aload_1
    //   496: aload_2
    //   497: invokestatic addPauseListener : (Landroid/animation/Animator;Landroid/animation/AnimatorListenerAdapter;)V
    //   500: aload_0
    //   501: aload_2
    //   502: invokevirtual addListener : (Landroidx/transition/Transition$TransitionListener;)Landroidx/transition/Transition;
    //   505: pop
    //   506: goto -> 515
    //   509: aload #8
    //   511: iload_3
    //   512: invokestatic setTransitionVisibility : (Landroid/view/View;I)V
    //   515: aload_1
    //   516: areturn
    //   517: aconst_null
    //   518: areturn
  }
  
  public void setMode(int paramInt) {
    if ((paramInt & 0xFFFFFFFC) == 0) {
      this.mMode = paramInt;
      return;
    } 
    throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
  }
  
  private static class DisappearListener extends AnimatorListenerAdapter implements Transition.TransitionListener, AnimatorUtils.AnimatorPauseListenerCompat {
    boolean mCanceled = false;
    
    private final int mFinalVisibility;
    
    private boolean mLayoutSuppressed;
    
    private final ViewGroup mParent;
    
    private final boolean mSuppressLayout;
    
    private final View mView;
    
    DisappearListener(View param1View, int param1Int, boolean param1Boolean) {
      this.mView = param1View;
      this.mFinalVisibility = param1Int;
      this.mParent = (ViewGroup)param1View.getParent();
      this.mSuppressLayout = param1Boolean;
      suppressLayout(true);
    }
    
    private void hideViewWhenNotCanceled() {
      if (!this.mCanceled) {
        ViewUtils.setTransitionVisibility(this.mView, this.mFinalVisibility);
        ViewGroup viewGroup = this.mParent;
        if (viewGroup != null)
          viewGroup.invalidate(); 
      } 
      suppressLayout(false);
    }
    
    private void suppressLayout(boolean param1Boolean) {
      if (this.mSuppressLayout && this.mLayoutSuppressed != param1Boolean) {
        ViewGroup viewGroup = this.mParent;
        if (viewGroup != null) {
          this.mLayoutSuppressed = param1Boolean;
          ViewGroupUtils.suppressLayout(viewGroup, param1Boolean);
        } 
      } 
    }
    
    public void onAnimationCancel(Animator param1Animator) {
      this.mCanceled = true;
    }
    
    public void onAnimationEnd(Animator param1Animator) {
      hideViewWhenNotCanceled();
    }
    
    public void onAnimationPause(Animator param1Animator) {
      if (!this.mCanceled)
        ViewUtils.setTransitionVisibility(this.mView, this.mFinalVisibility); 
    }
    
    public void onAnimationRepeat(Animator param1Animator) {}
    
    public void onAnimationResume(Animator param1Animator) {
      if (!this.mCanceled)
        ViewUtils.setTransitionVisibility(this.mView, 0); 
    }
    
    public void onAnimationStart(Animator param1Animator) {}
    
    public void onTransitionCancel(Transition param1Transition) {}
    
    public void onTransitionEnd(Transition param1Transition) {
      hideViewWhenNotCanceled();
      param1Transition.removeListener(this);
    }
    
    public void onTransitionPause(Transition param1Transition) {
      suppressLayout(false);
    }
    
    public void onTransitionResume(Transition param1Transition) {
      suppressLayout(true);
    }
    
    public void onTransitionStart(Transition param1Transition) {}
  }
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface Mode {}
  
  private static class VisibilityInfo {
    ViewGroup mEndParent;
    
    int mEndVisibility;
    
    boolean mFadeIn;
    
    ViewGroup mStartParent;
    
    int mStartVisibility;
    
    boolean mVisibilityChange;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\transition\Visibility.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */