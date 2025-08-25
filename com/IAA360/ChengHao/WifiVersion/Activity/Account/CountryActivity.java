package com.IAA360.ChengHao.WifiVersion.Activity.Account;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.IAA360.ChengHao.Base.BaseActivity;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Adapter.CountryAdapter;
import com.IAA360.ChengHao.WifiVersion.Model.CountryModel;
import com.IAA360.ChengHao.WifiVersion.Networking.NetworkManager;

public class CountryActivity extends BaseActivity {
  private CountryAdapter adapter;
  
  private void initializeAppearance() {
    this.adapter = new CountryAdapter((Context)this);
    ListView listView = (ListView)findViewById(2131231040);
    listView.setAdapter((ListAdapter)this.adapter);
    for (byte b = 0; b < this.adapter.dataSourceList.size(); b++) {
      CountryModel countryModel = this.adapter.dataSourceList.get(b);
      if (countryModel.isoCode.equals((Global.getInstance()).country)) {
        this.adapter.selectItem = countryModel;
        listView.setSelection(b);
        this.adapter.notifyDataSetChanged();
        break;
      } 
    } 
    listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
          final CountryActivity this$0;
          
          public void onItemClick(AdapterView<?> param1AdapterView, View param1View, int param1Int, long param1Long) {
            CountryActivity.this.adapter.selectItem = CountryActivity.this.adapter.dataSourceList.get(param1Int);
            CountryActivity.this.adapter.notifyDataSetChanged();
          }
        });
  }
  
  private void initializeDataSource() {
    this.titleView.setTitleText(2131623999);
    this.titleView.setRightButtonText(2131623994);
  }
  
  protected void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
    setContentView(2131427362);
    initializeAppearance();
    initializeDataSource();
  }
  
  public void rightButtonClick() {
    if (this.adapter.selectItem != null) {
      Global global = Global.getInstance();
      global.areaCode = this.adapter.selectItem.areaCode;
      global.country = this.adapter.selectItem.isoCode;
      NetworkManager.getInstance().initRequest();
      SharedPreferences.Editor editor = getSharedPreferences("appData", 0).edit();
      editor.putString("AreaCode", global.areaCode);
      editor.putString("isoCode", global.country);
      editor.apply();
      global.removeForActivity(0);
      startActivity(new Intent((Context)this, LoginActivity.class));
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Activity\Account\CountryActivity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */