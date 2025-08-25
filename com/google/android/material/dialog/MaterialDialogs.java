package com.google.android.material.dialog;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;

public class MaterialDialogs {
  public static Rect getDialogBackgroundInsets(Context paramContext, int paramInt1, int paramInt2) {
    TypedArray typedArray = ThemeEnforcement.obtainStyledAttributes(paramContext, null, R.styleable.MaterialAlertDialog, paramInt1, paramInt2, new int[0]);
    int i = typedArray.getDimensionPixelSize(R.styleable.MaterialAlertDialog_backgroundInsetStart, paramContext.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_start));
    int m = typedArray.getDimensionPixelSize(R.styleable.MaterialAlertDialog_backgroundInsetTop, paramContext.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_top));
    paramInt2 = typedArray.getDimensionPixelSize(R.styleable.MaterialAlertDialog_backgroundInsetEnd, paramContext.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_end));
    int k = typedArray.getDimensionPixelSize(R.styleable.MaterialAlertDialog_backgroundInsetBottom, paramContext.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_bottom));
    typedArray.recycle();
    int j = paramInt2;
    paramInt1 = i;
    if (Build.VERSION.SDK_INT >= 17) {
      j = paramInt2;
      paramInt1 = i;
      if (paramContext.getResources().getConfiguration().getLayoutDirection() == 1) {
        paramInt1 = paramInt2;
        j = i;
      } 
    } 
    return new Rect(paramInt1, m, j, k);
  }
  
  public static InsetDrawable insetDrawable(Drawable paramDrawable, Rect paramRect) {
    return new InsetDrawable(paramDrawable, paramRect.left, paramRect.top, paramRect.right, paramRect.bottom);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\dialog\MaterialDialogs.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */