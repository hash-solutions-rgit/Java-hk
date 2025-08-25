package com.IAA360.ChengHao.WifiVersion.Activity.Me;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.Other.Global;

public class PolicyActivity extends BaseActivity {
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427376);
    this.titleView.setTitleText(2131624145);
    showLoading();
    WebView webView = (WebView)findViewById(2131231351);
    webView.setWebViewClient(new WebViewClient() {
          final PolicyActivity this$0;
          
          public void onPageFinished(WebView param1WebView, String param1String) {
            super.onPageFinished(param1WebView, param1String);
            PolicyActivity.this.dismissLoading();
          }
        });
    if ((Global.getInstance()).languageModel.fileName.equals("zh")) {
      webView.loadUrl("https://gwapi-1251025085.cos-website.ap-guangzhou.myqcloud.com/gdpr/f96f1e522a6b41aa8699aae77a7d67fa_1_1.html");
    } else {
      webView.loadUrl("https://gwapi-1251025085.cos-website.ap-guangzhou.myqcloud.com/gdpr/2776132a87124c8e9d0d6860bf8410a8_1_2.html");
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Me\PolicyActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */