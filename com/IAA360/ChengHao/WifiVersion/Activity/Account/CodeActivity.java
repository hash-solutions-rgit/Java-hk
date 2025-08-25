package com.IAA360.ChengHao.WifiVersion.Activity.Account;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.EditViewLayout;
import com.IAA360.ChengHao.CustomView.TitleBarView;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Dialog.VerifyDialog;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import java.util.Timer;
import java.util.TimerTask;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CodeActivity extends BaseActivity implements View.OnClickListener {
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final CodeActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        if (param1Response.body() != null) {
          param1Call.request().url().toString();
          if (((BackDataModel)param1Response.body()).code == 200) {
            CodeActivity.access$002(CodeActivity.this, 60);
            CodeActivity.this.timer.schedule(new TimerTask() {
                  final CodeActivity.null this$1;
                  
                  public void run() {
                    CodeActivity.this.runOnUiThread(new Runnable() {
                          final CodeActivity.null.null this$2;
                          
                          public void run() {
                            CodeActivity.access$010(CodeActivity.this);
                            if (CodeActivity.this.seconds > 0) {
                              Button button = CodeActivity.this.smsButton;
                              StringBuilder stringBuilder = new StringBuilder();
                              stringBuilder.append(CodeActivity.this.seconds);
                              stringBuilder.append("s");
                              button.setText(stringBuilder.toString());
                            } else {
                              CodeActivity.this.smsButton.setClickable(true);
                              CodeActivity.this.smsButton.setText(2131624177);
                              CodeActivity.null.null.this.cancel();
                            } 
                          }
                        },  );
                  }
                },  0L, 1000L);
          } else {
            CodeActivity.this.smsButton.setClickable(true);
            Toast.makeText((Context)CodeActivity.this, ((BackDataModel)param1Response.body()).message, 1).show();
          } 
        } 
      }
    };
  
  private EditViewLayout phoneEditView;
  
  private int seconds;
  
  private Button smsButton;
  
  private EditViewLayout smsEditView;
  
  private Timer timer;
  
  private int type;
  
  private void initializeAppearance() {
    this.phoneEditView = (EditViewLayout)findViewById(2131230933);
    this.smsEditView = (EditViewLayout)findViewById(2131230935);
    this.smsButton = (Button)findViewById(2131230838);
    this.smsEditView.editText.setInputType(2);
    this.smsButton.setOnClickListener(this);
    findViewById(2131230836).setOnClickListener(this);
    findViewById(2131230829).setOnClickListener(this);
  }
  
  private void initializeDataSource(int paramInt) {
    int i;
    TextView textView = (TextView)findViewById(2131231315);
    Button button = (Button)findViewById(2131230829);
    this.type = paramInt;
    TitleBarView titleBarView = this.titleView;
    int j = 2131624050;
    if (paramInt == 2) {
      i = 2131624131;
    } else {
      i = 2131624050;
    } 
    titleBarView.setRightButtonText(i);
    if (paramInt == 2) {
      i = j;
    } else {
      i = 2131624116;
    } 
    button.setText(i);
    if (paramInt != 2)
      findViewById(2131230836).setVisibility(8); 
    if (paramInt == 1) {
      textView.setText(2131624175);
    } else if (paramInt == 2) {
      textView.setText(2131624179);
    } else if (paramInt == 3) {
      textView.setText(2131624028);
    } 
  }
  
  public void onClick(View paramView) {
    if (paramView.getId() == 2131230836) {
      initializeDataSource(1);
    } else {
      Intent intent;
      final String account = this.phoneEditView.editText.getText().toString();
      JSONObject jSONObject = new JSONObject();
      jSONObject.put("account", Global.getAccountType(str));
      jSONObject.put("type", Integer.valueOf(this.type));
      if (paramView.getId() == 2131230829) {
        String str1 = this.smsEditView.editText.getText().toString();
        if (str1.length() == 6 && str.length() > 0) {
          Class<ResetPasswordActivity> clazz;
          if (this.type == 1) {
            Class<SingUpActivity> clazz1 = SingUpActivity.class;
          } else {
            clazz = ResetPasswordActivity.class;
          } 
          intent = new Intent((Context)this, clazz);
          intent.putExtra("account", Global.getAccountType(this.phoneEditView.editText.getText().toString()));
          intent.putExtra("sms", str1);
          startActivity(intent);
        } else {
          Toast.makeText((Context)this, 2131624180, 1).show();
        } 
      } else if (intent.getId() == 2131230838) {
        if (!str.isEmpty()) {
          if (Global.getAccountType(str).contains("@")) {
            this.smsButton.setClickable(false);
            Body body = new Body();
            body.put("data", str);
            int i = this.type;
            if (i == 1) {
              (NetworkManager.getInstance()).requestApi.regEmailSMS((JSONObject)body, Body.headerLanguage()).enqueue(this.callback);
            } else if (i == 3) {
              (NetworkManager.getInstance()).requestApi.passwordEmailSMS((JSONObject)body, Body.headerLanguage()).enqueue(this.callback);
            } 
          } else {
            (new VerifyDialog((Context)this, new VerifyDialog.VerifyDialogListener() {
                  final CodeActivity this$0;
                  
                  final String val$account;
                  
                  public void onVerifyListener(Body param1Body) {
                    CodeActivity.this.smsButton.setClickable(false);
                    param1Body.add("mobile", Global.getAccountType(account));
                    if (CodeActivity.this.type == 1) {
                      (NetworkManager.getInstance()).requestApi.regPhoneSMS((JSONObject)param1Body, Body.headerLanguage()).enqueue(CodeActivity.this.callback);
                    } else if (CodeActivity.this.type == 3) {
                      (NetworkManager.getInstance()).requestApi.passwordPhoneSMS((JSONObject)param1Body, Body.headerLanguage()).enqueue(CodeActivity.this.callback);
                    } 
                  }
                })).show();
          } 
        } else {
          Toast.makeText((Context)this, 2131624016, 1).show();
        } 
      } 
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427361);
    initializeAppearance();
    initializeDataSource(getIntent().getIntExtra("type", 0));
    this.timer = new Timer();
  }
  
  protected void onDestroy() {
    super.onDestroy();
    this.timer.cancel();
  }
  
  public void rightButtonClick() {
    leftButtonClick();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Account\CodeActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */