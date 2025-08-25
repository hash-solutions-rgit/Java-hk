package com.IAA360.ChengHao.WifiVersion.Activity.Me;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.EditViewLayout;
import com.IAA360.ChengHao.CustomView.TitleBarView;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Activity.Account.LoginActivity;
import com.IAA360.ChengHao.WifiVersion.Dialog.VerifyDialog;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Model.UserInfoModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import java.util.Timer;
import java.util.TimerTask;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChangeContactActivity extends BaseActivity implements View.OnClickListener {
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final ChangeContactActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        if (param1Response.body() != null) {
          String str = param1Call.request().url().toString();
          if (((BackDataModel)param1Response.body()).code == 200) {
            if (str.endsWith("message") || str.endsWith("mailResetPwdCode")) {
              ChangeContactActivity.access$002(ChangeContactActivity.this, 60);
              ChangeContactActivity.this.timer.schedule(new TimerTask() {
                    final ChangeContactActivity.null this$1;
                    
                    public void run() {
                      ChangeContactActivity.this.runOnUiThread(new Runnable() {
                            final ChangeContactActivity.null.null this$2;
                            
                            public void run() {
                              ChangeContactActivity.access$010(ChangeContactActivity.this);
                              if (ChangeContactActivity.this.seconds > 0) {
                                Button button = ChangeContactActivity.this.smsButton;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(ChangeContactActivity.this.seconds);
                                stringBuilder.append("s");
                                button.setText(stringBuilder.toString());
                              } else {
                                ChangeContactActivity.this.smsButton.setClickable(true);
                                ChangeContactActivity.this.smsButton.setText(2131624177);
                                ChangeContactActivity.null.null.this.cancel();
                              } 
                            }
                          },  );
                    }
                  },  0L, 1000L);
              return;
            } 
            Global.getInstance().removeForActivity(0);
            ChangeContactActivity.this.startActivity(new Intent((Context)ChangeContactActivity.this, LoginActivity.class));
          } else {
            if (str.endsWith("send"))
              ChangeContactActivity.this.smsButton.setClickable(true); 
            Toast.makeText((Context)ChangeContactActivity.this, ((BackDataModel)param1Response.body()).message, 1).show();
          } 
        } 
      }
    };
  
  private EditText codeEdit;
  
  private boolean phone;
  
  private EditViewLayout phoneEdit;
  
  private int seconds;
  
  private Button smsButton;
  
  private Timer timer;
  
  private void initializeAppearance() {
    this.phoneEdit = (EditViewLayout)findViewById(2131230933);
    this.codeEdit = ((EditViewLayout)findViewById(2131230924)).editText;
    this.smsButton = (Button)findViewById(2131230838);
    this.codeEdit.setInputType(2);
    this.smsButton.setOnClickListener(this);
    findViewById(2131230839).setOnClickListener(this);
  }
  
  private void initializeDatasource() {
    int i;
    this.phone = getIntent().getBooleanExtra("phone", false);
    TitleBarView titleBarView = this.titleView;
    if (this.phone) {
      i = 2131624142;
    } else {
      i = 2131624014;
    } 
    titleBarView.setTitleText(i);
    EditText editText = this.phoneEdit.editText;
    if (this.phone) {
      i = 2131624115;
    } else {
      i = 2131624112;
    } 
    editText.setHint(i);
  }
  
  public void onClick(View paramView) {
    Body body;
    final String phoneText = this.phoneEdit.editText.getText().toString();
    if (paramView.getId() == 2131230838) {
      if (!str.isEmpty()) {
        if (this.phone) {
          (new VerifyDialog((Context)this, new VerifyDialog.VerifyDialogListener() {
                final ChangeContactActivity this$0;
                
                final String val$phoneText;
                
                public void onVerifyListener(Body param1Body) {
                  ChangeContactActivity.this.smsButton.setClickable(false);
                  param1Body.add("mobile", Global.getAccountType(phoneText));
                  (NetworkManager.getInstance()).requestApi.regPhoneSMS((JSONObject)param1Body, Body.headerObject()).enqueue(ChangeContactActivity.this.callback);
                }
              })).show();
        } else {
          this.smsButton.setClickable(false);
          body = new Body();
          body.put("data", str);
          (NetworkManager.getInstance()).requestApi.regEmailSMS((JSONObject)body, Body.headerObject()).enqueue(this.callback);
        } 
      } else {
        int i;
        if (this.phone) {
          i = 2131624205;
        } else {
          i = 2131624204;
        } 
        Toast.makeText((Context)this, i, 1).show();
      } 
    } else if (body.getId() == 2131230839) {
      if (this.codeEdit.getText().toString().length() == 6 && !str.isEmpty()) {
        SharedPreferences sharedPreferences = getSharedPreferences("UserDataSim", 0);
        body = new Body();
        body.add("password", sharedPreferences.getString("password", ""));
        body.add("newCode", this.codeEdit.getText().toString());
        if (this.phone) {
          body.add("oldMobile", Global.getAccountType((UserInfoModel.getInstance()).mobile));
          body.add("newMobile", Global.getAccountType(str));
          (NetworkManager.getInstance()).requestApi.updatePhone((JSONObject)body, Body.headerObject()).enqueue(this.callback);
        } else {
          body.add("oldEmail", (UserInfoModel.getInstance()).email);
          body.add("newEmail", str);
          (NetworkManager.getInstance()).requestApi.updateEmail((JSONObject)body, Body.headerObject()).enqueue(this.callback);
        } 
      } else {
        Toast.makeText((Context)this, 2131624180, 1).show();
      } 
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427360);
    initializeAppearance();
    initializeDatasource();
    this.timer = new Timer();
  }
  
  protected void onDestroy() {
    super.onDestroy();
    this.timer.cancel();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Me\ChangeContactActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */