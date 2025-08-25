package com.google.android.material.transition.platform;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewParent;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.RelativeCornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;

class TransitionUtils {
  private static final RectF transformAlphaRectF = new RectF();
  
  static float calculateArea(RectF paramRectF) {
    return paramRectF.width() * paramRectF.height();
  }
  
  static ShapeAppearanceModel convertToRelativeCornerSizes(ShapeAppearanceModel paramShapeAppearanceModel, final RectF bounds) {
    return paramShapeAppearanceModel.withTransformedCornerSizes(new ShapeAppearanceModel.CornerSizeUnaryOperator() {
          final RectF val$bounds;
          
          public CornerSize apply(CornerSize param1CornerSize) {
            RelativeCornerSize relativeCornerSize;
            if (!(param1CornerSize instanceof RelativeCornerSize))
              relativeCornerSize = new RelativeCornerSize(param1CornerSize.getCornerSize(bounds) / bounds.height()); 
            return (CornerSize)relativeCornerSize;
          }
        });
  }
  
  static Shader createColorShader(int paramInt) {
    return (Shader)new LinearGradient(0.0F, 0.0F, 0.0F, 0.0F, paramInt, paramInt, Shader.TileMode.CLAMP);
  }
  
  static <T> T defaultIfNull(T paramT1, T paramT2) {
    if (paramT1 == null)
      paramT1 = paramT2; 
    return paramT1;
  }
  
  static View findAncestorById(View paramView, int paramInt) {
    String str = paramView.getResources().getResourceName(paramInt);
    while (paramView != null) {
      if (paramView.getId() == paramInt)
        return paramView; 
      ViewParent viewParent = paramView.getParent();
      if (viewParent instanceof View)
        View view = (View)viewParent; 
    } 
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(str);
    stringBuilder.append(" is not a valid ancestor");
    throw new IllegalArgumentException(stringBuilder.toString());
  }
  
  static View findDescendantOrAncestorById(View paramView, int paramInt) {
    View view = paramView.findViewById(paramInt);
    return (view != null) ? view : findAncestorById(paramView, paramInt);
  }
  
  static RectF getLocationOnScreen(View paramView) {
    int[] arrayOfInt = new int[2];
    paramView.getLocationOnScreen(arrayOfInt);
    int j = arrayOfInt[0];
    int i = arrayOfInt[1];
    int k = paramView.getWidth();
    int m = paramView.getHeight();
    return new RectF(j, i, (k + j), (m + i));
  }
  
  static RectF getRelativeBounds(View paramView) {
    return new RectF(paramView.getLeft(), paramView.getTop(), paramView.getRight(), paramView.getBottom());
  }
  
  static Rect getRelativeBoundsRect(View paramView) {
    return new Rect(paramView.getLeft(), paramView.getTop(), paramView.getRight(), paramView.getBottom());
  }
  
  private static boolean isShapeAppearanceSignificant(ShapeAppearanceModel paramShapeAppearanceModel, RectF paramRectF) {
    return (paramShapeAppearanceModel.getTopLeftCornerSize().getCornerSize(paramRectF) != 0.0F || paramShapeAppearanceModel.getTopRightCornerSize().getCornerSize(paramRectF) != 0.0F || paramShapeAppearanceModel.getBottomRightCornerSize().getCornerSize(paramRectF) != 0.0F || paramShapeAppearanceModel.getBottomLeftCornerSize().getCornerSize(paramRectF) != 0.0F);
  }
  
  static float lerp(float paramFloat1, float paramFloat2, float paramFloat3) {
    return paramFloat1 + paramFloat3 * (paramFloat2 - paramFloat1);
  }
  
  static float lerp(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5) {
    return lerp(paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, false);
  }
  
  static float lerp(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, boolean paramBoolean) {
    return (paramBoolean && (paramFloat5 < 0.0F || paramFloat5 > 1.0F)) ? lerp(paramFloat1, paramFloat2, paramFloat5) : ((paramFloat5 < paramFloat3) ? paramFloat1 : ((paramFloat5 > paramFloat4) ? paramFloat2 : lerp(paramFloat1, paramFloat2, (paramFloat5 - paramFloat3) / (paramFloat4 - paramFloat3))));
  }
  
  static int lerp(int paramInt1, int paramInt2, float paramFloat1, float paramFloat2, float paramFloat3) {
    return (paramFloat3 < paramFloat1) ? paramInt1 : ((paramFloat3 > paramFloat2) ? paramInt2 : (int)lerp(paramInt1, paramInt2, (paramFloat3 - paramFloat1) / (paramFloat2 - paramFloat1)));
  }
  
  static ShapeAppearanceModel lerp(ShapeAppearanceModel paramShapeAppearanceModel1, ShapeAppearanceModel paramShapeAppearanceModel2, final RectF startBounds, final RectF endBounds, final float startFraction, final float endFraction, final float fraction) {
    return (fraction < startFraction) ? paramShapeAppearanceModel1 : ((fraction > endFraction) ? paramShapeAppearanceModel2 : transformCornerSizes(paramShapeAppearanceModel1, paramShapeAppearanceModel2, startBounds, new CornerSizeBinaryOperator() {
          final RectF val$endBounds;
          
          final float val$endFraction;
          
          final float val$fraction;
          
          final RectF val$startBounds;
          
          final float val$startFraction;
          
          public CornerSize apply(CornerSize param1CornerSize1, CornerSize param1CornerSize2) {
            return (CornerSize)new AbsoluteCornerSize(TransitionUtils.lerp(param1CornerSize1.getCornerSize(startBounds), param1CornerSize2.getCornerSize(endBounds), startFraction, endFraction, fraction));
          }
        }));
  }
  
  static void maybeAddTransition(TransitionSet paramTransitionSet, Transition paramTransition) {
    if (paramTransition != null)
      paramTransitionSet.addTransition(paramTransition); 
  }
  
  static void maybeRemoveTransition(TransitionSet paramTransitionSet, Transition paramTransition) {
    if (paramTransition != null)
      paramTransitionSet.removeTransition(paramTransition); 
  }
  
  private static int saveLayerAlphaCompat(Canvas paramCanvas, Rect paramRect, int paramInt) {
    RectF rectF = transformAlphaRectF;
    rectF.set(paramRect);
    return (Build.VERSION.SDK_INT >= 21) ? paramCanvas.saveLayerAlpha(rectF, paramInt) : paramCanvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, paramInt, 31);
  }
  
  static void transform(Canvas paramCanvas, Rect paramRect, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, CanvasOperation paramCanvasOperation) {
    if (paramInt <= 0)
      return; 
    int i = paramCanvas.save();
    paramCanvas.translate(paramFloat1, paramFloat2);
    paramCanvas.scale(paramFloat3, paramFloat3);
    if (paramInt < 255)
      saveLayerAlphaCompat(paramCanvas, paramRect, paramInt); 
    paramCanvasOperation.run(paramCanvas);
    paramCanvas.restoreToCount(i);
  }
  
  static ShapeAppearanceModel transformCornerSizes(ShapeAppearanceModel paramShapeAppearanceModel1, ShapeAppearanceModel paramShapeAppearanceModel2, RectF paramRectF, CornerSizeBinaryOperator paramCornerSizeBinaryOperator) {
    ShapeAppearanceModel shapeAppearanceModel;
    if (isShapeAppearanceSignificant(paramShapeAppearanceModel1, paramRectF)) {
      shapeAppearanceModel = paramShapeAppearanceModel1;
    } else {
      shapeAppearanceModel = paramShapeAppearanceModel2;
    } 
    return shapeAppearanceModel.toBuilder().setTopLeftCornerSize(paramCornerSizeBinaryOperator.apply(paramShapeAppearanceModel1.getTopLeftCornerSize(), paramShapeAppearanceModel2.getTopLeftCornerSize())).setTopRightCornerSize(paramCornerSizeBinaryOperator.apply(paramShapeAppearanceModel1.getTopRightCornerSize(), paramShapeAppearanceModel2.getTopRightCornerSize())).setBottomLeftCornerSize(paramCornerSizeBinaryOperator.apply(paramShapeAppearanceModel1.getBottomLeftCornerSize(), paramShapeAppearanceModel2.getBottomLeftCornerSize())).setBottomRightCornerSize(paramCornerSizeBinaryOperator.apply(paramShapeAppearanceModel1.getBottomRightCornerSize(), paramShapeAppearanceModel2.getBottomRightCornerSize())).build();
  }
  
  static interface CanvasOperation {
    void run(Canvas param1Canvas);
  }
  
  static interface CornerSizeBinaryOperator {
    CornerSize apply(CornerSize param1CornerSize1, CornerSize param1CornerSize2);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\transition\platform\TransitionUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */