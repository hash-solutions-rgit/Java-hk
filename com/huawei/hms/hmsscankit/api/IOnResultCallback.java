package com.huawei.hms.hmsscankit.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.huawei.hms.ml.scan.HmsScan;

public interface IOnResultCallback extends IInterface {
  void onResult(HmsScan[] paramArrayOfHmsScan) throws RemoteException;
  
  public static abstract class Stub extends Binder implements IOnResultCallback {
    private static final String DESCRIPTOR = "com.huawei.hms.hmsscankit.api.IOnResultCallback";
    
    static final int TRANSACTION_onResult = 1;
    
    public Stub() {
      attachInterface(this, "com.huawei.hms.hmsscankit.api.IOnResultCallback");
    }
    
    public static IOnResultCallback asInterface(IBinder param1IBinder) {
      if (param1IBinder == null)
        return null; 
      IInterface iInterface = param1IBinder.queryLocalInterface("com.huawei.hms.hmsscankit.api.IOnResultCallback");
      return (iInterface != null && iInterface instanceof IOnResultCallback) ? (IOnResultCallback)iInterface : new Proxy(param1IBinder);
    }
    
    public IBinder asBinder() {
      return (IBinder)this;
    }
    
    public boolean onTransact(int param1Int1, Parcel param1Parcel1, Parcel param1Parcel2, int param1Int2) throws RemoteException {
      if (param1Int1 != 1) {
        if (param1Int1 != 1598968902)
          return super.onTransact(param1Int1, param1Parcel1, param1Parcel2, param1Int2); 
        param1Parcel2.writeString("com.huawei.hms.hmsscankit.api.IOnResultCallback");
        return true;
      } 
      param1Parcel1.enforceInterface("com.huawei.hms.hmsscankit.api.IOnResultCallback");
      onResult((HmsScan[])param1Parcel1.createTypedArray(HmsScan.CREATOR));
      param1Parcel2.writeNoException();
      return true;
    }
    
    private static class Proxy implements IOnResultCallback {
      private IBinder mRemote;
      
      Proxy(IBinder param2IBinder) {
        this.mRemote = param2IBinder;
      }
      
      public IBinder asBinder() {
        return this.mRemote;
      }
      
      public String getInterfaceDescriptor() {
        return "com.huawei.hms.hmsscankit.api.IOnResultCallback";
      }
      
      public void onResult(HmsScan[] param2ArrayOfHmsScan) throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IOnResultCallback");
          parcel1.writeTypedArray((Parcelable[])param2ArrayOfHmsScan, 0);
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
  
  private static class Proxy implements IOnResultCallback {
    private IBinder mRemote;
    
    Proxy(IBinder param1IBinder) {
      this.mRemote = param1IBinder;
    }
    
    public IBinder asBinder() {
      return this.mRemote;
    }
    
    public String getInterfaceDescriptor() {
      return "com.huawei.hms.hmsscankit.api.IOnResultCallback";
    }
    
    public void onResult(HmsScan[] param1ArrayOfHmsScan) throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IOnResultCallback");
        parcel1.writeTypedArray((Parcelable[])param1ArrayOfHmsScan, 0);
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


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\api\IOnResultCallback.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */