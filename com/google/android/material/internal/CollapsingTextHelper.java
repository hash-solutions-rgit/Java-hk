package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.math.MathUtils;
import androidx.core.text.TextDirectionHeuristicCompat;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.resources.CancelableFontCallback;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.resources.TextAppearanceFontCallback;

public final class CollapsingTextHelper {
  private static final boolean DEBUG_DRAW = false;
  
  private static final Paint DEBUG_DRAW_PAINT;
  
  private static final String ELLIPSIS_NORMAL = "…";
  
  private static final String TAG = "CollapsingTextHelper";
  
  private static final boolean USE_SCALING_TEXTURE;
  
  private boolean boundsChanged;
  
  private final Rect collapsedBounds;
  
  private float collapsedDrawX;
  
  private float collapsedDrawY;
  
  private CancelableFontCallback collapsedFontCallback;
  
  private float collapsedLetterSpacing;
  
  private ColorStateList collapsedShadowColor;
  
  private float collapsedShadowDx;
  
  private float collapsedShadowDy;
  
  private float collapsedShadowRadius;
  
  private float collapsedTextBlend;
  
  private ColorStateList collapsedTextColor;
  
  private int collapsedTextGravity = 16;
  
  private float collapsedTextSize = 15.0F;
  
  private Typeface collapsedTypeface;
  
  private final RectF currentBounds;
  
  private float currentDrawX;
  
  private float currentDrawY;
  
  private float currentTextSize;
  
  private Typeface currentTypeface;
  
  private boolean drawTitle;
  
  private final Rect expandedBounds;
  
  private float expandedDrawX;
  
  private float expandedDrawY;
  
  private float expandedFirstLineDrawX;
  
  private CancelableFontCallback expandedFontCallback;
  
  private float expandedFraction;
  
  private float expandedLetterSpacing;
  
  private ColorStateList expandedShadowColor;
  
  private float expandedShadowDx;
  
  private float expandedShadowDy;
  
  private float expandedShadowRadius;
  
  private float expandedTextBlend;
  
  private ColorStateList expandedTextColor;
  
  private int expandedTextGravity = 16;
  
  private float expandedTextSize = 15.0F;
  
  private Bitmap expandedTitleTexture;
  
  private Typeface expandedTypeface;
  
  private boolean isRtl;
  
  private int maxLines = 1;
  
  private TimeInterpolator positionInterpolator;
  
  private float scale;
  
  private int[] state;
  
  private CharSequence text;
  
  private StaticLayout textLayout;
  
  private final TextPaint textPaint;
  
  private TimeInterpolator textSizeInterpolator;
  
  private CharSequence textToDraw;
  
  private CharSequence textToDrawCollapsed;
  
  private Paint texturePaint;
  
  private final TextPaint tmpPaint;
  
  private boolean useTexture;
  
  private final View view;
  
  static {
    boolean bool;
    if (Build.VERSION.SDK_INT < 18) {
      bool = true;
    } else {
      bool = false;
    } 
    USE_SCALING_TEXTURE = bool;
    DEBUG_DRAW_PAINT = null;
    if (false)
      throw new NullPointerException(); 
  }
  
  public CollapsingTextHelper(View paramView) {
    this.view = paramView;
    TextPaint textPaint = new TextPaint(129);
    this.textPaint = textPaint;
    this.tmpPaint = new TextPaint((Paint)textPaint);
    this.collapsedBounds = new Rect();
    this.expandedBounds = new Rect();
    this.currentBounds = new RectF();
  }
  
  private static int blendColors(int paramInt1, int paramInt2, float paramFloat) {
    float f2 = 1.0F - paramFloat;
    float f5 = Color.alpha(paramInt1);
    float f1 = Color.alpha(paramInt2);
    float f6 = Color.red(paramInt1);
    float f7 = Color.red(paramInt2);
    float f4 = Color.green(paramInt1);
    float f8 = Color.green(paramInt2);
    float f3 = Color.blue(paramInt1);
    float f9 = Color.blue(paramInt2);
    return Color.argb((int)(f5 * f2 + f1 * paramFloat), (int)(f6 * f2 + f7 * paramFloat), (int)(f4 * f2 + f8 * paramFloat), (int)(f3 * f2 + f9 * paramFloat));
  }
  
  private void calculateBaseOffsets() {
    float f2;
    float f5 = this.currentTextSize;
    calculateUsingTextSize(this.collapsedTextSize);
    CharSequence charSequence3 = this.textToDraw;
    if (charSequence3 != null) {
      StaticLayout staticLayout = this.textLayout;
      if (staticLayout != null)
        this.textToDrawCollapsed = TextUtils.ellipsize(charSequence3, this.textPaint, staticLayout.getWidth(), TextUtils.TruncateAt.END); 
    } 
    CharSequence charSequence2 = this.textToDrawCollapsed;
    float f4 = 0.0F;
    if (charSequence2 != null) {
      f1 = this.textPaint.measureText(charSequence2, 0, charSequence2.length());
    } else {
      f1 = 0.0F;
    } 
    int j = GravityCompat.getAbsoluteGravity(this.collapsedTextGravity, this.isRtl);
    int i = j & 0x70;
    if (i != 48) {
      if (i != 80) {
        f2 = (this.textPaint.descent() - this.textPaint.ascent()) / 2.0F;
        this.collapsedDrawY = this.collapsedBounds.centerY() - f2;
      } else {
        this.collapsedDrawY = this.collapsedBounds.bottom + this.textPaint.ascent();
      } 
    } else {
      this.collapsedDrawY = this.collapsedBounds.top;
    } 
    i = j & 0x800007;
    if (i != 1) {
      if (i != 5) {
        this.collapsedDrawX = this.collapsedBounds.left;
      } else {
        this.collapsedDrawX = this.collapsedBounds.right - f1;
      } 
    } else {
      this.collapsedDrawX = this.collapsedBounds.centerX() - f1 / 2.0F;
    } 
    calculateUsingTextSize(this.expandedTextSize);
    StaticLayout staticLayout2 = this.textLayout;
    if (staticLayout2 != null) {
      f2 = staticLayout2.getHeight();
    } else {
      f2 = 0.0F;
    } 
    CharSequence charSequence1 = this.textToDraw;
    if (charSequence1 != null) {
      f1 = this.textPaint.measureText(charSequence1, 0, charSequence1.length());
    } else {
      f1 = 0.0F;
    } 
    StaticLayout staticLayout1 = this.textLayout;
    float f3 = f1;
    if (staticLayout1 != null) {
      f3 = f1;
      if (this.maxLines > 1) {
        f3 = f1;
        if (!this.isRtl)
          f3 = staticLayout1.getWidth(); 
      } 
    } 
    staticLayout1 = this.textLayout;
    float f1 = f4;
    if (staticLayout1 != null)
      f1 = staticLayout1.getLineLeft(0); 
    this.expandedFirstLineDrawX = f1;
    i = GravityCompat.getAbsoluteGravity(this.expandedTextGravity, this.isRtl);
    j = i & 0x70;
    if (j != 48) {
      if (j != 80) {
        f1 = f2 / 2.0F;
        this.expandedDrawY = this.expandedBounds.centerY() - f1;
      } else {
        this.expandedDrawY = this.expandedBounds.bottom - f2 + this.textPaint.descent();
      } 
    } else {
      this.expandedDrawY = this.expandedBounds.top;
    } 
    i &= 0x800007;
    if (i != 1) {
      if (i != 5) {
        this.expandedDrawX = this.expandedBounds.left;
      } else {
        this.expandedDrawX = this.expandedBounds.right - f3;
      } 
    } else {
      this.expandedDrawX = this.expandedBounds.centerX() - f3 / 2.0F;
    } 
    clearTexture();
    setInterpolatedTextSize(f5);
  }
  
  private void calculateCurrentOffsets() {
    calculateOffsets(this.expandedFraction);
  }
  
  private boolean calculateIsRtl(CharSequence paramCharSequence) {
    TextDirectionHeuristicCompat textDirectionHeuristicCompat;
    if (isDefaultIsRtl()) {
      textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL;
    } else {
      textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR;
    } 
    return textDirectionHeuristicCompat.isRtl(paramCharSequence, 0, paramCharSequence.length());
  }
  
  private void calculateOffsets(float paramFloat) {
    interpolateBounds(paramFloat);
    this.currentDrawX = lerp(this.expandedDrawX, this.collapsedDrawX, paramFloat, this.positionInterpolator);
    this.currentDrawY = lerp(this.expandedDrawY, this.collapsedDrawY, paramFloat, this.positionInterpolator);
    setInterpolatedTextSize(lerp(this.expandedTextSize, this.collapsedTextSize, paramFloat, this.textSizeInterpolator));
    setCollapsedTextBlend(1.0F - lerp(0.0F, 1.0F, 1.0F - paramFloat, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
    setExpandedTextBlend(lerp(1.0F, 0.0F, paramFloat, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
    if (this.collapsedTextColor != this.expandedTextColor) {
      this.textPaint.setColor(blendColors(getCurrentExpandedTextColor(), getCurrentCollapsedTextColor(), paramFloat));
    } else {
      this.textPaint.setColor(getCurrentCollapsedTextColor());
    } 
    if (Build.VERSION.SDK_INT >= 21) {
      float f2 = this.collapsedLetterSpacing;
      float f1 = this.expandedLetterSpacing;
      if (f2 != f1) {
        this.textPaint.setLetterSpacing(lerp(f1, f2, paramFloat, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
      } else {
        this.textPaint.setLetterSpacing(f2);
      } 
    } 
    this.textPaint.setShadowLayer(lerp(this.expandedShadowRadius, this.collapsedShadowRadius, paramFloat, null), lerp(this.expandedShadowDx, this.collapsedShadowDx, paramFloat, null), lerp(this.expandedShadowDy, this.collapsedShadowDy, paramFloat, null), blendColors(getCurrentColor(this.expandedShadowColor), getCurrentColor(this.collapsedShadowColor), paramFloat));
    ViewCompat.postInvalidateOnAnimation(this.view);
  }
  
  private void calculateUsingTextSize(float paramFloat) {
    float f1;
    int i;
    if (this.text == null)
      return; 
    float f2 = this.collapsedBounds.width();
    float f3 = this.expandedBounds.width();
    boolean bool1 = isClose(paramFloat, this.collapsedTextSize);
    boolean bool = false;
    byte b = 1;
    if (bool1) {
      f1 = this.collapsedTextSize;
      this.scale = 1.0F;
      Typeface typeface2 = this.currentTypeface;
      Typeface typeface1 = this.collapsedTypeface;
      if (typeface2 != typeface1) {
        this.currentTypeface = typeface1;
        i = 1;
        paramFloat = f2;
      } else {
        i = 0;
        paramFloat = f2;
      } 
    } else {
      f1 = this.expandedTextSize;
      Typeface typeface2 = this.currentTypeface;
      Typeface typeface1 = this.expandedTypeface;
      if (typeface2 != typeface1) {
        this.currentTypeface = typeface1;
        i = 1;
      } else {
        i = 0;
      } 
      if (isClose(paramFloat, f1)) {
        this.scale = 1.0F;
      } else {
        this.scale = paramFloat / this.expandedTextSize;
      } 
      paramFloat = this.collapsedTextSize / this.expandedTextSize;
      if (f3 * paramFloat > f2) {
        paramFloat = Math.min(f2 / paramFloat, f3);
      } else {
        paramFloat = f3;
      } 
    } 
    int j = i;
    if (paramFloat > 0.0F) {
      if (this.currentTextSize != f1 || this.boundsChanged || i) {
        i = 1;
      } else {
        i = 0;
      } 
      this.currentTextSize = f1;
      this.boundsChanged = false;
      j = i;
    } 
    if (this.textToDraw == null || j) {
      this.textPaint.setTextSize(this.currentTextSize);
      this.textPaint.setTypeface(this.currentTypeface);
      TextPaint textPaint = this.textPaint;
      if (this.scale != 1.0F)
        bool = true; 
      textPaint.setLinearText(bool);
      this.isRtl = calculateIsRtl(this.text);
      i = b;
      if (shouldDrawMultiline())
        i = this.maxLines; 
      StaticLayout staticLayout = createStaticLayout(i, paramFloat, this.isRtl);
      this.textLayout = staticLayout;
      this.textToDraw = staticLayout.getText();
    } 
  }
  
  private void clearTexture() {
    Bitmap bitmap = this.expandedTitleTexture;
    if (bitmap != null) {
      bitmap.recycle();
      this.expandedTitleTexture = null;
    } 
  }
  
  private StaticLayout createStaticLayout(int paramInt, float paramFloat, boolean paramBoolean) {
    try {
      StaticLayout staticLayout = StaticLayoutBuilderCompat.obtain(this.text, this.textPaint, (int)paramFloat).setEllipsize(TextUtils.TruncateAt.END).setIsRtl(paramBoolean).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).setMaxLines(paramInt).build();
    } catch (StaticLayoutBuilderCompatException staticLayoutBuilderCompatException) {
      Log.e("CollapsingTextHelper", staticLayoutBuilderCompatException.getCause().getMessage(), staticLayoutBuilderCompatException);
      staticLayoutBuilderCompatException = null;
    } 
    return (StaticLayout)Preconditions.checkNotNull(staticLayoutBuilderCompatException);
  }
  
  private void drawMultinlineTransition(Canvas paramCanvas, float paramFloat1, float paramFloat2) {
    int i = this.textPaint.getAlpha();
    paramCanvas.translate(paramFloat1, paramFloat2);
    TextPaint textPaint = this.textPaint;
    paramFloat1 = this.expandedTextBlend;
    paramFloat2 = i;
    textPaint.setAlpha((int)(paramFloat1 * paramFloat2));
    this.textLayout.draw(paramCanvas);
    this.textPaint.setAlpha((int)(this.collapsedTextBlend * paramFloat2));
    int k = this.textLayout.getLineBaseline(0);
    CharSequence charSequence = this.textToDrawCollapsed;
    int j = charSequence.length();
    paramFloat1 = k;
    paramCanvas.drawText(charSequence, 0, j, 0.0F, paramFloat1, (Paint)this.textPaint);
    String str = this.textToDrawCollapsed.toString().trim();
    charSequence = str;
    if (str.endsWith("…"))
      charSequence = str.substring(0, str.length() - 1); 
    this.textPaint.setAlpha(i);
    paramCanvas.drawText((String)charSequence, 0, Math.min(this.textLayout.getLineEnd(0), charSequence.length()), 0.0F, paramFloat1, (Paint)this.textPaint);
  }
  
  private void ensureExpandedTexture() {
    if (this.expandedTitleTexture == null && !this.expandedBounds.isEmpty() && !TextUtils.isEmpty(this.textToDraw)) {
      calculateOffsets(0.0F);
      int i = this.textLayout.getWidth();
      int j = this.textLayout.getHeight();
      if (i > 0 && j > 0) {
        this.expandedTitleTexture = Bitmap.createBitmap(i, j, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.expandedTitleTexture);
        this.textLayout.draw(canvas);
        if (this.texturePaint == null)
          this.texturePaint = new Paint(3); 
      } 
    } 
  }
  
  private float getCollapsedTextLeftBound(int paramInt1, int paramInt2) {
    float f;
    if (paramInt2 == 17 || (paramInt2 & 0x7) == 1)
      return paramInt1 / 2.0F - calculateCollapsedTextWidth() / 2.0F; 
    if ((paramInt2 & 0x800005) == 8388613 || (paramInt2 & 0x5) == 5) {
      if (this.isRtl) {
        f = this.collapsedBounds.left;
      } else {
        f = this.collapsedBounds.right - calculateCollapsedTextWidth();
      } 
      return f;
    } 
    if (this.isRtl) {
      f = this.collapsedBounds.right - calculateCollapsedTextWidth();
    } else {
      f = this.collapsedBounds.left;
    } 
    return f;
  }
  
  private float getCollapsedTextRightBound(RectF paramRectF, int paramInt1, int paramInt2) {
    float f;
    if (paramInt2 == 17 || (paramInt2 & 0x7) == 1)
      return paramInt1 / 2.0F + calculateCollapsedTextWidth() / 2.0F; 
    if ((paramInt2 & 0x800005) == 8388613 || (paramInt2 & 0x5) == 5) {
      if (this.isRtl) {
        f = paramRectF.left + calculateCollapsedTextWidth();
      } else {
        f = this.collapsedBounds.right;
      } 
      return f;
    } 
    if (this.isRtl) {
      f = this.collapsedBounds.right;
    } else {
      f = paramRectF.left + calculateCollapsedTextWidth();
    } 
    return f;
  }
  
  private int getCurrentColor(ColorStateList paramColorStateList) {
    if (paramColorStateList == null)
      return 0; 
    int[] arrayOfInt = this.state;
    return (arrayOfInt != null) ? paramColorStateList.getColorForState(arrayOfInt, 0) : paramColorStateList.getDefaultColor();
  }
  
  private int getCurrentExpandedTextColor() {
    return getCurrentColor(this.expandedTextColor);
  }
  
  private void getTextPaintCollapsed(TextPaint paramTextPaint) {
    paramTextPaint.setTextSize(this.collapsedTextSize);
    paramTextPaint.setTypeface(this.collapsedTypeface);
    if (Build.VERSION.SDK_INT >= 21)
      paramTextPaint.setLetterSpacing(this.collapsedLetterSpacing); 
  }
  
  private void getTextPaintExpanded(TextPaint paramTextPaint) {
    paramTextPaint.setTextSize(this.expandedTextSize);
    paramTextPaint.setTypeface(this.expandedTypeface);
    if (Build.VERSION.SDK_INT >= 21)
      paramTextPaint.setLetterSpacing(this.expandedLetterSpacing); 
  }
  
  private void interpolateBounds(float paramFloat) {
    this.currentBounds.left = lerp(this.expandedBounds.left, this.collapsedBounds.left, paramFloat, this.positionInterpolator);
    this.currentBounds.top = lerp(this.expandedDrawY, this.collapsedDrawY, paramFloat, this.positionInterpolator);
    this.currentBounds.right = lerp(this.expandedBounds.right, this.collapsedBounds.right, paramFloat, this.positionInterpolator);
    this.currentBounds.bottom = lerp(this.expandedBounds.bottom, this.collapsedBounds.bottom, paramFloat, this.positionInterpolator);
  }
  
  private static boolean isClose(float paramFloat1, float paramFloat2) {
    boolean bool;
    if (Math.abs(paramFloat1 - paramFloat2) < 0.001F) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private boolean isDefaultIsRtl() {
    int i = ViewCompat.getLayoutDirection(this.view);
    boolean bool = true;
    if (i != 1)
      bool = false; 
    return bool;
  }
  
  private static float lerp(float paramFloat1, float paramFloat2, float paramFloat3, TimeInterpolator paramTimeInterpolator) {
    float f = paramFloat3;
    if (paramTimeInterpolator != null)
      f = paramTimeInterpolator.getInterpolation(paramFloat3); 
    return AnimationUtils.lerp(paramFloat1, paramFloat2, f);
  }
  
  private static boolean rectEquals(Rect paramRect, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    boolean bool;
    if (paramRect.left == paramInt1 && paramRect.top == paramInt2 && paramRect.right == paramInt3 && paramRect.bottom == paramInt4) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private void setCollapsedTextBlend(float paramFloat) {
    this.collapsedTextBlend = paramFloat;
    ViewCompat.postInvalidateOnAnimation(this.view);
  }
  
  private boolean setCollapsedTypefaceInternal(Typeface paramTypeface) {
    CancelableFontCallback cancelableFontCallback = this.collapsedFontCallback;
    if (cancelableFontCallback != null)
      cancelableFontCallback.cancel(); 
    if (this.collapsedTypeface != paramTypeface) {
      this.collapsedTypeface = paramTypeface;
      return true;
    } 
    return false;
  }
  
  private void setExpandedTextBlend(float paramFloat) {
    this.expandedTextBlend = paramFloat;
    ViewCompat.postInvalidateOnAnimation(this.view);
  }
  
  private boolean setExpandedTypefaceInternal(Typeface paramTypeface) {
    CancelableFontCallback cancelableFontCallback = this.expandedFontCallback;
    if (cancelableFontCallback != null)
      cancelableFontCallback.cancel(); 
    if (this.expandedTypeface != paramTypeface) {
      this.expandedTypeface = paramTypeface;
      return true;
    } 
    return false;
  }
  
  private void setInterpolatedTextSize(float paramFloat) {
    boolean bool;
    calculateUsingTextSize(paramFloat);
    if (USE_SCALING_TEXTURE && this.scale != 1.0F) {
      bool = true;
    } else {
      bool = false;
    } 
    this.useTexture = bool;
    if (bool)
      ensureExpandedTexture(); 
    ViewCompat.postInvalidateOnAnimation(this.view);
  }
  
  private boolean shouldDrawMultiline() {
    int i = this.maxLines;
    boolean bool = true;
    if (i <= 1 || this.isRtl || this.useTexture)
      bool = false; 
    return bool;
  }
  
  public float calculateCollapsedTextWidth() {
    if (this.text == null)
      return 0.0F; 
    getTextPaintCollapsed(this.tmpPaint);
    TextPaint textPaint = this.tmpPaint;
    CharSequence charSequence = this.text;
    return textPaint.measureText(charSequence, 0, charSequence.length());
  }
  
  public void draw(Canvas paramCanvas) {
    int i = paramCanvas.save();
    if (this.textToDraw != null && this.drawTitle) {
      float f5 = this.currentDrawX;
      StaticLayout staticLayout = this.textLayout;
      boolean bool2 = false;
      float f2 = staticLayout.getLineLeft(0);
      float f1 = this.expandedFirstLineDrawX;
      this.textPaint.setTextSize(this.currentTextSize);
      float f4 = this.currentDrawX;
      float f3 = this.currentDrawY;
      boolean bool1 = bool2;
      if (this.useTexture) {
        bool1 = bool2;
        if (this.expandedTitleTexture != null)
          bool1 = true; 
      } 
      float f6 = this.scale;
      if (f6 != 1.0F)
        paramCanvas.scale(f6, f6, f4, f3); 
      if (bool1) {
        paramCanvas.drawBitmap(this.expandedTitleTexture, f4, f3, this.texturePaint);
        paramCanvas.restoreToCount(i);
        return;
      } 
      if (shouldDrawMultiline()) {
        drawMultinlineTransition(paramCanvas, f5 + f2 - f1 * 2.0F, f3);
      } else {
        paramCanvas.translate(f4, f3);
        this.textLayout.draw(paramCanvas);
      } 
      paramCanvas.restoreToCount(i);
    } 
  }
  
  public void getCollapsedTextActualBounds(RectF paramRectF, int paramInt1, int paramInt2) {
    this.isRtl = calculateIsRtl(this.text);
    paramRectF.left = getCollapsedTextLeftBound(paramInt1, paramInt2);
    paramRectF.top = this.collapsedBounds.top;
    paramRectF.right = getCollapsedTextRightBound(paramRectF, paramInt1, paramInt2);
    paramRectF.bottom = this.collapsedBounds.top + getCollapsedTextHeight();
  }
  
  public ColorStateList getCollapsedTextColor() {
    return this.collapsedTextColor;
  }
  
  public int getCollapsedTextGravity() {
    return this.collapsedTextGravity;
  }
  
  public float getCollapsedTextHeight() {
    getTextPaintCollapsed(this.tmpPaint);
    return -this.tmpPaint.ascent();
  }
  
  public float getCollapsedTextSize() {
    return this.collapsedTextSize;
  }
  
  public Typeface getCollapsedTypeface() {
    Typeface typeface = this.collapsedTypeface;
    if (typeface == null)
      typeface = Typeface.DEFAULT; 
    return typeface;
  }
  
  public int getCurrentCollapsedTextColor() {
    return getCurrentColor(this.collapsedTextColor);
  }
  
  public ColorStateList getExpandedTextColor() {
    return this.expandedTextColor;
  }
  
  public int getExpandedTextGravity() {
    return this.expandedTextGravity;
  }
  
  public float getExpandedTextHeight() {
    getTextPaintExpanded(this.tmpPaint);
    return -this.tmpPaint.ascent();
  }
  
  public float getExpandedTextSize() {
    return this.expandedTextSize;
  }
  
  public Typeface getExpandedTypeface() {
    Typeface typeface = this.expandedTypeface;
    if (typeface == null)
      typeface = Typeface.DEFAULT; 
    return typeface;
  }
  
  public float getExpansionFraction() {
    return this.expandedFraction;
  }
  
  public int getMaxLines() {
    return this.maxLines;
  }
  
  public CharSequence getText() {
    return this.text;
  }
  
  public final boolean isStateful() {
    ColorStateList colorStateList = this.collapsedTextColor;
    if (colorStateList == null || !colorStateList.isStateful()) {
      colorStateList = this.expandedTextColor;
      return (colorStateList != null && colorStateList.isStateful());
    } 
    return true;
  }
  
  void onBoundsChanged() {
    boolean bool;
    if (this.collapsedBounds.width() > 0 && this.collapsedBounds.height() > 0 && this.expandedBounds.width() > 0 && this.expandedBounds.height() > 0) {
      bool = true;
    } else {
      bool = false;
    } 
    this.drawTitle = bool;
  }
  
  public void recalculate() {
    if (this.view.getHeight() > 0 && this.view.getWidth() > 0) {
      calculateBaseOffsets();
      calculateCurrentOffsets();
    } 
  }
  
  public void setCollapsedBounds(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    if (!rectEquals(this.collapsedBounds, paramInt1, paramInt2, paramInt3, paramInt4)) {
      this.collapsedBounds.set(paramInt1, paramInt2, paramInt3, paramInt4);
      this.boundsChanged = true;
      onBoundsChanged();
    } 
  }
  
  public void setCollapsedBounds(Rect paramRect) {
    setCollapsedBounds(paramRect.left, paramRect.top, paramRect.right, paramRect.bottom);
  }
  
  public void setCollapsedTextAppearance(int paramInt) {
    TextAppearance textAppearance = new TextAppearance(this.view.getContext(), paramInt);
    if (textAppearance.textColor != null)
      this.collapsedTextColor = textAppearance.textColor; 
    if (textAppearance.textSize != 0.0F)
      this.collapsedTextSize = textAppearance.textSize; 
    if (textAppearance.shadowColor != null)
      this.collapsedShadowColor = textAppearance.shadowColor; 
    this.collapsedShadowDx = textAppearance.shadowDx;
    this.collapsedShadowDy = textAppearance.shadowDy;
    this.collapsedShadowRadius = textAppearance.shadowRadius;
    this.collapsedLetterSpacing = textAppearance.letterSpacing;
    CancelableFontCallback cancelableFontCallback = this.collapsedFontCallback;
    if (cancelableFontCallback != null)
      cancelableFontCallback.cancel(); 
    this.collapsedFontCallback = new CancelableFontCallback(new CancelableFontCallback.ApplyFont() {
          final CollapsingTextHelper this$0;
          
          public void apply(Typeface param1Typeface) {
            CollapsingTextHelper.this.setCollapsedTypeface(param1Typeface);
          }
        },  textAppearance.getFallbackFont());
    textAppearance.getFontAsync(this.view.getContext(), (TextAppearanceFontCallback)this.collapsedFontCallback);
    recalculate();
  }
  
  public void setCollapsedTextColor(ColorStateList paramColorStateList) {
    if (this.collapsedTextColor != paramColorStateList) {
      this.collapsedTextColor = paramColorStateList;
      recalculate();
    } 
  }
  
  public void setCollapsedTextGravity(int paramInt) {
    if (this.collapsedTextGravity != paramInt) {
      this.collapsedTextGravity = paramInt;
      recalculate();
    } 
  }
  
  public void setCollapsedTextSize(float paramFloat) {
    if (this.collapsedTextSize != paramFloat) {
      this.collapsedTextSize = paramFloat;
      recalculate();
    } 
  }
  
  public void setCollapsedTypeface(Typeface paramTypeface) {
    if (setCollapsedTypefaceInternal(paramTypeface))
      recalculate(); 
  }
  
  public void setExpandedBounds(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    if (!rectEquals(this.expandedBounds, paramInt1, paramInt2, paramInt3, paramInt4)) {
      this.expandedBounds.set(paramInt1, paramInt2, paramInt3, paramInt4);
      this.boundsChanged = true;
      onBoundsChanged();
    } 
  }
  
  public void setExpandedBounds(Rect paramRect) {
    setExpandedBounds(paramRect.left, paramRect.top, paramRect.right, paramRect.bottom);
  }
  
  public void setExpandedTextAppearance(int paramInt) {
    TextAppearance textAppearance = new TextAppearance(this.view.getContext(), paramInt);
    if (textAppearance.textColor != null)
      this.expandedTextColor = textAppearance.textColor; 
    if (textAppearance.textSize != 0.0F)
      this.expandedTextSize = textAppearance.textSize; 
    if (textAppearance.shadowColor != null)
      this.expandedShadowColor = textAppearance.shadowColor; 
    this.expandedShadowDx = textAppearance.shadowDx;
    this.expandedShadowDy = textAppearance.shadowDy;
    this.expandedShadowRadius = textAppearance.shadowRadius;
    this.expandedLetterSpacing = textAppearance.letterSpacing;
    CancelableFontCallback cancelableFontCallback = this.expandedFontCallback;
    if (cancelableFontCallback != null)
      cancelableFontCallback.cancel(); 
    this.expandedFontCallback = new CancelableFontCallback(new CancelableFontCallback.ApplyFont() {
          final CollapsingTextHelper this$0;
          
          public void apply(Typeface param1Typeface) {
            CollapsingTextHelper.this.setExpandedTypeface(param1Typeface);
          }
        },  textAppearance.getFallbackFont());
    textAppearance.getFontAsync(this.view.getContext(), (TextAppearanceFontCallback)this.expandedFontCallback);
    recalculate();
  }
  
  public void setExpandedTextColor(ColorStateList paramColorStateList) {
    if (this.expandedTextColor != paramColorStateList) {
      this.expandedTextColor = paramColorStateList;
      recalculate();
    } 
  }
  
  public void setExpandedTextGravity(int paramInt) {
    if (this.expandedTextGravity != paramInt) {
      this.expandedTextGravity = paramInt;
      recalculate();
    } 
  }
  
  public void setExpandedTextSize(float paramFloat) {
    if (this.expandedTextSize != paramFloat) {
      this.expandedTextSize = paramFloat;
      recalculate();
    } 
  }
  
  public void setExpandedTypeface(Typeface paramTypeface) {
    if (setExpandedTypefaceInternal(paramTypeface))
      recalculate(); 
  }
  
  public void setExpansionFraction(float paramFloat) {
    paramFloat = MathUtils.clamp(paramFloat, 0.0F, 1.0F);
    if (paramFloat != this.expandedFraction) {
      this.expandedFraction = paramFloat;
      calculateCurrentOffsets();
    } 
  }
  
  public void setMaxLines(int paramInt) {
    if (paramInt != this.maxLines) {
      this.maxLines = paramInt;
      clearTexture();
      recalculate();
    } 
  }
  
  public void setPositionInterpolator(TimeInterpolator paramTimeInterpolator) {
    this.positionInterpolator = paramTimeInterpolator;
    recalculate();
  }
  
  public final boolean setState(int[] paramArrayOfint) {
    this.state = paramArrayOfint;
    if (isStateful()) {
      recalculate();
      return true;
    } 
    return false;
  }
  
  public void setText(CharSequence paramCharSequence) {
    if (paramCharSequence == null || !TextUtils.equals(this.text, paramCharSequence)) {
      this.text = paramCharSequence;
      this.textToDraw = null;
      clearTexture();
      recalculate();
    } 
  }
  
  public void setTextSizeInterpolator(TimeInterpolator paramTimeInterpolator) {
    this.textSizeInterpolator = paramTimeInterpolator;
    recalculate();
  }
  
  public void setTypefaces(Typeface paramTypeface) {
    boolean bool1 = setCollapsedTypefaceInternal(paramTypeface);
    boolean bool2 = setExpandedTypefaceInternal(paramTypeface);
    if (bool1 || bool2)
      recalculate(); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\internal\CollapsingTextHelper.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */