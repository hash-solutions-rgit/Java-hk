package com.huawei.hianalytics.mn.rs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.no.op.mn.mn;
import com.huawei.hianalytics.mn.no.op.mn.qr;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.no.tu.mn;
import java.util.LinkedHashMap;

public class op {
  public qr mn;
  
  private String no;
  
  public op(String paramString) {
    this.no = paramString;
    this.mn = new qr(paramString);
    mn.mn().mn(this.no, this.mn);
  }
  
  private com.huawei.hianalytics.mn.no.op.mn.op no(int paramInt) {
    return (paramInt != 0) ? ((paramInt != 1) ? ((paramInt != 2) ? ((paramInt != 3) ? null : this.mn.pq()) : this.mn.op()) : this.mn.mn()) : this.mn.no();
  }
  
  private boolean op(int paramInt) {
    if (paramInt == 2) {
      if (!"_default_config_tag".equals(this.no)) {
        String str = "verifyURL(): type: preins. Only default config can report Pre-install data.";
        mn.op("hmsSdk", str);
        return false;
      } 
      return true;
    } 
    com.huawei.hianalytics.mn.no.op.mn.op op1 = no(paramInt);
    if (op1 == null || TextUtils.isEmpty(op1.tu())) {
      String str = "verifyURL(): URL check failed. type: ".concat(String.valueOf(paramInt));
      mn.op("hmsSdk", str);
      return false;
    } 
    return true;
  }
  
  public void mn(int paramInt) {
    mn.mn("hmsSdk", "HiAnalyticsInstance.onReport() is execute.TAG: %s,TYPE: %d", new Object[] { this.no, Integer.valueOf(paramInt) });
    no.mn().mn(this.no, paramInt);
  }
  
  public void mn(int paramInt, com.huawei.hianalytics.mn.no.op.mn.op paramop) {
    if (paramop == null) {
      mn.mn("hmsSdk", "HiAnalyticsInstanceImpl.refresh(). Parameter config is null.TAG : %s , TYPE : %d", new Object[] { this.no, Integer.valueOf(paramInt) });
      paramop = null;
    } else {
      paramop = new com.huawei.hianalytics.mn.no.op.mn.op(paramop);
    } 
    mn.mn("hmsSdk", "HiAnalyticsInstanceImpl.refresh() is executed.TAG : %s , TYPE : %d", new Object[] { this.no, Integer.valueOf(paramInt) });
    if (paramInt != 0) {
      if (paramInt != 1) {
        if (paramInt != 2) {
          if (paramInt != 3) {
            mn.op("hmsSdk", "refresh(): HiAnalyticsType can only be OPERATION ,MAINTAIN or DIFF_PRIVACY.");
            return;
          } 
          no(paramop);
          return;
        } 
        pq(paramop);
        return;
      } 
      mn(paramop);
      return;
    } 
    op(paramop);
    mn.mn().mn(this.no);
  }
  
  public void mn(int paramInt, String paramString) {
    StringBuilder stringBuilder = new StringBuilder("HiAnalyticsInstanceImpl.setUpid() is executed.TAG : ");
    stringBuilder.append(this.no);
    mn.no("hmsSdk", stringBuilder.toString());
    com.huawei.hianalytics.mn.no.op.mn.op op1 = no(paramInt);
    if (op1 == null) {
      mn.op("hmsSdk", "setUpid(): No related config found.type : ".concat(String.valueOf(paramInt)));
      return;
    } 
    String str = paramString;
    if (!com.huawei.hianalytics.mn.no.b.op.mn("upid", paramString, 4096))
      str = ""; 
    op1.rs(str);
  }
  
  public void mn(int paramInt, String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    StringBuilder stringBuilder;
    mn.mn("hmsSdk", "HiAnalyticsInstance.onEvent(int type, String eventId, Map<String, String> mapValue) is execute.TAG: %s,TYPE: %d", new Object[] { this.no, Integer.valueOf(paramInt) });
    if (com.huawei.hianalytics.mn.no.b.op.mn(paramString) || !op(paramInt)) {
      stringBuilder = new StringBuilder("onEvent() parameters check fail. Nothing will be recorded.TAG: ");
      stringBuilder.append(this.no);
      stringBuilder.append(", TYPE: ");
      stringBuilder.append(paramInt);
      mn.op("hmsSdk", stringBuilder.toString());
      return;
    } 
    LinkedHashMap<String, String> linkedHashMap = paramLinkedHashMap;
    if (!com.huawei.hianalytics.mn.no.b.op.mn(paramLinkedHashMap)) {
      StringBuilder stringBuilder1 = new StringBuilder("onEvent() parameter mapValue will be cleared.TAG: ");
      stringBuilder1.append(this.no);
      stringBuilder1.append(", TYPE: ");
      stringBuilder1.append(paramInt);
      mn.op("hmsSdk", stringBuilder1.toString());
      linkedHashMap = null;
    } 
    no.mn().mn(this.no, paramInt, (String)stringBuilder, linkedHashMap);
  }
  
  public void mn(int paramInt, boolean paramBoolean) {
    String str;
    mn.mn("hmsSdk", "HiAnalyticsInstanceImpl.setOAIDTrackingFlag() is executed.TAG : %s , TYPE : %d", new Object[] { this.no, Integer.valueOf(paramInt) });
    com.huawei.hianalytics.mn.no.op.mn.op op1 = no(paramInt);
    if (op1 == null) {
      mn.op("hmsSdk", "setOAIDTrackingFlag(): No related config found.type : ".concat(String.valueOf(paramInt)));
      return;
    } 
    if (paramBoolean) {
      str = "true";
    } else {
      str = "false";
    } 
    op1.pq(str);
  }
  
  public void mn(Context paramContext) {
    StringBuilder stringBuilder1;
    StringBuilder stringBuilder2 = new StringBuilder("HiAnalyticsInstance.onPause() is execute.TAG: ");
    stringBuilder2.append(this.no);
    mn.no("hmsSdk", stringBuilder2.toString());
    if (paramContext == null) {
      stringBuilder1 = new StringBuilder("context is null in onPause! Nothing will be recorded.TAG: ");
      stringBuilder1.append(this.no);
      mn.op("hmsSdk", stringBuilder1.toString());
      return;
    } 
    if (!op(0)) {
      stringBuilder1 = new StringBuilder("onResume() URL check fail. Nothing will be recorded.TAG: ");
      stringBuilder1.append(this.no);
      mn.op("hmsSdk", stringBuilder1.toString());
      return;
    } 
    no.mn().mn(this.no, (Context)stringBuilder1);
  }
  
  public void mn(Context paramContext, int paramInt) {
    mn.mn("hmsSdk", "HiAnalyticsInstance.onReport(Context context) is execute.TAG: %s,TYPE: %d", new Object[] { this.no, Integer.valueOf(paramInt) });
    if (paramContext == null) {
      mn.op("hmsSdk", "context is null in onReport!");
      return;
    } 
    no.mn().mn(this.no, paramInt);
  }
  
  public void mn(Context paramContext, String paramString1, String paramString2) {
    StringBuilder stringBuilder1;
    StringBuilder stringBuilder2 = new StringBuilder("HiAnalyticsInstance.onEvent(eventId, mapValue) is execute.TAG : ");
    stringBuilder2.append(this.no);
    mn.no("hmsSdk", stringBuilder2.toString());
    if (paramContext == null) {
      mn.op("hmsSdk", "context is null in onevent ");
      return;
    } 
    if (com.huawei.hianalytics.mn.no.b.op.mn(paramString1) || !op(0)) {
      stringBuilder1 = new StringBuilder("onEvent() parameters check fail. Nothing will be recorded.TAG: ");
      stringBuilder1.append(this.no);
      mn.op("hmsSdk", stringBuilder1.toString());
      return;
    } 
    String str = paramString2;
    if (!com.huawei.hianalytics.mn.no.b.op.mn("value", paramString2, 65536)) {
      StringBuilder stringBuilder = new StringBuilder("onEvent() parameter VALUE is overlong, content will be cleared.TAG: ");
      stringBuilder.append(this.no);
      mn.op("hmsSdk", stringBuilder.toString());
      str = "";
    } 
    no.mn().mn(this.no, (Context)stringBuilder1, paramString1, str);
  }
  
  public void mn(Context paramContext, LinkedHashMap<String, String> paramLinkedHashMap) {
    StringBuilder stringBuilder1;
    StringBuilder stringBuilder2 = new StringBuilder("HiAnalyticsInstance.onPause(context,map) is execute.TAG: ");
    stringBuilder2.append(this.no);
    mn.no("hmsSdk", stringBuilder2.toString());
    if (paramContext == null) {
      mn.op("hmsSdk", "context is null in onPause! Nothing will be recorded.");
      return;
    } 
    if (!op(0)) {
      stringBuilder1 = new StringBuilder("onResume() URL check fail. Nothing will be recorded.TAG: ");
      stringBuilder1.append(this.no);
      mn.op("hmsSdk", stringBuilder1.toString());
      return;
    } 
    LinkedHashMap<String, String> linkedHashMap = paramLinkedHashMap;
    if (!com.huawei.hianalytics.mn.no.b.op.mn(paramLinkedHashMap)) {
      StringBuilder stringBuilder = new StringBuilder("onPause() parameter mapValue will be cleared.TAG: ");
      stringBuilder.append(this.no);
      mn.op("hmsSdk", stringBuilder.toString());
      linkedHashMap = null;
    } 
    no.mn().mn(this.no, (Context)stringBuilder1, linkedHashMap);
  }
  
  public void mn(com.huawei.hianalytics.mn.no.op.mn.op paramop) {
    StringBuilder stringBuilder = new StringBuilder("HiAnalyticsInstanceImpl.setMaintConf() is executed.TAG : ");
    stringBuilder.append(this.no);
    mn.no("hmsSdk", stringBuilder.toString());
    if (paramop == null) {
      mn.op("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf(): config for maint is null!");
      this.mn.mn(null);
      return;
    } 
    this.mn.mn(paramop);
  }
  
  public void mn(String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    StringBuilder stringBuilder1;
    StringBuilder stringBuilder2 = new StringBuilder("HiAnalyticsInstance.onPause(viewName,map) is execute.TAG: ");
    stringBuilder2.append(this.no);
    mn.no("hmsSdk", stringBuilder2.toString());
    if (!op(0)) {
      stringBuilder1 = new StringBuilder("onPause() URL check fail. Nothing will be recorded.TAG: ");
      stringBuilder1.append(this.no);
      mn.op("hmsSdk", stringBuilder1.toString());
      return;
    } 
    if (TextUtils.isEmpty(stringBuilder1) || !com.huawei.hianalytics.mn.no.b.op.mn("viewName", (String)stringBuilder1, "[a-zA-Z_][a-zA-Z0-9. _-]{0,255}")) {
      stringBuilder1 = new StringBuilder("onPause() parameter viewName verify failed. Nothing will be recorded.TAG: ");
      stringBuilder1.append(this.no);
      mn.op("hmsSdk", stringBuilder1.toString());
      return;
    } 
    LinkedHashMap<String, String> linkedHashMap = paramLinkedHashMap;
    if (!com.huawei.hianalytics.mn.no.b.op.mn(paramLinkedHashMap)) {
      StringBuilder stringBuilder = new StringBuilder("onPause() parameter mapValue will be cleared.TAG: ");
      stringBuilder.append(this.no);
      mn.op("hmsSdk", stringBuilder.toString());
      linkedHashMap = null;
    } 
    no.mn().mn(this.no, (String)stringBuilder1, linkedHashMap);
  }
  
  public void no(int paramInt, String paramString) {
    StringBuilder stringBuilder = new StringBuilder("HiAnalyticsInstanceImpl.setStrOAID() is executed.TAG : ");
    stringBuilder.append(this.no);
    mn.no("hmsSdk", stringBuilder.toString());
    com.huawei.hianalytics.mn.no.op.mn.op op1 = no(paramInt);
    if (op1 == null) {
      mn.op("hmsSdk", "setOAID(): No related config found.type : ".concat(String.valueOf(paramInt)));
      return;
    } 
    String str = paramString;
    if (!com.huawei.hianalytics.mn.no.b.op.mn("oaid", paramString, 4096))
      str = ""; 
    op1.op(str);
  }
  
  public void no(int paramInt, String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    StringBuilder stringBuilder;
    mn.mn("hmsSdk", "HiAnalyticsInstance.onStreamEvent() is execute.TAG: %s,TYPE: %d", new Object[] { this.no, Integer.valueOf(paramInt) });
    if (com.huawei.hianalytics.mn.no.b.op.mn(paramString) || !op(paramInt)) {
      stringBuilder = new StringBuilder("onStreamEvent() parameters check fail. Nothing will be recorded.TAG: ");
      stringBuilder.append(this.no);
      stringBuilder.append(", TYPE: ");
      stringBuilder.append(paramInt);
      mn.op("hmsSdk", stringBuilder.toString());
      return;
    } 
    LinkedHashMap<String, String> linkedHashMap = paramLinkedHashMap;
    if (!com.huawei.hianalytics.mn.no.b.op.mn(paramLinkedHashMap)) {
      StringBuilder stringBuilder1 = new StringBuilder("onStreamEvent() parameter mapValue will be cleared.TAG: ");
      stringBuilder1.append(this.no);
      stringBuilder1.append(", TYPE: ");
      stringBuilder1.append(paramInt);
      mn.op("hmsSdk", stringBuilder1.toString());
      linkedHashMap = null;
    } 
    no.mn().no(this.no, paramInt, (String)stringBuilder, linkedHashMap);
  }
  
  public void no(Context paramContext) {
    StringBuilder stringBuilder1;
    StringBuilder stringBuilder2 = new StringBuilder("HiAnalyticsInstance.onResume() is execute.TAG: ");
    stringBuilder2.append(this.no);
    mn.no("hmsSdk", stringBuilder2.toString());
    if (paramContext == null) {
      mn.op("hmsSdk", "context is null in onResume! Nothing will be recorded.");
      return;
    } 
    if (!op(0)) {
      stringBuilder1 = new StringBuilder("onResume() URL check fail. Nothing will be recorded.TAG: ");
      stringBuilder1.append(this.no);
      mn.op("hmsSdk", stringBuilder1.toString());
      return;
    } 
    no.mn().no(this.no, (Context)stringBuilder1);
  }
  
  public void no(Context paramContext, LinkedHashMap<String, String> paramLinkedHashMap) {
    StringBuilder stringBuilder1;
    StringBuilder stringBuilder2 = new StringBuilder("HiAnalyticsInstance.onResume(context,map) is execute.TAG: ");
    stringBuilder2.append(this.no);
    mn.no("hmsSdk", stringBuilder2.toString());
    if (paramContext == null) {
      mn.op("hmsSdk", "context is null in onResume! Nothing will be recorded.");
      return;
    } 
    if (!op(0)) {
      stringBuilder1 = new StringBuilder("onResume() URL check fail. Nothing will be recorded.TAG: ");
      stringBuilder1.append(this.no);
      mn.op("hmsSdk", stringBuilder1.toString());
      return;
    } 
    LinkedHashMap<String, String> linkedHashMap = paramLinkedHashMap;
    if (!com.huawei.hianalytics.mn.no.b.op.mn(paramLinkedHashMap)) {
      StringBuilder stringBuilder = new StringBuilder("onResume() parameter mapValue will be cleared.TAG: ");
      stringBuilder.append(this.no);
      mn.op("hmsSdk", stringBuilder.toString());
      linkedHashMap = null;
    } 
    no.mn().no(this.no, (Context)stringBuilder1, linkedHashMap);
  }
  
  public void no(com.huawei.hianalytics.mn.no.op.mn.op paramop) {
    StringBuilder stringBuilder = new StringBuilder("HiAnalyticsInstanceImpl.setDiffConf() is executed.TAG : ");
    stringBuilder.append(this.no);
    mn.no("hmsSdk", stringBuilder.toString());
    if (paramop == null) {
      mn.op("hmsSdk", "HiAnalyticsInstanceImpl.setDiffConf(): config for diffPrivacy is null!");
      this.mn.pq(null);
      return;
    } 
    this.mn.pq(paramop);
  }
  
  public void no(String paramString, LinkedHashMap<String, String> paramLinkedHashMap) {
    StringBuilder stringBuilder1;
    StringBuilder stringBuilder2 = new StringBuilder("HiAnalyticsInstance.onResume(viewname,map) is execute.TAG: ");
    stringBuilder2.append(this.no);
    mn.no("hmsSdk", stringBuilder2.toString());
    if (!op(0)) {
      stringBuilder1 = new StringBuilder("onResume() URL check fail. Nothing will be recorded.TAG: ");
      stringBuilder1.append(this.no);
      mn.op("hmsSdk", stringBuilder1.toString());
      return;
    } 
    if (TextUtils.isEmpty(stringBuilder1) || !com.huawei.hianalytics.mn.no.b.op.mn("viewName", (String)stringBuilder1, "[a-zA-Z_][a-zA-Z0-9. _-]{0,255}")) {
      stringBuilder1 = new StringBuilder("onResume() parameter viewName verify failed. Nothing will be recorded.TAG: ");
      stringBuilder1.append(this.no);
      mn.op("hmsSdk", stringBuilder1.toString());
      return;
    } 
    LinkedHashMap<String, String> linkedHashMap = paramLinkedHashMap;
    if (!com.huawei.hianalytics.mn.no.b.op.mn(paramLinkedHashMap)) {
      StringBuilder stringBuilder = new StringBuilder("onResume() parameter mapValue will be cleared.TAG: ");
      stringBuilder.append(this.no);
      mn.op("hmsSdk", stringBuilder.toString());
      linkedHashMap = null;
    } 
    no.mn().no(this.no, (String)stringBuilder1, linkedHashMap);
  }
  
  public void op(com.huawei.hianalytics.mn.no.op.mn.op paramop) {
    StringBuilder stringBuilder = new StringBuilder("HiAnalyticsInstanceImpl.setOperConf() is executed.TAG: ");
    stringBuilder.append(this.no);
    mn.no("hmsSdk", stringBuilder.toString());
    if (paramop == null) {
      this.mn.no(null);
      mn.op("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf(): config for oper is null!");
      return;
    } 
    this.mn.no(paramop);
  }
  
  public void pq(com.huawei.hianalytics.mn.no.op.mn.op paramop) {
    StringBuilder stringBuilder = new StringBuilder("HiAnalyticsInstanceImpl.setPreInstallConf() is executed.TAG: ");
    stringBuilder.append(this.no);
    mn.no("hmsSdk", stringBuilder.toString());
    if (paramop == null) {
      mn.op("hmsSdk", "HiAnalyticsInstanceImpl.setPreInstallConf(): config for PRE-INSTALL is null!");
      this.mn.op(null);
      return;
    } 
    this.mn.op(paramop);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\rs\op.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */