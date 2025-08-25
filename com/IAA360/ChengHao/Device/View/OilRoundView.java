package com.IAA360.ChengHao.Device.View;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.IAA360.ChengHao.Device.Data.AromaModel;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;

public class OilRoundView extends RelativeLayout {
  private final ImageView imageView;
  
  private final TextView textView;
  
  private final View view;
  
  public OilRoundView(Context paramContext, AttributeSet paramAttributeSet) {
    super(paramContext, paramAttributeSet);
    LayoutInflater.from(paramContext).inflate(2131427504, (ViewGroup)this);
    this.textView = (TextView)findViewById(2131231290);
    this.imageView = (ImageView)findViewById(2131231009);
    this.view = findViewById(2131231339);
  }
  
  public void setOilAmount(AromaModel paramAromaModel) {
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    if (paramAromaModel.total > 0 || deviceInfoModel.battery) {
      ImageView.ScaleType scaleType;
      int i;
      float f2 = paramAromaModel.remainder / paramAromaModel.total;
      float f1 = f2;
      if (deviceInfoModel.battery) {
        f1 = f2;
        if (deviceInfoModel.roundBattery)
          f1 = (DeviceInfoModel.getInstance()).batteryAmount / 100.0F; 
      } 
      ViewGroup.LayoutParams layoutParams1 = getLayoutParams();
      ViewGroup.LayoutParams layoutParams2 = this.view.getLayoutParams();
      layoutParams2.height = (int)(layoutParams1.height * f1);
      this.view.setLayoutParams(layoutParams2);
      int j = (int)(100.0F * f1);
      TextView textView = this.textView;
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(j);
      stringBuilder.append("%");
      textView.setText(stringBuilder.toString());
      ImageView imageView2 = this.imageView;
      if (f1 > 0.84D) {
        scaleType = ImageView.ScaleType.FIT_XY;
      } else {
        scaleType = ImageView.ScaleType.FIT_END;
      } 
      imageView2.setScaleType(scaleType);
      ImageView imageView1 = this.imageView;
      if (j > 10) {
        i = 2131165374;
      } else {
        i = 2131165375;
      } 
      imageView1.setImageResource(i);
      View view = this.view;
      if (j > 10) {
        i = Color.argb(255, 0, 0, 0);
      } else {
        i = Color.argb(255, 255, 96, 87);
      } 
      view.setBackgroundColor(i);
      if (j > 10) {
        i = Color.argb(127, 0, 0, 0);
      } else {
        i = Color.argb(255, 228, 219, 214);
      } 
      setBackgroundColor(i);
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\View\OilRoundView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */