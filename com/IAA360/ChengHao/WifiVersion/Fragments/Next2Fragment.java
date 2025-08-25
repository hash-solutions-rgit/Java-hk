package com.IAA360.ChengHao.WifiVersion.Fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import com.IAA360.ChengHao.CustomView.EditViewLayout;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Adapter.WifiNameAdapter;
import java.util.List;

public class Next2Fragment extends Fragment {
  public String BSSID;
  
  private Context context;
  
  private WifiNameAdapter nameAdapter;
  
  private EditText wifiNameText;
  
  private EditText wifiPasswordText;
  
  private void initializeAppearance(View paramView) {
    this.nameAdapter = new WifiNameAdapter(this.context);
    this.wifiNameText = ((EditViewLayout)paramView.findViewById(2131231354)).editText;
    this.wifiPasswordText = ((EditViewLayout)paramView.findViewById(2131231355)).editText;
    final ListView listView = (ListView)paramView.findViewById(2131231042);
    final ImageView imageView = (ImageView)paramView.findViewById(2131231007);
    if ((Global.getInstance()).languageModel.fileName.equals("ar")) {
      imageView.setRotation(180.0F);
      this.wifiNameText.setGravity(8388629);
    } 
    this.wifiNameText.setFocusable(false);
    listView.setAdapter((ListAdapter)this.nameAdapter);
    imageView.setOnClickListener(new View.OnClickListener() {
          final Next2Fragment this$0;
          
          final ImageView val$imageView;
          
          final ListView val$listView;
          
          public void onClick(View param1View) {
            byte b;
            ImageView imageView = imageView;
            imageView.setSelected(imageView.isSelected() ^ true);
            ListView listView = listView;
            if (imageView.isSelected()) {
              b = 0;
            } else {
              b = 8;
            } 
            listView.setVisibility(b);
          }
        });
    listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
          final Next2Fragment this$0;
          
          final ImageView val$imageView;
          
          final ListView val$listView;
          
          public void onItemClick(AdapterView<?> param1AdapterView, View param1View, int param1Int, long param1Long) {
            SharedPreferences sharedPreferences = Next2Fragment.this.context.getSharedPreferences("appData", 0);
            Next2Fragment next2Fragment = Next2Fragment.this;
            next2Fragment.BSSID = ((ScanResult)next2Fragment.nameAdapter.dataSourceList.get(param1Int)).BSSID;
            Next2Fragment.this.wifiNameText.setText(((ScanResult)Next2Fragment.this.nameAdapter.dataSourceList.get(param1Int)).SSID);
            Next2Fragment.this.wifiPasswordText.setText(sharedPreferences.getString(Next2Fragment.this.wifiNameText.getText().toString(), ""));
            imageView.setSelected(false);
            listView.setVisibility(8);
          }
        });
  }
  
  private void initializeDataSource() {
    SharedPreferences sharedPreferences = this.context.getSharedPreferences("appData", 0);
    WifiManager wifiManager = (WifiManager)this.context.getApplicationContext().getSystemService("wifi");
    WifiInfo wifiInfo = wifiManager.getConnectionInfo();
    List list = wifiManager.getScanResults();
    this.BSSID = wifiInfo.getBSSID();
    String str = wifiInfo.getSSID().replace("\"", "");
    this.wifiNameText.setText(str);
    this.wifiPasswordText.setText(sharedPreferences.getString(this.wifiNameText.getText().toString(), ""));
    for (ScanResult scanResult : list) {
      if (scanResult.SSID.length() > 0)
        this.nameAdapter.dataSourceList.add(scanResult); 
    } 
    this.nameAdapter.notifyDataSetChanged();
  }
  
  public String getWifiName() {
    return this.wifiNameText.getText().toString();
  }
  
  public String getWifiPassword() {
    return this.wifiPasswordText.getText().toString();
  }
  
  public void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    this.context = (Context)getActivity();
  }
  
  public View onCreateView(LayoutInflater paramLayoutInflater, ViewGroup paramViewGroup, Bundle paramBundle) {
    View view = paramLayoutInflater.inflate(2131427408, null);
    initializeAppearance(view);
    initializeDataSource();
    return view;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Fragments\Next2Fragment.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */