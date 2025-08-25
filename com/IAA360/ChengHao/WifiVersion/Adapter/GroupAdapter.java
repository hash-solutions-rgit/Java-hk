package com.IAA360.ChengHao.WifiVersion.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Activity.Account.LoginActivity;
import com.IAA360.ChengHao.WifiVersion.Activity.Device.HomeActivity;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Model.GroupModel;
import com.IAA360.ChengHao.WifiVersion.Model.TableModel;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GroupAdapter extends RecyclerView.Adapter {
  public final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final GroupAdapter this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        GroupModel groupModel;
        String str = param1Call.request().url().toString();
        if (param1Response.body() != null && ((BackDataModel)param1Response.body()).code == 200) {
          if (str.endsWith("addCGroup")) {
            GroupModel groupModel1 = (GroupModel)(new Gson()).fromJson(((BackDataModel)param1Response.body()).getJSONString(), GroupModel.class);
            groupModel1.roomId = String.valueOf(((BackDataModel)param1Response.body()).getJSONData().getIntValue("id"));
            GroupAdapter.this.dataSourceList.add(groupModel1);
            GroupAdapter.this.notifyDataSetChanged();
          } else if (str.endsWith("appForCList")) {
            ((HomeActivity)GroupAdapter.this.context).dismissLoading();
            GroupAdapter.this.clearData();
            ((GroupModel)GroupAdapter.this.dataSourceList.get(0)).deviceCnt = ((BackDataModel)param1Response.body()).getJSONData().getIntValue("deviceNoGroupCount");
            TableModel tableModel = (TableModel)(new Gson()).fromJson(((BackDataModel)param1Response.body()).getJSONString(), TableModel.class);
            if (tableModel.list != null)
              GroupAdapter.this.dataSourceList.addAll(GroupModel.deviceGroup(tableModel.list)); 
            GroupAdapter.this.totalNumberText.setText(String.valueOf(((BackDataModel)param1Response.body()).getJSONData().getIntValue("deviceCount")));
            GroupAdapter.this.notifyDataSetChanged();
          } else {
            Iterator<GroupModel> iterator = GroupAdapter.this.dataSourceList.iterator();
            while (iterator.hasNext()) {
              GroupModel groupModel1 = iterator.next();
              if (groupModel1.roomId.equals(GroupAdapter.this.groupId)) {
                if (str.endsWith("deletedGroup")) {
                  groupModel = GroupAdapter.this.dataSourceList.get(0);
                  groupModel.deviceCnt += groupModel1.deviceCnt;
                  GroupAdapter.this.dataSourceList.remove(groupModel1);
                } else {
                  groupModel1.name = GroupAdapter.this.groupName;
                } 
                GroupAdapter.this.notifyDataSetChanged();
                break;
              } 
            } 
          } 
        } else {
          if (groupModel.body() != null && !((BackDataModel)groupModel.body()).message.isEmpty())
            Toast.makeText(GroupAdapter.this.context, ((BackDataModel)groupModel.body()).message, 1).show(); 
          if (str.endsWith("appForCList")) {
            Global.getInstance().removeForActivity(0);
            GroupAdapter.this.context.startActivity(new Intent(GroupAdapter.this.context, LoginActivity.class));
          } 
        } 
      }
    };
  
  private final Context context;
  
  public ArrayList<GroupModel> dataSourceList;
  
  public String groupId;
  
  public String groupName;
  
  private TextView totalNumberText;
  
  public GroupAdapter(Context paramContext) {
    this.context = paramContext;
    this.dataSourceList = new ArrayList<GroupModel>();
    this.totalNumberText = (TextView)((HomeActivity)paramContext).findViewById(2131231271);
  }
  
  private void clearData() {
    this.dataSourceList.clear();
    GroupModel groupModel = new GroupModel();
    groupModel.name = this.context.getString(2131624120);
    this.dataSourceList.add(groupModel);
  }
  
  public int getItemCount() {
    return this.dataSourceList.size();
  }
  
  public void onBindViewHolder(RecyclerView.ViewHolder paramViewHolder, int paramInt) {
    ViewHolder viewHolder = (ViewHolder)paramViewHolder;
    GroupModel groupModel = this.dataSourceList.get(paramInt);
    viewHolder.groupNameText.setText(groupModel.name);
    viewHolder.numberText.setText(String.valueOf(groupModel.deviceCnt));
  }
  
  public ViewHolder onCreateViewHolder(ViewGroup paramViewGroup, int paramInt) {
    return new ViewHolder(LayoutInflater.from(this.context).inflate(2131427419, paramViewGroup, false));
  }
  
  private static class ViewHolder extends RecyclerView.ViewHolder {
    private final TextView groupNameText;
    
    private final TextView numberText;
    
    public ViewHolder(View param1View) {
      super(param1View);
      this.groupNameText = (TextView)param1View.findViewById(2131231274);
      this.numberText = (TextView)param1View.findViewById(2131231286);
      if ((Global.getInstance()).languageModel.fileName.equals("ar"))
        ((RelativeLayout)param1View).getChildAt(2).setRotation(180.0F); 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Adapter\GroupAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */