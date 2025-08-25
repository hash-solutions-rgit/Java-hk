package com.IAA360.ChengHao.WifiVersion.Activity.Device;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.MessageDialog;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import com.huawei.hms.hmsscankit.OnResultCallback;
import com.huawei.hms.hmsscankit.RemoteView;
import com.huawei.hms.ml.scan.HmsScan;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ScanActivity extends BaseActivity {
  private Body body;
  
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final ScanActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        ScanActivity.this.dismissLoading();
        if (param1Response.body() != null && ((BackDataModel)param1Response.body()).code == 200) {
          Intent intent = new Intent((Context)ScanActivity.this, AddSuccessActivity.class);
          intent.putExtra("sno", ((BackDataModel)param1Response.body()).getJSONData().getString("sno"));
          ScanActivity.this.startActivity(intent);
        } else {
          String str;
          ScanActivity scanActivity = ScanActivity.this;
          if (param1Response.body() != null) {
            str = ((BackDataModel)param1Response.body()).message;
          } else {
            str = "";
          } 
          scanActivity.addFailure(str);
        } 
      }
    };
  
  private RemoteView remoteView;
  
  private final OnResultCallback resultCallback = new OnResultCallback() {
      final ScanActivity this$0;
      
      public void onResult(HmsScan[] param1ArrayOfHmsScan) {
        if (param1ArrayOfHmsScan != null && param1ArrayOfHmsScan.length > 0 && param1ArrayOfHmsScan[0] != null && !TextUtils.isEmpty(param1ArrayOfHmsScan[0].getOriginalValue())) {
          String[] arrayOfString = (param1ArrayOfHmsScan[0]).showResult.split(";");
          ScanActivity.this.remoteView.onPause();
          if (arrayOfString.length == 2 || arrayOfString.length == 3) {
            ScanActivity.this.showLoading();
            ScanActivity.access$102(ScanActivity.this, new Body());
            ScanActivity.this.body.add("mac", arrayOfString[0]);
            ScanActivity.this.body.addAll(Global.getInstance().getLocation());
            (NetworkManager.getInstance()).requestApi.bindDevice((JSONObject)ScanActivity.this.body, Body.headerObject()).enqueue(ScanActivity.this.callback);
            return;
          } 
          ScanActivity scanActivity = ScanActivity.this;
          scanActivity.addFailure(scanActivity.getString(2131624010));
        } 
      }
    };
  
  private void addFailure(String paramString) {
    MessageDialog messageDialog = new MessageDialog((Context)this);
    messageDialog.show();
    messageDialog.setCancelable(false);
    messageDialog.imageView.setImageResource(2131165382);
    messageDialog.textView.setText(paramString);
    messageDialog.listener = new MessageDialog.OnClickListener() {
        final ScanActivity this$0;
        
        public void onClick(View param1View) {
          ScanActivity.this.remoteView.onResume();
        }
      };
  }
  
  private void initializeAppearance() {
    Global.getInstance().requestLocationUpdates();
    this.titleView.setTitleText(2131624157);
    DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
    float f = displayMetrics.density;
    int j = Math.round(250.0F * f);
    Rect rect = new Rect();
    int i = displayMetrics.widthPixels / 2;
    j /= 2;
    rect.left = i - j;
    rect.right = displayMetrics.widthPixels / 2 + j;
    rect.top = displayMetrics.heightPixels / 2 - j;
    rect.bottom = displayMetrics.heightPixels / 2 + j;
    this.remoteView = (new RemoteView.Builder()).setContext((Activity)this).setBoundingBox(rect).setFormat(HmsScan.QRCODE_SCAN_TYPE, new int[0]).build();
    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
    ((FrameLayout)findViewById(2131230843)).addView((View)this.remoteView, (ViewGroup.LayoutParams)layoutParams);
    this.remoteView.setOnResultCallback(this.resultCallback);
    f = (displayMetrics.heightPixels - f * 50.0F) / 4.0F;
    ImageView imageView = (ImageView)findViewById(2131231179);
    TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0F, 0, 0.0F, 0, f, 0, f * 3.0F);
    translateAnimation.setDuration(2000L);
    translateAnimation.setInterpolator((Interpolator)new LinearInterpolator());
    translateAnimation.setRepeatCount(-1);
    translateAnimation.setRepeatMode(1);
    translateAnimation.setFillAfter(true);
    imageView.startAnimation((Animation)translateAnimation);
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427378);
    initializeAppearance();
    this.remoteView.onCreate(paramBundle);
  }
  
  protected void onDestroy() {
    super.onDestroy();
    this.remoteView.onDestroy();
  }
  
  protected void onPause() {
    super.onPause();
    this.remoteView.onPause();
  }
  
  protected void onResume() {
    super.onResume();
    this.remoteView.onResume();
  }
  
  protected void onStart() {
    super.onStart();
    this.remoteView.onStart();
  }
  
  protected void onStop() {
    super.onStop();
    this.remoteView.onStop();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Device\ScanActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */