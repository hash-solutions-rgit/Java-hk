package com.bumptech.glide.util;

import android.view.View;
import com.bumptech.glide.ListPreloader;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.ViewTarget;
import com.bumptech.glide.request.transition.Transition;
import java.util.Arrays;

public class ViewPreloadSizeProvider<T> implements ListPreloader.PreloadSizeProvider<T>, SizeReadyCallback {
  private int[] size;
  
  private SizeViewTarget viewTarget;
  
  public ViewPreloadSizeProvider() {}
  
  public ViewPreloadSizeProvider(View paramView) {
    this.viewTarget = new SizeViewTarget(paramView, this);
  }
  
  public int[] getPreloadSize(T paramT, int paramInt1, int paramInt2) {
    int[] arrayOfInt = this.size;
    return (arrayOfInt == null) ? null : Arrays.copyOf(arrayOfInt, arrayOfInt.length);
  }
  
  public void onSizeReady(int paramInt1, int paramInt2) {
    this.size = new int[] { paramInt1, paramInt2 };
    this.viewTarget = null;
  }
  
  public void setView(View paramView) {
    if (this.size == null && this.viewTarget == null)
      this.viewTarget = new SizeViewTarget(paramView, this); 
  }
  
  private static final class SizeViewTarget extends ViewTarget<View, Object> {
    SizeViewTarget(View param1View, SizeReadyCallback param1SizeReadyCallback) {
      super(param1View);
      getSize(param1SizeReadyCallback);
    }
    
    public void onResourceReady(Object param1Object, Transition<? super Object> param1Transition) {}
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glid\\util\ViewPreloadSizeProvider.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */