package com.huawei.hms.scankit;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate;
import com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate;
import com.huawei.hms.hmsscankit.api.IRemoteViewDelegate;
import com.huawei.hms.scankit.util.a;
import com.huawei.hms.scankit.util.b;

public class Creator extends IRemoteCreator.Stub {
  private static final String TAG = "Creator";
  
  private k iRemoteDecoderDelegate = null;
  
  private l iRemoteHmsDecoderDelegate = null;
  
  private j iRemoteViewDelegate = null;
  
  public IRemoteDecoderDelegate newRemoteDecoderDelegate() throws RemoteException {
    a.b("Creator", "newRemoteDecoderDelegate()");
    k k1 = k.a();
    this.iRemoteDecoderDelegate = k1;
    return (IRemoteDecoderDelegate)k1;
  }
  
  public IRemoteHmsDecoderDelegate newRemoteHmsDecoderDelegate() throws RemoteException {
    a.b("Creator", "newRemoteHmsDecoderDelegate()");
    l l1 = l.a();
    this.iRemoteHmsDecoderDelegate = l1;
    return (IRemoteHmsDecoderDelegate)l1;
  }
  
  public IRemoteViewDelegate newRemoteViewDelegate(IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) throws RemoteException {
    boolean bool;
    Object object = null;
    if (paramIObjectWrapper1 == null) {
      a.d("ScankitRemoteS", "Context is null");
      return null;
    } 
    Object object1 = ObjectWrapper.unwrap(paramIObjectWrapper1);
    boolean bool3 = false;
    boolean bool1 = false;
    boolean bool2 = false;
    if (paramIObjectWrapper2 != null) {
      Object object2 = ObjectWrapper.unwrap(paramIObjectWrapper2);
      if (object2 instanceof Bundle) {
        object2 = object2;
        bool3 = object2.getBoolean("CustomedFlag", false);
        int i = object2.getInt("FormatValue", 0);
        object2 = object2.getParcelable("RectValue");
        bool1 = bool2;
        if (((Bundle)ObjectWrapper.unwrap(paramIObjectWrapper2)).getInt("TransType", 0) >= 2)
          bool1 = true; 
        bool = i;
        if (bool1)
          bool = b.b(i); 
        bool2 = bool1;
        bool1 = bool3;
      } else {
        bool2 = false;
        bool = false;
        bool1 = bool3;
        object2 = object;
      } 
    } else {
      paramIObjectWrapper2 = ObjectWrapper.wrap(new Bundle());
      paramIObjectWrapper1 = null;
      bool = false;
      bool2 = false;
    } 
    if (bool1) {
      if (object1 instanceof Context)
        this.iRemoteViewDelegate = new j((Context)object1, bool, paramIObjectWrapper1, paramIObjectWrapper2, bool2); 
    } else if (object1 instanceof Context) {
      this.iRemoteViewDelegate = new m((Context)object1, bool, paramIObjectWrapper2, bool2);
    } 
    return (IRemoteViewDelegate)this.iRemoteViewDelegate;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\Creator.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */