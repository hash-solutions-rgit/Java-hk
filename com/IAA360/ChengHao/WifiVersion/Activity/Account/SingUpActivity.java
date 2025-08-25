package com.IAA360.ChengHao.WifiVersion.Activity.Account;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.EditViewLayout;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Activity.Device.HomeActivity;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Model.UserInfoModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import java.util.regex.Pattern;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SingUpActivity extends BaseActivity implements View.OnClickListener {
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final SingUpActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        if (param1Response.body() != null)
          if (((BackDataModel)param1Response.body()).code == 200) {
            Body body;
            String str = param1Call.request().url().toString();
            if (str.endsWith("register")) {
              body = new Body();
              body.add("mobile", SingUpActivity.this.getIntent().getStringExtra("account"));
              body.add("password", SingUpActivity.this.passwordView.editText.getText().toString());
              (NetworkManager.getInstance()).requestApi.userLogin((JSONObject)body, Body.headerLanguage()).enqueue(SingUpActivity.this.callback);
            } else if (body.endsWith("login")) {
              UserInfoModel.getInstance().setAuthorization((Context)SingUpActivity.this, (BackDataModel)param1Response.body());
              SharedPreferences.Editor editor = SingUpActivity.this.getSharedPreferences("UserData", 0).edit();
              editor.putString("account", SingUpActivity.this.getIntent().getStringExtra("account"));
              editor.putString("password", SingUpActivity.this.passwordView.editText.getText().toString());
              editor.apply();
              Global.getInstance().removeForActivity(0);
              Intent intent = new Intent((Context)SingUpActivity.this, HomeActivity.class);
              SingUpActivity.this.startActivity(intent);
            } 
          } else {
            SingUpActivity.this.dismissLoading();
            Toast.makeText((Context)SingUpActivity.this, ((BackDataModel)param1Response.body()).message, 1).show();
          }  
      }
    };
  
  private EditViewLayout confirmPasswordView;
  
  private EditViewLayout nameView;
  
  private EditViewLayout passwordView;
  
  private void initializeAppearance() {
    this.nameView = (EditViewLayout)findViewById(2131231337);
    this.passwordView = (EditViewLayout)findViewById(2131231132);
    this.confirmPasswordView = (EditViewLayout)findViewById(2131230867);
    findViewById(2131230839).setOnClickListener(this);
  }
  
  private void initializeDataSource() {
    this.titleView.setRightButtonText(2131624050);
  }
  
  public void onClick(View paramView) {
    if (paramView.getId() == 2131230839) {
      String str = this.nameView.editText.getText().toString();
      if (str.length() > 3 && str.length() < 17) {
        if (Pattern.compile("^[a-zA-Z][a-zA-Z0-9_]{3,15}$").matcher(this.nameView.editText.getText().toString()).find()) {
          String str1 = this.passwordView.editText.getText().toString();
          if (str1.length() > 5 && str1.length() < 17) {
            if (str1.equals(this.confirmPasswordView.editText.getText().toString())) {
              showLoading();
              String str3 = getIntent().getStringExtra("account");
              Body body = new Body();
              boolean bool = NetworkManager.MAIN_HOST().equals(NetworkManager.europeHost);
              String str2 = "mobile";
              if (bool) {
                if (str3.contains("@"))
                  str2 = "email"; 
                body.add(str2, str3);
              } else {
                body.add("mobile", str3);
              } 
              body.add("name", str);
              body.add("password", str1);
              body.add("message", getIntent().getStringExtra("sms"));
              (NetworkManager.getInstance()).requestApi.userReg((JSONObject)body, Body.headerLanguage()).enqueue(this.callback);
            } else {
              Toast.makeText((Context)this, 2131624118, 1).show();
            } 
          } else {
            Toast.makeText((Context)this, 2131624130, 1).show();
          } 
        } else {
          Toast.makeText((Context)this, 2131624111, 1).show();
        } 
      } else {
        Toast.makeText((Context)this, 2131624110, 1).show();
      } 
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427381);
    initializeAppearance();
    initializeDataSource();
  }
  
  public void rightButtonClick() {
    Global.getInstance().removeForActivity(1);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Account\SingUpActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */