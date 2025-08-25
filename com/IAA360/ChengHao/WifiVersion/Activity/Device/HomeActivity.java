package com.IAA360.ChengHao.WifiVersion.Activity.Device;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.IAA360.ChengHao.Activity.StartActivity;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.CustomView.MessageDialog;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.Other.Permissions;
import com.IAA360.ChengHao.WifiVersion.Activity.Me.PersonalActivity;
import com.IAA360.ChengHao.WifiVersion.Adapter.GroupAdapter;
import com.IAA360.ChengHao.WifiVersion.Dialog.EditGroupDialog;
import com.IAA360.ChengHao.WifiVersion.Model.GroupModel;
import com.IAA360.ChengHao.WifiVersion.Model.UserInfoModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import com.yanzhenjie.recyclerview.OnItemClickListener;
import com.yanzhenjie.recyclerview.OnItemMenuClickListener;
import com.yanzhenjie.recyclerview.SwipeMenu;
import com.yanzhenjie.recyclerview.SwipeMenuBridge;
import com.yanzhenjie.recyclerview.SwipeMenuCreator;
import com.yanzhenjie.recyclerview.SwipeMenuItem;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.HashMap;

public class HomeActivity extends BaseActivity implements View.OnClickListener {
  private GroupAdapter groupAdapter;
  
  private void initializeAppearance() {
    this.groupAdapter = new GroupAdapter((Context)this);
    SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView)findViewById(2131231150);
    SwipeMenuCreator swipeMenuCreator = new SwipeMenuCreator() {
        final HomeActivity this$0;
        
        public void onCreateMenu(SwipeMenu param1SwipeMenu1, SwipeMenu param1SwipeMenu2, int param1Int) {
          param1Int = 0;
          param1SwipeMenu2.setOrientation(0);
          float f = (HomeActivity.this.getResources().getDisplayMetrics()).density;
          while (param1Int < 2) {
            SwipeMenuItem swipeMenuItem = new SwipeMenuItem((Context)HomeActivity.this);
            if (param1Int == 0) {
              i = 2131165309;
            } else {
              i = 2131165319;
            } 
            swipeMenuItem.setBackground(i);
            int i = (int)(44.0F * f);
            swipeMenuItem.setWeight(i);
            swipeMenuItem.setHeight(i);
            param1SwipeMenu2.addMenuItem(swipeMenuItem);
            param1Int++;
          } 
        }
      };
    try {
      swipeRecyclerView.setSwipeMenuCreator(swipeMenuCreator);
      OnItemClickListener onItemClickListener = new OnItemClickListener() {
          final HomeActivity this$0;
          
          public void onItemClick(View param1View, int param1Int) {
            Intent intent = new Intent((Context)HomeActivity.this, GroupDeviceActivity.class);
            intent.putExtra("groupList", HomeActivity.this.groupAdapter.dataSourceList);
            intent.putExtra("index", param1Int);
            HomeActivity.this.startActivity(intent);
          }
        };
      super(this);
      swipeRecyclerView.setOnItemClickListener(onItemClickListener);
      OnItemMenuClickListener onItemMenuClickListener = new OnItemMenuClickListener() {
          final HomeActivity this$0;
          
          public void onItemClick(SwipeMenuBridge param1SwipeMenuBridge, int param1Int) {
            param1SwipeMenuBridge.closeMenu();
            final GroupModel groupModel = HomeActivity.this.groupAdapter.dataSourceList.get(param1Int);
            HomeActivity.this.groupAdapter.groupId = groupModel.roomId;
            HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
            hashMap.put("homeId", (UserInfoModel.getInstance()).homeId);
            hashMap.put("roomId", groupModel.roomId);
            if (param1SwipeMenuBridge.getPosition() == 1) {
              MessageDialog messageDialog = new MessageDialog((Context)HomeActivity.this);
              messageDialog.show();
              messageDialog.imageView.setImageResource(2131165306);
              messageDialog.textView.setText(2131624007);
              messageDialog.listener = new MessageDialog.OnClickListener() {
                  final HomeActivity.null this$1;
                  
                  final GroupModel val$groupModel;
                  
                  public void onClick(View param2View) {
                    Body body = new Body();
                    body.put("data", groupModel.roomId);
                    (NetworkManager.getInstance()).requestApi.deletedGroup((JSONObject)body, Body.headerObject()).enqueue(HomeActivity.this.groupAdapter.callback);
                  }
                };
            } else {
              final EditGroupDialog dialog = new EditGroupDialog((Context)HomeActivity.this);
              editGroupDialog.show();
              editGroupDialog.titleText.setText(2131624013);
              editGroupDialog.editText.setText(groupModel.name);
              editGroupDialog.findViewById(2131230829).setOnClickListener(new View.OnClickListener() {
                    final HomeActivity.null this$1;
                    
                    final EditGroupDialog val$dialog;
                    
                    final GroupModel val$groupModel;
                    
                    public void onClick(View param2View) {
                      HomeActivity.this.groupAdapter.groupName = dialog.editText.getText().toString();
                      Body body = new Body();
                      body.add("name", HomeActivity.this.groupAdapter.groupName);
                      body.add("id", groupModel.roomId);
                      (NetworkManager.getInstance()).requestApi.editGroup((JSONObject)body, Body.headerObject()).enqueue(HomeActivity.this.groupAdapter.callback);
                      dialog.dismiss();
                    }
                  });
            } 
          }
        };
      super(this);
      swipeRecyclerView.setOnItemMenuClickListener(onItemMenuClickListener);
    } catch (IllegalStateException illegalStateException) {
      illegalStateException.printStackTrace();
    } 
    swipeRecyclerView.setSwipeItemMenuEnabled(0, false);
    swipeRecyclerView.setLayoutManager((RecyclerView.LayoutManager)new LinearLayoutManager((Context)this));
    swipeRecyclerView.setAdapter((RecyclerView.Adapter)this.groupAdapter);
    findViewById(2131230824).setOnClickListener(this);
    findViewById(2131230823).setOnClickListener(this);
  }
  
  private void initializeDataSource() {
    this.titleView.setTitleText(2131624035);
    this.titleView.setRightButtonText(2131624108);
    showLoading();
  }
  
  public void leftButtonClick() {
    startActivity(new Intent((Context)this, StartActivity.class));
  }
  
  public void onClick(View paramView) {
    final EditGroupDialog dialog;
    if (paramView.getId() == 2131230824) {
      editGroupDialog = new EditGroupDialog((Context)this);
      editGroupDialog.show();
      editGroupDialog.titleText.setText(2131623970);
      editGroupDialog.findViewById(2131230829).setOnClickListener(new View.OnClickListener() {
            final HomeActivity this$0;
            
            final EditGroupDialog val$dialog;
            
            public void onClick(View param1View) {
              Body body = new Body();
              body.add("name", dialog.editText.getText().toString());
              (NetworkManager.getInstance()).requestApi.createGroup((JSONObject)body, Body.headerObject()).enqueue(HomeActivity.this.groupAdapter.callback);
              dialog.dismiss();
            }
          });
    } else if (editGroupDialog.getId() == 2131230823 && Permissions.locationPermissions(200)) {
      Class<AddWayActivity> clazz;
      if ((Global.getInstance()).version == 2) {
        Class<WifiDeviceActivity> clazz1 = WifiDeviceActivity.class;
      } else {
        clazz = AddWayActivity.class;
      } 
      startActivity(new Intent((Context)this, clazz));
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427366);
    initializeAppearance();
    initializeDataSource();
  }
  
  public void onRequestPermissionsResult(int paramInt, String[] paramArrayOfString, int[] paramArrayOfint) {
    super.onRequestPermissionsResult(paramInt, paramArrayOfString, paramArrayOfint);
    if (paramInt == 200 && paramArrayOfint[0] == 0) {
      Class<AddWayActivity> clazz;
      if ((Global.getInstance()).version == 2) {
        Class<WifiDeviceActivity> clazz1 = WifiDeviceActivity.class;
      } else {
        clazz = AddWayActivity.class;
      } 
      startActivity(new Intent((Context)this, clazz));
    } 
  }
  
  protected void onResume() {
    super.onResume();
    (NetworkManager.getInstance()).requestApi.deviceGroup(new JSONObject(), Body.headerObject()).enqueue(this.groupAdapter.callback);
  }
  
  public void rightButtonClick() {
    startActivity(new Intent((Context)this, PersonalActivity.class));
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Device\HomeActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */