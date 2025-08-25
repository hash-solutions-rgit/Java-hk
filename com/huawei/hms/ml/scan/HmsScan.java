package com.huawei.hms.ml.scan;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.huawei.hms.scankit.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HmsScan extends HmsScanBase {
  public static final int ARTICLE_NUMBER_FORM = SCAN_TYPE_FORMAT.ARTICLE_NUMBER_FORM.getScanType();
  
  public static final int BOOK_MARK_FORM;
  
  public static final int CONTACT_DETAIL_FORM;
  
  public static final Parcelable.Creator<HmsScan> CREATOR;
  
  public static final int DRIVER_INFO_FORM;
  
  public static final int EMAIL_CONTENT_FORM;
  
  public static final int EVENT_INFO_FORM;
  
  public static final int ISBN_NUMBER_FORM;
  
  public static final int LOCATION_COORDINATE_FORM;
  
  public static final int PURE_TEXT_FORM = SCAN_TYPE_FORMAT.PURE_TEXT_FORM.getScanType();
  
  public static final int SMS_FORM;
  
  public static final int TEL_PHONE_NUMBER_FORM;
  
  public static final int URL_FORM;
  
  public static final int VEHICLEINFO_FORM;
  
  public static final int WIFI_CONNECT_INFO_FORM;
  
  public BookMarkInfo bookMarkInfo;
  
  public ContactDetail contactDetail;
  
  public DriverInfo driverInfo;
  
  public EmailContent emailContent;
  
  public EventInfo eventInfo;
  
  public LinkUrl linkUrl;
  
  public LocationCoordinate locationCoordinate;
  
  public SmsContent smsContent;
  
  public TelPhoneNumber telPhoneNumber;
  
  public VehicleInfo vehicleInfo;
  
  public WiFiConnectionInfo wifiConnectionInfo;
  
  static {
    ISBN_NUMBER_FORM = SCAN_TYPE_FORMAT.ISBN_NUMBER_FORM.getScanType();
    EVENT_INFO_FORM = SCAN_TYPE_FORMAT.EVENT_INFO_FORM.getScanType();
    CONTACT_DETAIL_FORM = SCAN_TYPE_FORMAT.CONTACT_DETAIL_FORM.getScanType();
    BOOK_MARK_FORM = SCAN_TYPE_FORMAT.BOOK_MARK_FORM.getScanType();
    DRIVER_INFO_FORM = SCAN_TYPE_FORMAT.DRIVER_INFO_FORM.getScanType();
    EMAIL_CONTENT_FORM = SCAN_TYPE_FORMAT.EMAIL_CONTENT_FORM.getScanType();
    LOCATION_COORDINATE_FORM = SCAN_TYPE_FORMAT.LOCATION_COORDINATE_FORM.getScanType();
    TEL_PHONE_NUMBER_FORM = SCAN_TYPE_FORMAT.TEL_PHONE_NUMBER_FORM.getScanType();
    SMS_FORM = SCAN_TYPE_FORMAT.SMS_FORM.getScanType();
    URL_FORM = SCAN_TYPE_FORMAT.URL_FORM.getScanType();
    WIFI_CONNECT_INFO_FORM = SCAN_TYPE_FORMAT.WIFI_CONNECT_INFO_FORM.getScanType();
    CREATOR = new Parcelable.Creator<HmsScan>() {
        public HmsScan createFromParcel(Parcel param1Parcel) {
          return new HmsScan(param1Parcel);
        }
        
        public HmsScan[] newArray(int param1Int) {
          return new HmsScan[param1Int];
        }
      };
    VEHICLEINFO_FORM = SCAN_TYPE_FORMAT.VEHICLEINFO_FORM.getScanType();
  }
  
  public HmsScan() {}
  
  protected HmsScan(Parcel paramParcel) {
    super(paramParcel);
  }
  
  public HmsScan(String paramString1, int paramInt1, String paramString2, int paramInt2, byte[] paramArrayOfbyte, Point[] paramArrayOfPoint, HmsScanAnalyzerOptions paramHmsScanAnalyzerOptions) {
    super(paramString1, paramInt1, paramString2, paramInt2, paramArrayOfbyte, paramArrayOfPoint, paramHmsScanAnalyzerOptions);
  }
  
  public HmsScan(String paramString1, int paramInt1, String paramString2, int paramInt2, byte[] paramArrayOfbyte, Point[] paramArrayOfPoint, HmsScanAnalyzerOptions paramHmsScanAnalyzerOptions, t paramt) {
    super(paramString1, paramInt1, paramString2, paramInt2, paramArrayOfbyte, paramArrayOfPoint, paramHmsScanAnalyzerOptions);
    if (paramt != null && paramt.a() != null)
      if (paramInt2 == ARTICLE_NUMBER_FORM) {
        Log.i("Hms", "ARTICLE_NUMBER_FORM");
      } else if (paramInt2 == EMAIL_CONTENT_FORM) {
        this.emailContent = (EmailContent)paramt.a();
      } else if (paramInt2 == TEL_PHONE_NUMBER_FORM) {
        this.telPhoneNumber = (TelPhoneNumber)paramt.a();
      } else if (paramInt2 == PURE_TEXT_FORM) {
        Log.i("Hms", "PURE_TEXT_FORM");
      } else if (paramInt2 == SMS_FORM) {
        this.smsContent = (SmsContent)paramt.a();
      } else if (paramInt2 == URL_FORM) {
        this.linkUrl = (LinkUrl)paramt.a();
      } else if (paramInt2 == WIFI_CONNECT_INFO_FORM) {
        this.wifiConnectionInfo = (WiFiConnectionInfo)paramt.a();
      } else if (paramInt2 == EVENT_INFO_FORM) {
        this.eventInfo = (EventInfo)paramt.a();
      } else if (paramInt2 == CONTACT_DETAIL_FORM) {
        this.contactDetail = (ContactDetail)paramt.a();
      } else if (paramInt2 == DRIVER_INFO_FORM) {
        this.driverInfo = (DriverInfo)paramt.a();
      } else if (paramInt2 == LOCATION_COORDINATE_FORM) {
        this.locationCoordinate = (LocationCoordinate)paramt.a();
      } else if (paramInt2 == ISBN_NUMBER_FORM) {
        Log.i("Hms", "ISBN_NUMBER_FORM");
      } else if (paramInt2 == BOOK_MARK_FORM) {
        this.bookMarkInfo = (BookMarkInfo)paramt.a();
      } else if (paramInt2 == VEHICLEINFO_FORM) {
        this.vehicleInfo = (VehicleInfo)paramt.a();
      }  
  }
  
  public int describeContents() {
    return 0;
  }
  
  protected void detailTrans(Parcel paramParcel) {
    if (this.scanTypeForm == ARTICLE_NUMBER_FORM) {
      Log.i("Hms", "ARTICLE_NUMBER_FORM");
    } else if (this.scanTypeForm == EMAIL_CONTENT_FORM) {
      this.emailContent = (EmailContent)paramParcel.readParcelable(EmailContent.class.getClassLoader());
    } else if (this.scanTypeForm == TEL_PHONE_NUMBER_FORM) {
      this.telPhoneNumber = (TelPhoneNumber)paramParcel.readParcelable(TelPhoneNumber.class.getClassLoader());
    } else if (this.scanTypeForm == PURE_TEXT_FORM) {
      Log.i("Hms", "PURE_TEXT_FORM");
    } else if (this.scanTypeForm == SMS_FORM) {
      this.smsContent = (SmsContent)paramParcel.readParcelable(SmsContent.class.getClassLoader());
    } else if (this.scanTypeForm == URL_FORM) {
      this.linkUrl = (LinkUrl)paramParcel.readParcelable(LinkUrl.class.getClassLoader());
    } else if (this.scanTypeForm == WIFI_CONNECT_INFO_FORM) {
      this.wifiConnectionInfo = (WiFiConnectionInfo)paramParcel.readParcelable(WiFiConnectionInfo.class.getClassLoader());
    } else if (this.scanTypeForm == EVENT_INFO_FORM) {
      this.eventInfo = (EventInfo)paramParcel.readParcelable(EventInfo.class.getClassLoader());
    } else if (this.scanTypeForm == CONTACT_DETAIL_FORM) {
      this.contactDetail = (ContactDetail)paramParcel.readParcelable(ContactDetail.class.getClassLoader());
    } else if (this.scanTypeForm == DRIVER_INFO_FORM) {
      this.driverInfo = (DriverInfo)paramParcel.readParcelable(DriverInfo.class.getClassLoader());
    } else if (this.scanTypeForm == LOCATION_COORDINATE_FORM) {
      this.locationCoordinate = (LocationCoordinate)paramParcel.readParcelable(LocationCoordinate.class.getClassLoader());
    } 
  }
  
  protected void detailTransOut(Parcel paramParcel, int paramInt) {
    if (this.scanTypeForm == ARTICLE_NUMBER_FORM) {
      Log.i("Hms", "ARTICLE_NUMBER_FORM");
    } else if (this.scanTypeForm == EMAIL_CONTENT_FORM) {
      paramParcel.writeParcelable(this.emailContent, paramInt);
    } else if (this.scanTypeForm == TEL_PHONE_NUMBER_FORM) {
      paramParcel.writeParcelable(this.telPhoneNumber, paramInt);
    } else if (this.scanTypeForm == PURE_TEXT_FORM) {
      Log.i("Hms", "PURE_TEXT_FORM");
    } else if (this.scanTypeForm == SMS_FORM) {
      paramParcel.writeParcelable(this.smsContent, paramInt);
    } else if (this.scanTypeForm == URL_FORM) {
      paramParcel.writeParcelable(this.linkUrl, paramInt);
    } else if (this.scanTypeForm == WIFI_CONNECT_INFO_FORM) {
      paramParcel.writeParcelable(this.wifiConnectionInfo, paramInt);
    } else if (this.scanTypeForm == EVENT_INFO_FORM) {
      paramParcel.writeParcelable(this.eventInfo, paramInt);
    } else if (this.scanTypeForm == CONTACT_DETAIL_FORM) {
      paramParcel.writeParcelable(this.contactDetail, paramInt);
    } else if (this.scanTypeForm == DRIVER_INFO_FORM) {
      paramParcel.writeParcelable(this.driverInfo, paramInt);
    } else if (this.scanTypeForm == LOCATION_COORDINATE_FORM) {
      paramParcel.writeParcelable(this.locationCoordinate, paramInt);
    } 
  }
  
  public BookMarkInfo getBookMarkInfo() {
    return this.bookMarkInfo;
  }
  
  public ContactDetail getContactDetail() {
    return this.contactDetail;
  }
  
  public DriverInfo getDriverInfo() {
    return this.driverInfo;
  }
  
  public EmailContent getEmailContent() {
    return this.emailContent;
  }
  
  public EventInfo getEventInfo() {
    return this.eventInfo;
  }
  
  public LinkUrl getLinkUrl() {
    return this.linkUrl;
  }
  
  public LocationCoordinate getLocationCoordinate() {
    return this.locationCoordinate;
  }
  
  public SmsContent getSmsContent() {
    return this.smsContent;
  }
  
  public TelPhoneNumber getTelPhoneNumber() {
    return this.telPhoneNumber;
  }
  
  public VehicleInfo getVehicleInfo() {
    return this.vehicleInfo;
  }
  
  public WiFiConnectionInfo getWiFiConnectionInfo() {
    return this.wifiConnectionInfo;
  }
  
  public HmsScan setZoomValue(double paramDouble) {
    this.zoomValue = paramDouble;
    return this;
  }
  
  public void writeToParcel(Parcel paramParcel, int paramInt) {
    super.writeToParcel(paramParcel, paramInt);
  }
  
  public static class AddressInfo implements Parcelable {
    public static final Parcelable.Creator<AddressInfo> CREATOR;
    
    public static final int OFFICE_TYPE = ADDRESS_TYPE.OFFICE_TYPE.getAddressType();
    
    public static final int OTHER_USE_TYPE = ADDRESS_TYPE.OTHER_USE_TYPE.getAddressType();
    
    public static final int RESIDENTIAL_USE_TYPE = ADDRESS_TYPE.RESIDENTIAL_USE_TYPE.getAddressType();
    
    public String[] addressDetails;
    
    public int addressType;
    
    static {
      CREATOR = new Parcelable.Creator<AddressInfo>() {
          public HmsScan.AddressInfo createFromParcel(Parcel param2Parcel) {
            return new HmsScan.AddressInfo(param2Parcel);
          }
          
          public HmsScan.AddressInfo[] newArray(int param2Int) {
            return new HmsScan.AddressInfo[param2Int];
          }
        };
    }
    
    public AddressInfo() {}
    
    protected AddressInfo(Parcel param1Parcel) {
      this.addressDetails = param1Parcel.createStringArray();
      this.addressType = param1Parcel.readInt();
    }
    
    public AddressInfo(String[] param1ArrayOfString, int param1Int) {
      this.addressDetails = param1ArrayOfString;
      this.addressType = param1Int;
    }
    
    public int describeContents() {
      return 0;
    }
    
    public String[] getAddressDetails() {
      return this.addressDetails;
    }
    
    public int getAddressType() {
      return this.addressType;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeStringArray(this.addressDetails);
      param1Parcel.writeInt(this.addressType);
    }
    
    enum ADDRESS_TYPE {
      OFFICE_TYPE, OTHER_USE_TYPE, RESIDENTIAL_USE_TYPE;
      
      private static final ADDRESS_TYPE[] $VALUES;
      
      private final int addressType;
      
      static {
        ADDRESS_TYPE aDDRESS_TYPE2 = new ADDRESS_TYPE("OTHER_USE_TYPE", 0, -1);
        OTHER_USE_TYPE = aDDRESS_TYPE2;
        ADDRESS_TYPE aDDRESS_TYPE3 = new ADDRESS_TYPE("OFFICE_TYPE", 1, 1);
        OFFICE_TYPE = aDDRESS_TYPE3;
        ADDRESS_TYPE aDDRESS_TYPE1 = new ADDRESS_TYPE("RESIDENTIAL_USE_TYPE", 2, 0);
        RESIDENTIAL_USE_TYPE = aDDRESS_TYPE1;
        $VALUES = new ADDRESS_TYPE[] { aDDRESS_TYPE2, aDDRESS_TYPE3, aDDRESS_TYPE1 };
      }
      
      ADDRESS_TYPE(int param2Int1) {
        this.addressType = param2Int1;
      }
      
      int getAddressType() {
        return this.addressType;
      }
    }
  }
  
  static final class null implements Parcelable.Creator<AddressInfo> {
    public HmsScan.AddressInfo createFromParcel(Parcel param1Parcel) {
      return new HmsScan.AddressInfo(param1Parcel);
    }
    
    public HmsScan.AddressInfo[] newArray(int param1Int) {
      return new HmsScan.AddressInfo[param1Int];
    }
  }
  
  enum ADDRESS_TYPE {
    OFFICE_TYPE, OTHER_USE_TYPE, RESIDENTIAL_USE_TYPE;
    
    private static final ADDRESS_TYPE[] $VALUES;
    
    private final int addressType;
    
    static {
      ADDRESS_TYPE aDDRESS_TYPE2 = new ADDRESS_TYPE("OTHER_USE_TYPE", 0, -1);
      OTHER_USE_TYPE = aDDRESS_TYPE2;
      ADDRESS_TYPE aDDRESS_TYPE3 = new ADDRESS_TYPE("OFFICE_TYPE", 1, 1);
      OFFICE_TYPE = aDDRESS_TYPE3;
      ADDRESS_TYPE aDDRESS_TYPE1 = new ADDRESS_TYPE("RESIDENTIAL_USE_TYPE", 2, 0);
      RESIDENTIAL_USE_TYPE = aDDRESS_TYPE1;
      $VALUES = new ADDRESS_TYPE[] { aDDRESS_TYPE2, aDDRESS_TYPE3, aDDRESS_TYPE1 };
    }
    
    ADDRESS_TYPE(int param1Int1) {
      this.addressType = param1Int1;
    }
    
    int getAddressType() {
      return this.addressType;
    }
  }
  
  public static class BookMarkInfo implements Parcelable {
    public static final Parcelable.Creator<HmsScan.ContactDetail> CREATOR = new Parcelable.Creator<HmsScan.ContactDetail>() {
        public HmsScan.ContactDetail createFromParcel(Parcel param2Parcel) {
          return new HmsScan.ContactDetail(param2Parcel);
        }
        
        public HmsScan.ContactDetail[] newArray(int param2Int) {
          return new HmsScan.ContactDetail[param2Int];
        }
      };
    
    public int bookNum;
    
    public String bookPlaceInfo;
    
    public int bookType;
    
    public String bookUri;
    
    public BookMarkInfo() {}
    
    public BookMarkInfo(int param1Int1, int param1Int2, String param1String) {
      this(param1Int1, param1Int2, null, param1String);
    }
    
    public BookMarkInfo(int param1Int1, int param1Int2, String param1String1, String param1String2) {
      this.bookType = param1Int1;
      this.bookNum = param1Int2;
      this.bookPlaceInfo = param1String1;
      this.bookUri = param1String2;
    }
    
    protected BookMarkInfo(Parcel param1Parcel) {
      this.bookType = param1Parcel.readInt();
      this.bookNum = param1Parcel.readInt();
      this.bookPlaceInfo = param1Parcel.readString();
      this.bookUri = param1Parcel.readString();
    }
    
    public int describeContents() {
      return 0;
    }
    
    public int getBookNum() {
      return this.bookNum;
    }
    
    public String getBookPlaceInfo() {
      return this.bookPlaceInfo;
    }
    
    public int getBookType() {
      return this.bookType;
    }
    
    public String getBookUri() {
      return this.bookUri;
    }
    
    public void setBookNum(int param1Int) {
      this.bookNum = param1Int;
    }
    
    public void setBookPlaceInfo(String param1String) {
      this.bookPlaceInfo = param1String;
    }
    
    public void setBookType(int param1Int) {
      this.bookType = param1Int;
    }
    
    public void setBookUri(String param1String) {
      this.bookUri = param1String;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeInt(this.bookType);
      param1Parcel.writeInt(this.bookNum);
      param1Parcel.writeString(this.bookPlaceInfo);
      param1Parcel.writeString(this.bookUri);
    }
  }
  
  static final class null implements Parcelable.Creator<ContactDetail> {
    public HmsScan.ContactDetail createFromParcel(Parcel param1Parcel) {
      return new HmsScan.ContactDetail(param1Parcel);
    }
    
    public HmsScan.ContactDetail[] newArray(int param1Int) {
      return new HmsScan.ContactDetail[param1Int];
    }
  }
  
  public static class ContactDetail implements Parcelable {
    public static final Parcelable.Creator<ContactDetail> CREATOR = new Parcelable.Creator<ContactDetail>() {
        public HmsScan.ContactDetail createFromParcel(Parcel param2Parcel) {
          return new HmsScan.ContactDetail(param2Parcel);
        }
        
        public HmsScan.ContactDetail[] newArray(int param2Int) {
          return new HmsScan.ContactDetail[param2Int];
        }
      };
    
    public HmsScan.AddressInfo[] addressesInfos;
    
    public String company;
    
    public String[] contactLinks;
    
    public HmsScan.EmailContent[] eMailContents;
    
    public HmsScan.PeopleName peopleName;
    
    public HmsScan.TelPhoneNumber[] telPhoneNumbers;
    
    public String title;
    
    public ContactDetail() {}
    
    protected ContactDetail(Parcel param1Parcel) {
      this.addressesInfos = (HmsScan.AddressInfo[])param1Parcel.createTypedArray(HmsScan.AddressInfo.CREATOR);
      this.eMailContents = (HmsScan.EmailContent[])param1Parcel.createTypedArray(HmsScan.EmailContent.CREATOR);
      this.company = param1Parcel.readString();
      this.telPhoneNumbers = (HmsScan.TelPhoneNumber[])param1Parcel.createTypedArray(HmsScan.TelPhoneNumber.CREATOR);
      this.title = param1Parcel.readString();
      this.contactLinks = param1Parcel.createStringArray();
      this.peopleName = (HmsScan.PeopleName)param1Parcel.readParcelable(HmsScan.PeopleName.class.getClassLoader());
    }
    
    public ContactDetail(HmsScan.PeopleName param1PeopleName, String param1String1, String param1String2, HmsScan.TelPhoneNumber[] param1ArrayOfTelPhoneNumber, HmsScan.EmailContent[] param1ArrayOfEmailContent, HmsScan.AddressInfo[] param1ArrayOfAddressInfo, String[] param1ArrayOfString) {
      this.peopleName = param1PeopleName;
      this.title = param1String1;
      this.company = param1String2;
      this.telPhoneNumbers = param1ArrayOfTelPhoneNumber;
      this.eMailContents = param1ArrayOfEmailContent;
      this.addressesInfos = param1ArrayOfAddressInfo;
      this.contactLinks = param1ArrayOfString;
    }
    
    public ContactDetail(HmsScan.PeopleName param1PeopleName, HmsScan.TelPhoneNumber[] param1ArrayOfTelPhoneNumber, HmsScan.EmailContent[] param1ArrayOfEmailContent) {
      this(param1PeopleName, null, null, param1ArrayOfTelPhoneNumber, param1ArrayOfEmailContent, null, null);
    }
    
    public int describeContents() {
      return 0;
    }
    
    public List<HmsScan.AddressInfo> getAddressesInfos() {
      return new ArrayList<HmsScan.AddressInfo>(Arrays.asList(this.addressesInfos));
    }
    
    public String getCompany() {
      return this.company;
    }
    
    public String[] getContactLinks() {
      return this.contactLinks;
    }
    
    public List<HmsScan.EmailContent> getEmailContents() {
      return new ArrayList<HmsScan.EmailContent>(Arrays.asList(this.eMailContents));
    }
    
    public HmsScan.PeopleName getPeopleName() {
      return this.peopleName;
    }
    
    public List<HmsScan.TelPhoneNumber> getTelPhoneNumbers() {
      return new ArrayList<HmsScan.TelPhoneNumber>(Arrays.asList(this.telPhoneNumbers));
    }
    
    public String getTitle() {
      return this.title;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeTypedArray((Parcelable[])this.addressesInfos, param1Int);
      param1Parcel.writeTypedArray((Parcelable[])this.eMailContents, param1Int);
      param1Parcel.writeString(this.company);
      param1Parcel.writeTypedArray((Parcelable[])this.telPhoneNumbers, param1Int);
      param1Parcel.writeString(this.title);
      param1Parcel.writeStringArray(this.contactLinks);
      param1Parcel.writeParcelable(this.peopleName, param1Int);
    }
  }
  
  static final class null implements Parcelable.Creator<ContactDetail> {
    public HmsScan.ContactDetail createFromParcel(Parcel param1Parcel) {
      return new HmsScan.ContactDetail(param1Parcel);
    }
    
    public HmsScan.ContactDetail[] newArray(int param1Int) {
      return new HmsScan.ContactDetail[param1Int];
    }
  }
  
  public static class DriverInfo implements Parcelable {
    public static final Parcelable.Creator<DriverInfo> CREATOR = new Parcelable.Creator<DriverInfo>() {
        public HmsScan.DriverInfo createFromParcel(Parcel param2Parcel) {
          return new HmsScan.DriverInfo(param2Parcel);
        }
        
        public HmsScan.DriverInfo[] newArray(int param2Int) {
          return new HmsScan.DriverInfo[param2Int];
        }
      };
    
    public String avenue;
    
    public String certificateNumber;
    
    public String certificateType;
    
    public String city;
    
    public String countryOfIssue;
    
    public String dateOfBirth;
    
    public String dateOfExpire;
    
    public String dateOfIssue;
    
    public String eyeColor;
    
    public String familyName;
    
    public String givenName;
    
    public String hairColor;
    
    public String height;
    
    public String middleName;
    
    public String province;
    
    public String sex;
    
    public String weightRange;
    
    public String zipCode;
    
    public DriverInfo() {}
    
    protected DriverInfo(Parcel param1Parcel) {
      this.city = param1Parcel.readString();
      this.province = param1Parcel.readString();
      this.avenue = param1Parcel.readString();
      this.zipCode = param1Parcel.readString();
      this.dateOfBirth = param1Parcel.readString();
      this.certificateType = param1Parcel.readString();
      this.dateOfExpire = param1Parcel.readString();
      this.givenName = param1Parcel.readString();
      this.sex = param1Parcel.readString();
      this.dateOfIssue = param1Parcel.readString();
      this.countryOfIssue = param1Parcel.readString();
      this.familyName = param1Parcel.readString();
      this.certificateNumber = param1Parcel.readString();
      this.middleName = param1Parcel.readString();
      this.eyeColor = param1Parcel.readString();
      this.hairColor = param1Parcel.readString();
      this.height = param1Parcel.readString();
      this.weightRange = param1Parcel.readString();
    }
    
    public DriverInfo(String param1String1, String param1String2, String param1String3, String param1String4, String param1String5) {
      this(param1String1, param1String2, param1String3, param1String4, param1String5, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
    
    public DriverInfo(String param1String1, String param1String2, String param1String3, String param1String4, String param1String5, String param1String6, String param1String7, String param1String8, String param1String9, String param1String10, String param1String11, String param1String12, String param1String13, String param1String14, String param1String15, String param1String16, String param1String17, String param1String18) {
      this.certificateType = param1String1;
      this.givenName = param1String2;
      this.middleName = param1String3;
      this.familyName = param1String4;
      this.sex = param1String5;
      this.dateOfBirth = param1String6;
      this.avenue = param1String7;
      this.city = param1String8;
      this.province = param1String9;
      this.zipCode = param1String10;
      this.certificateNumber = param1String11;
      this.countryOfIssue = param1String12;
      this.dateOfIssue = param1String13;
      this.dateOfExpire = param1String14;
      this.eyeColor = param1String15;
      this.hairColor = param1String16;
      this.height = param1String17;
      this.weightRange = param1String18;
    }
    
    public int describeContents() {
      return 0;
    }
    
    public String getAvenue() {
      return this.avenue;
    }
    
    public String getCertificateNumber() {
      return this.certificateNumber;
    }
    
    public String getCertificateType() {
      return this.certificateType;
    }
    
    public String getCity() {
      return this.city;
    }
    
    public String getCountryOfIssue() {
      return this.countryOfIssue;
    }
    
    public String getDateOfBirth() {
      return this.dateOfBirth;
    }
    
    public String getDateOfExpire() {
      return this.dateOfExpire;
    }
    
    public String getDateOfIssue() {
      return this.dateOfIssue;
    }
    
    public String getEyeColor() {
      return this.eyeColor;
    }
    
    public String getFamilyName() {
      return this.familyName;
    }
    
    public String getGivenName() {
      return this.givenName;
    }
    
    public String getHairColor() {
      return this.hairColor;
    }
    
    public String getHeight() {
      return this.height;
    }
    
    public String getMiddleName() {
      return this.middleName;
    }
    
    public String getProvince() {
      return this.province;
    }
    
    public String getSex() {
      return this.sex;
    }
    
    public String getWeightRange() {
      return this.weightRange;
    }
    
    public String getZipCode() {
      return this.zipCode;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeString(this.city);
      param1Parcel.writeString(this.province);
      param1Parcel.writeString(this.avenue);
      param1Parcel.writeString(this.zipCode);
      param1Parcel.writeString(this.dateOfBirth);
      param1Parcel.writeString(this.certificateType);
      param1Parcel.writeString(this.dateOfExpire);
      param1Parcel.writeString(this.givenName);
      param1Parcel.writeString(this.sex);
      param1Parcel.writeString(this.dateOfIssue);
      param1Parcel.writeString(this.countryOfIssue);
      param1Parcel.writeString(this.familyName);
      param1Parcel.writeString(this.certificateNumber);
      param1Parcel.writeString(this.middleName);
      param1Parcel.writeString(this.eyeColor);
      param1Parcel.writeString(this.hairColor);
      param1Parcel.writeString(this.height);
      param1Parcel.writeString(this.weightRange);
    }
  }
  
  static final class null implements Parcelable.Creator<DriverInfo> {
    public HmsScan.DriverInfo createFromParcel(Parcel param1Parcel) {
      return new HmsScan.DriverInfo(param1Parcel);
    }
    
    public HmsScan.DriverInfo[] newArray(int param1Int) {
      return new HmsScan.DriverInfo[param1Int];
    }
  }
  
  public static class EmailContent implements Parcelable {
    public static final Parcelable.Creator<EmailContent> CREATOR;
    
    public static final int OFFICE_USE_TYPE = EMAIL_TYPE.OFFICE_USE_TYPE.getAddressType();
    
    public static final int OTHER_USE_TYPE = EMAIL_TYPE.OTHER_USE_TYPE.getAddressType();
    
    public static final int RESIDENTIAL_USE_TYPE = EMAIL_TYPE.RESIDENTIAL_USE_TYPE.getAddressType();
    
    public String addressInfo;
    
    public int addressType;
    
    public String bodyInfo;
    
    public String subjectInfo;
    
    static {
      CREATOR = new Parcelable.Creator<EmailContent>() {
          public HmsScan.EmailContent createFromParcel(Parcel param2Parcel) {
            return new HmsScan.EmailContent(param2Parcel);
          }
          
          public HmsScan.EmailContent[] newArray(int param2Int) {
            return new HmsScan.EmailContent[param2Int];
          }
        };
    }
    
    public EmailContent() {}
    
    protected EmailContent(Parcel param1Parcel) {
      this.addressInfo = param1Parcel.readString();
      this.bodyInfo = param1Parcel.readString();
      this.subjectInfo = param1Parcel.readString();
      this.addressType = param1Parcel.readInt();
    }
    
    public EmailContent(String param1String1, String param1String2, String param1String3, int param1Int) {
      this.addressInfo = param1String1;
      this.subjectInfo = param1String2;
      this.bodyInfo = param1String3;
      this.addressType = param1Int;
    }
    
    public int describeContents() {
      return 0;
    }
    
    public String getAddressInfo() {
      return this.addressInfo;
    }
    
    public int getAddressType() {
      return this.addressType;
    }
    
    public String getBodyInfo() {
      return this.bodyInfo;
    }
    
    public String getSubjectInfo() {
      return this.subjectInfo;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeString(this.addressInfo);
      param1Parcel.writeString(this.bodyInfo);
      param1Parcel.writeString(this.subjectInfo);
      param1Parcel.writeInt(this.addressType);
    }
    
    enum EMAIL_TYPE {
      OFFICE_USE_TYPE, OTHER_USE_TYPE, RESIDENTIAL_USE_TYPE;
      
      private static final EMAIL_TYPE[] $VALUES;
      
      private final int addressType;
      
      static {
        EMAIL_TYPE eMAIL_TYPE3 = new EMAIL_TYPE("OTHER_USE_TYPE", 0, -1);
        OTHER_USE_TYPE = eMAIL_TYPE3;
        EMAIL_TYPE eMAIL_TYPE1 = new EMAIL_TYPE("OFFICE_USE_TYPE", 1, 1);
        OFFICE_USE_TYPE = eMAIL_TYPE1;
        EMAIL_TYPE eMAIL_TYPE2 = new EMAIL_TYPE("RESIDENTIAL_USE_TYPE", 2, 0);
        RESIDENTIAL_USE_TYPE = eMAIL_TYPE2;
        $VALUES = new EMAIL_TYPE[] { eMAIL_TYPE3, eMAIL_TYPE1, eMAIL_TYPE2 };
      }
      
      EMAIL_TYPE(int param2Int1) {
        this.addressType = param2Int1;
      }
      
      int getAddressType() {
        return this.addressType;
      }
    }
  }
  
  static final class null implements Parcelable.Creator<EmailContent> {
    public HmsScan.EmailContent createFromParcel(Parcel param1Parcel) {
      return new HmsScan.EmailContent(param1Parcel);
    }
    
    public HmsScan.EmailContent[] newArray(int param1Int) {
      return new HmsScan.EmailContent[param1Int];
    }
  }
  
  enum EMAIL_TYPE {
    OFFICE_USE_TYPE, OTHER_USE_TYPE, RESIDENTIAL_USE_TYPE;
    
    private static final EMAIL_TYPE[] $VALUES;
    
    private final int addressType;
    
    static {
      EMAIL_TYPE eMAIL_TYPE3 = new EMAIL_TYPE("OTHER_USE_TYPE", 0, -1);
      OTHER_USE_TYPE = eMAIL_TYPE3;
      EMAIL_TYPE eMAIL_TYPE1 = new EMAIL_TYPE("OFFICE_USE_TYPE", 1, 1);
      OFFICE_USE_TYPE = eMAIL_TYPE1;
      EMAIL_TYPE eMAIL_TYPE2 = new EMAIL_TYPE("RESIDENTIAL_USE_TYPE", 2, 0);
      RESIDENTIAL_USE_TYPE = eMAIL_TYPE2;
      $VALUES = new EMAIL_TYPE[] { eMAIL_TYPE3, eMAIL_TYPE1, eMAIL_TYPE2 };
    }
    
    EMAIL_TYPE(int param1Int1) {
      this.addressType = param1Int1;
    }
    
    int getAddressType() {
      return this.addressType;
    }
  }
  
  public static class EventInfo implements Parcelable {
    public static final Parcelable.Creator<EventInfo> CREATOR = new Parcelable.Creator<EventInfo>() {
        public HmsScan.EventInfo createFromParcel(Parcel param2Parcel) {
          return new HmsScan.EventInfo(param2Parcel);
        }
        
        public HmsScan.EventInfo[] newArray(int param2Int) {
          return new HmsScan.EventInfo[param2Int];
        }
      };
    
    public String abstractInfo;
    
    public HmsScan.EventTime beginTime;
    
    public HmsScan.EventTime closeTime;
    
    public String condition;
    
    public String placeInfo;
    
    public String sponsor;
    
    public String theme;
    
    public EventInfo() {}
    
    protected EventInfo(Parcel param1Parcel) {
      this.abstractInfo = param1Parcel.readString();
      this.closeTime = (HmsScan.EventTime)param1Parcel.readParcelable(HmsScan.EventTime.class.getClassLoader());
      this.placeInfo = param1Parcel.readString();
      this.sponsor = param1Parcel.readString();
      this.beginTime = (HmsScan.EventTime)param1Parcel.readParcelable(HmsScan.EventTime.class.getClassLoader());
      this.condition = param1Parcel.readString();
      this.theme = param1Parcel.readString();
    }
    
    public EventInfo(String param1String1, HmsScan.EventTime param1EventTime1, HmsScan.EventTime param1EventTime2, String param1String2) {
      this(param1String1, param1EventTime1, param1EventTime2, param1String2, null, null, null);
    }
    
    public EventInfo(String param1String1, HmsScan.EventTime param1EventTime1, HmsScan.EventTime param1EventTime2, String param1String2, String param1String3, String param1String4, String param1String5) {
      this.theme = param1String1;
      this.beginTime = param1EventTime1;
      this.closeTime = param1EventTime2;
      this.placeInfo = param1String2;
      this.abstractInfo = param1String3;
      this.sponsor = param1String4;
      this.condition = param1String5;
    }
    
    public int describeContents() {
      return 0;
    }
    
    public String getAbstractInfo() {
      return this.abstractInfo;
    }
    
    public HmsScan.EventTime getBeginTime() {
      return this.beginTime;
    }
    
    public HmsScan.EventTime getCloseTime() {
      return this.closeTime;
    }
    
    public String getCondition() {
      return this.condition;
    }
    
    public String getPlaceInfo() {
      return this.placeInfo;
    }
    
    public String getSponsor() {
      return this.sponsor;
    }
    
    public String getTheme() {
      return this.theme;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeString(this.abstractInfo);
      param1Parcel.writeParcelable(this.closeTime, param1Int);
      param1Parcel.writeString(this.placeInfo);
      param1Parcel.writeString(this.sponsor);
      param1Parcel.writeParcelable(this.beginTime, param1Int);
      param1Parcel.writeString(this.condition);
      param1Parcel.writeString(this.theme);
    }
  }
  
  static final class null implements Parcelable.Creator<EventInfo> {
    public HmsScan.EventInfo createFromParcel(Parcel param1Parcel) {
      return new HmsScan.EventInfo(param1Parcel);
    }
    
    public HmsScan.EventInfo[] newArray(int param1Int) {
      return new HmsScan.EventInfo[param1Int];
    }
  }
  
  public static class EventTime implements Parcelable {
    public static final Parcelable.Creator<EventTime> CREATOR = new Parcelable.Creator<EventTime>() {
        public HmsScan.EventTime createFromParcel(Parcel param2Parcel) {
          return new HmsScan.EventTime(param2Parcel);
        }
        
        public HmsScan.EventTime[] newArray(int param2Int) {
          return new HmsScan.EventTime[param2Int];
        }
      };
    
    public int day;
    
    public int hours;
    
    public boolean isUTCTime;
    
    public int minutes;
    
    public int month;
    
    public String originalValue;
    
    public int seconds;
    
    public int year;
    
    public EventTime() {}
    
    public EventTime(int param1Int1, int param1Int2, int param1Int3, int param1Int4, int param1Int5, int param1Int6) {
      this(param1Int1, param1Int2, param1Int3, param1Int4, param1Int5, param1Int6, true, null);
    }
    
    public EventTime(int param1Int1, int param1Int2, int param1Int3, int param1Int4, int param1Int5, int param1Int6, boolean param1Boolean, String param1String) {
      this.year = param1Int1;
      this.month = param1Int2;
      this.day = param1Int3;
      this.hours = param1Int4;
      this.minutes = param1Int5;
      this.seconds = param1Int6;
      this.isUTCTime = param1Boolean;
      this.originalValue = param1String;
    }
    
    protected EventTime(Parcel param1Parcel) {
      boolean bool;
      this.day = param1Parcel.readInt();
      this.hours = param1Parcel.readInt();
      if (param1Parcel.readByte() != 0) {
        bool = true;
      } else {
        bool = false;
      } 
      this.isUTCTime = bool;
      this.minutes = param1Parcel.readInt();
      this.month = param1Parcel.readInt();
      this.originalValue = param1Parcel.readString();
      this.seconds = param1Parcel.readInt();
      this.year = param1Parcel.readInt();
    }
    
    public int describeContents() {
      return 0;
    }
    
    public int getDay() {
      return this.day;
    }
    
    public int getHours() {
      return this.hours;
    }
    
    public int getMinutes() {
      return this.minutes;
    }
    
    public int getMonth() {
      return this.month;
    }
    
    public String getOriginalValue() {
      return this.originalValue;
    }
    
    public int getSeconds() {
      return this.seconds;
    }
    
    public int getYear() {
      return this.year;
    }
    
    public boolean isUTCTime() {
      return this.isUTCTime;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeInt(this.day);
      param1Parcel.writeInt(this.hours);
      param1Parcel.writeByte((byte)this.isUTCTime);
      param1Parcel.writeInt(this.minutes);
      param1Parcel.writeInt(this.month);
      param1Parcel.writeString(this.originalValue);
      param1Parcel.writeInt(this.seconds);
      param1Parcel.writeInt(this.year);
    }
  }
  
  static final class null implements Parcelable.Creator<EventTime> {
    public HmsScan.EventTime createFromParcel(Parcel param1Parcel) {
      return new HmsScan.EventTime(param1Parcel);
    }
    
    public HmsScan.EventTime[] newArray(int param1Int) {
      return new HmsScan.EventTime[param1Int];
    }
  }
  
  public static class LinkUrl implements Parcelable {
    public static final Parcelable.Creator<LinkUrl> CREATOR = new Parcelable.Creator<LinkUrl>() {
        public HmsScan.LinkUrl createFromParcel(Parcel param2Parcel) {
          return new HmsScan.LinkUrl(param2Parcel);
        }
        
        public HmsScan.LinkUrl[] newArray(int param2Int) {
          return new HmsScan.LinkUrl[param2Int];
        }
      };
    
    public String linkvalue;
    
    public String theme;
    
    public LinkUrl() {}
    
    protected LinkUrl(Parcel param1Parcel) {
      this.theme = param1Parcel.readString();
      this.linkvalue = param1Parcel.readString();
    }
    
    public LinkUrl(String param1String1, String param1String2) {
      this.theme = param1String1;
      this.linkvalue = param1String2;
    }
    
    public int describeContents() {
      return 0;
    }
    
    public String getLinkValue() {
      return this.linkvalue;
    }
    
    public String getTheme() {
      return this.theme;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeString(this.theme);
      param1Parcel.writeString(this.linkvalue);
    }
  }
  
  static final class null implements Parcelable.Creator<LinkUrl> {
    public HmsScan.LinkUrl createFromParcel(Parcel param1Parcel) {
      return new HmsScan.LinkUrl(param1Parcel);
    }
    
    public HmsScan.LinkUrl[] newArray(int param1Int) {
      return new HmsScan.LinkUrl[param1Int];
    }
  }
  
  public static class LocationCoordinate implements Parcelable {
    public static final Parcelable.Creator<LocationCoordinate> CREATOR = new Parcelable.Creator<LocationCoordinate>() {
        public HmsScan.LocationCoordinate createFromParcel(Parcel param2Parcel) {
          return new HmsScan.LocationCoordinate(param2Parcel);
        }
        
        public HmsScan.LocationCoordinate[] newArray(int param2Int) {
          return new HmsScan.LocationCoordinate[param2Int];
        }
      };
    
    public double latitude;
    
    public double longitude;
    
    public LocationCoordinate() {}
    
    public LocationCoordinate(double param1Double1, double param1Double2) {
      this.latitude = param1Double1;
      this.longitude = param1Double2;
    }
    
    protected LocationCoordinate(Parcel param1Parcel) {
      this.latitude = param1Parcel.readDouble();
      this.longitude = param1Parcel.readDouble();
    }
    
    public int describeContents() {
      return 0;
    }
    
    public double getLatitude() {
      return this.latitude;
    }
    
    public double getLongitude() {
      return this.longitude;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeDouble(this.latitude);
      param1Parcel.writeDouble(this.longitude);
    }
  }
  
  static final class null implements Parcelable.Creator<LocationCoordinate> {
    public HmsScan.LocationCoordinate createFromParcel(Parcel param1Parcel) {
      return new HmsScan.LocationCoordinate(param1Parcel);
    }
    
    public HmsScan.LocationCoordinate[] newArray(int param1Int) {
      return new HmsScan.LocationCoordinate[param1Int];
    }
  }
  
  public static class PeopleName implements Parcelable {
    public static final Parcelable.Creator<PeopleName> CREATOR = new Parcelable.Creator<PeopleName>() {
        public HmsScan.PeopleName createFromParcel(Parcel param2Parcel) {
          return new HmsScan.PeopleName(param2Parcel);
        }
        
        public HmsScan.PeopleName[] newArray(int param2Int) {
          return new HmsScan.PeopleName[param2Int];
        }
      };
    
    public String familyName;
    
    public String fullName;
    
    public String givenName;
    
    public String middleName;
    
    public String namePrefix;
    
    public String nameSuffix;
    
    public String spelling;
    
    public PeopleName() {}
    
    protected PeopleName(Parcel param1Parcel) {
      this.fullName = param1Parcel.readString();
      this.spelling = param1Parcel.readString();
      this.namePrefix = param1Parcel.readString();
      this.givenName = param1Parcel.readString();
      this.middleName = param1Parcel.readString();
      this.familyName = param1Parcel.readString();
      this.nameSuffix = param1Parcel.readString();
    }
    
    public PeopleName(String param1String1, String param1String2, String param1String3) {
      this(param1String1, null, null, param1String2, null, param1String3, null);
    }
    
    public PeopleName(String param1String1, String param1String2, String param1String3, String param1String4, String param1String5, String param1String6, String param1String7) {
      this.fullName = param1String1;
      this.spelling = param1String2;
      this.namePrefix = param1String3;
      this.givenName = param1String4;
      this.middleName = param1String5;
      this.familyName = param1String6;
      this.nameSuffix = param1String7;
    }
    
    public int describeContents() {
      return 0;
    }
    
    public String getFamilyName() {
      return this.familyName;
    }
    
    public String getFullName() {
      return this.fullName;
    }
    
    public String getGivenName() {
      return this.givenName;
    }
    
    public String getMiddleName() {
      return this.middleName;
    }
    
    public String getNamePrefix() {
      return this.namePrefix;
    }
    
    public String getNameSuffix() {
      return this.nameSuffix;
    }
    
    public String getSpelling() {
      return this.spelling;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeString(this.fullName);
      param1Parcel.writeString(this.spelling);
      param1Parcel.writeString(this.namePrefix);
      param1Parcel.writeString(this.givenName);
      param1Parcel.writeString(this.middleName);
      param1Parcel.writeString(this.familyName);
      param1Parcel.writeString(this.nameSuffix);
    }
  }
  
  static final class null implements Parcelable.Creator<PeopleName> {
    public HmsScan.PeopleName createFromParcel(Parcel param1Parcel) {
      return new HmsScan.PeopleName(param1Parcel);
    }
    
    public HmsScan.PeopleName[] newArray(int param1Int) {
      return new HmsScan.PeopleName[param1Int];
    }
  }
  
  enum SCAN_TYPE_FORMAT {
    ARTICLE_NUMBER_FORM, BOOK_MARK_FORM, CONTACT_DETAIL_FORM, DRIVER_INFO_FORM, EMAIL_CONTENT_FORM, EVENT_INFO_FORM, ISBN_NUMBER_FORM, LOCATION_COORDINATE_FORM, PURE_TEXT_FORM, SMS_FORM, TEL_PHONE_NUMBER_FORM, URL_FORM, VEHICLEINFO_FORM, WIFI_CONNECT_INFO_FORM;
    
    private static final SCAN_TYPE_FORMAT[] $VALUES;
    
    private final int scanTypeFormat;
    
    static {
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT1 = new SCAN_TYPE_FORMAT("ARTICLE_NUMBER_FORM", 0, 1001);
      ARTICLE_NUMBER_FORM = sCAN_TYPE_FORMAT1;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT6 = new SCAN_TYPE_FORMAT("EMAIL_CONTENT_FORM", 1, 1002);
      EMAIL_CONTENT_FORM = sCAN_TYPE_FORMAT6;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT12 = new SCAN_TYPE_FORMAT("TEL_PHONE_NUMBER_FORM", 2, 1003);
      TEL_PHONE_NUMBER_FORM = sCAN_TYPE_FORMAT12;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT4 = new SCAN_TYPE_FORMAT("PURE_TEXT_FORM", 3, 1004);
      PURE_TEXT_FORM = sCAN_TYPE_FORMAT4;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT10 = new SCAN_TYPE_FORMAT("SMS_FORM", 4, 1005);
      SMS_FORM = sCAN_TYPE_FORMAT10;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT8 = new SCAN_TYPE_FORMAT("URL_FORM", 5, 1006);
      URL_FORM = sCAN_TYPE_FORMAT8;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT11 = new SCAN_TYPE_FORMAT("WIFI_CONNECT_INFO_FORM", 6, 1007);
      WIFI_CONNECT_INFO_FORM = sCAN_TYPE_FORMAT11;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT9 = new SCAN_TYPE_FORMAT("EVENT_INFO_FORM", 7, 1008);
      EVENT_INFO_FORM = sCAN_TYPE_FORMAT9;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT14 = new SCAN_TYPE_FORMAT("CONTACT_DETAIL_FORM", 8, 1009);
      CONTACT_DETAIL_FORM = sCAN_TYPE_FORMAT14;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT13 = new SCAN_TYPE_FORMAT("DRIVER_INFO_FORM", 9, 1010);
      DRIVER_INFO_FORM = sCAN_TYPE_FORMAT13;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT2 = new SCAN_TYPE_FORMAT("LOCATION_COORDINATE_FORM", 10, 1011);
      LOCATION_COORDINATE_FORM = sCAN_TYPE_FORMAT2;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT5 = new SCAN_TYPE_FORMAT("ISBN_NUMBER_FORM", 11, 1012);
      ISBN_NUMBER_FORM = sCAN_TYPE_FORMAT5;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT7 = new SCAN_TYPE_FORMAT("BOOK_MARK_FORM", 12, 1013);
      BOOK_MARK_FORM = sCAN_TYPE_FORMAT7;
      SCAN_TYPE_FORMAT sCAN_TYPE_FORMAT3 = new SCAN_TYPE_FORMAT("VEHICLEINFO_FORM", 13, 1014);
      VEHICLEINFO_FORM = sCAN_TYPE_FORMAT3;
      $VALUES = new SCAN_TYPE_FORMAT[] { 
          sCAN_TYPE_FORMAT1, sCAN_TYPE_FORMAT6, sCAN_TYPE_FORMAT12, sCAN_TYPE_FORMAT4, sCAN_TYPE_FORMAT10, sCAN_TYPE_FORMAT8, sCAN_TYPE_FORMAT11, sCAN_TYPE_FORMAT9, sCAN_TYPE_FORMAT14, sCAN_TYPE_FORMAT13, 
          sCAN_TYPE_FORMAT2, sCAN_TYPE_FORMAT5, sCAN_TYPE_FORMAT7, sCAN_TYPE_FORMAT3 };
    }
    
    SCAN_TYPE_FORMAT(int param1Int1) {
      this.scanTypeFormat = param1Int1;
    }
    
    int getScanType() {
      return this.scanTypeFormat;
    }
  }
  
  public static class SmsContent implements Parcelable {
    public static final Parcelable.Creator<SmsContent> CREATOR = new Parcelable.Creator<SmsContent>() {
        public HmsScan.SmsContent createFromParcel(Parcel param2Parcel) {
          return new HmsScan.SmsContent(param2Parcel);
        }
        
        public HmsScan.SmsContent[] newArray(int param2Int) {
          return new HmsScan.SmsContent[param2Int];
        }
      };
    
    public String destPhoneNumber;
    
    public String msgContent;
    
    public SmsContent() {}
    
    protected SmsContent(Parcel param1Parcel) {
      this.msgContent = param1Parcel.readString();
      this.destPhoneNumber = param1Parcel.readString();
    }
    
    public SmsContent(String param1String1, String param1String2) {
      this.msgContent = param1String1;
      this.destPhoneNumber = param1String2;
    }
    
    public int describeContents() {
      return 0;
    }
    
    public String getDestPhoneNumber() {
      return this.destPhoneNumber;
    }
    
    public String getMsgContent() {
      return this.msgContent;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeString(this.msgContent);
      param1Parcel.writeString(this.destPhoneNumber);
    }
  }
  
  static final class null implements Parcelable.Creator<SmsContent> {
    public HmsScan.SmsContent createFromParcel(Parcel param1Parcel) {
      return new HmsScan.SmsContent(param1Parcel);
    }
    
    public HmsScan.SmsContent[] newArray(int param1Int) {
      return new HmsScan.SmsContent[param1Int];
    }
  }
  
  public static class TelPhoneNumber implements Parcelable {
    public static final int CELLPHONE_NUMBER_USE_TYPE;
    
    public static final Parcelable.Creator<TelPhoneNumber> CREATOR;
    
    public static final int FAX_USE_TYPE;
    
    public static final int OFFICE_USE_TYPE = USE_TYPE.OFFICE_USE_TYPE.getUseType();
    
    public static final int OTHER_USE_TYPE = USE_TYPE.OTHER_USE_TYPE.getUseType();
    
    public static final int RESIDENTIAL_USE_TYPE = USE_TYPE.RESIDENTIAL_USE_TYPE.getUseType();
    
    public String telPhoneNumber;
    
    public int useType;
    
    static {
      FAX_USE_TYPE = USE_TYPE.FAX_USE_TYPE.getUseType();
      CELLPHONE_NUMBER_USE_TYPE = USE_TYPE.CELLPHONE_NUMBER_USE_TYPE.getUseType();
      CREATOR = new Parcelable.Creator<TelPhoneNumber>() {
          public HmsScan.TelPhoneNumber createFromParcel(Parcel param2Parcel) {
            return new HmsScan.TelPhoneNumber(param2Parcel);
          }
          
          public HmsScan.TelPhoneNumber[] newArray(int param2Int) {
            return new HmsScan.TelPhoneNumber[param2Int];
          }
        };
    }
    
    public TelPhoneNumber() {}
    
    public TelPhoneNumber(int param1Int, String param1String) {
      this.useType = param1Int;
      this.telPhoneNumber = param1String;
    }
    
    protected TelPhoneNumber(Parcel param1Parcel) {
      this.telPhoneNumber = param1Parcel.readString();
      this.useType = param1Parcel.readInt();
    }
    
    public int describeContents() {
      return 0;
    }
    
    public String getTelPhoneNumber() {
      return this.telPhoneNumber;
    }
    
    public int getUseType() {
      return this.useType;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeString(this.telPhoneNumber);
      param1Parcel.writeInt(this.useType);
    }
    
    enum USE_TYPE {
      CELLPHONE_NUMBER_USE_TYPE, FAX_USE_TYPE, OFFICE_USE_TYPE, OTHER_USE_TYPE, RESIDENTIAL_USE_TYPE;
      
      private static final USE_TYPE[] $VALUES;
      
      private final int useType;
      
      static {
        USE_TYPE uSE_TYPE3 = new USE_TYPE("OTHER_USE_TYPE", 0, -1);
        OTHER_USE_TYPE = uSE_TYPE3;
        USE_TYPE uSE_TYPE5 = new USE_TYPE("RESIDENTIAL_USE_TYPE", 1, 1);
        RESIDENTIAL_USE_TYPE = uSE_TYPE5;
        USE_TYPE uSE_TYPE4 = new USE_TYPE("FAX_USE_TYPE", 2, 0);
        FAX_USE_TYPE = uSE_TYPE4;
        USE_TYPE uSE_TYPE2 = new USE_TYPE("CELLPHONE_NUMBER_USE_TYPE", 3, 2);
        CELLPHONE_NUMBER_USE_TYPE = uSE_TYPE2;
        USE_TYPE uSE_TYPE1 = new USE_TYPE("OFFICE_USE_TYPE", 4, 3);
        OFFICE_USE_TYPE = uSE_TYPE1;
        $VALUES = new USE_TYPE[] { uSE_TYPE3, uSE_TYPE5, uSE_TYPE4, uSE_TYPE2, uSE_TYPE1 };
      }
      
      USE_TYPE(int param2Int1) {
        this.useType = param2Int1;
      }
      
      int getUseType() {
        return this.useType;
      }
    }
  }
  
  static final class null implements Parcelable.Creator<TelPhoneNumber> {
    public HmsScan.TelPhoneNumber createFromParcel(Parcel param1Parcel) {
      return new HmsScan.TelPhoneNumber(param1Parcel);
    }
    
    public HmsScan.TelPhoneNumber[] newArray(int param1Int) {
      return new HmsScan.TelPhoneNumber[param1Int];
    }
  }
  
  enum USE_TYPE {
    CELLPHONE_NUMBER_USE_TYPE, FAX_USE_TYPE, OFFICE_USE_TYPE, OTHER_USE_TYPE, RESIDENTIAL_USE_TYPE;
    
    private static final USE_TYPE[] $VALUES;
    
    private final int useType;
    
    static {
      USE_TYPE uSE_TYPE3 = new USE_TYPE("OTHER_USE_TYPE", 0, -1);
      OTHER_USE_TYPE = uSE_TYPE3;
      USE_TYPE uSE_TYPE5 = new USE_TYPE("RESIDENTIAL_USE_TYPE", 1, 1);
      RESIDENTIAL_USE_TYPE = uSE_TYPE5;
      USE_TYPE uSE_TYPE4 = new USE_TYPE("FAX_USE_TYPE", 2, 0);
      FAX_USE_TYPE = uSE_TYPE4;
      USE_TYPE uSE_TYPE2 = new USE_TYPE("CELLPHONE_NUMBER_USE_TYPE", 3, 2);
      CELLPHONE_NUMBER_USE_TYPE = uSE_TYPE2;
      USE_TYPE uSE_TYPE1 = new USE_TYPE("OFFICE_USE_TYPE", 4, 3);
      OFFICE_USE_TYPE = uSE_TYPE1;
      $VALUES = new USE_TYPE[] { uSE_TYPE3, uSE_TYPE5, uSE_TYPE4, uSE_TYPE2, uSE_TYPE1 };
    }
    
    USE_TYPE(int param1Int1) {
      this.useType = param1Int1;
    }
    
    int getUseType() {
      return this.useType;
    }
  }
  
  public static class VehicleInfo implements Parcelable {
    public static final Parcelable.Creator<VehicleInfo> CREATOR = new Parcelable.Creator<VehicleInfo>() {
        public HmsScan.VehicleInfo createFromParcel(Parcel param2Parcel) {
          return new HmsScan.VehicleInfo(param2Parcel);
        }
        
        public HmsScan.VehicleInfo[] newArray(int param2Int) {
          return new HmsScan.VehicleInfo[param2Int];
        }
      };
    
    public String countryCode;
    
    public int modelYear;
    
    public String plantCode;
    
    public String sequentialNumber;
    
    public String vehicleAttributes;
    
    public String vehicleDescriptorSection;
    
    public String vehicleIdentifierSection;
    
    public String vin;
    
    public String worldManufacturerID;
    
    public VehicleInfo() {}
    
    public VehicleInfo(Parcel param1Parcel) {
      this.vin = param1Parcel.readString();
      this.worldManufacturerID = param1Parcel.readString();
      this.vehicleIdentifierSection = param1Parcel.readString();
      this.vehicleDescriptorSection = param1Parcel.readString();
      this.vehicleAttributes = param1Parcel.readString();
      this.countryCode = param1Parcel.readString();
      this.modelYear = param1Parcel.readInt();
      this.plantCode = param1Parcel.readString();
      this.sequentialNumber = param1Parcel.readString();
    }
    
    public VehicleInfo(String param1String1, String param1String2, String param1String3, String param1String4, int param1Int, String param1String5, String param1String6) {
      this(param1String1, param1String2, param1String3, param1String4, null, null, param1Int, param1String5, param1String6);
    }
    
    public VehicleInfo(String param1String1, String param1String2, String param1String3, String param1String4, String param1String5, String param1String6, int param1Int, String param1String7, String param1String8) {
      this.vin = param1String1;
      this.worldManufacturerID = param1String2;
      this.vehicleAttributes = param1String6;
      this.vehicleDescriptorSection = param1String3;
      this.vehicleIdentifierSection = param1String4;
      this.countryCode = param1String5;
      this.modelYear = param1Int;
      this.plantCode = param1String7;
      this.sequentialNumber = param1String8;
    }
    
    public int describeContents() {
      return 0;
    }
    
    public String getCountryCode() {
      return this.countryCode;
    }
    
    public int getModelYear() {
      return this.modelYear;
    }
    
    public String getPlantCode() {
      return this.plantCode;
    }
    
    public String getSequentialNumber() {
      return this.sequentialNumber;
    }
    
    public String getVehicleAttributes() {
      return this.vehicleAttributes;
    }
    
    public String getVehicleDescriptorSection() {
      return this.vehicleDescriptorSection;
    }
    
    public String getVehicleIdentifierSection() {
      return this.vehicleIdentifierSection;
    }
    
    public String getVin() {
      return this.vin;
    }
    
    public String getWorldManufacturerID() {
      return this.worldManufacturerID;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeString(this.vin);
      param1Parcel.writeString(this.worldManufacturerID);
      param1Parcel.writeString(this.vehicleDescriptorSection);
      param1Parcel.writeString(this.vehicleIdentifierSection);
      param1Parcel.writeString(this.countryCode);
      param1Parcel.writeString(this.vehicleAttributes);
      param1Parcel.writeInt(this.modelYear);
      param1Parcel.writeString(this.plantCode);
      param1Parcel.writeString(this.sequentialNumber);
    }
  }
  
  static final class null implements Parcelable.Creator<VehicleInfo> {
    public HmsScan.VehicleInfo createFromParcel(Parcel param1Parcel) {
      return new HmsScan.VehicleInfo(param1Parcel);
    }
    
    public HmsScan.VehicleInfo[] newArray(int param1Int) {
      return new HmsScan.VehicleInfo[param1Int];
    }
  }
  
  public static class WiFiConnectionInfo implements Parcelable {
    public static final Parcelable.Creator<WiFiConnectionInfo> CREATOR = new Parcelable.Creator<WiFiConnectionInfo>() {
        public HmsScan.WiFiConnectionInfo createFromParcel(Parcel param2Parcel) {
          return new HmsScan.WiFiConnectionInfo(param2Parcel);
        }
        
        public HmsScan.WiFiConnectionInfo[] newArray(int param2Int) {
          return new HmsScan.WiFiConnectionInfo[param2Int];
        }
      };
    
    public static final int NO_PASSWORD_MODE_TYPE = CIPHER_MODE.NO_PASSWORD_MODE_TYPE.getCipherMode();
    
    public static final int WEP_MODE_TYPE = CIPHER_MODE.EP_MODE_TYPE.getCipherMode();
    
    public static final int WPA_MODE_TYPE = CIPHER_MODE.WPA_MODE_TYPE.getCipherMode();
    
    public int cipherMode;
    
    public String password;
    
    public String ssidNumber;
    
    static {
    
    }
    
    public WiFiConnectionInfo() {}
    
    protected WiFiConnectionInfo(Parcel param1Parcel) {
      this.cipherMode = param1Parcel.readInt();
      this.password = param1Parcel.readString();
      this.ssidNumber = param1Parcel.readString();
    }
    
    public WiFiConnectionInfo(String param1String1, String param1String2, int param1Int) {
      this.ssidNumber = param1String1;
      this.password = param1String2;
      this.cipherMode = param1Int;
    }
    
    public int describeContents() {
      return 0;
    }
    
    public int getCipherMode() {
      return this.cipherMode;
    }
    
    public String getPassword() {
      return this.password;
    }
    
    public String getSsidNumber() {
      return this.ssidNumber;
    }
    
    public void writeToParcel(Parcel param1Parcel, int param1Int) {
      param1Parcel.writeInt(this.cipherMode);
      param1Parcel.writeString(this.password);
      param1Parcel.writeString(this.ssidNumber);
    }
    
    enum CIPHER_MODE {
      EP_MODE_TYPE, NO_PASSWORD_MODE_TYPE, WPA_MODE_TYPE;
      
      private static final CIPHER_MODE[] $VALUES;
      
      private final int cipherMode;
      
      static {
        CIPHER_MODE cIPHER_MODE2 = new CIPHER_MODE("EP_MODE_TYPE", 0, 1);
        EP_MODE_TYPE = cIPHER_MODE2;
        CIPHER_MODE cIPHER_MODE3 = new CIPHER_MODE("NO_PASSWORD_MODE_TYPE", 1, 0);
        NO_PASSWORD_MODE_TYPE = cIPHER_MODE3;
        CIPHER_MODE cIPHER_MODE1 = new CIPHER_MODE("WPA_MODE_TYPE", 2, 2);
        WPA_MODE_TYPE = cIPHER_MODE1;
        $VALUES = new CIPHER_MODE[] { cIPHER_MODE2, cIPHER_MODE3, cIPHER_MODE1 };
      }
      
      CIPHER_MODE(int param2Int1) {
        this.cipherMode = param2Int1;
      }
      
      int getCipherMode() {
        return this.cipherMode;
      }
    }
  }
  
  static final class null implements Parcelable.Creator<WiFiConnectionInfo> {
    public HmsScan.WiFiConnectionInfo createFromParcel(Parcel param1Parcel) {
      return new HmsScan.WiFiConnectionInfo(param1Parcel);
    }
    
    public HmsScan.WiFiConnectionInfo[] newArray(int param1Int) {
      return new HmsScan.WiFiConnectionInfo[param1Int];
    }
  }
  
  enum CIPHER_MODE {
    EP_MODE_TYPE, NO_PASSWORD_MODE_TYPE, WPA_MODE_TYPE;
    
    private static final CIPHER_MODE[] $VALUES;
    
    private final int cipherMode;
    
    static {
      CIPHER_MODE cIPHER_MODE2 = new CIPHER_MODE("EP_MODE_TYPE", 0, 1);
      EP_MODE_TYPE = cIPHER_MODE2;
      CIPHER_MODE cIPHER_MODE3 = new CIPHER_MODE("NO_PASSWORD_MODE_TYPE", 1, 0);
      NO_PASSWORD_MODE_TYPE = cIPHER_MODE3;
      CIPHER_MODE cIPHER_MODE1 = new CIPHER_MODE("WPA_MODE_TYPE", 2, 2);
      WPA_MODE_TYPE = cIPHER_MODE1;
      $VALUES = new CIPHER_MODE[] { cIPHER_MODE2, cIPHER_MODE3, cIPHER_MODE1 };
    }
    
    CIPHER_MODE(int param1Int1) {
      this.cipherMode = param1Int1;
    }
    
    int getCipherMode() {
      return this.cipherMode;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\ml\scan\HmsScan.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */