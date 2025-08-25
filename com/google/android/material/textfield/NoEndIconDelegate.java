package com.google.android.material.textfield;

import android.graphics.drawable.Drawable;

class NoEndIconDelegate extends EndIconDelegate {
  NoEndIconDelegate(TextInputLayout paramTextInputLayout) {
    super(paramTextInputLayout);
  }
  
  void initialize() {
    this.textInputLayout.setEndIconOnClickListener(null);
    this.textInputLayout.setEndIconDrawable((Drawable)null);
    this.textInputLayout.setEndIconContentDescription((CharSequence)null);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\textfield\NoEndIconDelegate.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */