package com.huawei.hianalytics.mn.no.pq;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.mn.no;
import com.huawei.hianalytics.mn.no.op.no.pq;
import com.huawei.hianalytics.mn.no.qr.mn;
import com.huawei.hianalytics.mn.no.uv.mn;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

public class qr {
  public static Map<String, List<pq>> mn(Context paramContext, String paramString) {
    if (paramContext == null)
      return null; 
    Map<String, ?> map = mn.no(paramContext, paramString);
    mn(map);
    return no(map);
  }
  
  public static Map<String, List<pq>> mn(Context paramContext, String paramString1, String paramString2) {
    Map<String, List<pq>> map3;
    if ("alltype".equals(paramString2) || TextUtils.isEmpty(paramString1)) {
      mn.no("EventManager", "read all event records");
      map3 = mn(paramContext, "stat_v2_1");
      map4 = mn(paramContext, "cached_v2_1");
      map1 = map3;
      map3 = map4;
      return mn(map1, map3);
    } 
    String str = com.huawei.hianalytics.mn.no.b.qr.mn((String)map3, (String)map4);
    Map<String, List<pq>> map4 = no((Context)map1, "stat_v2_1", str);
    Map<String, List<pq>> map2 = no((Context)map1, "cached_v2_1", str);
    Map<String, List<pq>> map1 = map4;
    return mn(map1, map2);
  }
  
  private static Map<String, List<pq>> mn(Map<String, List<pq>> paramMap1, Map<String, List<pq>> paramMap2) {
    if (paramMap1.size() == 0 && paramMap2.size() == 0)
      return new HashMap<String, List<pq>>(); 
    if (paramMap1.size() == 0)
      return paramMap2; 
    if (paramMap2.size() == 0)
      return paramMap1; 
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    for (Map.Entry<String, List<pq>> entry : paramMap1.entrySet()) {
      String str = (String)entry.getKey();
      List list = (List)entry.getValue();
      list.addAll(paramMap2.get(str));
      hashMap.put(str, list);
    } 
    return (Map)hashMap;
  }
  
  private static void mn(String paramString1, String paramString2, Map<String, List<pq>> paramMap) {
    ArrayList<pq> arrayList = new ArrayList();
    try {
      if (TextUtils.isEmpty(paramString2))
        return; 
      JSONArray jSONArray = new JSONArray(paramString2);
      if (jSONArray.length() == 0)
        return; 
      for (byte b = 0; b < jSONArray.length(); b++) {
        pq pq = new pq();
        try {
          pq.mn(jSONArray.getJSONObject(b));
          arrayList.add(pq);
        } catch (JSONException jSONException) {
          mn.op("EventManager", "JSON Exception happened when create data for report - readDataToRecord");
        } 
      } 
      paramMap.put(paramString1, arrayList);
      return;
    } catch (JSONException jSONException) {
      mn.op("EventManager", "When events turn to JSONArray,JSON Exception has happened");
      return;
    } 
  }
  
  private static void mn(Map<String, ?> paramMap) {
    Iterator<Map.Entry> iterator = paramMap.entrySet().iterator();
    Set set = com.huawei.hianalytics.mn.no.b.qr.mn(no.mn());
    while (iterator.hasNext()) {
      if (!set.contains(((Map.Entry)iterator.next()).getKey()))
        iterator.remove(); 
    } 
  }
  
  public static Map<String, List<pq>> no(Context paramContext, String paramString1, String paramString2) {
    paramString1 = mn.no(paramContext, paramString1, paramString2, "");
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    mn(paramString2, paramString1, (Map)hashMap);
    return (Map)hashMap;
  }
  
  private static Map<String, List<pq>> no(Map<String, ?> paramMap) {
    HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
    for (Map.Entry<String, ?> entry : paramMap.entrySet()) {
      String str = (String)entry.getKey();
      if (entry.getValue() instanceof String)
        mn(str, (String)entry.getValue(), (Map)hashMap); 
    } 
    return (Map)hashMap;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hianalytics\mn\no\pq\qr.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */