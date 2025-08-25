package com.IAA360.ChengHao.WifiVersion.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.IAA360.ChengHao.Device.Data.DeviceModel;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import java.util.ArrayList;
import java.util.List;

public class WifiDeviceAdapter extends BaseAdapter {
  private final Context context;
  
  public List<DeviceModel> dataSourceList;
  
  public OnClickListener onClickListener;
  
  public WifiDeviceAdapter(Context paramContext) {
    this.context = paramContext;
    this.dataSourceList = new ArrayList<DeviceModel>();
  }
  
  public int getCount() {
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
      paramView = LayoutInflater.from(this.context).inflate(2131427418, paramViewGroup, false);
      viewHolder = new ViewHolder(paramView);
      paramView.setTag(viewHolder);
    } else {
      viewHolder = (ViewHolder)paramView.getTag();
    } 
    final DeviceModel model = this.dataSourceList.get(paramInt);
    viewHolder.nameText.setText(deviceModel.name);
    if (!deviceModel.image.isEmpty()) {
      RequestOptions requestOptions = (RequestOptions)(new RequestOptions()).placeholder(2131165307);
      Glide.with(this.context).load(deviceModel.image).apply((BaseRequestOptions)requestOptions).into(viewHolder.deviceImageView);
    } else {
      viewHolder.deviceImageView.setImageResource(2131165307);
    } 
    viewHolder.addButton.setOnClickListener(new View.OnClickListener() {
          final WifiDeviceAdapter this$0;
          
          final DeviceModel val$model;
          
          public void onClick(View param1View) {
            if (WifiDeviceAdapter.this.onClickListener != null)
              WifiDeviceAdapter.this.onClickListener.onClick(model); 
          }
        });
    return paramView;
  }
  
  public static interface OnClickListener {
    void onClick(DeviceModel param1DeviceModel);
  }
  
  private static class ViewHolder {
    private final TextView addButton;
    
    private final ImageView deviceImageView;
    
    private final TextView nameText;
    
    public ViewHolder(View param1View) {
      this.nameText = (TextView)param1View.findViewById(2131231270);
      this.addButton = (TextView)param1View.findViewById(2131230822);
      this.deviceImageView = (ImageView)param1View.findViewById(2131230897);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Adapter\WifiDeviceAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */