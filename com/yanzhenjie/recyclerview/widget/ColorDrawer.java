package com.yanzhenjie.recyclerview.widget;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

class ColorDrawer extends Drawer {
  public ColorDrawer(int paramInt1, int paramInt2, int paramInt3) {
    super((Drawable)new ColorDrawable(opaqueColor(paramInt1)), paramInt2, paramInt3);
  }
  
  public static int opaqueColor(int paramInt) {
    return (Color.alpha(paramInt) == 0) ? paramInt : Color.argb(255, Color.red(paramInt), Color.green(paramInt), Color.blue(paramInt));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\widget\ColorDrawer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */