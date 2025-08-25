package com.IAA360.ChengHao.Device.Data;

import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

public class CalculateModel {
  public static void dayCalculate(int paramInt) {
    DeviceInfoModel deviceInfoModel = DeviceInfoModel.getInstance();
    AromaModel aromaModel = deviceInfoModel.getAromaModel(paramInt);
    aromaModel.day = 0;
    if (deviceInfoModel.gradeModelList.size() > 0 && aromaModel.remainder > 0 && aromaModel.fogAmount > 0.0F && aromaModel.totalFog) {
      float[] arrayOfFloat = new float[7];
      arrayOfFloat[0] = 0.0F;
      arrayOfFloat[1] = 0.0F;
      arrayOfFloat[2] = 0.0F;
      arrayOfFloat[3] = 0.0F;
      arrayOfFloat[4] = 0.0F;
      arrayOfFloat[5] = 0.0F;
      arrayOfFloat[6] = 0.0F;
      paramInt = 0;
      float f = 0.0F;
      while (paramInt < 7) {
        byte b = 0;
        int i;
        for (i = 0; b < aromaModel.showTimeList.size(); i = j) {
          DeviceTimeModel deviceTimeModel = aromaModel.showTimeList.get(b);
          int j = i;
          if (deviceTimeModel.timeOnOff) {
            j = i;
            if (deviceTimeModel.repeat.charAt(paramInt) == '1') {
              List<Time> list = Time.timeDecomposition(deviceTimeModel.hourOn * 3600 + deviceTimeModel.minuteOn * 60, deviceTimeModel.hourOff * 3600 + deviceTimeModel.minuteOff * 60);
              for (j = 0; j < b; j++) {
                DeviceTimeModel deviceTimeModel1 = aromaModel.showTimeList.get(j);
                if (deviceTimeModel1.timeOnOff && deviceTimeModel1.repeat.charAt(paramInt) == '1') {
                  List<Time> list1 = Time.timeDecomposition(deviceTimeModel1.hourOn * 3600 + deviceTimeModel1.minuteOn * 60, deviceTimeModel1.hourOff * 3600 + deviceTimeModel1.minuteOff * 60);
                  for (byte b1 = 0; b1 < 2; b1++)
                    removeRepeatTime(list.get(b1), list1.get(b1)); 
                } 
              } 
              Iterator<Time> iterator = list.iterator();
              for (j = 0; iterator.hasNext(); j += time.end - time.start)
                Time time = iterator.next(); 
              if (deviceTimeModel.customGrade) {
                j = j * deviceTimeModel.customWork / (deviceTimeModel.customWork + deviceTimeModel.customStop);
              } else {
                GradeModel gradeModel = deviceInfoModel.gradeModelList.get(deviceTimeModel.grade - 1);
                j = j * gradeModel.work / (gradeModel.work + gradeModel.pause);
              } 
              j = i + j;
            } 
          } 
          b++;
        } 
        arrayOfFloat[paramInt] = i / 3600.0F;
        f += arrayOfFloat[paramInt];
        paramInt++;
      } 
      if (f > 0.0F) {
        paramInt = 6 - Calendar.getInstance().get(7) - 1;
        float f1 = aromaModel.fogAmount * f;
        float f2 = aromaModel.remainder - aromaModel.fogAmount * arrayOfFloat[paramInt];
        if (f2 > 0.0F) {
          int i = (int)(f2 / f1);
          aromaModel.day += i * 7;
          float f3 = i;
          aromaModel.time = f * f3;
          f = f2 - f3 * f1;
          while (f > 0.0F) {
            aromaModel.day++;
            i = paramInt - 1;
            paramInt = i;
            if (i < 0)
              paramInt = 6; 
            f -= aromaModel.fogAmount * arrayOfFloat[paramInt];
            aromaModel.time += arrayOfFloat[paramInt];
          } 
        } 
      } 
    } 
    if ((BluetoothManager.getInstance()).oilCalculate != null)
      (BluetoothManager.getInstance()).oilCalculate.oilCalculate(null); 
  }
  
  public static void fogCalculate(int paramInt1, int paramInt2) {
    AromaModel aromaModel = (DeviceInfoModel.getInstance()).aromaModelList.get(paramInt1);
    if (aromaModel.oldOilAmount > 0 && aromaModel.oldOilAmount > paramInt2) {
      paramInt1 = aromaModel.oldOilAmount - aromaModel.remainder;
      if (paramInt1 > 0) {
        float f = paramInt1 / aromaModel.fogAmount;
        aromaModel.fogAmount = (aromaModel.oldOilAmount - paramInt2) / f;
      } 
    } 
    aromaModel.oldOilAmount = aromaModel.remainder;
    aromaModel.remainder = paramInt2;
  }
  
  private static void removeRepeatTime(Time paramTime1, Time paramTime2) {
    if (paramTime1.start < paramTime2.start) {
      if (paramTime1.end > paramTime2.start && paramTime1.end <= paramTime2.end) {
        paramTime1.end = paramTime2.start;
      } else if (paramTime1.end > paramTime2.end) {
        paramTime1.end -= paramTime2.end - paramTime2.start;
      } 
    } else if (paramTime1.start > paramTime2.start && paramTime1.start < paramTime2.end) {
      if (paramTime1.end >= paramTime2.end) {
        paramTime1.start = paramTime2.end;
      } else {
        paramTime1.start = 0;
        paramTime1.end = 0;
      } 
    } else if (paramTime1.start == paramTime2.start && paramTime1.end == paramTime2.end) {
      paramTime1.start = 0;
      paramTime1.end = 0;
    } 
  }
  
  private static class Time {
    public int end;
    
    public int start;
    
    private static List<Time> timeDecomposition(int param1Int1, int param1Int2) {
      ArrayList<Time> arrayList = new ArrayList();
      for (byte b = 0; b < 2; b++)
        arrayList.add(new Time()); 
      if (param1Int1 < param1Int2) {
        ((Time)arrayList.get(0)).start = param1Int1;
        ((Time)arrayList.get(0)).end = param1Int2;
      } else if (param1Int1 > param1Int2) {
        ((Time)arrayList.get(0)).start = 0;
        ((Time)arrayList.get(0)).end = param1Int2;
        ((Time)arrayList.get(1)).start = param1Int1;
        ((Time)arrayList.get(1)).end = 86400;
      } else {
        ((Time)arrayList.get(0)).start = 0;
        ((Time)arrayList.get(0)).end = 86400;
      } 
      return arrayList;
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\Data\CalculateModel.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */