package com.IAA360.ChengHao.WifiVersion.Activity.Device;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.MessageDialog;
import com.IAA360.ChengHao.Device.Activity.DeviceControlActivity;
import com.IAA360.ChengHao.Device.Data.AliDeviceDataModel;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
import com.IAA360.ChengHao.Device.Data.SIMDataModel;
import com.IAA360.ChengHao.WifiVersion.Adapter.GroupDeviceAdapter;
import com.IAA360.ChengHao.WifiVersion.Dialog.FuncListDialog;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Model.GroupDeviceModel;
import com.IAA360.ChengHao.WifiVersion.Model.GroupModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GroupDeviceActivity extends BaseActivity {
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final GroupDeviceActivity this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        GroupDeviceActivity.this.dismissLoading();
        if (param1Response.body() != null)
          if (((BackDataModel)param1Response.body()).code == 200) {
            if (param1Call.request().url().toString().endsWith("appYDetail")) {
              AliDeviceDataModel aliDeviceDataModel = AliDeviceDataModel.aliDeviceData(((BackDataModel)param1Response.body()).getJSONData());
              if (aliDeviceDataModel != null) {
                SIMDataModel.initSIMData(aliDeviceDataModel);
                Intent intent = new Intent((Context)GroupDeviceActivity.this, DeviceControlActivity.class);
                GroupDeviceActivity.this.startActivity(intent);
              } 
            } else {
              GroupDeviceActivity.this.deviceAdapter.dataSourceList.remove(GroupDeviceActivity.this.selectModel);
              GroupDeviceActivity.this.deviceAdapter.notifyDataSetChanged();
            } 
          } else {
            Toast.makeText((Context)GroupDeviceActivity.this, ((BackDataModel)param1Response.body()).message, 1).show();
          }  
      }
    };
  
  private GroupDeviceAdapter deviceAdapter;
  
  private FuncListDialog dialog;
  
  private GroupDeviceModel selectModel;
  
  private void initializeAppearance() {
    this.dialog = new FuncListDialog((Context)this);
    this.deviceAdapter = new GroupDeviceAdapter((Context)this);
    RecyclerView recyclerView = (RecyclerView)findViewById(2131230899);
    recyclerView.setLayoutManager((RecyclerView.LayoutManager)new GridLayoutManager((Context)this, 2));
    recyclerView.setAdapter((RecyclerView.Adapter)this.deviceAdapter);
    this.deviceAdapter.listener = new GroupDeviceAdapter.OnItemClickListener() {
        final GroupDeviceActivity this$0;
        
        public void onClick(View param1View, int param1Int) {
          GroupDeviceActivity groupDeviceActivity = GroupDeviceActivity.this;
          GroupDeviceActivity.access$002(groupDeviceActivity, groupDeviceActivity.deviceAdapter.dataSourceList.get(param1Int));
          if (param1View.getId() == 2131230832) {
            GroupDeviceActivity.this.dialog.show();
            GroupDeviceActivity.this.dialog.listener = new FuncListDialog.OnClickListener() {
                final GroupDeviceActivity.null this$1;
                
                public void selectRoomId(String param2String) {
                  String str;
                  final JSONArray jsonArray = new JSONArray();
                  GroupDeviceModel groupDeviceModel = GroupDeviceActivity.this.selectModel;
                  if (param2String != null) {
                    str = groupDeviceModel.iotId;
                  } else {
                    str = ((GroupDeviceModel)str).mac;
                  } 
                  jSONArray.add(str);
                  final Body body = new Body();
                  if (param2String != null) {
                    body.add("groupId", param2String);
                    body.add("snos", jSONArray);
                    (NetworkManager.getInstance()).requestApi.moveDevice((JSONObject)body, Body.headerObject()).enqueue(GroupDeviceActivity.this.callback);
                  } else {
                    MessageDialog messageDialog = new MessageDialog((Context)GroupDeviceActivity.this);
                    messageDialog.show();
                    messageDialog.imageView.setImageResource(2131165306);
                    messageDialog.textView.setText(2131624186);
                    messageDialog.listener = new MessageDialog.OnClickListener() {
                        final GroupDeviceActivity.null.null this$2;
                        
                        final Body val$body;
                        
                        final JSONArray val$jsonArray;
                        
                        public void onClick(View param3View) {
                          body.put("data", jsonArray);
                          (NetworkManager.getInstance()).requestApi.deletedDevice((JSONObject)body, Body.headerObject()).enqueue(GroupDeviceActivity.this.callback);
                        }
                      };
                  } 
                }
              };
          } else if (param1View.getId() == 2131230898) {
            GroupDeviceActivity.this.showLoading();
            DeviceInfoModel deviceInfoModel = GroupDeviceActivity.this.deviceInfo;
            param1Int = GroupDeviceActivity.this.selectModel.status;
            boolean bool = true;
            if (param1Int != 1)
              bool = false; 
            deviceInfoModel.state = bool;
            GroupDeviceActivity.this.deviceInfo.iotId = GroupDeviceActivity.this.selectModel.iotId;
            Body body = new Body();
            body.put("data", GroupDeviceActivity.this.selectModel.iotId);
            (NetworkManager.getInstance()).requestApi.deviceDetail((JSONObject)body, Body.headerObject()).enqueue(GroupDeviceActivity.this.callback);
          } 
        }
      };
  }
  
  private void initializeDataSource() {
    ArrayList<GroupModel> arrayList = (ArrayList)getIntent().getSerializableExtra("groupList");
    GroupModel groupModel = arrayList.get(getIntent().getIntExtra("index", 0));
    this.titleView.setTitleText(groupModel.name);
    arrayList.remove(groupModel);
    if (!groupModel.roomId.isEmpty())
      arrayList.remove(0); 
    this.dialog.setGroupList(arrayList);
    this.deviceAdapter.requestRoomDeviceQuery(1, groupModel.roomId);
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427365);
    initializeAppearance();
    initializeDataSource();
  }
  
  protected void onRestart() {
    super.onRestart();
    if (this.selectModel.status == 1) {
      this.selectModel.setDeviceName(this.deviceInfo.deviceName);
      this.deviceAdapter.notifyDataSetChanged();
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Device\GroupDeviceActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */