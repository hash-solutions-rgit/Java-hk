package com.IAA360.ChengHao.WifiVersion.Activity.Me;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.MessageDialog;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Activity.Account.LoginActivity;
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

public class MeInfoActivity extends BaseActivity implements View.OnClickListener {
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final MeInfoActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        if (param1Response.body() != null)
          if (((BackDataModel)param1Response.body()).code == 200) {
            SharedPreferences.Editor editor = MeInfoActivity.this.getSharedPreferences("UserData", 0).edit();
            editor.remove("authorization");
            editor.remove("agree");
            editor.remove("keep");
            editor.remove("account");
            editor.remove("password");
            editor.apply();
            Global.getInstance().removeForActivity(0);
            MeInfoActivity.this.startActivity(new Intent((Context)MeInfoActivity.this, LoginActivity.class));
          } else {
            Toast.makeText((Context)MeInfoActivity.this, ((BackDataModel)param1Response.body()).message, 1).show();
          }  
      }
    };
  
  private TextView emailText;
  
  private TextView nickNameText;
  
  private TextView phoneText;
  
  private ImageView photoImageView;
  
  private void initializeAppearance() {
    this.titleView.setTitleText(2131624148);
    LinearLayout linearLayout5 = (LinearLayout)findViewById(2131231346);
    LinearLayout linearLayout3 = (LinearLayout)findViewById(2131231342);
    LinearLayout linearLayout4 = (LinearLayout)findViewById(2131231341);
    LinearLayout linearLayout1 = (LinearLayout)findViewById(2131231340);
    LinearLayout linearLayout2 = (LinearLayout)findViewById(2131231345);
    TextView textView2 = (TextView)linearLayout5.findViewById(2131231294);
    TextView textView3 = (TextView)linearLayout3.findViewById(2131231294);
    TextView textView4 = (TextView)linearLayout4.findViewById(2131231294);
    TextView textView5 = (TextView)linearLayout1.findViewById(2131231294);
    TextView textView1 = (TextView)linearLayout2.findViewById(2131231294);
    textView2.setText(2131624144);
    textView3.setText(2131624117);
    textView4.setText(2131624142);
    textView5.setText(2131624014);
    textView1.setText(2131624052);
    this.photoImageView = (ImageView)linearLayout5.findViewById(2131230997);
    this.nickNameText = (TextView)linearLayout3.findViewById(2131231295);
    this.phoneText = (TextView)linearLayout4.findViewById(2131231295);
    this.emailText = (TextView)linearLayout1.findViewById(2131231295);
    this.photoImageView.setVisibility(0);
    linearLayout5.setOnClickListener(this);
    linearLayout3.setOnClickListener(this);
    linearLayout4.setOnClickListener(this);
    linearLayout1.setOnClickListener(this);
    linearLayout2.setOnClickListener(this);
    findViewById(2131230833).setOnClickListener(this);
    if ((UserInfoModel.getInstance()).mobile.isEmpty())
      linearLayout4.setVisibility(8); 
    if ((UserInfoModel.getInstance()).email.isEmpty())
      linearLayout1.setVisibility(8); 
    if ((Global.getInstance()).languageModel.fileName.equals("ar")) {
      linearLayout5.findViewById(2131230999).setRotation(180.0F);
      linearLayout3.findViewById(2131230999).setRotation(180.0F);
      linearLayout4.findViewById(2131230999).setRotation(180.0F);
      linearLayout1.findViewById(2131230999).setRotation(180.0F);
      linearLayout2.findViewById(2131230999).setRotation(180.0F);
    } 
  }
  
  private void initializeDataSource() {
    UserInfoModel userInfoModel = UserInfoModel.getInstance();
    this.nickNameText.setText(userInfoModel.nickName);
    this.phoneText.setText(userInfoModel.mobile);
    this.emailText.setText(userInfoModel.email);
    RequestOptions requestOptions = (RequestOptions)(new RequestOptions()).placeholder(2131165381);
    ((RequestBuilder)Glide.with((FragmentActivity)this).load(userInfoModel.headPic).apply((BaseRequestOptions)requestOptions).circleCrop()).into(this.photoImageView);
  }
  
  public void onClick(View paramView) {
    if (paramView.getId() == 2131231346) {
      startActivity(new Intent((Context)this, PhotoActivity.class));
    } else if (paramView.getId() == 2131231342) {
      startActivity(new Intent((Context)this, NicknameActivity.class));
    } else {
      if (paramView.getId() == 2131231341 || paramView.getId() == 2131231340) {
        boolean bool;
        Intent intent = new Intent((Context)this, ChangeContactActivity.class);
        if (paramView.getId() == 2131231341) {
          bool = true;
        } else {
          bool = false;
        } 
        intent.putExtra("phone", bool);
        startActivity(intent);
        return;
      } 
      if (paramView.getId() == 2131231345) {
        startActivity(new Intent((Context)this, LoginPasswordActivity.class));
      } else if (paramView.getId() == 2131230833) {
        MessageDialog messageDialog = new MessageDialog((Context)this);
        messageDialog.show();
        messageDialog.imageView.setImageResource(2131165382);
        messageDialog.textView.setText(2131624006);
        messageDialog.listener = new MessageDialog.OnClickListener() {
            final MeInfoActivity this$0;
            
            public void onClick(View param1View) {
              Body body = new Body();
              body.put("data", Integer.valueOf((UserInfoModel.getInstance()).sysUserId));
              (NetworkManager.getInstance()).requestApi.deleteUser((JSONObject)body, Body.headerObject()).enqueue(MeInfoActivity.this.callback);
            }
          };
      } 
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427371);
    initializeAppearance();
  }
  
  protected void onResume() {
    super.onResume();
    initializeDataSource();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Me\MeInfoActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */