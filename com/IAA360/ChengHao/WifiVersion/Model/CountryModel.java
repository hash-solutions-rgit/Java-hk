package com.IAA360.ChengHao.WifiVersion.Model;

import android.content.Context;
import com.IAA360.ChengHao.Other.Global;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class CountryModel {
  public String areaCode;
  
  public String isoCode;
  
  public String name;
  
  public CountryModel(Element paramElement) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("name_");
    stringBuilder.append((Global.getInstance()).languageModel.fileName);
    this.name = paramElement.getAttribute(stringBuilder.toString());
    this.areaCode = paramElement.getAttribute("code");
    this.isoCode = paramElement.getAttribute("isoCode");
  }
  
  public static List<CountryModel> getCountryList(Context paramContext) {
    ArrayList<CountryModel> arrayList = new ArrayList();
    try {
      InputStream inputStream = paramContext.getApplicationContext().getAssets().open("country.xml");
      NodeList nodeList = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(inputStream).getDocumentElement().getElementsByTagName("country");
    } finally {
      paramContext = null;
    } 
    return arrayList;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Model\CountryModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */