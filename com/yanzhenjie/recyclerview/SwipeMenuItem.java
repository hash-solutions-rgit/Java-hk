package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;

public class SwipeMenuItem {
  private Drawable background;
  
  private int height = -2;
  
  private Drawable icon;
  
  private Context mContext;
  
  private int textAppearance;
  
  private Typeface textTypeface;
  
  private String title;
  
  private ColorStateList titleColor;
  
  private int titleSize;
  
  private int weight = 0;
  
  private int width = -2;
  
  public SwipeMenuItem(Context paramContext) {
    this.mContext = paramContext;
  }
  
  public Drawable getBackground() {
    return this.background;
  }
  
  public int getHeight() {
    return this.height;
  }
  
  public Drawable getImage() {
    return this.icon;
  }
  
  public String getText() {
    return this.title;
  }
  
  public int getTextAppearance() {
    return this.textAppearance;
  }
  
  public int getTextSize() {
    return this.titleSize;
  }
  
  public Typeface getTextTypeface() {
    return this.textTypeface;
  }
  
  public ColorStateList getTitleColor() {
    return this.titleColor;
  }
  
  public int getWeight() {
    return this.weight;
  }
  
  public int getWidth() {
    return this.width;
  }
  
  public SwipeMenuItem setBackground(int paramInt) {
    return setBackground(ContextCompat.getDrawable(this.mContext, paramInt));
  }
  
  public SwipeMenuItem setBackground(Drawable paramDrawable) {
    this.background = paramDrawable;
    return this;
  }
  
  public SwipeMenuItem setBackgroundColor(int paramInt) {
    this.background = (Drawable)new ColorDrawable(paramInt);
    return this;
  }
  
  public SwipeMenuItem setBackgroundColorResource(int paramInt) {
    return setBackgroundColor(ContextCompat.getColor(this.mContext, paramInt));
  }
  
  public SwipeMenuItem setHeight(int paramInt) {
    this.height = paramInt;
    return this;
  }
  
  public SwipeMenuItem setImage(int paramInt) {
    return setImage(ContextCompat.getDrawable(this.mContext, paramInt));
  }
  
  public SwipeMenuItem setImage(Drawable paramDrawable) {
    this.icon = paramDrawable;
    return this;
  }
  
  public SwipeMenuItem setText(int paramInt) {
    return setText(this.mContext.getString(paramInt));
  }
  
  public SwipeMenuItem setText(String paramString) {
    this.title = paramString;
    return this;
  }
  
  public SwipeMenuItem setTextAppearance(int paramInt) {
    this.textAppearance = paramInt;
    return this;
  }
  
  public SwipeMenuItem setTextColor(int paramInt) {
    this.titleColor = ColorStateList.valueOf(paramInt);
    return this;
  }
  
  public SwipeMenuItem setTextColorResource(int paramInt) {
    return setTextColor(ContextCompat.getColor(this.mContext, paramInt));
  }
  
  public SwipeMenuItem setTextSize(int paramInt) {
    this.titleSize = paramInt;
    return this;
  }
  
  public SwipeMenuItem setTextTypeface(Typeface paramTypeface) {
    this.textTypeface = paramTypeface;
    return this;
  }
  
  public SwipeMenuItem setWeight(int paramInt) {
    this.weight = paramInt;
    return this;
  }
  
  public SwipeMenuItem setWidth(int paramInt) {
    this.width = paramInt;
    return this;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\yanzhenjie\recyclerview\SwipeMenuItem.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */