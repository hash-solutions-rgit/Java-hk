package com.IAA360.ChengHao.WifiVersion.Dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import com.IAA360.ChengHao.CustomView.EditViewLayout;

public class EditGroupDialog extends AlertDialog {
  public EditText editText;
  
  public TextView titleText;
  
  public EditGroupDialog(Context paramContext) {
    super(paramContext);
  }
  
  protected void onCreate(Bundle paramBundle) {
    setContentView(2131427402);
    this.titleText = (TextView)findViewById(2131231294);
    EditText editText = ((EditViewLayout)findViewById(2131230928)).editText;
    this.editText = editText;
    editText.setTextAlignment(4);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\IAA360\ChengHao\WifiVersion\Dialog\EditGroupDialog.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */