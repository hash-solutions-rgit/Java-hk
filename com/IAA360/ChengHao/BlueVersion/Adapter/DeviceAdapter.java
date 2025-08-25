package com.IAA360.ChengHao.BlueVersion.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.IAA360.ChengHao.Device.Data.DeviceModel;
import com.IAA360.ChengHao.Other.Global;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import java.util.ArrayList;
import java.util.List;

public class DeviceAdapter extends BaseAdapter {
  private final List<String> addressList = new ArrayList<String>();
  
  private final List<DeviceModel> dataSourceList;
  
  private final Context mContext;
  
  public DeviceAdapter(Context paramContext, List<DeviceModel> paramList) {
    this.dataSourceList = paramList;
    this.mContext = paramContext;
  }
  
  public void addDevice(DeviceModel paramDeviceModel) {
    if (!this.addressList.contains(paramDeviceModel.address)) {
      this.addressList.add(paramDeviceModel.address);
      this.dataSourceList.add(paramDeviceModel);
      notifyDataSetChanged();
    } 
  }
  
  public void clearDevice() {
    this.addressList.clear();
    this.dataSourceList.clear();
    notifyDataSetChanged();
  }
  
  public int getCount() {
    return this.dataSourceList.size();
  }
  
  public int getDeviceNumber() {
    return this.dataSourceList.size();
  }
  
  public Object getItem(int paramInt) {
    return null;
  }
  
  public long getItemId(int paramInt) {
    return paramInt;
  }
  
  public View getView(int paramInt, View paramView, ViewGroup paramViewGroup) {
    ViewHolder viewHolder;
    if (paramView == null) {
      paramView = LayoutInflater.from(this.mContext).inflate(2131427417, paramViewGroup, false);
      viewHolder = new ViewHolder(paramView);
      paramView.setTag(viewHolder);
    } else {
      viewHolder = (ViewHolder)paramView.getTag();
    } 
    DeviceModel deviceModel = this.dataSourceList.get(paramInt);
    if (!deviceModel.image.isEmpty()) {
      RequestOptions requestOptions = (RequestOptions)(new RequestOptions()).placeholder(2131165307);
      Glide.with(this.mContext).load(deviceModel.image).apply((BaseRequestOptions)requestOptions).into(viewHolder.deviceImageView);
    } else {
      viewHolder.deviceImageView.setImageResource(2131165307);
    } 
    viewHolder.nameText.setText(deviceModel.name);
    return paramView;
  }
  
  public DeviceModel selectItem(int paramInt) {
    return this.dataSourceList.get(paramInt);
  }
  
  private static class ViewHolder {
    private final ImageView deviceImageView;
    
    private final TextView nameText;
    
    public ViewHolder(View param1View) {
      this.nameText = (TextView)param1View.findViewById(2131231270);
      this.deviceImageView = (ImageView)param1View.findViewById(2131230897);
      if ((Global.getInstance()).languageModel.fileName.equals("ar"))
        ((RelativeLayout)param1View).getChildAt(2).setRotation(180.0F); 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\BlueVersion\Adapter\DeviceAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */