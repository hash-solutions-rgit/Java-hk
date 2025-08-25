package com.IAA360.ChengHao.WifiVersion.Activity.Me;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.MessageDialog;

public class FeedbackActivity extends BaseActivity {
  private void initializeAppearance() {
    this.titleView.setTitleText(2131624025);
    final EditText editText = (EditText)findViewById(2131230921);
    editText.addTextChangedListener(new TextWatcher() {
          final FeedbackActivity this$0;
          
          final TextView val$textView;
          
          public void afterTextChanged(Editable param1Editable) {
            TextView textView = textView;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(param1Editable.length());
            stringBuilder.append("/");
            textView.setText(stringBuilder.toString());
          }
          
          public void beforeTextChanged(CharSequence param1CharSequence, int param1Int1, int param1Int2, int param1Int3) {}
          
          public void onTextChanged(CharSequence param1CharSequence, int param1Int1, int param1Int2, int param1Int3) {}
        });
    findViewById(2131230839).setOnClickListener(new View.OnClickListener() {
          final FeedbackActivity this$0;
          
          final EditText val$editText;
          
          public void onClick(View param1View) {
            if (!editText.getText().toString().isEmpty()) {
              MessageDialog messageDialog = new MessageDialog((Context)FeedbackActivity.this);
              messageDialog.show();
              messageDialog.setCancelable(false);
              messageDialog.imageView.setImageResource(2131165383);
              messageDialog.textView.setText(2131624187);
              messageDialog.listener = new MessageDialog.OnClickListener() {
                  final FeedbackActivity.null this$1;
                  
                  public void onClick(View param2View) {
                    FeedbackActivity.this.leftButtonClick();
                  }
                };
            } 
          }
        });
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427364);
    initializeAppearance();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Me\FeedbackActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */