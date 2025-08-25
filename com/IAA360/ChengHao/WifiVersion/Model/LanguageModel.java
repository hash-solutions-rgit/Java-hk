package com.IAA360.ChengHao.WifiVersion.Model;

import java.util.ArrayList;
import java.util.List;

public class LanguageModel {
  public String country = "";
  
  public String fileName;
  
  public String iotName;
  
  public String name;
  
  public static List<LanguageModel> getLanguageList() {
    ArrayList<LanguageModel> arrayList = new ArrayList();
    for (byte b = 0; b < 11; b++) {
      LanguageModel languageModel = new LanguageModel();
      (new String[11])[0] = "عربي";
      (new String[11])[1] = "Deutsch";
      (new String[11])[2] = "English";
      (new String[11])[3] = "Español";
      (new String[11])[4] = "Français";
      (new String[11])[5] = "Italiano";
      (new String[11])[6] = "日本語";
      (new String[11])[7] = "한국어";
      (new String[11])[8] = "Türkçe";
      (new String[11])[9] = "简体中文";
      (new String[11])[10] = "繁體中文";
      languageModel.name = (new String[11])[b];
      (new String[11])[0] = "ar";
      (new String[11])[1] = "de";
      (new String[11])[2] = "en";
      (new String[11])[3] = "es";
      (new String[11])[4] = "fr";
      (new String[11])[5] = "it";
      (new String[11])[6] = "ja";
      (new String[11])[7] = "ko";
      (new String[11])[8] = "tr";
      (new String[11])[9] = "zh";
      (new String[11])[10] = "zh";
      languageModel.fileName = (new String[11])[b];
      (new String[11])[0] = "en-US";
      (new String[11])[1] = "de-DE";
      (new String[11])[2] = "en-US";
      (new String[11])[3] = "es-ES";
      (new String[11])[4] = "fr-FR";
      (new String[11])[5] = "it-IT";
      (new String[11])[6] = "ja-JP";
      (new String[11])[7] = "ko-KR";
      (new String[11])[8] = "en-US";
      (new String[11])[9] = "zh-CN";
      (new String[11])[10] = "zh-CN";
      languageModel.iotName = (new String[11])[b];
      (new String[11])[0] = "";
      (new String[11])[1] = "";
      (new String[11])[2] = "";
      (new String[11])[3] = "";
      (new String[11])[4] = "";
      (new String[11])[5] = "";
      (new String[11])[6] = "";
      (new String[11])[7] = "";
      (new String[11])[8] = "";
      (new String[11])[9] = "";
      (new String[11])[10] = "HK";
      languageModel.country = (new String[11])[b];
      arrayList.add(languageModel);
    } 
    return arrayList;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Model\LanguageModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */