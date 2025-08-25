package com.huawei.hms.scankit.p;

import android.os.Bundle;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.util.a;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.TimeZone;
import java.util.UUID;

public final class dc extends db {
  protected String h = b;
  
  protected String i = c;
  
  private int j = -1001;
  
  public dc(Bundle paramBundle, String paramString) {
    super(paramBundle, DynamicModuleInitializer.getContext());
    this.d.put("callTime", (new SimpleDateFormat(this, "yyyyMMddHHmmss.SSS") {
          final dc a;
        }).format(Long.valueOf(System.currentTimeMillis())));
    this.d.put("transId", UUID.randomUUID().toString());
    this.d.put("apiName", paramString);
  }
  
  private void d() {
    this.j = -1001;
    this.h = b;
    this.i = c;
  }
  
  public void a(HmsScan[] paramArrayOfHmsScan) {
    if (paramArrayOfHmsScan != null) {
      this.j = paramArrayOfHmsScan.length;
      int i = paramArrayOfHmsScan.length;
      for (byte b = 0; b < i; b++) {
        HmsScan hmsScan = paramArrayOfHmsScan[b];
        this.h = a(hmsScan.scanType);
        this.i = b(hmsScan.scanTypeForm);
      } 
    } 
  }
  
  public void b() {
    this.e = System.currentTimeMillis();
  }
  
  public void c() {
    try {
      if (a()) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>() {
            final dc a;
          };
        super(this);
        linkedHashMap.put("result", String.valueOf(this.j));
        linkedHashMap.put("costTime", String.valueOf(System.currentTimeMillis() - this.e));
        linkedHashMap.put("scanType", this.h);
        linkedHashMap.put("sceneType", this.i);
        dg.a().a("60000", linkedHashMap);
        d();
      } 
    } catch (NullPointerException nullPointerException) {
      a.d("HaLog60000", "nullPoint");
    } catch (Exception exception) {
      a.d("HaLog60000", "logEnd Exception");
    } 
  }
  
  public void c(int paramInt) {
    this.j = paramInt;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\scankit\p\dc.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */