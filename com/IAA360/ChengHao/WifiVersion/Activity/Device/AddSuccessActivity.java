package com.IAA360.ChengHao.WifiVersion.Activity.Device;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.EditViewLayout;
import com.IAA360.ChengHao.Device.Data.AliDeviceDataModel;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
import com.IAA360.ChengHao.Device.Data.SIMDataModel;
import com.IAA360.ChengHao.Device.Data.WifiDataModel;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddSuccessActivity extends BaseActivity {
  private AliDeviceDataModel dataModel;
  
  private EditText deviceNameEdit;
  
  private String sno;
  
  private void initializeAppearance() {
    Button button = (Button)findViewById(2131230829);
    EditViewLayout editViewLayout = (EditViewLayout)findViewById(2131230900);
    if (this.sno == null) {
      this.titleView.setTitleText(2131623969);
      ImageView imageView = (ImageView)findViewById(2131231000);
      TextView textView = (TextView)findViewById(2131231232);
      button.setText(2131624154);
      editViewLayout.setVisibility(8);
      imageView.setImageResource(2131165277);
      textView.setText(getIntent().getStringExtra("message"));
    } else {
      this.titleView.setTitleText(2131623968);
    } 
    this.deviceNameEdit = editViewLayout.editText;
    button.setOnClickListener(new View.OnClickListener() {
          final AddSuccessActivity this$0;
          
          public void onClick(View param1View) {
            if (AddSuccessActivity.this.sno == null) {
              AddSuccessActivity.this.leftButtonClick();
            } else {
              if (!AddSuccessActivity.this.deviceInfo.deviceName.equals(AddSuccessActivity.this.deviceNameEdit.getText().toString())) {
                AddSuccessActivity.this.deviceInfo.deviceName = AddSuccessActivity.this.deviceNameEdit.getText().toString();
                if (!AddSuccessActivity.this.deviceInfo.deviceName.isEmpty())
                  WifiDataModel.writeWifiData("B"); 
              } 
              Global.getInstance().removeForActivity(1);
            } 
          }
        });
  }
  
  private void initializeDataSource() {
    Body body = new Body();
    body.put("data", this.sno);
    (NetworkManager.getInstance()).requestApi.deviceDetail((JSONObject)body, Body.headerObject()).enqueue(new Callback<BackDataModel>() {
          final AddSuccessActivity this$0;
          
          public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
          
          public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
            if (param1Response.body() != null && ((BackDataModel)param1Response.body()).code == 200) {
              AddSuccessActivity.access$502(AddSuccessActivity.this, AliDeviceDataModel.aliDeviceData(((BackDataModel)param1Response.body()).getJSONData()));
              if (AddSuccessActivity.this.dataModel != null) {
                AddSuccessActivity.this.deviceInfo.state = true;
                SIMDataModel.initSIMData(AddSuccessActivity.this.dataModel);
                AddSuccessActivity.this.deviceNameEdit.setText(AddSuccessActivity.this.dataModel.deviceName);
              } 
            } 
          }
        });
  }
  
  public void leftButtonClick() {
    if ((Global.getInstance()).version == 2 || this.sno == null) {
      Global.getInstance().removeForActivity((Global.getInstance()).activities.size() - 2);
      return;
    } 
    super.leftButtonClick();
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427358);
    this.sno = getIntent().getStringExtra("sno");
    initializeAppearance();
    if (this.sno != null)
      initializeDataSource(); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Device\AddSuccessActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */