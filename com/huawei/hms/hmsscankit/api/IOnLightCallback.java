package com.huawei.hms.hmsscankit.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IOnLightCallback extends IInterface {
  void onVisibleChanged(boolean paramBoolean) throws RemoteException;
  
  public static abstract class Stub extends Binder implements IOnLightCallback {
    private static final String DESCRIPTOR = "com.huawei.hms.hmsscankit.api.IOnLightCallback";
    
    static final int TRANSACTION_onVisibleChanged = 1;
    
    public Stub() {
      attachInterface(this, "com.huawei.hms.hmsscankit.api.IOnLightCallback");
    }
    
    public static IOnLightCallback asInterface(IBinder param1IBinder) {
      if (param1IBinder == null)
        return null; 
      IInterface iInterface = param1IBinder.queryLocalInterface("com.huawei.hms.hmsscankit.api.IOnLightCallback");
      return (iInterface != null && iInterface instanceof IOnLightCallback) ? (IOnLightCallback)iInterface : new Proxy(param1IBinder);
    }
    
    public IBinder asBinder() {
      return (IBinder)this;
    }
    
    public boolean onTransact(int param1Int1, Parcel param1Parcel1, Parcel param1Parcel2, int param1Int2) throws RemoteException {
      boolean bool;
      if (param1Int1 != 1) {
        if (param1Int1 != 1598968902)
          return super.onTransact(param1Int1, param1Parcel1, param1Parcel2, param1Int2); 
        param1Parcel2.writeString("com.huawei.hms.hmsscankit.api.IOnLightCallback");
        return true;
      } 
      param1Parcel1.enforceInterface("com.huawei.hms.hmsscankit.api.IOnLightCallback");
      if (param1Parcel1.readInt() != 0) {
        bool = true;
      } else {
        bool = false;
      } 
      onVisibleChanged(bool);
      param1Parcel2.writeNoException();
      return true;
    }
    
    private static class Proxy implements IOnLightCallback {
      private IBinder mRemote;
      
      Proxy(IBinder param2IBinder) {
        this.mRemote = param2IBinder;
      }
      
      public IBinder asBinder() {
        return this.mRemote;
      }
      
      public String getInterfaceDescriptor() {
        return "com.huawei.hms.hmsscankit.api.IOnLightCallback";
      }
      
      public void onVisibleChanged(boolean param2Boolean) throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          boolean bool;
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IOnLightCallback");
          if (param2Boolean) {
            bool = true;
          } else {
            bool = false;
          } 
          parcel1.writeInt(bool);
          this.mRemote.transact(1, parcel1, parcel2, 0);
          parcel2.readException();
          return;
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
    }
  }
  
  private static class Proxy implements IOnLightCallback {
    private IBinder mRemote;
    
    Proxy(IBinder param1IBinder) {
      this.mRemote = param1IBinder;
    }
    
    public IBinder asBinder() {
      return this.mRemote;
    }
    
    public String getInterfaceDescriptor() {
      return "com.huawei.hms.hmsscankit.api.IOnLightCallback";
    }
    
    public void onVisibleChanged(boolean param1Boolean) throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        boolean bool;
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IOnLightCallback");
        if (param1Boolean) {
          bool = true;
        } else {
          bool = false;
        } 
        parcel1.writeInt(bool);
        this.mRemote.transact(1, parcel1, parcel2, 0);
        parcel2.readException();
        return;
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\api\IOnLightCallback.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */