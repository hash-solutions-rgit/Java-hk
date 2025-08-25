package com.huawei.hms.feature.dynamic;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IObjectWrapper extends IInterface {
  public static abstract class Stub extends Binder implements IObjectWrapper {
    private static final String a = "com.huawei.hms.feature.dynamic.IObjectWrapper";
    
    public Stub() {
      attachInterface(this, "com.huawei.hms.feature.dynamic.IObjectWrapper");
    }
    
    public static IObjectWrapper asInterface(IBinder param1IBinder) {
      if (param1IBinder == null)
        return null; 
      IInterface iInterface = param1IBinder.queryLocalInterface("com.huawei.hms.feature.dynamic.IObjectWrapper");
      return (iInterface != null && iInterface instanceof IObjectWrapper) ? (IObjectWrapper)iInterface : new Proxy(param1IBinder);
    }
    
    public IBinder asBinder() {
      return (IBinder)this;
    }
    
    public boolean onTransact(int param1Int1, Parcel param1Parcel1, Parcel param1Parcel2, int param1Int2) throws RemoteException {
      if (param1Int1 != 1598968902)
        return super.onTransact(param1Int1, param1Parcel1, param1Parcel2, param1Int2); 
      param1Parcel2.writeString("com.huawei.hms.feature.dynamic.IObjectWrapper");
      return true;
    }
    
    static class Proxy implements IObjectWrapper {
      private IBinder a;
      
      Proxy(IBinder param2IBinder) {
        this.a = param2IBinder;
      }
      
      public IBinder asBinder() {
        return this.a;
      }
      
      public String getInterfaceDescriptor() {
        return "com.huawei.hms.feature.dynamic.IObjectWrapper";
      }
    }
  }
  
  static class Proxy implements IObjectWrapper {
    private IBinder a;
    
    Proxy(IBinder param1IBinder) {
      this.a = param1IBinder;
    }
    
    public IBinder asBinder() {
      return this.a;
    }
    
    public String getInterfaceDescriptor() {
      return "com.huawei.hms.feature.dynamic.IObjectWrapper";
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\feature\dynamic\IObjectWrapper.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */