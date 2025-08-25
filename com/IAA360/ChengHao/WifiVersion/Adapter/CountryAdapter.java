package com.IAA360.ChengHao.WifiVersion.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.IAA360.ChengHao.WifiVersion.Model.CountryModel;
import java.util.List;

public class CountryAdapter extends BaseAdapter {
  private final Context context;
  
  public List<CountryModel> dataSourceList;
  
  public CountryModel selectItem;
  
  public CountryAdapter(Context paramContext) {
    this.context = paramContext;
    this.dataSourceList = CountryModel.getCountryList(paramContext);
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
    boolean bool = false;
    if (paramView == null) {
      paramView = LayoutInflater.from(this.context).inflate(2131427416, paramViewGroup, false);
      viewHolder = new ViewHolder(paramView);
      paramView.setTag(viewHolder);
    } else {
      viewHolder = (ViewHolder)paramView.getTag();
    } 
    CountryModel countryModel = this.dataSourceList.get(paramInt);
    viewHolder.nameText.setText(countryModel.name);
    viewHolder.codeText.setText(countryModel.areaCode);
    View view = viewHolder.view;
    paramInt = bool;
    if (countryModel == this.selectItem)
      paramInt = ContextCompat.getColor(this.context, 2131034209); 
    view.setBackgroundColor(paramInt);
    return paramView;
  }
  
  private static class ViewHolder {
    private final TextView codeText;
    
    private final TextView nameText;
    
    private final View view;
    
    public ViewHolder(View param1View) {
      this.view = param1View;
      this.nameText = (TextView)param1View.findViewById(2131231269);
      this.codeText = (TextView)param1View.findViewById(2131231268);
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Adapter\CountryAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */