package com.IAA360.ChengHao.WifiVersion.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.IAA360.ChengHao.Base.BaseFragment;
import com.IAA360.ChengHao.CustomView.EditViewLayout;
import java.util.HashMap;

public class AddResultFragment extends BaseFragment {
  public EditViewLayout deviceName;
  
  private ImageView imageView;
  
  private TextView textView;
  
  public void bindingState(String paramString1, String paramString2) {
    int i;
    EditViewLayout editViewLayout = this.deviceName;
    if (paramString1 == null) {
      i = 8;
    } else {
      i = 0;
    } 
    editViewLayout.setVisibility(i);
    ImageView imageView = this.imageView;
    if (paramString1 == null) {
      i = 2131165277;
    } else {
      i = 2131165278;
    } 
    imageView.setImageResource(i);
    if (paramString1 != null) {
      this.infoModel.iotId = paramString1;
      this.textView.setText(2131623973);
      (new HashMap<String, String>()).put("iotId", paramString1);
    } else {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(this.context.getString(2131623969));
      stringBuilder.append("\n");
      stringBuilder.append(paramString2);
      String str = stringBuilder.toString();
      this.textView.setText(str);
    } 
  }
  
  public View onCreateView(LayoutInflater paramLayoutInflater, ViewGroup paramViewGroup, Bundle paramBundle) {
    View view = paramLayoutInflater.inflate(2131427410, null);
    this.imageView = (ImageView)view.findViewById(2131231000);
    this.textView = (TextView)view.findViewById(2131231293);
    this.deviceName = (EditViewLayout)view.findViewById(2131230900);
    return view;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Fragments\AddResultFragment.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */