package com.huawei.hms.framework.network.grs;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.restclient.hianalytics.RCEventListener;
import com.huawei.hms.framework.network.restclient.hwhttp.Interceptor;
import com.huawei.hms.framework.network.restclient.hwhttp.RealInterceptorChain;
import com.huawei.hms.framework.network.restclient.hwhttp.Request;
import com.huawei.hms.framework.network.restclient.hwhttp.Response;
import com.huawei.hms.framework.network.restclient.hwhttp.plugin.PluginInterceptor;
import com.huawei.hms.framework.network.restclient.hwhttp.url.HttpUrl;

public class e implements PluginInterceptor {
  private static final String a = "e";
  
  public Response intercept(Interceptor.Chain paramChain) {
    RealInterceptorChain realInterceptorChain = (RealInterceptorChain)paramChain;
    Request request = realInterceptorChain.request();
    String str = request.getUrl().getUrl();
    if (GrsManager.isGRSSchema(str)) {
      String str1 = a;
      Logger.v(str1, "request url is grs schema.");
      RCEventListener rCEventListener = realInterceptorChain.getRCEventListener();
      rCEventListener.convertGrsStart(str);
      str = GrsManager.getInstance().parseGrs(str);
      request = request.newBuilder().url(new HttpUrl(str)).build();
      Logger.v(str1, "origin url is grs schema and by intercepted,and now request is:%s", new Object[] { request.toString() });
      rCEventListener.convertGrsEnd(str);
      return realInterceptorChain.proceed(request);
    } 
    return realInterceptorChain.proceed(request);
  }
  
  public String pluginName() {
    return getClass().getSimpleName();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\huawei\hms\framework\network\grs\e.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */