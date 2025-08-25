package com.IAA360.ChengHao.Device.Fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.IAA360.ChengHao.Base.BaseFragment;
import com.IAA360.ChengHao.BlueVersion.Activity.ChangePasswordActivity;
import com.IAA360.ChengHao.Device.Adapter.AboutAdapter;
import com.IAA360.ChengHao.Other.Global;

public class AboutFragment extends BaseFragment {
  public View onCreateView(LayoutInflater paramLayoutInflater, ViewGroup paramViewGroup, Bundle paramBundle) {
    View view = paramLayoutInflater.inflate(2131427407, null);
    Button button = (Button)view.findViewById(2131230850);
    ((ListView)view.findViewById(2131230738)).setAdapter((ListAdapter)new AboutAdapter(this.context));
    button.setOnClickListener(new View.OnClickListener() {
          final AboutFragment this$0;
          
          public void onClick(View param1View) {
            Intent intent = new Intent(AboutFragment.this.context, ChangePasswordActivity.class);
            AboutFragment.this.startActivity(intent);
          }
        });
    if ((Global.getInstance()).version > 1)
      button.setVisibility(8); 
    return view;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Fragments\AboutFragment.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */