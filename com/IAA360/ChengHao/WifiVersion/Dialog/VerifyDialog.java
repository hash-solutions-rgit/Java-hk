package com.IAA360.ChengHao.WifiVersion.Dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import com.IAA360.ChengHao.CustomView.EditViewLayout;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class VerifyDialog extends AlertDialog {
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final VerifyDialog this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        if (param1Response.body() != null)
          if (((BackDataModel)param1Response.body()).code == 200) {
            JSONObject jSONObject = ((BackDataModel)param1Response.body()).getJSONData();
            VerifyDialog.access$202(VerifyDialog.this, jSONObject.keySet().toArray()[0].toString());
            byte[] arrayOfByte = Base64.decode(jSONObject.getString(VerifyDialog.this.pictureId), 0);
            Bitmap bitmap = BitmapFactory.decodeByteArray(arrayOfByte, 0, arrayOfByte.length);
            VerifyDialog.this.imageView.setImageBitmap(bitmap);
          } else {
            Toast.makeText(VerifyDialog.this.context, ((BackDataModel)param1Response.body()).message, 0).show();
          }  
      }
    };
  
  private final Context context;
  
  private EditViewLayout editViewLayout;
  
  private ImageView imageView;
  
  private VerifyDialogListener listener;
  
  private String pictureId;
  
  public VerifyDialog(Context paramContext, VerifyDialogListener paramVerifyDialogListener) {
    super(paramContext);
    this.context = paramContext;
    this.listener = paramVerifyDialogListener;
  }
  
  protected void onCreate(Bundle paramBundle) {
    setContentView(2131427406);
    this.imageView = (ImageView)findViewById(2131231001);
    this.editViewLayout = (EditViewLayout)findViewById(2131230937);
    findViewById(2131231267).setOnClickListener(new View.OnClickListener() {
          final VerifyDialog this$0;
          
          public void onClick(View param1View) {
            (NetworkManager.getInstance()).requestApi.picture((JSONObject)new Body(), Body.headerLanguage()).enqueue(VerifyDialog.this.callback);
          }
        });
    findViewById(2131230841).setOnClickListener(new View.OnClickListener() {
          final VerifyDialog this$0;
          
          public void onClick(View param1View) {
            if (!VerifyDialog.this.editViewLayout.editText.getText().toString().isEmpty()) {
              Body body = new Body();
              body.add("pictureId", VerifyDialog.this.pictureId);
              body.add("pictureCode", VerifyDialog.this.editViewLayout.editText.getText().toString());
              VerifyDialog.this.listener.onVerifyListener(body);
              VerifyDialog.this.dismiss();
            } 
          }
        });
    (NetworkManager.getInstance()).requestApi.picture((JSONObject)new Body(), Body.headerLanguage()).enqueue(this.callback);
  }
  
  public static interface VerifyDialogListener {
    void onVerifyListener(Body param1Body);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Dialog\VerifyDialog.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */