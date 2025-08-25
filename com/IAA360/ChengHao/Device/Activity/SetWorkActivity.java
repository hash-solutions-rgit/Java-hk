package com.IAA360.ChengHao.Device.Activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.NumberPicker;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.Device.Data.AromaModel;
import com.IAA360.ChengHao.Device.Data.CalculateModel;
import com.IAA360.ChengHao.Device.Data.DeviceTimeModel;
import com.IAA360.ChengHao.Device.Data.WifiDataModel;
import com.IAA360.ChengHao.Other.Global;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SetWorkActivity extends BaseActivity implements View.OnClickListener {
  private final List<CheckBox> checkBoxList = new ArrayList<CheckBox>();
  
  private ImageView customImageView;
  
  private NumberPicker customStopPicker;
  
  private NumberPicker customWorkPicker;
  
  private TimePicker endTimePicker;
  
  private Button gradeAddButton;
  
  private ImageView gradeImageView;
  
  private Button gradeSubButton;
  
  private TextView gradeTextView;
  
  private TimePicker startTimePicker;
  
  private DeviceTimeModel timeModel;
  
  private void initializeAppearance() {
    this.startTimePicker = (TimePicker)findViewById(2131231231);
    this.endTimePicker = (TimePicker)findViewById(2131230942);
    this.gradeImageView = (ImageView)findViewById(2131230971);
    this.customImageView = (ImageView)findViewById(2131230878);
    this.gradeTextView = (TextView)findViewById(2131230972);
    this.customWorkPicker = (NumberPicker)findViewById(2131230882);
    this.customStopPicker = (NumberPicker)findViewById(2131230881);
    this.gradeAddButton = (Button)findViewById(2131230970);
    this.gradeSubButton = (Button)findViewById(2131230974);
    this.checkBoxList.add((CheckBox)findViewById(2131231165));
    this.checkBoxList.add((CheckBox)findViewById(2131230964));
    this.checkBoxList.add((CheckBox)findViewById(2131231305));
    this.checkBoxList.add((CheckBox)findViewById(2131231352));
    this.checkBoxList.add((CheckBox)findViewById(2131231329));
    this.checkBoxList.add((CheckBox)findViewById(2131231075));
    this.checkBoxList.add((CheckBox)findViewById(2131231239));
    this.gradeAddButton.setOnClickListener(this);
    this.gradeSubButton.setOnClickListener(this);
    findViewById(2131230973).setOnClickListener(this);
    findViewById(2131230880).setOnClickListener(this);
  }
  
  private void initializeDataSource() {
    boolean bool;
    this.titleView.setTitleText(2131624203);
    this.titleView.setRightButtonText(2131624156);
    this.timeModel = (DeviceTimeModel)getIntent().getSerializableExtra("time");
    TimePicker timePicker = this.startTimePicker;
    Boolean bool1 = Boolean.valueOf(true);
    timePicker.setIs24HourView(bool1);
    this.startTimePicker.setHour(this.timeModel.hourOn);
    this.startTimePicker.setMinute(this.timeModel.minuteOn);
    this.endTimePicker.setIs24HourView(bool1);
    this.endTimePicker.setHour(this.timeModel.hourOff);
    this.endTimePicker.setMinute(this.timeModel.minuteOff);
    this.gradeTextView.setText(String.valueOf(Math.max(this.timeModel.grade, 1)));
    Button button = this.gradeSubButton;
    if (this.timeModel.grade > 1) {
      bool = true;
    } else {
      bool = false;
    } 
    button.setSelected(bool);
    button = this.gradeAddButton;
    if (this.timeModel.grade < this.deviceInfo.maxGrade) {
      bool = true;
    } else {
      bool = false;
    } 
    button.setSelected(bool);
    if (this.deviceInfo.custom) {
      this.gradeImageView.setSelected(this.timeModel.customGrade ^ true);
      this.customImageView.setSelected(this.timeModel.customGrade);
      this.customWorkPicker.setMinValue(this.deviceInfo.customOnMin);
      this.customWorkPicker.setMaxValue(this.deviceInfo.customOnMax);
      this.customWorkPicker.setValue(this.timeModel.customWork);
      this.customStopPicker.setMinValue(this.deviceInfo.customOffMin);
      this.customStopPicker.setMaxValue(this.deviceInfo.customOffMax);
      this.customStopPicker.setValue(this.timeModel.customStop);
      this.customWorkPicker.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
            final SetWorkActivity this$0;
            
            public void onValueChange(NumberPicker param1NumberPicker, int param1Int1, int param1Int2) {
              SetWorkActivity.this.timeModel.customWork = param1Int2;
            }
          });
      this.customStopPicker.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
            final SetWorkActivity this$0;
            
            public void onValueChange(NumberPicker param1NumberPicker, int param1Int1, int param1Int2) {
              SetWorkActivity.this.timeModel.customStop = param1Int2;
            }
          });
    } else {
      this.gradeImageView.setVisibility(8);
      this.gradeImageView.setSelected(true);
      findViewById(2131230879).setVisibility(8);
    } 
    for (byte b = 0; b < this.checkBoxList.size(); b++) {
      CheckBox checkBox = this.checkBoxList.get(b);
      if (this.timeModel.repeat.charAt(b) == '1') {
        bool = true;
      } else {
        bool = false;
      } 
      checkBox.setChecked(bool);
    } 
    this.startTimePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() {
          final SetWorkActivity this$0;
          
          public void onTimeChanged(TimePicker param1TimePicker, int param1Int1, int param1Int2) {
            SetWorkActivity.this.timeModel.hourOn = param1Int1;
            SetWorkActivity.this.timeModel.minuteOn = param1Int2;
          }
        });
    this.endTimePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() {
          final SetWorkActivity this$0;
          
          public void onTimeChanged(TimePicker param1TimePicker, int param1Int1, int param1Int2) {
            SetWorkActivity.this.timeModel.hourOff = param1Int1;
            SetWorkActivity.this.timeModel.minuteOff = param1Int2;
          }
        });
  }
  
  public void onClick(View paramView) {
    Button button;
    int i = paramView.getId();
    boolean bool = false;
    if (i == 2131230970 || paramView.getId() == 2131230974) {
      if (this.gradeImageView.isSelected()) {
        int j = Integer.parseInt(this.gradeTextView.getText().toString());
        if (paramView.getId() == 2131230970 && j < this.deviceInfo.maxGrade) {
          i = j + 1;
        } else {
          i = j;
          if (paramView.getId() == 2131230974) {
            i = j;
            if (j > 1)
              i = j - 1; 
          } 
        } 
        this.timeModel.grade = i;
        this.gradeTextView.setText(String.valueOf(i));
        button = this.gradeSubButton;
        if (this.timeModel.grade > 1) {
          bool1 = true;
        } else {
          bool1 = false;
        } 
        button.setSelected(bool1);
        button = this.gradeAddButton;
        boolean bool1 = bool;
        if (this.timeModel.grade < this.deviceInfo.maxGrade)
          bool1 = true; 
        button.setSelected(bool1);
      } 
      return;
    } 
    if (button.getId() == 2131230973) {
      this.timeModel.customGrade = false;
      this.customImageView.setSelected(false);
      this.gradeImageView.setSelected(true);
    } else if (button.getId() == 2131230880) {
      this.timeModel.customGrade = true;
      this.customImageView.setSelected(true);
      this.gradeImageView.setSelected(false);
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427379);
    initializeAppearance();
    initializeDataSource();
  }
  
  public void rightButtonClick() {
    if (this.timeModel.hourOn > 0 || this.timeModel.minuteOn > 0 || this.timeModel.hourOff > 0 || this.timeModel.minuteOff > 0) {
      StringBuilder stringBuilder = new StringBuilder();
      Iterator<CheckBox> iterator = this.checkBoxList.iterator();
      while (iterator.hasNext()) {
        String str;
        if (((CheckBox)iterator.next()).isChecked()) {
          str = "1";
        } else {
          str = "0";
        } 
        stringBuilder.append(str);
      } 
      if (!stringBuilder.toString().equals("0000000")) {
        this.timeModel.repeat = stringBuilder.toString();
        this.timeModel.timeOnOff = true;
        this.timeModel.show = true;
        this.timeModel.grade = Integer.parseInt(this.gradeTextView.getText().toString());
        AromaModel aromaModel = this.deviceInfo.aromaModelList.get(this.timeModel.aroma - 1);
        aromaModel.allTimeList.set(this.timeModel.index - 1, this.timeModel);
        aromaModel.showTimeList.clear();
        for (DeviceTimeModel deviceTimeModel : aromaModel.allTimeList) {
          if (deviceTimeModel.show)
            aromaModel.showTimeList.add(deviceTimeModel); 
        } 
        if ((Global.getInstance()).version == 1) {
          this.timeModel.writeData();
        } else {
          WifiDataModel.writeWifiData(WifiDataModel.aromaKey[this.timeModel.aroma - 1]);
        } 
        if (this.deviceInfo.oilUI.equals("010"))
          CalculateModel.dayCalculate(this.timeModel.aroma - 1); 
        finish();
      } else {
        Toast.makeText((Context)this, 2131624166, 1).show();
      } 
      return;
    } 
    Toast.makeText((Context)this, 2131624167, 1).show();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Activity\SetWorkActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */