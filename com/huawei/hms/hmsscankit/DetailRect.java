package com.huawei.hms.hmsscankit;

import android.os.Parcel;
import android.os.Parcelable;

public class DetailRect implements Parcelable {
  public static final Parcelable.Creator<DetailRect> CREATOR = new Parcelable.Creator<DetailRect>() {
      public DetailRect a(Parcel param1Parcel) {
        return new DetailRect(param1Parcel);
      }
      
      public DetailRect[] a(int param1Int) {
        return new DetailRect[param1Int];
      }
    };
  
  public static final String CUSTOMED_FLAG = "CustomedFlag";
  
  public static final int DEFALT_HMS_SCAN_VERSIONU = 0;
  
  public static final String FORMAT_FLAG = "FormatValue";
  
  public static final String PHOTO_MODE = "PhotoMode";
  
  public static final String RECT_FLAG = "RectValue";
  
  public static final String TYPE_TRANS = "TransType";
  
  public static final int VALUE_HMS_SCAN_VERSION = 2;
  
  public int height;
  
  public int width;
  
  public DetailRect() {}
  
  public DetailRect(int paramInt1, int paramInt2) {
    this.width = paramInt1;
    this.height = paramInt2;
  }
  
  protected DetailRect(Parcel paramParcel) {
    this.width = paramParcel.readInt();
    this.height = paramParcel.readInt();
  }
  
  public int describeContents() {
    return 0;
  }
  
  public void writeToParcel(Parcel paramParcel, int paramInt) {
    paramParcel.writeInt(this.width);
    paramParcel.writeInt(this.height);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\hmsscankit\DetailRect.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */