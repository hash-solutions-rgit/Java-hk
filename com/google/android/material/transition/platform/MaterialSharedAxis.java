package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class MaterialSharedAxis extends MaterialVisibility<VisibilityAnimatorProvider> {
  public static final int X = 0;
  
  public static final int Y = 1;
  
  public static final int Z = 2;
  
  private final int axis;
  
  private final boolean forward;
  
  public MaterialSharedAxis(int paramInt, boolean paramBoolean) {
    super(createPrimaryAnimatorProvider(paramInt, paramBoolean), createSecondaryAnimatorProvider());
    this.axis = paramInt;
    this.forward = paramBoolean;
  }
  
  private static VisibilityAnimatorProvider createPrimaryAnimatorProvider(int paramInt, boolean paramBoolean) {
    if (paramInt != 0) {
      if (paramInt != 1) {
        if (paramInt == 2)
          return new ScaleProvider(paramBoolean); 
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid axis: ");
        stringBuilder.append(paramInt);
        throw new IllegalArgumentException(stringBuilder.toString());
      } 
      if (paramBoolean) {
        paramInt = 80;
      } else {
        paramInt = 48;
      } 
      return new SlideDistanceProvider(paramInt);
    } 
    if (paramBoolean) {
      paramInt = 8388613;
    } else {
      paramInt = 8388611;
    } 
    return new SlideDistanceProvider(paramInt);
  }
  
  private static VisibilityAnimatorProvider createSecondaryAnimatorProvider() {
    return new FadeThroughProvider();
  }
  
  public int getAxis() {
    return this.axis;
  }
  
  public boolean isForward() {
    return this.forward;
  }
  
  @Retention(RetentionPolicy.SOURCE)
  public static @interface Axis {}
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\transition\platform\MaterialSharedAxis.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */