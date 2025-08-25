package com.IAA360.ChengHao.Device.Fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.IAA360.ChengHao.Base.BaseFragment;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothInterface;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.Device.Activity.SetWorkActivity;
import com.IAA360.ChengHao.Device.Adapter.TimeAdapter;
import com.IAA360.ChengHao.Device.Data.AromaModel;
import com.IAA360.ChengHao.Device.Data.DeviceInfoModel;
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
import java.util.Iterator;

public class ControlFragment extends BaseFragment implements View.OnClickListener {
  private View footerView;
  
  public HeaderView headerView;
  
  private SwipeRecyclerView recyclerView;
  
  private TimeAdapter timeAdapter;
  
  private void initializeAppearance(View paramView) {
    this.timeAdapter = new TimeAdapter(this.context);
    this.headerView = new HeaderView(this.context);
    this.footerView = View.inflate(this.context, 2131427498, null);
    this.recyclerView = (SwipeRecyclerView)paramView.findViewById(2131231151);
    this.footerView.findViewById(2131230825).setOnClickListener(this);
    this.headerView.findViewById(2131230825).setOnClickListener(this);
    SwipeMenuCreator swipeMenuCreator = new SwipeMenuCreator() {
        final ControlFragment this$0;
        
        public void onCreateMenu(SwipeMenu param1SwipeMenu1, SwipeMenu param1SwipeMenu2, int param1Int) {
          param1SwipeMenu2.setOrientation(0);
          SwipeMenuItem swipeMenuItem = new SwipeMenuItem(ControlFragment.this.context);
          swipeMenuItem.setHeight(-1);
          swipeMenuItem.setText(2131624005);
          swipeMenuItem.setBackgroundColor(-65536);
          swipeMenuItem.setTextColor(-1);
          param1SwipeMenu2.addMenuItem(swipeMenuItem);
        }
      };
    this.recyclerView.setSwipeMenuCreator(swipeMenuCreator);
    this.recyclerView.setOnItemMenuClickListener(new OnItemMenuClickListener() {
          final ControlFragment this$0;
          
          public void onItemClick(SwipeMenuBridge param1SwipeMenuBridge, int param1Int) {
            param1SwipeMenuBridge.closeMenu();
            ((DeviceTimeModel)ControlFragment.this.timeAdapter.dataSourceList.get(param1Int)).deleteTime();
            ControlFragment.this.timeAdapter.dataSourceList.remove(param1Int);
            ControlFragment.this.timeAdapter.notifyDataSetChanged();
            if (ControlFragment.this.timeAdapter.dataSourceList.size() == 0)
              ControlFragment.this.recyclerView.addFooterView(ControlFragment.this.footerView); 
          }
        });
    this.recyclerView.setOnItemClickListener(new OnItemClickListener() {
          final ControlFragment this$0;
          
          public void onItemClick(View param1View, int param1Int) {
            Intent intent = new Intent(ControlFragment.this.context, SetWorkActivity.class);
            intent.putExtra("time", ControlFragment.this.timeAdapter.dataSourceList.get(param1Int));
            ControlFragment.this.startActivityForResult(intent, 1);
          }
        });
    this.recyclerView.setLayoutManager((RecyclerView.LayoutManager)new LinearLayoutManager(this.context));
    this.recyclerView.addHeaderView((View)this.headerView);
    this.recyclerView.addFooterView(this.footerView);
    this.recyclerView.setAdapter((RecyclerView.Adapter)this.timeAdapter);
  }
  
  private void initializeDataSource() {
    final AromaModel aromaModel = this.infoModel.getAromaModel(0);
    this.headerView.oilView.setAromaModel(aromaModel);
    this.headerView.totalControlView.setAromaModel(aromaModel);
    this.timeAdapter.dataSourceList = aromaModel.showTimeList;
    this.timeAdapter.notifyDataSetChanged();
    this.bluetoothManager.setDeviceControl(new BluetoothInterface.DeviceControl() {
          final ControlFragment this$0;
          
          final AromaModel val$aromaModel;
          
          public void deviceControl(byte[] param1ArrayOfbyte) {
            AromaModel aromaModel = ControlFragment.this.infoModel.getAromaModel(0);
            ControlFragment.this.timeAdapter.dataSourceList = aromaModel.showTimeList;
            ControlFragment.this.timeAdapter.notifyDataSetChanged();
            if (aromaModel.showTimeList.size() > 0)
              ControlFragment.this.recyclerView.removeFooterView(ControlFragment.this.footerView); 
            if (ControlFragment.this.infoModel.blueVersion == 3.0D && ((DeviceTimeModel)aromaModel.allTimeList.get(0)).index == 1) {
              ControlFragment.this.headerView.oilView.setAromaModel(aromaModel);
              ControlFragment.this.headerView.totalControlView.setAromaModel(aromaModel);
            } 
          }
        });
    if (this.infoModel.blueVersion == 2.0D)
      BluetoothManager.getInstance().writeData(new byte[] { -127 }); 
  }
  
  public void onClick(View paramView) {
    if (paramView.getId() == 2131230825)
      if (((AromaModel)this.infoModel.aromaModelList.get(0)).showTimeList.size() < 5) {
        Iterator<DeviceTimeModel> iterator = ((AromaModel)this.infoModel.aromaModelList.get(0)).allTimeList.iterator();
        while (iterator.hasNext()) {
          DeviceTimeModel deviceTimeModel = iterator.next();
          if (!deviceTimeModel.show) {
            Intent intent = new Intent(this.context, SetWorkActivity.class);
            intent.putExtra("time", (Serializable)deviceTimeModel);
            startActivityForResult(intent, 1);
            break;
          } 
        } 
      } else {
        Toast.makeText(this.context, 2131624070, 1).show();
      }  
  }
  
  public View onCreateView(LayoutInflater paramLayoutInflater, ViewGroup paramViewGroup, Bundle paramBundle) {
    View view = paramLayoutInflater.inflate(2131427412, null);
    initializeAppearance(view);
    initializeDataSource();
    return view;
  }
  
  public void onStart() {
    super.onStart();
    this.timeAdapter.notifyDataSetChanged();
    if (this.timeAdapter.dataSourceList.size() > 0)
      this.recyclerView.removeFooterView(this.footerView); 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Fragments\ControlFragment.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */