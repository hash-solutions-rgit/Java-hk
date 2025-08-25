package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;

public final class MaterialFade extends MaterialVisibility<FadeProvider> {
  private static final float DEFAULT_FADE_END_THRESHOLD_ENTER = 0.3F;
  
  private static final float DEFAULT_START_SCALE = 0.8F;
  
  public MaterialFade() {
    super(createPrimaryAnimatorProvider(), createSecondaryAnimatorProvider());
  }
  
  private static FadeProvider createPrimaryAnimatorProvider() {
    FadeProvider fadeProvider = new FadeProvider();
    fadeProvider.setIncomingEndThreshold(0.3F);
    return fadeProvider;
  }
  
  private static VisibilityAnimatorProvider createSecondaryAnimatorProvider() {
    ScaleProvider scaleProvider = new ScaleProvider();
    scaleProvider.setScaleOnDisappear(false);
    scaleProvider.setIncomingStartScale(0.8F);
    return scaleProvider;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\transition\platform\MaterialFade.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */