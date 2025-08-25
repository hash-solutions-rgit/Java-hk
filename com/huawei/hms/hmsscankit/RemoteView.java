package com.huawei.hms.hmsscankit;

import android.app.Activity;
import android.app.Fragment;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.huawei.hms.feature.dynamic.DeferredLifecycleHelper;
import com.huawei.hms.feature.dynamic.LifecycleDelegate;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.feature.dynamic.OnDelegateCreatedListener;
import com.huawei.hms.hmsscankit.api.IOnLightCallback;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.hmsscankit.api.IRemoteViewDelegate;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.scankit.p.df;

public class RemoteView extends FrameLayout {
  public static final int REQUEST_CODE_PHOTO = 4371;
  
  private static final String TAG = "RemoteView";
  
  private Context mContext;
  
  private boolean mLightFlag;
  
  private a mRemoteHelper;
  
  RemoteView(Activity paramActivity, boolean paramBoolean, int paramInt, Rect paramRect) {
    super((Context)paramActivity);
    this.mContext = (Context)paramActivity;
    this.mRemoteHelper = new a(this, paramActivity, (ViewGroup)this, paramBoolean, paramInt, paramRect);
  }
  
  private static String getImagePath(Context paramContext, Intent paramIntent) {
    String str;
    Uri uri = (new Intent(paramIntent)).getData();
    int i = Build.VERSION.SDK_INT;
    StringBuilder stringBuilder = null;
    if (i > 19) {
      if (DocumentsContract.isDocumentUri(paramContext, uri)) {
        String str1 = DocumentsContract.getDocumentId(uri);
        if ("com.android.providers.media.documents".equals(uri.getAuthority())) {
          str = str1.split(":")[1];
          stringBuilder = new StringBuilder();
          stringBuilder.append("_id=");
          stringBuilder.append(str);
          str = stringBuilder.toString();
          str = getImagePath(paramContext, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, str);
        } else {
          StringBuilder stringBuilder1 = stringBuilder;
          if ("com.android.providers.downloads.documents".equals(uri.getAuthority()))
            try {
              str = getImagePath(paramContext, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(str1)), null);
            } catch (NumberFormatException null) {
              com.huawei.hms.scankit.util.a.d("RemoteView", "NumberFormatException in withAppendedId");
              return null;
            } catch (Exception exception) {
              com.huawei.hms.scankit.util.a.d("RemoteView", "Exception in withAppendedId");
              stringBuilder1 = stringBuilder;
            }  
        } 
      } else {
        StringBuilder stringBuilder1 = stringBuilder;
        if ("content".equalsIgnoreCase(uri.getScheme()))
          str = getImagePath((Context)exception, uri, null); 
      } 
    } else {
      str = getImagePath((Context)exception, uri, null);
    } 
    return str;
  }
  
  private static String getImagePath(Context paramContext, Uri paramUri, String paramString) {
    Context context2 = null;
    Context context1 = null;
    try {
      String str;
      Cursor cursor = paramContext.getContentResolver().query(paramUri, null, paramString, null, null);
      paramContext = context2;
      if (cursor != null) {
        paramContext = context1;
        if (cursor.moveToFirst())
          str = cursor.getString(cursor.getColumnIndex("_data")); 
        cursor.close();
      } 
      return str;
    } catch (IllegalStateException illegalStateException) {
      com.huawei.hms.scankit.util.a.d("RemoteView", "IllegalStateException in getImagePath");
      return null;
    } catch (Exception exception) {
      com.huawei.hms.scankit.util.a.d("RemoteView", "Exception in getImagePath");
      return null;
    } 
  }
  
  private void startPhotoCode(Activity paramActivity) {
    if (paramActivity.checkPermission("android.permission.READ_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) == 0) {
      Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
      intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
      paramActivity.startActivityForResult(intent, 4371);
    } else if (Build.VERSION.SDK_INT >= 23) {
      paramActivity.requestPermissions(new String[] { "android.permission.READ_EXTERNAL_STORAGE" }, 4371);
    } 
  }
  
  public boolean getLightStatus() {
    return a.e(this.mRemoteHelper);
  }
  
  public void onActivityResult(int paramInt1, int paramInt2, Intent paramIntent) {
    a.a(this.mRemoteHelper, paramInt1, paramInt2, paramIntent);
  }
  
  public void onCreate(Bundle paramBundle) {
    this.mRemoteHelper.onCreate(paramBundle);
  }
  
  public final void onDestroy() {
    this.mRemoteHelper.onDestroy();
  }
  
  public final void onPause() {
    this.mRemoteHelper.onPause();
  }
  
  public void onRequestPermissionsResult(int paramInt, String[] paramArrayOfString, int[] paramArrayOfint, Activity paramActivity) {
    if (paramInt == 4371 && paramArrayOfint.length == 1 && paramArrayOfint[0] == 0)
      startPhotoCode(paramActivity); 
  }
  
  public final void onResume() {
    this.mRemoteHelper.onResume();
  }
  
  public final void onStart() {
    this.mRemoteHelper.onStart();
  }
  
  public final void onStop() {
    this.mRemoteHelper.onStop();
  }
  
  public void pauseContinuouslyScan() {
    a.d(this.mRemoteHelper);
  }
  
  public void resumeContinuouslyScan() {
    a.c(this.mRemoteHelper);
  }
  
  public void selectPictureFromLocalFile() {
    startPhotoCode((Activity)this.mContext);
  }
  
  public void selectPictureFromLocalFileFragment(Fragment paramFragment) {
    Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
    intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
    paramFragment.startActivityForResult(intent, 4371);
  }
  
  public void setOnLightVisibleCallback(OnLightVisibleCallBack paramOnLightVisibleCallBack) {
    a.a(this.mRemoteHelper, (IOnLightCallback)new c(paramOnLightVisibleCallBack));
  }
  
  public void setOnResultCallback(OnResultCallback paramOnResultCallback) {
    a.a(this.mRemoteHelper, (IOnResultCallback)new d(paramOnResultCallback));
  }
  
  public boolean switchLight() {
    return !this.mLightFlag ? a.a(this.mRemoteHelper) : a.b(this.mRemoteHelper);
  }
  
  public static class Builder {
    Activity mContext;
    
    HmsScanAnalyzerOptions mFormat;
    
    boolean mIsCustomed = true;
    
    Rect mRect;
    
    public RemoteView build() {
      int i;
      Activity activity = this.mContext;
      boolean bool = this.mIsCustomed;
      HmsScanAnalyzerOptions hmsScanAnalyzerOptions = this.mFormat;
      if (hmsScanAnalyzerOptions == null) {
        i = 0;
      } else {
        i = hmsScanAnalyzerOptions.mode;
      } 
      return new RemoteView(activity, bool, i, this.mRect);
    }
    
    public Builder setBoundingBox(Rect param1Rect) {
      this.mRect = param1Rect;
      return this;
    }
    
    public Builder setContext(Activity param1Activity) {
      this.mContext = param1Activity;
      return this;
    }
    
    public Builder setFormat(int param1Int, int... param1VarArgs) {
      this.mFormat = (new HmsScanAnalyzerOptions.Creator()).setHmsScanTypes(param1Int, param1VarArgs).create();
      return this;
    }
    
    public Builder setIsCustomView(boolean param1Boolean) {
      this.mIsCustomed = param1Boolean;
      return this;
    }
  }
  
  private class a extends DeferredLifecycleHelper<b> {
    final RemoteView a;
    
    private ViewGroup b;
    
    private Activity c;
    
    private OnDelegateCreatedListener<RemoteView.b> d;
    
    private IRemoteViewDelegate e;
    
    private IOnResultCallback f = null;
    
    private boolean g;
    
    private int h;
    
    private IOnLightCallback i;
    
    private Rect j;
    
    a(RemoteView this$0, Activity param1Activity, ViewGroup param1ViewGroup, boolean param1Boolean, int param1Int, Rect param1Rect) {
      this.b = param1ViewGroup;
      this.c = param1Activity;
      this.g = param1Boolean;
      this.h = param1Int;
      this.j = param1Rect;
    }
    
    private void a(int param1Int1, int param1Int2, Intent param1Intent) {
      if (param1Int2 == -1 && param1Intent != null && param1Int1 == 4371)
        try {
          Bitmap bitmap;
          String str = RemoteView.getImagePath((Context)this.c, param1Intent);
          if (TextUtils.isEmpty(str))
            return; 
          if (Build.VERSION.SDK_INT > 28 && this.a.mContext.getApplicationInfo() != null && (this.a.mContext.getApplicationInfo()).targetSdkVersion > 28) {
            bitmap = ScanUtil.compressBitmapForAndroid29(this.a.mContext, str);
          } else {
            bitmap = ScanUtil.compressBitmap((Context)this.c, (String)bitmap);
          } 
          HmsScan[] arrayOfHmsScan = a(bitmap, this.h);
          IOnResultCallback iOnResultCallback = this.f;
          if (iOnResultCallback != null)
            iOnResultCallback.onResult(arrayOfHmsScan); 
        } catch (IllegalStateException illegalStateException) {
          com.huawei.hms.scankit.util.a.d("RemoteView", "IllegalStateException in remoteview");
        } catch (RemoteException remoteException) {
          com.huawei.hms.scankit.util.a.d("RemoteView", "RemoteException in remoteview");
        } catch (Exception exception) {
          com.huawei.hms.scankit.util.a.d("RemoteView", "Exception in remoteview");
        }  
    }
    
    private void a(IOnLightCallback param1IOnLightCallback) {
      this.i = param1IOnLightCallback;
      IRemoteViewDelegate iRemoteViewDelegate = this.e;
      if (iRemoteViewDelegate != null)
        try {
          iRemoteViewDelegate.setOnLightVisbleCallBack(param1IOnLightCallback);
        } catch (RemoteException remoteException) {
          com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
        }  
    }
    
    private void a(IOnResultCallback param1IOnResultCallback) {
      this.f = param1IOnResultCallback;
      IRemoteViewDelegate iRemoteViewDelegate = this.e;
      if (iRemoteViewDelegate != null)
        try {
          iRemoteViewDelegate.setOnResultCallback(param1IOnResultCallback);
        } catch (RemoteException remoteException) {
          com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
        }  
    }
    
    private HmsScan[] a(Bitmap param1Bitmap, int param1Int) {
      if (param1Bitmap != null && this.e != null)
        try {
          Bundle bundle = new Bundle();
          this();
          if (param1Int != 0)
            bundle.putInt("FormatValue", a.a(param1Int)); 
          bundle.putInt("TransType", 2);
          bundle.putAll(df.a((Context)this.c));
          HmsScan[] arrayOfHmsScan = this.e.decodeWithBitmap(ObjectWrapper.wrap(param1Bitmap), ObjectWrapper.wrap(bundle));
          if (arrayOfHmsScan != null)
            return arrayOfHmsScan; 
        } catch (RemoteException remoteException) {
          com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
        }  
      return new HmsScan[0];
    }
    
    private boolean b() {
      IRemoteViewDelegate iRemoteViewDelegate = this.e;
      if (iRemoteViewDelegate != null)
        try {
          iRemoteViewDelegate.turnOnLight();
          RemoteView.access$1202(this.a, true);
          return true;
        } catch (RemoteException remoteException) {
          com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
        }  
      return false;
    }
    
    private boolean c() {
      IRemoteViewDelegate iRemoteViewDelegate = this.e;
      if (iRemoteViewDelegate != null)
        try {
          return iRemoteViewDelegate.getLightStatus();
        } catch (RemoteException remoteException) {
          com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
        }  
      return false;
    }
    
    private boolean d() {
      IRemoteViewDelegate iRemoteViewDelegate = this.e;
      if (iRemoteViewDelegate != null)
        try {
          iRemoteViewDelegate.turnOffLight();
          RemoteView.access$1202(this.a, false);
          return true;
        } catch (RemoteException remoteException) {
          com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
        }  
      return false;
    }
    
    private void e() {
      IRemoteViewDelegate iRemoteViewDelegate = this.e;
      if (iRemoteViewDelegate != null)
        try {
          iRemoteViewDelegate.resumeContinuouslyScan();
        } catch (RemoteException remoteException) {
          com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
        }  
    }
    
    private void f() {
      IRemoteViewDelegate iRemoteViewDelegate = this.e;
      if (iRemoteViewDelegate != null)
        try {
          iRemoteViewDelegate.pauseContinuouslyScan();
        } catch (RemoteException remoteException) {
          com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
        }  
    }
    
    protected void createDelegate(OnDelegateCreatedListener<RemoteView.b> param1OnDelegateCreatedListener) {
      this.d = param1OnDelegateCreatedListener;
      if (param1OnDelegateCreatedListener != null && getDelegate() == null) {
        this.e = null;
        try {
          IRemoteCreator iRemoteCreator = f.a((Context)this.c, false);
          if (iRemoteCreator == null)
            return; 
          Bundle bundle = new Bundle();
          this();
          boolean bool = this.g;
          if (!bool && this.h == 0 && this.j == null) {
            com.huawei.hms.scankit.util.a.b("RemoteView", "!mCustomed && mFormatValue == 0 && mRect == null");
          } else {
            bundle.putBoolean("CustomedFlag", bool);
            bundle.putInt("FormatValue", a.a(this.h));
            Rect rect = this.j;
            if (rect != null)
              bundle.putParcelable("RectValue", (Parcelable)rect); 
          } 
          bundle.putInt("TransType", 2);
          bundle.putAll(df.a((Context)this.c));
          this.e = iRemoteCreator.newRemoteViewDelegate(ObjectWrapper.wrap(this.c), ObjectWrapper.wrap(bundle));
        } catch (RemoteException remoteException) {
          com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
        } 
        IRemoteViewDelegate iRemoteViewDelegate = this.e;
        if (iRemoteViewDelegate == null)
          return; 
        try {
          IOnResultCallback iOnResultCallback = this.f;
          if (iOnResultCallback != null) {
            iRemoteViewDelegate.setOnResultCallback(iOnResultCallback);
            View.OnClickListener onClickListener1 = new View.OnClickListener() {
                final RemoteView.a a;
                
                public void onClick(View param2View) {
                  this.a.a.startPhotoCode(RemoteView.a.f(this.a));
                }
              };
            super(this);
            this.e.setOnClickListener(ObjectWrapper.wrap(onClickListener1));
          } 
          View.OnClickListener onClickListener = new View.OnClickListener() {
              final RemoteView.a a;
              
              public void onClick(View param2View) {
                this.a.a.startPhotoCode(RemoteView.a.f(this.a));
              }
            };
          super(this);
          this.e.setOnClickListener(ObjectWrapper.wrap(onClickListener));
          IOnLightCallback iOnLightCallback = this.i;
          if (iOnLightCallback != null)
            this.e.setOnLightVisbleCallBack(iOnLightCallback); 
        } catch (RemoteException remoteException) {
          com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
        } 
        this.d.onDelegateCreated(new RemoteView.b(this.b, this.e));
      } 
    }
  }
  
  class null implements View.OnClickListener {
    final RemoteView.a a;
    
    null(RemoteView this$0) {}
    
    public void onClick(View param1View) {
      this.a.a.startPhotoCode(RemoteView.a.f(this.a));
    }
  }
  
  class null implements View.OnClickListener {
    final RemoteView.a a;
    
    null(RemoteView this$0) {}
    
    public void onClick(View param1View) {
      this.a.a.startPhotoCode(RemoteView.a.f(this.a));
    }
  }
  
  private static class b implements LifecycleDelegate {
    private ViewGroup a;
    
    private View b;
    
    private IRemoteViewDelegate c;
    
    b(ViewGroup param1ViewGroup, IRemoteViewDelegate param1IRemoteViewDelegate) {
      this.a = param1ViewGroup;
      this.c = param1IRemoteViewDelegate;
    }
    
    public void onCreate(Bundle param1Bundle) {
      try {
        this.c.onCreate(param1Bundle);
        this.b = (View)ObjectWrapper.unwrap(this.c.getView());
        this.a.removeAllViews();
        this.a.addView(this.b);
      } catch (RemoteException remoteException) {
        com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
      } 
    }
    
    public View onCreateView(LayoutInflater param1LayoutInflater, ViewGroup param1ViewGroup, Bundle param1Bundle) {
      return new View(null);
    }
    
    public void onDestroy() {
      try {
        this.c.onDestroy();
      } catch (RemoteException remoteException) {
        com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
      } 
    }
    
    public void onDestroyView() {}
    
    public void onInflate(Activity param1Activity, Bundle param1Bundle1, Bundle param1Bundle2) {}
    
    public void onLowMemory() {}
    
    public void onPause() {
      try {
        this.c.onPause();
      } catch (RemoteException remoteException) {
        com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
      } 
    }
    
    public void onResume() {
      try {
        this.c.onResume();
      } catch (RemoteException remoteException) {
        com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
      } 
    }
    
    public void onSaveInstanceState(Bundle param1Bundle) {}
    
    public void onStart() {
      try {
        this.c.onStart();
      } catch (RemoteException remoteException) {
        com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
      } 
    }
    
    public void onStop() {
      try {
        this.c.onStop();
      } catch (RemoteException remoteException) {
        com.huawei.hms.scankit.util.a.d("exception", "RemoteException");
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\RemoteView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */