package com.IAA360.ChengHao.WifiVersion.Activity.Me;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.IAA360.ChengHao.Activity.StartActivity;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.MessageDialog;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Activity.Account.LoginActivity;
import com.IAA360.ChengHao.WifiVersion.Adapter.LanguageAdapter;
import com.IAA360.ChengHao.WifiVersion.Model.LanguageModel;

public class LanguageActivity extends BaseActivity {
  private LanguageAdapter adapter;
  
  private void initializeAppearance() {
    this.titleView.setTitleText(2131623987);
    this.adapter = new LanguageAdapter((Context)this);
    ListView listView = (ListView)findViewById(2131231041);
    listView.setAdapter((ListAdapter)this.adapter);
    listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
          final LanguageActivity this$0;
          
          public void onItemClick(AdapterView<?> param1AdapterView, View param1View, final int position, long param1Long) {
            MessageDialog messageDialog = new MessageDialog((Context)LanguageActivity.this);
            messageDialog.show();
            messageDialog.imageView.setImageResource(2131165306);
            messageDialog.textView.setText(2131623995);
            messageDialog.listener = new MessageDialog.OnClickListener() {
                final LanguageActivity.null this$1;
                
                final int val$position;
                
                public void onClick(View param2View) {
                  SharedPreferences.Editor editor = LanguageActivity.this.getSharedPreferences("appData", 0).edit();
                  editor.putString("language", ((LanguageModel)LanguageActivity.this.adapter.dataSourceList.get(position)).fileName);
                  editor.putString("country", ((LanguageModel)LanguageActivity.this.adapter.dataSourceList.get(position)).country);
                  editor.apply();
                  (Global.getInstance()).languageModel = LanguageActivity.this.adapter.dataSourceList.get(position);
                  boolean bool = LanguageActivity.this.getIntent().getBooleanExtra("start", false);
                  Global.getInstance().removeForActivity(0);
                  if (bool) {
                    (Global.getInstance()).version = 0;
                    LanguageActivity.this.startActivity(new Intent((Context)LanguageActivity.this, StartActivity.class));
                  } else {
                    LanguageActivity.this.startActivity(new Intent((Context)LanguageActivity.this, LoginActivity.class));
                  } 
                }
              };
          }
        });
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427367);
    initializeAppearance();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Me\LanguageActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */