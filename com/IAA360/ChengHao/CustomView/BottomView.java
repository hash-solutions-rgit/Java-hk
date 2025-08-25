package com.IAA360.ChengHao.CustomView;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

public class BottomView extends LinearLayout {
  private final Context context;
  
  public BottomView(Context paramContext, AttributeSet paramAttributeSet) {
    super(paramContext, paramAttributeSet);
    this.context = paramContext;
    initializeAppearance();
  }
  
  private void initializeAppearance() {
    setGravity(1);
    setOrientation(1);
    float f2 = (this.context.getResources().getDisplayMetrics()).density;
    Button button = new Button(this.context);
    button.setTextSize(16.0F);
    button.setTextColor(-1);
    button.setText("Shop for product");
    button.setAllCaps(false);
    button.setBackgroundColor(-16777216);
    button.setOnClickListener(new View.OnClickListener() {
          final BottomView this$0;
          
          public void onClick(View param1View) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://hauskorper.co.uk"));
            BottomView.this.context.startActivity(intent);
          }
        });
    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.round(44.0F * f2));
    float f1 = 40.0F * f2;
    layoutParams.setMargins(Math.round(f1), 0, Math.round(f1), Math.round(f2 * 10.0F));
    addView((View)button, (ViewGroup.LayoutParams)layoutParams);
    ImageView imageView = new ImageView(this.context);
    imageView.setImageResource(2131165320);
    addView((View)imageView, new ViewGroup.LayoutParams(-2, -2));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\CustomView\BottomView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */