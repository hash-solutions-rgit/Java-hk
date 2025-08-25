package com.IAA360.ChengHao.Device.Activity;

import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Device.Adapter.ControlAdapter;
import com.IAA360.ChengHao.Device.Data.WifiDataModel;
import com.IAA360.ChengHao.Device.Fragments.AboutFragment;
import com.IAA360.ChengHao.Device.Fragments.AromaFragment;
import com.IAA360.ChengHao.Device.Fragments.ControlFragment;
import com.IAA360.ChengHao.Other.Global;
import java.util.ArrayList;
import java.util.List;

public class DeviceControlActivity extends BaseActivity {
  private AromaFragment aromaFragment;
  
  private ControlFragment controlFragment;
  
  private void initializeAppearance() {
    final ViewPager viewPager = (ViewPager)findViewById(2131231344);
    RadioGroup radioGroup = (RadioGroup)findViewById(2131230872);
    final RadioButton setButton = (RadioButton)findViewById(2131231201);
    final RadioButton aboutButton = (RadioButton)findViewById(2131230735);
    ArrayList<AromaFragment> arrayList = new ArrayList();
    if (this.deviceInfo.manyAroma) {
      AromaFragment aromaFragment = new AromaFragment();
      this.aromaFragment = aromaFragment;
      arrayList.add(aromaFragment);
    } else {
      ControlFragment controlFragment = new ControlFragment();
      this.controlFragment = controlFragment;
      arrayList.add(controlFragment);
    } 
    arrayList.add(new AboutFragment());
    viewPager.setAdapter((PagerAdapter)new ControlAdapter(getSupportFragmentManager(), 1, arrayList));
    radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
          final DeviceControlActivity this$0;
          
          final ViewPager val$viewPager;
          
          public void onCheckedChanged(RadioGroup param1RadioGroup, int param1Int) {
            if (param1Int == 2131231201) {
              viewPager.setCurrentItem(0);
            } else if (param1Int == 2131230735) {
              viewPager.setCurrentItem(1);
            } 
          }
        });
    viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
          final DeviceControlActivity this$0;
          
          final RadioButton val$aboutButton;
          
          final RadioButton val$setButton;
          
          public void onPageScrollStateChanged(int param1Int) {}
          
          public void onPageScrolled(int param1Int1, float param1Float, int param1Int2) {}
          
          public void onPageSelected(int param1Int) {
            if (param1Int == 0) {
              setButton.setChecked(true);
              DeviceControlActivity.this.titleView.setRightButtonText(2131624156);
            } else {
              aboutButton.setChecked(true);
              DeviceControlActivity.this.titleView.setRightButtonText("");
            } 
          }
        });
  }
  
  private void initializeDataSource() {
    this.titleView.setTitleText(2131623998);
    this.titleView.setRightButtonText(2131624156);
    if ((Global.getInstance()).version > 1)
      WifiDataModel.writeWifiData("U"); 
  }
  
  public void leftButtonClick() {
    if ((Global.getInstance()).version == 1) {
      Global.getInstance().removeForActivity(1);
    } else {
      Global.getInstance().removeForActivity((Global.getInstance()).activities.size() - 1);
    } 
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427363);
    initializeAppearance();
    initializeDataSource();
  }
  
  public void rightButtonClick() {
    final ArrayList list = new ArrayList();
    if (this.deviceInfo.manyAroma) {
      arrayList.addAll(this.aromaFragment.headerView.saveName());
    } else {
      arrayList.addAll(this.controlFragment.headerView.saveName());
      arrayList.addAll(this.controlFragment.headerView.oilView.saveOilData());
    } 
    (new Thread(new Runnable() {
          final DeviceControlActivity this$0;
          
          final List val$list;
          
          public void run() {
            try {
              for (byte[] arrayOfByte : list) {
                BluetoothManager.getInstance().writeData(arrayOfByte);
                Thread.sleep(200L);
              } 
            } catch (InterruptedException interruptedException) {
              interruptedException.printStackTrace();
            } 
          }
        })).start();
    ((InputMethodManager)getSystemService("input_method")).hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Activity\DeviceControlActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */