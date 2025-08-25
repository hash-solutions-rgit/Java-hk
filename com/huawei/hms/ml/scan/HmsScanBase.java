package com.huawei.hms.ml.scan;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;

public abstract class HmsScanBase implements Parcelable {
  public static final int ALL_SCAN_TYPE = 0;
  
  public static final int AZTEC_SCAN_TYPE;
  
  public static final int CODABAR_SCAN_TYPE;
  
  public static final int CODE128_SCAN_TYPE;
  
  public static final int CODE39_SCAN_TYPE;
  
  public static final int CODE93_SCAN_TYPE;
  
  public static final int DATAMATRIX_SCAN_TYPE;
  
  public static final int EAN13_SCAN_TYPE;
  
  public static final int EAN8_SCAN_TYPE;
  
  public static final int FORMAT_UNKNOWN = SCAN_TYPE.FORMAT_UNKNOWN.getUnKnown();
  
  public static final int ITF14_SCAN_TYPE;
  
  public static final int OTHER_FORM = -1;
  
  public static final int PDF417_SCAN_TYPE;
  
  public static final int QRCODE_SCAN_TYPE = SCAN_TYPE.QRCODE_SCAN_TYPE.getScanType();
  
  public static final String SCAN_FORMAT_FLAG = "ScanFormatValue";
  
  public static final int UPCCODE_A_SCAN_TYPE;
  
  public static final int UPCCODE_E_SCAN_TYPE;
  
  private int HMS_SCAN_VERSION = 2;
  
  public Point[] cornerPoints;
  
  public HmsScanAnalyzerOptions options;
  
  public byte[] originValueByte;
  
  public String originalValue;
  
  public int scanType;
  
  public int scanTypeForm;
  
  public String showResult;
  
  public double zoomValue;
  
  static {
    AZTEC_SCAN_TYPE = SCAN_TYPE.AZTEC_SCAN_TYPE.getScanType();
    DATAMATRIX_SCAN_TYPE = SCAN_TYPE.DATAMATRIX_SCAN_TYPE.getScanType();
    PDF417_SCAN_TYPE = SCAN_TYPE.PDF417_SCAN_TYPE.getScanType();
    CODE39_SCAN_TYPE = SCAN_TYPE.CODE39_SCAN_TYPE.getScanType();
    CODE93_SCAN_TYPE = SCAN_TYPE.CODE93_SCAN_TYPE.getScanType();
    CODE128_SCAN_TYPE = SCAN_TYPE.CODE128_SCAN_TYPE.getScanType();
    EAN13_SCAN_TYPE = SCAN_TYPE.EAN13_SCAN_TYPE.getScanType();
    EAN8_SCAN_TYPE = SCAN_TYPE.EAN8_SCAN_TYPE.getScanType();
    ITF14_SCAN_TYPE = SCAN_TYPE.ITF14_SCAN_TYPE.getScanType();
    UPCCODE_A_SCAN_TYPE = SCAN_TYPE.UPCCODE_A_SCAN_TYPE.getScanType();
    UPCCODE_E_SCAN_TYPE = SCAN_TYPE.UPCCODE_E_SCAN_TYPE.getScanType();
    CODABAR_SCAN_TYPE = SCAN_TYPE.CODABAR_SCAN_TYPE.getScanType();
  }
  
  public HmsScanBase() {}
  
  protected HmsScanBase(Parcel paramParcel) {
    int i = paramParcel.readInt();
    this.HMS_SCAN_VERSION = i;
    if (i >= 1) {
      this.scanType = paramParcel.readInt();
      this.originalValue = paramParcel.readString();
      this.scanTypeForm = paramParcel.readInt();
      this.showResult = paramParcel.readString();
      this.cornerPoints = (Point[])paramParcel.createTypedArray(Point.CREATOR);
      this.zoomValue = paramParcel.readDouble();
      this.originValueByte = paramParcel.createByteArray();
      detailTrans(paramParcel);
    } 
  }
  
  public HmsScanBase(String paramString1, int paramInt1, String paramString2, int paramInt2, byte[] paramArrayOfbyte, Point[] paramArrayOfPoint, HmsScanAnalyzerOptions paramHmsScanAnalyzerOptions) {
    this.originalValue = paramString1;
    this.scanType = paramInt1;
    this.showResult = paramString2;
    this.scanTypeForm = paramInt2;
    this.originValueByte = paramArrayOfbyte;
    this.cornerPoints = paramArrayOfPoint;
    this.options = paramHmsScanAnalyzerOptions;
  }
  
  public int describeContents() {
    return 0;
  }
  
  protected abstract void detailTrans(Parcel paramParcel);
  
  protected abstract void detailTransOut(Parcel paramParcel, int paramInt);
  
  public Rect getBorderRect() {
    int k = Integer.MIN_VALUE;
    int i = Integer.MAX_VALUE;
    byte b = 0;
    int j = Integer.MIN_VALUE;
    int m = Integer.MAX_VALUE;
    while (true) {
      Point[] arrayOfPoint = this.cornerPoints;
      if (b < arrayOfPoint.length) {
        Point point = arrayOfPoint[b];
        m = Math.min(m, point.x);
        i = Math.min(i, point.y);
        k = Math.max(k, point.x);
        j = Math.max(j, point.y);
        b++;
        continue;
      } 
      return new Rect(m, i, k, j);
    } 
  }
  
  public Point[] getCornerPoints() {
    return this.cornerPoints;
  }
  
  public byte[] getOriginValueByte() {
    return this.originValueByte;
  }
  
  public String getOriginalValue() {
    return this.originalValue;
  }
  
  public int getScanType() {
    return this.scanType;
  }
  
  public int getScanTypeForm() {
    return this.scanTypeForm;
  }
  
  public String getShowResult() {
    return this.showResult;
  }
  
  public double getZoomValue() {
    return this.zoomValue;
  }
  
  public void writeToParcel(Parcel paramParcel, int paramInt) {
    paramParcel.writeInt(this.HMS_SCAN_VERSION);
    paramParcel.writeInt(this.scanType);
    paramParcel.writeString(this.originalValue);
    paramParcel.writeInt(this.scanTypeForm);
    paramParcel.writeString(this.showResult);
    paramParcel.writeTypedArray((Parcelable[])this.cornerPoints, paramInt);
    paramParcel.writeDouble(this.zoomValue);
    paramParcel.writeByteArray(this.originValueByte);
    detailTransOut(paramParcel, paramInt);
  }
  
  enum SCAN_TYPE {
    ALL_SCAN_TYPE, AZTEC_SCAN_TYPE, CODABAR_SCAN_TYPE, CODE128_SCAN_TYPE, CODE39_SCAN_TYPE, CODE93_SCAN_TYPE, DATAMATRIX_SCAN_TYPE, EAN13_SCAN_TYPE, EAN8_SCAN_TYPE, FORMAT_UNKNOWN, ITF14_SCAN_TYPE, PDF417_SCAN_TYPE, QRCODE_SCAN_TYPE, UPCCODE_A_SCAN_TYPE, UPCCODE_E_SCAN_TYPE;
    
    private static final SCAN_TYPE[] $VALUES;
    
    private final int scanType;
    
    static {
      SCAN_TYPE sCAN_TYPE9 = new SCAN_TYPE("FORMAT_UNKNOWN", 0, -1);
      FORMAT_UNKNOWN = sCAN_TYPE9;
      SCAN_TYPE sCAN_TYPE10 = new SCAN_TYPE("ALL_SCAN_TYPE", 1, 0);
      ALL_SCAN_TYPE = sCAN_TYPE10;
      SCAN_TYPE sCAN_TYPE13 = new SCAN_TYPE("QRCODE_SCAN_TYPE", 2, 0);
      QRCODE_SCAN_TYPE = sCAN_TYPE13;
      SCAN_TYPE sCAN_TYPE2 = new SCAN_TYPE("AZTEC_SCAN_TYPE", 3, 1);
      AZTEC_SCAN_TYPE = sCAN_TYPE2;
      SCAN_TYPE sCAN_TYPE4 = new SCAN_TYPE("DATAMATRIX_SCAN_TYPE", 4, 2);
      DATAMATRIX_SCAN_TYPE = sCAN_TYPE4;
      SCAN_TYPE sCAN_TYPE6 = new SCAN_TYPE("PDF417_SCAN_TYPE", 5, 3);
      PDF417_SCAN_TYPE = sCAN_TYPE6;
      SCAN_TYPE sCAN_TYPE5 = new SCAN_TYPE("CODE39_SCAN_TYPE", 6, 4);
      CODE39_SCAN_TYPE = sCAN_TYPE5;
      SCAN_TYPE sCAN_TYPE3 = new SCAN_TYPE("CODE93_SCAN_TYPE", 7, 5);
      CODE93_SCAN_TYPE = sCAN_TYPE3;
      SCAN_TYPE sCAN_TYPE11 = new SCAN_TYPE("CODE128_SCAN_TYPE", 8, 6);
      CODE128_SCAN_TYPE = sCAN_TYPE11;
      SCAN_TYPE sCAN_TYPE14 = new SCAN_TYPE("EAN13_SCAN_TYPE", 9, 7);
      EAN13_SCAN_TYPE = sCAN_TYPE14;
      SCAN_TYPE sCAN_TYPE12 = new SCAN_TYPE("EAN8_SCAN_TYPE", 10, 8);
      EAN8_SCAN_TYPE = sCAN_TYPE12;
      SCAN_TYPE sCAN_TYPE15 = new SCAN_TYPE("ITF14_SCAN_TYPE", 11, 9);
      ITF14_SCAN_TYPE = sCAN_TYPE15;
      SCAN_TYPE sCAN_TYPE7 = new SCAN_TYPE("UPCCODE_A_SCAN_TYPE", 12, 10);
      UPCCODE_A_SCAN_TYPE = sCAN_TYPE7;
      SCAN_TYPE sCAN_TYPE1 = new SCAN_TYPE("UPCCODE_E_SCAN_TYPE", 13, 11);
      UPCCODE_E_SCAN_TYPE = sCAN_TYPE1;
      SCAN_TYPE sCAN_TYPE8 = new SCAN_TYPE("CODABAR_SCAN_TYPE", 14, 12);
      CODABAR_SCAN_TYPE = sCAN_TYPE8;
      $VALUES = new SCAN_TYPE[] { 
          sCAN_TYPE9, sCAN_TYPE10, sCAN_TYPE13, sCAN_TYPE2, sCAN_TYPE4, sCAN_TYPE6, sCAN_TYPE5, sCAN_TYPE3, sCAN_TYPE11, sCAN_TYPE14, 
          sCAN_TYPE12, sCAN_TYPE15, sCAN_TYPE7, sCAN_TYPE1, sCAN_TYPE8 };
    }
    
    SCAN_TYPE(int param1Int1) {
      this.scanType = param1Int1;
    }
    
    int getScanType() {
      return 1 << this.scanType;
    }
    
    int getUnKnown() {
      return this.scanType;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\scan\HmsScanBase.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */