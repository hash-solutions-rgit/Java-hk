package androidx.dynamicanimation.animation;

public final class FloatValueHolder {
  private float mValue = 0.0F;
  
  public FloatValueHolder() {}
  
  public FloatValueHolder(float paramFloat) {
    setValue(paramFloat);
  }
  
  public float getValue() {
    return this.mValue;
  }
  
  public void setValue(float paramFloat) {
    this.mValue = paramFloat;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\dynamicanimation\animation\FloatValueHolder.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */