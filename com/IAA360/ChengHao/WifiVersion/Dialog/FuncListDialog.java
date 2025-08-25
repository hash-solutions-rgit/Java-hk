package com.IAA360.ChengHao.WifiVersion.Dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.TextView;
import android.widget.Toast;
import com.IAA360.ChengHao.CustomView.EditViewLayout;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Model.GroupModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FuncListDialog extends AlertDialog implements View.OnClickListener {
  private TextView addGroupText;
  
  private final Context context;
  
  private List<GroupModel> groupList;
  
  private NumberPicker groupPicker;
  
  public OnClickListener listener;
  
  private LinearLayout menuLayout;
  
  private LinearLayout mobileLayout;
  
  private EditViewLayout newGroupEdit;
  
  public FuncListDialog(Context paramContext) {
    super(paramContext);
    this.context = paramContext;
  }
  
  public void onClick(View paramView) {
    if (paramView.getId() == 2131230834) {
      this.mobileLayout.setVisibility(0);
      this.menuLayout.setVisibility(8);
    } else if (paramView.getId() == 2131230828) {
      if (this.newGroupEdit.getVisibility() == 0) {
        this.newGroupEdit.setVisibility(8);
        this.groupPicker.setVisibility(0);
        this.addGroupText.setVisibility(0);
        ((InputMethodManager)this.context.getSystemService("input_method")).hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);
      } else {
        dismiss();
      } 
    } else if (paramView.getId() == 2131230824) {
      this.newGroupEdit.setVisibility(0);
      this.groupPicker.setVisibility(8);
      this.addGroupText.setVisibility(4);
    } else {
      Body body;
      if (paramView.getId() == 2131230830) {
        if (this.newGroupEdit.getVisibility() == 0) {
          final GroupModel model = new GroupModel();
          groupModel.name = this.newGroupEdit.editText.getText().toString();
          body = new Body();
          body.add("name", groupModel.name);
          (NetworkManager.getInstance()).requestApi.createGroup((JSONObject)body, Body.headerObject()).enqueue(new Callback<BackDataModel>() {
                final FuncListDialog this$0;
                
                final GroupModel val$model;
                
                public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
                
                public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
                  if (param1Response.body() != null)
                    if (((BackDataModel)param1Response.body()).code == 200) {
                      model.roomId = String.valueOf(((BackDataModel)param1Response.body()).getJSONData().getIntValue("id"));
                      FuncListDialog.this.groupList.add(model);
                      FuncListDialog funcListDialog = FuncListDialog.this;
                      funcListDialog.setGroupList(funcListDialog.groupList);
                      if (FuncListDialog.this.listener != null)
                        FuncListDialog.this.listener.selectRoomId(model.roomId); 
                    } else {
                      Toast.makeText(FuncListDialog.this.context, ((BackDataModel)param1Response.body()).message, 1).show();
                    }  
                }
              });
        } else if (this.listener != null && this.groupList.size() > 0) {
          this.listener.selectRoomId(((GroupModel)this.groupList.get(this.groupPicker.getValue())).roomId);
        } 
        dismiss();
      } else {
        OnClickListener onClickListener;
        if (body.getId() == 2131230840) {
          onClickListener = this.listener;
          if (onClickListener != null)
            onClickListener.selectRoomId(null); 
          dismiss();
        } else if (onClickListener.getId() == 2131230827) {
          dismiss();
        } 
      } 
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    setContentView(2131427403);
    DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
    getWindow().setBackgroundDrawable(this.context.getDrawable(2131165408));
    WindowManager.LayoutParams layoutParams = getWindow().getAttributes();
    layoutParams.width = (int)(displayMetrics.widthPixels / displayMetrics.density * displayMetrics.density);
    layoutParams.gravity = 80;
    getWindow().setAttributes(layoutParams);
    this.groupPicker = (NumberPicker)findViewById(2131231139);
    this.menuLayout = (LinearLayout)findViewById(2131231025);
    this.mobileLayout = (LinearLayout)findViewById(2131231026);
    this.newGroupEdit = (EditViewLayout)findViewById(2131230929);
    this.addGroupText = (TextView)findViewById(2131230824);
    this.groupPicker.setMaxValue(0);
    setGroupList(this.groupList);
    this.addGroupText.setOnClickListener(this);
    findViewById(2131230827).setOnClickListener(this);
    findViewById(2131230834).setOnClickListener(this);
    findViewById(2131230828).setOnClickListener(this);
    findViewById(2131230828).setOnClickListener(this);
    findViewById(2131230830).setOnClickListener(this);
    findViewById(2131230840).setOnClickListener(this);
  }
  
  protected void onStart() {
    super.onStart();
    this.mobileLayout.setVisibility(8);
    this.newGroupEdit.setVisibility(8);
    this.addGroupText.setVisibility(0);
    this.menuLayout.setVisibility(0);
    this.groupPicker.setVisibility(0);
    this.newGroupEdit.editText.setText("");
  }
  
  public void setGroupList(List<GroupModel> paramList) {
    this.groupList = paramList;
    if (this.groupPicker != null) {
      int i = paramList.size();
      String[] arrayOfString2 = new String[i];
      for (byte b = 0; b < paramList.size(); b++)
        arrayOfString2[b] = ((GroupModel)paramList.get(b)).name; 
      String[] arrayOfString1 = arrayOfString2;
      if (i == 0)
        arrayOfString1 = new String[] { " " }; 
      this.groupPicker.setDisplayedValues(arrayOfString1);
      this.groupPicker.setMaxValue(arrayOfString1.length - 1);
    } 
  }
  
  public static interface OnClickListener {
    void selectRoomId(String param1String);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Dialog\FuncListDialog.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */