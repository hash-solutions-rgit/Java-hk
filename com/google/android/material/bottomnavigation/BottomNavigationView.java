package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class BottomNavigationView extends FrameLayout {
  private static final int DEF_STYLE_RES = R.style.Widget_Design_BottomNavigationView;
  
  private static final int MENU_PRESENTER_ID = 1;
  
  private ColorStateList itemRippleColor;
  
  private final MenuBuilder menu;
  
  private MenuInflater menuInflater;
  
  final BottomNavigationMenuView menuView;
  
  private final BottomNavigationPresenter presenter;
  
  private OnNavigationItemReselectedListener reselectedListener;
  
  private OnNavigationItemSelectedListener selectedListener;
  
  public BottomNavigationView(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public BottomNavigationView(Context paramContext, AttributeSet paramAttributeSet) {
    this(paramContext, paramAttributeSet, R.attr.bottomNavigationStyle);
  }
  
  public BottomNavigationView(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(MaterialThemeOverlay.wrap(paramContext, paramAttributeSet, paramInt, DEF_STYLE_RES), paramAttributeSet, paramInt);
    BottomNavigationPresenter bottomNavigationPresenter = new BottomNavigationPresenter();
    this.presenter = bottomNavigationPresenter;
    paramContext = getContext();
    BottomNavigationMenu bottomNavigationMenu = new BottomNavigationMenu(paramContext);
    this.menu = bottomNavigationMenu;
    BottomNavigationMenuView bottomNavigationMenuView = new BottomNavigationMenuView(paramContext);
    this.menuView = bottomNavigationMenuView;
    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
    layoutParams.gravity = 17;
    bottomNavigationMenuView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    bottomNavigationPresenter.setBottomNavigationMenuView(bottomNavigationMenuView);
    bottomNavigationPresenter.setId(1);
    bottomNavigationMenuView.setPresenter(bottomNavigationPresenter);
    bottomNavigationMenu.addMenuPresenter(bottomNavigationPresenter);
    bottomNavigationPresenter.initForMenu(getContext(), bottomNavigationMenu);
    TintTypedArray tintTypedArray = ThemeEnforcement.obtainTintedStyledAttributes(paramContext, paramAttributeSet, R.styleable.BottomNavigationView, paramInt, R.style.Widget_Design_BottomNavigationView, new int[] { R.styleable.BottomNavigationView_itemTextAppearanceInactive, R.styleable.BottomNavigationView_itemTextAppearanceActive });
    if (tintTypedArray.hasValue(R.styleable.BottomNavigationView_itemIconTint)) {
      bottomNavigationMenuView.setIconTintList(tintTypedArray.getColorStateList(R.styleable.BottomNavigationView_itemIconTint));
    } else {
      bottomNavigationMenuView.setIconTintList(bottomNavigationMenuView.createDefaultColorStateList(16842808));
    } 
    setItemIconSize(tintTypedArray.getDimensionPixelSize(R.styleable.BottomNavigationView_itemIconSize, getResources().getDimensionPixelSize(R.dimen.design_bottom_navigation_icon_size)));
    if (tintTypedArray.hasValue(R.styleable.BottomNavigationView_itemTextAppearanceInactive))
      setItemTextAppearanceInactive(tintTypedArray.getResourceId(R.styleable.BottomNavigationView_itemTextAppearanceInactive, 0)); 
    if (tintTypedArray.hasValue(R.styleable.BottomNavigationView_itemTextAppearanceActive))
      setItemTextAppearanceActive(tintTypedArray.getResourceId(R.styleable.BottomNavigationView_itemTextAppearanceActive, 0)); 
    if (tintTypedArray.hasValue(R.styleable.BottomNavigationView_itemTextColor))
      setItemTextColor(tintTypedArray.getColorStateList(R.styleable.BottomNavigationView_itemTextColor)); 
    if (getBackground() == null || getBackground() instanceof ColorDrawable)
      ViewCompat.setBackground((View)this, (Drawable)createMaterialShapeDrawableBackground(paramContext)); 
    if (tintTypedArray.hasValue(R.styleable.BottomNavigationView_elevation))
      setElevation(tintTypedArray.getDimensionPixelSize(R.styleable.BottomNavigationView_elevation, 0)); 
    ColorStateList colorStateList = MaterialResources.getColorStateList(paramContext, tintTypedArray, R.styleable.BottomNavigationView_backgroundTint);
    DrawableCompat.setTintList(getBackground().mutate(), colorStateList);
    setLabelVisibilityMode(tintTypedArray.getInteger(R.styleable.BottomNavigationView_labelVisibilityMode, -1));
    setItemHorizontalTranslationEnabled(tintTypedArray.getBoolean(R.styleable.BottomNavigationView_itemHorizontalTranslationEnabled, true));
    paramInt = tintTypedArray.getResourceId(R.styleable.BottomNavigationView_itemBackground, 0);
    if (paramInt != 0) {
      bottomNavigationMenuView.setItemBackgroundRes(paramInt);
    } else {
      setItemRippleColor(MaterialResources.getColorStateList(paramContext, tintTypedArray, R.styleable.BottomNavigationView_itemRippleColor));
    } 
    if (tintTypedArray.hasValue(R.styleable.BottomNavigationView_menu))
      inflateMenu(tintTypedArray.getResourceId(R.styleable.BottomNavigationView_menu, 0)); 
    tintTypedArray.recycle();
    addView((View)bottomNavigationMenuView, (ViewGroup.LayoutParams)layoutParams);
    if (shouldDrawCompatibilityTopDivider())
      addCompatibilityTopDivider(paramContext); 
    bottomNavigationMenu.setCallback(new MenuBuilder.Callback() {
          final BottomNavigationView this$0;
          
          public boolean onMenuItemSelected(MenuBuilder param1MenuBuilder, MenuItem param1MenuItem) {
            BottomNavigationView.OnNavigationItemReselectedListener onNavigationItemReselectedListener = BottomNavigationView.this.reselectedListener;
            boolean bool = true;
            if (onNavigationItemReselectedListener != null && param1MenuItem.getItemId() == BottomNavigationView.this.getSelectedItemId()) {
              BottomNavigationView.this.reselectedListener.onNavigationItemReselected(param1MenuItem);
              return true;
            } 
            if (BottomNavigationView.this.selectedListener == null || BottomNavigationView.this.selectedListener.onNavigationItemSelected(param1MenuItem))
              bool = false; 
            return bool;
          }
          
          public void onMenuModeChange(MenuBuilder param1MenuBuilder) {}
        });
    applyWindowInsets();
  }
  
  private void addCompatibilityTopDivider(Context paramContext) {
    View view = new View(paramContext);
    view.setBackgroundColor(ContextCompat.getColor(paramContext, R.color.design_bottom_navigation_shadow_color));
    view.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.design_bottom_navigation_shadow_height)));
    addView(view);
  }
  
  private void applyWindowInsets() {
    ViewUtils.doOnApplyWindowInsets((View)this, new ViewUtils.OnApplyWindowInsetsListener() {
          final BottomNavigationView this$0;
          
          public WindowInsetsCompat onApplyWindowInsets(View param1View, WindowInsetsCompat param1WindowInsetsCompat, ViewUtils.RelativePadding param1RelativePadding) {
            param1RelativePadding.bottom += param1WindowInsetsCompat.getSystemWindowInsetBottom();
            int i = ViewCompat.getLayoutDirection(param1View);
            boolean bool = true;
            if (i != 1)
              bool = false; 
            i = param1WindowInsetsCompat.getSystemWindowInsetLeft();
            int j = param1WindowInsetsCompat.getSystemWindowInsetRight();
            int m = param1RelativePadding.start;
            if (bool) {
              k = j;
            } else {
              k = i;
            } 
            param1RelativePadding.start = m + k;
            int k = param1RelativePadding.end;
            if (!bool)
              i = j; 
            param1RelativePadding.end = k + i;
            param1RelativePadding.applyToView(param1View);
            return param1WindowInsetsCompat;
          }
        });
  }
  
  private MaterialShapeDrawable createMaterialShapeDrawableBackground(Context paramContext) {
    MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
    Drawable drawable = getBackground();
    if (drawable instanceof ColorDrawable)
      materialShapeDrawable.setFillColor(ColorStateList.valueOf(((ColorDrawable)drawable).getColor())); 
    materialShapeDrawable.initializeElevationOverlay(paramContext);
    return materialShapeDrawable;
  }
  
  private MenuInflater getMenuInflater() {
    if (this.menuInflater == null)
      this.menuInflater = (MenuInflater)new SupportMenuInflater(getContext()); 
    return this.menuInflater;
  }
  
  private boolean shouldDrawCompatibilityTopDivider() {
    boolean bool;
    if (Build.VERSION.SDK_INT < 21 && !(getBackground() instanceof MaterialShapeDrawable)) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  public BadgeDrawable getBadge(int paramInt) {
    return this.menuView.getBadge(paramInt);
  }
  
  public Drawable getItemBackground() {
    return this.menuView.getItemBackground();
  }
  
  @Deprecated
  public int getItemBackgroundResource() {
    return this.menuView.getItemBackgroundRes();
  }
  
  public int getItemIconSize() {
    return this.menuView.getItemIconSize();
  }
  
  public ColorStateList getItemIconTintList() {
    return this.menuView.getIconTintList();
  }
  
  public ColorStateList getItemRippleColor() {
    return this.itemRippleColor;
  }
  
  public int getItemTextAppearanceActive() {
    return this.menuView.getItemTextAppearanceActive();
  }
  
  public int getItemTextAppearanceInactive() {
    return this.menuView.getItemTextAppearanceInactive();
  }
  
  public ColorStateList getItemTextColor() {
    return this.menuView.getItemTextColor();
  }
  
  public int getLabelVisibilityMode() {
    return this.menuView.getLabelVisibilityMode();
  }
  
  public int getMaxItemCount() {
    return 5;
  }
  
  public Menu getMenu() {
    return (Menu)this.menu;
  }
  
  public BadgeDrawable getOrCreateBadge(int paramInt) {
    return this.menuView.getOrCreateBadge(paramInt);
  }
  
  public int getSelectedItemId() {
    return this.menuView.getSelectedItemId();
  }
  
  public void inflateMenu(int paramInt) {
    this.presenter.setUpdateSuspended(true);
    getMenuInflater().inflate(paramInt, (Menu)this.menu);
    this.presenter.setUpdateSuspended(false);
    this.presenter.updateMenuView(true);
  }
  
  public boolean isItemHorizontalTranslationEnabled() {
    return this.menuView.isItemHorizontalTranslationEnabled();
  }
  
  protected void onAttachedToWindow() {
    super.onAttachedToWindow();
    MaterialShapeUtils.setParentAbsoluteElevation((View)this);
  }
  
  protected void onRestoreInstanceState(Parcelable paramParcelable) {
    if (!(paramParcelable instanceof SavedState)) {
      super.onRestoreInstanceState(paramParcelable);
      return;
    } 
    SavedState savedState = (SavedState)paramParcelable;
    super.onRestoreInstanceState(savedState.getSuperState());
    this.menu.restorePresenterStates(savedState.menuPresenterState);
  }
  
  protected Parcelable onSaveInstanceState() {
    SavedState savedState = new SavedState(super.onSaveInstanceState());
    savedState.menuPresenterState = new Bundle();
    this.menu.savePresenterStates(savedState.menuPresenterState);
    return (Parcelable)savedState;
  }
  
  public void removeBadge(int paramInt) {
    this.menuView.removeBadge(paramInt);
  }
  
  public void setElevation(float paramFloat) {
    if (Build.VERSION.SDK_INT >= 21)
      super.setElevation(paramFloat); 
    MaterialShapeUtils.setElevation((View)this, paramFloat);
  }
  
  public void setItemBackground(Drawable paramDrawable) {
    this.menuView.setItemBackground(paramDrawable);
    this.itemRippleColor = null;
  }
  
  public void setItemBackgroundResource(int paramInt) {
    this.menuView.setItemBackgroundRes(paramInt);
    this.itemRippleColor = null;
  }
  
  public void setItemHorizontalTranslationEnabled(boolean paramBoolean) {
    if (this.menuView.isItemHorizontalTranslationEnabled() != paramBoolean) {
      this.menuView.setItemHorizontalTranslationEnabled(paramBoolean);
      this.presenter.updateMenuView(false);
    } 
  }
  
  public void setItemIconSize(int paramInt) {
    this.menuView.setItemIconSize(paramInt);
  }
  
  public void setItemIconSizeRes(int paramInt) {
    setItemIconSize(getResources().getDimensionPixelSize(paramInt));
  }
  
  public void setItemIconTintList(ColorStateList paramColorStateList) {
    this.menuView.setIconTintList(paramColorStateList);
  }
  
  public void setItemOnTouchListener(int paramInt, View.OnTouchListener paramOnTouchListener) {
    this.menuView.setItemOnTouchListener(paramInt, paramOnTouchListener);
  }
  
  public void setItemRippleColor(ColorStateList paramColorStateList) {
    if (this.itemRippleColor == paramColorStateList) {
      if (paramColorStateList == null && this.menuView.getItemBackground() != null)
        this.menuView.setItemBackground((Drawable)null); 
      return;
    } 
    this.itemRippleColor = paramColorStateList;
    if (paramColorStateList == null) {
      this.menuView.setItemBackground((Drawable)null);
    } else {
      paramColorStateList = RippleUtils.convertToRippleDrawableColor(paramColorStateList);
      if (Build.VERSION.SDK_INT >= 21) {
        this.menuView.setItemBackground((Drawable)new RippleDrawable(paramColorStateList, null, null));
      } else {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(1.0E-5F);
        Drawable drawable = DrawableCompat.wrap((Drawable)gradientDrawable);
        DrawableCompat.setTintList(drawable, paramColorStateList);
        this.menuView.setItemBackground(drawable);
      } 
    } 
  }
  
  public void setItemTextAppearanceActive(int paramInt) {
    this.menuView.setItemTextAppearanceActive(paramInt);
  }
  
  public void setItemTextAppearanceInactive(int paramInt) {
    this.menuView.setItemTextAppearanceInactive(paramInt);
  }
  
  public void setItemTextColor(ColorStateList paramColorStateList) {
    this.menuView.setItemTextColor(paramColorStateList);
  }
  
  public void setLabelVisibilityMode(int paramInt) {
    if (this.menuView.getLabelVisibilityMode() != paramInt) {
      this.menuView.setLabelVisibilityMode(paramInt);
      this.presenter.updateMenuView(false);
    } 
  }
  
  public void setOnNavigationItemReselectedListener(OnNavigationItemReselectedListener paramOnNavigationItemReselectedListener) {
    this.reselectedListener = paramOnNavigationItemReselectedListener;
  }
  
  public void setOnNavigationItemSelectedListener(OnNavigationItemSelectedListener paramOnNavigationItemSelectedListener) {
    this.selectedListener = paramOnNavigationItemSelectedListener;
  }
  
  public void setSelectedItemId(int paramInt) {
    MenuItem menuItem = this.menu.findItem(paramInt);
    if (menuItem != null && !this.menu.performItemAction(menuItem, this.presenter, 0))
      menuItem.setChecked(true); 
  }
  
  public static interface OnNavigationItemReselectedListener {
    void onNavigationItemReselected(MenuItem param1MenuItem);
  }
  
  public static interface OnNavigationItemSelectedListener {
    boolean onNavigationItemSelected(MenuItem param1MenuItem);
  }
  
  static class SavedState extends AbsSavedState {
    public static final Parcelable.Creator<SavedState> CREATOR = (Parcelable.Creator<SavedState>)new Parcelable.ClassLoaderCreator<SavedState>() {
        public BottomNavigationView.SavedState createFromParcel(Parcel param2Parcel) {
          return new BottomNavigationView.SavedState(param2Parcel, null);
        }
        
        public BottomNavigationView.SavedState createFromParcel(Parcel param2Parcel, ClassLoader param2ClassLoader) {
          return new BottomNavigationView.SavedState(param2Parcel, param2ClassLoader);
        }
        
        public BottomNavigationView.SavedState[] newArray(int param2Int) {
          return new BottomNavigationView.SavedState[param2Int];
        }
      };
    
    Bundle menuPresenterState;
    
    public SavedState(Parcel param1Parcel, ClassLoader param1ClassLoader) {
      super(param1Parcel, param1ClassLoader);
      ClassLoader classLoader = param1ClassLoader;
      if (param1ClassLoader == null)
        classLoader = getClass().getClassLoader(); 
      readFromParcel(param1Parcel, classLoader);
    }
    
    public SavedState(Parcelable param1Parcelable) {
      super(param1Parcelable);
    }
    
    private void readFromParcel(Parcel param1Parcel, ClassLoader param1ClassLoader) {
      this.menuPresenterState = param1Parcel.readBundle(param1ClassLoader);
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      super.writeToParcel(param1Parcel, param1Int);
      param1Parcel.writeBundle(this.menuPresenterState);
    }
  }
  
  static final class null implements Parcelable.ClassLoaderCreator<SavedState> {
    public BottomNavigationView.SavedState createFromParcel(Parcel param1Parcel) {
      return new BottomNavigationView.SavedState(param1Parcel, null);
    }
    
    public BottomNavigationView.SavedState createFromParcel(Parcel param1Parcel, ClassLoader param1ClassLoader) {
      return new BottomNavigationView.SavedState(param1Parcel, param1ClassLoader);
    }
    
    public BottomNavigationView.SavedState[] newArray(int param1Int) {
      return new BottomNavigationView.SavedState[param1Int];
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\bottomnavigation\BottomNavigationView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */