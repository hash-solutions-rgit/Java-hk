package com.IAA360.ChengHao.WifiVersion.Activity.Me;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Model.UserInfoModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NicknameActivity extends BaseActivity implements View.OnClickListener {
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final NicknameActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        if (param1Response.body() != null)
          if (((BackDataModel)param1Response.body()).code == 200) {
            (UserInfoModel.getInstance()).nickName = NicknameActivity.this.nicknameEdit.getText().toString();
            NicknameActivity.this.leftButtonClick();
          } else {
            Toast.makeText((Context)NicknameActivity.this, ((BackDataModel)param1Response.body()).message, 1).show();
          }  
      }
    };
  
  private EditText nicknameEdit;
  
  private void initializeAppearance() {
    this.nicknameEdit = (EditText)findViewById(2131230931);
    findViewById(2131230829).setOnClickListener(this);
  }
  
  private void initializeDataSource() {
    this.titleView.setTitleText(2131624117);
    if (!(UserInfoModel.getInstance()).nickName.isEmpty())
      this.nicknameEdit.setText((UserInfoModel.getInstance()).nickName); 
  }
  
  public void onClick(View paramView) {
    if (paramView.getId() == 2131230829) {
      String str = this.nicknameEdit.getText().toString();
      if (!str.isEmpty()) {
        Body body = new Body();
        body.add("nickname", str);
        (NetworkManager.getInstance()).requestApi.updateNickNameSIM((JSONObject)body, Body.headerObject()).enqueue(this.callback);
      } else {
        Toast.makeText((Context)this, 2131624040, 1).show();
      } 
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427372);
    initializeAppearance();
    initializeDataSource();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Me\NicknameActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */