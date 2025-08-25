package com.huawei.hms.hmsscankit.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;

public interface IRemoteCreator extends IInterface {
  IRemoteDecoderDelegate newRemoteDecoderDelegate() throws RemoteException;
  
  IRemoteHmsDecoderDelegate newRemoteHmsDecoderDelegate() throws RemoteException;
  
  IRemoteViewDelegate newRemoteViewDelegate(IObjectWrapper paramIObjectWrapper1, IObjectWrapper paramIObjectWrapper2) throws RemoteException;
  
  public static abstract class Stub extends Binder implements IRemoteCreator {
    private static final String DESCRIPTOR = "com.huawei.hms.hmsscankit.api.IRemoteCreator";
    
    static final int TRANSACTION_newRemoteDecoderDelegate = 2;
    
    static final int TRANSACTION_newRemoteHmsDecoderDelegate = 3;
    
    static final int TRANSACTION_newRemoteViewDelegate = 1;
    
    public Stub() {
      attachInterface(this, "com.huawei.hms.hmsscankit.api.IRemoteCreator");
    }
    
    public static IRemoteCreator asInterface(IBinder param1IBinder) {
      if (param1IBinder == null)
        return null; 
      IInterface iInterface = param1IBinder.queryLocalInterface("com.huawei.hms.hmsscankit.api.IRemoteCreator");
      return (iInterface != null && iInterface instanceof IRemoteCreator) ? (IRemoteCreator)iInterface : new Proxy(param1IBinder);
    }
    
    public IBinder asBinder() {
      return (IBinder)this;
    }
    
    public boolean onTransact(int param1Int1, Parcel param1Parcel1, Parcel param1Parcel2, int param1Int2) throws RemoteException {
      IBinder iBinder2;
      IBinder iBinder1;
      IBinder iBinder3 = null;
      IRemoteHmsDecoderDelegate iRemoteHmsDecoderDelegate2 = null;
      Parcel parcel = null;
      if (param1Int1 != 1) {
        if (param1Int1 != 2) {
          if (param1Int1 != 3) {
            if (param1Int1 != 1598968902)
              return super.onTransact(param1Int1, param1Parcel1, param1Parcel2, param1Int2); 
            param1Parcel2.writeString("com.huawei.hms.hmsscankit.api.IRemoteCreator");
            return true;
          } 
          param1Parcel1.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteCreator");
          iRemoteHmsDecoderDelegate2 = newRemoteHmsDecoderDelegate();
          param1Parcel2.writeNoException();
          param1Parcel1 = parcel;
          if (iRemoteHmsDecoderDelegate2 != null)
            iBinder2 = iRemoteHmsDecoderDelegate2.asBinder(); 
          param1Parcel2.writeStrongBinder(iBinder2);
          return true;
        } 
        iBinder2.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteCreator");
        IRemoteDecoderDelegate iRemoteDecoderDelegate = newRemoteDecoderDelegate();
        param1Parcel2.writeNoException();
        iBinder2 = iBinder3;
        if (iRemoteDecoderDelegate != null)
          iBinder2 = iRemoteDecoderDelegate.asBinder(); 
        param1Parcel2.writeStrongBinder(iBinder2);
        return true;
      } 
      iBinder2.enforceInterface("com.huawei.hms.hmsscankit.api.IRemoteCreator");
      IRemoteViewDelegate iRemoteViewDelegate = newRemoteViewDelegate(IObjectWrapper.Stub.asInterface(iBinder2.readStrongBinder()), IObjectWrapper.Stub.asInterface(iBinder2.readStrongBinder()));
      param1Parcel2.writeNoException();
      IRemoteHmsDecoderDelegate iRemoteHmsDecoderDelegate1 = iRemoteHmsDecoderDelegate2;
      if (iRemoteViewDelegate != null)
        iBinder1 = iRemoteViewDelegate.asBinder(); 
      param1Parcel2.writeStrongBinder(iBinder1);
      return true;
    }
    
    private static class Proxy implements IRemoteCreator {
      private IBinder mRemote;
      
      Proxy(IBinder param2IBinder) {
        this.mRemote = param2IBinder;
      }
      
      public IBinder asBinder() {
        return this.mRemote;
      }
      
      public String getInterfaceDescriptor() {
        return "com.huawei.hms.hmsscankit.api.IRemoteCreator";
      }
      
      public IRemoteDecoderDelegate newRemoteDecoderDelegate() throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteCreator");
          this.mRemote.transact(2, parcel1, parcel2, 0);
          parcel2.readException();
          return IRemoteDecoderDelegate.Stub.asInterface(parcel2.readStrongBinder());
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
      
      public IRemoteHmsDecoderDelegate newRemoteHmsDecoderDelegate() throws RemoteException {
        Parcel parcel2 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
          parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteCreator");
          this.mRemote.transact(3, parcel2, parcel1, 0);
          parcel1.readException();
          return IRemoteHmsDecoderDelegate.Stub.asInterface(parcel1.readStrongBinder());
        } finally {
          parcel1.recycle();
          parcel2.recycle();
        } 
      }
      
      public IRemoteViewDelegate newRemoteViewDelegate(IObjectWrapper param2IObjectWrapper1, IObjectWrapper param2IObjectWrapper2) throws RemoteException {
        Parcel parcel2 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
          IBinder iBinder;
          parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteCreator");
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
          return IRemoteViewDelegate.Stub.asInterface(parcel1.readStrongBinder());
        } finally {
          parcel1.recycle();
          parcel2.recycle();
        } 
      }
    }
  }
  
  private static class Proxy implements IRemoteCreator {
    private IBinder mRemote;
    
    Proxy(IBinder param1IBinder) {
      this.mRemote = param1IBinder;
    }
    
    public IBinder asBinder() {
      return this.mRemote;
    }
    
    public String getInterfaceDescriptor() {
      return "com.huawei.hms.hmsscankit.api.IRemoteCreator";
    }
    
    public IRemoteDecoderDelegate newRemoteDecoderDelegate() throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        parcel1.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteCreator");
        this.mRemote.transact(2, parcel1, parcel2, 0);
        parcel2.readException();
        return IRemoteDecoderDelegate.Stub.asInterface(parcel2.readStrongBinder());
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
    
    public IRemoteHmsDecoderDelegate newRemoteHmsDecoderDelegate() throws RemoteException {
      Parcel parcel2 = Parcel.obtain();
      Parcel parcel1 = Parcel.obtain();
      try {
        parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteCreator");
        this.mRemote.transact(3, parcel2, parcel1, 0);
        parcel1.readException();
        return IRemoteHmsDecoderDelegate.Stub.asInterface(parcel1.readStrongBinder());
      } finally {
        parcel1.recycle();
        parcel2.recycle();
      } 
    }
    
    public IRemoteViewDelegate newRemoteViewDelegate(IObjectWrapper param1IObjectWrapper1, IObjectWrapper param1IObjectWrapper2) throws RemoteException {
      Parcel parcel2 = Parcel.obtain();
      Parcel parcel1 = Parcel.obtain();
      try {
        IBinder iBinder;
        parcel2.writeInterfaceToken("com.huawei.hms.hmsscankit.api.IRemoteCreator");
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
        return IRemoteViewDelegate.Stub.asInterface(parcel1.readStrongBinder());
      } finally {
        parcel1.recycle();
        parcel2.recycle();
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\api\IRemoteCreator.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */