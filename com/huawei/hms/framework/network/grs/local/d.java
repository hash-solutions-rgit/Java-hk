package com.huawei.hms.framework.network.grs.local;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.local.model.a;
import com.huawei.hms.framework.network.grs.local.model.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class d extends a {
  public d(Context paramContext) {
    if (a("grs_app_global_route_config.json", paramContext) == 0)
      this.d = true; 
  }
  
  private void a(JSONArray paramJSONArray) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 399
    //   4: aload_1
    //   5: invokevirtual length : ()I
    //   8: ifne -> 14
    //   11: goto -> 399
    //   14: iconst_0
    //   15: istore_2
    //   16: iload_2
    //   17: aload_1
    //   18: invokevirtual length : ()I
    //   21: if_icmpge -> 399
    //   24: aload_1
    //   25: iload_2
    //   26: invokevirtual getJSONObject : (I)Lorg/json/JSONObject;
    //   29: astore #9
    //   31: new com/huawei/hms/framework/network/grs/local/model/c
    //   34: dup
    //   35: invokespecial <init> : ()V
    //   38: astore #8
    //   40: aload #9
    //   42: ldc 'name'
    //   44: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
    //   47: astore #7
    //   49: aload #8
    //   51: aload #7
    //   53: invokevirtual a : (Ljava/lang/String;)V
    //   56: aload_0
    //   57: getfield e : Ljava/util/Set;
    //   60: aload #7
    //   62: invokeinterface contains : (Ljava/lang/Object;)Z
    //   67: ifne -> 393
    //   70: aload_0
    //   71: getfield e : Ljava/util/Set;
    //   74: aload #7
    //   76: invokeinterface add : (Ljava/lang/Object;)Z
    //   81: pop
    //   82: aload #8
    //   84: aload #9
    //   86: ldc 'routeBy'
    //   88: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
    //   91: invokevirtual c : (Ljava/lang/String;)V
    //   94: aload #9
    //   96: ldc 'servings'
    //   98: invokevirtual getJSONArray : (Ljava/lang/String;)Lorg/json/JSONArray;
    //   101: astore #6
    //   103: iconst_0
    //   104: istore_3
    //   105: iload_3
    //   106: aload #6
    //   108: invokevirtual length : ()I
    //   111: if_icmpge -> 287
    //   114: aload #6
    //   116: iload_3
    //   117: invokevirtual get : (I)Ljava/lang/Object;
    //   120: checkcast org/json/JSONObject
    //   123: astore #11
    //   125: new com/huawei/hms/framework/network/grs/local/model/d
    //   128: dup
    //   129: invokespecial <init> : ()V
    //   132: astore #10
    //   134: ldc 'countryOrAreaGroup'
    //   136: astore #5
    //   138: aload #11
    //   140: ldc 'countryOrAreaGroup'
    //   142: invokevirtual has : (Ljava/lang/String;)Z
    //   145: ifeq -> 160
    //   148: aload #11
    //   150: aload #5
    //   152: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
    //   155: astore #5
    //   157: goto -> 188
    //   160: ldc 'countryGroup'
    //   162: astore #5
    //   164: aload #11
    //   166: ldc 'countryGroup'
    //   168: invokevirtual has : (Ljava/lang/String;)Z
    //   171: ifeq -> 177
    //   174: goto -> 148
    //   177: ldc 'LocalManagerV2'
    //   179: ldc 'maybe this service routeBy is unconditional.'
    //   181: invokestatic v : (Ljava/lang/String;Ljava/lang/Object;)V
    //   184: ldc 'no-country'
    //   186: astore #5
    //   188: aload #10
    //   190: aload #5
    //   192: invokevirtual a : (Ljava/lang/String;)V
    //   195: aload #11
    //   197: ldc 'addresses'
    //   199: invokevirtual getJSONObject : (Ljava/lang/String;)Lorg/json/JSONObject;
    //   202: astore #11
    //   204: new java/util/HashMap
    //   207: dup
    //   208: bipush #16
    //   210: invokespecial <init> : (I)V
    //   213: astore #13
    //   215: aload #11
    //   217: invokevirtual keys : ()Ljava/util/Iterator;
    //   220: astore #12
    //   222: aload #12
    //   224: invokeinterface hasNext : ()Z
    //   229: ifeq -> 262
    //   232: aload #12
    //   234: invokeinterface next : ()Ljava/lang/Object;
    //   239: checkcast java/lang/String
    //   242: astore #5
    //   244: aload #13
    //   246: aload #5
    //   248: aload #11
    //   250: aload #5
    //   252: invokevirtual getString : (Ljava/lang/String;)Ljava/lang/String;
    //   255: invokevirtual put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   258: pop
    //   259: goto -> 222
    //   262: aload #10
    //   264: aload #13
    //   266: invokevirtual a : (Ljava/util/Map;)V
    //   269: aload #8
    //   271: aload #10
    //   273: invokevirtual a : ()Ljava/lang/String;
    //   276: aload #10
    //   278: invokevirtual a : (Ljava/lang/String;Lcom/huawei/hms/framework/network/grs/local/model/d;)V
    //   281: iinc #3, 1
    //   284: goto -> 105
    //   287: ldc 'countryOrAreaGroups'
    //   289: astore #6
    //   291: aload #9
    //   293: ldc 'countryOrAreaGroups'
    //   295: invokevirtual has : (Ljava/lang/String;)Z
    //   298: istore #4
    //   300: aconst_null
    //   301: astore #5
    //   303: iload #4
    //   305: ifeq -> 329
    //   308: aload #6
    //   310: astore #5
    //   312: aload_0
    //   313: aload #9
    //   315: aload #5
    //   317: invokevirtual getJSONArray : (Ljava/lang/String;)Lorg/json/JSONArray;
    //   320: aconst_null
    //   321: invokevirtual a : (Lorg/json/JSONArray;Lorg/json/JSONObject;)Ljava/util/List;
    //   324: astore #5
    //   326: goto -> 357
    //   329: ldc 'countryGroups'
    //   331: astore #6
    //   333: aload #9
    //   335: ldc 'countryGroups'
    //   337: invokevirtual has : (Ljava/lang/String;)Z
    //   340: ifeq -> 350
    //   343: aload #6
    //   345: astore #5
    //   347: goto -> 312
    //   350: ldc 'LocalManagerV2'
    //   352: ldc 'service use default countryOrAreaGroup'
    //   354: invokestatic i : (Ljava/lang/String;Ljava/lang/Object;)V
    //   357: aload #8
    //   359: aload #5
    //   361: invokevirtual a : (Ljava/util/List;)V
    //   364: aload_0
    //   365: getfield a : Lcom/huawei/hms/framework/network/grs/local/model/a;
    //   368: ifnonnull -> 382
    //   371: aload_0
    //   372: new com/huawei/hms/framework/network/grs/local/model/a
    //   375: dup
    //   376: invokespecial <init> : ()V
    //   379: putfield a : Lcom/huawei/hms/framework/network/grs/local/model/a;
    //   382: aload_0
    //   383: getfield a : Lcom/huawei/hms/framework/network/grs/local/model/a;
    //   386: aload #7
    //   388: aload #8
    //   390: invokevirtual a : (Ljava/lang/String;Lcom/huawei/hms/framework/network/grs/local/model/c;)V
    //   393: iinc #2, 1
    //   396: goto -> 16
    //   399: return
  }
  
  public int a(String paramString) {
    this.a = new a();
    try {
      JSONObject jSONObject2 = new JSONObject();
      this(paramString);
      JSONObject jSONObject1 = jSONObject2.getJSONArray("applications").getJSONObject(0);
      String str = jSONObject1.getString("name");
      this.a.a(str);
      JSONArray jSONArray = jSONObject1.getJSONArray("services");
      ArrayList<String> arrayList = new ArrayList();
      this(16);
      if (jSONArray == null || jSONArray.length() == 0)
        return -1; 
      for (byte b = 0; b < jSONArray.length(); b++)
        arrayList.add((String)jSONArray.get(b)); 
      if (jSONObject1.has("customservices"))
        a(jSONObject1.getJSONArray("customservices")); 
      return 0;
    } catch (JSONException jSONException) {
      Logger.w("LocalManagerV2", "parse appbean failed maybe json style is wrong.", (Throwable)jSONException);
      return -1;
    } 
  }
  
  public List<b> a(JSONArray paramJSONArray, JSONObject paramJSONObject) {
    if (paramJSONArray == null || paramJSONArray.length() == 0)
      return new ArrayList<b>(); 
    try {
      ArrayList<b> arrayList = new ArrayList();
      this(16);
      for (byte b = 0; b < paramJSONArray.length(); b++) {
        JSONArray jSONArray;
        JSONObject jSONObject = paramJSONArray.getJSONObject(b);
        b b2 = new b();
        this();
        b2.a(jSONObject.getString("id"));
        b2.b(jSONObject.getString("name"));
        b2.c(jSONObject.getString("description"));
        paramJSONObject = null;
        if (jSONObject.has("countriesOrAreas")) {
          jSONArray = jSONObject.getJSONArray("countriesOrAreas");
        } else if (jSONObject.has("countries")) {
          jSONArray = jSONObject.getJSONArray("countries");
        } else {
          Logger.w("LocalManagerV2", "current country or area group has not config countries or areas.");
        } 
        HashSet<String> hashSet = new HashSet();
        this(16);
        if (jSONArray == null || jSONArray.length() == 0)
          return new ArrayList(); 
        for (byte b1 = 0; b1 < jSONArray.length(); b1++)
          hashSet.add((String)jSONArray.get(b1)); 
        b2.a(hashSet);
        arrayList.add(b2);
      } 
      return arrayList;
    } catch (JSONException jSONException) {
      Logger.w("LocalManagerV2", "parse countrygroup failed maybe json style is wrong.", (Throwable)jSONException);
      return new ArrayList<b>();
    } 
  }
  
  public int b(String paramString) {
    try {
      JSONObject jSONObject = new JSONObject();
      this(paramString);
      a(jSONObject.getJSONArray("services"));
      return 0;
    } catch (JSONException jSONException) {
      Logger.w("LocalManagerV2", "parse 2.0 services failed maybe because of json style.please check!", (Throwable)jSONException);
      return -1;
    } 
  }
  
  public int c(String paramString) {
    this.b = new ArrayList<b>(16);
    try {
      JSONObject jSONObject = new JSONObject();
      this(paramString);
      if (jSONObject.has("countryOrAreaGroups")) {
        JSONArray jSONArray = jSONObject.getJSONArray("countryOrAreaGroups");
      } else if (jSONObject.has("countryGroups")) {
        JSONArray jSONArray = jSONObject.getJSONArray("countryGroups");
      } else {
        Logger.e("LocalManagerV2", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
        paramString = null;
      } 
      if (paramString == null)
        return -1; 
      if (paramString.length() != 0)
        for (byte b = 0; b < paramString.length(); b++) {
          JSONArray jSONArray;
          jSONObject = paramString.getJSONObject(b);
          b b2 = new b();
          this();
          b2.a(jSONObject.getString("id"));
          b2.b(jSONObject.getString("name"));
          b2.c(jSONObject.getString("description"));
          if (jSONObject.has("countriesOrAreas")) {
            jSONArray = jSONObject.getJSONArray("countriesOrAreas");
          } else if (jSONArray.has("countries")) {
            jSONArray = jSONArray.getJSONArray("countries");
          } else {
            Logger.w("LocalManagerV2", "current country or area group has not config countries or areas.");
            jSONArray = null;
          } 
          HashSet<String> hashSet = new HashSet();
          this(16);
          if (jSONArray == null || jSONArray.length() == 0)
            return -1; 
          for (byte b1 = 0; b1 < jSONArray.length(); b1++)
            hashSet.add((String)jSONArray.get(b1)); 
          b2.a(hashSet);
          this.b.add(b2);
        }  
      return 0;
    } catch (JSONException jSONException) {
      Logger.w("LocalManagerV2", "parse countrygroup failed maybe json style is wrong.", (Throwable)jSONException);
      return -1;
    } 
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\local\d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */