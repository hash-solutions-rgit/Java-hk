package com.IAA360.ChengHao.CustomView;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ToggleButton;
import com.IAA360.ChengHao.R;

public class EditViewLayout extends LinearLayout {
  public EditText editText;
  
  public EditViewLayout(Context paramContext) {
    super(paramContext);
  }
  
  public EditViewLayout(Context paramContext, AttributeSet paramAttributeSet) {
    super(paramContext, paramAttributeSet);
    LayoutInflater.from(paramContext).inflate(2131427497, (ViewGroup)this);
    TypedArray typedArray = paramContext.obtainStyledAttributes(paramAttributeSet, R.styleable.CustomAttr);
    ImageView imageView = (ImageView)findViewById(2131231031);
    FrameLayout frameLayout = (FrameLayout)findViewById(2131231028);
    final ToggleButton toggleButton = (ToggleButton)findViewById(2131231162);
    this.editText = (EditText)findViewById(2131230936);
    int j = typedArray.getResourceId(0, 0);
    int i = typedArray.getResourceId(2, 0);
    imageView.setImageResource(j);
    byte b2 = 8;
    if (j != 0) {
      b1 = 0;
    } else {
      b1 = 8;
    } 
    imageView.setVisibility(b1);
    View view = findViewById(2131231035);
    if (j != 0) {
      b1 = 0;
    } else {
      b1 = 8;
    } 
    view.setVisibility(b1);
    view = findViewById(2131231035);
    if (j != 0) {
      b1 = 0;
    } else {
      b1 = 8;
    } 
    view.setVisibility(b1);
    toggleButton.setBackgroundResource(i);
    byte b1 = b2;
    if (i != 0)
      b1 = 0; 
    frameLayout.setVisibility(b1);
    this.editText.setHint(typedArray.getString(1));
    if (typedArray.getBoolean(3, false)) {
      this.editText.setInputType(129);
      toggleButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            final EditViewLayout this$0;
            
            public void onCheckedChanged(CompoundButton param1CompoundButton, boolean param1Boolean) {
              if (param1Boolean) {
                EditViewLayout.this.editText.setInputType(145);
              } else {
                EditViewLayout.this.editText.setInputType(129);
              } 
            }
          });
    } else {
      this.editText.setInputType(1);
    } 
    frameLayout.setOnClickListener(new View.OnClickListener() {
          final EditViewLayout this$0;
          
          final ToggleButton val$toggleButton;
          
          public void onClick(View param1View) {
            ToggleButton toggleButton = toggleButton;
            toggleButton.setChecked(toggleButton.isChecked() ^ true);
          }
        });
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\CustomView\EditViewLayout.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */