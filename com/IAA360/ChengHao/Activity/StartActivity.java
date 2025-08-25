package com.IAA360.ChengHao.Activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.BlueVersion.Activity.MainActivity;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Activity.Account.CountryActivity;
import com.IAA360.ChengHao.WifiVersion.Activity.Account.LoginActivity;
import com.IAA360.ChengHao.WifiVersion.Activity.Device.HomeActivity;
import com.IAA360.ChengHao.WifiVersion.Activity.Me.LanguageActivity;
import com.IAA360.ChengHao.WifiVersion.Model.UserInfoModel;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;

public class StartActivity extends BaseActivity implements View.OnClickListener {
  private void initializeAppearance() {
    this.titleView.setRightImage(2131165333);
    this.titleView.hidLeftButton();
    this.titleView.setTitleText(2131624169);
    Button button3 = (Button)findViewById(2131230815);
    Button button2 = (Button)findViewById(2131231353);
    Button button1 = (Button)findViewById(2131231207);
    button3.setOnClickListener(this);
    button2.setOnClickListener(this);
    button1.setOnClickListener(this);
    int i = (Global.getInstance()).version;
    boolean bool2 = false;
    if (i == 1) {
      bool1 = true;
    } else {
      bool1 = false;
    } 
    button3.setSelected(bool1);
    if ((Global.getInstance()).version == 2) {
      bool1 = true;
    } else {
      bool1 = false;
    } 
    button2.setSelected(bool1);
    boolean bool1 = bool2;
    if ((Global.getInstance()).version == 3)
      bool1 = true; 
    button1.setSelected(bool1);
  }
  
  public void onBackPressed() {
    Global.getInstance().removeForActivity(0);
    System.exit(0);
  }
  
  public void onClick(View paramView) {
    if (!paramView.isSelected()) {
      Global.getInstance().removeForActivity(0);
      SharedPreferences sharedPreferences = getSharedPreferences("UserData", 0);
      UserInfoModel userInfoModel = UserInfoModel.getInstance();
      if (paramView.getId() == 2131230815) {
        (Global.getInstance()).version = 1;
        startActivity(new Intent((Context)this, MainActivity.class));
      } else {
        byte b;
        Global global = Global.getInstance();
        if (paramView.getId() == 2131231353) {
          b = 2;
        } else {
          b = 3;
        } 
        global.version = b;
        userInfoModel.authorization = sharedPreferences.getString("authorization", "");
        userInfoModel.sysUserId = sharedPreferences.getInt("sysUserId", 0);
        if ((Global.getInstance()).areaCode.isEmpty()) {
          startActivity(new Intent((Context)this, CountryActivity.class));
        } else {
          Class<HomeActivity> clazz;
          NetworkManager.getInstance().initRequest();
          if (userInfoModel.authorization.isEmpty()) {
            Class<LoginActivity> clazz1 = LoginActivity.class;
          } else {
            clazz = HomeActivity.class;
          } 
          startActivity(new Intent((Context)this, clazz));
        } 
      } 
    } else {
      leftButtonClick();
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427382);
    initializeAppearance();
  }
  
  public void rightButtonClick() {
    Intent intent = new Intent((Context)this, LanguageActivity.class);
    intent.putExtra("start", true);
    startActivity(intent);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Activity\StartActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */