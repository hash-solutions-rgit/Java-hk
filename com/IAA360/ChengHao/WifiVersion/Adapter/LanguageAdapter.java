package com.IAA360.ChengHao.WifiVersion.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Model.LanguageModel;
import java.util.List;

public class LanguageAdapter extends BaseAdapter {
  private final Context context;
  
  public List<LanguageModel> dataSourceList;
  
  public LanguageAdapter(Context paramContext) {
    this.context = paramContext;
    this.dataSourceList = LanguageModel.getLanguageList();
  }
  
  public int getCount() {
    return this.dataSourceList.size();
  }
  
  public Object getItem(int paramInt) {
    return null;
  }
  
  public long getItemId(int paramInt) {
    return paramInt;
  }
  
  public View getView(int paramInt, View paramView, ViewGroup paramViewGroup) {
    ViewHolder viewHolder;
    if (paramView == null) {
      paramView = LayoutInflater.from(this.context).inflate(2131427421, paramViewGroup, false);
      viewHolder = new ViewHolder(paramView);
      paramView.setTag(viewHolder);
    } else {
      viewHolder = (ViewHolder)paramView.getTag();
    } 
    LanguageModel languageModel = this.dataSourceList.get(paramInt);
    viewHolder.textView.setText(languageModel.name);
    if (languageModel.name.equals((Global.getInstance()).languageModel.name)) {
      viewHolder.imageView.setImageResource(2131165294);
    } else {
      viewHolder.imageView.setImageDrawable(null);
    } 
    return paramView;
  }
  
  private static class ViewHolder {
    private final ImageView imageView;
    
    private final TextView textView;
    
    public ViewHolder(View param1View) {
      this.textView = (TextView)param1View.findViewById(2131231278);
      this.imageView = (ImageView)param1View.findViewById(2131231000);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Adapter\LanguageAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */