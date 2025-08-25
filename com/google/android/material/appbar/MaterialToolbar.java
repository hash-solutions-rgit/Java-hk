package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class MaterialToolbar extends Toolbar {
  private static final int DEF_STYLE_RES = R.style.Widget_MaterialComponents_Toolbar;
  
  private Integer navigationIconTint;
  
  public MaterialToolbar(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public MaterialToolbar(Context paramContext, AttributeSet paramAttributeSet) {
    this(paramContext, paramAttributeSet, R.attr.toolbarStyle);
  }
  
  public MaterialToolbar(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(MaterialThemeOverlay.wrap(paramContext, paramAttributeSet, paramInt, i), paramAttributeSet, paramInt);
    paramContext = getContext();
    TypedArray typedArray = ThemeEnforcement.obtainStyledAttributes(paramContext, paramAttributeSet, R.styleable.MaterialToolbar, paramInt, i, new int[0]);
    if (typedArray.hasValue(R.styleable.MaterialToolbar_navigationIconTint))
      setNavigationIconTint(typedArray.getColor(R.styleable.MaterialToolbar_navigationIconTint, -1)); 
    typedArray.recycle();
    initBackground(paramContext);
  }
  
  private void initBackground(Context paramContext) {
    boolean bool;
    Drawable drawable = getBackground();
    if (drawable != null && !(drawable instanceof ColorDrawable))
      return; 
    MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
    if (drawable != null) {
      bool = ((ColorDrawable)drawable).getColor();
    } else {
      bool = false;
    } 
    materialShapeDrawable.setFillColor(ColorStateList.valueOf(bool));
    materialShapeDrawable.initializeElevationOverlay(paramContext);
    materialShapeDrawable.setElevation(ViewCompat.getElevation((View)this));
    ViewCompat.setBackground((View)this, (Drawable)materialShapeDrawable);
  }
  
  private Drawable maybeTintNavigationIcon(Drawable paramDrawable) {
    Drawable drawable = paramDrawable;
    if (paramDrawable != null) {
      drawable = paramDrawable;
      if (this.navigationIconTint != null) {
        drawable = DrawableCompat.wrap(paramDrawable);
        DrawableCompat.setTint(drawable, this.navigationIconTint.intValue());
      } 
    } 
    return drawable;
  }
  
  protected void onAttachedToWindow() {
    super.onAttachedToWindow();
    MaterialShapeUtils.setParentAbsoluteElevation((View)this);
  }
  
  public void setElevation(float paramFloat) {
    super.setElevation(paramFloat);
    MaterialShapeUtils.setElevation((View)this, paramFloat);
  }
  
  public void setNavigationIcon(Drawable paramDrawable) {
    super.setNavigationIcon(maybeTintNavigationIcon(paramDrawable));
  }
  
  public void setNavigationIconTint(int paramInt) {
    this.navigationIconTint = Integer.valueOf(paramInt);
    Drawable drawable = getNavigationIcon();
    if (drawable != null)
      setNavigationIcon(drawable); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\appbar\MaterialToolbar.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */