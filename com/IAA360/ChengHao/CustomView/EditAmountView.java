package com.IAA360.ChengHao.CustomView;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.IAA360.ChengHao.R;

public class EditAmountView extends LinearLayout {
  private final EditText amountEdit;
  
  private final TextView amountText;
  
  private boolean maxLimit;
  
  public EditAmountView(Context paramContext, AttributeSet paramAttributeSet) {
    super(paramContext, paramAttributeSet);
    LayoutInflater.from(paramContext).inflate(2131427495, (ViewGroup)this);
    TypedArray typedArray = paramContext.obtainStyledAttributes(paramAttributeSet, R.styleable.AmountAttr);
    TextView textView2 = (TextView)findViewById(2131231294);
    TextView textView1 = (TextView)findViewById(2131231283);
    this.amountEdit = (EditText)findViewById(2131230922);
    this.amountText = (TextView)findViewById(2131231265);
    textView2.setText(typedArray.getString(1));
    textView1.setText(typedArray.getString(2));
    setEditState(typedArray.getBoolean(0, false));
  }
  
  public String getAmount() {
    return this.amountEdit.getText().toString();
  }
  
  public void maxValueLimit(final int number) {
    if (!this.maxLimit && number > 0) {
      this.maxLimit = true;
      this.amountEdit.setInputType(2);
      this.amountEdit.addTextChangedListener(new TextWatcher() {
            final EditAmountView this$0;
            
            final int val$number;
            
            public void afterTextChanged(Editable param1Editable) {
              if (!param1Editable.toString().isEmpty()) {
                int i = Integer.parseInt(param1Editable.toString());
                int j = number;
                if (i > j) {
                  String str = String.valueOf(j);
                  EditAmountView.this.amountEdit.setText(str);
                  EditAmountView.this.amountEdit.setSelection(str.length());
                } 
              } 
            }
            
            public void beforeTextChanged(CharSequence param1CharSequence, int param1Int1, int param1Int2, int param1Int3) {}
            
            public void onTextChanged(CharSequence param1CharSequence, int param1Int1, int param1Int2, int param1Int3) {}
          });
    } 
  }
  
  public void pointLimit() {
    this.amountEdit.setInputType(8194);
    this.amountEdit.addTextChangedListener(new TextWatcher() {
          final EditAmountView this$0;
          
          public void afterTextChanged(Editable param1Editable) {
            int i = EditAmountView.this.getAmount().indexOf(".");
            if (i == 0) {
              EditAmountView.this.amountEdit.setText("0.");
              EditAmountView.this.amountEdit.setSelection(2);
            } else if (EditAmountView.this.getAmount().length() - i > 3) {
              String str = EditAmountView.this.getAmount().substring(0, i + 3);
              EditAmountView.this.amountEdit.setText(str);
              EditAmountView.this.amountEdit.setSelection(str.length());
            } 
          }
          
          public void beforeTextChanged(CharSequence param1CharSequence, int param1Int1, int param1Int2, int param1Int3) {}
          
          public void onTextChanged(CharSequence param1CharSequence, int param1Int1, int param1Int2, int param1Int3) {}
        });
  }
  
  public void setAmount(String paramString) {
    this.amountText.setText(paramString);
    this.amountEdit.setText(paramString);
  }
  
  public void setEditState(boolean paramBoolean) {
    TextView textView = this.amountText;
    byte b2 = 8;
    if (paramBoolean) {
      b1 = 8;
    } else {
      b1 = 0;
    } 
    textView.setVisibility(b1);
    EditText editText = this.amountEdit;
    byte b1 = b2;
    if (paramBoolean)
      b1 = 0; 
    editText.setVisibility(b1);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\CustomView\EditAmountView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */