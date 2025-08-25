package com.huawei.hms.scankit;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.hardware.Sensor;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import java.util.Locale;

public class m extends j {
  protected ViewfinderView q;
  
  private ImageView r;
  
  private ImageView s;
  
  private TextView t;
  
  private IObjectWrapper u;
  
  public m(Context paramContext, int paramInt, IObjectWrapper paramIObjectWrapper, boolean paramBoolean) {
    super(paramContext, paramInt, null, paramIObjectWrapper, paramBoolean);
    this.u = paramIObjectWrapper;
    this.b = paramContext;
    this.a = paramInt;
    this.m = paramBoolean;
  }
  
  private void j() {
    ImageView imageView = this.s;
    if (imageView != null)
      imageView.setSelected(false); 
    TextView textView = this.t;
    if (textView != null)
      textView.setText(R.string.scankit_light); 
  }
  
  protected void a() {
    Context context;
    ImageView imageView;
    if (DynamicModuleInitializer.getContext() == null) {
      context = this.b;
    } else {
      context = DynamicModuleInitializer.getContext();
    } 
    this.c = new ProviderRemoteView(context, false);
    if (Build.VERSION.SDK_INT >= 19) {
      RelativeLayout relativeLayout = (RelativeLayout)this.c.findViewById(R.id.scan_title);
      if (relativeLayout != null) {
        FrameLayout.LayoutParams layoutParams1 = new FrameLayout.LayoutParams((relativeLayout.getLayoutParams()).width, (relativeLayout.getLayoutParams()).height);
        layoutParams1.setMargins(0, i(), 0, 0);
        relativeLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams1);
      } 
    } 
    this.d = (SurfaceView)this.c.findViewById(R.id.surfaceView);
    this.q = (ViewfinderView)this.c.findViewById(R.id.viewfinderView);
    this.e = new c(this.b, this.d, this.q, null, this.a, this.u, this.m, "DefaultView");
    try {
      ObjectAnimator objectAnimator = ObjectAnimator.ofInt(this.d, "backgroundColor", new int[] { -16777216, 0 });
      objectAnimator.setDuration(900L);
      ArgbEvaluator argbEvaluator = new ArgbEvaluator();
      this();
      objectAnimator.setEvaluator((TypeEvaluator)argbEvaluator);
      objectAnimator.start();
    } catch (RuntimeException runtimeException) {
    
    } catch (Exception exception) {
    
    } finally {
      context = null;
      this.d.setBackground(null);
    } 
    imageView.setOnClickListener(new View.OnClickListener(this) {
          final m a;
          
          public void onClick(View param1View) {
            if (this.a.h != null)
              this.a.h.onClick(param1View); 
          }
        });
    this.o = (LinearLayout)this.c.findViewById(R.id.flash_light_ll);
    this.s = (ImageView)this.c.findViewById(R.id.ivFlash);
    d();
    this.s.setOnClickListener(new View.OnClickListener(this) {
          final m a;
          
          public void onClick(View param1View) {
            if (param1View.isSelected()) {
              this.a.e();
              m.a(this.a);
            } else {
              this.a.g();
              param1View.setSelected(true);
              m.b(this.a).setText(R.string.scankit_light_off);
            } 
          }
        });
    this.t = (TextView)this.c.findViewById(R.id.flash_light_text);
    b();
    if (Locale.getDefault() != null && ("ar".equals(Locale.getDefault().getLanguage()) || "ur".equals(Locale.getDefault().getLanguage()) || "ug".equals(Locale.getDefault().getLanguage()) || "iw".equals(Locale.getDefault().getLanguage()))) {
      TextView textView = (TextView)this.c.findViewById(R.id.title_scan);
      ImageView imageView1 = (ImageView)this.c.findViewById(R.id.back_img_in);
      if (imageView1 != null)
        imageView1.setRotation(180.0F); 
      if (textView != null) {
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
          RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams)layoutParams2;
          layoutParams3.addRule(1, R.id.img_btn);
          layoutParams3.rightMargin = 200;
          textView.setLayoutParams(layoutParams2);
        } 
      } 
      ViewGroup.LayoutParams layoutParams1 = this.o.getLayoutParams();
      if (this.b != null && this.b.getResources() != null && this.b.getResources().getDisplayMetrics() != null && (this.b.getResources().getDisplayMetrics()).widthPixels > 1990 && (this.b.getResources().getDisplayMetrics()).widthPixels < 2300 && (this.b.getResources().getDisplayMetrics()).heightPixels > 2190 && (this.b.getResources().getDisplayMetrics()).heightPixels < 2600 && layoutParams1 instanceof FrameLayout.LayoutParams) {
        ((FrameLayout.LayoutParams)layoutParams1).bottomMargin = 150;
        this.o.setLayoutParams(layoutParams1);
      } 
    } 
    ViewGroup.LayoutParams layoutParams = this.o.getLayoutParams();
    if (this.b != null && this.b.getResources() != null && this.b.getResources().getDisplayMetrics() != null && (this.b.getResources().getDisplayMetrics()).widthPixels > 1990 && (this.b.getResources().getDisplayMetrics()).widthPixels < 2300 && (this.b.getResources().getDisplayMetrics()).heightPixels > 2190 && (this.b.getResources().getDisplayMetrics()).heightPixels < 2600 && layoutParams instanceof FrameLayout.LayoutParams) {
      ((FrameLayout.LayoutParams)layoutParams).bottomMargin = 150;
      this.o.setLayoutParams(layoutParams);
    } 
  }
  
  protected void d() {
    super.d();
    if (!this.i)
      this.o.setVisibility(0); 
  }
  
  public IObjectWrapper getView() {
    return ObjectWrapper.wrap(this.c);
  }
  
  protected int i() {
    if (this.b != null && this.b.getResources() != null) {
      int i = this.b.getResources().getIdentifier("status_bar_height", "dimen", "android");
      if (i > 0)
        return this.b.getResources().getDimensionPixelSize(i); 
    } 
    return 0;
  }
  
  public void onAccuracyChanged(Sensor paramSensor, int paramInt) {}
  
  public void onCreate(Bundle paramBundle) {
    super.onCreate(paramBundle);
  }
  
  public void onResume() {
    this.e.c();
    j();
    this.g.registerListener(this, this.g.getDefaultSensor(5), 2);
  }
  
  public void setOnClickListener(IObjectWrapper paramIObjectWrapper) {
    this.h = (View.OnClickListener)ObjectWrapper.unwrap(paramIObjectWrapper);
  }
  
  public void turnOffLight() throws RemoteException {}
  
  public void turnOnLight() throws RemoteException {}
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\m.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */