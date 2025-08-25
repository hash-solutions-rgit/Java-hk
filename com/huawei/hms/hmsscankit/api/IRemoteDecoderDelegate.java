package com.huawei.hms.hmsscankit.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.ml.scan.HmsScan;

public interface IRemoteDecoderDelegate extends IInterface {
  IObjectWrapper buildBitmap(IObjectWrapper paramIObjectWrapper) throws RemoteException;
  
  void buildBitmapLog(IObjectWrapper paramIObjectWrapper) throws RemoteException;
  
  HmsScan[] decodeWithBitmap(IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) throws RemoteException;
  
  public static abstract class Stub extends Binder implements IRemoteDecoderDelegate {
    private static final String DESCRIPTOR = "com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate";
    
    static final int TRANSACTION_buildBitmap = 3;
    
    static final int TRANSACTION_buildBitmapLog = 2;
    
    static final int TRANSACTION_decodeWithBitmap = 1;
    
    public Stub() {
      attachInterface(this, "com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate");
    }
    
    public static IRemoteDecoderDelegate asInterface(IBinder param1IBinder) {
      if (param1IBinder == null)
        return null; 
      IInterface iInterface = param1IBinder.queryLocalInterface("com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate");
      return (iInterface != null && iInterface instanceof IRemoteDecoderDelegate) ? (IRemoteDecoderDelegate)iInterface : new Proxy(param1IBinder);
    }
    
    public IBinder asBinder() {
      return (IBinder)this;
    }
    
    public boolean onTransact(int param1Int1, Parcel param1Parcel1, Parcel param1Parcel2, int param1Int2) throws RemoteException {
      IObjectWrapper iObjectWrapper;
      if (param1Int1 != 1) {
        if (param1Int1 != 2) {
          if (param1Int1 != 3) {
            if (param1Int1 != 1598968902)
              return super.onTransact(param1Int1, param1Parcel1, param1Parcel2, param1Int2); 
            param1Parcel2.writeString("com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate");
            return true;
          } 
          param1Parcel1.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate");
          iObjectWrapper = buildBitmap(IObjectWrapper.Stub.asInterface(param1Parcel1.readStrongBinder()));
          param1Parcel2.writeNoException();
          if (iObjectWrapper != null) {
            IBinder iBinder = iObjectWrapper.asBinder();
          } else {
            iObjectWrapper = null;
          } 
          param1Parcel2.writeStrongBinder((IBinder)iObjectWrapper);
          return true;
        } 
        iObjectWrapper.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate");
        buildBitmapLog(IObjectWrapper.Stub.asInterface(iObjectWrapper.readStrongBinder()));
        param1Parcel2.writeNoException();
        return true;
      } 
      iObjectWrapper.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate");
      HmsScan[] arrayOfHmsScan = decodeWithBitmap(IObjectWrapper.Stub.asInterface(iObjectWrapper.readStrongBinder()), IObjectWrapper.Stub.asInterface(iObjectWrapper.readStrongBinder()));
      param1Parcel2.writeNoException();
      param1Parcel2.writeTypedArray((Parcelable[])arrayOfHmsScan, 1);
      return true;
    }
    
    private static class Proxy implements IRemoteDecoderDelegate {
      private IBinder mRemote;
      
      Proxy(IBinder param2IBinder) {
        this.mRemote = param2IBinder;
      }
      
      public IBinder asBinder() {
        return this.mRemote;
      }
      
      public IObjectWrapper buildBitmap(IObjectWrapper param2IObjectWrapper) throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate");
          if (param2IObjectWrapper != null) {
            IBinder iBinder = param2IObjectWrapper.asBinder();
          } else {
            param2IObjectWrapper = null;
          } 
          parcel1.writeStrongBinder((IBinder)param2IObjectWrapper);
          this.mRemote.transact(3, parcel1, parcel2, 0);
          parcel2.readException();
          param2IObjectWrapper = IObjectWrapper.Stub.asInterface(parcel2.readStrongBinder());
          return param2IObjectWrapper;
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
      
      public void buildBitmapLog(IObjectWrapper param2IObjectWrapper) throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate");
          if (param2IObjectWrapper != null) {
            IBinder iBinder = param2IObjectWrapper.asBinder();
          } else {
            param2IObjectWrapper = null;
          } 
          parcel1.writeStrongBinder((IBinder)param2IObjectWrapper);
          this.mRemote.transact(2, parcel1, parcel2, 0);
          parcel2.readException();
          return;
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
      
      public HmsScan[] decodeWithBitmap(IObjectWrapper param2IObjectWrapper1, IObjectWrapper param2IObjectWrapper2) throws RemoteException {
        Parcel parcel2 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
          IBinder iBinder;
          parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate");
          IObjectWrapper iObjectWrapper = null;
          if (param2IObjectWrapper1 != null) {
            iBinder = param2IObjectWrapper1.asBinder();
          } else {
            param2IObjectWrapper1 = null;
          } 
          parcel2.writeStrongBinder((IBinder)param2IObjectWrapper1);
          param2IObjectWrapper1 = iObjectWrapper;
          if (param2IObjectWrapper2 != null)
            iBinder = param2IObjectWrapper2.asBinder(); 
          parcel2.writeStrongBinder(iBinder);
          this.mRemote.transact(1, parcel2, parcel1, 0);
          parcel1.readException();
          return (HmsScan[])parcel1.createTypedArray(HmsScan.CREATOR);
        } finally {
          parcel1.recycle();
          parcel2.recycle();
        } 
      }
      
      public String getInterfaceDescriptor() {
        return "com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate";
      }
    }
  }
  
  private static class Proxy implements IRemoteDecoderDelegate {
    private IBinder mRemote;
    
    Proxy(IBinder param1IBinder) {
      this.mRemote = param1IBinder;
    }
    
    public IBinder asBinder() {
      return this.mRemote;
    }
    
    public IObjectWrapper buildBitmap(IObjectWrapper param1IObjectWrapper) throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate");
        if (param1IObjectWrapper != null) {
          IBinder iBinder = param1IObjectWrapper.asBinder();
        } else {
          param1IObjectWrapper = null;
        } 
        parcel1.writeStrongBinder((IBinder)param1IObjectWrapper);
        this.mRemote.transact(3, parcel1, parcel2, 0);
        parcel2.readException();
        param1IObjectWrapper = IObjectWrapper.Stub.asInterface(parcel2.readStrongBinder());
        return param1IObjectWrapper;
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
    
    public void buildBitmapLog(IObjectWrapper param1IObjectWrapper) throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate");
        if (param1IObjectWrapper != null) {
          IBinder iBinder = param1IObjectWrapper.asBinder();
        } else {
          param1IObjectWrapper = null;
        } 
        parcel1.writeStrongBinder((IBinder)param1IObjectWrapper);
        this.mRemote.transact(2, parcel1, parcel2, 0);
        parcel2.readException();
        return;
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
    
    public HmsScan[] decodeWithBitmap(IObjectWrapper param1IObjectWrapper1, IObjectWrapper param1IObjectWrapper2) throws RemoteException {
      Parcel parcel2 = Parcel.obtain();
      Parcel parcel1 = Parcel.obtain();
      try {
        IBinder iBinder;
        parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate");
        IObjectWrapper iObjectWrapper = null;
        if (param1IObjectWrapper1 != null) {
          iBinder = param1IObjectWrapper1.asBinder();
        } else {
          param1IObjectWrapper1 = null;
        } 
        parcel2.writeStrongBinder((IBinder)param1IObjectWrapper1);
        param1IObjectWrapper1 = iObjectWrapper;
        if (param1IObjectWrapper2 != null)
          iBinder = param1IObjectWrapper2.asBinder(); 
        parcel2.writeStrongBinder(iBinder);
        this.mRemote.transact(1, parcel2, parcel1, 0);
        parcel1.readException();
        return (HmsScan[])parcel1.createTypedArray(HmsScan.CREATOR);
      } finally {
        parcel1.recycle();
        parcel2.recycle();
      } 
    }
    
    public String getInterfaceDescriptor() {
      return "com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate";
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\api\IRemoteDecoderDelegate.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */