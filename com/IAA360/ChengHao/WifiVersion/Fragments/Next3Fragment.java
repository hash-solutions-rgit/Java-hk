package com.IAA360.ChengHao.WifiVersion.Fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.IAA360.ChengHao.Base.BaseFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class Next3Fragment extends BaseFragment {
  private final List<ImageView> imageViewList = new ArrayList<ImageView>();
  
  private int seconds;
  
  private TextView secondsText;
  
  private final List<TextView> textViewList = new ArrayList<TextView>();
  
  private TimeCallback timeCallback;
  
  private Timer timer;
  
  private void initializeAppearance(View paramView) {
    this.imageViewList.add((ImageView)paramView.findViewById(2131231002));
    this.imageViewList.add((ImageView)paramView.findViewById(2131231003));
    this.imageViewList.add((ImageView)paramView.findViewById(2131231004));
    this.textViewList.add((TextView)paramView.findViewById(2131231296));
    this.textViewList.add((TextView)paramView.findViewById(2131231297));
    this.textViewList.add((TextView)paramView.findViewById(2131231298));
    Animation animation = AnimationUtils.loadAnimation(this.context, 2130771996);
    animation.setInterpolator((Interpolator)new LinearInterpolator());
    paramView.findViewById(2131231005).startAnimation(animation);
    animation = AnimationUtils.loadAnimation(this.context, 2130772000);
    animation.setInterpolator((Interpolator)new LinearInterpolator());
    paramView.findViewById(2131231008).startAnimation(animation);
    this.secondsText = (TextView)paramView.findViewById(2131231292);
  }
  
  public View onCreateView(LayoutInflater paramLayoutInflater, ViewGroup paramViewGroup, Bundle paramBundle) {
    View view = paramLayoutInflater.inflate(2131427409, null);
    initializeAppearance(view);
    setSteps(0);
    Timer timer = new Timer();
    this.timer = timer;
    timer.schedule(new TimerTask() {
          final Next3Fragment this$0;
          
          public void run() {
            ((Activity)Next3Fragment.this.context).runOnUiThread(new Runnable() {
                  final Next3Fragment.null this$1;
                  
                  public void run() {
                    Next3Fragment.access$008(Next3Fragment.this);
                    TextView textView = Next3Fragment.this.secondsText;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(Next3Fragment.this.seconds);
                    stringBuilder.append("s");
                    textView.setText(stringBuilder.toString());
                    if (Next3Fragment.this.timeCallback != null)
                      Next3Fragment.this.timeCallback.timeCallback(Next3Fragment.this.seconds); 
                  }
                },  );
          }
        },  0L, 1000L);
    return view;
  }
  
  public void onDestroy() {
    super.onDestroy();
    this.timer.cancel();
  }
  
  public void setSteps(int paramInt) {
    for (byte b = 0; b < this.imageViewList.size(); b++) {
      if (b == paramInt) {
        Animation animation = AnimationUtils.loadAnimation(this.context, 2130771996);
        animation.setInterpolator((Interpolator)new LinearInterpolator());
        ((ImageView)this.imageViewList.get(b)).setImageResource(2131165378);
        ((ImageView)this.imageViewList.get(b)).startAnimation(animation);
        ((TextView)this.textViewList.get(b)).setTextColor(ContextCompat.getColor(this.context, 2131034335));
      } else if (b < paramInt) {
        ((ImageView)this.imageViewList.get(b)).clearAnimation();
        ((ImageView)this.imageViewList.get(b)).setImageResource(2131165294);
        ((TextView)this.textViewList.get(b)).setTextColor(ContextCompat.getColor(this.context, 2131034334));
      } else {
        ((ImageView)this.imageViewList.get(b)).clearAnimation();
        ((ImageView)this.imageViewList.get(b)).setImageResource(2131165432);
        ((TextView)this.textViewList.get(b)).setTextColor(ContextCompat.getColor(this.context, 2131034335));
      } 
    } 
  }
  
  public void startTime(TimeCallback paramTimeCallback) {
    this.timeCallback = paramTimeCallback;
    this.seconds = 0;
    this.secondsText.setText("1s");
  }
  
  public static interface TimeCallback {
    void timeCallback(int param1Int);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Fragments\Next3Fragment.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */