package com.IAA360.ChengHao.Device.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.IAA360.ChengHao.Device.Data.AromaModel;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
import com.IAA360.ChengHao.Device.View.OilRoundView;

public class AromaAdapter extends RecyclerView.Adapter {
  private final Context context;
  
  private final DeviceInfoModel deviceInfo;
  
  public AromaAdapter(Context paramContext) {
    this.context = paramContext;
    this.deviceInfo = DeviceInfoModel.getInstance();
  }
  
  public int getItemCount() {
    return this.deviceInfo.aromaModelList.size();
  }
  
  public void onBindViewHolder(RecyclerView.ViewHolder paramViewHolder, int paramInt) {
    ViewHolder viewHolder = (ViewHolder)paramViewHolder;
    AromaModel aromaModel = this.deviceInfo.aromaModelList.get(paramInt);
    viewHolder.nameText.setText(aromaModel.name);
    TextView textView = viewHolder.nameText;
    Context context = this.context;
    if (aromaModel.totalFog) {
      paramInt = 2131034210;
    } else {
      paramInt = 2131034335;
    } 
    textView.setTextColor(ContextCompat.getColor(context, paramInt));
    if (this.deviceInfo.oil) {
      viewHolder.oilRoundView.setOilAmount(aromaModel);
    } else {
      viewHolder.oilRoundView.setVisibility(8);
    } 
  }
  
  public ViewHolder onCreateViewHolder(ViewGroup paramViewGroup, int paramInt) {
    return new ViewHolder(LayoutInflater.from(this.context).inflate(2131427415, paramViewGroup, false));
  }
  
  private static class ViewHolder extends RecyclerView.ViewHolder {
    private final TextView nameText;
    
    private final OilRoundView oilRoundView;
    
    public ViewHolder(View param1View) {
      super(param1View);
      this.oilRoundView = (OilRoundView)param1View.findViewById(2131231118);
      this.nameText = (TextView)param1View.findViewById(2131231266);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Adapter\AromaAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */