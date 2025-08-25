package com.IAA360.ChengHao.Device.Fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.IAA360.ChengHao.Base.BaseFragment;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothInterface;
import com.IAA360.ChengHao.Device.Activity.TimeActivity;
import com.IAA360.ChengHao.Device.Adapter.AromaAdapter;
import com.IAA360.ChengHao.Device.View.HeaderView;
import com.yanzhenjie.recyclerview.OnItemClickListener;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

public class AromaFragment extends BaseFragment {
  private AromaAdapter aromaAdapter;
  
  public HeaderView headerView;
  
  private void initializeAppearance(View paramView) {
    this.aromaAdapter = new AromaAdapter(this.context);
    HeaderView headerView = new HeaderView(this.context);
    this.headerView = headerView;
    headerView.findViewById(2131230825).setVisibility(8);
    this.headerView.totalControlView.hidLayout();
    SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView)paramView.findViewById(2131231152);
    swipeRecyclerView.setOnItemClickListener(new OnItemClickListener() {
          final AromaFragment this$0;
          
          public void onItemClick(View param1View, int param1Int) {
            Intent intent = new Intent(AromaFragment.this.context, TimeActivity.class);
            intent.putExtra("index", param1Int);
            AromaFragment.this.startActivity(intent);
          }
        });
    swipeRecyclerView.setLayoutManager((RecyclerView.LayoutManager)new LinearLayoutManager(this.context));
    swipeRecyclerView.addHeaderView((View)this.headerView);
    swipeRecyclerView.setAdapter((RecyclerView.Adapter)this.aromaAdapter);
  }
  
  private void initializeDataSource() {
    this.bluetoothManager.setDeviceControl(new BluetoothInterface.DeviceControl() {
          final AromaFragment this$0;
          
          public void deviceControl(byte[] param1ArrayOfbyte) {
            AromaFragment.this.aromaAdapter.notifyDataSetChanged();
          }
        });
    this.bluetoothManager.setEssentialOilInfo(new BluetoothInterface.EssentialOilInfo() {
          final AromaFragment this$0;
          
          public void essentialOilInfo() {
            AromaFragment.this.aromaAdapter.notifyDataSetChanged();
          }
        });
  }
  
  public View onCreateView(LayoutInflater paramLayoutInflater, ViewGroup paramViewGroup, Bundle paramBundle) {
    View view = paramLayoutInflater.inflate(2131427411, null);
    initializeAppearance(view);
    initializeDataSource();
    return view;
  }
  
  public void onStart() {
    super.onStart();
    this.aromaAdapter.notifyDataSetChanged();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Fragments\AromaFragment.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */