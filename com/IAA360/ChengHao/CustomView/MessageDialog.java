package com.IAA360.ChengHao.CustomView;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class MessageDialog extends AlertDialog implements View.OnClickListener {
  public ImageView imageView;
  
  public OnClickListener listener;
  
  public TextView textView;
  
  public MessageDialog(Context paramContext) {
    super(paramContext);
  }
  
  public void onClick(View paramView) {
    dismiss();
    if (paramView.getId() == 2131230829) {
      OnClickListener onClickListener = this.listener;
      if (onClickListener != null)
        onClickListener.onClick(paramView); 
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    setContentView(2131427405);
    this.imageView = (ImageView)findViewById(2131231000);
    this.textView = (TextView)findViewById(2131231282);
    findViewById(2131230829).setOnClickListener(this);
  }
  
  public static interface OnClickListener {
    void onClick(View param1View);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\CustomView\MessageDialog.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */