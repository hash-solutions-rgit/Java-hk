package com.IAA360.ChengHao.Device.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.IAA360.ChengHao.Device.Data.CalculateModel;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
import com.IAA360.ChengHao.Device.Data.DeviceTimeModel;
import com.IAA360.ChengHao.Device.Data.WifiDataModel;
import com.IAA360.ChengHao.Other.Global;
import java.util.ArrayList;
import java.util.List;

public class TimeAdapter extends RecyclerView.Adapter {
  private final Context context;
  
  public List<DeviceTimeModel> dataSourceList;
  
  public TimeAdapter(Context paramContext) {
    this.context = paramContext;
    this.dataSourceList = new ArrayList<DeviceTimeModel>();
  }
  
  public int getItemCount() {
    return this.dataSourceList.size();
  }
  
  public void onBindViewHolder(RecyclerView.ViewHolder paramViewHolder, int paramInt) {
    CharSequence charSequence;
    ViewHolder viewHolder = (ViewHolder)paramViewHolder;
    final DeviceTimeModel model = this.dataSourceList.get(paramInt);
    viewHolder.timeText.setText(deviceTimeModel.getTimeString());
    viewHolder.onOffButton.setChecked(deviceTimeModel.timeOnOff);
    TextView textView = viewHolder.gradeText;
    if (deviceTimeModel.customGrade) {
      charSequence = this.context.getText(2131624001);
    } else {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(this.context.getText(2131624031));
      stringBuilder.append(String.valueOf(deviceTimeModel.grade));
      charSequence = stringBuilder.toString();
    } 
    textView.setText(charSequence);
    if (deviceTimeModel.repeat.equals("1111111")) {
      viewHolder.repeatText.setText(2131624020);
    } else {
      viewHolder.repeatText.setText(deviceTimeModel.getRepeatString(this.context));
    } 
    viewHolder.onOffButton.setOnClickListener(new View.OnClickListener() {
          final TimeAdapter this$0;
          
          final DeviceTimeModel val$model;
          
          public void onClick(View param1View) {
            DeviceTimeModel deviceTimeModel = model;
            deviceTimeModel.timeOnOff ^= 0x1;
            if ((Global.getInstance()).version == 1) {
              model.writeData();
            } else {
              WifiDataModel.writeWifiData(WifiDataModel.aromaKey[model.aroma - 1]);
            } 
            if ((DeviceInfoModel.getInstance()).oilUI.equals("010"))
              CalculateModel.dayCalculate(model.aroma - 1); 
          }
        });
  }
  
  public ViewHolder onCreateViewHolder(ViewGroup paramViewGroup, int paramInt) {
    return new ViewHolder(LayoutInflater.from(this.context).inflate(2131427423, paramViewGroup, false));
  }
  
  private static class ViewHolder extends RecyclerView.ViewHolder {
    public TextView gradeText;
    
    public CheckBox onOffButton;
    
    public TextView repeatText;
    
    public TextView timeText;
    
    public ViewHolder(View param1View) {
      super(param1View);
      this.timeText = (TextView)param1View.findViewById(2131231310);
      this.repeatText = (TextView)param1View.findViewById(2131231156);
      this.gradeText = (TextView)param1View.findViewById(2131230975);
      this.onOffButton = (CheckBox)param1View.findViewById(2131231309);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Adapter\TimeAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */