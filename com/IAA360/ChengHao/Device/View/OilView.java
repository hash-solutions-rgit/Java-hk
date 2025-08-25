package com.IAA360.ChengHao.Device.View;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothInterface;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.CustomView.EditAmountView;
import com.IAA360.ChengHao.Device.Data.AromaModel;
import com.IAA360.ChengHao.Device.Data.BtDataModel;
import com.IAA360.ChengHao.Device.Data.CalculateModel;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
import com.IAA360.ChengHao.Device.Data.WifiDataModel;
import com.IAA360.ChengHao.Other.Global;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class OilView implements View.OnClickListener {
  private AromaModel aromaModel;
  
  private EditText aromaName;
  
  private EditAmountView batteryAmount;
  
  private final Context context;
  
  private EditAmountView dayAmount;
  
  private final DeviceInfoModel deviceInfoModel;
  
  private EditAmountView fogAmount;
  
  private CheckBox fogSwitch;
  
  private EditAmountView oilRemain;
  
  private OilRoundView oilRoundView;
  
  private EditAmountView oilTotal;
  
  public TotalControlView totalControlView;
  
  public OilView(Context paramContext, View paramView) {
    this.context = paramContext;
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    this.deviceInfoModel = deviceInfoModel;
    initializeAppearance(paramView);
    if (!deviceInfoModel.manyAroma)
      initializeDataSource(); 
  }
  
  private void initAromaNameLayout(View paramView) {
    this.fogSwitch = (CheckBox)paramView.findViewById(2131230961);
    this.aromaName = (EditText)paramView.findViewById(2131230923);
    paramView.findViewById(2131230831).setOnClickListener(this);
    if (this.deviceInfoModel.manyAroma) {
      this.fogSwitch.setOnClickListener(this);
    } else {
      this.fogSwitch.setVisibility(8);
    } 
  }
  
  private void initializeAppearance(View paramView) {
    LinearLayout linearLayout1 = (LinearLayout)paramView.findViewById(2131231117);
    LinearLayout linearLayout2 = (LinearLayout)paramView.findViewById(2131230800);
    this.totalControlView = new TotalControlView(this.context, (LinearLayout)paramView.findViewById(2131231244));
    this.oilRoundView = (OilRoundView)paramView.findViewById(2131231121);
    initAromaNameLayout((View)linearLayout2);
    if (!this.deviceInfoModel.oilUI.equals("010")) {
      this.totalControlView.hidLayout();
      paramView.findViewById(2131230826).setVisibility(8);
    } 
    if (this.deviceInfoModel.blueVersion == 2.0D || (this.deviceInfoModel.battery && this.deviceInfoModel.roundBattery)) {
      linearLayout2.setVisibility(8);
      linearLayout1.setGravity(16);
    } 
    if (this.deviceInfoModel.battery && this.deviceInfoModel.roundBattery) {
      this.batteryAmount = (EditAmountView)LayoutInflater.from(this.context).inflate(2131427494, (ViewGroup)linearLayout1).findViewById(2131230811);
    } else {
      View view;
      if (this.deviceInfoModel.oilUI.equals("010")) {
        view = LayoutInflater.from(this.context).inflate(2131427499, (ViewGroup)linearLayout1);
        this.fogAmount = (EditAmountView)view.findViewById(2131230960);
        this.oilRemain = (EditAmountView)view.findViewById(2131231120);
        this.dayAmount = (EditAmountView)view.findViewById(2131231153);
        this.fogAmount.pointLimit();
        paramView.findViewById(2131230826).setOnClickListener(this);
      } else if (this.deviceInfoModel.oilUI.equals("100")) {
        linearLayout2.setVisibility(8);
        view.setGravity(16);
        initAromaNameLayout(LayoutInflater.from(this.context).inflate(2131427496, (ViewGroup)view));
      } else {
        paramView = LayoutInflater.from(this.context).inflate(2131427503, (ViewGroup)view);
        this.oilTotal = (EditAmountView)paramView.findViewById(2131231122);
        EditAmountView editAmountView = (EditAmountView)paramView.findViewById(2131231120);
        this.oilRemain = editAmountView;
        editAmountView.setEditState(this.deviceInfoModel.oilUI.equals("011"));
      } 
    } 
  }
  
  private void initializeDataSource() {
    BluetoothManager.getInstance().setEssentialOilInfo(new BluetoothInterface.EssentialOilInfo() {
          final OilView this$0;
          
          public void essentialOilInfo() {
            OilView.this.updateOilAmount();
          }
        });
    BluetoothManager.getInstance().setOilCalculate(new BluetoothInterface.OilCalculate() {
          final OilView this$0;
          
          public void oilCalculate(byte[] param1ArrayOfbyte) {
            OilView.this.updateOilAmount();
          }
        });
  }
  
  private void updateOilAmount() {
    AromaModel aromaModel = this.aromaModel;
    if (aromaModel != null) {
      this.aromaName.setText(aromaModel.name);
      this.oilRoundView.setOilAmount(this.aromaModel);
      EditAmountView editAmountView = this.oilRemain;
      if (editAmountView != null)
        editAmountView.maxValueLimit(this.aromaModel.total); 
      if (this.deviceInfoModel.battery && this.deviceInfoModel.roundBattery) {
        this.batteryAmount.setAmount(String.valueOf(this.deviceInfoModel.batteryAmount));
      } else if (this.deviceInfoModel.oil) {
        if (this.deviceInfoModel.oilUI.equals("010")) {
          try {
            this.fogAmount.setAmount(String.valueOf(this.aromaModel.fogAmount));
            this.oilRemain.setAmount(String.valueOf(this.aromaModel.remainder));
            this.dayAmount.setAmount(String.valueOf(this.aromaModel.day));
          } catch (Exception exception) {}
        } else if (!this.deviceInfoModel.oilUI.equals("100")) {
          this.oilTotal.setAmount(String.valueOf(this.aromaModel.total));
          this.oilRemain.setAmount(String.valueOf(this.aromaModel.remainder));
        } 
      } 
    } 
  }
  
  public void onClick(View paramView) {
    if (paramView.getId() == 2131230961) {
      this.aromaModel.totalFog = this.fogSwitch.isChecked();
      if ((Global.getInstance()).version == 1) {
        this.aromaModel.writeTotalOnOff();
      } else {
        WifiDataModel.writeWifiData("L");
      } 
      if (this.deviceInfoModel.oilUI.equals("010"))
        CalculateModel.dayCalculate(this.aromaModel.index - 1); 
    } else {
      EditText editText;
      if (paramView.getId() == 2131230831) {
        this.aromaName.setFocusableInTouchMode(true);
        this.aromaName.requestFocus();
        ((InputMethodManager)this.aromaName.getContext().getSystemService("input_method")).showSoftInput((View)this.aromaName, 0);
        editText = this.aromaName;
        editText.setSelection(editText.getText().length());
      } else if (editText.getId() == 2131230826) {
        CalibrateDialog calibrateDialog = new CalibrateDialog(this.context, this.aromaModel);
        calibrateDialog.show();
        calibrateDialog.listener = new CalibrateDialog.OnClickListener() {
            final OilView this$0;
            
            public void clickListener() {
              OilView.this.updateOilAmount();
            }
          };
      } 
    } 
  }
  
  public List<byte[]> saveOilData() {
    StringBuffer stringBuffer = new StringBuffer();
    ArrayList<byte[]> arrayList = new ArrayList();
    if (!this.aromaName.getText().toString().isEmpty() && !this.aromaName.getText().toString().equals(this.aromaModel.name)) {
      this.aromaModel.name = this.aromaName.getText().toString();
      if ((this.aromaModel.name.getBytes(StandardCharsets.UTF_8)).length <= 16) {
        if ((Global.getInstance()).version == 1) {
          arrayList.add(BtDataModel.writeOilName());
        } else {
          stringBuffer.append("S");
        } 
      } else {
        Toast.makeText(this.context, 2131624053, 1).show();
      } 
    } 
    if (this.deviceInfoModel.oilUI.equals("010")) {
      if (!this.fogAmount.getAmount().isEmpty() && !this.oilRemain.getAmount().isEmpty() && (Integer.parseInt(this.oilRemain.getAmount()) != this.aromaModel.remainder || Float.parseFloat(this.fogAmount.getAmount()) != this.aromaModel.fogAmount)) {
        this.aromaModel.remainder = Integer.parseInt(this.oilRemain.getAmount());
        this.aromaModel.fogAmount = Float.parseFloat(this.fogAmount.getAmount());
        CalculateModel.dayCalculate(this.aromaModel.index - 1);
        updateOilAmount();
        if ((Global.getInstance()).version == 1) {
          arrayList.addAll(BtDataModel.writeOilCalculate());
        } else {
          stringBuffer.append("~a~J");
        } 
      } 
    } else if (this.deviceInfoModel.oilUI.equals("011")) {
      int i = Integer.parseInt(this.oilRemain.getAmount());
      if (this.aromaModel.remainder != i) {
        this.aromaModel.remainder = i;
        updateOilAmount();
        if ((Global.getInstance()).version == 1) {
          byte[] arrayOfByte = BtDataModel.writeOilAmount();
          if (arrayOfByte != null)
            arrayList.add(arrayOfByte); 
        } else {
          stringBuffer.append("~J");
        } 
      } 
    } 
    if (!stringBuffer.toString().isEmpty() && (Global.getInstance()).version > 1)
      WifiDataModel.writeWifiData(stringBuffer.toString()); 
    return (List<byte[]>)arrayList;
  }
  
  public void setAromaModel(AromaModel paramAromaModel) {
    this.aromaModel = paramAromaModel;
    updateOilAmount();
    this.fogSwitch.setChecked(paramAromaModel.totalFog);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\View\OilView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */