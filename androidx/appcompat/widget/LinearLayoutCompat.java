package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.R;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class LinearLayoutCompat extends ViewGroup {
  private static final String ACCESSIBILITY_CLASS_NAME = "androidx.appcompat.widget.LinearLayoutCompat";
  
  public static final int HORIZONTAL = 0;
  
  private static final int INDEX_BOTTOM = 2;
  
  private static final int INDEX_CENTER_VERTICAL = 0;
  
  private static final int INDEX_FILL = 3;
  
  private static final int INDEX_TOP = 1;
  
  public static final int SHOW_DIVIDER_BEGINNING = 1;
  
  public static final int SHOW_DIVIDER_END = 4;
  
  public static final int SHOW_DIVIDER_MIDDLE = 2;
  
  public static final int SHOW_DIVIDER_NONE = 0;
  
  public static final int VERTICAL = 1;
  
  private static final int VERTICAL_GRAVITY_COUNT = 4;
  
  private boolean mBaselineAligned = true;
  
  private int mBaselineAlignedChildIndex = -1;
  
  private int mBaselineChildTop = 0;
  
  private Drawable mDivider;
  
  private int mDividerHeight;
  
  private int mDividerPadding;
  
  private int mDividerWidth;
  
  private int mGravity = 8388659;
  
  private int[] mMaxAscent;
  
  private int[] mMaxDescent;
  
  private int mOrientation;
  
  private int mShowDividers;
  
  private int mTotalLength;
  
  private boolean mUseLargestChild;
  
  private float mWeightSum;
  
  public LinearLayoutCompat(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public LinearLayoutCompat(Context paramContext, AttributeSet paramAttributeSet) {
    this(paramContext, paramAttributeSet, 0);
  }
  
  public LinearLayoutCompat(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(paramContext, paramAttributeSet, paramInt);
    TintTypedArray tintTypedArray = TintTypedArray.obtainStyledAttributes(paramContext, paramAttributeSet, R.styleable.LinearLayoutCompat, paramInt, 0);
    ViewCompat.saveAttributeDataForStyleable((View)this, paramContext, R.styleable.LinearLayoutCompat, paramAttributeSet, tintTypedArray.getWrappedTypeArray(), paramInt, 0);
    paramInt = tintTypedArray.getInt(R.styleable.LinearLayoutCompat_android_orientation, -1);
    if (paramInt >= 0)
      setOrientation(paramInt); 
    paramInt = tintTypedArray.getInt(R.styleable.LinearLayoutCompat_android_gravity, -1);
    if (paramInt >= 0)
      setGravity(paramInt); 
    boolean bool = tintTypedArray.getBoolean(R.styleable.LinearLayoutCompat_android_baselineAligned, true);
    if (!bool)
      setBaselineAligned(bool); 
    this.mWeightSum = tintTypedArray.getFloat(R.styleable.LinearLayoutCompat_android_weightSum, -1.0F);
    this.mBaselineAlignedChildIndex = tintTypedArray.getInt(R.styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
    this.mUseLargestChild = tintTypedArray.getBoolean(R.styleable.LinearLayoutCompat_measureWithLargestChild, false);
    setDividerDrawable(tintTypedArray.getDrawable(R.styleable.LinearLayoutCompat_divider));
    this.mShowDividers = tintTypedArray.getInt(R.styleable.LinearLayoutCompat_showDividers, 0);
    this.mDividerPadding = tintTypedArray.getDimensionPixelSize(R.styleable.LinearLayoutCompat_dividerPadding, 0);
    tintTypedArray.recycle();
  }
  
  private void forceUniformHeight(int paramInt1, int paramInt2) {
    int i = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
    for (byte b = 0; b < paramInt1; b++) {
      View view = getVirtualChildAt(b);
      if (view.getVisibility() != 8) {
        LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
        if (layoutParams.height == -1) {
          int j = layoutParams.width;
          layoutParams.width = view.getMeasuredWidth();
          measureChildWithMargins(view, paramInt2, 0, i, 0);
          layoutParams.width = j;
        } 
      } 
    } 
  }
  
  private void forceUniformWidth(int paramInt1, int paramInt2) {
    int i = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
    for (byte b = 0; b < paramInt1; b++) {
      View view = getVirtualChildAt(b);
      if (view.getVisibility() != 8) {
        LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
        if (layoutParams.width == -1) {
          int j = layoutParams.height;
          layoutParams.height = view.getMeasuredHeight();
          measureChildWithMargins(view, i, 0, paramInt2, 0);
          layoutParams.height = j;
        } 
      } 
    } 
  }
  
  private void setChildFrame(View paramView, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    paramView.layout(paramInt1, paramInt2, paramInt3 + paramInt1, paramInt4 + paramInt2);
  }
  
  protected boolean checkLayoutParams(ViewGroup.LayoutParams paramLayoutParams) {
    return paramLayoutParams instanceof LayoutParams;
  }
  
  void drawDividersHorizontal(Canvas paramCanvas) {
    int j = getVirtualChildCount();
    boolean bool = ViewUtils.isLayoutRtl((View)this);
    int i;
    for (i = 0; i < j; i++) {
      View view = getVirtualChildAt(i);
      if (view != null && view.getVisibility() != 8 && hasDividerBeforeChildAt(i)) {
        int k;
        LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
        if (bool) {
          k = view.getRight() + layoutParams.rightMargin;
        } else {
          k = view.getLeft() - layoutParams.leftMargin - this.mDividerWidth;
        } 
        drawVerticalDivider(paramCanvas, k);
      } 
    } 
    if (hasDividerBeforeChildAt(j)) {
      View view = getVirtualChildAt(j - 1);
      if (view == null) {
        if (bool) {
          i = getPaddingLeft();
        } else {
          i = getWidth() - getPaddingRight();
          int k = this.mDividerWidth;
          i -= k;
        } 
      } else {
        int k;
        LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
        if (bool) {
          i = view.getLeft() - layoutParams.leftMargin;
          k = this.mDividerWidth;
        } else {
          i = view.getRight() + layoutParams.rightMargin;
          drawVerticalDivider(paramCanvas, i);
        } 
        i -= k;
      } 
    } else {
      return;
    } 
    drawVerticalDivider(paramCanvas, i);
  }
  
  void drawDividersVertical(Canvas paramCanvas) {
    int j = getVirtualChildCount();
    int i;
    for (i = 0; i < j; i++) {
      View view = getVirtualChildAt(i);
      if (view != null && view.getVisibility() != 8 && hasDividerBeforeChildAt(i)) {
        LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
        drawHorizontalDivider(paramCanvas, view.getTop() - layoutParams.topMargin - this.mDividerHeight);
      } 
    } 
    if (hasDividerBeforeChildAt(j)) {
      View view = getVirtualChildAt(j - 1);
      if (view == null) {
        i = getHeight() - getPaddingBottom() - this.mDividerHeight;
      } else {
        LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
        i = view.getBottom() + layoutParams.bottomMargin;
      } 
      drawHorizontalDivider(paramCanvas, i);
    } 
  }
  
  void drawHorizontalDivider(Canvas paramCanvas, int paramInt) {
    this.mDivider.setBounds(getPaddingLeft() + this.mDividerPadding, paramInt, getWidth() - getPaddingRight() - this.mDividerPadding, this.mDividerHeight + paramInt);
    this.mDivider.draw(paramCanvas);
  }
  
  void drawVerticalDivider(Canvas paramCanvas, int paramInt) {
    this.mDivider.setBounds(paramInt, getPaddingTop() + this.mDividerPadding, this.mDividerWidth + paramInt, getHeight() - getPaddingBottom() - this.mDividerPadding);
    this.mDivider.draw(paramCanvas);
  }
  
  protected LayoutParams generateDefaultLayoutParams() {
    int i = this.mOrientation;
    return (i == 0) ? new LayoutParams(-2, -2) : ((i == 1) ? new LayoutParams(-1, -2) : null);
  }
  
  public LayoutParams generateLayoutParams(AttributeSet paramAttributeSet) {
    return new LayoutParams(getContext(), paramAttributeSet);
  }
  
  protected LayoutParams generateLayoutParams(ViewGroup.LayoutParams paramLayoutParams) {
    return new LayoutParams(paramLayoutParams);
  }
  
  public int getBaseline() {
    if (this.mBaselineAlignedChildIndex < 0)
      return super.getBaseline(); 
    int j = getChildCount();
    int i = this.mBaselineAlignedChildIndex;
    if (j > i) {
      View view = getChildAt(i);
      int k = view.getBaseline();
      if (k == -1) {
        if (this.mBaselineAlignedChildIndex == 0)
          return -1; 
        throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
      } 
      j = this.mBaselineChildTop;
      i = j;
      if (this.mOrientation == 1) {
        int m = this.mGravity & 0x70;
        i = j;
        if (m != 48)
          if (m != 16) {
            if (m != 80) {
              i = j;
            } else {
              i = getBottom() - getTop() - getPaddingBottom() - this.mTotalLength;
            } 
          } else {
            i = j + (getBottom() - getTop() - getPaddingTop() - getPaddingBottom() - this.mTotalLength) / 2;
          }  
      } 
      return i + ((LayoutParams)view.getLayoutParams()).topMargin + k;
    } 
    throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
  }
  
  public int getBaselineAlignedChildIndex() {
    return this.mBaselineAlignedChildIndex;
  }
  
  int getChildrenSkipCount(View paramView, int paramInt) {
    return 0;
  }
  
  public Drawable getDividerDrawable() {
    return this.mDivider;
  }
  
  public int getDividerPadding() {
    return this.mDividerPadding;
  }
  
  public int getDividerWidth() {
    return this.mDividerWidth;
  }
  
  public int getGravity() {
    return this.mGravity;
  }
  
  int getLocationOffset(View paramView) {
    return 0;
  }
  
  int getNextLocationOffset(View paramView) {
    return 0;
  }
  
  public int getOrientation() {
    return this.mOrientation;
  }
  
  public int getShowDividers() {
    return this.mShowDividers;
  }
  
  View getVirtualChildAt(int paramInt) {
    return getChildAt(paramInt);
  }
  
  int getVirtualChildCount() {
    return getChildCount();
  }
  
  public float getWeightSum() {
    return this.mWeightSum;
  }
  
  protected boolean hasDividerBeforeChildAt(int paramInt) {
    boolean bool3 = false;
    boolean bool2 = false;
    boolean bool1 = false;
    if (paramInt == 0) {
      if ((this.mShowDividers & 0x1) != 0)
        bool1 = true; 
      return bool1;
    } 
    if (paramInt == getChildCount()) {
      bool1 = bool3;
      if ((this.mShowDividers & 0x4) != 0)
        bool1 = true; 
      return bool1;
    } 
    bool1 = bool2;
    if ((this.mShowDividers & 0x2) != 0) {
      paramInt--;
      while (true) {
        bool1 = bool2;
        if (paramInt >= 0) {
          if (getChildAt(paramInt).getVisibility() != 8) {
            bool1 = true;
            break;
          } 
          paramInt--;
          continue;
        } 
        break;
      } 
    } 
    return bool1;
  }
  
  public boolean isBaselineAligned() {
    return this.mBaselineAligned;
  }
  
  public boolean isMeasureWithLargestChildEnabled() {
    return this.mUseLargestChild;
  }
  
  void layoutHorizontal(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    byte b1;
    byte b2;
    boolean bool2 = ViewUtils.isLayoutRtl((View)this);
    int k = getPaddingTop();
    int m = paramInt4 - paramInt2;
    int n = getPaddingBottom();
    int i1 = getPaddingBottom();
    int j = getVirtualChildCount();
    paramInt2 = this.mGravity;
    paramInt4 = paramInt2 & 0x70;
    boolean bool1 = this.mBaselineAligned;
    int[] arrayOfInt1 = this.mMaxAscent;
    int[] arrayOfInt2 = this.mMaxDescent;
    paramInt2 = GravityCompat.getAbsoluteGravity(0x800007 & paramInt2, ViewCompat.getLayoutDirection((View)this));
    boolean bool = true;
    if (paramInt2 != 1) {
      if (paramInt2 != 5) {
        paramInt2 = getPaddingLeft();
      } else {
        paramInt2 = getPaddingLeft() + paramInt3 - paramInt1 - this.mTotalLength;
      } 
    } else {
      paramInt2 = getPaddingLeft() + (paramInt3 - paramInt1 - this.mTotalLength) / 2;
    } 
    if (bool2) {
      b1 = j - 1;
      b2 = -1;
    } else {
      b1 = 0;
      b2 = 1;
    } 
    int i = 0;
    paramInt3 = paramInt4;
    paramInt4 = k;
    while (i < j) {
      int i2 = b1 + b2 * i;
      View view = getVirtualChildAt(i2);
      if (view == null) {
        paramInt2 += measureNullChild(i2);
      } else if (view.getVisibility() != 8) {
        int i5 = view.getMeasuredWidth();
        int i6 = view.getMeasuredHeight();
        LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
        if (bool1 && layoutParams.height != -1) {
          i3 = view.getBaseline();
        } else {
          i3 = -1;
        } 
        int i4 = layoutParams.gravity;
        paramInt1 = i4;
        if (i4 < 0)
          paramInt1 = paramInt3; 
        paramInt1 &= 0x70;
        if (paramInt1 != 16) {
          if (paramInt1 != 48) {
            if (paramInt1 != 80) {
              paramInt1 = paramInt4;
            } else {
              i4 = m - n - i6 - layoutParams.bottomMargin;
              paramInt1 = i4;
              if (i3 != -1) {
                paramInt1 = view.getMeasuredHeight();
                paramInt1 = i4 - arrayOfInt2[2] - paramInt1 - i3;
              } 
            } 
          } else {
            i4 = layoutParams.topMargin + paramInt4;
            paramInt1 = i4;
            if (i3 != -1)
              paramInt1 = i4 + arrayOfInt1[1] - i3; 
          } 
        } else {
          paramInt1 = (m - k - i1 - i6) / 2 + paramInt4 + layoutParams.topMargin - layoutParams.bottomMargin;
        } 
        bool = true;
        int i3 = paramInt2;
        if (hasDividerBeforeChildAt(i2))
          i3 = paramInt2 + this.mDividerWidth; 
        paramInt2 = layoutParams.leftMargin + i3;
        setChildFrame(view, paramInt2 + getLocationOffset(view), paramInt1, i5, i6);
        paramInt1 = layoutParams.rightMargin;
        i3 = getNextLocationOffset(view);
        i += getChildrenSkipCount(view, i2);
        paramInt2 += i5 + paramInt1 + i3;
      } else {
        bool = true;
      } 
      i++;
    } 
  }
  
  void layoutVertical(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    int i = getPaddingLeft();
    int m = paramInt3 - paramInt1;
    int i1 = getPaddingRight();
    int n = getPaddingRight();
    int k = getVirtualChildCount();
    int j = this.mGravity;
    paramInt1 = j & 0x70;
    if (paramInt1 != 16) {
      if (paramInt1 != 80) {
        paramInt1 = getPaddingTop();
      } else {
        paramInt1 = getPaddingTop() + paramInt4 - paramInt2 - this.mTotalLength;
      } 
    } else {
      paramInt1 = getPaddingTop() + (paramInt4 - paramInt2 - this.mTotalLength) / 2;
    } 
    for (paramInt2 = 0; paramInt2 < k; paramInt2++) {
      View view = getVirtualChildAt(paramInt2);
      if (view == null) {
        paramInt3 = paramInt1 + measureNullChild(paramInt2);
      } else {
        paramInt3 = paramInt1;
        if (view.getVisibility() != 8) {
          int i3 = view.getMeasuredWidth();
          int i2 = view.getMeasuredHeight();
          LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
          paramInt4 = layoutParams.gravity;
          paramInt3 = paramInt4;
          if (paramInt4 < 0)
            paramInt3 = j & 0x800007; 
          paramInt3 = GravityCompat.getAbsoluteGravity(paramInt3, ViewCompat.getLayoutDirection((View)this)) & 0x7;
          if (paramInt3 != 1) {
            if (paramInt3 != 5) {
              paramInt3 = layoutParams.leftMargin + i;
            } else {
              paramInt3 = m - i1 - i3;
              paramInt4 = layoutParams.rightMargin;
              paramInt3 -= paramInt4;
            } 
          } else {
            paramInt3 = (m - i - n - i3) / 2 + i + layoutParams.leftMargin;
            paramInt4 = layoutParams.rightMargin;
            paramInt3 -= paramInt4;
          } 
          paramInt4 = paramInt1;
          if (hasDividerBeforeChildAt(paramInt2))
            paramInt4 = paramInt1 + this.mDividerHeight; 
          paramInt1 = paramInt4 + layoutParams.topMargin;
          setChildFrame(view, paramInt3, paramInt1 + getLocationOffset(view), i3, i2);
          paramInt4 = layoutParams.bottomMargin;
          paramInt3 = getNextLocationOffset(view);
          paramInt2 += getChildrenSkipCount(view, paramInt2);
          paramInt1 += i2 + paramInt4 + paramInt3;
          continue;
        } 
      } 
      paramInt1 = paramInt3;
      continue;
    } 
  }
  
  void measureChildBeforeLayout(View paramView, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
    measureChildWithMargins(paramView, paramInt2, paramInt3, paramInt4, paramInt5);
  }
  
  void measureHorizontal(int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload_0
    //   1: iconst_0
    //   2: putfield mTotalLength : I
    //   5: aload_0
    //   6: invokevirtual getVirtualChildCount : ()I
    //   9: istore #16
    //   11: iload_1
    //   12: invokestatic getMode : (I)I
    //   15: istore #23
    //   17: iload_2
    //   18: invokestatic getMode : (I)I
    //   21: istore #22
    //   23: aload_0
    //   24: getfield mMaxAscent : [I
    //   27: ifnull -> 37
    //   30: aload_0
    //   31: getfield mMaxDescent : [I
    //   34: ifnonnull -> 51
    //   37: aload_0
    //   38: iconst_4
    //   39: newarray int
    //   41: putfield mMaxAscent : [I
    //   44: aload_0
    //   45: iconst_4
    //   46: newarray int
    //   48: putfield mMaxDescent : [I
    //   51: aload_0
    //   52: getfield mMaxAscent : [I
    //   55: astore #27
    //   57: aload_0
    //   58: getfield mMaxDescent : [I
    //   61: astore #26
    //   63: aload #27
    //   65: iconst_3
    //   66: iconst_m1
    //   67: iastore
    //   68: aload #27
    //   70: iconst_2
    //   71: iconst_m1
    //   72: iastore
    //   73: aload #27
    //   75: iconst_1
    //   76: iconst_m1
    //   77: iastore
    //   78: aload #27
    //   80: iconst_0
    //   81: iconst_m1
    //   82: iastore
    //   83: aload #26
    //   85: iconst_3
    //   86: iconst_m1
    //   87: iastore
    //   88: aload #26
    //   90: iconst_2
    //   91: iconst_m1
    //   92: iastore
    //   93: aload #26
    //   95: iconst_1
    //   96: iconst_m1
    //   97: iastore
    //   98: aload #26
    //   100: iconst_0
    //   101: iconst_m1
    //   102: iastore
    //   103: aload_0
    //   104: getfield mBaselineAligned : Z
    //   107: istore #24
    //   109: aload_0
    //   110: getfield mUseLargestChild : Z
    //   113: istore #25
    //   115: ldc 1073741824
    //   117: istore #14
    //   119: iload #23
    //   121: ldc 1073741824
    //   123: if_icmpne -> 132
    //   126: iconst_1
    //   127: istore #15
    //   129: goto -> 135
    //   132: iconst_0
    //   133: istore #15
    //   135: iconst_0
    //   136: istore #8
    //   138: iconst_0
    //   139: istore #7
    //   141: iload #7
    //   143: istore #9
    //   145: iload #9
    //   147: istore #6
    //   149: iload #6
    //   151: istore #11
    //   153: iload #11
    //   155: istore #12
    //   157: iload #12
    //   159: istore #13
    //   161: iload #13
    //   163: istore #10
    //   165: iconst_1
    //   166: istore #5
    //   168: fconst_0
    //   169: fstore_3
    //   170: iload #8
    //   172: iload #16
    //   174: if_icmpge -> 883
    //   177: aload_0
    //   178: iload #8
    //   180: invokevirtual getVirtualChildAt : (I)Landroid/view/View;
    //   183: astore #29
    //   185: aload #29
    //   187: ifnonnull -> 220
    //   190: aload_0
    //   191: aload_0
    //   192: getfield mTotalLength : I
    //   195: aload_0
    //   196: iload #8
    //   198: invokevirtual measureNullChild : (I)I
    //   201: iadd
    //   202: putfield mTotalLength : I
    //   205: iload #8
    //   207: istore #17
    //   209: iload #14
    //   211: istore #8
    //   213: iload #17
    //   215: istore #14
    //   217: goto -> 866
    //   220: aload #29
    //   222: invokevirtual getVisibility : ()I
    //   225: bipush #8
    //   227: if_icmpne -> 246
    //   230: iload #8
    //   232: aload_0
    //   233: aload #29
    //   235: iload #8
    //   237: invokevirtual getChildrenSkipCount : (Landroid/view/View;I)I
    //   240: iadd
    //   241: istore #8
    //   243: goto -> 205
    //   246: aload_0
    //   247: iload #8
    //   249: invokevirtual hasDividerBeforeChildAt : (I)Z
    //   252: ifeq -> 268
    //   255: aload_0
    //   256: aload_0
    //   257: getfield mTotalLength : I
    //   260: aload_0
    //   261: getfield mDividerWidth : I
    //   264: iadd
    //   265: putfield mTotalLength : I
    //   268: aload #29
    //   270: invokevirtual getLayoutParams : ()Landroid/view/ViewGroup$LayoutParams;
    //   273: checkcast androidx/appcompat/widget/LinearLayoutCompat$LayoutParams
    //   276: astore #28
    //   278: fload_3
    //   279: aload #28
    //   281: getfield weight : F
    //   284: fadd
    //   285: fstore_3
    //   286: iload #23
    //   288: iload #14
    //   290: if_icmpne -> 402
    //   293: aload #28
    //   295: getfield width : I
    //   298: ifne -> 402
    //   301: aload #28
    //   303: getfield weight : F
    //   306: fconst_0
    //   307: fcmpl
    //   308: ifle -> 402
    //   311: iload #15
    //   313: ifeq -> 339
    //   316: aload_0
    //   317: aload_0
    //   318: getfield mTotalLength : I
    //   321: aload #28
    //   323: getfield leftMargin : I
    //   326: aload #28
    //   328: getfield rightMargin : I
    //   331: iadd
    //   332: iadd
    //   333: putfield mTotalLength : I
    //   336: goto -> 368
    //   339: aload_0
    //   340: getfield mTotalLength : I
    //   343: istore #14
    //   345: aload_0
    //   346: iload #14
    //   348: aload #28
    //   350: getfield leftMargin : I
    //   353: iload #14
    //   355: iadd
    //   356: aload #28
    //   358: getfield rightMargin : I
    //   361: iadd
    //   362: invokestatic max : (II)I
    //   365: putfield mTotalLength : I
    //   368: iload #24
    //   370: ifeq -> 396
    //   373: iconst_0
    //   374: iconst_0
    //   375: invokestatic makeMeasureSpec : (II)I
    //   378: istore #14
    //   380: aload #29
    //   382: iload #14
    //   384: iload #14
    //   386: invokevirtual measure : (II)V
    //   389: iload #7
    //   391: istore #14
    //   393: goto -> 586
    //   396: iconst_1
    //   397: istore #12
    //   399: goto -> 590
    //   402: aload #28
    //   404: getfield width : I
    //   407: ifne -> 433
    //   410: aload #28
    //   412: getfield weight : F
    //   415: fconst_0
    //   416: fcmpl
    //   417: ifle -> 433
    //   420: aload #28
    //   422: bipush #-2
    //   424: putfield width : I
    //   427: iconst_0
    //   428: istore #14
    //   430: goto -> 438
    //   433: ldc_w -2147483648
    //   436: istore #14
    //   438: fload_3
    //   439: fconst_0
    //   440: fcmpl
    //   441: ifne -> 453
    //   444: aload_0
    //   445: getfield mTotalLength : I
    //   448: istore #17
    //   450: goto -> 456
    //   453: iconst_0
    //   454: istore #17
    //   456: aload_0
    //   457: aload #29
    //   459: iload #8
    //   461: iload_1
    //   462: iload #17
    //   464: iload_2
    //   465: iconst_0
    //   466: invokevirtual measureChildBeforeLayout : (Landroid/view/View;IIIII)V
    //   469: iload #14
    //   471: ldc_w -2147483648
    //   474: if_icmpeq -> 484
    //   477: aload #28
    //   479: iload #14
    //   481: putfield width : I
    //   484: aload #29
    //   486: invokevirtual getMeasuredWidth : ()I
    //   489: istore #17
    //   491: iload #15
    //   493: ifeq -> 529
    //   496: aload_0
    //   497: aload_0
    //   498: getfield mTotalLength : I
    //   501: aload #28
    //   503: getfield leftMargin : I
    //   506: iload #17
    //   508: iadd
    //   509: aload #28
    //   511: getfield rightMargin : I
    //   514: iadd
    //   515: aload_0
    //   516: aload #29
    //   518: invokevirtual getNextLocationOffset : (Landroid/view/View;)I
    //   521: iadd
    //   522: iadd
    //   523: putfield mTotalLength : I
    //   526: goto -> 568
    //   529: aload_0
    //   530: getfield mTotalLength : I
    //   533: istore #14
    //   535: aload_0
    //   536: iload #14
    //   538: iload #14
    //   540: iload #17
    //   542: iadd
    //   543: aload #28
    //   545: getfield leftMargin : I
    //   548: iadd
    //   549: aload #28
    //   551: getfield rightMargin : I
    //   554: iadd
    //   555: aload_0
    //   556: aload #29
    //   558: invokevirtual getNextLocationOffset : (Landroid/view/View;)I
    //   561: iadd
    //   562: invokestatic max : (II)I
    //   565: putfield mTotalLength : I
    //   568: iload #7
    //   570: istore #14
    //   572: iload #25
    //   574: ifeq -> 586
    //   577: iload #17
    //   579: iload #7
    //   581: invokestatic max : (II)I
    //   584: istore #14
    //   586: iload #14
    //   588: istore #7
    //   590: ldc 1073741824
    //   592: istore #19
    //   594: iload #22
    //   596: ldc 1073741824
    //   598: if_icmpeq -> 619
    //   601: aload #28
    //   603: getfield height : I
    //   606: iconst_m1
    //   607: if_icmpne -> 619
    //   610: iconst_1
    //   611: istore #14
    //   613: iconst_1
    //   614: istore #10
    //   616: goto -> 622
    //   619: iconst_0
    //   620: istore #14
    //   622: aload #28
    //   624: getfield topMargin : I
    //   627: aload #28
    //   629: getfield bottomMargin : I
    //   632: iadd
    //   633: istore #18
    //   635: aload #29
    //   637: invokevirtual getMeasuredHeight : ()I
    //   640: iload #18
    //   642: iadd
    //   643: istore #17
    //   645: iload #13
    //   647: aload #29
    //   649: invokevirtual getMeasuredState : ()I
    //   652: invokestatic combineMeasuredStates : (II)I
    //   655: istore #20
    //   657: iload #24
    //   659: ifeq -> 746
    //   662: aload #29
    //   664: invokevirtual getBaseline : ()I
    //   667: istore #21
    //   669: iload #21
    //   671: iconst_m1
    //   672: if_icmpeq -> 746
    //   675: aload #28
    //   677: getfield gravity : I
    //   680: ifge -> 692
    //   683: aload_0
    //   684: getfield mGravity : I
    //   687: istore #13
    //   689: goto -> 699
    //   692: aload #28
    //   694: getfield gravity : I
    //   697: istore #13
    //   699: iload #13
    //   701: bipush #112
    //   703: iand
    //   704: iconst_4
    //   705: ishr
    //   706: bipush #-2
    //   708: iand
    //   709: iconst_1
    //   710: ishr
    //   711: istore #13
    //   713: aload #27
    //   715: iload #13
    //   717: aload #27
    //   719: iload #13
    //   721: iaload
    //   722: iload #21
    //   724: invokestatic max : (II)I
    //   727: iastore
    //   728: aload #26
    //   730: iload #13
    //   732: aload #26
    //   734: iload #13
    //   736: iaload
    //   737: iload #17
    //   739: iload #21
    //   741: isub
    //   742: invokestatic max : (II)I
    //   745: iastore
    //   746: iload #9
    //   748: iload #17
    //   750: invokestatic max : (II)I
    //   753: istore #21
    //   755: iload #5
    //   757: ifeq -> 775
    //   760: aload #28
    //   762: getfield height : I
    //   765: iconst_m1
    //   766: if_icmpne -> 775
    //   769: iconst_1
    //   770: istore #5
    //   772: goto -> 778
    //   775: iconst_0
    //   776: istore #5
    //   778: aload #28
    //   780: getfield weight : F
    //   783: fconst_0
    //   784: fcmpl
    //   785: ifle -> 812
    //   788: iload #14
    //   790: ifeq -> 800
    //   793: iload #18
    //   795: istore #17
    //   797: goto -> 800
    //   800: iload #11
    //   802: iload #17
    //   804: invokestatic max : (II)I
    //   807: istore #9
    //   809: goto -> 837
    //   812: iload #14
    //   814: ifeq -> 820
    //   817: goto -> 824
    //   820: iload #17
    //   822: istore #18
    //   824: iload #6
    //   826: iload #18
    //   828: invokestatic max : (II)I
    //   831: istore #6
    //   833: iload #11
    //   835: istore #9
    //   837: aload_0
    //   838: aload #29
    //   840: iload #8
    //   842: invokevirtual getChildrenSkipCount : (Landroid/view/View;I)I
    //   845: iload #8
    //   847: iadd
    //   848: istore #14
    //   850: iload #20
    //   852: istore #13
    //   854: iload #9
    //   856: istore #11
    //   858: iload #21
    //   860: istore #9
    //   862: iload #19
    //   864: istore #8
    //   866: iload #8
    //   868: istore #17
    //   870: iload #14
    //   872: iconst_1
    //   873: iadd
    //   874: istore #8
    //   876: iload #17
    //   878: istore #14
    //   880: goto -> 170
    //   883: aload_0
    //   884: getfield mTotalLength : I
    //   887: ifle -> 912
    //   890: aload_0
    //   891: iload #16
    //   893: invokevirtual hasDividerBeforeChildAt : (I)Z
    //   896: ifeq -> 912
    //   899: aload_0
    //   900: aload_0
    //   901: getfield mTotalLength : I
    //   904: aload_0
    //   905: getfield mDividerWidth : I
    //   908: iadd
    //   909: putfield mTotalLength : I
    //   912: aload #27
    //   914: iconst_1
    //   915: iaload
    //   916: iconst_m1
    //   917: if_icmpne -> 950
    //   920: aload #27
    //   922: iconst_0
    //   923: iaload
    //   924: iconst_m1
    //   925: if_icmpne -> 950
    //   928: aload #27
    //   930: iconst_2
    //   931: iaload
    //   932: iconst_m1
    //   933: if_icmpne -> 950
    //   936: aload #27
    //   938: iconst_3
    //   939: iaload
    //   940: iconst_m1
    //   941: if_icmpeq -> 947
    //   944: goto -> 950
    //   947: goto -> 1008
    //   950: iload #9
    //   952: aload #27
    //   954: iconst_3
    //   955: iaload
    //   956: aload #27
    //   958: iconst_0
    //   959: iaload
    //   960: aload #27
    //   962: iconst_1
    //   963: iaload
    //   964: aload #27
    //   966: iconst_2
    //   967: iaload
    //   968: invokestatic max : (II)I
    //   971: invokestatic max : (II)I
    //   974: invokestatic max : (II)I
    //   977: aload #26
    //   979: iconst_3
    //   980: iaload
    //   981: aload #26
    //   983: iconst_0
    //   984: iaload
    //   985: aload #26
    //   987: iconst_1
    //   988: iaload
    //   989: aload #26
    //   991: iconst_2
    //   992: iaload
    //   993: invokestatic max : (II)I
    //   996: invokestatic max : (II)I
    //   999: invokestatic max : (II)I
    //   1002: iadd
    //   1003: invokestatic max : (II)I
    //   1006: istore #9
    //   1008: iload #9
    //   1010: istore #14
    //   1012: iload #25
    //   1014: ifeq -> 1203
    //   1017: iload #23
    //   1019: ldc_w -2147483648
    //   1022: if_icmpeq -> 1034
    //   1025: iload #9
    //   1027: istore #14
    //   1029: iload #23
    //   1031: ifne -> 1203
    //   1034: aload_0
    //   1035: iconst_0
    //   1036: putfield mTotalLength : I
    //   1039: iconst_0
    //   1040: istore #8
    //   1042: iload #9
    //   1044: istore #14
    //   1046: iload #8
    //   1048: iload #16
    //   1050: if_icmpge -> 1203
    //   1053: aload_0
    //   1054: iload #8
    //   1056: invokevirtual getVirtualChildAt : (I)Landroid/view/View;
    //   1059: astore #28
    //   1061: aload #28
    //   1063: ifnonnull -> 1084
    //   1066: aload_0
    //   1067: aload_0
    //   1068: getfield mTotalLength : I
    //   1071: aload_0
    //   1072: iload #8
    //   1074: invokevirtual measureNullChild : (I)I
    //   1077: iadd
    //   1078: putfield mTotalLength : I
    //   1081: goto -> 1107
    //   1084: aload #28
    //   1086: invokevirtual getVisibility : ()I
    //   1089: bipush #8
    //   1091: if_icmpne -> 1110
    //   1094: iload #8
    //   1096: aload_0
    //   1097: aload #28
    //   1099: iload #8
    //   1101: invokevirtual getChildrenSkipCount : (Landroid/view/View;I)I
    //   1104: iadd
    //   1105: istore #8
    //   1107: goto -> 1197
    //   1110: aload #28
    //   1112: invokevirtual getLayoutParams : ()Landroid/view/ViewGroup$LayoutParams;
    //   1115: checkcast androidx/appcompat/widget/LinearLayoutCompat$LayoutParams
    //   1118: astore #29
    //   1120: iload #15
    //   1122: ifeq -> 1158
    //   1125: aload_0
    //   1126: aload_0
    //   1127: getfield mTotalLength : I
    //   1130: aload #29
    //   1132: getfield leftMargin : I
    //   1135: iload #7
    //   1137: iadd
    //   1138: aload #29
    //   1140: getfield rightMargin : I
    //   1143: iadd
    //   1144: aload_0
    //   1145: aload #28
    //   1147: invokevirtual getNextLocationOffset : (Landroid/view/View;)I
    //   1150: iadd
    //   1151: iadd
    //   1152: putfield mTotalLength : I
    //   1155: goto -> 1107
    //   1158: aload_0
    //   1159: getfield mTotalLength : I
    //   1162: istore #14
    //   1164: aload_0
    //   1165: iload #14
    //   1167: iload #14
    //   1169: iload #7
    //   1171: iadd
    //   1172: aload #29
    //   1174: getfield leftMargin : I
    //   1177: iadd
    //   1178: aload #29
    //   1180: getfield rightMargin : I
    //   1183: iadd
    //   1184: aload_0
    //   1185: aload #28
    //   1187: invokevirtual getNextLocationOffset : (Landroid/view/View;)I
    //   1190: iadd
    //   1191: invokestatic max : (II)I
    //   1194: putfield mTotalLength : I
    //   1197: iinc #8, 1
    //   1200: goto -> 1042
    //   1203: aload_0
    //   1204: getfield mTotalLength : I
    //   1207: aload_0
    //   1208: invokevirtual getPaddingLeft : ()I
    //   1211: aload_0
    //   1212: invokevirtual getPaddingRight : ()I
    //   1215: iadd
    //   1216: iadd
    //   1217: istore #8
    //   1219: aload_0
    //   1220: iload #8
    //   1222: putfield mTotalLength : I
    //   1225: iload #8
    //   1227: aload_0
    //   1228: invokevirtual getSuggestedMinimumWidth : ()I
    //   1231: invokestatic max : (II)I
    //   1234: iload_1
    //   1235: iconst_0
    //   1236: invokestatic resolveSizeAndState : (III)I
    //   1239: istore #18
    //   1241: ldc_w 16777215
    //   1244: iload #18
    //   1246: iand
    //   1247: aload_0
    //   1248: getfield mTotalLength : I
    //   1251: isub
    //   1252: istore #17
    //   1254: iload #12
    //   1256: ifne -> 1389
    //   1259: iload #17
    //   1261: ifeq -> 1273
    //   1264: fload_3
    //   1265: fconst_0
    //   1266: fcmpl
    //   1267: ifle -> 1273
    //   1270: goto -> 1389
    //   1273: iload #6
    //   1275: iload #11
    //   1277: invokestatic max : (II)I
    //   1280: istore #9
    //   1282: iload #25
    //   1284: ifeq -> 1374
    //   1287: iload #23
    //   1289: ldc 1073741824
    //   1291: if_icmpeq -> 1374
    //   1294: iconst_0
    //   1295: istore #6
    //   1297: iload #6
    //   1299: iload #16
    //   1301: if_icmpge -> 1374
    //   1304: aload_0
    //   1305: iload #6
    //   1307: invokevirtual getVirtualChildAt : (I)Landroid/view/View;
    //   1310: astore #26
    //   1312: aload #26
    //   1314: ifnull -> 1368
    //   1317: aload #26
    //   1319: invokevirtual getVisibility : ()I
    //   1322: bipush #8
    //   1324: if_icmpne -> 1330
    //   1327: goto -> 1368
    //   1330: aload #26
    //   1332: invokevirtual getLayoutParams : ()Landroid/view/ViewGroup$LayoutParams;
    //   1335: checkcast androidx/appcompat/widget/LinearLayoutCompat$LayoutParams
    //   1338: getfield weight : F
    //   1341: fconst_0
    //   1342: fcmpl
    //   1343: ifle -> 1368
    //   1346: aload #26
    //   1348: iload #7
    //   1350: ldc 1073741824
    //   1352: invokestatic makeMeasureSpec : (II)I
    //   1355: aload #26
    //   1357: invokevirtual getMeasuredHeight : ()I
    //   1360: ldc 1073741824
    //   1362: invokestatic makeMeasureSpec : (II)I
    //   1365: invokevirtual measure : (II)V
    //   1368: iinc #6, 1
    //   1371: goto -> 1297
    //   1374: iload #16
    //   1376: istore #8
    //   1378: iload #14
    //   1380: istore #6
    //   1382: iload #9
    //   1384: istore #7
    //   1386: goto -> 2125
    //   1389: aload_0
    //   1390: getfield mWeightSum : F
    //   1393: fstore #4
    //   1395: fload #4
    //   1397: fconst_0
    //   1398: fcmpl
    //   1399: ifle -> 1405
    //   1402: fload #4
    //   1404: fstore_3
    //   1405: aload #27
    //   1407: iconst_3
    //   1408: iconst_m1
    //   1409: iastore
    //   1410: aload #27
    //   1412: iconst_2
    //   1413: iconst_m1
    //   1414: iastore
    //   1415: aload #27
    //   1417: iconst_1
    //   1418: iconst_m1
    //   1419: iastore
    //   1420: aload #27
    //   1422: iconst_0
    //   1423: iconst_m1
    //   1424: iastore
    //   1425: aload #26
    //   1427: iconst_3
    //   1428: iconst_m1
    //   1429: iastore
    //   1430: aload #26
    //   1432: iconst_2
    //   1433: iconst_m1
    //   1434: iastore
    //   1435: aload #26
    //   1437: iconst_1
    //   1438: iconst_m1
    //   1439: iastore
    //   1440: aload #26
    //   1442: iconst_0
    //   1443: iconst_m1
    //   1444: iastore
    //   1445: aload_0
    //   1446: iconst_0
    //   1447: putfield mTotalLength : I
    //   1450: iconst_m1
    //   1451: istore #11
    //   1453: iload #13
    //   1455: istore #9
    //   1457: iconst_0
    //   1458: istore #13
    //   1460: iload #5
    //   1462: istore #8
    //   1464: iload #16
    //   1466: istore #7
    //   1468: iload #9
    //   1470: istore #5
    //   1472: iload #6
    //   1474: istore #9
    //   1476: iload #17
    //   1478: istore #6
    //   1480: iload #13
    //   1482: iload #7
    //   1484: if_icmpge -> 1991
    //   1487: aload_0
    //   1488: iload #13
    //   1490: invokevirtual getVirtualChildAt : (I)Landroid/view/View;
    //   1493: astore #28
    //   1495: aload #28
    //   1497: ifnull -> 1985
    //   1500: aload #28
    //   1502: invokevirtual getVisibility : ()I
    //   1505: bipush #8
    //   1507: if_icmpne -> 1513
    //   1510: goto -> 1985
    //   1513: aload #28
    //   1515: invokevirtual getLayoutParams : ()Landroid/view/ViewGroup$LayoutParams;
    //   1518: checkcast androidx/appcompat/widget/LinearLayoutCompat$LayoutParams
    //   1521: astore #29
    //   1523: aload #29
    //   1525: getfield weight : F
    //   1528: fstore #4
    //   1530: fload #4
    //   1532: fconst_0
    //   1533: fcmpl
    //   1534: ifle -> 1697
    //   1537: iload #6
    //   1539: i2f
    //   1540: fload #4
    //   1542: fmul
    //   1543: fload_3
    //   1544: fdiv
    //   1545: f2i
    //   1546: istore #14
    //   1548: iload_2
    //   1549: aload_0
    //   1550: invokevirtual getPaddingTop : ()I
    //   1553: aload_0
    //   1554: invokevirtual getPaddingBottom : ()I
    //   1557: iadd
    //   1558: aload #29
    //   1560: getfield topMargin : I
    //   1563: iadd
    //   1564: aload #29
    //   1566: getfield bottomMargin : I
    //   1569: iadd
    //   1570: aload #29
    //   1572: getfield height : I
    //   1575: invokestatic getChildMeasureSpec : (III)I
    //   1578: istore #17
    //   1580: aload #29
    //   1582: getfield width : I
    //   1585: ifne -> 1630
    //   1588: iload #23
    //   1590: ldc 1073741824
    //   1592: if_icmpeq -> 1598
    //   1595: goto -> 1630
    //   1598: iload #14
    //   1600: ifle -> 1610
    //   1603: iload #14
    //   1605: istore #12
    //   1607: goto -> 1613
    //   1610: iconst_0
    //   1611: istore #12
    //   1613: aload #28
    //   1615: iload #12
    //   1617: ldc 1073741824
    //   1619: invokestatic makeMeasureSpec : (II)I
    //   1622: iload #17
    //   1624: invokevirtual measure : (II)V
    //   1627: goto -> 1666
    //   1630: aload #28
    //   1632: invokevirtual getMeasuredWidth : ()I
    //   1635: iload #14
    //   1637: iadd
    //   1638: istore #16
    //   1640: iload #16
    //   1642: istore #12
    //   1644: iload #16
    //   1646: ifge -> 1652
    //   1649: iconst_0
    //   1650: istore #12
    //   1652: aload #28
    //   1654: iload #12
    //   1656: ldc 1073741824
    //   1658: invokestatic makeMeasureSpec : (II)I
    //   1661: iload #17
    //   1663: invokevirtual measure : (II)V
    //   1666: iload #5
    //   1668: aload #28
    //   1670: invokevirtual getMeasuredState : ()I
    //   1673: ldc_w -16777216
    //   1676: iand
    //   1677: invokestatic combineMeasuredStates : (II)I
    //   1680: istore #5
    //   1682: fload_3
    //   1683: fload #4
    //   1685: fsub
    //   1686: fstore_3
    //   1687: iload #6
    //   1689: iload #14
    //   1691: isub
    //   1692: istore #6
    //   1694: goto -> 1697
    //   1697: iload #15
    //   1699: ifeq -> 1738
    //   1702: aload_0
    //   1703: aload_0
    //   1704: getfield mTotalLength : I
    //   1707: aload #28
    //   1709: invokevirtual getMeasuredWidth : ()I
    //   1712: aload #29
    //   1714: getfield leftMargin : I
    //   1717: iadd
    //   1718: aload #29
    //   1720: getfield rightMargin : I
    //   1723: iadd
    //   1724: aload_0
    //   1725: aload #28
    //   1727: invokevirtual getNextLocationOffset : (Landroid/view/View;)I
    //   1730: iadd
    //   1731: iadd
    //   1732: putfield mTotalLength : I
    //   1735: goto -> 1780
    //   1738: aload_0
    //   1739: getfield mTotalLength : I
    //   1742: istore #12
    //   1744: aload_0
    //   1745: iload #12
    //   1747: aload #28
    //   1749: invokevirtual getMeasuredWidth : ()I
    //   1752: iload #12
    //   1754: iadd
    //   1755: aload #29
    //   1757: getfield leftMargin : I
    //   1760: iadd
    //   1761: aload #29
    //   1763: getfield rightMargin : I
    //   1766: iadd
    //   1767: aload_0
    //   1768: aload #28
    //   1770: invokevirtual getNextLocationOffset : (Landroid/view/View;)I
    //   1773: iadd
    //   1774: invokestatic max : (II)I
    //   1777: putfield mTotalLength : I
    //   1780: iload #22
    //   1782: ldc 1073741824
    //   1784: if_icmpeq -> 1802
    //   1787: aload #29
    //   1789: getfield height : I
    //   1792: iconst_m1
    //   1793: if_icmpne -> 1802
    //   1796: iconst_1
    //   1797: istore #12
    //   1799: goto -> 1805
    //   1802: iconst_0
    //   1803: istore #12
    //   1805: aload #29
    //   1807: getfield topMargin : I
    //   1810: aload #29
    //   1812: getfield bottomMargin : I
    //   1815: iadd
    //   1816: istore #17
    //   1818: aload #28
    //   1820: invokevirtual getMeasuredHeight : ()I
    //   1823: iload #17
    //   1825: iadd
    //   1826: istore #16
    //   1828: iload #11
    //   1830: iload #16
    //   1832: invokestatic max : (II)I
    //   1835: istore #14
    //   1837: iload #12
    //   1839: ifeq -> 1849
    //   1842: iload #17
    //   1844: istore #11
    //   1846: goto -> 1853
    //   1849: iload #16
    //   1851: istore #11
    //   1853: iload #9
    //   1855: iload #11
    //   1857: invokestatic max : (II)I
    //   1860: istore #11
    //   1862: iload #8
    //   1864: ifeq -> 1882
    //   1867: aload #29
    //   1869: getfield height : I
    //   1872: iconst_m1
    //   1873: if_icmpne -> 1882
    //   1876: iconst_1
    //   1877: istore #8
    //   1879: goto -> 1885
    //   1882: iconst_0
    //   1883: istore #8
    //   1885: iload #24
    //   1887: ifeq -> 1974
    //   1890: aload #28
    //   1892: invokevirtual getBaseline : ()I
    //   1895: istore #12
    //   1897: iload #12
    //   1899: iconst_m1
    //   1900: if_icmpeq -> 1974
    //   1903: aload #29
    //   1905: getfield gravity : I
    //   1908: ifge -> 1920
    //   1911: aload_0
    //   1912: getfield mGravity : I
    //   1915: istore #9
    //   1917: goto -> 1927
    //   1920: aload #29
    //   1922: getfield gravity : I
    //   1925: istore #9
    //   1927: iload #9
    //   1929: bipush #112
    //   1931: iand
    //   1932: iconst_4
    //   1933: ishr
    //   1934: bipush #-2
    //   1936: iand
    //   1937: iconst_1
    //   1938: ishr
    //   1939: istore #9
    //   1941: aload #27
    //   1943: iload #9
    //   1945: aload #27
    //   1947: iload #9
    //   1949: iaload
    //   1950: iload #12
    //   1952: invokestatic max : (II)I
    //   1955: iastore
    //   1956: aload #26
    //   1958: iload #9
    //   1960: aload #26
    //   1962: iload #9
    //   1964: iaload
    //   1965: iload #16
    //   1967: iload #12
    //   1969: isub
    //   1970: invokestatic max : (II)I
    //   1973: iastore
    //   1974: iload #11
    //   1976: istore #9
    //   1978: iload #14
    //   1980: istore #11
    //   1982: goto -> 1985
    //   1985: iinc #13, 1
    //   1988: goto -> 1480
    //   1991: aload_0
    //   1992: aload_0
    //   1993: getfield mTotalLength : I
    //   1996: aload_0
    //   1997: invokevirtual getPaddingLeft : ()I
    //   2000: aload_0
    //   2001: invokevirtual getPaddingRight : ()I
    //   2004: iadd
    //   2005: iadd
    //   2006: putfield mTotalLength : I
    //   2009: aload #27
    //   2011: iconst_1
    //   2012: iaload
    //   2013: iconst_m1
    //   2014: if_icmpne -> 2051
    //   2017: aload #27
    //   2019: iconst_0
    //   2020: iaload
    //   2021: iconst_m1
    //   2022: if_icmpne -> 2051
    //   2025: aload #27
    //   2027: iconst_2
    //   2028: iaload
    //   2029: iconst_m1
    //   2030: if_icmpne -> 2051
    //   2033: aload #27
    //   2035: iconst_3
    //   2036: iaload
    //   2037: iconst_m1
    //   2038: if_icmpeq -> 2044
    //   2041: goto -> 2051
    //   2044: iload #11
    //   2046: istore #6
    //   2048: goto -> 2109
    //   2051: iload #11
    //   2053: aload #27
    //   2055: iconst_3
    //   2056: iaload
    //   2057: aload #27
    //   2059: iconst_0
    //   2060: iaload
    //   2061: aload #27
    //   2063: iconst_1
    //   2064: iaload
    //   2065: aload #27
    //   2067: iconst_2
    //   2068: iaload
    //   2069: invokestatic max : (II)I
    //   2072: invokestatic max : (II)I
    //   2075: invokestatic max : (II)I
    //   2078: aload #26
    //   2080: iconst_3
    //   2081: iaload
    //   2082: aload #26
    //   2084: iconst_0
    //   2085: iaload
    //   2086: aload #26
    //   2088: iconst_1
    //   2089: iaload
    //   2090: aload #26
    //   2092: iconst_2
    //   2093: iaload
    //   2094: invokestatic max : (II)I
    //   2097: invokestatic max : (II)I
    //   2100: invokestatic max : (II)I
    //   2103: iadd
    //   2104: invokestatic max : (II)I
    //   2107: istore #6
    //   2109: iload #5
    //   2111: istore #13
    //   2113: iload #8
    //   2115: istore #5
    //   2117: iload #7
    //   2119: istore #8
    //   2121: iload #9
    //   2123: istore #7
    //   2125: iload #5
    //   2127: ifne -> 2144
    //   2130: iload #22
    //   2132: ldc 1073741824
    //   2134: if_icmpeq -> 2144
    //   2137: iload #7
    //   2139: istore #6
    //   2141: goto -> 2144
    //   2144: aload_0
    //   2145: iload #18
    //   2147: iload #13
    //   2149: ldc_w -16777216
    //   2152: iand
    //   2153: ior
    //   2154: iload #6
    //   2156: aload_0
    //   2157: invokevirtual getPaddingTop : ()I
    //   2160: aload_0
    //   2161: invokevirtual getPaddingBottom : ()I
    //   2164: iadd
    //   2165: iadd
    //   2166: aload_0
    //   2167: invokevirtual getSuggestedMinimumHeight : ()I
    //   2170: invokestatic max : (II)I
    //   2173: iload_2
    //   2174: iload #13
    //   2176: bipush #16
    //   2178: ishl
    //   2179: invokestatic resolveSizeAndState : (III)I
    //   2182: invokevirtual setMeasuredDimension : (II)V
    //   2185: iload #10
    //   2187: ifeq -> 2197
    //   2190: aload_0
    //   2191: iload #8
    //   2193: iload_1
    //   2194: invokespecial forceUniformHeight : (II)V
    //   2197: return
  }
  
  int measureNullChild(int paramInt) {
    return 0;
  }
  
  void measureVertical(int paramInt1, int paramInt2) {
    this.mTotalLength = 0;
    int i5 = getVirtualChildCount();
    int i8 = View.MeasureSpec.getMode(paramInt1);
    int i6 = View.MeasureSpec.getMode(paramInt2);
    int i9 = this.mBaselineAlignedChildIndex;
    boolean bool = this.mUseLargestChild;
    int j = 0;
    int i4 = 0;
    int n = i4;
    int i = n;
    int m = i;
    int i2 = m;
    int i3 = i2;
    int i1 = i3;
    float f = 0.0F;
    int k = 1;
    while (i2 < i5) {
      View view = getVirtualChildAt(i2);
      if (view == null) {
        this.mTotalLength += measureNullChild(i2);
      } else if (view.getVisibility() == 8) {
        i2 += getChildrenSkipCount(view, i2);
      } else {
        if (hasDividerBeforeChildAt(i2))
          this.mTotalLength += this.mDividerHeight; 
        LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
        f += layoutParams.weight;
        if (i6 == 1073741824 && layoutParams.height == 0 && layoutParams.weight > 0.0F) {
          i3 = this.mTotalLength;
          this.mTotalLength = Math.max(i3, layoutParams.topMargin + i3 + layoutParams.bottomMargin);
          i3 = 1;
        } else {
          if (layoutParams.height == 0 && layoutParams.weight > 0.0F) {
            layoutParams.height = -2;
            i10 = 0;
          } else {
            i10 = Integer.MIN_VALUE;
          } 
          if (f == 0.0F) {
            i11 = this.mTotalLength;
          } else {
            i11 = 0;
          } 
          measureChildBeforeLayout(view, i2, paramInt1, 0, paramInt2, i11);
          if (i10 != Integer.MIN_VALUE)
            layoutParams.height = i10; 
          int i10 = view.getMeasuredHeight();
          int i11 = this.mTotalLength;
          this.mTotalLength = Math.max(i11, i11 + i10 + layoutParams.topMargin + layoutParams.bottomMargin + getNextLocationOffset(view));
          if (bool)
            n = Math.max(i10, n); 
        } 
        if (i9 >= 0 && i9 == i2 + 1)
          this.mBaselineChildTop = this.mTotalLength; 
        if (i2 >= i9 || layoutParams.weight <= 0.0F) {
          if (i8 != 1073741824 && layoutParams.width == -1) {
            i10 = 1;
            i1 = 1;
          } else {
            i10 = 0;
          } 
          int i12 = layoutParams.leftMargin + layoutParams.rightMargin;
          int i11 = view.getMeasuredWidth() + i12;
          i4 = Math.max(i4, i11);
          int i13 = View.combineMeasuredStates(j, view.getMeasuredState());
          if (k && layoutParams.width == -1) {
            j = 1;
          } else {
            j = 0;
          } 
          if (layoutParams.weight > 0.0F) {
            if (i10)
              i11 = i12; 
            i = Math.max(i, i11);
            k = m;
          } else {
            if (!i10)
              i12 = i11; 
            k = Math.max(m, i12);
          } 
          i11 = getChildrenSkipCount(view, i2);
          m = k;
          int i10 = i13;
          i2 = i11 + i2;
          k = j;
          j = i10;
        } else {
          throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
        } 
      } 
      i2++;
    } 
    if (this.mTotalLength > 0 && hasDividerBeforeChildAt(i5))
      this.mTotalLength += this.mDividerHeight; 
    if (bool && (i6 == Integer.MIN_VALUE || i6 == 0)) {
      this.mTotalLength = 0;
      for (i2 = 0; i2 < i5; i2++) {
        View view = getVirtualChildAt(i2);
        if (view == null) {
          this.mTotalLength += measureNullChild(i2);
        } else if (view.getVisibility() == 8) {
          i2 += getChildrenSkipCount(view, i2);
        } else {
          LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
          int i10 = this.mTotalLength;
          this.mTotalLength = Math.max(i10, i10 + n + layoutParams.topMargin + layoutParams.bottomMargin + getNextLocationOffset(view));
        } 
      } 
    } 
    i2 = this.mTotalLength + getPaddingTop() + getPaddingBottom();
    this.mTotalLength = i2;
    int i7 = View.resolveSizeAndState(Math.max(i2, getSuggestedMinimumHeight()), paramInt2, 0);
    i2 = (0xFFFFFF & i7) - this.mTotalLength;
    if (i3 != 0 || (i2 != 0 && f > 0.0F)) {
      float f1 = this.mWeightSum;
      if (f1 > 0.0F)
        f = f1; 
      this.mTotalLength = 0;
      n = i2;
      i = j;
      i2 = 0;
      j = n;
      n = i4;
      while (i2 < i5) {
        View view = getVirtualChildAt(i2);
        if (view.getVisibility() != 8) {
          LayoutParams layoutParams = (LayoutParams)view.getLayoutParams();
          f1 = layoutParams.weight;
          if (f1 > 0.0F) {
            i4 = (int)(j * f1 / f);
            int i11 = getPaddingLeft();
            int i12 = getPaddingRight();
            i9 = layoutParams.leftMargin;
            int i13 = layoutParams.rightMargin;
            int i14 = layoutParams.width;
            i3 = j - i4;
            i11 = getChildMeasureSpec(paramInt1, i11 + i12 + i9 + i13, i14);
            if (layoutParams.height != 0 || i6 != 1073741824) {
              i4 = view.getMeasuredHeight() + i4;
              j = i4;
              if (i4 < 0)
                j = 0; 
              view.measure(i11, View.MeasureSpec.makeMeasureSpec(j, 1073741824));
            } else {
              if (i4 > 0) {
                j = i4;
              } else {
                j = 0;
              } 
              view.measure(i11, View.MeasureSpec.makeMeasureSpec(j, 1073741824));
            } 
            i = View.combineMeasuredStates(i, view.getMeasuredState() & 0xFFFFFF00);
            f -= f1;
            j = i3;
          } 
          i4 = layoutParams.leftMargin + layoutParams.rightMargin;
          int i10 = view.getMeasuredWidth() + i4;
          i3 = Math.max(n, i10);
          if (i8 != 1073741824 && layoutParams.width == -1) {
            n = 1;
          } else {
            n = 0;
          } 
          if (n != 0) {
            n = i4;
          } else {
            n = i10;
          } 
          m = Math.max(m, n);
          if (k != 0 && layoutParams.width == -1) {
            k = 1;
          } else {
            k = 0;
          } 
          n = this.mTotalLength;
          this.mTotalLength = Math.max(n, view.getMeasuredHeight() + n + layoutParams.topMargin + layoutParams.bottomMargin + getNextLocationOffset(view));
          n = i3;
        } 
        i2++;
      } 
      this.mTotalLength += getPaddingTop() + getPaddingBottom();
      j = i;
      i = m;
    } else {
      m = Math.max(m, i);
      if (bool && i6 != 1073741824)
        for (i = 0; i < i5; i++) {
          View view = getVirtualChildAt(i);
          if (view != null && view.getVisibility() != 8 && ((LayoutParams)view.getLayoutParams()).weight > 0.0F)
            view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(n, 1073741824)); 
        }  
      i = m;
      n = i4;
    } 
    if (k != 0 || i8 == 1073741824)
      i = n; 
    setMeasuredDimension(View.resolveSizeAndState(Math.max(i + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), paramInt1, j), i7);
    if (i1 != 0)
      forceUniformWidth(i5, paramInt2); 
  }
  
  protected void onDraw(Canvas paramCanvas) {
    if (this.mDivider == null)
      return; 
    if (this.mOrientation == 1) {
      drawDividersVertical(paramCanvas);
    } else {
      drawDividersHorizontal(paramCanvas);
    } 
  }
  
  public void onInitializeAccessibilityEvent(AccessibilityEvent paramAccessibilityEvent) {
    super.onInitializeAccessibilityEvent(paramAccessibilityEvent);
    paramAccessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
  }
  
  public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo paramAccessibilityNodeInfo) {
    super.onInitializeAccessibilityNodeInfo(paramAccessibilityNodeInfo);
    paramAccessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
  }
  
  protected void onLayout(boolean paramBoolean, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    if (this.mOrientation == 1) {
      layoutVertical(paramInt1, paramInt2, paramInt3, paramInt4);
    } else {
      layoutHorizontal(paramInt1, paramInt2, paramInt3, paramInt4);
    } 
  }
  
  protected void onMeasure(int paramInt1, int paramInt2) {
    if (this.mOrientation == 1) {
      measureVertical(paramInt1, paramInt2);
    } else {
      measureHorizontal(paramInt1, paramInt2);
    } 
  }
  
  public void setBaselineAligned(boolean paramBoolean) {
    this.mBaselineAligned = paramBoolean;
  }
  
  public void setBaselineAlignedChildIndex(int paramInt) {
    if (paramInt >= 0 && paramInt < getChildCount()) {
      this.mBaselineAlignedChildIndex = paramInt;
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("base aligned child index out of range (0, ");
    stringBuilder.append(getChildCount());
    stringBuilder.append(")");
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  public void setDividerDrawable(Drawable paramDrawable) {
    if (paramDrawable == this.mDivider)
      return; 
    this.mDivider = paramDrawable;
    boolean bool = false;
    if (paramDrawable != null) {
      this.mDividerWidth = paramDrawable.getIntrinsicWidth();
      this.mDividerHeight = paramDrawable.getIntrinsicHeight();
    } else {
      this.mDividerWidth = 0;
      this.mDividerHeight = 0;
    } 
    if (paramDrawable == null)
      bool = true; 
    setWillNotDraw(bool);
    requestLayout();
  }
  
  public void setDividerPadding(int paramInt) {
    this.mDividerPadding = paramInt;
  }
  
  public void setGravity(int paramInt) {
    if (this.mGravity != paramInt) {
      int i = paramInt;
      if ((0x800007 & paramInt) == 0)
        i = paramInt | 0x800003; 
      paramInt = i;
      if ((i & 0x70) == 0)
        paramInt = i | 0x30; 
      this.mGravity = paramInt;
      requestLayout();
    } 
  }
  
  public void setHorizontalGravity(int paramInt) {
    paramInt &= 0x800007;
    int i = this.mGravity;
    if ((0x800007 & i) != paramInt) {
      this.mGravity = paramInt | 0xFF7FFFF8 & i;
      requestLayout();
    } 
  }
  
  public void setMeasureWithLargestChildEnabled(boolean paramBoolean) {
    this.mUseLargestChild = paramBoolean;
  }
  
  public void setOrientation(int paramInt) {
    if (this.mOrientation != paramInt) {
      this.mOrientation = paramInt;
      requestLayout();
    } 
  }
  
  public void setShowDividers(int paramInt) {
    if (paramInt != this.mShowDividers)
      requestLayout(); 
    this.mShowDividers = paramInt;
  }
  
  public void setVerticalGravity(int paramInt) {
    int i = paramInt & 0x70;
    paramInt = this.mGravity;
    if ((paramInt & 0x70) != i) {
      this.mGravity = i | paramInt & 0xFFFFFF8F;
      requestLayout();
    } 
  }
  
  public void setWeightSum(float paramFloat) {
    this.mWeightSum = Math.max(0.0F, paramFloat);
  }
  
  public boolean shouldDelayChildPressedState() {
    return false;
  }
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface DividerMode {}
  
  public static class LayoutParams extends ViewGroup.MarginLayoutParams {
    public int gravity = -1;
    
    public float weight;
    
    public LayoutParams(int param1Int1, int param1Int2) {
      super(param1Int1, param1Int2);
      this.weight = 0.0F;
    }
    
    public LayoutParams(int param1Int1, int param1Int2, float param1Float) {
      super(param1Int1, param1Int2);
      this.weight = param1Float;
    }
    
    public LayoutParams(Context param1Context, AttributeSet param1AttributeSet) {
      super(param1Context, param1AttributeSet);
      TypedArray typedArray = param1Context.obtainStyledAttributes(param1AttributeSet, R.styleable.LinearLayoutCompat_Layout);
      this.weight = typedArray.getFloat(R.styleable.LinearLayoutCompat_Layout_android_layout_weight, 0.0F);
      this.gravity = typedArray.getInt(R.styleable.LinearLayoutCompat_Layout_android_layout_gravity, -1);
      typedArray.recycle();
    }
    
    public LayoutParams(ViewGroup.LayoutParams param1LayoutParams) {
      super(param1LayoutParams);
    }
    
    public LayoutParams(ViewGroup.MarginLayoutParams param1MarginLayoutParams) {
      super(param1MarginLayoutParams);
    }
    
    public LayoutParams(LayoutParams param1LayoutParams) {
      super(param1LayoutParams);
      this.weight = param1LayoutParams.weight;
      this.gravity = param1LayoutParams.gravity;
    }
  }
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface OrientationMode {}
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\appcompat\widget\LinearLayoutCompat.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */