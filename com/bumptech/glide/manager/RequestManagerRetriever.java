package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class RequestManagerRetriever implements Handler.Callback {
  private static final RequestManagerFactory DEFAULT_FACTORY = new RequestManagerFactory() {
      public RequestManager build(Glide param1Glide, Lifecycle param1Lifecycle, RequestManagerTreeNode param1RequestManagerTreeNode, Context param1Context) {
        return new RequestManager(param1Glide, param1Lifecycle, param1RequestManagerTreeNode, param1Context);
      }
    };
  
  private static final String FRAGMENT_INDEX_KEY = "key";
  
  static final String FRAGMENT_TAG = "com.bumptech.glide.manager";
  
  private static final int ID_REMOVE_FRAGMENT_MANAGER = 1;
  
  private static final int ID_REMOVE_SUPPORT_FRAGMENT_MANAGER = 2;
  
  private static final String TAG = "RMRetriever";
  
  private volatile RequestManager applicationManager;
  
  private final RequestManagerFactory factory;
  
  private final Handler handler;
  
  final Map<FragmentManager, RequestManagerFragment> pendingRequestManagerFragments = new HashMap<FragmentManager, RequestManagerFragment>();
  
  final Map<FragmentManager, SupportRequestManagerFragment> pendingSupportRequestManagerFragments = new HashMap<FragmentManager, SupportRequestManagerFragment>();
  
  private final Bundle tempBundle = new Bundle();
  
  private final ArrayMap<View, Fragment> tempViewToFragment = new ArrayMap();
  
  private final ArrayMap<View, Fragment> tempViewToSupportFragment = new ArrayMap();
  
  public RequestManagerRetriever(RequestManagerFactory paramRequestManagerFactory) {
    if (paramRequestManagerFactory == null)
      paramRequestManagerFactory = DEFAULT_FACTORY; 
    this.factory = paramRequestManagerFactory;
    this.handler = new Handler(Looper.getMainLooper(), this);
  }
  
  private static void assertNotDestroyed(Activity paramActivity) {
    if (Build.VERSION.SDK_INT < 17 || !paramActivity.isDestroyed())
      return; 
    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
  }
  
  private Activity findActivity(Context paramContext) {
    return (paramContext instanceof Activity) ? (Activity)paramContext : ((paramContext instanceof ContextWrapper) ? findActivity(((ContextWrapper)paramContext).getBaseContext()) : null);
  }
  
  @Deprecated
  private void findAllFragmentsWithViews(FragmentManager paramFragmentManager, ArrayMap<View, Fragment> paramArrayMap) {
    if (Build.VERSION.SDK_INT >= 26) {
      for (Fragment fragment : paramFragmentManager.getFragments()) {
        if (fragment.getView() != null) {
          paramArrayMap.put(fragment.getView(), fragment);
          findAllFragmentsWithViews(fragment.getChildFragmentManager(), paramArrayMap);
        } 
      } 
    } else {
      findAllFragmentsWithViewsPreO(paramFragmentManager, paramArrayMap);
    } 
  }
  
  @Deprecated
  private void findAllFragmentsWithViewsPreO(FragmentManager paramFragmentManager, ArrayMap<View, Fragment> paramArrayMap) {
    for (byte b = 0;; b++) {
      this.tempBundle.putInt("key", b);
      Fragment fragment = null;
      try {
        Fragment fragment1 = paramFragmentManager.getFragment(this.tempBundle, "key");
        fragment = fragment1;
      } catch (Exception exception) {}
      if (fragment == null)
        return; 
      if (fragment.getView() != null) {
        paramArrayMap.put(fragment.getView(), fragment);
        if (Build.VERSION.SDK_INT >= 17)
          findAllFragmentsWithViews(fragment.getChildFragmentManager(), paramArrayMap); 
      } 
    } 
  }
  
  private static void findAllSupportFragmentsWithViews(Collection<Fragment> paramCollection, Map<View, Fragment> paramMap) {
    if (paramCollection == null)
      return; 
    for (Fragment fragment : paramCollection) {
      if (fragment == null || fragment.getView() == null)
        continue; 
      paramMap.put(fragment.getView(), fragment);
      findAllSupportFragmentsWithViews(fragment.getChildFragmentManager().getFragments(), paramMap);
    } 
  }
  
  @Deprecated
  private Fragment findFragment(View paramView, Activity paramActivity) {
    Fragment fragment;
    this.tempViewToFragment.clear();
    findAllFragmentsWithViews(paramActivity.getFragmentManager(), this.tempViewToFragment);
    View view3 = paramActivity.findViewById(16908290);
    View view2 = null;
    View view1 = paramView;
    paramView = view2;
    while (true) {
      view2 = paramView;
      if (!view1.equals(view3)) {
        Fragment fragment1 = (Fragment)this.tempViewToFragment.get(view1);
        if (fragment1 != null) {
          Fragment fragment2 = fragment1;
          break;
        } 
        fragment = fragment1;
        if (view1.getParent() instanceof View) {
          view1 = (View)view1.getParent();
          continue;
        } 
      } 
      break;
    } 
    this.tempViewToFragment.clear();
    return fragment;
  }
  
  private Fragment findSupportFragment(View paramView, FragmentActivity paramFragmentActivity) {
    Fragment fragment;
    this.tempViewToSupportFragment.clear();
    findAllSupportFragmentsWithViews(paramFragmentActivity.getSupportFragmentManager().getFragments(), (Map<View, Fragment>)this.tempViewToSupportFragment);
    View view3 = paramFragmentActivity.findViewById(16908290);
    View view2 = null;
    View view1 = paramView;
    paramView = view2;
    while (true) {
      view2 = paramView;
      if (!view1.equals(view3)) {
        Fragment fragment1 = (Fragment)this.tempViewToSupportFragment.get(view1);
        if (fragment1 != null) {
          Fragment fragment2 = fragment1;
          break;
        } 
        fragment = fragment1;
        if (view1.getParent() instanceof View) {
          view1 = (View)view1.getParent();
          continue;
        } 
      } 
      break;
    } 
    this.tempViewToSupportFragment.clear();
    return fragment;
  }
  
  @Deprecated
  private RequestManager fragmentGet(Context paramContext, FragmentManager paramFragmentManager, Fragment paramFragment, boolean paramBoolean) {
    RequestManagerFragment requestManagerFragment = getRequestManagerFragment(paramFragmentManager, paramFragment, paramBoolean);
    RequestManager requestManager2 = requestManagerFragment.getRequestManager();
    RequestManager requestManager1 = requestManager2;
    if (requestManager2 == null) {
      Glide glide = Glide.get(paramContext);
      requestManager1 = this.factory.build(glide, requestManagerFragment.getGlideLifecycle(), requestManagerFragment.getRequestManagerTreeNode(), paramContext);
      requestManagerFragment.setRequestManager(requestManager1);
    } 
    return requestManager1;
  }
  
  private RequestManager getApplicationManager(Context paramContext) {
    // Byte code:
    //   0: aload_0
    //   1: getfield applicationManager : Lcom/bumptech/glide/RequestManager;
    //   4: ifnonnull -> 76
    //   7: aload_0
    //   8: monitorenter
    //   9: aload_0
    //   10: getfield applicationManager : Lcom/bumptech/glide/RequestManager;
    //   13: ifnonnull -> 66
    //   16: aload_1
    //   17: invokevirtual getApplicationContext : ()Landroid/content/Context;
    //   20: invokestatic get : (Landroid/content/Context;)Lcom/bumptech/glide/Glide;
    //   23: astore #5
    //   25: aload_0
    //   26: getfield factory : Lcom/bumptech/glide/manager/RequestManagerRetriever$RequestManagerFactory;
    //   29: astore #4
    //   31: new com/bumptech/glide/manager/ApplicationLifecycle
    //   34: astore_2
    //   35: aload_2
    //   36: invokespecial <init> : ()V
    //   39: new com/bumptech/glide/manager/EmptyRequestManagerTreeNode
    //   42: astore_3
    //   43: aload_3
    //   44: invokespecial <init> : ()V
    //   47: aload_0
    //   48: aload #4
    //   50: aload #5
    //   52: aload_2
    //   53: aload_3
    //   54: aload_1
    //   55: invokevirtual getApplicationContext : ()Landroid/content/Context;
    //   58: invokeinterface build : (Lcom/bumptech/glide/Glide;Lcom/bumptech/glide/manager/Lifecycle;Lcom/bumptech/glide/manager/RequestManagerTreeNode;Landroid/content/Context;)Lcom/bumptech/glide/RequestManager;
    //   63: putfield applicationManager : Lcom/bumptech/glide/RequestManager;
    //   66: aload_0
    //   67: monitorexit
    //   68: goto -> 76
    //   71: astore_1
    //   72: aload_0
    //   73: monitorexit
    //   74: aload_1
    //   75: athrow
    //   76: aload_0
    //   77: getfield applicationManager : Lcom/bumptech/glide/RequestManager;
    //   80: areturn
    // Exception table:
    //   from	to	target	type
    //   9	66	71	finally
    //   66	68	71	finally
    //   72	74	71	finally
  }
  
  private RequestManagerFragment getRequestManagerFragment(FragmentManager paramFragmentManager, Fragment paramFragment, boolean paramBoolean) {
    RequestManagerFragment requestManagerFragment2 = (RequestManagerFragment)paramFragmentManager.findFragmentByTag("com.bumptech.glide.manager");
    RequestManagerFragment requestManagerFragment1 = requestManagerFragment2;
    if (requestManagerFragment2 == null) {
      requestManagerFragment2 = this.pendingRequestManagerFragments.get(paramFragmentManager);
      requestManagerFragment1 = requestManagerFragment2;
      if (requestManagerFragment2 == null) {
        requestManagerFragment1 = new RequestManagerFragment();
        requestManagerFragment1.setParentFragmentHint(paramFragment);
        if (paramBoolean)
          requestManagerFragment1.getGlideLifecycle().onStart(); 
        this.pendingRequestManagerFragments.put(paramFragmentManager, requestManagerFragment1);
        paramFragmentManager.beginTransaction().add(requestManagerFragment1, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.handler.obtainMessage(1, paramFragmentManager).sendToTarget();
      } 
    } 
    return requestManagerFragment1;
  }
  
  private SupportRequestManagerFragment getSupportRequestManagerFragment(FragmentManager paramFragmentManager, Fragment paramFragment, boolean paramBoolean) {
    SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment)paramFragmentManager.findFragmentByTag("com.bumptech.glide.manager");
    SupportRequestManagerFragment supportRequestManagerFragment1 = supportRequestManagerFragment2;
    if (supportRequestManagerFragment2 == null) {
      supportRequestManagerFragment2 = this.pendingSupportRequestManagerFragments.get(paramFragmentManager);
      supportRequestManagerFragment1 = supportRequestManagerFragment2;
      if (supportRequestManagerFragment2 == null) {
        supportRequestManagerFragment1 = new SupportRequestManagerFragment();
        supportRequestManagerFragment1.setParentFragmentHint(paramFragment);
        if (paramBoolean)
          supportRequestManagerFragment1.getGlideLifecycle().onStart(); 
        this.pendingSupportRequestManagerFragments.put(paramFragmentManager, supportRequestManagerFragment1);
        paramFragmentManager.beginTransaction().add(supportRequestManagerFragment1, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.handler.obtainMessage(2, paramFragmentManager).sendToTarget();
      } 
    } 
    return supportRequestManagerFragment1;
  }
  
  private static boolean isActivityVisible(Activity paramActivity) {
    return paramActivity.isFinishing() ^ true;
  }
  
  private RequestManager supportFragmentGet(Context paramContext, FragmentManager paramFragmentManager, Fragment paramFragment, boolean paramBoolean) {
    SupportRequestManagerFragment supportRequestManagerFragment = getSupportRequestManagerFragment(paramFragmentManager, paramFragment, paramBoolean);
    RequestManager requestManager2 = supportRequestManagerFragment.getRequestManager();
    RequestManager requestManager1 = requestManager2;
    if (requestManager2 == null) {
      Glide glide = Glide.get(paramContext);
      requestManager1 = this.factory.build(glide, supportRequestManagerFragment.getGlideLifecycle(), supportRequestManagerFragment.getRequestManagerTreeNode(), paramContext);
      supportRequestManagerFragment.setRequestManager(requestManager1);
    } 
    return requestManager1;
  }
  
  public RequestManager get(Activity paramActivity) {
    if (Util.isOnBackgroundThread())
      return get(paramActivity.getApplicationContext()); 
    assertNotDestroyed(paramActivity);
    return fragmentGet((Context)paramActivity, paramActivity.getFragmentManager(), null, isActivityVisible(paramActivity));
  }
  
  @Deprecated
  public RequestManager get(Fragment paramFragment) {
    if (paramFragment.getActivity() != null) {
      if (Util.isOnBackgroundThread() || Build.VERSION.SDK_INT < 17)
        return get(paramFragment.getActivity().getApplicationContext()); 
      FragmentManager fragmentManager = paramFragment.getChildFragmentManager();
      return fragmentGet((Context)paramFragment.getActivity(), fragmentManager, paramFragment, paramFragment.isVisible());
    } 
    throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
  }
  
  public RequestManager get(Context paramContext) {
    if (paramContext != null) {
      if (Util.isOnMainThread() && !(paramContext instanceof android.app.Application)) {
        if (paramContext instanceof FragmentActivity)
          return get((FragmentActivity)paramContext); 
        if (paramContext instanceof Activity)
          return get((Activity)paramContext); 
        if (paramContext instanceof ContextWrapper)
          return get(((ContextWrapper)paramContext).getBaseContext()); 
      } 
      return getApplicationManager(paramContext);
    } 
    throw new IllegalArgumentException("You cannot start a load on a null Context");
  }
  
  public RequestManager get(View paramView) {
    RequestManager requestManager;
    if (Util.isOnBackgroundThread())
      return get(paramView.getContext().getApplicationContext()); 
    Preconditions.checkNotNull(paramView);
    Preconditions.checkNotNull(paramView.getContext(), "Unable to obtain a request manager for a view without a Context");
    Activity activity = findActivity(paramView.getContext());
    if (activity == null)
      return get(paramView.getContext().getApplicationContext()); 
    if (activity instanceof FragmentActivity) {
      Fragment fragment1 = findSupportFragment(paramView, (FragmentActivity)activity);
      if (fragment1 != null) {
        requestManager = get(fragment1);
      } else {
        requestManager = get(activity);
      } 
      return requestManager;
    } 
    Fragment fragment = findFragment((View)requestManager, activity);
    return (fragment == null) ? get(activity) : get(fragment);
  }
  
  public RequestManager get(Fragment paramFragment) {
    Preconditions.checkNotNull(paramFragment.getActivity(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
    if (Util.isOnBackgroundThread())
      return get(paramFragment.getActivity().getApplicationContext()); 
    FragmentManager fragmentManager = paramFragment.getChildFragmentManager();
    return supportFragmentGet((Context)paramFragment.getActivity(), fragmentManager, paramFragment, paramFragment.isVisible());
  }
  
  public RequestManager get(FragmentActivity paramFragmentActivity) {
    if (Util.isOnBackgroundThread())
      return get(paramFragmentActivity.getApplicationContext()); 
    assertNotDestroyed((Activity)paramFragmentActivity);
    return supportFragmentGet((Context)paramFragmentActivity, paramFragmentActivity.getSupportFragmentManager(), null, isActivityVisible((Activity)paramFragmentActivity));
  }
  
  @Deprecated
  RequestManagerFragment getRequestManagerFragment(Activity paramActivity) {
    return getRequestManagerFragment(paramActivity.getFragmentManager(), null, isActivityVisible(paramActivity));
  }
  
  SupportRequestManagerFragment getSupportRequestManagerFragment(FragmentActivity paramFragmentActivity) {
    return getSupportRequestManagerFragment(paramFragmentActivity.getSupportFragmentManager(), null, isActivityVisible((Activity)paramFragmentActivity));
  }
  
  public boolean handleMessage(Message paramMessage) {
    FragmentManager fragmentManager1;
    FragmentManager fragmentManager;
    int i = paramMessage.what;
    StringBuilder stringBuilder = null;
    boolean bool = true;
    if (i != 1) {
      if (i != 2) {
        bool = false;
        paramMessage = null;
      } else {
        fragmentManager1 = (FragmentManager)paramMessage.obj;
        stringBuilder = (StringBuilder)this.pendingSupportRequestManagerFragments.remove(fragmentManager1);
      } 
    } else {
      fragmentManager = (FragmentManager)((Message)fragmentManager1).obj;
      stringBuilder = (StringBuilder)this.pendingRequestManagerFragments.remove(fragmentManager);
    } 
    if (bool && stringBuilder == null && Log.isLoggable("RMRetriever", 5)) {
      stringBuilder = new StringBuilder();
      stringBuilder.append("Failed to remove expected request manager fragment, manager: ");
      stringBuilder.append(fragmentManager);
      Log.w("RMRetriever", stringBuilder.toString());
    } 
    return bool;
  }
  
  public static interface RequestManagerFactory {
    RequestManager build(Glide param1Glide, Lifecycle param1Lifecycle, RequestManagerTreeNode param1RequestManagerTreeNode, Context param1Context);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\bumptech\glide\manager\RequestManagerRetriever.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */