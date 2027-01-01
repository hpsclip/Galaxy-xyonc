package com.galaxy.xyonc;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  getWindow().setStatusBarColor(android.graphics.Color.rgb(7,9,24));
  getWindow().setNavigationBarColor(android.graphics.Color.rgb(7,9,24));
  WebView view = new WebView(this);
  view.setBackgroundColor(android.graphics.Color.rgb(7,9,24));
  WebSettings settings = view.getSettings();
  settings.setJavaScriptEnabled(true);
  settings.setDomStorageEnabled(false);
  view.setWebViewClient(new WebViewClient());
  setContentView(view);
  view.loadUrl("file:///android_asset/index.html");
 }
}