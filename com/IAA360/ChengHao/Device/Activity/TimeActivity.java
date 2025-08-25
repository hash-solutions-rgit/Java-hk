package com.IAA360.ChengHao.Device.Activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Device.Adapter.TimeAdapter;
import com.IAA360.ChengHao.Device.Data.AromaModel;
import com.IAA360.ChengHao.Device.Data.DeviceTimeModel;
import com.IAA360.ChengHao.Device.View.HeaderView;
import com.yanzhenjie.recyclerview.OnItemClickListener;
import com.yanzhenjie.recyclerview.OnItemMenuClickListener;
import com.yanzhenjie.recyclerview.SwipeMenu;
import com.yanzhenjie.recyclerview.SwipeMenuBridge;
import com.yanzhenjie.recyclerview.SwipeMenuCreator;
import com.yanzhenjie.recyclerview.SwipeMenuItem;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TimeActivity extends BaseActivity implements View.OnClickListener {
  private View footerView;
  
  private HeaderView headerView;
  
  private int index;
  
  private SwipeRecyclerView recyclerView;
  
  private TimeAdapter timeAdapter;
  
  private void initializeAppearance() {
    this.footerView = View.inflate((Context)this, 2131427498, null);
    this.headerView = new HeaderView((Context)this);
    this.timeAdapter = new TimeAdapter((Context)this);
    this.recyclerView = (SwipeRecyclerView)findViewById(2131231151);
    this.headerView.findViewById(2131230901).setVisibility(8);
    this.headerView.findViewById(2131231319).setVisibility(8);
    this.headerView.findViewById(2131231119).setVisibility(0);
    if (this.deviceInfo.fan)
      this.headerView.oilView.totalControlView.fanSwitch.setVisibility(0); 
    this.headerView.oilView.totalControlView.powerSwitch.setVisibility(8);
    if (!this.deviceInfo.oil) {
      LinearLayout linearLayout = (LinearLayout)this.headerView.findViewById(2131231119);
      linearLayout.findViewById(2131231027).setVisibility(8);
      linearLayout.findViewById(2131230826).setVisibility(8);
    } 
    this.headerView.oilView.totalControlView.hidLayout();
    SwipeMenuCreator swipeMenuCreator = new SwipeMenuCreator() {
        final TimeActivity this$0;
        
        public void onCreateMenu(SwipeMenu param1SwipeMenu1, SwipeMenu param1SwipeMenu2, int param1Int) {
          param1SwipeMenu2.setOrientation(0);
          SwipeMenuItem swipeMenuItem = new SwipeMenuItem((Context)TimeActivity.this);
          swipeMenuItem.setHeight(-1);
          swipeMenuItem.setText(2131624005);
          swipeMenuItem.setBackgroundColor(-65536);
          swipeMenuItem.setTextColor(-1);
          param1SwipeMenu2.addMenuItem(swipeMenuItem);
        }
      };
    this.recyclerView.setSwipeMenuCreator(swipeMenuCreator);
    this.recyclerView.setOnItemMenuClickListener(new OnItemMenuClickListener() {
          final TimeActivity this$0;
          
          public void onItemClick(SwipeMenuBridge param1SwipeMenuBridge, int param1Int) {
            param1SwipeMenuBridge.closeMenu();
            ((DeviceTimeModel)TimeActivity.this.timeAdapter.dataSourceList.get(param1Int)).deleteTime();
            TimeActivity.this.timeAdapter.dataSourceList.remove(param1Int);
            TimeActivity.this.timeAdapter.notifyDataSetChanged();
            if (TimeActivity.this.timeAdapter.dataSourceList.size() == 0)
              TimeActivity.this.recyclerView.addFooterView(TimeActivity.this.footerView); 
          }
        });
    this.recyclerView.setOnItemClickListener(new OnItemClickListener() {
          final TimeActivity this$0;
          
          public void onItemClick(View param1View, int param1Int) {
            Intent intent = new Intent((Context)TimeActivity.this, SetWorkActivity.class);
            intent.putExtra("time", TimeActivity.this.timeAdapter.dataSourceList.get(param1Int));
            TimeActivity.this.startActivityForResult(intent, 1);
          }
        });
    this.recyclerView.setLayoutManager((RecyclerView.LayoutManager)new LinearLayoutManager((Context)this));
    this.recyclerView.addHeaderView((View)this.headerView);
    this.recyclerView.setAdapter((RecyclerView.Adapter)this.timeAdapter);
    this.headerView.findViewById(2131230825).setOnClickListener(this);
    this.footerView.findViewById(2131230825).setOnClickListener(this);
  }
  
  private void initializeDataSource() {
    this.index = getIntent().getIntExtra("index", 0);
    AromaModel aromaModel = this.deviceInfo.aromaModelList.get(this.index);
    this.headerView.oilView.setAromaModel(aromaModel);
    this.headerView.oilView.totalControlView.setAromaModel(aromaModel);
    this.titleView.setTitleText(aromaModel.name);
    this.titleView.setRightButtonText(2131624156);
    this.timeAdapter.dataSourceList = aromaModel.showTimeList;
    this.timeAdapter.notifyDataSetChanged();
    if (this.timeAdapter.dataSourceList.size() == 0)
      this.recyclerView.addFooterView(this.footerView); 
  }
  
  public void onClick(View paramView) {
    if (paramView.getId() == 2131230825)
      if (((AromaModel)this.deviceInfo.aromaModelList.get(this.index)).showTimeList.size() < 5) {
        Iterator<DeviceTimeModel> iterator = ((AromaModel)this.deviceInfo.aromaModelList.get(this.index)).allTimeList.iterator();
        while (iterator.hasNext()) {
          DeviceTimeModel deviceTimeModel = iterator.next();
          if (!deviceTimeModel.show) {
            Intent intent = new Intent((Context)this, SetWorkActivity.class);
            intent.putExtra("time", (Serializable)deviceTimeModel);
            startActivityForResult(intent, 1);
            break;
          } 
        } 
      } else {
        Toast.makeText((Context)this, 2131624070, 1).show();
      }  
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427383);
    initializeAppearance();
    initializeDataSource();
  }
  
  protected void onRestart() {
    super.onRestart();
    this.timeAdapter.notifyDataSetChanged();
    if (this.timeAdapter.dataSourceList.size() > 0)
      this.recyclerView.removeFooterView(this.footerView); 
  }
  
  public void rightButtonClick() {
    final ArrayList list = new ArrayList();
    arrayList.addAll(this.headerView.oilView.saveOilData());
    (new Thread(new Runnable() {
          final TimeActivity this$0;
          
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
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Activity\TimeActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */