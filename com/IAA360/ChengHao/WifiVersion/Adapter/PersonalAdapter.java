package com.IAA360.ChengHao.WifiVersion.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.IAA360.ChengHao.Other.Global;
import com.IAA360.ChengHao.WifiVersion.Activity.Me.AboutUsActivity;
import com.IAA360.ChengHao.WifiVersion.Activity.Me.FeedbackActivity;
import com.IAA360.ChengHao.WifiVersion.Activity.Me.LanguageActivity;
import com.IAA360.ChengHao.WifiVersion.Activity.Me.MeInfoActivity;
import java.util.ArrayList;
import java.util.List;

public class PersonalAdapter extends BaseAdapter {
  private final Context context;
  
  public List<PersonalModel> dataSourceList;
  
  public PersonalAdapter(Context paramContext) {
    this.context = paramContext;
    this.dataSourceList = new ArrayList<PersonalModel>();
    for (byte b = 0; b < 5; b++) {
      PersonalModel personalModel = new PersonalModel();
      (new int[5])[0] = 2131624148;
      (new int[5])[1] = 2131623987;
      (new int[5])[2] = 2131623964;
      (new int[5])[3] = 2131624025;
      (new int[5])[4] = 2131624049;
      personalModel.textId = (new int[5])[b];
      (new int[5])[0] = 2131165387;
      (new int[5])[1] = 2131165293;
      (new int[5])[2] = 2131165276;
      (new int[5])[3] = 2131165317;
      (new int[5])[4] = 2131165335;
      personalModel.imageId = (new int[5])[b];
      if (b < 4) {
        (new Class[4])[0] = MeInfoActivity.class;
        (new Class[4])[1] = LanguageActivity.class;
        (new Class[4])[2] = AboutUsActivity.class;
        (new Class[4])[3] = FeedbackActivity.class;
        personalModel.aClass = (new Class[4])[b];
      } 
      this.dataSourceList.add(personalModel);
    } 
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
      paramView = LayoutInflater.from(this.context).inflate(2131427422, paramViewGroup, false);
      viewHolder = new ViewHolder(paramView);
      paramView.setTag(viewHolder);
    } else {
      viewHolder = (ViewHolder)paramView.getTag();
    } 
    PersonalModel personalModel = this.dataSourceList.get(paramInt);
    viewHolder.textView.setText(personalModel.textId);
    viewHolder.imageView.setImageResource(personalModel.imageId);
    return paramView;
  }
  
  public static class PersonalModel {
    public Class aClass;
    
    public int imageId;
    
    public int textId;
  }
  
  private static class ViewHolder {
    private final ImageView imageView;
    
    private final TextView textView;
    
    public ViewHolder(View param1View) {
      this.textView = (TextView)param1View.findViewById(2131231281);
      this.imageView = (ImageView)param1View.findViewById(2131231006);
      if ((Global.getInstance()).languageModel.fileName.equals("ar"))
        ((RelativeLayout)param1View).getChildAt(2).setRotation(180.0F); 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Adapter\PersonalAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */