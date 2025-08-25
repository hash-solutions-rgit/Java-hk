package com.IAA360.ChengHao.WifiVersion.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.IAA360.ChengHao.Device.Data.AliDeviceDataModel;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Model.BackDataModel;
import com.IAA360.ChengHao.WifiVersion.Model.GroupDeviceModel;
import com.IAA360.ChengHao.WifiVersion.Model.TableModel;
import com.IAA360.ChengHao.WifiVersion.Networking.Body;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;
import com.alibaba.fastjson.JSONObject;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GroupDeviceAdapter extends RecyclerView.Adapter<GroupDeviceAdapter.ViewHolder> {
  private final Callback<BackDataModel> callback = new Callback<BackDataModel>() {
      final GroupDeviceAdapter this$0;
      
      public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
      
      public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
        if (param1Response.body() != null && ((BackDataModel)param1Response.body()).code == 200) {
          TableModel tableModel = (TableModel)(new Gson()).fromJson(((BackDataModel)param1Response.body()).getJSONString(), TableModel.class);
          if (tableModel.records != null) {
            GroupDeviceAdapter.this.dataSourceList.addAll(GroupDeviceModel.groupDeviceList(tableModel.records));
            GroupDeviceAdapter.this.notifyDataSetChanged();
          } 
          if (tableModel.current * tableModel.size < tableModel.total) {
            GroupDeviceAdapter.this.requestRoomDeviceQuery(tableModel.current + 1, GroupDeviceAdapter.this.roomId);
          } else {
            GroupDeviceAdapter.this.getProperties(0);
          } 
        } else {
          if (param1Response.body() != null)
            Toast.makeText(GroupDeviceAdapter.this.context, ((BackDataModel)param1Response.body()).message, 1).show(); 
          Global.getInstance().removeForActivity((Global.getInstance()).activities.size() - 1);
        } 
      }
    };
  
  private final Context context;
  
  public List<GroupDeviceModel> dataSourceList;
  
  public OnItemClickListener listener;
  
  private String roomId;
  
  public GroupDeviceAdapter(Context paramContext) {
    this.context = paramContext;
    this.dataSourceList = new ArrayList<GroupDeviceModel>();
  }
  
  private void getProperties(final int index) {
    if (this.dataSourceList.size() > index) {
      Body body = new Body();
      body.put("data", ((GroupDeviceModel)this.dataSourceList.get(index)).iotId);
      (NetworkManager.getInstance()).requestApi.deviceDetail((JSONObject)body, Body.headerObject()).enqueue(new Callback<BackDataModel>() {
            final GroupDeviceAdapter this$0;
            
            final int val$index;
            
            public void onFailure(Call<BackDataModel> param1Call, Throwable param1Throwable) {}
            
            public void onResponse(Call<BackDataModel> param1Call, Response<BackDataModel> param1Response) {
              if (param1Response.body() != null && ((BackDataModel)param1Response.body()).code == 200) {
                AliDeviceDataModel aliDeviceDataModel = AliDeviceDataModel.aliDeviceData(((BackDataModel)param1Response.body()).getJSONData());
                if (aliDeviceDataModel != null) {
                  ((GroupDeviceModel)GroupDeviceAdapter.this.dataSourceList.get(index)).setDeviceName(aliDeviceDataModel.deviceName);
                  ((GroupDeviceModel)GroupDeviceAdapter.this.dataSourceList.get(index)).rssi = aliDeviceDataModel.rssi;
                  ((GroupDeviceModel)GroupDeviceAdapter.this.dataSourceList.get(index)).setImageUrl(aliDeviceDataModel.imgId);
                  GroupDeviceAdapter.this.notifyDataSetChanged();
                } 
                GroupDeviceAdapter.this.getProperties(index + 1);
              } 
            }
          });
    } 
  }
  
  public int getItemCount() {
    return this.dataSourceList.size();
  }
  
  public void onBindViewHolder(ViewHolder paramViewHolder, int paramInt) {
    GroupDeviceModel groupDeviceModel = this.dataSourceList.get(paramInt);
    paramViewHolder.nameText.setText(groupDeviceModel.deviceName);
    TextView textView2 = paramViewHolder.stateText;
    Context context1 = this.context;
    if (groupDeviceModel.status == 1) {
      paramInt = 2131624124;
    } else {
      paramInt = 2131624121;
    } 
    textView2.setText(context1.getString(paramInt));
    TextView textView1 = paramViewHolder.stateText;
    Context context2 = this.context;
    if (groupDeviceModel.status == 1) {
      paramInt = 2131034210;
    } else {
      paramInt = 2131034335;
    } 
    textView1.setTextColor(ContextCompat.getColor(context2, paramInt));
    ImageView imageView = paramViewHolder.signalImage;
    if (groupDeviceModel.product.equals("WIFI")) {
      paramInt = 8;
    } else {
      paramInt = 0;
    } 
    imageView.setVisibility(paramInt);
    paramViewHolder.signalImage.setImageResource(groupDeviceModel.getRssiImage());
    RequestOptions requestOptions = new RequestOptions();
    if (groupDeviceModel.status == 1) {
      paramInt = 2131165376;
    } else {
      paramInt = 2131165373;
    } 
    requestOptions = (RequestOptions)requestOptions.placeholder(paramInt);
    Glide.with(this.context).load(groupDeviceModel.imageUrl).apply((BaseRequestOptions)requestOptions).into(paramViewHolder.imageView);
  }
  
  public ViewHolder onCreateViewHolder(ViewGroup paramViewGroup, int paramInt) {
    return new ViewHolder(LayoutInflater.from(this.context).inflate(2131427420, paramViewGroup, false));
  }
  
  public void requestRoomDeviceQuery(int paramInt, String paramString) {
    this.roomId = paramString;
    Body body = new Body();
    body.add("current", Integer.valueOf(paramInt));
    body.add("size", Integer.valueOf(10));
    if (!paramString.isEmpty()) {
      JSONObject jSONObject = new JSONObject();
      jSONObject.put("groupId", paramString);
      body.add("query", jSONObject);
    } 
    (NetworkManager.getInstance()).requestApi.groupDeviceList((JSONObject)body, Body.headerObject()).enqueue(this.callback);
  }
  
  public static interface OnItemClickListener {
    void onClick(View param1View, int param1Int);
  }
  
  class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    private final ImageView imageView;
    
    private final TextView nameText;
    
    private final ImageView signalImage;
    
    private final TextView stateText;
    
    final GroupDeviceAdapter this$0;
    
    public ViewHolder(View param1View) {
      super(param1View);
      this.imageView = (ImageView)param1View.findViewById(2131230995);
      this.nameText = (TextView)param1View.findViewById(2131231270);
      this.stateText = (TextView)param1View.findViewById(2131231272);
      this.signalImage = (ImageView)param1View.findViewById(2131231206);
      param1View.findViewById(2131230832).setOnClickListener(this);
      param1View.setOnClickListener(this);
    }
    
    public void onClick(View param1View) {
      if (GroupDeviceAdapter.this.listener != null)
        GroupDeviceAdapter.this.listener.onClick(param1View, getAdapterPosition()); 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Adapter\GroupDeviceAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */