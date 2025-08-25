package com.IAA360.ChengHao.Device.View;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.IAA360.ChengHao.BlueVersion.Bluetooth.BluetoothManager;
import com.IAA360.ChengHao.CustomView.EditAmountView;
import com.IAA360.ChengHao.Device.Data.AromaModel;
import com.IAA360.ChengHao.Device.Data.CalculateModel;
import com.IAA360.ChengHao.Device.Data.WifiDataModel;
import com.IAA360.ChengHao.Other.Global;
import java.util.List;

public class CalibrateDialog extends AlertDialog {
  private final AromaModel aromaModel;
  
  public OnClickListener listener;
  
  public CalibrateDialog(Context paramContext, AromaModel paramAromaModel) {
    super(paramContext);
    this.aromaModel = paramAromaModel;
  }
  
  protected void onCreate(Bundle paramBundle) {
    setContentView(2131427401);
    TextView textView = (TextView)findViewById(2131231289);
    final EditAmountView oilAmount = (EditAmountView)findViewById(2131231116);
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append(this.aromaModel.oldOilAmount);
    stringBuilder.append("ml");
    textView.setText(stringBuilder.toString());
    editAmountView.setAmount(String.valueOf(this.aromaModel.remainder));
    editAmountView.maxValueLimit(this.aromaModel.total);
    findViewById(2131230829).setOnClickListener(new View.OnClickListener() {
          final CalibrateDialog this$0;
          
          final EditAmountView val$oilAmount;
          
          public void onClick(View param1View) {
            if (!oilAmount.getAmount().isEmpty() && Integer.parseInt(oilAmount.getAmount()) != CalibrateDialog.this.aromaModel.remainder) {
              CalculateModel.fogCalculate(CalibrateDialog.this.aromaModel.index - 1, Integer.parseInt(oilAmount.getAmount()));
              CalculateModel.dayCalculate(CalibrateDialog.this.aromaModel.index - 1);
              if ((Global.getInstance()).version == 1) {
                (new Thread(new Runnable() {
                      final CalibrateDialog.null this$1;
                      
                      final List val$list;
                      
                      public void run() {
                        try {
                          for (byte[] arrayOfByte : list) {
                            BluetoothManager.getInstance().writeData(arrayOfByte);
                            Thread.sleep(200L);
                          } 
                        } catch (InterruptedException interruptedException) {
                          interruptedException.printStackTrace();
                        } 
                      }
                    })).start();
              } else {
                WifiDataModel.writeWifiData("a~J");
              } 
            } 
            CalibrateDialog.this.dismiss();
            if (CalibrateDialog.this.listener != null)
              CalibrateDialog.this.listener.clickListener(); 
          }
        });
  }
  
  public static interface OnClickListener {
    void clickListener();
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\Device\View\CalibrateDialog.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */