package com.example.webselect;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.ViewGroup;
import android.view.KeyEvent;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

public class MainActivity extends Activity {

    private WebView webView;

    private final String HOME_URL =
            "http://192.168.1.120:901/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // =========================================
        // MAIN LAYOUT
        // =========================================

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setBackgroundColor(Color.WHITE);

        // =========================================
        // TOOLBAR
        // =========================================

        LinearLayout toolbar = new LinearLayout(this);
        toolbar.setOrientation(LinearLayout.HORIZONTAL);
        toolbar.setGravity(Gravity.CENTER_VERTICAL);
        toolbar.setBackgroundColor(Color.WHITE);

        Button back = new Button(this);
        back.setText("‹");

        Button forward = new Button(this);
        forward.setText("›");

        Button refresh = new Button(this);
        refresh.setText("⟳");

        Button home = new Button(this);
        home.setText("⌂");

        Button select = new Button(this);
        select.setText("SELECT");

        toolbar.addView(
                back,
                new LinearLayout.LayoutParams(
                        55,
                        55
                )
        );

        toolbar.addView(
                forward,
                new LinearLayout.LayoutParams(
                        55,
                        55
                )
        );

        toolbar.addView(
                refresh,
                new LinearLayout.LayoutParams(
                        65,
                        55
                )
        );

        toolbar.addView(
                home,
                new LinearLayout.LayoutParams(
                        55,
                        55
                )
        );

        toolbar.addView(
                select,
                new LinearLayout.LayoutParams(
                        140,
                        55
                )
        );

        main.addView(
                toolbar,
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        60
                )
        );

        // =========================================
        // WEBVIEW CONTAINER
        // =========================================

        FrameLayout container = new FrameLayout(this);

        webView = new WebView(this);

        WebSettings settings =
                webView.getSettings();

        // =========================================
        // JAVASCRIPT
        // =========================================

        settings.setJavaScriptEnabled(true);

        // =========================================
        // WEB APP STORAGE
        // =========================================

        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);

        // =========================================
        // FILE / CONTENT ACCESS
        // =========================================

        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);

        // =========================================
        // JAVASCRIPT WINDOWS
        // =========================================

        settings.setJavaScriptCanOpenWindowsAutomatically(
                true
        );

        settings.setSupportMultipleWindows(
                false
        );

        // =========================================
        // DESKTOP VIEW
        // =========================================

        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);

        // =========================================
        // DESKTOP CHROME USER AGENT
        // =========================================

        settings.setUserAgentString(
                "Mozilla/5.0 (X11; Linux x86_64) " +
                "AppleWebKit/537.36 (KHTML, like Gecko) " +
                "Chrome/137.0.0.0 Safari/537.36"
        );

        // =========================================
        // ZOOM
        // =========================================

        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(true);

        // =========================================
        // MIXED HTTP / HTTPS CONTENT
        // =========================================

        if (android.os.Build.VERSION.SDK_INT >= 21) {

            settings.setMixedContentMode(
                    WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
            );
        }

        // =========================================
        // COOKIES
        // =========================================

        CookieManager cookies =
                CookieManager.getInstance();

        cookies.setAcceptCookie(true);

        cookies.setAcceptThirdPartyCookies(
                webView,
                true
        );

        // =========================================
        // WEBVIEW CLIENT
        // =========================================

        webView.setWebViewClient(
                new WebViewClient()
        );

        container.addView(
                webView,
                new FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                )
        );

        // =========================================
        // LOADING SCREEN
        // =========================================

        FrameLayout loading =
                new FrameLayout(this);

        loading.setBackgroundColor(
                Color.WHITE
        );

        ProgressBar progress =
                new ProgressBar(this);

        FrameLayout.LayoutParams progressParams =
                new FrameLayout.LayoutParams(
                        80,
                        80
                );

        progressParams.gravity =
                Gravity.CENTER;

        loading.addView(
                progress,
                progressParams
        );

        TextView loadingText =
                new TextView(this);

        loadingText.setText(
                "Loading WebSelect..."
        );

        loadingText.setTextSize(18);

        loadingText.setTextColor(
                Color.DKGRAY
        );

        FrameLayout.LayoutParams textParams =
                new FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        textParams.gravity =
                Gravity.CENTER;

        textParams.topMargin = 100;

        loading.addView(
                loadingText,
                textParams
        );

        container.addView(
                loading,
                new FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                )
        );

        // =========================================
        // ADD WEBVIEW TO MAIN LAYOUT
        // =========================================

        main.addView(
                container,
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        0,
                        1
                )
        );

        setContentView(main);

        // =========================================
        // PAGE FINISHED
        // =========================================

        webView.setWebViewClient(
                new WebViewClient() {

                    @Override
                    public void onPageFinished(
                            WebView view,
                            String url
                    ) {

                        loading.setVisibility(
                                android.view.View.GONE
                        );
                    }
                }
        );

        // =========================================
        // BACK BUTTON
        // =========================================

        back.setOnClickListener(v -> {

            if (webView.canGoBack()) {

                webView.goBack();
            }
        });

        // =========================================
        // FORWARD BUTTON
        // =========================================

        forward.setOnClickListener(v -> {

            if (webView.canGoForward()) {

                webView.goForward();
            }
        });

        // =========================================
        // REFRESH BUTTON
        // =========================================

        refresh.setOnClickListener(v -> {

            loading.setVisibility(
                    android.view.View.VISIBLE
            );

            loadingText.setText(
                    "Refreshing..."
            );

            webView.reload();
        });

        // =========================================
        // HOME BUTTON
        // =========================================

        home.setOnClickListener(v -> {

            loading.setVisibility(
                    android.view.View.VISIBLE
            );

            loadingText.setText(
                    "Loading WebSelect..."
            );

            webView.loadUrl(
                    HOME_URL
            );
        });

        // =========================================
        // SELECT BUTTON
        // SEND ENTER KEY
        // =========================================

        select.setOnClickListener(v -> {

            webView.requestFocus();

            KeyEvent down =
                    new KeyEvent(
                            KeyEvent.ACTION_DOWN,
                            KeyEvent.KEYCODE_ENTER
                    );

            KeyEvent up =
                    new KeyEvent(
                            KeyEvent.ACTION_UP,
                            KeyEvent.KEYCODE_ENTER
                    );

            webView.dispatchKeyEvent(
                    down
            );

            webView.dispatchKeyEvent(
                    up
            );
        });

        // =========================================
        // DESKTOP INITIAL SCALE
        // =========================================

        webView.setInitialScale(67);

        // =========================================
        // LOAD WEBSITE
        // =========================================

        webView.loadUrl(
                HOME_URL
        );
    }

    // =========================================
    // ANDROID BACK BUTTON
    // =========================================

    @Override
    public void onBackPressed() {

        if (webView != null &&
                webView.canGoBack()) {

            webView.goBack();

        } else {

            super.onBackPressed();
        }
    }
}