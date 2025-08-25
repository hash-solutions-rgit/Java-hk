package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;

public class BottomNavigationItemView extends FrameLayout implements MenuView.ItemView {
  private static final int[] CHECKED_STATE_SET = new int[] { 16842912 };
  
  public static final int INVALID_ITEM_POSITION = -1;
  
  private BadgeDrawable badgeDrawable;
  
  private final int defaultMargin;
  
  private ImageView icon;
  
  private ColorStateList iconTint;
  
  private boolean isShifting;
  
  private MenuItemImpl itemData;
  
  private int itemPosition = -1;
  
  private final ViewGroup labelGroup;
  
  private int labelVisibilityMode;
  
  private final TextView largeLabel;
  
  private Drawable originalIconDrawable;
  
  private float scaleDownFactor;
  
  private float scaleUpFactor;
  
  private float shiftAmount;
  
  private final TextView smallLabel;
  
  private Drawable wrappedIconDrawable;
  
  public BottomNavigationItemView(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public BottomNavigationItemView(Context paramContext, AttributeSet paramAttributeSet) {
    this(paramContext, paramAttributeSet, 0);
  }
  
  public BottomNavigationItemView(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(paramContext, paramAttributeSet, paramInt);
    Resources resources = getResources();
    LayoutInflater.from(paramContext).inflate(R.layout.design_bottom_navigation_item, (ViewGroup)this, true);
    setBackgroundResource(R.drawable.design_bottom_navigation_item_background);
    this.defaultMargin = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_margin);
    this.icon = (ImageView)findViewById(R.id.icon);
    ViewGroup viewGroup = (ViewGroup)findViewById(R.id.labelGroup);
    this.labelGroup = viewGroup;
    TextView textView1 = (TextView)findViewById(R.id.smallLabel);
    this.smallLabel = textView1;
    TextView textView2 = (TextView)findViewById(R.id.largeLabel);
    this.largeLabel = textView2;
    viewGroup.setTag(R.id.mtrl_view_tag_bottom_padding, Integer.valueOf(viewGroup.getPaddingBottom()));
    ViewCompat.setImportantForAccessibility((View)textView1, 2);
    ViewCompat.setImportantForAccessibility((View)textView2, 2);
    setFocusable(true);
    calculateTextScaleFactors(textView1.getTextSize(), textView2.getTextSize());
    ImageView imageView = this.icon;
    if (imageView != null)
      imageView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            final BottomNavigationItemView this$0;
            
            public void onLayoutChange(View param1View, int param1Int1, int param1Int2, int param1Int3, int param1Int4, int param1Int5, int param1Int6, int param1Int7, int param1Int8) {
              if (BottomNavigationItemView.this.icon.getVisibility() == 0) {
                BottomNavigationItemView bottomNavigationItemView = BottomNavigationItemView.this;
                bottomNavigationItemView.tryUpdateBadgeBounds((View)bottomNavigationItemView.icon);
              } 
            }
          }); 
  }
  
  private void calculateTextScaleFactors(float paramFloat1, float paramFloat2) {
    this.shiftAmount = paramFloat1 - paramFloat2;
    this.scaleUpFactor = paramFloat2 * 1.0F / paramFloat1;
    this.scaleDownFactor = paramFloat1 * 1.0F / paramFloat2;
  }
  
  private FrameLayout getCustomParentForBadge(View paramView) {
    ImageView imageView = this.icon;
    FrameLayout frameLayout2 = null;
    FrameLayout frameLayout1 = frameLayout2;
    if (paramView == imageView) {
      frameLayout1 = frameLayout2;
      if (BadgeUtils.USE_COMPAT_PARENT)
        frameLayout1 = (FrameLayout)this.icon.getParent(); 
    } 
    return frameLayout1;
  }
  
  private int getItemVisiblePosition() {
    ViewGroup viewGroup = (ViewGroup)getParent();
    int j = viewGroup.indexOfChild((View)this);
    byte b = 0;
    int i;
    for (i = 0; b < j; i = k) {
      View view = viewGroup.getChildAt(b);
      int k = i;
      if (view instanceof BottomNavigationItemView) {
        k = i;
        if (view.getVisibility() == 0)
          k = i + 1; 
      } 
      b++;
    } 
    return i;
  }
  
  private boolean hasBadge() {
    boolean bool;
    if (this.badgeDrawable != null) {
      bool = true;
    } else {
      bool = false;
    } 
    return bool;
  }
  
  private static void setViewLayoutParams(View paramView, int paramInt1, int paramInt2) {
    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)paramView.getLayoutParams();
    layoutParams.topMargin = paramInt1;
    layoutParams.gravity = paramInt2;
    paramView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
  }
  
  private static void setViewScaleValues(View paramView, float paramFloat1, float paramFloat2, int paramInt) {
    paramView.setScaleX(paramFloat1);
    paramView.setScaleY(paramFloat2);
    paramView.setVisibility(paramInt);
  }
  
  private void tryAttachBadgeToAnchor(View paramView) {
    if (!hasBadge())
      return; 
    if (paramView != null) {
      setClipChildren(false);
      setClipToPadding(false);
      BadgeUtils.attachBadgeDrawable(this.badgeDrawable, paramView, getCustomParentForBadge(paramView));
    } 
  }
  
  private void tryRemoveBadgeFromAnchor(View paramView) {
    if (!hasBadge())
      return; 
    if (paramView != null) {
      setClipChildren(true);
      setClipToPadding(true);
      BadgeUtils.detachBadgeDrawable(this.badgeDrawable, paramView);
    } 
    this.badgeDrawable = null;
  }
  
  private void tryUpdateBadgeBounds(View paramView) {
    if (!hasBadge())
      return; 
    BadgeUtils.setBadgeDrawableBounds(this.badgeDrawable, paramView, getCustomParentForBadge(paramView));
  }
  
  private static void updateViewPaddingBottom(View paramView, int paramInt) {
    paramView.setPadding(paramView.getPaddingLeft(), paramView.getPaddingTop(), paramView.getPaddingRight(), paramInt);
  }
  
  BadgeDrawable getBadge() {
    return this.badgeDrawable;
  }
  
  public MenuItemImpl getItemData() {
    return this.itemData;
  }
  
  public int getItemPosition() {
    return this.itemPosition;
  }
  
  public void initialize(MenuItemImpl paramMenuItemImpl, int paramInt) {
    CharSequence charSequence;
    this.itemData = paramMenuItemImpl;
    setCheckable(paramMenuItemImpl.isCheckable());
    setChecked(paramMenuItemImpl.isChecked());
    setEnabled(paramMenuItemImpl.isEnabled());
    setIcon(paramMenuItemImpl.getIcon());
    setTitle(paramMenuItemImpl.getTitle());
    setId(paramMenuItemImpl.getItemId());
    if (!TextUtils.isEmpty(paramMenuItemImpl.getContentDescription()))
      setContentDescription(paramMenuItemImpl.getContentDescription()); 
    if (!TextUtils.isEmpty(paramMenuItemImpl.getTooltipText())) {
      charSequence = paramMenuItemImpl.getTooltipText();
    } else {
      charSequence = paramMenuItemImpl.getTitle();
    } 
    TooltipCompat.setTooltipText((View)this, charSequence);
    if (paramMenuItemImpl.isVisible()) {
      paramInt = 0;
    } else {
      paramInt = 8;
    } 
    setVisibility(paramInt);
  }
  
  public int[] onCreateDrawableState(int paramInt) {
    int[] arrayOfInt = super.onCreateDrawableState(paramInt + 1);
    MenuItemImpl menuItemImpl = this.itemData;
    if (menuItemImpl != null && menuItemImpl.isCheckable() && this.itemData.isChecked())
      mergeDrawableStates(arrayOfInt, CHECKED_STATE_SET); 
    return arrayOfInt;
  }
  
  public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo paramAccessibilityNodeInfo) {
    super.onInitializeAccessibilityNodeInfo(paramAccessibilityNodeInfo);
    BadgeDrawable badgeDrawable = this.badgeDrawable;
    if (badgeDrawable != null && badgeDrawable.isVisible()) {
      CharSequence charSequence = this.itemData.getTitle();
      if (!TextUtils.isEmpty(this.itemData.getContentDescription()))
        charSequence = this.itemData.getContentDescription(); 
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(charSequence);
      stringBuilder.append(", ");
      stringBuilder.append(this.badgeDrawable.getContentDescription());
      paramAccessibilityNodeInfo.setContentDescription(stringBuilder.toString());
    } 
    AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = AccessibilityNodeInfoCompat.wrap(paramAccessibilityNodeInfo);
    accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
    if (isSelected()) {
      accessibilityNodeInfoCompat.setClickable(false);
      accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
    } 
    accessibilityNodeInfoCompat.setRoleDescription(getResources().getString(R.string.item_view_role_description));
  }
  
  public boolean prefersCondensedTitle() {
    return false;
  }
  
  void removeBadge() {
    tryRemoveBadgeFromAnchor((View)this.icon);
  }
  
  void setBadge(BadgeDrawable paramBadgeDrawable) {
    this.badgeDrawable = paramBadgeDrawable;
    ImageView imageView = this.icon;
    if (imageView != null)
      tryAttachBadgeToAnchor((View)imageView); 
  }
  
  public void setCheckable(boolean paramBoolean) {
    refreshDrawableState();
  }
  
  public void setChecked(boolean paramBoolean) {
    TextView textView = this.largeLabel;
    textView.setPivotX((textView.getWidth() / 2));
    textView = this.largeLabel;
    textView.setPivotY(textView.getBaseline());
    textView = this.smallLabel;
    textView.setPivotX((textView.getWidth() / 2));
    textView = this.smallLabel;
    textView.setPivotY(textView.getBaseline());
    int i = this.labelVisibilityMode;
    if (i != -1) {
      if (i != 0) {
        if (i != 1) {
          if (i == 2) {
            setViewLayoutParams((View)this.icon, this.defaultMargin, 17);
            this.largeLabel.setVisibility(8);
            this.smallLabel.setVisibility(8);
          } 
        } else {
          ViewGroup viewGroup = this.labelGroup;
          updateViewPaddingBottom((View)viewGroup, ((Integer)viewGroup.getTag(R.id.mtrl_view_tag_bottom_padding)).intValue());
          if (paramBoolean) {
            setViewLayoutParams((View)this.icon, (int)(this.defaultMargin + this.shiftAmount), 49);
            setViewScaleValues((View)this.largeLabel, 1.0F, 1.0F, 0);
            TextView textView1 = this.smallLabel;
            float f = this.scaleUpFactor;
            setViewScaleValues((View)textView1, f, f, 4);
          } else {
            setViewLayoutParams((View)this.icon, this.defaultMargin, 49);
            TextView textView1 = this.largeLabel;
            float f = this.scaleDownFactor;
            setViewScaleValues((View)textView1, f, f, 4);
            setViewScaleValues((View)this.smallLabel, 1.0F, 1.0F, 0);
          } 
        } 
      } else {
        if (paramBoolean) {
          setViewLayoutParams((View)this.icon, this.defaultMargin, 49);
          ViewGroup viewGroup = this.labelGroup;
          updateViewPaddingBottom((View)viewGroup, ((Integer)viewGroup.getTag(R.id.mtrl_view_tag_bottom_padding)).intValue());
          this.largeLabel.setVisibility(0);
        } else {
          setViewLayoutParams((View)this.icon, this.defaultMargin, 17);
          updateViewPaddingBottom((View)this.labelGroup, 0);
          this.largeLabel.setVisibility(4);
        } 
        this.smallLabel.setVisibility(4);
      } 
    } else if (this.isShifting) {
      if (paramBoolean) {
        setViewLayoutParams((View)this.icon, this.defaultMargin, 49);
        ViewGroup viewGroup = this.labelGroup;
        updateViewPaddingBottom((View)viewGroup, ((Integer)viewGroup.getTag(R.id.mtrl_view_tag_bottom_padding)).intValue());
        this.largeLabel.setVisibility(0);
      } else {
        setViewLayoutParams((View)this.icon, this.defaultMargin, 17);
        updateViewPaddingBottom((View)this.labelGroup, 0);
        this.largeLabel.setVisibility(4);
      } 
      this.smallLabel.setVisibility(4);
    } else {
      ViewGroup viewGroup = this.labelGroup;
      updateViewPaddingBottom((View)viewGroup, ((Integer)viewGroup.getTag(R.id.mtrl_view_tag_bottom_padding)).intValue());
      if (paramBoolean) {
        setViewLayoutParams((View)this.icon, (int)(this.defaultMargin + this.shiftAmount), 49);
        setViewScaleValues((View)this.largeLabel, 1.0F, 1.0F, 0);
        TextView textView1 = this.smallLabel;
        float f = this.scaleUpFactor;
        setViewScaleValues((View)textView1, f, f, 4);
      } else {
        setViewLayoutParams((View)this.icon, this.defaultMargin, 49);
        TextView textView1 = this.largeLabel;
        float f = this.scaleDownFactor;
        setViewScaleValues((View)textView1, f, f, 4);
        setViewScaleValues((View)this.smallLabel, 1.0F, 1.0F, 0);
      } 
    } 
    refreshDrawableState();
    setSelected(paramBoolean);
  }
  
  public void setEnabled(boolean paramBoolean) {
    super.setEnabled(paramBoolean);
    this.smallLabel.setEnabled(paramBoolean);
    this.largeLabel.setEnabled(paramBoolean);
    this.icon.setEnabled(paramBoolean);
    if (paramBoolean) {
      ViewCompat.setPointerIcon((View)this, PointerIconCompat.getSystemIcon(getContext(), 1002));
    } else {
      ViewCompat.setPointerIcon((View)this, null);
    } 
  }
  
  public void setIcon(Drawable paramDrawable) {
    if (paramDrawable == this.originalIconDrawable)
      return; 
    this.originalIconDrawable = paramDrawable;
    Drawable drawable = paramDrawable;
    if (paramDrawable != null) {
      Drawable.ConstantState constantState = paramDrawable.getConstantState();
      if (constantState != null)
        paramDrawable = constantState.newDrawable(); 
      paramDrawable = DrawableCompat.wrap(paramDrawable).mutate();
      this.wrappedIconDrawable = paramDrawable;
      ColorStateList colorStateList = this.iconTint;
      drawable = paramDrawable;
      if (colorStateList != null) {
        DrawableCompat.setTintList(paramDrawable, colorStateList);
        drawable = paramDrawable;
      } 
    } 
    this.icon.setImageDrawable(drawable);
  }
  
  public void setIconSize(int paramInt) {
    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.icon.getLayoutParams();
    layoutParams.width = paramInt;
    layoutParams.height = paramInt;
    this.icon.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
  }
  
  public void setIconTintList(ColorStateList paramColorStateList) {
    this.iconTint = paramColorStateList;
    if (this.itemData != null) {
      Drawable drawable = this.wrappedIconDrawable;
      if (drawable != null) {
        DrawableCompat.setTintList(drawable, paramColorStateList);
        this.wrappedIconDrawable.invalidateSelf();
      } 
    } 
  }
  
  public void setItemBackground(int paramInt) {
    Drawable drawable;
    if (paramInt == 0) {
      drawable = null;
    } else {
      drawable = ContextCompat.getDrawable(getContext(), paramInt);
    } 
    setItemBackground(drawable);
  }
  
  public void setItemBackground(Drawable paramDrawable) {
    Drawable drawable = paramDrawable;
    if (paramDrawable != null) {
      drawable = paramDrawable;
      if (paramDrawable.getConstantState() != null)
        drawable = paramDrawable.getConstantState().newDrawable().mutate(); 
    } 
    ViewCompat.setBackground((View)this, drawable);
  }
  
  public void setItemPosition(int paramInt) {
    this.itemPosition = paramInt;
  }
  
  public void setLabelVisibilityMode(int paramInt) {
    if (this.labelVisibilityMode != paramInt) {
      this.labelVisibilityMode = paramInt;
      MenuItemImpl menuItemImpl = this.itemData;
      if (menuItemImpl != null) {
        paramInt = 1;
      } else {
        paramInt = 0;
      } 
      if (paramInt != 0)
        setChecked(menuItemImpl.isChecked()); 
    } 
  }
  
  public void setShifting(boolean paramBoolean) {
    if (this.isShifting != paramBoolean) {
      boolean bool;
      this.isShifting = paramBoolean;
      MenuItemImpl menuItemImpl = this.itemData;
      if (menuItemImpl != null) {
        bool = true;
      } else {
        bool = false;
      } 
      if (bool)
        setChecked(menuItemImpl.isChecked()); 
    } 
  }
  
  public void setShortcut(boolean paramBoolean, char paramChar) {}
  
  public void setTextAppearanceActive(int paramInt) {
    TextViewCompat.setTextAppearance(this.largeLabel, paramInt);
    calculateTextScaleFactors(this.smallLabel.getTextSize(), this.largeLabel.getTextSize());
  }
  
  public void setTextAppearanceInactive(int paramInt) {
    TextViewCompat.setTextAppearance(this.smallLabel, paramInt);
    calculateTextScaleFactors(this.smallLabel.getTextSize(), this.largeLabel.getTextSize());
  }
  
  public void setTextColor(ColorStateList paramColorStateList) {
    if (paramColorStateList != null) {
      this.smallLabel.setTextColor(paramColorStateList);
      this.largeLabel.setTextColor(paramColorStateList);
    } 
  }
  
  public void setTitle(CharSequence paramCharSequence) {
    this.smallLabel.setText(paramCharSequence);
    this.largeLabel.setText(paramCharSequence);
    MenuItemImpl menuItemImpl1 = this.itemData;
    if (menuItemImpl1 == null || TextUtils.isEmpty(menuItemImpl1.getContentDescription()))
      setContentDescription(paramCharSequence); 
    MenuItemImpl menuItemImpl2 = this.itemData;
    CharSequence charSequence = paramCharSequence;
    if (menuItemImpl2 != null)
      if (TextUtils.isEmpty(menuItemImpl2.getTooltipText())) {
        charSequence = paramCharSequence;
      } else {
        charSequence = this.itemData.getTooltipText();
      }  
    TooltipCompat.setTooltipText((View)this, charSequence);
  }
  
  public boolean showsIcon() {
    return true;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\bottomnavigation\BottomNavigationItemView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */