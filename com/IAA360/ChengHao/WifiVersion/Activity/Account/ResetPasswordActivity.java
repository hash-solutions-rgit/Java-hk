package com.IAA360.ChengHao.WifiVersion.Activity.Account;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.EditViewLayout;
import com.IAA360.ChengHao.CustomView.MessageDialog;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ResetPasswordActivity extends BaseActivity implements View.OnClickListener {
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final ResetPasswordActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        int i;
        int j;
        if (param1Response.body() != null && ((BackDataModel)param1Response.body()).code == 200) {
          i = 1;
        } else {
          i = 0;
        } 
        MessageDialog messageDialog = new MessageDialog((Context)ResetPasswordActivity.this);
        messageDialog.show();
        messageDialog.setCancelable(false);
        ImageView imageView = messageDialog.imageView;
        if (i) {
          j = 2131165383;
        } else {
          j = 2131165382;
        } 
        imageView.setImageResource(j);
        TextView textView = messageDialog.textView;
        if (i) {
          i = 2131624012;
        } else {
          i = 2131624024;
        } 
        textView.setText(i);
        messageDialog.listener = new MessageDialog.OnClickListener() {
            final ResetPasswordActivity.null this$1;
            
            public void onClick(View param2View) {
              Global.getInstance().removeForActivity(1);
            }
          };
      }
    };
  
  private EditViewLayout confirmPasswordView;
  
  private EditViewLayout passwordView;
  
  private void initializeAppearance() {
    this.passwordView = (EditViewLayout)findViewById(2131231132);
    this.confirmPasswordView = (EditViewLayout)findViewById(2131230867);
    findViewById(2131230839).setOnClickListener(this);
  }
  
  private void initializeDataSource() {
    this.titleView.setRightButtonText(2131624050);
  }
  
  public void onClick(View paramView) {
    if (paramView.getId() == 2131230839) {
      String str = this.passwordView.editText.getText().toString();
      if (str.length() > 5 && str.length() < 17) {
        if (str.equals(this.confirmPasswordView.editText.getText().toString())) {
          Body body = new Body();
          body.add("mobile", getIntent().getStringExtra("account"));
          body.add("message", getIntent().getStringExtra("sms"));
          body.add("newPassword", str);
          (NetworkManager.getInstance()).requestApi.forgetPassword((JSONObject)body, Body.headerLanguage()).enqueue(this.callback);
        } else {
          Toast.makeText((Context)this, 2131624118, 1).show();
        } 
      } else {
        Toast.makeText((Context)this, 2131624130, 1).show();
      } 
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427377);
    initializeAppearance();
    initializeDataSource();
  }
  
  public void rightButtonClick() {
    Global.getInstance().removeForActivity(1);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Account\ResetPasswordActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */