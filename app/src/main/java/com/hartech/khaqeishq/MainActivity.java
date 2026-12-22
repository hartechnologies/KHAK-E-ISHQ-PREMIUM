package com.hartech.khaqeishq;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.view.View;
import android.graphics.Color;

public class MainActivity extends Activity {
    private WebView reader;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(23, 19, 15));
        getWindow().setNavigationBarColor(Color.rgb(23, 19, 15));
        getWindow().getDecorView().setSystemUiVisibility(0);

        reader = new WebView(this);
        reader.setBackgroundColor(Color.rgb(21, 18, 15));
        reader.setLayerType(View.LAYER_TYPE_HARDWARE, null);
        WebSettings settings = reader.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        // Allow the local HTML app to read its bundled novel.json asset.
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setAllowContentAccess(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setLoadsImagesAutomatically(true);
        settings.setBlockNetworkLoads(true);
        settings.setDefaultTextEncodingName("UTF-8");
        reader.setWebViewClient(new WebViewClient());
        reader.setWebChromeClient(new WebChromeClient());
        setContentView(reader);
        reader.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onBackPressed() {
        if (reader != null) {
            reader.evaluateJavascript(
                "(function(){var r=document.getElementById('readerScreen');if(r&&r.classList.contains('active')){document.getElementById('readerBack').click();return 'handled';}return 'exit';})()",
                value -> { if (!"\"handled\"".equals(value)) finish(); }
            );
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (reader != null) {
            reader.loadUrl("about:blank");
            reader.clearHistory();
            reader.removeAllViews();
            reader.destroy();
            reader = null;
        }
        super.onDestroy();
    }
}