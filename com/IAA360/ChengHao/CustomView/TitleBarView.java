package com.IAA360.ChengHao.CustomView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.IAA360.ChengHao.Other.Global;

public class TitleBarView extends LinearLayout implements View.OnClickListener {
  private TitleBarButtonClickListener clickListener;
  
  private final FrameLayout leftLayout;
  
  private final ImageView rightImage;
  
  private final TextView rightText;
  
  private final TextView titleText;
  
  public TitleBarView(Context paramContext) {
    super(paramContext);
    LayoutInflater.from(paramContext).inflate(2131427506, (ViewGroup)this);
    this.titleText = (TextView)findViewById(2131231294);
    FrameLayout frameLayout = (FrameLayout)findViewById(2131230819);
    this.leftLayout = frameLayout;
    this.rightImage = (ImageView)findViewById(2131230998);
    this.rightText = (TextView)findViewById(2131231291);
    if ((Global.getInstance()).languageModel.fileName.equals("ar"))
      frameLayout.getChildAt(1).setRotation(180.0F); 
    frameLayout.setOnClickListener(this);
    findViewById(2131230820).setOnClickListener(this);
  }
  
  public void hidLeftButton() {
    this.leftLayout.setVisibility(8);
  }
  
  public void onClick(View paramView) {
    TitleBarButtonClickListener titleBarButtonClickListener;
    if (paramView.getId() == 2131230820) {
      titleBarButtonClickListener = this.clickListener;
      if (titleBarButtonClickListener != null)
        titleBarButtonClickListener.rightButtonClick(); 
    } else if (titleBarButtonClickListener.getId() == 2131230819) {
      titleBarButtonClickListener = this.clickListener;
      if (titleBarButtonClickListener != null)
        titleBarButtonClickListener.leftButtonClick(); 
    } 
  }
  
  public void setClickListener(TitleBarButtonClickListener paramTitleBarButtonClickListener) {
    this.clickListener = paramTitleBarButtonClickListener;
  }
  
  public void setRightButtonText(int paramInt) {
    this.rightText.setText(paramInt);
  }
  
  public void setRightButtonText(String paramString) {
    this.rightText.setText(paramString);
  }
  
  public void setRightImage(int paramInt) {
    this.rightImage.setImageResource(paramInt);
  }
  
  public void setTitleText(int paramInt) {
    this.titleText.setText(paramInt);
  }
  
  public void setTitleText(String paramString) {
    this.titleText.setText(paramString);
  }
  
  public static interface TitleBarButtonClickListener {
    void leftButtonClick();
    
    void rightButtonClick();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\CustomView\TitleBarView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */