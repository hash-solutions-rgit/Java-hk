package com.IAA360.ChengHao.WifiVersion.Activity.Me;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Activity.Account.LoginActivity;
import com.IAA360.ChengHao.WifiVersion.Adapter.PersonalAdapter;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Model.UserInfoModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PersonalActivity extends BaseActivity {
  private TextView nickNameText;
  
  private ImageView photoImageView;
  
  private void initializeAppearance() {
    this.nickNameText = (TextView)findViewById(2131231285);
    this.photoImageView = (ImageView)findViewById(2131230997);
    final PersonalAdapter adapter = new PersonalAdapter((Context)this);
    ListView listView = (ListView)findViewById(2131231065);
    listView.setAdapter((ListAdapter)personalAdapter);
    listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
          final PersonalActivity this$0;
          
          final PersonalAdapter val$adapter;
          
          public void onItemClick(AdapterView<?> param1AdapterView, View param1View, int param1Int, long param1Long) {
            if (((PersonalAdapter.PersonalModel)adapter.dataSourceList.get(param1Int)).aClass != null) {
              Intent intent = new Intent((Context)PersonalActivity.this, ((PersonalAdapter.PersonalModel)adapter.dataSourceList.get(param1Int)).aClass);
              PersonalActivity.this.startActivity(intent);
            } else {
              SharedPreferences.Editor editor = PersonalActivity.this.getSharedPreferences("UserData", 0).edit();
              editor.remove("authorization");
              editor.apply();
              Global.getInstance().removeForActivity(0);
              PersonalActivity.this.startActivity(new Intent((Context)PersonalActivity.this, LoginActivity.class));
            } 
          }
        });
  }
  
  private void initializeDataSource() {
    this.titleView.setTitleText(2131624108);
    JSONObject jSONObject = new JSONObject();
    jSONObject.put("data", Integer.valueOf((UserInfoModel.getInstance()).sysUserId));
    (NetworkManager.getInstance()).requestApi.userInfo(jSONObject, Body.headerObject()).enqueue(new Callback<BackDataModel>() {
          final PersonalActivity this$0;
          
          public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
          
          public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onResponse: ");
            stringBuilder.append(((BackDataModel)param1Response.body()).getJSONString());
            Log.d("HQW", stringBuilder.toString());
            if (param1Response.body() != null && ((BackDataModel)param1Response.body()).code == 200) {
              UserInfoModel.getInstance().initData(((BackDataModel)param1Response.body()).getJSONString());
              RequestOptions requestOptions = (RequestOptions)(new RequestOptions()).placeholder(2131165381);
              ((RequestBuilder)Glide.with((FragmentActivity)PersonalActivity.this).load((UserInfoModel.getInstance()).headPic).apply((BaseRequestOptions)requestOptions).circleCrop()).into(PersonalActivity.this.photoImageView);
              PersonalActivity.this.nickNameText.setText((UserInfoModel.getInstance()).nickName);
            } 
          }
        });
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427374);
    initializeAppearance();
    initializeDataSource();
  }
  
  protected void onResume() {
    super.onResume();
    RequestOptions requestOptions = (RequestOptions)(new RequestOptions()).placeholder(2131165381);
    ((RequestBuilder)Glide.with((FragmentActivity)this).load((UserInfoModel.getInstance()).headPic).apply((BaseRequestOptions)requestOptions).circleCrop()).into(this.photoImageView);
    this.nickNameText.setText((UserInfoModel.getInstance()).nickName);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Me\PersonalActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */