package com.google.android.material.internal;

import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;

public class ToolbarUtils {
  public static ActionMenuItemView getActionMenuItemView(Toolbar paramToolbar, int paramInt) {
    ActionMenuView actionMenuView = getActionMenuView(paramToolbar);
    if (actionMenuView != null)
      for (byte b = 0; b < actionMenuView.getChildCount(); b++) {
        View view = actionMenuView.getChildAt(b);
        if (view instanceof ActionMenuItemView) {
          ActionMenuItemView actionMenuItemView = (ActionMenuItemView)view;
          if (actionMenuItemView.getItemData().getItemId() == paramInt)
            return actionMenuItemView; 
        } 
      }  
    return null;
  }
  
  public static ActionMenuView getActionMenuView(Toolbar paramToolbar) {
    for (byte b = 0; b < paramToolbar.getChildCount(); b++) {
      View view = paramToolbar.getChildAt(b);
      if (view instanceof ActionMenuView)
        return (ActionMenuView)view; 
    } 
    return null;
  }
  
  public static ImageButton getNavigationIconButton(Toolbar paramToolbar) {
    if (paramToolbar.getChildCount() > 0) {
      View view = paramToolbar.getChildAt(0);
      if (view instanceof ImageButton)
        return (ImageButton)view; 
    } 
    return null;
  }
  
  public static View getSecondaryActionMenuItemView(Toolbar paramToolbar) {
    ActionMenuView actionMenuView = getActionMenuView(paramToolbar);
    return (actionMenuView != null && actionMenuView.getChildCount() > 1) ? actionMenuView.getChildAt(0) : null;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\internal\ToolbarUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */