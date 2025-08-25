package com.google.android.material.transition.platform;

class FadeModeEvaluators {
  private static final FadeModeEvaluator CROSS;
  
  private static final FadeModeEvaluator IN = new FadeModeEvaluator() {
      public FadeModeResult evaluate(float param1Float1, float param1Float2, float param1Float3) {
        return FadeModeResult.endOnTop(255, TransitionUtils.lerp(0, 255, param1Float2, param1Float3, param1Float1));
      }
    };
  
  private static final FadeModeEvaluator OUT = new FadeModeEvaluator() {
      public FadeModeResult evaluate(float param1Float1, float param1Float2, float param1Float3) {
        return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, param1Float2, param1Float3, param1Float1), 255);
      }
    };
  
  private static final FadeModeEvaluator THROUGH;
  
  static {
    CROSS = new FadeModeEvaluator() {
        public FadeModeResult evaluate(float param1Float1, float param1Float2, float param1Float3) {
          return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, param1Float2, param1Float3, param1Float1), TransitionUtils.lerp(0, 255, param1Float2, param1Float3, param1Float1));
        }
      };
    THROUGH = new FadeModeEvaluator() {
        public FadeModeResult evaluate(float param1Float1, float param1Float2, float param1Float3) {
          float f = (param1Float3 - param1Float2) * 0.35F + param1Float2;
          return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, param1Float2, f, param1Float1), TransitionUtils.lerp(0, 255, f, param1Float3, param1Float1));
        }
      };
  }
  
  static FadeModeEvaluator get(int paramInt, boolean paramBoolean) {
    FadeModeEvaluator fadeModeEvaluator;
    if (paramInt != 0) {
      if (paramInt != 1) {
        if (paramInt != 2) {
          if (paramInt == 3)
            return THROUGH; 
          StringBuilder stringBuilder = new StringBuilder();
          stringBuilder.append("Invalid fade mode: ");
          stringBuilder.append(paramInt);
          throw new IllegalArgumentException(stringBuilder.toString());
        } 
        return CROSS;
      } 
      if (paramBoolean) {
        fadeModeEvaluator = OUT;
      } else {
        fadeModeEvaluator = IN;
      } 
      return fadeModeEvaluator;
    } 
    if (paramBoolean) {
      fadeModeEvaluator = IN;
    } else {
      fadeModeEvaluator = OUT;
    } 
    return fadeModeEvaluator;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\transition\platform\FadeModeEvaluators.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */