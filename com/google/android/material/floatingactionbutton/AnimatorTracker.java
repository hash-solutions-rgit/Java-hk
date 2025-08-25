package com.google.android.material.floatingactionbutton;

import android.animation.Animator;

class AnimatorTracker {
  private Animator currentAnimator;
  
  public void cancelCurrent() {
    Animator animator = this.currentAnimator;
    if (animator != null)
      animator.cancel(); 
  }
  
  public void clear() {
    this.currentAnimator = null;
  }
  
  public void onNextAnimationStart(Animator paramAnimator) {
    cancelCurrent();
    this.currentAnimator = paramAnimator;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\floatingactionbutton\AnimatorTracker.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */