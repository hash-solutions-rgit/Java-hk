package com.IAA360.ChengHao.WifiVersion.Activity.Me;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Model.UserInfoModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import java.io.File;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PhotoActivity extends BaseActivity {
  private String avatar;
  
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final PhotoActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        String str = param1Call.request().url().toString();
        if (param1Response.body() != null) {
          StringBuilder stringBuilder;
          if (((BackDataModel)param1Response.body()).code == 200) {
            Body body;
            if (str.endsWith("upload")) {
              PhotoActivity.access$002(PhotoActivity.this, ((BackDataModel)param1Response.body()).getJSONString());
              body = new Body();
              body.add("avatar", PhotoActivity.this.avatar);
              (NetworkManager.getInstance()).requestApi.updatePhoto((JSONObject)body, Body.headerObject()).enqueue(PhotoActivity.this.callback);
            } else if (body.endsWith("update")) {
              UserInfoModel userInfoModel = UserInfoModel.getInstance();
              stringBuilder = new StringBuilder();
              stringBuilder.append(NetworkManager.MAIN_HOST());
              stringBuilder.append("/");
              stringBuilder.append(PhotoActivity.this.avatar);
              userInfoModel.headPic = stringBuilder.toString();
              PhotoActivity.this.leftButtonClick();
            } 
          } else {
            Toast.makeText((Context)PhotoActivity.this, ((BackDataModel)stringBuilder.body()).message, 1).show();
          } 
        } 
      }
    };
  
  private ImageView photoImageView;
  
  private Uri uri;
  
  private void initializeAppearance() {
    this.titleView.setTitleText(2131624144);
    this.titleView.setRightButtonText(2131624184);
    this.photoImageView = (ImageView)findViewById(2131230997);
    RequestOptions requestOptions = (RequestOptions)(new RequestOptions()).placeholder(2131165381);
    Glide.with((FragmentActivity)this).load((UserInfoModel.getInstance()).headPic).apply((BaseRequestOptions)requestOptions).into(this.photoImageView);
    findViewById(2131230837).setOnClickListener(new View.OnClickListener() {
          final PhotoActivity this$0;
          
          public void onClick(View param1View) {
            Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
            PhotoActivity.this.startActivityForResult(intent, 100);
          }
        });
  }
  
  protected void onActivityResult(int paramInt1, int paramInt2, Intent paramIntent) {
    super.onActivityResult(paramInt1, paramInt2, paramIntent);
    if (paramIntent != null && paramInt1 == 100) {
      this.uri = paramIntent.getData();
      Glide.with((FragmentActivity)this).load(this.uri).into(this.photoImageView);
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427375);
    initializeAppearance();
  }
  
  public void rightButtonClick() {
    if (this.uri != null) {
      showLoading();
      String[] arrayOfString = new String[1];
      arrayOfString[0] = "_data";
      Cursor cursor = getContentResolver().query(this.uri, arrayOfString, null, null, null);
      cursor.moveToFirst();
      File file = new File(cursor.getString(cursor.getColumnIndex(arrayOfString[0])));
      RequestBody requestBody = RequestBody.create(MediaType.parse("multipart/form-data"), file);
      MultipartBody.Part part = MultipartBody.Part.createFormData("file", file.getName(), requestBody);
      (NetworkManager.getInstance()).requestApi.uploadPhoto(part, Body.headerObject()).enqueue(this.callback);
    } else {
      leftButtonClick();
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Me\PhotoActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */