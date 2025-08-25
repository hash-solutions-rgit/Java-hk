package com.IAA360.ChengHao.WifiVersion.Activity.Me;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.EditViewLayout;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Activity.Account.LoginActivity;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginPasswordActivity extends BaseActivity implements View.OnClickListener {
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final LoginPasswordActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        if (param1Response.body() != null && ((BackDataModel)param1Response.body()).code == 200) {
          SharedPreferences.Editor editor = LoginPasswordActivity.this.getSharedPreferences("UserData", 0).edit();
          editor.remove("authorization");
          editor.apply();
          Global.getInstance().removeForActivity(0);
          LoginPasswordActivity.this.startActivity(new Intent((Context)LoginPasswordActivity.this, LoginActivity.class));
        } else {
          String str;
          LoginPasswordActivity loginPasswordActivity = LoginPasswordActivity.this;
          if (param1Response.body() != null) {
            str = ((BackDataModel)param1Response.body()).message;
          } else {
            str = LoginPasswordActivity.this.getString(2131624123);
          } 
          Toast.makeText((Context)loginPasswordActivity, str, 1).show();
        } 
      }
    };
  
  private EditText confirmPasswordEdit;
  
  private EditText newPasswordEdit;
  
  private EditText passwordEdit;
  
  private void initializeAppearance() {
    this.passwordEdit = ((EditViewLayout)findViewById(2131230932)).editText;
    this.newPasswordEdit = ((EditViewLayout)findViewById(2131230930)).editText;
    this.confirmPasswordEdit = ((EditViewLayout)findViewById(2131230925)).editText;
    findViewById(2131230839).setOnClickListener(this);
  }
  
  public void onClick(View paramView) {
    if (paramView.getId() == 2131230839) {
      String str1 = this.passwordEdit.getText().toString();
      String str2 = this.newPasswordEdit.getText().toString();
      String str3 = this.confirmPasswordEdit.getText().toString();
      if (str2.length() > 5 && str2.length() < 17) {
        if (str1.length() > 5 && str1.length() < 17) {
          if (!str1.equals(str2)) {
            if (str2.equals(str3)) {
              Body body = new Body();
              body.add("oldPassword", str1);
              body.add("newPassword", str2);
              (NetworkManager.getInstance()).requestApi.updatePasswordSIM((JSONObject)body, Body.headerObject()).enqueue(this.callback);
            } else {
              Toast.makeText((Context)this, 2131624118, 1).show();
            } 
          } else {
            Toast.makeText((Context)this, 2131624134, 1).show();
          } 
        } else {
          Toast.makeText((Context)this, 2131624123, 1).show();
        } 
      } else {
        Toast.makeText((Context)this, 2131624130, 1).show();
      } 
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427369);
    this.titleView.setTitleText(2131623988);
    initializeAppearance();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Me\LoginPasswordActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */