package com.IAA360.ChengHao.Device.Adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.List;

public class ControlAdapter extends FragmentPagerAdapter {
  private List<Fragment> fragmentList;
  
  public ControlAdapter(FragmentManager paramFragmentManager, int paramInt, List<Fragment> paramList) {
    super(paramFragmentManager, paramInt);
    this.fragmentList = paramList;
  }
  
  public void destroyItem(ViewGroup paramViewGroup, int paramInt, Object paramObject) {}
  
  public int getCount() {
    return this.fragmentList.size();
  }
  
  public Fragment getItem(int paramInt) {
    return this.fragmentList.get(paramInt);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Adapter\ControlAdapter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */