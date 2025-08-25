package com.huawei.hms.framework.network.grs.local;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.local.model.a;
import com.huawei.hms.framework.network.grs.local.model.b;
import com.huawei.hms.framework.network.grs.local.model.c;
import com.huawei.hms.framework.network.grs.local.model.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class c extends a {
  public c(Context paramContext) {
    if (a("grs_sdk_global_route_config.json", paramContext) == 0)
      this.d = true; 
  }
  
  public int a(String paramString) {
    this.a = new a();
    try {
      JSONObject jSONObject = new JSONObject();
      this(paramString);
      jSONObject = jSONObject.getJSONObject("application");
      paramString = jSONObject.getString("name");
      long l = jSONObject.getLong("cacheControl");
      JSONArray jSONArray = jSONObject.getJSONArray("services");
      this.a.a(paramString);
      this.a.a(l);
      ArrayList<String> arrayList = new ArrayList();
      this(16);
      if (jSONArray == null || jSONArray.length() == 0)
        return -1; 
      for (byte b = 0; b < jSONArray.length(); b++)
        arrayList.add((String)jSONArray.get(b)); 
      return 0;
    } catch (JSONException jSONException) {
      Logger.w("LocalManagerV1", "parse appbean failed maybe json style is wrong.", (Throwable)jSONException);
      return -1;
    } 
  }
  
  public List<b> a(JSONArray paramJSONArray, JSONObject paramJSONObject) {
    if (paramJSONObject == null || paramJSONObject.length() == 0)
      return new ArrayList<b>(); 
    try {
      ArrayList<b> arrayList = new ArrayList();
      this(16);
      Iterator<String> iterator = paramJSONObject.keys();
      while (iterator.hasNext()) {
        JSONArray jSONArray;
        String str = iterator.next();
        b b1 = new b();
        this();
        b1.a(str);
        JSONObject jSONObject = paramJSONObject.getJSONObject(str);
        b1.b(jSONObject.getString("name"));
        b1.c(jSONObject.getString("description"));
        str = null;
        if (jSONObject.has("countriesOrAreas")) {
          jSONArray = jSONObject.getJSONArray("countriesOrAreas");
        } else if (jSONObject.has("countries")) {
          jSONArray = jSONObject.getJSONArray("countries");
        } else {
          Logger.w("LocalManagerV1", "current country or area group has not config countries or areas.");
        } 
        HashSet<String> hashSet = new HashSet();
        this(16);
        if (jSONArray == null || jSONArray.length() == 0)
          return new ArrayList(); 
        for (byte b = 0; b < jSONArray.length(); b++)
          hashSet.add((String)jSONArray.get(b)); 
        b1.a(hashSet);
        arrayList.add(b1);
      } 
      return arrayList;
    } catch (JSONException jSONException) {
      Logger.w("LocalManagerV1", "parse countryGroups failed maybe json style is wrong.", (Throwable)jSONException);
      return new ArrayList<b>();
    } 
  }
  
  public int b(String paramString) {
    String str1 = "countryGroup";
    String str2 = "countryOrAreaGroup";
    try {
      JSONObject jSONObject = new JSONObject();
      this(paramString);
      jSONObject = jSONObject.getJSONObject("services");
      Iterator<String> iterator = jSONObject.keys();
      paramString = str2;
      while (true) {
        List<b> list;
        c c1;
        boolean bool = iterator.hasNext();
        byte b = 0;
        if (bool) {
          String str = iterator.next();
          c1 = new c();
          this();
          c1.a(str);
          if (!this.e.contains(str)) {
            this.e.add(str);
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            c1.c(jSONObject2.getString("routeBy"));
            JSONArray jSONArray = jSONObject2.getJSONArray("servings");
            while (b < jSONArray.length()) {
              JSONObject jSONObject3 = (JSONObject)jSONArray.get(b);
              d d = new d();
              this();
              str2 = "no-country";
              if (jSONObject3.has(paramString)) {
                str2 = jSONObject3.getString(paramString);
              } else if (jSONObject3.has(str1)) {
                str2 = jSONObject3.getString(str1);
              } else {
                Logger.v("LocalManagerV1", "maybe this service routeBy is unconditional.");
              } 
              d.a(str2);
              JSONObject jSONObject4 = jSONObject3.getJSONObject("addresses");
              HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
              this(16);
              Iterator<String> iterator1 = jSONObject4.keys();
              while (iterator1.hasNext()) {
                String str3 = iterator1.next();
                hashMap.put(str3, jSONObject4.getString(str3));
              } 
              d.a(hashMap);
              c1.a(d.a(), d);
              b++;
            } 
            JSONObject jSONObject1 = jSONObject;
            bool = jSONObject2.has("countryOrAreaGroups");
            jSONObject = null;
            if (bool) {
              jSONObject = jSONObject2.getJSONObject("countryOrAreaGroups");
            } else if (jSONObject2.has("countryGroups")) {
              jSONObject = jSONObject2.getJSONObject("countryGroups");
            } else {
              Logger.v("LocalManagerV1", "service use default countryOrAreaGroup");
              c1.a((List)jSONObject);
            } 
            list = a((JSONArray)null, jSONObject);
          } else {
            str2 = str1;
            List<b> list1 = list;
            String str3 = str2;
            List<b> list2 = list1;
            String str4 = str3;
            list = list2;
          } 
        } else {
          return 0;
        } 
        c1.a(list);
      } 
    } catch (JSONException jSONException) {
      Logger.w("LocalManagerV1", "parse 1.0 services failed maybe because of json style.please check!", (Throwable)jSONException);
      return -1;
    } 
  }
  
  public int c(String paramString) {
    this.b = new ArrayList<b>(16);
    try {
      JSONObject jSONObject = new JSONObject();
      this(paramString);
      if (jSONObject.has("countryOrAreaGroups")) {
        JSONObject jSONObject1 = jSONObject.getJSONObject("countryOrAreaGroups");
      } else if (jSONObject.has("countryGroups")) {
        JSONObject jSONObject1 = jSONObject.getJSONObject("countryGroups");
      } else {
        Logger.e("LocalManagerV1", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
        paramString = null;
      } 
      if (paramString == null)
        return -1; 
      if (paramString.length() != 0) {
        Iterator<String> iterator = paramString.keys();
        while (iterator.hasNext()) {
          JSONArray jSONArray;
          String str = iterator.next();
          b b1 = new b();
          this();
          b1.a(str);
          JSONObject jSONObject1 = paramString.getJSONObject(str);
          b1.b(jSONObject1.getString("name"));
          b1.c(jSONObject1.getString("description"));
          if (jSONObject1.has("countriesOrAreas")) {
            jSONArray = jSONObject1.getJSONArray("countriesOrAreas");
          } else if (jSONArray.has("countries")) {
            jSONArray = jSONArray.getJSONArray("countries");
          } else {
            Logger.w("LocalManagerV1", "current country or area group has not config countries or areas.");
            jSONArray = null;
          } 
          HashSet<String> hashSet = new HashSet();
          this(16);
          if (jSONArray == null || jSONArray.length() == 0)
            return -1; 
          for (byte b = 0; b < jSONArray.length(); b++)
            hashSet.add((String)jSONArray.get(b)); 
          b1.a(hashSet);
          this.b.add(b1);
        } 
      } 
      return 0;
    } catch (JSONException jSONException) {
      Logger.w("LocalManagerV1", "parse countrygroup failed maybe json style is wrong.", (Throwable)jSONException);
      return -1;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\local\c.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */