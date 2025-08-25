package com.huawei.hianalytics.scankit;

import android.content.Context;
import com.huawei.hianalytics.mn.no.b.op;
import com.huawei.hianalytics.mn.no.b.rs;
import com.huawei.hianalytics.mn.no.op.mn.op;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.rs.mn;
import com.huawei.hianalytics.mn.rs.no;
import com.huawei.hianalytics.mn.rs.op;

public class HiAnalyticsConf {
  public static class Builder {
    String appid;
    
    Context mContext;
    
    op maintData;
    
    op operData;
    
    public Builder(Context param1Context) {
      if (param1Context != null)
        this.mContext = param1Context.getApplicationContext(); 
      this.operData = new op();
      this.maintData = new op();
    }
    
    public void create() {
      if (this.mContext == null) {
        mn.pq("hmsSdk", "analyticsConf create(): context is null,create failed!");
        return;
      } 
      mn.no("hmsSdk", "Builder.create() is execute.");
      op op1 = new op("_hms_config_tag");
      op1.op(new op(this.operData));
      op1.mn(new op(this.maintData));
      mn.mn().mn(this.mContext);
      no.mn().mn(this.mContext);
      mn.mn().mn(op1);
      mn.mn().no(this.appid);
    }
    
    public void refresh(boolean param1Boolean) {
      mn.no("hmsSdk", "Builder.refresh() is execute.");
      op op3 = new op(this.maintData);
      op op2 = new op(this.operData);
      op op1 = mn.mn().no();
      if (op1 == null) {
        mn.op("hmsSdk", "HiAnalyticsInstance.Builder.Refresh(): calling refresh before create. TAG: _hms_config_tag has no instance. ");
        return;
      } 
      op1.mn(1, op3);
      op1.mn(0, op2);
      if (this.appid != null)
        mn.mn().no(this.appid); 
      if (param1Boolean)
        mn.mn().mn("_hms_config_tag"); 
    }
    
    public Builder setAndroidId(String param1String) {
      mn.no("hmsSdk", "setAndroidId(String androidId) is execute.");
      String str = param1String;
      if (!op.mn("androidId", param1String, 4096))
        str = ""; 
      this.operData.no().op(str);
      this.maintData.no().op(str);
      return this;
    }
    
    public Builder setAppID(String param1String) {
      mn.no("hmsSdk", "Builder.setAppID is execute");
      this.appid = param1String;
      return this;
    }
    
    public Builder setChannel(String param1String) {
      mn.no("hmsSdk", "Builder.setChannel(String channel) is execute.");
      String str = param1String;
      if (!op.mn("channel", param1String, 256))
        str = ""; 
      this.operData.mn(str);
      this.maintData.mn(str);
      return this;
    }
    
    public Builder setCollectURL(int param1Int, String param1String) {
      mn.no("hmsSdk", "Builder.setCollectURL(int type,String collectURL) is execute.TYPE : ".concat(String.valueOf(param1Int)));
      String str = param1String;
      if (!rs.mn(param1String))
        str = ""; 
      if (param1Int != 0) {
        if (param1Int != 1) {
          mn.op("hmsSdk", "Builder.setCollectURL(int type,String collectURL): invalid type!");
        } else {
          op op1 = this.maintData;
          op1.no(str);
        } 
      } else {
        op op1 = this.operData;
        op1.no(str);
      } 
      return this;
    }
    
    @Deprecated
    public Builder setEnableAndroidID(boolean param1Boolean) {
      mn.no("hmsSdk", "Builder.setEnableAndroidID(boolean reportAndroidID) is execute.");
      this.operData.no().pq(param1Boolean);
      this.maintData.no().pq(param1Boolean);
      return this;
    }
    
    @Deprecated
    public Builder setEnableImei(boolean param1Boolean) {
      mn.no("hmsSdk", "Builder.setEnableImei(boolean isReportAndroidImei) is execute.");
      this.operData.no().mn(param1Boolean);
      this.maintData.no().mn(param1Boolean);
      return this;
    }
    
    public Builder setEnableMccMnc(boolean param1Boolean) {
      mn.no("hmsSdk", "Builder.setEnableMccMnc(boolean enableMccMnc) is execute.");
      this.operData.no(param1Boolean);
      this.maintData.no(param1Boolean);
      return this;
    }
    
    @Deprecated
    public Builder setEnableSN(boolean param1Boolean) {
      mn.no("hmsSdk", "Builder.setEnableSN(boolean isReportSN) is execute.");
      this.operData.no().no(param1Boolean);
      this.maintData.no().no(param1Boolean);
      return this;
    }
    
    @Deprecated
    public Builder setEnableUDID(boolean param1Boolean) {
      mn.no("hmsSdk", "Builder.setEnableUDID(boolean isReportUDID) is execute.");
      this.operData.no().op(param1Boolean);
      this.maintData.no().op(param1Boolean);
      return this;
    }
    
    public Builder setEnableUUID(boolean param1Boolean) {
      mn.mn("hmsSdk", "Builder.setEnableUUID() is executed.");
      this.operData.op(param1Boolean);
      this.maintData.op(param1Boolean);
      return this;
    }
    
    public Builder setIMEI(String param1String) {
      mn.no("hmsSdk", "setIMEI(String imei) is execute.");
      String str = param1String;
      if (!op.mn("imei", param1String, 4096))
        str = ""; 
      this.operData.no().mn(str);
      this.maintData.no().mn(str);
      return this;
    }
    
    public Builder setSDKPkgName(String param1String) {
      mn.mn("hmsSdk", "Builder.setSDKPkgName is executed");
      if (op.mn("sdkPkgName", param1String, "[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}")) {
        this.operData.st(param1String);
        this.maintData.st(param1String);
      } 
      return this;
    }
    
    public Builder setSN(String param1String) {
      mn.no("hmsSdk", "setSN(String sn) is execute.");
      String str = param1String;
      if (!op.mn("sn", param1String, 4096))
        str = ""; 
      this.operData.no().pq(str);
      this.maintData.no().pq(str);
      return this;
    }
    
    public Builder setUDID(String param1String) {
      mn.no("hmsSdk", "setUDID(String udid) is execute.");
      String str = param1String;
      if (!op.mn("udid", param1String, 4096))
        str = ""; 
      this.operData.no().no(str);
      this.maintData.no().no(str);
      return this;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\scankit\HiAnalyticsConf.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */