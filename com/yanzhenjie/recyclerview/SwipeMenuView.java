package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SwipeMenuView extends LinearLayout implements View.OnClickListener {
  private OnItemMenuClickListener mItemClickListener;
  
  private RecyclerView.ViewHolder mViewHolder;
  
  public SwipeMenuView(Context paramContext) {
    this(paramContext, (AttributeSet)null);
  }
  
  public SwipeMenuView(Context paramContext, AttributeSet paramAttributeSet) {
    this(paramContext, paramAttributeSet, 0);
  }
  
  public SwipeMenuView(Context paramContext, AttributeSet paramAttributeSet, int paramInt) {
    super(paramContext, paramAttributeSet, paramInt);
    setGravity(16);
  }
  
  private ImageView createIcon(SwipeMenuItem paramSwipeMenuItem) {
    ImageView imageView = new ImageView(getContext());
    imageView.setImageDrawable(paramSwipeMenuItem.getImage());
    return imageView;
  }
  
  private TextView createTitle(SwipeMenuItem paramSwipeMenuItem) {
    TextView textView = new TextView(getContext());
    textView.setText(paramSwipeMenuItem.getText());
    textView.setGravity(17);
    int i = paramSwipeMenuItem.getTextSize();
    if (i > 0)
      textView.setTextSize(2, i); 
    ColorStateList colorStateList = paramSwipeMenuItem.getTitleColor();
    if (colorStateList != null)
      textView.setTextColor(colorStateList); 
    i = paramSwipeMenuItem.getTextAppearance();
    if (i != 0)
      TextViewCompat.setTextAppearance(textView, i); 
    Typeface typeface = paramSwipeMenuItem.getTextTypeface();
    if (typeface != null)
      textView.setTypeface(typeface); 
    return textView;
  }
  
  public void createMenu(RecyclerView.ViewHolder paramViewHolder, SwipeMenu paramSwipeMenu, Controller paramController, int paramInt, OnItemMenuClickListener paramOnItemMenuClickListener) {
    removeAllViews();
    this.mViewHolder = paramViewHolder;
    this.mItemClickListener = paramOnItemMenuClickListener;
    List<SwipeMenuItem> list = paramSwipeMenu.getMenuItems();
    for (byte b = 0; b < list.size(); b++) {
      SwipeMenuItem swipeMenuItem = list.get(b);
      LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(swipeMenuItem.getWidth(), swipeMenuItem.getHeight());
      layoutParams.weight = swipeMenuItem.getWeight();
      LinearLayout linearLayout = new LinearLayout(getContext());
      linearLayout.setId(b);
      linearLayout.setGravity(17);
      linearLayout.setOrientation(1);
      linearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
      ViewCompat.setBackground((View)linearLayout, swipeMenuItem.getBackground());
      linearLayout.setOnClickListener(this);
      addView((View)linearLayout);
      linearLayout.setTag(new SwipeMenuBridge(paramController, paramInt, b));
      if (swipeMenuItem.getImage() != null)
        linearLayout.addView((View)createIcon(swipeMenuItem)); 
      if (!TextUtils.isEmpty(swipeMenuItem.getText()))
        linearLayout.addView((View)createTitle(swipeMenuItem)); 
    } 
  }
  
  public void onClick(View paramView) {
    OnItemMenuClickListener onItemMenuClickListener = this.mItemClickListener;
    if (onItemMenuClickListener != null)
      onItemMenuClickListener.onItemClick((SwipeMenuBridge)paramView.getTag(), this.mViewHolder.getAdapterPosition()); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\SwipeMenuView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */