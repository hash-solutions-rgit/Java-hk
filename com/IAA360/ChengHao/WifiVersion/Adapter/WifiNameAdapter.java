package com.IAA360.ChengHao.WifiVersion.Adapter;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

public class WifiNameAdapter extends BaseAdapter {
  private final Context context;
  
  public List<ScanResult> dataSourceList;
  
  public WifiNameAdapter(Context paramContext) {
    this.context = paramContext;
    this.dataSourceList = new ArrayList<ScanResult>();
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
      paramView = LayoutInflater.from(this.context).inflate(2131427416, paramViewGroup, false);
      viewHolder = new ViewHolder(paramView);
      paramView.setTag(viewHolder);
    } else {
      viewHolder = (ViewHolder)paramView.getTag();
    } 
    viewHolder.nameText.setText(((ScanResult)this.dataSourceList.get(paramInt)).SSID);
    return paramView;
  }
  
  private static class ViewHolder {
    private final TextView nameText;
    
    public ViewHolder(View param1View) {
      this.nameText = (TextView)param1View.findViewById(2131231269);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Adapter\WifiNameAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */