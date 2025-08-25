package com.IAA360.ChengHao.CustomView;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.IAA360.ChengHao.R;

public class SelectView extends LinearLayout {
  public ImageView imageView;
  
  public SelectView(Context paramContext) {
    super(paramContext);
  }
  
  public SelectView(Context paramContext, AttributeSet paramAttributeSet) {
    super(paramContext, paramAttributeSet);
    TypedArray typedArray = paramContext.obtainStyledAttributes(paramAttributeSet, R.styleable.CustomAttr);
    LayoutInflater.from(paramContext).inflate(2131427505, (ViewGroup)this);
    this.imageView = (ImageView)findViewById(2131231198);
    TextView textView = (TextView)findViewById(2131231295);
    textView.setTextSize(typedArray.getInt(4, 16));
    textView.setText(typedArray.getString(1));
    setOnClickListener(new View.OnClickListener() {
          final SelectView this$0;
          
          public void onClick(View param1View) {
            SelectView.this.imageView.setSelected(SelectView.this.imageView.isSelected() ^ true);
          }
        });
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\CustomView\SelectView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */