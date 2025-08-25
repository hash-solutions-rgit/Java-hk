package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.text.BidiFormatter;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

public class TextInputLayout extends LinearLayout {
  public static final int BOX_BACKGROUND_FILLED = 1;
  
  public static final int BOX_BACKGROUND_NONE = 0;
  
  public static final int BOX_BACKGROUND_OUTLINE = 2;
  
  private static final int DEF_STYLE_RES = R.style.Widget_Design_TextInputLayout;
  
  public static final int END_ICON_CLEAR_TEXT = 2;
  
  public static final int END_ICON_CUSTOM = -1;
  
  public static final int END_ICON_DROPDOWN_MENU = 3;
  
  public static final int END_ICON_NONE = 0;
  
  public static final int END_ICON_PASSWORD_TOGGLE = 1;
  
  private static final int INVALID_MAX_LENGTH = -1;
  
  private static final int LABEL_SCALE_ANIMATION_DURATION = 167;
  
  private static final String LOG_TAG = "TextInputLayout";
  
  private ValueAnimator animator;
  
  private MaterialShapeDrawable boxBackground;
  
  private int boxBackgroundColor;
  
  private int boxBackgroundMode;
  
  private int boxCollapsedPaddingTopPx;
  
  private final int boxLabelCutoutPaddingPx;
  
  private int boxStrokeColor;
  
  private int boxStrokeWidthDefaultPx;
  
  private int boxStrokeWidthFocusedPx;
  
  private int boxStrokeWidthPx;
  
  private MaterialShapeDrawable boxUnderline;
  
  final CollapsingTextHelper collapsingTextHelper;
  
  boolean counterEnabled;
  
  private int counterMaxLength;
  
  private int counterOverflowTextAppearance;
  
  private ColorStateList counterOverflowTextColor;
  
  private boolean counterOverflowed;
  
  private int counterTextAppearance;
  
  private ColorStateList counterTextColor;
  
  private TextView counterView;
  
  private int defaultFilledBackgroundColor;
  
  private ColorStateList defaultHintTextColor;
  
  private int defaultStrokeColor;
  
  private int disabledColor;
  
  private int disabledFilledBackgroundColor;
  
  EditText editText;
  
  private final LinkedHashSet<OnEditTextAttachedListener> editTextAttachedListeners = new LinkedHashSet<OnEditTextAttachedListener>();
  
  private Drawable endDummyDrawable;
  
  private int endDummyDrawableWidth;
  
  private final LinkedHashSet<OnEndIconChangedListener> endIconChangedListeners;
  
  private final SparseArray<EndIconDelegate> endIconDelegates;
  
  private final FrameLayout endIconFrame;
  
  private int endIconMode = 0;
  
  private View.OnLongClickListener endIconOnLongClickListener;
  
  private ColorStateList endIconTintList;
  
  private PorterDuff.Mode endIconTintMode;
  
  private final CheckableImageButton endIconView;
  
  private final LinearLayout endLayout;
  
  private View.OnLongClickListener errorIconOnLongClickListener;
  
  private ColorStateList errorIconTintList;
  
  private final CheckableImageButton errorIconView;
  
  private boolean expandedHintEnabled;
  
  private int focusedFilledBackgroundColor;
  
  private int focusedStrokeColor;
  
  private ColorStateList focusedTextColor;
  
  private boolean hasEndIconTintList;
  
  private boolean hasEndIconTintMode;
  
  private boolean hasStartIconTintList;
  
  private boolean hasStartIconTintMode;
  
  private CharSequence hint;
  
  private boolean hintAnimationEnabled;
  
  private boolean hintEnabled;
  
  private boolean hintExpanded;
  
  private int hoveredFilledBackgroundColor;
  
  private int hoveredStrokeColor;
  
  private boolean inDrawableStateChanged;
  
  private final IndicatorViewController indicatorViewController = new IndicatorViewController(this);
  
  private final FrameLayout inputFrame;
  
  private boolean isProvidingHint;
  
  private Drawable originalEditTextEndDrawable;
  
  private CharSequence originalHint;
  
  private boolean placeholderEnabled;
  
  private CharSequence placeholderText;
  
  private int placeholderTextAppearance;
  
  private ColorStateList placeholderTextColor;
  
  private TextView placeholderTextView;
  
  private CharSequence prefixText;
  
  private final TextView prefixTextView;
  
  private boolean restoringSavedState;
  
  private ShapeAppearanceModel shapeAppearanceModel;
  
  private Drawable startDummyDrawable;
  
  private int startDummyDrawableWidth;
  
  private View.OnLongClickListener startIconOnLongClickListener;
  
  private ColorStateList startIconTintList;
  
  private PorterDuff.Mode startIconTintMode;
  
  private final CheckableImageButton startIconView;
  
  private final LinearLayout startLayout;
  
  private ColorStateList strokeErrorColor;
  
  private CharSequence suffixText;
  
  private final TextView suffixTextView;
  
  private final Rect tmpBoundsRect = new Rect();
  
  private final Rect tmpRect = new Rect();
  
  private final RectF tmpRectF = new RectF();
  
  private Typeface typeface;
  
  public TextInputLayout(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public TextInputLayout(Context paramContext, AttributeSet paramAttributeSet) {
    this(paramContext, paramAttributeSet, R.attr.textInputStyle);
  }
  
  public TextInputLayout(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(MaterialThemeOverlay.wrap(paramContext, paramAttributeSet, paramInt, i), paramAttributeSet, paramInt);
    SparseArray<EndIconDelegate> sparseArray = new SparseArray();
    this.endIconDelegates = sparseArray;
    this.endIconChangedListeners = new LinkedHashSet<OnEndIconChangedListener>();
    CollapsingTextHelper collapsingTextHelper = new CollapsingTextHelper((View)this);
    this.collapsingTextHelper = collapsingTextHelper;
    Context context = getContext();
    setOrientation(1);
    setWillNotDraw(false);
    setAddStatesFromChildren(true);
    FrameLayout frameLayout = new FrameLayout(context);
    this.inputFrame = frameLayout;
    frameLayout.setAddStatesFromChildren(true);
    addView((View)frameLayout);
    LinearLayout linearLayout2 = new LinearLayout(context);
    this.startLayout = linearLayout2;
    linearLayout2.setOrientation(0);
    linearLayout2.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-2, -1, 8388611));
    frameLayout.addView((View)linearLayout2);
    LinearLayout linearLayout1 = new LinearLayout(context);
    this.endLayout = linearLayout1;
    linearLayout1.setOrientation(0);
    linearLayout1.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-2, -1, 8388613));
    frameLayout.addView((View)linearLayout1);
    frameLayout = new FrameLayout(context);
    this.endIconFrame = frameLayout;
    frameLayout.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-2, -1));
    collapsingTextHelper.setTextSizeInterpolator(AnimationUtils.LINEAR_INTERPOLATOR);
    collapsingTextHelper.setPositionInterpolator(AnimationUtils.LINEAR_INTERPOLATOR);
    collapsingTextHelper.setCollapsedTextGravity(8388659);
    TintTypedArray tintTypedArray = ThemeEnforcement.obtainTintedStyledAttributes(context, paramAttributeSet, R.styleable.TextInputLayout, paramInt, i, new int[] { R.styleable.TextInputLayout_counterTextAppearance, R.styleable.TextInputLayout_counterOverflowTextAppearance, R.styleable.TextInputLayout_errorTextAppearance, R.styleable.TextInputLayout_helperTextTextAppearance, R.styleable.TextInputLayout_hintTextAppearance });
    this.hintEnabled = tintTypedArray.getBoolean(R.styleable.TextInputLayout_hintEnabled, true);
    setHint(tintTypedArray.getText(R.styleable.TextInputLayout_android_hint));
    this.hintAnimationEnabled = tintTypedArray.getBoolean(R.styleable.TextInputLayout_hintAnimationEnabled, true);
    this.expandedHintEnabled = tintTypedArray.getBoolean(R.styleable.TextInputLayout_expandedHintEnabled, true);
    this.shapeAppearanceModel = ShapeAppearanceModel.builder(context, paramAttributeSet, paramInt, i).build();
    this.boxLabelCutoutPaddingPx = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_label_cutout_padding);
    this.boxCollapsedPaddingTopPx = tintTypedArray.getDimensionPixelOffset(R.styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
    this.boxStrokeWidthDefaultPx = tintTypedArray.getDimensionPixelSize(R.styleable.TextInputLayout_boxStrokeWidth, context.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_default));
    this.boxStrokeWidthFocusedPx = tintTypedArray.getDimensionPixelSize(R.styleable.TextInputLayout_boxStrokeWidthFocused, context.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_focused));
    this.boxStrokeWidthPx = this.boxStrokeWidthDefaultPx;
    float f1 = tintTypedArray.getDimension(R.styleable.TextInputLayout_boxCornerRadiusTopStart, -1.0F);
    float f4 = tintTypedArray.getDimension(R.styleable.TextInputLayout_boxCornerRadiusTopEnd, -1.0F);
    float f3 = tintTypedArray.getDimension(R.styleable.TextInputLayout_boxCornerRadiusBottomEnd, -1.0F);
    float f2 = tintTypedArray.getDimension(R.styleable.TextInputLayout_boxCornerRadiusBottomStart, -1.0F);
    ShapeAppearanceModel.Builder builder = this.shapeAppearanceModel.toBuilder();
    if (f1 >= 0.0F)
      builder.setTopLeftCornerSize(f1); 
    if (f4 >= 0.0F)
      builder.setTopRightCornerSize(f4); 
    if (f3 >= 0.0F)
      builder.setBottomRightCornerSize(f3); 
    if (f2 >= 0.0F)
      builder.setBottomLeftCornerSize(f2); 
    this.shapeAppearanceModel = builder.build();
    ColorStateList colorStateList = MaterialResources.getColorStateList(context, tintTypedArray, R.styleable.TextInputLayout_boxBackgroundColor);
    if (colorStateList != null) {
      paramInt = colorStateList.getDefaultColor();
      this.defaultFilledBackgroundColor = paramInt;
      this.boxBackgroundColor = paramInt;
      if (colorStateList.isStateful()) {
        this.disabledFilledBackgroundColor = colorStateList.getColorForState(new int[] { -16842910 }, -1);
        this.focusedFilledBackgroundColor = colorStateList.getColorForState(new int[] { 16842908, 16842910 }, -1);
        this.hoveredFilledBackgroundColor = colorStateList.getColorForState(new int[] { 16843623, 16842910 }, -1);
      } else {
        this.focusedFilledBackgroundColor = this.defaultFilledBackgroundColor;
        colorStateList = AppCompatResources.getColorStateList(context, R.color.mtrl_filled_background_color);
        this.disabledFilledBackgroundColor = colorStateList.getColorForState(new int[] { -16842910 }, -1);
        this.hoveredFilledBackgroundColor = colorStateList.getColorForState(new int[] { 16843623 }, -1);
      } 
    } else {
      this.boxBackgroundColor = 0;
      this.defaultFilledBackgroundColor = 0;
      this.disabledFilledBackgroundColor = 0;
      this.focusedFilledBackgroundColor = 0;
      this.hoveredFilledBackgroundColor = 0;
    } 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_android_textColorHint)) {
      colorStateList = tintTypedArray.getColorStateList(R.styleable.TextInputLayout_android_textColorHint);
      this.focusedTextColor = colorStateList;
      this.defaultHintTextColor = colorStateList;
    } 
    colorStateList = MaterialResources.getColorStateList(context, tintTypedArray, R.styleable.TextInputLayout_boxStrokeColor);
    this.focusedStrokeColor = tintTypedArray.getColor(R.styleable.TextInputLayout_boxStrokeColor, 0);
    this.defaultStrokeColor = ContextCompat.getColor(context, R.color.mtrl_textinput_default_box_stroke_color);
    this.disabledColor = ContextCompat.getColor(context, R.color.mtrl_textinput_disabled_color);
    this.hoveredStrokeColor = ContextCompat.getColor(context, R.color.mtrl_textinput_hovered_box_stroke_color);
    if (colorStateList != null)
      setBoxStrokeColorStateList(colorStateList); 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_boxStrokeErrorColor))
      setBoxStrokeErrorColor(MaterialResources.getColorStateList(context, tintTypedArray, R.styleable.TextInputLayout_boxStrokeErrorColor)); 
    if (tintTypedArray.getResourceId(R.styleable.TextInputLayout_hintTextAppearance, -1) != -1)
      setHintTextAppearance(tintTypedArray.getResourceId(R.styleable.TextInputLayout_hintTextAppearance, 0)); 
    int m = tintTypedArray.getResourceId(R.styleable.TextInputLayout_errorTextAppearance, 0);
    CharSequence charSequence5 = tintTypedArray.getText(R.styleable.TextInputLayout_errorContentDescription);
    boolean bool3 = tintTypedArray.getBoolean(R.styleable.TextInputLayout_errorEnabled, false);
    CheckableImageButton checkableImageButton1 = (CheckableImageButton)LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup)linearLayout1, false);
    this.errorIconView = checkableImageButton1;
    checkableImageButton1.setId(R.id.text_input_error_icon);
    checkableImageButton1.setVisibility(8);
    if (MaterialResources.isFontScaleAtLeast1_3(context))
      MarginLayoutParamsCompat.setMarginStart((ViewGroup.MarginLayoutParams)checkableImageButton1.getLayoutParams(), 0); 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_errorIconDrawable))
      setErrorIconDrawable(tintTypedArray.getDrawable(R.styleable.TextInputLayout_errorIconDrawable)); 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_errorIconTint))
      setErrorIconTintList(MaterialResources.getColorStateList(context, tintTypedArray, R.styleable.TextInputLayout_errorIconTint)); 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_errorIconTintMode))
      setErrorIconTintMode(ViewUtils.parseTintMode(tintTypedArray.getInt(R.styleable.TextInputLayout_errorIconTintMode, -1), null)); 
    checkableImageButton1.setContentDescription(getResources().getText(R.string.error_icon_content_description));
    ViewCompat.setImportantForAccessibility((View)checkableImageButton1, 2);
    checkableImageButton1.setClickable(false);
    checkableImageButton1.setPressable(false);
    checkableImageButton1.setFocusable(false);
    paramInt = tintTypedArray.getResourceId(R.styleable.TextInputLayout_helperTextTextAppearance, 0);
    boolean bool2 = tintTypedArray.getBoolean(R.styleable.TextInputLayout_helperTextEnabled, false);
    CharSequence charSequence4 = tintTypedArray.getText(R.styleable.TextInputLayout_helperText);
    int k = tintTypedArray.getResourceId(R.styleable.TextInputLayout_placeholderTextAppearance, 0);
    CharSequence charSequence1 = tintTypedArray.getText(R.styleable.TextInputLayout_placeholderText);
    int j = tintTypedArray.getResourceId(R.styleable.TextInputLayout_prefixTextAppearance, 0);
    CharSequence charSequence2 = tintTypedArray.getText(R.styleable.TextInputLayout_prefixText);
    i = tintTypedArray.getResourceId(R.styleable.TextInputLayout_suffixTextAppearance, 0);
    CharSequence charSequence3 = tintTypedArray.getText(R.styleable.TextInputLayout_suffixText);
    boolean bool1 = tintTypedArray.getBoolean(R.styleable.TextInputLayout_counterEnabled, false);
    setCounterMaxLength(tintTypedArray.getInt(R.styleable.TextInputLayout_counterMaxLength, -1));
    this.counterTextAppearance = tintTypedArray.getResourceId(R.styleable.TextInputLayout_counterTextAppearance, 0);
    this.counterOverflowTextAppearance = tintTypedArray.getResourceId(R.styleable.TextInputLayout_counterOverflowTextAppearance, 0);
    CheckableImageButton checkableImageButton2 = (CheckableImageButton)LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup)linearLayout2, false);
    this.startIconView = checkableImageButton2;
    checkableImageButton2.setVisibility(8);
    if (MaterialResources.isFontScaleAtLeast1_3(context))
      MarginLayoutParamsCompat.setMarginEnd((ViewGroup.MarginLayoutParams)checkableImageButton2.getLayoutParams(), 0); 
    setStartIconOnClickListener((View.OnClickListener)null);
    setStartIconOnLongClickListener((View.OnLongClickListener)null);
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_startIconDrawable)) {
      setStartIconDrawable(tintTypedArray.getDrawable(R.styleable.TextInputLayout_startIconDrawable));
      if (tintTypedArray.hasValue(R.styleable.TextInputLayout_startIconContentDescription))
        setStartIconContentDescription(tintTypedArray.getText(R.styleable.TextInputLayout_startIconContentDescription)); 
      setStartIconCheckable(tintTypedArray.getBoolean(R.styleable.TextInputLayout_startIconCheckable, true));
    } 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_startIconTint))
      setStartIconTintList(MaterialResources.getColorStateList(context, tintTypedArray, R.styleable.TextInputLayout_startIconTint)); 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_startIconTintMode))
      setStartIconTintMode(ViewUtils.parseTintMode(tintTypedArray.getInt(R.styleable.TextInputLayout_startIconTintMode, -1), null)); 
    setBoxBackgroundMode(tintTypedArray.getInt(R.styleable.TextInputLayout_boxBackgroundMode, 0));
    CheckableImageButton checkableImageButton3 = (CheckableImageButton)LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup)frameLayout, false);
    this.endIconView = checkableImageButton3;
    frameLayout.addView((View)checkableImageButton3);
    checkableImageButton3.setVisibility(8);
    if (MaterialResources.isFontScaleAtLeast1_3(context))
      MarginLayoutParamsCompat.setMarginStart((ViewGroup.MarginLayoutParams)checkableImageButton3.getLayoutParams(), 0); 
    sparseArray.append(-1, new CustomEndIconDelegate(this));
    sparseArray.append(0, new NoEndIconDelegate(this));
    sparseArray.append(1, new PasswordToggleEndIconDelegate(this));
    sparseArray.append(2, new ClearTextEndIconDelegate(this));
    sparseArray.append(3, new DropdownMenuEndIconDelegate(this));
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_endIconMode)) {
      setEndIconMode(tintTypedArray.getInt(R.styleable.TextInputLayout_endIconMode, 0));
      if (tintTypedArray.hasValue(R.styleable.TextInputLayout_endIconDrawable))
        setEndIconDrawable(tintTypedArray.getDrawable(R.styleable.TextInputLayout_endIconDrawable)); 
      if (tintTypedArray.hasValue(R.styleable.TextInputLayout_endIconContentDescription))
        setEndIconContentDescription(tintTypedArray.getText(R.styleable.TextInputLayout_endIconContentDescription)); 
      setEndIconCheckable(tintTypedArray.getBoolean(R.styleable.TextInputLayout_endIconCheckable, true));
    } else if (tintTypedArray.hasValue(R.styleable.TextInputLayout_passwordToggleEnabled)) {
      setEndIconMode(tintTypedArray.getBoolean(R.styleable.TextInputLayout_passwordToggleEnabled, false));
      setEndIconDrawable(tintTypedArray.getDrawable(R.styleable.TextInputLayout_passwordToggleDrawable));
      setEndIconContentDescription(tintTypedArray.getText(R.styleable.TextInputLayout_passwordToggleContentDescription));
      if (tintTypedArray.hasValue(R.styleable.TextInputLayout_passwordToggleTint))
        setEndIconTintList(MaterialResources.getColorStateList(context, tintTypedArray, R.styleable.TextInputLayout_passwordToggleTint)); 
      if (tintTypedArray.hasValue(R.styleable.TextInputLayout_passwordToggleTintMode))
        setEndIconTintMode(ViewUtils.parseTintMode(tintTypedArray.getInt(R.styleable.TextInputLayout_passwordToggleTintMode, -1), null)); 
    } 
    if (!tintTypedArray.hasValue(R.styleable.TextInputLayout_passwordToggleEnabled)) {
      if (tintTypedArray.hasValue(R.styleable.TextInputLayout_endIconTint))
        setEndIconTintList(MaterialResources.getColorStateList(context, tintTypedArray, R.styleable.TextInputLayout_endIconTint)); 
      if (tintTypedArray.hasValue(R.styleable.TextInputLayout_endIconTintMode))
        setEndIconTintMode(ViewUtils.parseTintMode(tintTypedArray.getInt(R.styleable.TextInputLayout_endIconTintMode, -1), null)); 
    } 
    AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
    this.prefixTextView = (TextView)appCompatTextView2;
    appCompatTextView2.setId(R.id.textinput_prefix_text);
    appCompatTextView2.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-2, -2));
    ViewCompat.setAccessibilityLiveRegion((View)appCompatTextView2, 1);
    linearLayout2.addView((View)checkableImageButton2);
    linearLayout2.addView((View)appCompatTextView2);
    AppCompatTextView appCompatTextView1 = new AppCompatTextView(context);
    this.suffixTextView = (TextView)appCompatTextView1;
    appCompatTextView1.setId(R.id.textinput_suffix_text);
    appCompatTextView1.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-2, -2, 80));
    ViewCompat.setAccessibilityLiveRegion((View)appCompatTextView1, 1);
    linearLayout1.addView((View)appCompatTextView1);
    linearLayout1.addView((View)checkableImageButton1);
    linearLayout1.addView((View)frameLayout);
    setHelperTextEnabled(bool2);
    setHelperText(charSequence4);
    setHelperTextTextAppearance(paramInt);
    setErrorEnabled(bool3);
    setErrorTextAppearance(m);
    setErrorContentDescription(charSequence5);
    setCounterTextAppearance(this.counterTextAppearance);
    setCounterOverflowTextAppearance(this.counterOverflowTextAppearance);
    setPlaceholderText(charSequence1);
    setPlaceholderTextAppearance(k);
    setPrefixText(charSequence2);
    setPrefixTextAppearance(j);
    setSuffixText(charSequence3);
    setSuffixTextAppearance(i);
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_errorTextColor))
      setErrorTextColor(tintTypedArray.getColorStateList(R.styleable.TextInputLayout_errorTextColor)); 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_helperTextTextColor))
      setHelperTextColor(tintTypedArray.getColorStateList(R.styleable.TextInputLayout_helperTextTextColor)); 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_hintTextColor))
      setHintTextColor(tintTypedArray.getColorStateList(R.styleable.TextInputLayout_hintTextColor)); 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_counterTextColor))
      setCounterTextColor(tintTypedArray.getColorStateList(R.styleable.TextInputLayout_counterTextColor)); 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_counterOverflowTextColor))
      setCounterOverflowTextColor(tintTypedArray.getColorStateList(R.styleable.TextInputLayout_counterOverflowTextColor)); 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_placeholderTextColor))
      setPlaceholderTextColor(tintTypedArray.getColorStateList(R.styleable.TextInputLayout_placeholderTextColor)); 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_prefixTextColor))
      setPrefixTextColor(tintTypedArray.getColorStateList(R.styleable.TextInputLayout_prefixTextColor)); 
    if (tintTypedArray.hasValue(R.styleable.TextInputLayout_suffixTextColor))
      setSuffixTextColor(tintTypedArray.getColorStateList(R.styleable.TextInputLayout_suffixTextColor)); 
    setCounterEnabled(bool1);
    setEnabled(tintTypedArray.getBoolean(R.styleable.TextInputLayout_android_enabled, true));
    tintTypedArray.recycle();
    ViewCompat.setImportantForAccessibility((View)this, 2);
    if (Build.VERSION.SDK_INT >= 26)
      ViewCompat.setImportantForAutofill((View)this, 1); 
  }
  
  private void addPlaceholderTextView() {
    TextView textView = this.placeholderTextView;
    if (textView != null) {
      this.inputFrame.addView((View)textView);
      this.placeholderTextView.setVisibility(0);
    } 
  }
  
  private void adjustFilledEditTextPaddingForLargeFont() {
    if (this.editText != null && this.boxBackgroundMode == 1)
      if (MaterialResources.isFontScaleAtLeast2_0(getContext())) {
        EditText editText = this.editText;
        ViewCompat.setPaddingRelative((View)editText, ViewCompat.getPaddingStart((View)editText), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top), ViewCompat.getPaddingEnd((View)this.editText), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_bottom));
      } else if (MaterialResources.isFontScaleAtLeast1_3(getContext())) {
        EditText editText = this.editText;
        ViewCompat.setPaddingRelative((View)editText, ViewCompat.getPaddingStart((View)editText), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top), ViewCompat.getPaddingEnd((View)this.editText), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_bottom));
      }  
  }
  
  private void applyBoxAttributes() {
    MaterialShapeDrawable materialShapeDrawable = this.boxBackground;
    if (materialShapeDrawable == null)
      return; 
    materialShapeDrawable.setShapeAppearanceModel(this.shapeAppearanceModel);
    if (canDrawOutlineStroke())
      this.boxBackground.setStroke(this.boxStrokeWidthPx, this.boxStrokeColor); 
    int i = calculateBoxBackgroundColor();
    this.boxBackgroundColor = i;
    this.boxBackground.setFillColor(ColorStateList.valueOf(i));
    if (this.endIconMode == 3)
      this.editText.getBackground().invalidateSelf(); 
    applyBoxUnderlineAttributes();
    invalidate();
  }
  
  private void applyBoxUnderlineAttributes() {
    if (this.boxUnderline == null)
      return; 
    if (canDrawStroke())
      this.boxUnderline.setFillColor(ColorStateList.valueOf(this.boxStrokeColor)); 
    invalidate();
  }
  
  private void applyCutoutPadding(RectF paramRectF) {
    paramRectF.left -= this.boxLabelCutoutPaddingPx;
    paramRectF.top -= this.boxLabelCutoutPaddingPx;
    paramRectF.right += this.boxLabelCutoutPaddingPx;
    paramRectF.bottom += this.boxLabelCutoutPaddingPx;
  }
  
  private void applyEndIconTint() {
    applyIconTint(this.endIconView, this.hasEndIconTintList, this.endIconTintList, this.hasEndIconTintMode, this.endIconTintMode);
  }
  
  private void applyIconTint(CheckableImageButton paramCheckableImageButton, boolean paramBoolean1, ColorStateList paramColorStateList, boolean paramBoolean2, PorterDuff.Mode paramMode) {
    // Byte code:
    //   0: aload_1
    //   1: invokevirtual getDrawable : ()Landroid/graphics/drawable/Drawable;
    //   4: astore #7
    //   6: aload #7
    //   8: astore #6
    //   10: aload #7
    //   12: ifnull -> 68
    //   15: iload_2
    //   16: ifne -> 28
    //   19: aload #7
    //   21: astore #6
    //   23: iload #4
    //   25: ifeq -> 68
    //   28: aload #7
    //   30: invokestatic wrap : (Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;
    //   33: invokevirtual mutate : ()Landroid/graphics/drawable/Drawable;
    //   36: astore #7
    //   38: iload_2
    //   39: ifeq -> 48
    //   42: aload #7
    //   44: aload_3
    //   45: invokestatic setTintList : (Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;)V
    //   48: aload #7
    //   50: astore #6
    //   52: iload #4
    //   54: ifeq -> 68
    //   57: aload #7
    //   59: aload #5
    //   61: invokestatic setTintMode : (Landroid/graphics/drawable/Drawable;Landroid/graphics/PorterDuff$Mode;)V
    //   64: aload #7
    //   66: astore #6
    //   68: aload_1
    //   69: invokevirtual getDrawable : ()Landroid/graphics/drawable/Drawable;
    //   72: aload #6
    //   74: if_acmpeq -> 83
    //   77: aload_1
    //   78: aload #6
    //   80: invokevirtual setImageDrawable : (Landroid/graphics/drawable/Drawable;)V
    //   83: return
  }
  
  private void applyStartIconTint() {
    applyIconTint(this.startIconView, this.hasStartIconTintList, this.startIconTintList, this.hasStartIconTintMode, this.startIconTintMode);
  }
  
  private void assignBoxBackgroundByMode() {
    int i = this.boxBackgroundMode;
    if (i != 0) {
      if (i != 1) {
        if (i == 2) {
          if (this.hintEnabled && !(this.boxBackground instanceof CutoutDrawable)) {
            this.boxBackground = new CutoutDrawable(this.shapeAppearanceModel);
          } else {
            this.boxBackground = new MaterialShapeDrawable(this.shapeAppearanceModel);
          } 
          this.boxUnderline = null;
        } else {
          StringBuilder stringBuilder = new StringBuilder();
          stringBuilder.append(this.boxBackgroundMode);
          stringBuilder.append(" is illegal; only @BoxBackgroundMode constants are supported.");
          throw new IllegalArgumentException(stringBuilder.toString());
        } 
      } else {
        this.boxBackground = new MaterialShapeDrawable(this.shapeAppearanceModel);
        this.boxUnderline = new MaterialShapeDrawable();
      } 
    } else {
      this.boxBackground = null;
      this.boxUnderline = null;
    } 
  }
  
  private int calculateBoxBackgroundColor() {
    int i = this.boxBackgroundColor;
    if (this.boxBackgroundMode == 1)
      i = MaterialColors.layer(MaterialColors.getColor((View)this, R.attr.colorSurface, 0), this.boxBackgroundColor); 
    return i;
  }
  
  private Rect calculateCollapsedTextBounds(Rect paramRect) {
    if (this.editText != null) {
      boolean bool;
      Rect rect = this.tmpBoundsRect;
      if (ViewCompat.getLayoutDirection((View)this) == 1) {
        bool = true;
      } else {
        bool = false;
      } 
      rect.bottom = paramRect.bottom;
      int i = this.boxBackgroundMode;
      if (i != 1) {
        if (i != 2) {
          rect.left = getLabelLeftBoundAlightWithPrefix(paramRect.left, bool);
          rect.top = getPaddingTop();
          rect.right = getLabelRightBoundAlignedWithSuffix(paramRect.right, bool);
          return rect;
        } 
        paramRect.left += this.editText.getPaddingLeft();
        paramRect.top -= calculateLabelMarginTop();
        paramRect.right -= this.editText.getPaddingRight();
        return rect;
      } 
      rect.left = getLabelLeftBoundAlightWithPrefix(paramRect.left, bool);
      paramRect.top += this.boxCollapsedPaddingTopPx;
      rect.right = getLabelRightBoundAlignedWithSuffix(paramRect.right, bool);
      return rect;
    } 
    throw new IllegalStateException();
  }
  
  private int calculateExpandedLabelBottom(Rect paramRect1, Rect paramRect2, float paramFloat) {
    return isSingleLineFilledTextField() ? (int)(paramRect2.top + paramFloat) : (paramRect1.bottom - this.editText.getCompoundPaddingBottom());
  }
  
  private int calculateExpandedLabelTop(Rect paramRect, float paramFloat) {
    return isSingleLineFilledTextField() ? (int)(paramRect.centerY() - paramFloat / 2.0F) : (paramRect.top + this.editText.getCompoundPaddingTop());
  }
  
  private Rect calculateExpandedTextBounds(Rect paramRect) {
    if (this.editText != null) {
      Rect rect = this.tmpBoundsRect;
      float f = this.collapsingTextHelper.getExpandedTextHeight();
      paramRect.left += this.editText.getCompoundPaddingLeft();
      rect.top = calculateExpandedLabelTop(paramRect, f);
      paramRect.right -= this.editText.getCompoundPaddingRight();
      rect.bottom = calculateExpandedLabelBottom(paramRect, rect, f);
      return rect;
    } 
    throw new IllegalStateException();
  }
  
  private int calculateLabelMarginTop() {
    if (!this.hintEnabled)
      return 0; 
    int i = this.boxBackgroundMode;
    if (i != 0 && i != 1) {
      if (i != 2)
        return 0; 
      float f1 = this.collapsingTextHelper.getCollapsedTextHeight() / 2.0F;
      return (int)f1;
    } 
    float f = this.collapsingTextHelper.getCollapsedTextHeight();
    return (int)f;
  }
  
  private boolean canDrawOutlineStroke() {
    boolean bool;
    if (this.boxBackgroundMode == 2 && canDrawStroke()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private boolean canDrawStroke() {
    boolean bool;
    if (this.boxStrokeWidthPx > -1 && this.boxStrokeColor != 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private void closeCutout() {
    if (cutoutEnabled())
      ((CutoutDrawable)this.boxBackground).removeCutout(); 
  }
  
  private void collapseHint(boolean paramBoolean) {
    ValueAnimator valueAnimator = this.animator;
    if (valueAnimator != null && valueAnimator.isRunning())
      this.animator.cancel(); 
    if (paramBoolean && this.hintAnimationEnabled) {
      animateToExpansionFraction(1.0F);
    } else {
      this.collapsingTextHelper.setExpansionFraction(1.0F);
    } 
    this.hintExpanded = false;
    if (cutoutEnabled())
      openCutout(); 
    updatePlaceholderText();
    updatePrefixTextVisibility();
    updateSuffixTextVisibility();
  }
  
  private boolean cutoutEnabled() {
    boolean bool;
    if (this.hintEnabled && !TextUtils.isEmpty(this.hint) && this.boxBackground instanceof CutoutDrawable) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private void dispatchOnEditTextAttached() {
    Iterator<OnEditTextAttachedListener> iterator = this.editTextAttachedListeners.iterator();
    while (iterator.hasNext())
      ((OnEditTextAttachedListener)iterator.next()).onEditTextAttached(this); 
  }
  
  private void dispatchOnEndIconChanged(int paramInt) {
    Iterator<OnEndIconChangedListener> iterator = this.endIconChangedListeners.iterator();
    while (iterator.hasNext())
      ((OnEndIconChangedListener)iterator.next()).onEndIconChanged(this, paramInt); 
  }
  
  private void drawBoxUnderline(Canvas paramCanvas) {
    MaterialShapeDrawable materialShapeDrawable = this.boxUnderline;
    if (materialShapeDrawable != null) {
      Rect rect = materialShapeDrawable.getBounds();
      rect.top = rect.bottom - this.boxStrokeWidthPx;
      this.boxUnderline.draw(paramCanvas);
    } 
  }
  
  private void drawHint(Canvas paramCanvas) {
    if (this.hintEnabled)
      this.collapsingTextHelper.draw(paramCanvas); 
  }
  
  private void expandHint(boolean paramBoolean) {
    ValueAnimator valueAnimator = this.animator;
    if (valueAnimator != null && valueAnimator.isRunning())
      this.animator.cancel(); 
    if (paramBoolean && this.hintAnimationEnabled) {
      animateToExpansionFraction(0.0F);
    } else {
      this.collapsingTextHelper.setExpansionFraction(0.0F);
    } 
    if (cutoutEnabled() && ((CutoutDrawable)this.boxBackground).hasCutout())
      closeCutout(); 
    this.hintExpanded = true;
    hidePlaceholderText();
    updatePrefixTextVisibility();
    updateSuffixTextVisibility();
  }
  
  private EndIconDelegate getEndIconDelegate() {
    EndIconDelegate endIconDelegate = (EndIconDelegate)this.endIconDelegates.get(this.endIconMode);
    if (endIconDelegate == null)
      endIconDelegate = (EndIconDelegate)this.endIconDelegates.get(0); 
    return endIconDelegate;
  }
  
  private CheckableImageButton getEndIconToUpdateDummyDrawable() {
    return (this.errorIconView.getVisibility() == 0) ? this.errorIconView : ((hasEndIcon() && isEndIconVisible()) ? this.endIconView : null);
  }
  
  private int getLabelLeftBoundAlightWithPrefix(int paramInt, boolean paramBoolean) {
    int i = paramInt + this.editText.getCompoundPaddingLeft();
    paramInt = i;
    if (this.prefixText != null) {
      paramInt = i;
      if (!paramBoolean)
        paramInt = i - this.prefixTextView.getMeasuredWidth() + this.prefixTextView.getPaddingLeft(); 
    } 
    return paramInt;
  }
  
  private int getLabelRightBoundAlignedWithSuffix(int paramInt, boolean paramBoolean) {
    int i = paramInt - this.editText.getCompoundPaddingRight();
    paramInt = i;
    if (this.prefixText != null) {
      paramInt = i;
      if (paramBoolean)
        paramInt = i + this.prefixTextView.getMeasuredWidth() - this.prefixTextView.getPaddingRight(); 
    } 
    return paramInt;
  }
  
  private boolean hasEndIcon() {
    boolean bool;
    if (this.endIconMode != 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private void hidePlaceholderText() {
    TextView textView = this.placeholderTextView;
    if (textView != null && this.placeholderEnabled) {
      textView.setText(null);
      this.placeholderTextView.setVisibility(4);
    } 
  }
  
  private boolean isErrorIconVisible() {
    boolean bool;
    if (this.errorIconView.getVisibility() == 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private boolean isSingleLineFilledTextField() {
    int i = this.boxBackgroundMode;
    boolean bool = true;
    if (i == 1) {
      boolean bool1 = bool;
      if (Build.VERSION.SDK_INT >= 16) {
        if (this.editText.getMinLines() <= 1)
          return bool; 
      } else {
        return bool1;
      } 
    } 
    return false;
  }
  
  private int[] mergeIconState(CheckableImageButton paramCheckableImageButton) {
    int[] arrayOfInt2 = getDrawableState();
    int[] arrayOfInt1 = paramCheckableImageButton.getDrawableState();
    int i = arrayOfInt2.length;
    arrayOfInt2 = Arrays.copyOf(arrayOfInt2, arrayOfInt2.length + arrayOfInt1.length);
    System.arraycopy(arrayOfInt1, 0, arrayOfInt2, i, arrayOfInt1.length);
    return arrayOfInt2;
  }
  
  private void onApplyBoxBackgroundMode() {
    assignBoxBackgroundByMode();
    setEditTextBoxBackground();
    updateTextInputBoxState();
    updateBoxCollapsedPaddingTop();
    adjustFilledEditTextPaddingForLargeFont();
    if (this.boxBackgroundMode != 0)
      updateInputLayoutMargins(); 
  }
  
  private void openCutout() {
    if (!cutoutEnabled())
      return; 
    RectF rectF = this.tmpRectF;
    this.collapsingTextHelper.getCollapsedTextActualBounds(rectF, this.editText.getWidth(), this.editText.getGravity());
    applyCutoutPadding(rectF);
    rectF.offset(-getPaddingLeft(), -getPaddingTop());
    ((CutoutDrawable)this.boxBackground).setCutout(rectF);
  }
  
  private static void recursiveSetEnabled(ViewGroup paramViewGroup, boolean paramBoolean) {
    int i = paramViewGroup.getChildCount();
    for (byte b = 0; b < i; b++) {
      View view = paramViewGroup.getChildAt(b);
      view.setEnabled(paramBoolean);
      if (view instanceof ViewGroup)
        recursiveSetEnabled((ViewGroup)view, paramBoolean); 
    } 
  }
  
  private void refreshIconDrawableState(CheckableImageButton paramCheckableImageButton, ColorStateList paramColorStateList) {
    Drawable drawable = paramCheckableImageButton.getDrawable();
    if (paramCheckableImageButton.getDrawable() != null && paramColorStateList != null && paramColorStateList.isStateful()) {
      int i = paramColorStateList.getColorForState(mergeIconState(paramCheckableImageButton), paramColorStateList.getDefaultColor());
      Drawable drawable1 = DrawableCompat.wrap(drawable).mutate();
      DrawableCompat.setTintList(drawable1, ColorStateList.valueOf(i));
      paramCheckableImageButton.setImageDrawable(drawable1);
    } 
  }
  
  private void removePlaceholderTextView() {
    TextView textView = this.placeholderTextView;
    if (textView != null)
      textView.setVisibility(8); 
  }
  
  private void setEditText(EditText paramEditText) {
    if (this.editText == null) {
      if (this.endIconMode != 3 && !(paramEditText instanceof TextInputEditText))
        Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead."); 
      this.editText = paramEditText;
      onApplyBoxBackgroundMode();
      setTextInputAccessibilityDelegate(new AccessibilityDelegate(this));
      this.collapsingTextHelper.setTypefaces(this.editText.getTypeface());
      this.collapsingTextHelper.setExpandedTextSize(this.editText.getTextSize());
      int i = this.editText.getGravity();
      this.collapsingTextHelper.setCollapsedTextGravity(i & 0xFFFFFF8F | 0x30);
      this.collapsingTextHelper.setExpandedTextGravity(i);
      this.editText.addTextChangedListener(new TextWatcher() {
            final TextInputLayout this$0;
            
            public void afterTextChanged(Editable param1Editable) {
              TextInputLayout textInputLayout = TextInputLayout.this;
              textInputLayout.updateLabelState(textInputLayout.restoringSavedState ^ true);
              if (TextInputLayout.this.counterEnabled)
                TextInputLayout.this.updateCounter(param1Editable.length()); 
              if (TextInputLayout.this.placeholderEnabled)
                TextInputLayout.this.updatePlaceholderText(param1Editable.length()); 
            }
            
            public void beforeTextChanged(CharSequence param1CharSequence, int param1Int1, int param1Int2, int param1Int3) {}
            
            public void onTextChanged(CharSequence param1CharSequence, int param1Int1, int param1Int2, int param1Int3) {}
          });
      if (this.defaultHintTextColor == null)
        this.defaultHintTextColor = this.editText.getHintTextColors(); 
      if (this.hintEnabled) {
        if (TextUtils.isEmpty(this.hint)) {
          CharSequence charSequence = this.editText.getHint();
          this.originalHint = charSequence;
          setHint(charSequence);
          this.editText.setHint(null);
        } 
        this.isProvidingHint = true;
      } 
      if (this.counterView != null)
        updateCounter(this.editText.getText().length()); 
      updateEditTextBackground();
      this.indicatorViewController.adjustIndicatorPadding();
      this.startLayout.bringToFront();
      this.endLayout.bringToFront();
      this.endIconFrame.bringToFront();
      this.errorIconView.bringToFront();
      dispatchOnEditTextAttached();
      updatePrefixTextViewPadding();
      updateSuffixTextViewPadding();
      if (!isEnabled())
        paramEditText.setEnabled(false); 
      updateLabelState(false, true);
      return;
    } 
    throw new IllegalArgumentException("We already have an EditText, can only have one");
  }
  
  private void setEditTextBoxBackground() {
    if (shouldUseEditTextBackgroundForBoxBackground())
      ViewCompat.setBackground((View)this.editText, (Drawable)this.boxBackground); 
  }
  
  private void setErrorIconVisible(boolean paramBoolean) {
    CheckableImageButton checkableImageButton = this.errorIconView;
    boolean bool = false;
    if (paramBoolean) {
      b = 0;
    } else {
      b = 8;
    } 
    checkableImageButton.setVisibility(b);
    FrameLayout frameLayout = this.endIconFrame;
    byte b = bool;
    if (paramBoolean)
      b = 8; 
    frameLayout.setVisibility(b);
    updateSuffixTextViewPadding();
    if (!hasEndIcon())
      updateDummyDrawables(); 
  }
  
  private void setHintInternal(CharSequence paramCharSequence) {
    if (!TextUtils.equals(paramCharSequence, this.hint)) {
      this.hint = paramCharSequence;
      this.collapsingTextHelper.setText(paramCharSequence);
      if (!this.hintExpanded)
        openCutout(); 
    } 
  }
  
  private static void setIconClickable(CheckableImageButton paramCheckableImageButton, View.OnLongClickListener paramOnLongClickListener) {
    boolean bool1;
    boolean bool = ViewCompat.hasOnClickListeners((View)paramCheckableImageButton);
    boolean bool2 = false;
    byte b = 1;
    if (paramOnLongClickListener != null) {
      bool1 = true;
    } else {
      bool1 = false;
    } 
    if (bool || bool1)
      bool2 = true; 
    paramCheckableImageButton.setFocusable(bool2);
    paramCheckableImageButton.setClickable(bool);
    paramCheckableImageButton.setPressable(bool);
    paramCheckableImageButton.setLongClickable(bool1);
    if (!bool2)
      b = 2; 
    ViewCompat.setImportantForAccessibility((View)paramCheckableImageButton, b);
  }
  
  private static void setIconOnClickListener(CheckableImageButton paramCheckableImageButton, View.OnClickListener paramOnClickListener, View.OnLongClickListener paramOnLongClickListener) {
    paramCheckableImageButton.setOnClickListener(paramOnClickListener);
    setIconClickable(paramCheckableImageButton, paramOnLongClickListener);
  }
  
  private static void setIconOnLongClickListener(CheckableImageButton paramCheckableImageButton, View.OnLongClickListener paramOnLongClickListener) {
    paramCheckableImageButton.setOnLongClickListener(paramOnLongClickListener);
    setIconClickable(paramCheckableImageButton, paramOnLongClickListener);
  }
  
  private void setPlaceholderTextEnabled(boolean paramBoolean) {
    if (this.placeholderEnabled == paramBoolean)
      return; 
    if (paramBoolean) {
      AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
      this.placeholderTextView = (TextView)appCompatTextView;
      appCompatTextView.setId(R.id.textinput_placeholder);
      ViewCompat.setAccessibilityLiveRegion((View)this.placeholderTextView, 1);
      setPlaceholderTextAppearance(this.placeholderTextAppearance);
      setPlaceholderTextColor(this.placeholderTextColor);
      addPlaceholderTextView();
    } else {
      removePlaceholderTextView();
      this.placeholderTextView = null;
    } 
    this.placeholderEnabled = paramBoolean;
  }
  
  private boolean shouldUpdateEndDummyDrawable() {
    boolean bool;
    if ((this.errorIconView.getVisibility() == 0 || (hasEndIcon() && isEndIconVisible()) || this.suffixText != null) && this.endLayout.getMeasuredWidth() > 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private boolean shouldUpdateStartDummyDrawable() {
    boolean bool;
    if ((getStartIconDrawable() != null || this.prefixText != null) && this.startLayout.getMeasuredWidth() > 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private boolean shouldUseEditTextBackgroundForBoxBackground() {
    boolean bool;
    EditText editText = this.editText;
    if (editText != null && this.boxBackground != null && editText.getBackground() == null && this.boxBackgroundMode != 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private void showPlaceholderText() {
    TextView textView = this.placeholderTextView;
    if (textView != null && this.placeholderEnabled) {
      textView.setText(this.placeholderText);
      this.placeholderTextView.setVisibility(0);
      this.placeholderTextView.bringToFront();
    } 
  }
  
  private void tintEndIconOnError(boolean paramBoolean) {
    if (paramBoolean && getEndIconDrawable() != null) {
      Drawable drawable = DrawableCompat.wrap(getEndIconDrawable()).mutate();
      DrawableCompat.setTint(drawable, this.indicatorViewController.getErrorViewCurrentTextColor());
      this.endIconView.setImageDrawable(drawable);
    } else {
      applyEndIconTint();
    } 
  }
  
  private void updateBoxCollapsedPaddingTop() {
    if (this.boxBackgroundMode == 1)
      if (MaterialResources.isFontScaleAtLeast2_0(getContext())) {
        this.boxCollapsedPaddingTopPx = getResources().getDimensionPixelSize(R.dimen.material_font_2_0_box_collapsed_padding_top);
      } else if (MaterialResources.isFontScaleAtLeast1_3(getContext())) {
        this.boxCollapsedPaddingTopPx = getResources().getDimensionPixelSize(R.dimen.material_font_1_3_box_collapsed_padding_top);
      }  
  }
  
  private void updateBoxUnderlineBounds(Rect paramRect) {
    if (this.boxUnderline != null) {
      int i = paramRect.bottom;
      int j = this.boxStrokeWidthFocusedPx;
      this.boxUnderline.setBounds(paramRect.left, i - j, paramRect.right, paramRect.bottom);
    } 
  }
  
  private void updateCounter() {
    if (this.counterView != null) {
      int i;
      EditText editText = this.editText;
      if (editText == null) {
        i = 0;
      } else {
        i = editText.getText().length();
      } 
      updateCounter(i);
    } 
  }
  
  private static void updateCounterContentDescription(Context paramContext, TextView paramTextView, int paramInt1, int paramInt2, boolean paramBoolean) {
    int i;
    if (paramBoolean) {
      i = R.string.character_counter_overflowed_content_description;
    } else {
      i = R.string.character_counter_content_description;
    } 
    paramTextView.setContentDescription(paramContext.getString(i, new Object[] { Integer.valueOf(paramInt1), Integer.valueOf(paramInt2) }));
  }
  
  private void updateCounterTextAppearanceAndColor() {
    TextView textView = this.counterView;
    if (textView != null) {
      int i;
      if (this.counterOverflowed) {
        i = this.counterOverflowTextAppearance;
      } else {
        i = this.counterTextAppearance;
      } 
      setTextAppearanceCompatWithErrorFallback(textView, i);
      if (!this.counterOverflowed) {
        ColorStateList colorStateList = this.counterTextColor;
        if (colorStateList != null)
          this.counterView.setTextColor(colorStateList); 
      } 
      if (this.counterOverflowed) {
        ColorStateList colorStateList = this.counterOverflowTextColor;
        if (colorStateList != null)
          this.counterView.setTextColor(colorStateList); 
      } 
    } 
  }
  
  private boolean updateDummyDrawables() {
    // Byte code:
    //   0: aload_0
    //   1: getfield editText : Landroid/widget/EditText;
    //   4: ifnonnull -> 9
    //   7: iconst_0
    //   8: ireturn
    //   9: aload_0
    //   10: invokespecial shouldUpdateStartDummyDrawable : ()Z
    //   13: istore_3
    //   14: iconst_1
    //   15: istore #4
    //   17: iconst_1
    //   18: istore #5
    //   20: iload_3
    //   21: ifeq -> 136
    //   24: aload_0
    //   25: getfield startLayout : Landroid/widget/LinearLayout;
    //   28: invokevirtual getMeasuredWidth : ()I
    //   31: aload_0
    //   32: getfield editText : Landroid/widget/EditText;
    //   35: invokevirtual getPaddingLeft : ()I
    //   38: isub
    //   39: istore_1
    //   40: aload_0
    //   41: getfield startDummyDrawable : Landroid/graphics/drawable/Drawable;
    //   44: ifnull -> 55
    //   47: aload_0
    //   48: getfield startDummyDrawableWidth : I
    //   51: iload_1
    //   52: if_icmpeq -> 84
    //   55: new android/graphics/drawable/ColorDrawable
    //   58: dup
    //   59: invokespecial <init> : ()V
    //   62: astore #6
    //   64: aload_0
    //   65: aload #6
    //   67: putfield startDummyDrawable : Landroid/graphics/drawable/Drawable;
    //   70: aload_0
    //   71: iload_1
    //   72: putfield startDummyDrawableWidth : I
    //   75: aload #6
    //   77: iconst_0
    //   78: iconst_0
    //   79: iload_1
    //   80: iconst_1
    //   81: invokevirtual setBounds : (IIII)V
    //   84: aload_0
    //   85: getfield editText : Landroid/widget/EditText;
    //   88: invokestatic getCompoundDrawablesRelative : (Landroid/widget/TextView;)[Landroid/graphics/drawable/Drawable;
    //   91: astore #8
    //   93: aload #8
    //   95: iconst_0
    //   96: aaload
    //   97: astore #7
    //   99: aload_0
    //   100: getfield startDummyDrawable : Landroid/graphics/drawable/Drawable;
    //   103: astore #6
    //   105: aload #7
    //   107: aload #6
    //   109: if_acmpeq -> 182
    //   112: aload_0
    //   113: getfield editText : Landroid/widget/EditText;
    //   116: aload #6
    //   118: aload #8
    //   120: iconst_1
    //   121: aaload
    //   122: aload #8
    //   124: iconst_2
    //   125: aaload
    //   126: aload #8
    //   128: iconst_3
    //   129: aaload
    //   130: invokestatic setCompoundDrawablesRelative : (Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    //   133: goto -> 177
    //   136: aload_0
    //   137: getfield startDummyDrawable : Landroid/graphics/drawable/Drawable;
    //   140: ifnull -> 182
    //   143: aload_0
    //   144: getfield editText : Landroid/widget/EditText;
    //   147: invokestatic getCompoundDrawablesRelative : (Landroid/widget/TextView;)[Landroid/graphics/drawable/Drawable;
    //   150: astore #6
    //   152: aload_0
    //   153: getfield editText : Landroid/widget/EditText;
    //   156: aconst_null
    //   157: aload #6
    //   159: iconst_1
    //   160: aaload
    //   161: aload #6
    //   163: iconst_2
    //   164: aaload
    //   165: aload #6
    //   167: iconst_3
    //   168: aaload
    //   169: invokestatic setCompoundDrawablesRelative : (Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    //   172: aload_0
    //   173: aconst_null
    //   174: putfield startDummyDrawable : Landroid/graphics/drawable/Drawable;
    //   177: iconst_1
    //   178: istore_3
    //   179: goto -> 184
    //   182: iconst_0
    //   183: istore_3
    //   184: aload_0
    //   185: invokespecial shouldUpdateEndDummyDrawable : ()Z
    //   188: ifeq -> 402
    //   191: aload_0
    //   192: getfield suffixTextView : Landroid/widget/TextView;
    //   195: invokevirtual getMeasuredWidth : ()I
    //   198: aload_0
    //   199: getfield editText : Landroid/widget/EditText;
    //   202: invokevirtual getPaddingRight : ()I
    //   205: isub
    //   206: istore_2
    //   207: aload_0
    //   208: invokespecial getEndIconToUpdateDummyDrawable : ()Lcom/google/android/material/internal/CheckableImageButton;
    //   211: astore #6
    //   213: iload_2
    //   214: istore_1
    //   215: aload #6
    //   217: ifnull -> 240
    //   220: iload_2
    //   221: aload #6
    //   223: invokevirtual getMeasuredWidth : ()I
    //   226: iadd
    //   227: aload #6
    //   229: invokevirtual getLayoutParams : ()Landroid/view/ViewGroup$LayoutParams;
    //   232: checkcast android/view/ViewGroup$MarginLayoutParams
    //   235: invokestatic getMarginStart : (Landroid/view/ViewGroup$MarginLayoutParams;)I
    //   238: iadd
    //   239: istore_1
    //   240: aload_0
    //   241: getfield editText : Landroid/widget/EditText;
    //   244: invokestatic getCompoundDrawablesRelative : (Landroid/widget/TextView;)[Landroid/graphics/drawable/Drawable;
    //   247: astore #6
    //   249: aload_0
    //   250: getfield endDummyDrawable : Landroid/graphics/drawable/Drawable;
    //   253: astore #7
    //   255: aload #7
    //   257: ifnull -> 311
    //   260: aload_0
    //   261: getfield endDummyDrawableWidth : I
    //   264: iload_1
    //   265: if_icmpeq -> 311
    //   268: aload_0
    //   269: iload_1
    //   270: putfield endDummyDrawableWidth : I
    //   273: aload #7
    //   275: iconst_0
    //   276: iconst_0
    //   277: iload_1
    //   278: iconst_1
    //   279: invokevirtual setBounds : (IIII)V
    //   282: aload_0
    //   283: getfield editText : Landroid/widget/EditText;
    //   286: aload #6
    //   288: iconst_0
    //   289: aaload
    //   290: aload #6
    //   292: iconst_1
    //   293: aaload
    //   294: aload_0
    //   295: getfield endDummyDrawable : Landroid/graphics/drawable/Drawable;
    //   298: aload #6
    //   300: iconst_3
    //   301: aaload
    //   302: invokestatic setCompoundDrawablesRelative : (Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    //   305: iload #4
    //   307: istore_3
    //   308: goto -> 466
    //   311: aload #7
    //   313: ifnonnull -> 345
    //   316: new android/graphics/drawable/ColorDrawable
    //   319: dup
    //   320: invokespecial <init> : ()V
    //   323: astore #7
    //   325: aload_0
    //   326: aload #7
    //   328: putfield endDummyDrawable : Landroid/graphics/drawable/Drawable;
    //   331: aload_0
    //   332: iload_1
    //   333: putfield endDummyDrawableWidth : I
    //   336: aload #7
    //   338: iconst_0
    //   339: iconst_0
    //   340: iload_1
    //   341: iconst_1
    //   342: invokevirtual setBounds : (IIII)V
    //   345: aload #6
    //   347: iconst_2
    //   348: aaload
    //   349: astore #8
    //   351: aload_0
    //   352: getfield endDummyDrawable : Landroid/graphics/drawable/Drawable;
    //   355: astore #7
    //   357: aload #8
    //   359: aload #7
    //   361: if_acmpeq -> 399
    //   364: aload_0
    //   365: aload #6
    //   367: iconst_2
    //   368: aaload
    //   369: putfield originalEditTextEndDrawable : Landroid/graphics/drawable/Drawable;
    //   372: aload_0
    //   373: getfield editText : Landroid/widget/EditText;
    //   376: aload #6
    //   378: iconst_0
    //   379: aaload
    //   380: aload #6
    //   382: iconst_1
    //   383: aaload
    //   384: aload #7
    //   386: aload #6
    //   388: iconst_3
    //   389: aaload
    //   390: invokestatic setCompoundDrawablesRelative : (Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    //   393: iload #4
    //   395: istore_3
    //   396: goto -> 466
    //   399: goto -> 466
    //   402: iload_3
    //   403: istore #4
    //   405: aload_0
    //   406: getfield endDummyDrawable : Landroid/graphics/drawable/Drawable;
    //   409: ifnull -> 469
    //   412: aload_0
    //   413: getfield editText : Landroid/widget/EditText;
    //   416: invokestatic getCompoundDrawablesRelative : (Landroid/widget/TextView;)[Landroid/graphics/drawable/Drawable;
    //   419: astore #6
    //   421: aload #6
    //   423: iconst_2
    //   424: aaload
    //   425: aload_0
    //   426: getfield endDummyDrawable : Landroid/graphics/drawable/Drawable;
    //   429: if_acmpne -> 461
    //   432: aload_0
    //   433: getfield editText : Landroid/widget/EditText;
    //   436: aload #6
    //   438: iconst_0
    //   439: aaload
    //   440: aload #6
    //   442: iconst_1
    //   443: aaload
    //   444: aload_0
    //   445: getfield originalEditTextEndDrawable : Landroid/graphics/drawable/Drawable;
    //   448: aload #6
    //   450: iconst_3
    //   451: aaload
    //   452: invokestatic setCompoundDrawablesRelative : (Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    //   455: iload #5
    //   457: istore_3
    //   458: goto -> 461
    //   461: aload_0
    //   462: aconst_null
    //   463: putfield endDummyDrawable : Landroid/graphics/drawable/Drawable;
    //   466: iload_3
    //   467: istore #4
    //   469: iload #4
    //   471: ireturn
  }
  
  private boolean updateEditTextHeightBasedOnIcon() {
    if (this.editText == null)
      return false; 
    int i = Math.max(this.endLayout.getMeasuredHeight(), this.startLayout.getMeasuredHeight());
    if (this.editText.getMeasuredHeight() < i) {
      this.editText.setMinimumHeight(i);
      return true;
    } 
    return false;
  }
  
  private void updateInputLayoutMargins() {
    if (this.boxBackgroundMode != 1) {
      LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams)this.inputFrame.getLayoutParams();
      int i = calculateLabelMarginTop();
      if (i != layoutParams.topMargin) {
        layoutParams.topMargin = i;
        this.inputFrame.requestLayout();
      } 
    } 
  }
  
  private void updateLabelState(boolean paramBoolean1, boolean paramBoolean2) {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual isEnabled : ()Z
    //   4: istore #7
    //   6: aload_0
    //   7: getfield editText : Landroid/widget/EditText;
    //   10: astore #8
    //   12: aload #8
    //   14: ifnull -> 33
    //   17: aload #8
    //   19: invokevirtual getText : ()Landroid/text/Editable;
    //   22: invokestatic isEmpty : (Ljava/lang/CharSequence;)Z
    //   25: ifne -> 33
    //   28: iconst_1
    //   29: istore_3
    //   30: goto -> 35
    //   33: iconst_0
    //   34: istore_3
    //   35: aload_0
    //   36: getfield editText : Landroid/widget/EditText;
    //   39: astore #8
    //   41: aload #8
    //   43: ifnull -> 60
    //   46: aload #8
    //   48: invokevirtual hasFocus : ()Z
    //   51: ifeq -> 60
    //   54: iconst_1
    //   55: istore #4
    //   57: goto -> 63
    //   60: iconst_0
    //   61: istore #4
    //   63: aload_0
    //   64: getfield indicatorViewController : Lcom/google/android/material/textfield/IndicatorViewController;
    //   67: invokevirtual errorShouldBeShown : ()Z
    //   70: istore #6
    //   72: aload_0
    //   73: getfield defaultHintTextColor : Landroid/content/res/ColorStateList;
    //   76: astore #8
    //   78: aload #8
    //   80: ifnull -> 103
    //   83: aload_0
    //   84: getfield collapsingTextHelper : Lcom/google/android/material/internal/CollapsingTextHelper;
    //   87: aload #8
    //   89: invokevirtual setCollapsedTextColor : (Landroid/content/res/ColorStateList;)V
    //   92: aload_0
    //   93: getfield collapsingTextHelper : Lcom/google/android/material/internal/CollapsingTextHelper;
    //   96: aload_0
    //   97: getfield defaultHintTextColor : Landroid/content/res/ColorStateList;
    //   100: invokevirtual setExpandedTextColor : (Landroid/content/res/ColorStateList;)V
    //   103: iload #7
    //   105: ifne -> 179
    //   108: aload_0
    //   109: getfield defaultHintTextColor : Landroid/content/res/ColorStateList;
    //   112: astore #8
    //   114: aload #8
    //   116: ifnull -> 146
    //   119: aload_0
    //   120: getfield disabledColor : I
    //   123: istore #5
    //   125: aload #8
    //   127: iconst_1
    //   128: newarray int
    //   130: dup
    //   131: iconst_0
    //   132: ldc_w -16842910
    //   135: iastore
    //   136: iload #5
    //   138: invokevirtual getColorForState : ([II)I
    //   141: istore #5
    //   143: goto -> 152
    //   146: aload_0
    //   147: getfield disabledColor : I
    //   150: istore #5
    //   152: aload_0
    //   153: getfield collapsingTextHelper : Lcom/google/android/material/internal/CollapsingTextHelper;
    //   156: iload #5
    //   158: invokestatic valueOf : (I)Landroid/content/res/ColorStateList;
    //   161: invokevirtual setCollapsedTextColor : (Landroid/content/res/ColorStateList;)V
    //   164: aload_0
    //   165: getfield collapsingTextHelper : Lcom/google/android/material/internal/CollapsingTextHelper;
    //   168: iload #5
    //   170: invokestatic valueOf : (I)Landroid/content/res/ColorStateList;
    //   173: invokevirtual setExpandedTextColor : (Landroid/content/res/ColorStateList;)V
    //   176: goto -> 259
    //   179: iload #6
    //   181: ifeq -> 201
    //   184: aload_0
    //   185: getfield collapsingTextHelper : Lcom/google/android/material/internal/CollapsingTextHelper;
    //   188: aload_0
    //   189: getfield indicatorViewController : Lcom/google/android/material/textfield/IndicatorViewController;
    //   192: invokevirtual getErrorViewTextColors : ()Landroid/content/res/ColorStateList;
    //   195: invokevirtual setCollapsedTextColor : (Landroid/content/res/ColorStateList;)V
    //   198: goto -> 259
    //   201: aload_0
    //   202: getfield counterOverflowed : Z
    //   205: ifeq -> 234
    //   208: aload_0
    //   209: getfield counterView : Landroid/widget/TextView;
    //   212: astore #8
    //   214: aload #8
    //   216: ifnull -> 234
    //   219: aload_0
    //   220: getfield collapsingTextHelper : Lcom/google/android/material/internal/CollapsingTextHelper;
    //   223: aload #8
    //   225: invokevirtual getTextColors : ()Landroid/content/res/ColorStateList;
    //   228: invokevirtual setCollapsedTextColor : (Landroid/content/res/ColorStateList;)V
    //   231: goto -> 259
    //   234: iload #4
    //   236: ifeq -> 259
    //   239: aload_0
    //   240: getfield focusedTextColor : Landroid/content/res/ColorStateList;
    //   243: astore #8
    //   245: aload #8
    //   247: ifnull -> 259
    //   250: aload_0
    //   251: getfield collapsingTextHelper : Lcom/google/android/material/internal/CollapsingTextHelper;
    //   254: aload #8
    //   256: invokevirtual setCollapsedTextColor : (Landroid/content/res/ColorStateList;)V
    //   259: iload_3
    //   260: ifne -> 304
    //   263: aload_0
    //   264: getfield expandedHintEnabled : Z
    //   267: ifeq -> 304
    //   270: aload_0
    //   271: invokevirtual isEnabled : ()Z
    //   274: ifeq -> 285
    //   277: iload #4
    //   279: ifeq -> 285
    //   282: goto -> 304
    //   285: iload_2
    //   286: ifne -> 296
    //   289: aload_0
    //   290: getfield hintExpanded : Z
    //   293: ifne -> 320
    //   296: aload_0
    //   297: iload_1
    //   298: invokespecial expandHint : (Z)V
    //   301: goto -> 320
    //   304: iload_2
    //   305: ifne -> 315
    //   308: aload_0
    //   309: getfield hintExpanded : Z
    //   312: ifeq -> 320
    //   315: aload_0
    //   316: iload_1
    //   317: invokespecial collapseHint : (Z)V
    //   320: return
  }
  
  private void updatePlaceholderMeasurementsBasedOnEditText() {
    if (this.placeholderTextView != null) {
      EditText editText = this.editText;
      if (editText != null) {
        int i = editText.getGravity();
        this.placeholderTextView.setGravity(i);
        this.placeholderTextView.setPadding(this.editText.getCompoundPaddingLeft(), this.editText.getCompoundPaddingTop(), this.editText.getCompoundPaddingRight(), this.editText.getCompoundPaddingBottom());
      } 
    } 
  }
  
  private void updatePlaceholderText() {
    int i;
    EditText editText = this.editText;
    if (editText == null) {
      i = 0;
    } else {
      i = editText.getText().length();
    } 
    updatePlaceholderText(i);
  }
  
  private void updatePlaceholderText(int paramInt) {
    if (paramInt == 0 && !this.hintExpanded) {
      showPlaceholderText();
    } else {
      hidePlaceholderText();
    } 
  }
  
  private void updatePrefixTextViewPadding() {
    int i;
    if (this.editText == null)
      return; 
    if (isStartIconVisible()) {
      i = 0;
    } else {
      i = ViewCompat.getPaddingStart((View)this.editText);
    } 
    ViewCompat.setPaddingRelative((View)this.prefixTextView, i, this.editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), this.editText.getCompoundPaddingBottom());
  }
  
  private void updatePrefixTextVisibility() {
    byte b;
    TextView textView = this.prefixTextView;
    if (this.prefixText != null && !isHintExpanded()) {
      b = 0;
    } else {
      b = 8;
    } 
    textView.setVisibility(b);
    updateDummyDrawables();
  }
  
  private void updateStrokeErrorColor(boolean paramBoolean1, boolean paramBoolean2) {
    int k = this.strokeErrorColor.getDefaultColor();
    int i = this.strokeErrorColor.getColorForState(new int[] { 16843623, 16842910 }, k);
    int j = this.strokeErrorColor.getColorForState(new int[] { 16843518, 16842910 }, k);
    if (paramBoolean1) {
      this.boxStrokeColor = j;
    } else if (paramBoolean2) {
      this.boxStrokeColor = i;
    } else {
      this.boxStrokeColor = k;
    } 
  }
  
  private void updateSuffixTextViewPadding() {
    int i;
    if (this.editText == null)
      return; 
    if (isEndIconVisible() || isErrorIconVisible()) {
      i = 0;
    } else {
      i = ViewCompat.getPaddingEnd((View)this.editText);
    } 
    ViewCompat.setPaddingRelative((View)this.suffixTextView, getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), this.editText.getPaddingTop(), i, this.editText.getPaddingBottom());
  }
  
  private void updateSuffixTextVisibility() {
    boolean bool;
    int i = this.suffixTextView.getVisibility();
    CharSequence charSequence = this.suffixText;
    byte b = 0;
    if (charSequence != null && !isHintExpanded()) {
      bool = true;
    } else {
      bool = false;
    } 
    TextView textView = this.suffixTextView;
    if (!bool)
      b = 8; 
    textView.setVisibility(b);
    if (i != this.suffixTextView.getVisibility())
      getEndIconDelegate().onSuffixVisibilityChanged(bool); 
    updateDummyDrawables();
  }
  
  public void addOnEditTextAttachedListener(OnEditTextAttachedListener paramOnEditTextAttachedListener) {
    this.editTextAttachedListeners.add(paramOnEditTextAttachedListener);
    if (this.editText != null)
      paramOnEditTextAttachedListener.onEditTextAttached(this); 
  }
  
  public void addOnEndIconChangedListener(OnEndIconChangedListener paramOnEndIconChangedListener) {
    this.endIconChangedListeners.add(paramOnEndIconChangedListener);
  }
  
  public void addView(View paramView, int paramInt, ViewGroup.LayoutParams paramLayoutParams) {
    if (paramView instanceof EditText) {
      FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(paramLayoutParams);
      layoutParams.gravity = layoutParams.gravity & 0xFFFFFF8F | 0x10;
      this.inputFrame.addView(paramView, (ViewGroup.LayoutParams)layoutParams);
      this.inputFrame.setLayoutParams(paramLayoutParams);
      updateInputLayoutMargins();
      setEditText((EditText)paramView);
    } else {
      super.addView(paramView, paramInt, paramLayoutParams);
    } 
  }
  
  void animateToExpansionFraction(float paramFloat) {
    if (this.collapsingTextHelper.getExpansionFraction() == paramFloat)
      return; 
    if (this.animator == null) {
      ValueAnimator valueAnimator = new ValueAnimator();
      this.animator = valueAnimator;
      valueAnimator.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
      this.animator.setDuration(167L);
      this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            final TextInputLayout this$0;
            
            public void onAnimationUpdate(ValueAnimator param1ValueAnimator) {
              TextInputLayout.this.collapsingTextHelper.setExpansionFraction(((Float)param1ValueAnimator.getAnimatedValue()).floatValue());
            }
          });
    } 
    this.animator.setFloatValues(new float[] { this.collapsingTextHelper.getExpansionFraction(), paramFloat });
    this.animator.start();
  }
  
  public void clearOnEditTextAttachedListeners() {
    this.editTextAttachedListeners.clear();
  }
  
  public void clearOnEndIconChangedListeners() {
    this.endIconChangedListeners.clear();
  }
  
  boolean cutoutIsOpen() {
    boolean bool;
    if (cutoutEnabled() && ((CutoutDrawable)this.boxBackground).hasCutout()) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public void dispatchProvideAutofillStructure(ViewStructure paramViewStructure, int paramInt) {
    EditText editText = this.editText;
    if (editText == null) {
      super.dispatchProvideAutofillStructure(paramViewStructure, paramInt);
      return;
    } 
    CharSequence charSequence = this.originalHint;
    byte b = 0;
    if (charSequence != null) {
      boolean bool = this.isProvidingHint;
      this.isProvidingHint = false;
      charSequence = editText.getHint();
      this.editText.setHint(this.originalHint);
      try {
        super.dispatchProvideAutofillStructure(paramViewStructure, paramInt);
      } finally {
        this.editText.setHint(charSequence);
        this.isProvidingHint = bool;
      } 
    } else {
      paramViewStructure.setAutofillId(getAutofillId());
      onProvideAutofillStructure(paramViewStructure, paramInt);
      onProvideAutofillVirtualStructure(paramViewStructure, paramInt);
      paramViewStructure.setChildCount(this.inputFrame.getChildCount());
      while (b < this.inputFrame.getChildCount()) {
        View view = this.inputFrame.getChildAt(b);
        ViewStructure viewStructure = paramViewStructure.newChild(b);
        view.dispatchProvideAutofillStructure(viewStructure, paramInt);
        if (view == this.editText)
          viewStructure.setHint(getHint()); 
        b++;
      } 
    } 
  }
  
  protected void dispatchRestoreInstanceState(SparseArray<Parcelable> paramSparseArray) {
    this.restoringSavedState = true;
    super.dispatchRestoreInstanceState(paramSparseArray);
    this.restoringSavedState = false;
  }
  
  public void draw(Canvas paramCanvas) {
    super.draw(paramCanvas);
    drawHint(paramCanvas);
    drawBoxUnderline(paramCanvas);
  }
  
  protected void drawableStateChanged() {
    boolean bool1;
    if (this.inDrawableStateChanged)
      return; 
    boolean bool2 = true;
    this.inDrawableStateChanged = true;
    super.drawableStateChanged();
    int[] arrayOfInt = getDrawableState();
    CollapsingTextHelper collapsingTextHelper = this.collapsingTextHelper;
    if (collapsingTextHelper != null) {
      bool1 = collapsingTextHelper.setState(arrayOfInt) | false;
    } else {
      bool1 = false;
    } 
    if (this.editText != null) {
      if (!ViewCompat.isLaidOut((View)this) || !isEnabled())
        bool2 = false; 
      updateLabelState(bool2);
    } 
    updateEditTextBackground();
    updateTextInputBoxState();
    if (bool1)
      invalidate(); 
    this.inDrawableStateChanged = false;
  }
  
  public int getBaseline() {
    EditText editText = this.editText;
    return (editText != null) ? (editText.getBaseline() + getPaddingTop() + calculateLabelMarginTop()) : super.getBaseline();
  }
  
  MaterialShapeDrawable getBoxBackground() {
    int i = this.boxBackgroundMode;
    if (i == 1 || i == 2)
      return this.boxBackground; 
    throw new IllegalStateException();
  }
  
  public int getBoxBackgroundColor() {
    return this.boxBackgroundColor;
  }
  
  public int getBoxBackgroundMode() {
    return this.boxBackgroundMode;
  }
  
  public float getBoxCornerRadiusBottomEnd() {
    return this.boxBackground.getBottomLeftCornerResolvedSize();
  }
  
  public float getBoxCornerRadiusBottomStart() {
    return this.boxBackground.getBottomRightCornerResolvedSize();
  }
  
  public float getBoxCornerRadiusTopEnd() {
    return this.boxBackground.getTopRightCornerResolvedSize();
  }
  
  public float getBoxCornerRadiusTopStart() {
    return this.boxBackground.getTopLeftCornerResolvedSize();
  }
  
  public int getBoxStrokeColor() {
    return this.focusedStrokeColor;
  }
  
  public ColorStateList getBoxStrokeErrorColor() {
    return this.strokeErrorColor;
  }
  
  public int getBoxStrokeWidth() {
    return this.boxStrokeWidthDefaultPx;
  }
  
  public int getBoxStrokeWidthFocused() {
    return this.boxStrokeWidthFocusedPx;
  }
  
  public int getCounterMaxLength() {
    return this.counterMaxLength;
  }
  
  CharSequence getCounterOverflowDescription() {
    if (this.counterEnabled && this.counterOverflowed) {
      TextView textView = this.counterView;
      if (textView != null)
        return textView.getContentDescription(); 
    } 
    return null;
  }
  
  public ColorStateList getCounterOverflowTextColor() {
    return this.counterTextColor;
  }
  
  public ColorStateList getCounterTextColor() {
    return this.counterTextColor;
  }
  
  public ColorStateList getDefaultHintTextColor() {
    return this.defaultHintTextColor;
  }
  
  public EditText getEditText() {
    return this.editText;
  }
  
  public CharSequence getEndIconContentDescription() {
    return this.endIconView.getContentDescription();
  }
  
  public Drawable getEndIconDrawable() {
    return this.endIconView.getDrawable();
  }
  
  public int getEndIconMode() {
    return this.endIconMode;
  }
  
  CheckableImageButton getEndIconView() {
    return this.endIconView;
  }
  
  public CharSequence getError() {
    CharSequence charSequence;
    if (this.indicatorViewController.isErrorEnabled()) {
      charSequence = this.indicatorViewController.getErrorText();
    } else {
      charSequence = null;
    } 
    return charSequence;
  }
  
  public CharSequence getErrorContentDescription() {
    return this.indicatorViewController.getErrorContentDescription();
  }
  
  public int getErrorCurrentTextColors() {
    return this.indicatorViewController.getErrorViewCurrentTextColor();
  }
  
  public Drawable getErrorIconDrawable() {
    return this.errorIconView.getDrawable();
  }
  
  final int getErrorTextCurrentColor() {
    return this.indicatorViewController.getErrorViewCurrentTextColor();
  }
  
  public CharSequence getHelperText() {
    CharSequence charSequence;
    if (this.indicatorViewController.isHelperTextEnabled()) {
      charSequence = this.indicatorViewController.getHelperText();
    } else {
      charSequence = null;
    } 
    return charSequence;
  }
  
  public int getHelperTextCurrentTextColor() {
    return this.indicatorViewController.getHelperTextViewCurrentTextColor();
  }
  
  public CharSequence getHint() {
    CharSequence charSequence;
    if (this.hintEnabled) {
      charSequence = this.hint;
    } else {
      charSequence = null;
    } 
    return charSequence;
  }
  
  final float getHintCollapsedTextHeight() {
    return this.collapsingTextHelper.getCollapsedTextHeight();
  }
  
  final int getHintCurrentCollapsedTextColor() {
    return this.collapsingTextHelper.getCurrentCollapsedTextColor();
  }
  
  public ColorStateList getHintTextColor() {
    return this.focusedTextColor;
  }
  
  @Deprecated
  public CharSequence getPasswordVisibilityToggleContentDescription() {
    return this.endIconView.getContentDescription();
  }
  
  @Deprecated
  public Drawable getPasswordVisibilityToggleDrawable() {
    return this.endIconView.getDrawable();
  }
  
  public CharSequence getPlaceholderText() {
    CharSequence charSequence;
    if (this.placeholderEnabled) {
      charSequence = this.placeholderText;
    } else {
      charSequence = null;
    } 
    return charSequence;
  }
  
  public int getPlaceholderTextAppearance() {
    return this.placeholderTextAppearance;
  }
  
  public ColorStateList getPlaceholderTextColor() {
    return this.placeholderTextColor;
  }
  
  public CharSequence getPrefixText() {
    return this.prefixText;
  }
  
  public ColorStateList getPrefixTextColor() {
    return this.prefixTextView.getTextColors();
  }
  
  public TextView getPrefixTextView() {
    return this.prefixTextView;
  }
  
  public CharSequence getStartIconContentDescription() {
    return this.startIconView.getContentDescription();
  }
  
  public Drawable getStartIconDrawable() {
    return this.startIconView.getDrawable();
  }
  
  public CharSequence getSuffixText() {
    return this.suffixText;
  }
  
  public ColorStateList getSuffixTextColor() {
    return this.suffixTextView.getTextColors();
  }
  
  public TextView getSuffixTextView() {
    return this.suffixTextView;
  }
  
  public Typeface getTypeface() {
    return this.typeface;
  }
  
  public boolean isCounterEnabled() {
    return this.counterEnabled;
  }
  
  public boolean isEndIconCheckable() {
    return this.endIconView.isCheckable();
  }
  
  public boolean isEndIconVisible() {
    boolean bool;
    if (this.endIconFrame.getVisibility() == 0 && this.endIconView.getVisibility() == 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public boolean isErrorEnabled() {
    return this.indicatorViewController.isErrorEnabled();
  }
  
  public boolean isExpandedHintEnabled() {
    return this.expandedHintEnabled;
  }
  
  final boolean isHelperTextDisplayed() {
    return this.indicatorViewController.helperTextIsDisplayed();
  }
  
  public boolean isHelperTextEnabled() {
    return this.indicatorViewController.isHelperTextEnabled();
  }
  
  public boolean isHintAnimationEnabled() {
    return this.hintAnimationEnabled;
  }
  
  public boolean isHintEnabled() {
    return this.hintEnabled;
  }
  
  final boolean isHintExpanded() {
    return this.hintExpanded;
  }
  
  @Deprecated
  public boolean isPasswordVisibilityToggleEnabled() {
    int i = this.endIconMode;
    boolean bool = true;
    if (i != 1)
      bool = false; 
    return bool;
  }
  
  public boolean isProvidingHint() {
    return this.isProvidingHint;
  }
  
  public boolean isStartIconCheckable() {
    return this.startIconView.isCheckable();
  }
  
  public boolean isStartIconVisible() {
    boolean bool;
    if (this.startIconView.getVisibility() == 0) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  protected void onLayout(boolean paramBoolean, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    super.onLayout(paramBoolean, paramInt1, paramInt2, paramInt3, paramInt4);
    EditText editText = this.editText;
    if (editText != null) {
      Rect rect = this.tmpRect;
      DescendantOffsetUtils.getDescendantRect((ViewGroup)this, (View)editText, rect);
      updateBoxUnderlineBounds(rect);
      if (this.hintEnabled) {
        this.collapsingTextHelper.setExpandedTextSize(this.editText.getTextSize());
        paramInt1 = this.editText.getGravity();
        this.collapsingTextHelper.setCollapsedTextGravity(paramInt1 & 0xFFFFFF8F | 0x30);
        this.collapsingTextHelper.setExpandedTextGravity(paramInt1);
        this.collapsingTextHelper.setCollapsedBounds(calculateCollapsedTextBounds(rect));
        this.collapsingTextHelper.setExpandedBounds(calculateExpandedTextBounds(rect));
        this.collapsingTextHelper.recalculate();
        if (cutoutEnabled() && !this.hintExpanded)
          openCutout(); 
      } 
    } 
  }
  
  protected void onMeasure(int paramInt1, int paramInt2) {
    super.onMeasure(paramInt1, paramInt2);
    boolean bool1 = updateEditTextHeightBasedOnIcon();
    boolean bool2 = updateDummyDrawables();
    if (bool1 || bool2)
      this.editText.post(new Runnable() {
            final TextInputLayout this$0;
            
            public void run() {
              TextInputLayout.this.editText.requestLayout();
            }
          }); 
    updatePlaceholderMeasurementsBasedOnEditText();
    updatePrefixTextViewPadding();
    updateSuffixTextViewPadding();
  }
  
  protected void onRestoreInstanceState(Parcelable paramParcelable) {
    if (!(paramParcelable instanceof SavedState)) {
      super.onRestoreInstanceState(paramParcelable);
      return;
    } 
    SavedState savedState = (SavedState)paramParcelable;
    super.onRestoreInstanceState(savedState.getSuperState());
    setError(savedState.error);
    if (savedState.isEndIconChecked)
      this.endIconView.post(new Runnable() {
            final TextInputLayout this$0;
            
            public void run() {
              TextInputLayout.this.endIconView.performClick();
              TextInputLayout.this.endIconView.jumpDrawablesToCurrentState();
            }
          }); 
    setHint(savedState.hintText);
    setHelperText(savedState.helperText);
    setPlaceholderText(savedState.placeholderText);
    requestLayout();
  }
  
  public Parcelable onSaveInstanceState() {
    boolean bool;
    SavedState savedState = new SavedState(super.onSaveInstanceState());
    if (this.indicatorViewController.errorShouldBeShown())
      savedState.error = getError(); 
    if (hasEndIcon() && this.endIconView.isChecked()) {
      bool = true;
    } else {
      bool = false;
    } 
    savedState.isEndIconChecked = bool;
    savedState.hintText = getHint();
    savedState.helperText = getHelperText();
    savedState.placeholderText = getPlaceholderText();
    return (Parcelable)savedState;
  }
  
  @Deprecated
  public void passwordVisibilityToggleRequested(boolean paramBoolean) {
    if (this.endIconMode == 1) {
      this.endIconView.performClick();
      if (paramBoolean)
        this.endIconView.jumpDrawablesToCurrentState(); 
    } 
  }
  
  public void refreshEndIconDrawableState() {
    refreshIconDrawableState(this.endIconView, this.endIconTintList);
  }
  
  public void refreshErrorIconDrawableState() {
    refreshIconDrawableState(this.errorIconView, this.errorIconTintList);
  }
  
  public void refreshStartIconDrawableState() {
    refreshIconDrawableState(this.startIconView, this.startIconTintList);
  }
  
  public void removeOnEditTextAttachedListener(OnEditTextAttachedListener paramOnEditTextAttachedListener) {
    this.editTextAttachedListeners.remove(paramOnEditTextAttachedListener);
  }
  
  public void removeOnEndIconChangedListener(OnEndIconChangedListener paramOnEndIconChangedListener) {
    this.endIconChangedListeners.remove(paramOnEndIconChangedListener);
  }
  
  public void setBoxBackgroundColor(int paramInt) {
    if (this.boxBackgroundColor != paramInt) {
      this.boxBackgroundColor = paramInt;
      this.defaultFilledBackgroundColor = paramInt;
      this.focusedFilledBackgroundColor = paramInt;
      this.hoveredFilledBackgroundColor = paramInt;
      applyBoxAttributes();
    } 
  }
  
  public void setBoxBackgroundColorResource(int paramInt) {
    setBoxBackgroundColor(ContextCompat.getColor(getContext(), paramInt));
  }
  
  public void setBoxBackgroundColorStateList(ColorStateList paramColorStateList) {
    int i = paramColorStateList.getDefaultColor();
    this.defaultFilledBackgroundColor = i;
    this.boxBackgroundColor = i;
    this.disabledFilledBackgroundColor = paramColorStateList.getColorForState(new int[] { -16842910 }, -1);
    this.focusedFilledBackgroundColor = paramColorStateList.getColorForState(new int[] { 16842908, 16842910 }, -1);
    this.hoveredFilledBackgroundColor = paramColorStateList.getColorForState(new int[] { 16843623, 16842910 }, -1);
    applyBoxAttributes();
  }
  
  public void setBoxBackgroundMode(int paramInt) {
    if (paramInt == this.boxBackgroundMode)
      return; 
    this.boxBackgroundMode = paramInt;
    if (this.editText != null)
      onApplyBoxBackgroundMode(); 
  }
  
  public void setBoxCornerRadii(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4) {
    MaterialShapeDrawable materialShapeDrawable = this.boxBackground;
    if (materialShapeDrawable == null || materialShapeDrawable.getTopLeftCornerResolvedSize() != paramFloat1 || this.boxBackground.getTopRightCornerResolvedSize() != paramFloat2 || this.boxBackground.getBottomRightCornerResolvedSize() != paramFloat4 || this.boxBackground.getBottomLeftCornerResolvedSize() != paramFloat3) {
      this.shapeAppearanceModel = this.shapeAppearanceModel.toBuilder().setTopLeftCornerSize(paramFloat1).setTopRightCornerSize(paramFloat2).setBottomRightCornerSize(paramFloat4).setBottomLeftCornerSize(paramFloat3).build();
      applyBoxAttributes();
    } 
  }
  
  public void setBoxCornerRadiiResources(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    setBoxCornerRadii(getContext().getResources().getDimension(paramInt1), getContext().getResources().getDimension(paramInt2), getContext().getResources().getDimension(paramInt4), getContext().getResources().getDimension(paramInt3));
  }
  
  public void setBoxStrokeColor(int paramInt) {
    if (this.focusedStrokeColor != paramInt) {
      this.focusedStrokeColor = paramInt;
      updateTextInputBoxState();
    } 
  }
  
  public void setBoxStrokeColorStateList(ColorStateList paramColorStateList) {
    if (paramColorStateList.isStateful()) {
      this.defaultStrokeColor = paramColorStateList.getDefaultColor();
      this.disabledColor = paramColorStateList.getColorForState(new int[] { -16842910 }, -1);
      this.hoveredStrokeColor = paramColorStateList.getColorForState(new int[] { 16843623, 16842910 }, -1);
      this.focusedStrokeColor = paramColorStateList.getColorForState(new int[] { 16842908, 16842910 }, -1);
    } else if (this.focusedStrokeColor != paramColorStateList.getDefaultColor()) {
      this.focusedStrokeColor = paramColorStateList.getDefaultColor();
    } 
    updateTextInputBoxState();
  }
  
  public void setBoxStrokeErrorColor(ColorStateList paramColorStateList) {
    if (this.strokeErrorColor != paramColorStateList) {
      this.strokeErrorColor = paramColorStateList;
      updateTextInputBoxState();
    } 
  }
  
  public void setBoxStrokeWidth(int paramInt) {
    this.boxStrokeWidthDefaultPx = paramInt;
    updateTextInputBoxState();
  }
  
  public void setBoxStrokeWidthFocused(int paramInt) {
    this.boxStrokeWidthFocusedPx = paramInt;
    updateTextInputBoxState();
  }
  
  public void setBoxStrokeWidthFocusedResource(int paramInt) {
    setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(paramInt));
  }
  
  public void setBoxStrokeWidthResource(int paramInt) {
    setBoxStrokeWidth(getResources().getDimensionPixelSize(paramInt));
  }
  
  public void setCounterEnabled(boolean paramBoolean) {
    if (this.counterEnabled != paramBoolean) {
      if (paramBoolean) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.counterView = (TextView)appCompatTextView;
        appCompatTextView.setId(R.id.textinput_counter);
        Typeface typeface = this.typeface;
        if (typeface != null)
          this.counterView.setTypeface(typeface); 
        this.counterView.setMaxLines(1);
        this.indicatorViewController.addIndicator(this.counterView, 2);
        MarginLayoutParamsCompat.setMarginStart((ViewGroup.MarginLayoutParams)this.counterView.getLayoutParams(), getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
        updateCounterTextAppearanceAndColor();
        updateCounter();
      } else {
        this.indicatorViewController.removeIndicator(this.counterView, 2);
        this.counterView = null;
      } 
      this.counterEnabled = paramBoolean;
    } 
  }
  
  public void setCounterMaxLength(int paramInt) {
    if (this.counterMaxLength != paramInt) {
      if (paramInt > 0) {
        this.counterMaxLength = paramInt;
      } else {
        this.counterMaxLength = -1;
      } 
      if (this.counterEnabled)
        updateCounter(); 
    } 
  }
  
  public void setCounterOverflowTextAppearance(int paramInt) {
    if (this.counterOverflowTextAppearance != paramInt) {
      this.counterOverflowTextAppearance = paramInt;
      updateCounterTextAppearanceAndColor();
    } 
  }
  
  public void setCounterOverflowTextColor(ColorStateList paramColorStateList) {
    if (this.counterOverflowTextColor != paramColorStateList) {
      this.counterOverflowTextColor = paramColorStateList;
      updateCounterTextAppearanceAndColor();
    } 
  }
  
  public void setCounterTextAppearance(int paramInt) {
    if (this.counterTextAppearance != paramInt) {
      this.counterTextAppearance = paramInt;
      updateCounterTextAppearanceAndColor();
    } 
  }
  
  public void setCounterTextColor(ColorStateList paramColorStateList) {
    if (this.counterTextColor != paramColorStateList) {
      this.counterTextColor = paramColorStateList;
      updateCounterTextAppearanceAndColor();
    } 
  }
  
  public void setDefaultHintTextColor(ColorStateList paramColorStateList) {
    this.defaultHintTextColor = paramColorStateList;
    this.focusedTextColor = paramColorStateList;
    if (this.editText != null)
      updateLabelState(false); 
  }
  
  public void setEnabled(boolean paramBoolean) {
    recursiveSetEnabled((ViewGroup)this, paramBoolean);
    super.setEnabled(paramBoolean);
  }
  
  public void setEndIconActivated(boolean paramBoolean) {
    this.endIconView.setActivated(paramBoolean);
  }
  
  public void setEndIconCheckable(boolean paramBoolean) {
    this.endIconView.setCheckable(paramBoolean);
  }
  
  public void setEndIconContentDescription(int paramInt) {
    CharSequence charSequence;
    if (paramInt != 0) {
      charSequence = getResources().getText(paramInt);
    } else {
      charSequence = null;
    } 
    setEndIconContentDescription(charSequence);
  }
  
  public void setEndIconContentDescription(CharSequence paramCharSequence) {
    if (getEndIconContentDescription() != paramCharSequence)
      this.endIconView.setContentDescription(paramCharSequence); 
  }
  
  public void setEndIconDrawable(int paramInt) {
    Drawable drawable;
    if (paramInt != 0) {
      drawable = AppCompatResources.getDrawable(getContext(), paramInt);
    } else {
      drawable = null;
    } 
    setEndIconDrawable(drawable);
  }
  
  public void setEndIconDrawable(Drawable paramDrawable) {
    this.endIconView.setImageDrawable(paramDrawable);
    refreshEndIconDrawableState();
  }
  
  public void setEndIconMode(int paramInt) {
    boolean bool;
    int i = this.endIconMode;
    this.endIconMode = paramInt;
    dispatchOnEndIconChanged(i);
    if (paramInt != 0) {
      bool = true;
    } else {
      bool = false;
    } 
    setEndIconVisible(bool);
    if (getEndIconDelegate().isBoxBackgroundModeSupported(this.boxBackgroundMode)) {
      getEndIconDelegate().initialize();
      applyEndIconTint();
      return;
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("The current box background mode ");
    stringBuilder.append(this.boxBackgroundMode);
    stringBuilder.append(" is not supported by the end icon mode ");
    stringBuilder.append(paramInt);
    throw new IllegalStateException(stringBuilder.toString());
  }
  
  public void setEndIconOnClickListener(View.OnClickListener paramOnClickListener) {
    setIconOnClickListener(this.endIconView, paramOnClickListener, this.endIconOnLongClickListener);
  }
  
  public void setEndIconOnLongClickListener(View.OnLongClickListener paramOnLongClickListener) {
    this.endIconOnLongClickListener = paramOnLongClickListener;
    setIconOnLongClickListener(this.endIconView, paramOnLongClickListener);
  }
  
  public void setEndIconTintList(ColorStateList paramColorStateList) {
    if (this.endIconTintList != paramColorStateList) {
      this.endIconTintList = paramColorStateList;
      this.hasEndIconTintList = true;
      applyEndIconTint();
    } 
  }
  
  public void setEndIconTintMode(PorterDuff.Mode paramMode) {
    if (this.endIconTintMode != paramMode) {
      this.endIconTintMode = paramMode;
      this.hasEndIconTintMode = true;
      applyEndIconTint();
    } 
  }
  
  public void setEndIconVisible(boolean paramBoolean) {
    if (isEndIconVisible() != paramBoolean) {
      byte b;
      CheckableImageButton checkableImageButton = this.endIconView;
      if (paramBoolean) {
        b = 0;
      } else {
        b = 8;
      } 
      checkableImageButton.setVisibility(b);
      updateSuffixTextViewPadding();
      updateDummyDrawables();
    } 
  }
  
  public void setError(CharSequence paramCharSequence) {
    if (!this.indicatorViewController.isErrorEnabled()) {
      if (TextUtils.isEmpty(paramCharSequence))
        return; 
      setErrorEnabled(true);
    } 
    if (!TextUtils.isEmpty(paramCharSequence)) {
      this.indicatorViewController.showError(paramCharSequence);
    } else {
      this.indicatorViewController.hideError();
    } 
  }
  
  public void setErrorContentDescription(CharSequence paramCharSequence) {
    this.indicatorViewController.setErrorContentDescription(paramCharSequence);
  }
  
  public void setErrorEnabled(boolean paramBoolean) {
    this.indicatorViewController.setErrorEnabled(paramBoolean);
  }
  
  public void setErrorIconDrawable(int paramInt) {
    Drawable drawable;
    if (paramInt != 0) {
      drawable = AppCompatResources.getDrawable(getContext(), paramInt);
    } else {
      drawable = null;
    } 
    setErrorIconDrawable(drawable);
    refreshErrorIconDrawableState();
  }
  
  public void setErrorIconDrawable(Drawable paramDrawable) {
    boolean bool;
    this.errorIconView.setImageDrawable(paramDrawable);
    if (paramDrawable != null && this.indicatorViewController.isErrorEnabled()) {
      bool = true;
    } else {
      bool = false;
    } 
    setErrorIconVisible(bool);
  }
  
  public void setErrorIconOnClickListener(View.OnClickListener paramOnClickListener) {
    setIconOnClickListener(this.errorIconView, paramOnClickListener, this.errorIconOnLongClickListener);
  }
  
  public void setErrorIconOnLongClickListener(View.OnLongClickListener paramOnLongClickListener) {
    this.errorIconOnLongClickListener = paramOnLongClickListener;
    setIconOnLongClickListener(this.errorIconView, paramOnLongClickListener);
  }
  
  public void setErrorIconTintList(ColorStateList paramColorStateList) {
    this.errorIconTintList = paramColorStateList;
    Drawable drawable2 = this.errorIconView.getDrawable();
    Drawable drawable1 = drawable2;
    if (drawable2 != null) {
      drawable1 = DrawableCompat.wrap(drawable2).mutate();
      DrawableCompat.setTintList(drawable1, paramColorStateList);
    } 
    if (this.errorIconView.getDrawable() != drawable1)
      this.errorIconView.setImageDrawable(drawable1); 
  }
  
  public void setErrorIconTintMode(PorterDuff.Mode paramMode) {
    Drawable drawable2 = this.errorIconView.getDrawable();
    Drawable drawable1 = drawable2;
    if (drawable2 != null) {
      drawable1 = DrawableCompat.wrap(drawable2).mutate();
      DrawableCompat.setTintMode(drawable1, paramMode);
    } 
    if (this.errorIconView.getDrawable() != drawable1)
      this.errorIconView.setImageDrawable(drawable1); 
  }
  
  public void setErrorTextAppearance(int paramInt) {
    this.indicatorViewController.setErrorTextAppearance(paramInt);
  }
  
  public void setErrorTextColor(ColorStateList paramColorStateList) {
    this.indicatorViewController.setErrorViewTextColor(paramColorStateList);
  }
  
  public void setExpandedHintEnabled(boolean paramBoolean) {
    if (this.expandedHintEnabled != paramBoolean) {
      this.expandedHintEnabled = paramBoolean;
      updateLabelState(false);
    } 
  }
  
  public void setHelperText(CharSequence paramCharSequence) {
    if (TextUtils.isEmpty(paramCharSequence)) {
      if (isHelperTextEnabled())
        setHelperTextEnabled(false); 
    } else {
      if (!isHelperTextEnabled())
        setHelperTextEnabled(true); 
      this.indicatorViewController.showHelper(paramCharSequence);
    } 
  }
  
  public void setHelperTextColor(ColorStateList paramColorStateList) {
    this.indicatorViewController.setHelperTextViewTextColor(paramColorStateList);
  }
  
  public void setHelperTextEnabled(boolean paramBoolean) {
    this.indicatorViewController.setHelperTextEnabled(paramBoolean);
  }
  
  public void setHelperTextTextAppearance(int paramInt) {
    this.indicatorViewController.setHelperTextAppearance(paramInt);
  }
  
  public void setHint(int paramInt) {
    CharSequence charSequence;
    if (paramInt != 0) {
      charSequence = getResources().getText(paramInt);
    } else {
      charSequence = null;
    } 
    setHint(charSequence);
  }
  
  public void setHint(CharSequence paramCharSequence) {
    if (this.hintEnabled) {
      setHintInternal(paramCharSequence);
      sendAccessibilityEvent(2048);
    } 
  }
  
  public void setHintAnimationEnabled(boolean paramBoolean) {
    this.hintAnimationEnabled = paramBoolean;
  }
  
  public void setHintEnabled(boolean paramBoolean) {
    if (paramBoolean != this.hintEnabled) {
      this.hintEnabled = paramBoolean;
      if (!paramBoolean) {
        this.isProvidingHint = false;
        if (!TextUtils.isEmpty(this.hint) && TextUtils.isEmpty(this.editText.getHint()))
          this.editText.setHint(this.hint); 
        setHintInternal((CharSequence)null);
      } else {
        CharSequence charSequence = this.editText.getHint();
        if (!TextUtils.isEmpty(charSequence)) {
          if (TextUtils.isEmpty(this.hint))
            setHint(charSequence); 
          this.editText.setHint(null);
        } 
        this.isProvidingHint = true;
      } 
      if (this.editText != null)
        updateInputLayoutMargins(); 
    } 
  }
  
  public void setHintTextAppearance(int paramInt) {
    this.collapsingTextHelper.setCollapsedTextAppearance(paramInt);
    this.focusedTextColor = this.collapsingTextHelper.getCollapsedTextColor();
    if (this.editText != null) {
      updateLabelState(false);
      updateInputLayoutMargins();
    } 
  }
  
  public void setHintTextColor(ColorStateList paramColorStateList) {
    if (this.focusedTextColor != paramColorStateList) {
      if (this.defaultHintTextColor == null)
        this.collapsingTextHelper.setCollapsedTextColor(paramColorStateList); 
      this.focusedTextColor = paramColorStateList;
      if (this.editText != null)
        updateLabelState(false); 
    } 
  }
  
  @Deprecated
  public void setPasswordVisibilityToggleContentDescription(int paramInt) {
    CharSequence charSequence;
    if (paramInt != 0) {
      charSequence = getResources().getText(paramInt);
    } else {
      charSequence = null;
    } 
    setPasswordVisibilityToggleContentDescription(charSequence);
  }
  
  @Deprecated
  public void setPasswordVisibilityToggleContentDescription(CharSequence paramCharSequence) {
    this.endIconView.setContentDescription(paramCharSequence);
  }
  
  @Deprecated
  public void setPasswordVisibilityToggleDrawable(int paramInt) {
    Drawable drawable;
    if (paramInt != 0) {
      drawable = AppCompatResources.getDrawable(getContext(), paramInt);
    } else {
      drawable = null;
    } 
    setPasswordVisibilityToggleDrawable(drawable);
  }
  
  @Deprecated
  public void setPasswordVisibilityToggleDrawable(Drawable paramDrawable) {
    this.endIconView.setImageDrawable(paramDrawable);
  }
  
  @Deprecated
  public void setPasswordVisibilityToggleEnabled(boolean paramBoolean) {
    if (paramBoolean && this.endIconMode != 1) {
      setEndIconMode(1);
    } else if (!paramBoolean) {
      setEndIconMode(0);
    } 
  }
  
  @Deprecated
  public void setPasswordVisibilityToggleTintList(ColorStateList paramColorStateList) {
    this.endIconTintList = paramColorStateList;
    this.hasEndIconTintList = true;
    applyEndIconTint();
  }
  
  @Deprecated
  public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode paramMode) {
    this.endIconTintMode = paramMode;
    this.hasEndIconTintMode = true;
    applyEndIconTint();
  }
  
  public void setPlaceholderText(CharSequence paramCharSequence) {
    if (this.placeholderEnabled && TextUtils.isEmpty(paramCharSequence)) {
      setPlaceholderTextEnabled(false);
    } else {
      if (!this.placeholderEnabled)
        setPlaceholderTextEnabled(true); 
      this.placeholderText = paramCharSequence;
    } 
    updatePlaceholderText();
  }
  
  public void setPlaceholderTextAppearance(int paramInt) {
    this.placeholderTextAppearance = paramInt;
    TextView textView = this.placeholderTextView;
    if (textView != null)
      TextViewCompat.setTextAppearance(textView, paramInt); 
  }
  
  public void setPlaceholderTextColor(ColorStateList paramColorStateList) {
    if (this.placeholderTextColor != paramColorStateList) {
      this.placeholderTextColor = paramColorStateList;
      TextView textView = this.placeholderTextView;
      if (textView != null && paramColorStateList != null)
        textView.setTextColor(paramColorStateList); 
    } 
  }
  
  public void setPrefixText(CharSequence paramCharSequence) {
    CharSequence charSequence;
    if (TextUtils.isEmpty(paramCharSequence)) {
      charSequence = null;
    } else {
      charSequence = paramCharSequence;
    } 
    this.prefixText = charSequence;
    this.prefixTextView.setText(paramCharSequence);
    updatePrefixTextVisibility();
  }
  
  public void setPrefixTextAppearance(int paramInt) {
    TextViewCompat.setTextAppearance(this.prefixTextView, paramInt);
  }
  
  public void setPrefixTextColor(ColorStateList paramColorStateList) {
    this.prefixTextView.setTextColor(paramColorStateList);
  }
  
  public void setStartIconCheckable(boolean paramBoolean) {
    this.startIconView.setCheckable(paramBoolean);
  }
  
  public void setStartIconContentDescription(int paramInt) {
    CharSequence charSequence;
    if (paramInt != 0) {
      charSequence = getResources().getText(paramInt);
    } else {
      charSequence = null;
    } 
    setStartIconContentDescription(charSequence);
  }
  
  public void setStartIconContentDescription(CharSequence paramCharSequence) {
    if (getStartIconContentDescription() != paramCharSequence)
      this.startIconView.setContentDescription(paramCharSequence); 
  }
  
  public void setStartIconDrawable(int paramInt) {
    Drawable drawable;
    if (paramInt != 0) {
      drawable = AppCompatResources.getDrawable(getContext(), paramInt);
    } else {
      drawable = null;
    } 
    setStartIconDrawable(drawable);
  }
  
  public void setStartIconDrawable(Drawable paramDrawable) {
    this.startIconView.setImageDrawable(paramDrawable);
    if (paramDrawable != null) {
      setStartIconVisible(true);
      refreshStartIconDrawableState();
    } else {
      setStartIconVisible(false);
      setStartIconOnClickListener((View.OnClickListener)null);
      setStartIconOnLongClickListener((View.OnLongClickListener)null);
      setStartIconContentDescription((CharSequence)null);
    } 
  }
  
  public void setStartIconOnClickListener(View.OnClickListener paramOnClickListener) {
    setIconOnClickListener(this.startIconView, paramOnClickListener, this.startIconOnLongClickListener);
  }
  
  public void setStartIconOnLongClickListener(View.OnLongClickListener paramOnLongClickListener) {
    this.startIconOnLongClickListener = paramOnLongClickListener;
    setIconOnLongClickListener(this.startIconView, paramOnLongClickListener);
  }
  
  public void setStartIconTintList(ColorStateList paramColorStateList) {
    if (this.startIconTintList != paramColorStateList) {
      this.startIconTintList = paramColorStateList;
      this.hasStartIconTintList = true;
      applyStartIconTint();
    } 
  }
  
  public void setStartIconTintMode(PorterDuff.Mode paramMode) {
    if (this.startIconTintMode != paramMode) {
      this.startIconTintMode = paramMode;
      this.hasStartIconTintMode = true;
      applyStartIconTint();
    } 
  }
  
  public void setStartIconVisible(boolean paramBoolean) {
    if (isStartIconVisible() != paramBoolean) {
      byte b;
      CheckableImageButton checkableImageButton = this.startIconView;
      if (paramBoolean) {
        b = 0;
      } else {
        b = 8;
      } 
      checkableImageButton.setVisibility(b);
      updatePrefixTextViewPadding();
      updateDummyDrawables();
    } 
  }
  
  public void setSuffixText(CharSequence paramCharSequence) {
    CharSequence charSequence;
    if (TextUtils.isEmpty(paramCharSequence)) {
      charSequence = null;
    } else {
      charSequence = paramCharSequence;
    } 
    this.suffixText = charSequence;
    this.suffixTextView.setText(paramCharSequence);
    updateSuffixTextVisibility();
  }
  
  public void setSuffixTextAppearance(int paramInt) {
    TextViewCompat.setTextAppearance(this.suffixTextView, paramInt);
  }
  
  public void setSuffixTextColor(ColorStateList paramColorStateList) {
    this.suffixTextView.setTextColor(paramColorStateList);
  }
  
  void setTextAppearanceCompatWithErrorFallback(TextView paramTextView, int paramInt) {
    // Byte code:
    //   0: iconst_1
    //   1: istore_3
    //   2: aload_1
    //   3: iload_2
    //   4: invokestatic setTextAppearance : (Landroid/widget/TextView;I)V
    //   7: getstatic android/os/Build$VERSION.SDK_INT : I
    //   10: bipush #23
    //   12: if_icmplt -> 35
    //   15: aload_1
    //   16: invokevirtual getTextColors : ()Landroid/content/res/ColorStateList;
    //   19: invokevirtual getDefaultColor : ()I
    //   22: istore_2
    //   23: iload_2
    //   24: ldc_w -65281
    //   27: if_icmpne -> 35
    //   30: iload_3
    //   31: istore_2
    //   32: goto -> 37
    //   35: iconst_0
    //   36: istore_2
    //   37: iload_2
    //   38: ifeq -> 62
    //   41: aload_1
    //   42: getstatic com/google/android/material/R$style.TextAppearance_AppCompat_Caption : I
    //   45: invokestatic setTextAppearance : (Landroid/widget/TextView;I)V
    //   48: aload_1
    //   49: aload_0
    //   50: invokevirtual getContext : ()Landroid/content/Context;
    //   53: getstatic com/google/android/material/R$color.design_error : I
    //   56: invokestatic getColor : (Landroid/content/Context;I)I
    //   59: invokevirtual setTextColor : (I)V
    //   62: return
    //   63: astore #4
    //   65: iload_3
    //   66: istore_2
    //   67: goto -> 37
    // Exception table:
    //   from	to	target	type
    //   2	23	63	java/lang/Exception
  }
  
  public void setTextInputAccessibilityDelegate(AccessibilityDelegate paramAccessibilityDelegate) {
    EditText editText = this.editText;
    if (editText != null)
      ViewCompat.setAccessibilityDelegate((View)editText, paramAccessibilityDelegate); 
  }
  
  public void setTypeface(Typeface paramTypeface) {
    if (paramTypeface != this.typeface) {
      this.typeface = paramTypeface;
      this.collapsingTextHelper.setTypefaces(paramTypeface);
      this.indicatorViewController.setTypefaces(paramTypeface);
      TextView textView = this.counterView;
      if (textView != null)
        textView.setTypeface(paramTypeface); 
    } 
  }
  
  void updateCounter(int paramInt) {
    boolean bool = this.counterOverflowed;
    int i = this.counterMaxLength;
    if (i == -1) {
      this.counterView.setText(String.valueOf(paramInt));
      this.counterView.setContentDescription(null);
      this.counterOverflowed = false;
    } else {
      boolean bool1;
      if (paramInt > i) {
        bool1 = true;
      } else {
        bool1 = false;
      } 
      this.counterOverflowed = bool1;
      updateCounterContentDescription(getContext(), this.counterView, paramInt, this.counterMaxLength, this.counterOverflowed);
      if (bool != this.counterOverflowed)
        updateCounterTextAppearanceAndColor(); 
      BidiFormatter bidiFormatter = BidiFormatter.getInstance();
      this.counterView.setText(bidiFormatter.unicodeWrap(getContext().getString(R.string.character_counter_pattern, new Object[] { Integer.valueOf(paramInt), Integer.valueOf(this.counterMaxLength) })));
    } 
    if (this.editText != null && bool != this.counterOverflowed) {
      updateLabelState(false);
      updateTextInputBoxState();
      updateEditTextBackground();
    } 
  }
  
  void updateEditTextBackground() {
    EditText editText = this.editText;
    if (editText != null && this.boxBackgroundMode == 0) {
      Drawable drawable2 = editText.getBackground();
      if (drawable2 == null)
        return; 
      Drawable drawable1 = drawable2;
      if (DrawableUtils.canSafelyMutateDrawable(drawable2))
        drawable1 = drawable2.mutate(); 
      if (this.indicatorViewController.errorShouldBeShown()) {
        drawable1.setColorFilter((ColorFilter)AppCompatDrawableManager.getPorterDuffColorFilter(this.indicatorViewController.getErrorViewCurrentTextColor(), PorterDuff.Mode.SRC_IN));
      } else {
        if (this.counterOverflowed) {
          TextView textView = this.counterView;
          if (textView != null) {
            drawable1.setColorFilter((ColorFilter)AppCompatDrawableManager.getPorterDuffColorFilter(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            return;
          } 
        } 
        DrawableCompat.clearColorFilter(drawable1);
        this.editText.refreshDrawableState();
      } 
    } 
  }
  
  void updateLabelState(boolean paramBoolean) {
    updateLabelState(paramBoolean, false);
  }
  
  void updateTextInputBoxState() {
    // Byte code:
    //   0: aload_0
    //   1: getfield boxBackground : Lcom/google/android/material/shape/MaterialShapeDrawable;
    //   4: ifnull -> 414
    //   7: aload_0
    //   8: getfield boxBackgroundMode : I
    //   11: ifne -> 17
    //   14: goto -> 414
    //   17: aload_0
    //   18: invokevirtual isFocused : ()Z
    //   21: istore_1
    //   22: iconst_0
    //   23: istore #4
    //   25: iload_1
    //   26: ifne -> 56
    //   29: aload_0
    //   30: getfield editText : Landroid/widget/EditText;
    //   33: astore #5
    //   35: aload #5
    //   37: ifnull -> 51
    //   40: aload #5
    //   42: invokevirtual hasFocus : ()Z
    //   45: ifeq -> 51
    //   48: goto -> 56
    //   51: iconst_0
    //   52: istore_1
    //   53: goto -> 58
    //   56: iconst_1
    //   57: istore_1
    //   58: aload_0
    //   59: invokevirtual isHovered : ()Z
    //   62: ifne -> 92
    //   65: aload_0
    //   66: getfield editText : Landroid/widget/EditText;
    //   69: astore #5
    //   71: aload #5
    //   73: ifnull -> 87
    //   76: aload #5
    //   78: invokevirtual isHovered : ()Z
    //   81: ifeq -> 87
    //   84: goto -> 92
    //   87: iconst_0
    //   88: istore_2
    //   89: goto -> 94
    //   92: iconst_1
    //   93: istore_2
    //   94: aload_0
    //   95: invokevirtual isEnabled : ()Z
    //   98: ifne -> 112
    //   101: aload_0
    //   102: aload_0
    //   103: getfield disabledColor : I
    //   106: putfield boxStrokeColor : I
    //   109: goto -> 236
    //   112: aload_0
    //   113: getfield indicatorViewController : Lcom/google/android/material/textfield/IndicatorViewController;
    //   116: invokevirtual errorShouldBeShown : ()Z
    //   119: ifeq -> 152
    //   122: aload_0
    //   123: getfield strokeErrorColor : Landroid/content/res/ColorStateList;
    //   126: ifnull -> 138
    //   129: aload_0
    //   130: iload_1
    //   131: iload_2
    //   132: invokespecial updateStrokeErrorColor : (ZZ)V
    //   135: goto -> 236
    //   138: aload_0
    //   139: aload_0
    //   140: getfield indicatorViewController : Lcom/google/android/material/textfield/IndicatorViewController;
    //   143: invokevirtual getErrorViewCurrentTextColor : ()I
    //   146: putfield boxStrokeColor : I
    //   149: goto -> 236
    //   152: aload_0
    //   153: getfield counterOverflowed : Z
    //   156: ifeq -> 198
    //   159: aload_0
    //   160: getfield counterView : Landroid/widget/TextView;
    //   163: astore #5
    //   165: aload #5
    //   167: ifnull -> 198
    //   170: aload_0
    //   171: getfield strokeErrorColor : Landroid/content/res/ColorStateList;
    //   174: ifnull -> 186
    //   177: aload_0
    //   178: iload_1
    //   179: iload_2
    //   180: invokespecial updateStrokeErrorColor : (ZZ)V
    //   183: goto -> 236
    //   186: aload_0
    //   187: aload #5
    //   189: invokevirtual getCurrentTextColor : ()I
    //   192: putfield boxStrokeColor : I
    //   195: goto -> 236
    //   198: iload_1
    //   199: ifeq -> 213
    //   202: aload_0
    //   203: aload_0
    //   204: getfield focusedStrokeColor : I
    //   207: putfield boxStrokeColor : I
    //   210: goto -> 236
    //   213: iload_2
    //   214: ifeq -> 228
    //   217: aload_0
    //   218: aload_0
    //   219: getfield hoveredStrokeColor : I
    //   222: putfield boxStrokeColor : I
    //   225: goto -> 236
    //   228: aload_0
    //   229: aload_0
    //   230: getfield defaultStrokeColor : I
    //   233: putfield boxStrokeColor : I
    //   236: iload #4
    //   238: istore_3
    //   239: aload_0
    //   240: invokevirtual getErrorIconDrawable : ()Landroid/graphics/drawable/Drawable;
    //   243: ifnull -> 274
    //   246: iload #4
    //   248: istore_3
    //   249: aload_0
    //   250: getfield indicatorViewController : Lcom/google/android/material/textfield/IndicatorViewController;
    //   253: invokevirtual isErrorEnabled : ()Z
    //   256: ifeq -> 274
    //   259: iload #4
    //   261: istore_3
    //   262: aload_0
    //   263: getfield indicatorViewController : Lcom/google/android/material/textfield/IndicatorViewController;
    //   266: invokevirtual errorShouldBeShown : ()Z
    //   269: ifeq -> 274
    //   272: iconst_1
    //   273: istore_3
    //   274: aload_0
    //   275: iload_3
    //   276: invokespecial setErrorIconVisible : (Z)V
    //   279: aload_0
    //   280: invokevirtual refreshErrorIconDrawableState : ()V
    //   283: aload_0
    //   284: invokevirtual refreshStartIconDrawableState : ()V
    //   287: aload_0
    //   288: invokevirtual refreshEndIconDrawableState : ()V
    //   291: aload_0
    //   292: invokespecial getEndIconDelegate : ()Lcom/google/android/material/textfield/EndIconDelegate;
    //   295: invokevirtual shouldTintIconOnError : ()Z
    //   298: ifeq -> 312
    //   301: aload_0
    //   302: aload_0
    //   303: getfield indicatorViewController : Lcom/google/android/material/textfield/IndicatorViewController;
    //   306: invokevirtual errorShouldBeShown : ()Z
    //   309: invokespecial tintEndIconOnError : (Z)V
    //   312: iload_1
    //   313: ifeq -> 334
    //   316: aload_0
    //   317: invokevirtual isEnabled : ()Z
    //   320: ifeq -> 334
    //   323: aload_0
    //   324: aload_0
    //   325: getfield boxStrokeWidthFocusedPx : I
    //   328: putfield boxStrokeWidthPx : I
    //   331: goto -> 342
    //   334: aload_0
    //   335: aload_0
    //   336: getfield boxStrokeWidthDefaultPx : I
    //   339: putfield boxStrokeWidthPx : I
    //   342: aload_0
    //   343: getfield boxBackgroundMode : I
    //   346: iconst_1
    //   347: if_icmpne -> 410
    //   350: aload_0
    //   351: invokevirtual isEnabled : ()Z
    //   354: ifne -> 368
    //   357: aload_0
    //   358: aload_0
    //   359: getfield disabledFilledBackgroundColor : I
    //   362: putfield boxBackgroundColor : I
    //   365: goto -> 410
    //   368: iload_2
    //   369: ifeq -> 387
    //   372: iload_1
    //   373: ifne -> 387
    //   376: aload_0
    //   377: aload_0
    //   378: getfield hoveredFilledBackgroundColor : I
    //   381: putfield boxBackgroundColor : I
    //   384: goto -> 410
    //   387: iload_1
    //   388: ifeq -> 402
    //   391: aload_0
    //   392: aload_0
    //   393: getfield focusedFilledBackgroundColor : I
    //   396: putfield boxBackgroundColor : I
    //   399: goto -> 410
    //   402: aload_0
    //   403: aload_0
    //   404: getfield defaultFilledBackgroundColor : I
    //   407: putfield boxBackgroundColor : I
    //   410: aload_0
    //   411: invokespecial applyBoxAttributes : ()V
    //   414: return
  }
  
  public static class AccessibilityDelegate extends AccessibilityDelegateCompat {
    private final TextInputLayout layout;
    
    public AccessibilityDelegate(TextInputLayout param1TextInputLayout) {
      this.layout = param1TextInputLayout;
    }
    
    public void onInitializeAccessibilityNodeInfo(View param1View, AccessibilityNodeInfoCompat param1AccessibilityNodeInfoCompat) {
      boolean bool;
      CharSequence charSequence2;
      super.onInitializeAccessibilityNodeInfo(param1View, param1AccessibilityNodeInfoCompat);
      EditText editText = this.layout.getEditText();
      if (editText != null) {
        charSequence2 = (CharSequence)editText.getText();
      } else {
        charSequence2 = null;
      } 
      CharSequence charSequence1 = this.layout.getHint();
      CharSequence charSequence4 = this.layout.getError();
      CharSequence charSequence3 = this.layout.getPlaceholderText();
      int i = this.layout.getCounterMaxLength();
      CharSequence charSequence5 = this.layout.getCounterOverflowDescription();
      int k = TextUtils.isEmpty(charSequence2) ^ true;
      boolean bool2 = TextUtils.isEmpty(charSequence1);
      boolean bool1 = this.layout.isHintExpanded();
      int j = TextUtils.isEmpty(charSequence4) ^ true;
      if (j != 0 || !TextUtils.isEmpty(charSequence5)) {
        bool = true;
      } else {
        bool = false;
      } 
      if ((bool2 ^ true) != 0) {
        charSequence1 = charSequence1.toString();
      } else {
        charSequence1 = "";
      } 
      if (k != 0) {
        param1AccessibilityNodeInfoCompat.setText(charSequence2);
      } else if (!TextUtils.isEmpty(charSequence1)) {
        param1AccessibilityNodeInfoCompat.setText(charSequence1);
        if ((bool1 ^ true) != 0 && charSequence3 != null) {
          StringBuilder stringBuilder = new StringBuilder();
          stringBuilder.append((String)charSequence1);
          stringBuilder.append(", ");
          stringBuilder.append(charSequence3);
          param1AccessibilityNodeInfoCompat.setText(stringBuilder.toString());
        } 
      } else if (charSequence3 != null) {
        param1AccessibilityNodeInfoCompat.setText(charSequence3);
      } 
      if (!TextUtils.isEmpty(charSequence1)) {
        if (Build.VERSION.SDK_INT >= 26) {
          param1AccessibilityNodeInfoCompat.setHintText(charSequence1);
        } else {
          charSequence3 = charSequence1;
          if (k != 0) {
            charSequence3 = new StringBuilder();
            charSequence3.append(charSequence2);
            charSequence3.append(", ");
            charSequence3.append((String)charSequence1);
            charSequence3 = charSequence3.toString();
          } 
          param1AccessibilityNodeInfoCompat.setText(charSequence3);
        } 
        param1AccessibilityNodeInfoCompat.setShowingHintText(k ^ 0x1);
      } 
      if (charSequence2 == null || charSequence2.length() != i)
        i = -1; 
      param1AccessibilityNodeInfoCompat.setMaxTextLength(i);
      if (bool) {
        if (j != 0) {
          charSequence1 = charSequence4;
        } else {
          charSequence1 = charSequence5;
        } 
        param1AccessibilityNodeInfoCompat.setError(charSequence1);
      } 
      if (Build.VERSION.SDK_INT >= 17 && editText != null)
        editText.setLabelFor(R.id.textinput_helper_text); 
    }
  }
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface BoxBackgroundMode {}
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface EndIconMode {}
  
  public static interface OnEditTextAttachedListener {
    void onEditTextAttached(TextInputLayout param1TextInputLayout);
  }
  
  public static interface OnEndIconChangedListener {
    void onEndIconChanged(TextInputLayout param1TextInputLayout, int param1Int);
  }
  
  static class SavedState extends AbsSavedState {
    public static final Parcelable.Creator<SavedState> CREATOR = (Parcelable.Creator<SavedState>)new Parcelable.ClassLoaderCreator<SavedState>() {
        public TextInputLayout.SavedState createFromParcel(Parcel param2Parcel) {
          return new TextInputLayout.SavedState(param2Parcel, null);
        }
        
        public TextInputLayout.SavedState createFromParcel(Parcel param2Parcel, ClassLoader param2ClassLoader) {
          return new TextInputLayout.SavedState(param2Parcel, param2ClassLoader);
        }
        
        public TextInputLayout.SavedState[] newArray(int param2Int) {
          return new TextInputLayout.SavedState[param2Int];
        }
      };
    
    CharSequence error;
    
    CharSequence helperText;
    
    CharSequence hintText;
    
    boolean isEndIconChecked;
    
    CharSequence placeholderText;
    
    SavedState(Parcel param1Parcel, ClassLoader param1ClassLoader) {
      super(param1Parcel, param1ClassLoader);
      this.error = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(param1Parcel);
      int i = param1Parcel.readInt();
      boolean bool = true;
      if (i != 1)
        bool = false; 
      this.isEndIconChecked = bool;
      this.hintText = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(param1Parcel);
      this.helperText = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(param1Parcel);
      this.placeholderText = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(param1Parcel);
    }
    
    SavedState(Parcelable param1Parcelable) {
      super(param1Parcelable);
    }
    
    public String toString() {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("TextInputLayout.SavedState{");
      stringBuilder.append(Integer.toHexString(System.identityHashCode(this)));
      stringBuilder.append(" error=");
      stringBuilder.append(this.error);
      stringBuilder.append(" hint=");
      stringBuilder.append(this.hintText);
      stringBuilder.append(" helperText=");
      stringBuilder.append(this.helperText);
      stringBuilder.append(" placeholderText=");
      stringBuilder.append(this.placeholderText);
      stringBuilder.append("}");
      return stringBuilder.toString();
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      super.writeToParcel(param1Parcel, param1Int);
      TextUtils.writeToParcel(this.error, param1Parcel, param1Int);
      param1Parcel.writeInt(this.isEndIconChecked);
      TextUtils.writeToParcel(this.hintText, param1Parcel, param1Int);
      TextUtils.writeToParcel(this.helperText, param1Parcel, param1Int);
      TextUtils.writeToParcel(this.placeholderText, param1Parcel, param1Int);
    }
  }
  
  static final class null implements Parcelable.ClassLoaderCreator<SavedState> {
    public TextInputLayout.SavedState createFromParcel(Parcel param1Parcel) {
      return new TextInputLayout.SavedState(param1Parcel, null);
    }
    
    public TextInputLayout.SavedState createFromParcel(Parcel param1Parcel, ClassLoader param1ClassLoader) {
      return new TextInputLayout.SavedState(param1Parcel, param1ClassLoader);
    }
    
    public TextInputLayout.SavedState[] newArray(int param1Int) {
      return new TextInputLayout.SavedState[param1Int];
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\textfield\TextInputLayout.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */