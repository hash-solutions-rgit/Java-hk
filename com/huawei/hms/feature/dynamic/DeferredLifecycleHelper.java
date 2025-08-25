package com.huawei.hms.feature.dynamic;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.LinkedList;

public abstract class DeferredLifecycleHelper<T extends LifecycleDelegate> {
  public static final int STATUS_ONCREATED = 1;
  
  public static final int STATUS_ONCREATEVIEW = 2;
  
  public static final int STATUS_ONINFLATE = 0;
  
  public static final int STATUS_ONRESUME = 5;
  
  public static final int STATUS_ONSTART = 4;
  
  private static final String a = "DeferredLifecycleHelper";
  
  private T b;
  
  private Bundle c;
  
  private LinkedList<a> d;
  
  private OnDelegateCreatedListener<T> e = new OnDelegateCreatedListener<T>(this) {
      final DeferredLifecycleHelper a;
      
      public final void onDelegateCreated(T param1T) {
        DeferredLifecycleHelper.a(this.a, (LifecycleDelegate)param1T);
        Iterator<DeferredLifecycleHelper.a> iterator = DeferredLifecycleHelper.a(this.a).iterator();
        while (iterator.hasNext())
          ((DeferredLifecycleHelper.a)iterator.next()).a(DeferredLifecycleHelper.b(this.a)); 
        DeferredLifecycleHelper.a(this.a).clear();
        DeferredLifecycleHelper.c(this.a);
      }
    };
  
  private void a(int paramInt) {
    while (!this.d.isEmpty() && ((a)this.d.getLast()).a() >= paramInt)
      this.d.removeLast(); 
  }
  
  private final void a(Bundle paramBundle, a parama) {
    T t = this.b;
    if (t != null) {
      parama.a((LifecycleDelegate)t);
      return;
    } 
    if (this.d == null)
      this.d = new LinkedList<a>(); 
    this.d.add(parama);
    if (paramBundle != null) {
      Bundle bundle = this.c;
      if (bundle == null) {
        this.c = (Bundle)paramBundle.clone();
      } else {
        bundle.putAll(paramBundle);
      } 
    } 
    createDelegate(this.e);
  }
  
  protected abstract void createDelegate(OnDelegateCreatedListener<T> paramOnDelegateCreatedListener);
  
  public T getDelegate() {
    return this.b;
  }
  
  public void onCreate(Bundle paramBundle) {
    a(paramBundle, new a(this, paramBundle) {
          final Bundle a;
          
          final DeferredLifecycleHelper b;
          
          public final int a() {
            return 1;
          }
          
          public final void a(LifecycleDelegate param1LifecycleDelegate) {
            Log.d(DeferredLifecycleHelper.a(), "IDelegateLifeCycleCall onCreate:");
            param1LifecycleDelegate.onCreate(this.a);
          }
        });
  }
  
  public View onCreateView(LayoutInflater paramLayoutInflater, ViewGroup paramViewGroup, Bundle paramBundle) {
    FrameLayout frameLayout = new FrameLayout(paramLayoutInflater.getContext());
    a(paramBundle, new a(this, frameLayout, paramLayoutInflater, paramViewGroup, paramBundle) {
          final FrameLayout a;
          
          final LayoutInflater b;
          
          final ViewGroup c;
          
          final Bundle d;
          
          final DeferredLifecycleHelper e;
          
          public final int a() {
            return 2;
          }
          
          public final void a(LifecycleDelegate param1LifecycleDelegate) {
            this.a.removeAllViews();
            this.a.addView(DeferredLifecycleHelper.b(this.e).onCreateView(this.b, this.c, this.d));
          }
        });
    return (View)frameLayout;
  }
  
  public void onDestroy() {
    T t = this.b;
    if (t != null) {
      t.onDestroy();
      return;
    } 
    a(0);
  }
  
  public void onDestroyView() {
    T t = this.b;
    if (t != null) {
      t.onDestroyView();
      return;
    } 
    a(1);
  }
  
  public void onInflate(Activity paramActivity, Bundle paramBundle1, Bundle paramBundle2) {
    a(paramBundle2, new a(this, paramActivity, paramBundle1, paramBundle2) {
          final Activity a;
          
          final Bundle b;
          
          final Bundle c;
          
          final DeferredLifecycleHelper d;
          
          public final int a() {
            return 0;
          }
          
          public final void a(LifecycleDelegate param1LifecycleDelegate) {
            DeferredLifecycleHelper.b(this.d).onInflate(this.a, this.b, this.c);
          }
        });
  }
  
  public void onLowMemory() {
    T t = this.b;
    if (t != null)
      t.onLowMemory(); 
  }
  
  public void onPause() {
    T t = this.b;
    if (t != null) {
      t.onPause();
      return;
    } 
    a(5);
  }
  
  public void onResume() {
    a((Bundle)null, new a(this) {
          final DeferredLifecycleHelper a;
          
          public final int a() {
            return 5;
          }
          
          public final void a(LifecycleDelegate param1LifecycleDelegate) {
            Log.d(DeferredLifecycleHelper.a(), "IDelegateLifeCycleCall onResume:");
            param1LifecycleDelegate.onResume();
          }
        });
  }
  
  public void onSaveInstanceState(Bundle paramBundle) {
    T t = this.b;
    if (t != null) {
      t.onSaveInstanceState(paramBundle);
      return;
    } 
    Bundle bundle = this.c;
    if (bundle != null)
      paramBundle.putAll(bundle); 
  }
  
  public void onStart() {
    a((Bundle)null, new a(this) {
          final DeferredLifecycleHelper a;
          
          public final int a() {
            return 4;
          }
          
          public final void a(LifecycleDelegate param1LifecycleDelegate) {
            Log.d(DeferredLifecycleHelper.a(), "IDelegateLifeCycleCall onStart:");
            param1LifecycleDelegate.onStart();
          }
        });
  }
  
  public void onStop() {
    T t = this.b;
    if (t != null) {
      t.onStop();
      return;
    } 
    a(4);
  }
  
  static interface a {
    int a();
    
    void a(LifecycleDelegate param1LifecycleDelegate);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\feature\dynamic\DeferredLifecycleHelper.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */