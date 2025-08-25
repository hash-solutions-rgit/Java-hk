package com.google.android.material.textfield;

class CustomEndIconDelegate extends EndIconDelegate {
  CustomEndIconDelegate(TextInputLayout paramTextInputLayout) {
    super(paramTextInputLayout);
  }
  
  void initialize() {
    this.textInputLayout.setEndIconOnClickListener(null);
    this.textInputLayout.setEndIconOnLongClickListener(null);
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\com\google\android\material\textfield\CustomEndIconDelegate.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */