package com.huawei.hms.feature.dynamic;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IDynamicLoader extends IInterface {
  IObjectWrapper load(IObjectWrapper paramIObjectWrapper1, String paramString, int paramInt, IObjectWrapper paramIObjectWrapper2) throws RemoteException;
  
  public static abstract class Stub extends Binder implements IDynamicLoader {
    static final int a = 1;
    
    private static final String b = "com.huawei.hms.feature.dynamic.IDynamicLoader";
    
    public Stub() {
      attachInterface(this, "com.huawei.hms.feature.dynamic.IDynamicLoader");
    }
    
    public static IDynamicLoader asInterface(IBinder param1IBinder) {
      if (param1IBinder == null)
        return null; 
      IInterface iInterface = param1IBinder.queryLocalInterface("com.huawei.hms.feature.dynamic.IDynamicLoader");
      return (iInterface != null && iInterface instanceof IDynamicLoader) ? (IDynamicLoader)iInterface : new Proxy(param1IBinder);
    }
    
    public IBinder asBinder() {
      return (IBinder)this;
    }
    
    public boolean onTransact(int param1Int1, Parcel param1Parcel1, Parcel param1Parcel2, int param1Int2) throws RemoteException {
      if (param1Int1 != 1) {
        if (param1Int1 != 1598968902)
          return super.onTransact(param1Int1, param1Parcel1, param1Parcel2, param1Int2); 
        param1Parcel2.writeString("com.huawei.hms.feature.dynamic.IDynamicLoader");
        return true;
      } 
      param1Parcel1.enforceInterface("com.huawei.hms.feature.dynamic.IDynamicLoader");
      IObjectWrapper iObjectWrapper = load(IObjectWrapper.Stub.asInterface(param1Parcel1.readStrongBinder()), param1Parcel1.readString(), param1Parcel1.readInt(), IObjectWrapper.Stub.asInterface(param1Parcel1.readStrongBinder()));
      param1Parcel2.writeNoException();
      if (iObjectWrapper != null) {
        IBinder iBinder = iObjectWrapper.asBinder();
      } else {
        iObjectWrapper = null;
      } 
      param1Parcel2.writeStrongBinder((IBinder)iObjectWrapper);
      return true;
    }
    
    static class Proxy implements IDynamicLoader {
      private IBinder a;
      
      Proxy(IBinder param2IBinder) {
        this.a = param2IBinder;
      }
      
      public IBinder asBinder() {
        return this.a;
      }
      
      public String getInterfaceDescriptor() {
        return "com.huawei.hms.feature.dynamic.IDynamicLoader";
      }
      
      public IObjectWrapper load(IObjectWrapper param2IObjectWrapper1, String param2String, int param2Int, IObjectWrapper param2IObjectWrapper2) throws RemoteException {
        Parcel parcel2 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
          IBinder iBinder;
          parcel2.writeInterfaceToken("com.huawei.hms.feature.dynamic.IDynamicLoader");
          IObjectWrapper iObjectWrapper = null;
          if (param2IObjectWrapper1 != null) {
            iBinder = param2IObjectWrapper1.asBinder();
          } else {
            param2IObjectWrapper1 = null;
          } 
          parcel2.writeStrongBinder((IBinder)param2IObjectWrapper1);
          parcel2.writeString(param2String);
          parcel2.writeInt(param2Int);
          param2IObjectWrapper1 = iObjectWrapper;
          if (param2IObjectWrapper2 != null)
            iBinder = param2IObjectWrapper2.asBinder(); 
          parcel2.writeStrongBinder(iBinder);
          this.a.transact(1, parcel2, parcel1, 0);
          parcel1.readException();
          return IObjectWrapper.Stub.asInterface(parcel1.readStrongBinder());
        } finally {
          parcel1.recycle();
          parcel2.recycle();
        } 
      }
    }
  }
  
  static class Proxy implements IDynamicLoader {
    private IBinder a;
    
    Proxy(IBinder param1IBinder) {
      this.a = param1IBinder;
    }
    
    public IBinder asBinder() {
      return this.a;
    }
    
    public String getInterfaceDescriptor() {
      return "com.huawei.hms.feature.dynamic.IDynamicLoader";
    }
    
    public IObjectWrapper load(IObjectWrapper param1IObjectWrapper1, String param1String, int param1Int, IObjectWrapper param1IObjectWrapper2) throws RemoteException {
      Parcel parcel2 = Parcel.obtain();
      Parcel parcel1 = Parcel.obtain();
      try {
        IBinder iBinder;
        parcel2.writeInterfaceToken("com.huawei.hms.feature.dynamic.IDynamicLoader");
        IObjectWrapper iObjectWrapper = null;
        if (param1IObjectWrapper1 != null) {
          iBinder = param1IObjectWrapper1.asBinder();
        } else {
          param1IObjectWrapper1 = null;
        } 
        parcel2.writeStrongBinder((IBinder)param1IObjectWrapper1);
        parcel2.writeString(param1String);
        parcel2.writeInt(param1Int);
        param1IObjectWrapper1 = iObjectWrapper;
        if (param1IObjectWrapper2 != null)
          iBinder = param1IObjectWrapper2.asBinder(); 
        parcel2.writeStrongBinder(iBinder);
        this.a.transact(1, parcel2, parcel1, 0);
        parcel1.readException();
        return IObjectWrapper.Stub.asInterface(parcel1.readStrongBinder());
      } finally {
        parcel1.recycle();
        parcel2.recycle();
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\feature\dynamic\IDynamicLoader.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */