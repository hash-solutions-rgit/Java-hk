package androidx.transition;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

class RectEvaluator implements TypeEvaluator<Rect> {
  private Rect mRect;
  
  RectEvaluator() {}
  
  RectEvaluator(Rect paramRect) {
    this.mRect = paramRect;
  }
  
  public Rect evaluate(float paramFloat, Rect paramRect1, Rect paramRect2) {
    int m = paramRect1.left + (int)((paramRect2.left - paramRect1.left) * paramFloat);
    int i = paramRect1.top + (int)((paramRect2.top - paramRect1.top) * paramFloat);
    int j = paramRect1.right + (int)((paramRect2.right - paramRect1.right) * paramFloat);
    int k = paramRect1.bottom + (int)((paramRect2.bottom - paramRect1.bottom) * paramFloat);
    paramRect1 = this.mRect;
    if (paramRect1 == null)
      return new Rect(m, i, j, k); 
    paramRect1.set(m, i, j, k);
    return this.mRect;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\transition\RectEvaluator.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */