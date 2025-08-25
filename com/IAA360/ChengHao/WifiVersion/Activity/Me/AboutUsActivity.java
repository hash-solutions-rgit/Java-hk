package com.IAA360.ChengHao.WifiVersion.Activity.Me;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.Other.Global;

public class AboutUsActivity extends BaseActivity {
  private void initializeAppearance() {
    this.titleView.setTitleText(2131623964);
    LinearLayout linearLayout2 = (LinearLayout)findViewById(2131231347);
    LinearLayout linearLayout1 = (LinearLayout)findViewById(2131231348);
    TextView textView2 = (TextView)linearLayout2.findViewById(2131231294);
    TextView textView1 = (TextView)linearLayout1.findViewById(2131231294);
    TextView textView3 = (TextView)linearLayout1.findViewById(2131231295);
    textView2.setText(2131624145);
    textView1.setText(2131624198);
    textView3.setText(Global.getAppVersion((Context)this));
    linearLayout1.findViewById(2131230999).setVisibility(8);
    linearLayout2.setOnClickListener(new View.OnClickListener() {
          final AboutUsActivity this$0;
          
          public void onClick(View param1View) {
            Intent intent = new Intent((Context)AboutUsActivity.this, PolicyActivity.class);
            AboutUsActivity.this.startActivity(intent);
          }
        });
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427356);
    initializeAppearance();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Me\AboutUsActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */