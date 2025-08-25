package com.IAA360.ChengHao.WifiVersion.Activity.Account;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.EditViewLayout;
import com.IAA360.ChengHao.CustomView.SelectView;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Activity.Device.HomeActivity;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Model.UserInfoModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends BaseActivity implements View.OnClickListener {
  private EditViewLayout accountView;
  
  private SelectView keepView;
  
  private final Callback<BackDataModel> loginCallback = new Callback<BackDataModel>() {
      final LoginActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        LoginActivity.this.dismissLoading();
        if (param1Response.body() != null && ((BackDataModel)param1Response.body()).code == 200) {
          UserInfoModel.getInstance().setAuthorization((Context)LoginActivity.this, (BackDataModel)param1Response.body());
          SharedPreferences.Editor editor = LoginActivity.this.getSharedPreferences("UserData", 0).edit();
          editor.putString("account", LoginActivity.this.accountView.editText.getText().toString());
          editor.putString("password", LoginActivity.this.passwordView.editText.getText().toString());
          editor.putBoolean("keep", LoginActivity.this.keepView.imageView.isSelected());
          editor.putBoolean("agree", true);
          editor.apply();
          Global.getInstance().removeForActivity(0);
          Intent intent = new Intent((Context)LoginActivity.this, HomeActivity.class);
          LoginActivity.this.startActivity(intent);
        } else if (param1Response.body() != null) {
          Toast.makeText((Context)LoginActivity.this, ((BackDataModel)param1Response.body()).message, 1).show();
        } else {
          Toast.makeText((Context)LoginActivity.this, 2131624129, 1).show();
        } 
      }
    };
  
  private EditViewLayout passwordView;
  
  private void initializeAppearance() {
    this.accountView = (EditViewLayout)findViewById(2131231336);
    this.passwordView = (EditViewLayout)findViewById(2131231338);
    this.keepView = (SelectView)findViewById(2131231019);
    findViewById(2131231044).setOnClickListener(this);
    findViewById(2131230963).setOnClickListener(this);
    findViewById(2131230836).setOnClickListener(this);
  }
  
  private void initializeDataSource() {
    SharedPreferences sharedPreferences = getSharedPreferences("UserData", 0);
    this.keepView.imageView.setSelected(sharedPreferences.getBoolean("keep", false));
    if (this.keepView.imageView.isSelected()) {
      this.accountView.editText.setText(sharedPreferences.getString("account", ""));
      this.passwordView.editText.setText(sharedPreferences.getString("password", ""));
    } 
  }
  
  public void onClick(View paramView) {
    Body body;
    if (paramView.getId() == 2131231044) {
      if (this.accountView.editText.getText().toString().length() > 0 && this.passwordView.editText.getText().toString().length() > 0) {
        showLoading();
        body = new Body();
        body.add("mobile", Global.getAccountType(this.accountView.editText.getText().toString()));
        body.add("password", this.passwordView.editText.getText().toString());
        (NetworkManager.getInstance()).requestApi.userLogin((JSONObject)body, Body.headerLanguage()).enqueue(this.loginCallback);
      } else {
        Toast.makeText((Context)this, 2131624129, 1).show();
      } 
    } else {
      Intent intent;
      if (body.getId() == 2131230963) {
        intent = new Intent((Context)this, CodeActivity.class);
        intent.putExtra("type", 3);
        startActivity(intent);
      } else if (intent.getId() == 2131230836) {
        intent = new Intent((Context)this, CodeActivity.class);
        intent.putExtra("type", 1);
        startActivity(intent);
      } 
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427368);
    initializeAppearance();
    initializeDataSource();
  }
  
  public void rightButtonClick() {
    Intent intent = new Intent((Context)this, CodeActivity.class);
    intent.putExtra("type", 2);
    startActivity(intent);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Account\LoginActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */