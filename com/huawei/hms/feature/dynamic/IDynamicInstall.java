package com.huawei.hms.feature.dynamic;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IDynamicInstall extends IInterface {
  Bundle install(IObjectWrapper paramIObjectWrapper, Bundle paramBundle) throws RemoteException;
  
  public static abstract class Stub extends Binder implements IDynamicInstall {
    static final int a = 1;
    
    private static final String b = "com.huawei.hms.feature.dynamic.IDynamicInstall";
    
    public Stub() {
      attachInterface(this, "com.huawei.hms.feature.dynamic.IDynamicInstall");
    }
    
    public static IDynamicInstall asInterface(IBinder param1IBinder) {
      if (param1IBinder == null)
        return null; 
      IInterface iInterface = param1IBinder.queryLocalInterface("com.huawei.hms.feature.dynamic.IDynamicInstall");
      return (iInterface != null && iInterface instanceof IDynamicInstall) ? (IDynamicInstall)iInterface : new Proxy(param1IBinder);
    }
    
    public IBinder asBinder() {
      return (IBinder)this;
    }
    
    public boolean onTransact(int param1Int1, Parcel param1Parcel1, Parcel param1Parcel2, int param1Int2) throws RemoteException {
      if (param1Int1 != 1) {
        if (param1Int1 != 1598968902)
          return super.onTransact(param1Int1, param1Parcel1, param1Parcel2, param1Int2); 
        param1Parcel2.writeString("com.huawei.hms.feature.dynamic.IDynamicInstall");
        return true;
      } 
      param1Parcel1.enforceInterface("com.huawei.hms.feature.dynamic.IDynamicInstall");
      IObjectWrapper iObjectWrapper = IObjectWrapper.Stub.asInterface(param1Parcel1.readStrongBinder());
      if (param1Parcel1.readInt() != 0) {
        Bundle bundle1 = (Bundle)Bundle.CREATOR.createFromParcel(param1Parcel1);
      } else {
        param1Parcel1 = null;
      } 
      Bundle bundle = install(iObjectWrapper, (Bundle)param1Parcel1);
      param1Parcel2.writeNoException();
      if (bundle != null) {
        param1Parcel2.writeInt(1);
        bundle.writeToParcel(param1Parcel2, 1);
      } else {
        param1Parcel2.writeInt(0);
      } 
      return true;
    }
    
    static class Proxy implements IDynamicInstall {
      private IBinder a;
      
      Proxy(IBinder param2IBinder) {
        this.a = param2IBinder;
      }
      
      public IBinder asBinder() {
        return this.a;
      }
      
      public String getInterfaceDescriptor() {
        return "com.huawei.hms.feature.dynamic.IDynamicInstall";
      }
      
      public Bundle install(IObjectWrapper param2IObjectWrapper, Bundle param2Bundle) throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
          Bundle bundle;
          parcel1.writeInterfaceToken("com.huawei.hms.feature.dynamic.IDynamicInstall");
          IObjectWrapper iObjectWrapper = null;
          if (param2IObjectWrapper != null) {
            IBinder iBinder = param2IObjectWrapper.asBinder();
          } else {
            param2IObjectWrapper = null;
          } 
          parcel1.writeStrongBinder((IBinder)param2IObjectWrapper);
          if (param2Bundle != null) {
            parcel1.writeInt(1);
            param2Bundle.writeToParcel(parcel1, 0);
          } else {
            parcel1.writeInt(0);
          } 
          this.a.transact(1, parcel1, parcel2, 0);
          parcel2.readException();
          param2IObjectWrapper = iObjectWrapper;
          if (parcel2.readInt() != 0)
            bundle = (Bundle)Bundle.CREATOR.createFromParcel(parcel2); 
          return bundle;
        } finally {
          parcel2.recycle();
          parcel1.recycle();
        } 
      }
    }
  }
  
  static class Proxy implements IDynamicInstall {
    private IBinder a;
    
    Proxy(IBinder param1IBinder) {
      this.a = param1IBinder;
    }
    
    public IBinder asBinder() {
      return this.a;
    }
    
    public String getInterfaceDescriptor() {
      return "com.huawei.hms.feature.dynamic.IDynamicInstall";
    }
    
    public Bundle install(IObjectWrapper param1IObjectWrapper, Bundle param1Bundle) throws RemoteException {
      Parcel parcel1 = Parcel.obtain();
      Parcel parcel2 = Parcel.obtain();
      try {
        Bundle bundle;
        parcel1.writeInterfaceToken("com.huawei.hms.feature.dynamic.IDynamicInstall");
        IObjectWrapper iObjectWrapper = null;
        if (param1IObjectWrapper != null) {
          IBinder iBinder = param1IObjectWrapper.asBinder();
        } else {
          param1IObjectWrapper = null;
        } 
        parcel1.writeStrongBinder((IBinder)param1IObjectWrapper);
        if (param1Bundle != null) {
          parcel1.writeInt(1);
          param1Bundle.writeToParcel(parcel1, 0);
        } else {
          parcel1.writeInt(0);
        } 
        this.a.transact(1, parcel1, parcel2, 0);
        parcel2.readException();
        param1IObjectWrapper = iObjectWrapper;
        if (parcel2.readInt() != 0)
          bundle = (Bundle)Bundle.CREATOR.createFromParcel(parcel2); 
        return bundle;
      } finally {
        parcel2.recycle();
        parcel1.recycle();
      } 
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\feature\dynamic\IDynamicInstall.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */