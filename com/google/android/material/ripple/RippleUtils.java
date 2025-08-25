package com.google.android.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import androidx.core.graphics.ColorUtils;

public class RippleUtils {
  private static final int[] ENABLED_PRESSED_STATE_SET;
  
  private static final int[] FOCUSED_STATE_SET;
  
  private static final int[] HOVERED_FOCUSED_STATE_SET;
  
  private static final int[] HOVERED_STATE_SET;
  
  static final String LOG_TAG;
  
  private static final int[] PRESSED_STATE_SET;
  
  private static final int[] SELECTED_FOCUSED_STATE_SET;
  
  private static final int[] SELECTED_HOVERED_FOCUSED_STATE_SET;
  
  private static final int[] SELECTED_HOVERED_STATE_SET;
  
  private static final int[] SELECTED_PRESSED_STATE_SET;
  
  private static final int[] SELECTED_STATE_SET;
  
  static final String TRANSPARENT_DEFAULT_COLOR_WARNING = "Use a non-transparent color for the default color as it will be used to finish ripple animations.";
  
  public static final boolean USE_FRAMEWORK_RIPPLE;
  
  static {
    boolean bool;
    if (Build.VERSION.SDK_INT >= 21) {
      bool = true;
    } else {
      bool = false;
    } 
    USE_FRAMEWORK_RIPPLE = bool;
    PRESSED_STATE_SET = new int[] { 16842919 };
    HOVERED_FOCUSED_STATE_SET = new int[] { 16843623, 16842908 };
    FOCUSED_STATE_SET = new int[] { 16842908 };
    HOVERED_STATE_SET = new int[] { 16843623 };
    SELECTED_PRESSED_STATE_SET = new int[] { 16842913, 16842919 };
    SELECTED_HOVERED_FOCUSED_STATE_SET = new int[] { 16842913, 16843623, 16842908 };
    SELECTED_FOCUSED_STATE_SET = new int[] { 16842913, 16842908 };
    SELECTED_HOVERED_STATE_SET = new int[] { 16842913, 16843623 };
    SELECTED_STATE_SET = new int[] { 16842913 };
    ENABLED_PRESSED_STATE_SET = new int[] { 16842910, 16842919 };
    LOG_TAG = RippleUtils.class.getSimpleName();
  }
  
  public static ColorStateList convertToRippleDrawableColor(ColorStateList paramColorStateList) {
    if (USE_FRAMEWORK_RIPPLE) {
      int[] arrayOfInt10 = SELECTED_STATE_SET;
      int i5 = getColorForState(paramColorStateList, SELECTED_PRESSED_STATE_SET);
      int[] arrayOfInt11 = StateSet.NOTHING;
      int i4 = getColorForState(paramColorStateList, PRESSED_STATE_SET);
      return new ColorStateList(new int[][] { arrayOfInt10, arrayOfInt11 }, new int[] { i5, i4 });
    } 
    int[] arrayOfInt3 = SELECTED_PRESSED_STATE_SET;
    int i = getColorForState(paramColorStateList, arrayOfInt3);
    int[] arrayOfInt9 = SELECTED_HOVERED_FOCUSED_STATE_SET;
    int i3 = getColorForState(paramColorStateList, arrayOfInt9);
    int[] arrayOfInt5 = SELECTED_FOCUSED_STATE_SET;
    int m = getColorForState(paramColorStateList, arrayOfInt5);
    int[] arrayOfInt1 = SELECTED_HOVERED_STATE_SET;
    int k = getColorForState(paramColorStateList, arrayOfInt1);
    int[] arrayOfInt4 = SELECTED_STATE_SET;
    int[] arrayOfInt7 = PRESSED_STATE_SET;
    int i1 = getColorForState(paramColorStateList, arrayOfInt7);
    int[] arrayOfInt8 = HOVERED_FOCUSED_STATE_SET;
    int j = getColorForState(paramColorStateList, arrayOfInt8);
    int[] arrayOfInt6 = FOCUSED_STATE_SET;
    int n = getColorForState(paramColorStateList, arrayOfInt6);
    int[] arrayOfInt2 = HOVERED_STATE_SET;
    int i2 = getColorForState(paramColorStateList, arrayOfInt2);
    return new ColorStateList(new int[][] { arrayOfInt3, arrayOfInt9, arrayOfInt5, arrayOfInt1, arrayOfInt4, arrayOfInt7, arrayOfInt8, arrayOfInt6, arrayOfInt2, StateSet.NOTHING }, new int[] { i, i3, m, k, 0, i1, j, n, i2, 0 });
  }
  
  private static int doubleAlpha(int paramInt) {
    return ColorUtils.setAlphaComponent(paramInt, Math.min(Color.alpha(paramInt) * 2, 255));
  }
  
  private static int getColorForState(ColorStateList paramColorStateList, int[] paramArrayOfint) {
    byte b;
    if (paramColorStateList != null) {
      b = paramColorStateList.getColorForState(paramArrayOfint, paramColorStateList.getDefaultColor());
    } else {
      b = 0;
    } 
    int i = b;
    if (USE_FRAMEWORK_RIPPLE)
      i = doubleAlpha(b); 
    return i;
  }
  
  public static ColorStateList sanitizeRippleDrawableColor(ColorStateList paramColorStateList) {
    if (paramColorStateList != null) {
      if (Build.VERSION.SDK_INT >= 22 && Build.VERSION.SDK_INT <= 27 && Color.alpha(paramColorStateList.getDefaultColor()) == 0 && Color.alpha(paramColorStateList.getColorForState(ENABLED_PRESSED_STATE_SET, 0)) != 0)
        Log.w(LOG_TAG, "Use a non-transparent color for the default color as it will be used to finish ripple animations."); 
      return paramColorStateList;
    } 
    return ColorStateList.valueOf(0);
  }
  
  public static boolean shouldDrawRippleCompat(int[] paramArrayOfint) {
    // Byte code:
    //   0: aload_0
    //   1: arraylength
    //   2: istore #5
    //   4: iconst_0
    //   5: istore #8
    //   7: iconst_0
    //   8: istore_3
    //   9: iconst_0
    //   10: istore_2
    //   11: iload_2
    //   12: istore #4
    //   14: iload_3
    //   15: iload #5
    //   17: if_icmpge -> 82
    //   20: aload_0
    //   21: iload_3
    //   22: iaload
    //   23: istore #6
    //   25: iload #6
    //   27: ldc 16842910
    //   29: if_icmpne -> 37
    //   32: iconst_1
    //   33: istore_1
    //   34: goto -> 74
    //   37: iload #6
    //   39: ldc 16842908
    //   41: if_icmpne -> 52
    //   44: iconst_1
    //   45: istore #4
    //   47: iload_2
    //   48: istore_1
    //   49: goto -> 74
    //   52: iload #6
    //   54: ldc 16842919
    //   56: if_icmpne -> 62
    //   59: goto -> 44
    //   62: iload_2
    //   63: istore_1
    //   64: iload #6
    //   66: ldc 16843623
    //   68: if_icmpne -> 74
    //   71: goto -> 44
    //   74: iinc #3, 1
    //   77: iload_1
    //   78: istore_2
    //   79: goto -> 14
    //   82: iload #8
    //   84: istore #7
    //   86: iload_2
    //   87: ifeq -> 102
    //   90: iload #8
    //   92: istore #7
    //   94: iload #4
    //   96: ifeq -> 102
    //   99: iconst_1
    //   100: istore #7
    //   102: iload #7
    //   104: ireturn
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\ripple\RippleUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */