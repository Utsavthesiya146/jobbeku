package com.jobbeku.app;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import androidx.activity.OnBackPressedCallback;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.BridgeActivity;
import com.getcapacitor.BridgeWebViewClient;

public class MainActivity extends BridgeActivity {

    private static final String CSS_BASE64 = "LyogMS4gU0hPVyBPTkxZICdERVNJR05FRCAmIERFVkVMT1BFRCBCWSBIT1NUSU5HIEJBQkEnIENSRURJVCBJTiBGT09URVIgKi8KZm9vdGVyLApmb290ZXIuYmctZGFyay50ZXh0LWxpZ2h0LnB0LTUgewogICAgZGlzcGxheTogYmxvY2sgIWltcG9ydGFudDsKICAgIGJhY2tncm91bmQ6IGxpbmVhci1ncmFkaWVudCgxODBkZWcsICMwNjAwN2EgMCUsICMwNDAwNGEgMTAwJSkgIWltcG9ydGFudDsKICAgIHBhZGRpbmc6IDE2cHggMTJweCA5NnB4IDEycHggIWltcG9ydGFudDsKICAgIG1hcmdpbjogMCAhaW1wb3J0YW50OwogICAgYm9yZGVyLXRvcDogMXB4IHNvbGlkIHJnYmEoMjU1LCAyNTUsIDI1NSwgMC4xMikgIWltcG9ydGFudDsKfQoKZm9vdGVyID4gLmNvbnRhaW5lciB7CiAgICBwYWRkaW5nOiAwICFpbXBvcnRhbnQ7CiAgICBtYXJnaW46IDAgYXV0byAhaW1wb3J0YW50OwogICAgbWF4LXdpZHRoOiAxMDAlICFpbXBvcnRhbnQ7Cn0KCmZvb3RlciA+IC5jb250YWluZXIgPiAqOm5vdCguamJ4LWNyZWRpdCkgewogICAgZGlzcGxheTogbm9uZSAhaW1wb3J0YW50Owp9Cgpmb290ZXIgLmpieC1jcmVkaXQgewogICAgZGlzcGxheTogZmxleCAhaW1wb3J0YW50OwogICAgYWxpZ24taXRlbXM6IGNlbnRlciAhaW1wb3J0YW50OwogICAganVzdGlmeS1jb250ZW50OiBjZW50ZXIgIWltcG9ydGFudDsKICAgIGdhcDogMTBweCAhaW1wb3J0YW50OwogICAgZmxleC13cmFwOiB3cmFwICFpbXBvcnRhbnQ7CiAgICBtYXJnaW46IDAgIWltcG9ydGFudDsKICAgIHBhZGRpbmc6IDRweCA4cHggIWltcG9ydGFudDsKICAgIGJvcmRlci10b3A6IG5vbmUgIWltcG9ydGFudDsKICAgIGZvbnQtc2l6ZTogMC44NXJlbSAhaW1wb3J0YW50OwogICAgZm9udC13ZWlnaHQ6IDYwMCAhaW1wb3J0YW50OwogICAgY29sb3I6ICNlOWVhZmYgIWltcG9ydGFudDsKfQoKZm9vdGVyIC5qYngtY3JlZGl0IGEgewogICAgZGlzcGxheTogaW5saW5lLWZsZXggIWltcG9ydGFudDsKICAgIGFsaWduLWl0ZW1zOiBjZW50ZXIgIWltcG9ydGFudDsKICAgIGJhY2tncm91bmQ6ICNmZmZmZmYgIWltcG9ydGFudDsKICAgIGJvcmRlci1yYWRpdXM6IDEwcHggIWltcG9ydGFudDsKICAgIHBhZGRpbmc6IDZweCAxMnB4ICFpbXBvcnRhbnQ7CiAgICBsaW5lLWhlaWdodDogMCAhaW1wb3J0YW50OwogICAgYm94LXNoYWRvdzogMCA0cHggMTJweCByZ2JhKDAsIDAsIDAsIDAuMikgIWltcG9ydGFudDsKfQoKZm9vdGVyIC5qYngtY3JlZGl0IGltZyB7CiAgICBoZWlnaHQ6IDI4cHggIWltcG9ydGFudDsKICAgIHdpZHRoOiBhdXRvICFpbXBvcnRhbnQ7CiAgICBvYmplY3QtZml0OiBjb250YWluICFpbXBvcnRhbnQ7Cn0KCmJvZHkgewogICAgcGFkZGluZy1ib3R0b206IDg1cHggIWltcG9ydGFudDsKfQoKYm9keTpoYXMoZm9vdGVyKSB7CiAgICBwYWRkaW5nLWJvdHRvbTogMCAhaW1wb3J0YW50Owp9CgovKiAyLiBNQUtFIEhFQURFUiBQUk9QRVIgQU5EIFBFUkZFQ1QgKi8KaGVhZGVyLmpiLXRvcGJhciwKLmpiLXRvcGJhciB7CiAgICBkaXNwbGF5OiBub25lICFpbXBvcnRhbnQ7Cn0KCi5qYi1uYXZiYXIgewogICAgcG9zaXRpb246IHN0aWNreSAhaW1wb3J0YW50OwogICAgdG9wOiAwICFpbXBvcnRhbnQ7CiAgICB6LWluZGV4OiAxMDQwICFpbXBvcnRhbnQ7CiAgICBiYWNrZ3JvdW5kOiAjZmZmZmZmICFpbXBvcnRhbnQ7CiAgICBib3JkZXItYm90dG9tOiAxLjVweCBzb2xpZCByZ2JhKDQsIDAsIDE0MCwgMC4wOCkgIWltcG9ydGFudDsKICAgIHBhZGRpbmc6IDZweCAxMnB4ICFpbXBvcnRhbnQ7CiAgICBib3gtc2hhZG93OiAwIDRweCAxOHB4IC04cHggcmdiYSg0LCAwLCAxNDAsIDAuMTUpICFpbXBvcnRhbnQ7Cn0KCi5qYi1uYXZiYXIgPiAuY29udGFpbmVyIHsKICAgIHBvc2l0aW9uOiByZWxhdGl2ZSAhaW1wb3J0YW50OwogICAgZGlzcGxheTogZmxleCAhaW1wb3J0YW50OwogICAgZmxleC1kaXJlY3Rpb246IHJvdyAhaW1wb3J0YW50OwogICAgYWxpZ24taXRlbXM6IGNlbnRlciAhaW1wb3J0YW50OwogICAganVzdGlmeS1jb250ZW50OiBzcGFjZS1iZXR3ZW4gIWltcG9ydGFudDsKICAgIGZsZXgtd3JhcDogbm93cmFwICFpbXBvcnRhbnQ7CiAgICBwYWRkaW5nOiAwICFpbXBvcnRhbnQ7CiAgICBnYXA6IDZweCAhaW1wb3J0YW50OwogICAgd2lkdGg6IDEwMCUgIWltcG9ydGFudDsKICAgIG1heC13aWR0aDogMTAwJSAhaW1wb3J0YW50Owp9CgouamItbmF2YmFyIC5qYi1icmFuZC1sb2dvIHsKICAgIGRpc3BsYXk6IGZsZXggIWltcG9ydGFudDsKICAgIGFsaWduLWl0ZW1zOiBjZW50ZXIgIWltcG9ydGFudDsKICAgIGZsZXgtc2hyaW5rOiAwICFpbXBvcnRhbnQ7CiAgICBtYXJnaW46IDAgIWltcG9ydGFudDsKfQoKLmpiLW5hdmJhciAubG9nby1ncmVlbiB7CiAgICBoZWlnaHQ6IDM2cHggIWltcG9ydGFudDsKICAgIHdpZHRoOiBhdXRvICFpbXBvcnRhbnQ7CiAgICBvYmplY3QtZml0OiBjb250YWluICFpbXBvcnRhbnQ7CiAgICBib3JkZXItcmFkaXVzOiA4cHggIWltcG9ydGFudDsKfQoKLmpieC1hdXRoLW1vYmlsZSB7CiAgICBkaXNwbGF5OiBmbGV4ICFpbXBvcnRhbnQ7CiAgICBhbGlnbi1pdGVtczogY2VudGVyICFpbXBvcnRhbnQ7CiAgICBnYXA6IDRweCAhaW1wb3J0YW50OwogICAgbWFyZ2luLWxlZnQ6IGF1dG8gIWltcG9ydGFudDsKICAgIG1hcmdpbi1yaWdodDogNHB4ICFpbXBvcnRhbnQ7CiAgICBmbGV4LXNocmluazogMSAhaW1wb3J0YW50Owp9CgouamJ4LWF1dGgtbW9iaWxlIC5qYngtYXV0aC1idG4gewogICAgZGlzcGxheTogaW5saW5lLWZsZXggIWltcG9ydGFudDsKICAgIGFsaWduLWl0ZW1zOiBjZW50ZXIgIWltcG9ydGFudDsKICAgIGp1c3RpZnktY29udGVudDogY2VudGVyICFpbXBvcnRhbnQ7CiAgICBtaW4taGVpZ2h0OiAzMnB4ICFpbXBvcnRhbnQ7CiAgICBoZWlnaHQ6IDMycHggIWltcG9ydGFudDsKICAgIHBhZGRpbmc6IDJweCA4cHggIWltcG9ydGFudDsKICAgIGJvcmRlci1yYWRpdXM6IDhweCAhaW1wb3J0YW50OwogICAgdGV4dC1kZWNvcmF0aW9uOiBub25lICFpbXBvcnRhbnQ7CiAgICB3aGl0ZS1zcGFjZTogbm93cmFwICFpbXBvcnRhbnQ7CiAgICBnYXA6IDNweCAhaW1wb3J0YW50Owp9CgouamJ4LWF1dGgtbW9iaWxlIC5qYngtYXV0aC1idG4gPiBpIHsKICAgIGRpc3BsYXk6IGlubGluZS1ibG9jayAhaW1wb3J0YW50OwogICAgZm9udC1zaXplOiAwLjgycmVtICFpbXBvcnRhbnQ7CiAgICB3aWR0aDogYXV0byAhaW1wb3J0YW50OwogICAgaGVpZ2h0OiBhdXRvICFpbXBvcnRhbnQ7CiAgICBiYWNrZ3JvdW5kOiBub25lICFpbXBvcnRhbnQ7CiAgICBib3gtc2hhZG93OiBub25lICFpbXBvcnRhbnQ7Cn0KCi5qYngtYXV0aC1tb2JpbGUgLmpieC1hdXRoLWJ0biBiIHsKICAgIGZvbnQtc2l6ZTogMC43MnJlbSAhaW1wb3J0YW50OwogICAgZm9udC13ZWlnaHQ6IDcwMCAhaW1wb3J0YW50OwogICAgbGluZS1oZWlnaHQ6IDEgIWltcG9ydGFudDsKfQoKLmpieC1hdXRoLW1vYmlsZSAuamJ4LWF1dGgtYnRuIHNtYWxsIHsKICAgIGRpc3BsYXk6IG5vbmUgIWltcG9ydGFudDsKfQoKLmpieC1hdXRoLW1vYmlsZSAuamJ4LWF1dGgtY2FuZGlkYXRlOjphZnRlciB7CiAgICBkaXNwbGF5OiBub25lICFpbXBvcnRhbnQ7Cn0KCi5qYi1uYXZiYXIgLm5hdmJhci10b2dnbGVyIHsKICAgIGRpc3BsYXk6IGZsZXggIWltcG9ydGFudDsKICAgIGFsaWduLWl0ZW1zOiBjZW50ZXIgIWltcG9ydGFudDsKICAgIGp1c3RpZnktY29udGVudDogY2VudGVyICFpbXBvcnRhbnQ7CiAgICBwYWRkaW5nOiA1cHggOHB4ICFpbXBvcnRhbnQ7CiAgICBtYXJnaW46IDAgIWltcG9ydGFudDsKICAgIGJvcmRlcjogbm9uZSAhaW1wb3J0YW50OwogICAgYmFja2dyb3VuZDogI2YxZjRmYiAhaW1wb3J0YW50OwogICAgYm9yZGVyLXJhZGl1czogOHB4ICFpbXBvcnRhbnQ7CiAgICBmbGV4LXNocmluazogMCAhaW1wb3J0YW50OwogICAgd2lkdGg6IDM2cHggIWltcG9ydGFudDsKICAgIGhlaWdodDogMzJweCAhaW1wb3J0YW50Owp9CgouamItbmF2YmFyIC5uYXZiYXItdG9nZ2xlcjpmb2N1cyB7CiAgICBib3gtc2hhZG93OiBub25lICFpbXBvcnRhbnQ7CiAgICBvdXRsaW5lOiBub25lICFpbXBvcnRhbnQ7Cn0KCi8qIDMuIFBFUkZFQ1QgTU9CSUxFIENPTExBUFNFIE1FTlUgKEZJWCBIT1JJWk9OVEFMIFNISUZUICYgT1ZFUkZMT1cpICovCi5qYi1uYXZiYXIgLm5hdmJhci1jb2xsYXBzZSB7CiAgICBwb3NpdGlvbjogYWJzb2x1dGUgIWltcG9ydGFudDsKICAgIHRvcDogY2FsYygxMDAlICsgNnB4KSAhaW1wb3J0YW50OwogICAgbGVmdDogOHB4ICFpbXBvcnRhbnQ7CiAgICByaWdodDogOHB4ICFpbXBvcnRhbnQ7CiAgICB3aWR0aDogY2FsYygxMDAlIC0gMTZweCkgIWltcG9ydGFudDsKICAgIG1heC13aWR0aDogY2FsYygxMDB2dyAtIDE2cHgpICFpbXBvcnRhbnQ7CiAgICBiYWNrZ3JvdW5kOiAjZmZmZmZmICFpbXBvcnRhbnQ7CiAgICBib3JkZXItcmFkaXVzOiAxNnB4ICFpbXBvcnRhbnQ7CiAgICBwYWRkaW5nOiAxNHB4ICFpbXBvcnRhbnQ7CiAgICBib3gtc2hhZG93OiAwIDE2cHggNDBweCAtNnB4IHJnYmEoNCwgMCwgMTQwLCAwLjMpICFpbXBvcnRhbnQ7CiAgICBib3JkZXI6IDEuNXB4IHNvbGlkIHJnYmEoNCwgMCwgMTQwLCAwLjEpICFpbXBvcnRhbnQ7CiAgICBtYXJnaW46IDAgIWltcG9ydGFudDsKICAgIHotaW5kZXg6IDk5OTkgIWltcG9ydGFudDsKICAgIG1heC1oZWlnaHQ6IGNhbGMoMTAwdmggLSAxMjBweCkgIWltcG9ydGFudDsKICAgIG92ZXJmbG93LXk6IGF1dG8gIWltcG9ydGFudDsKfQoKLmpiLW5hdmJhciAubmF2YmFyLWNvbGxhcHNlOm5vdCguc2hvdyk6bm90KC5jb2xsYXBzaW5nKSB7CiAgICBkaXNwbGF5OiBub25lICFpbXBvcnRhbnQ7Cn0KCi5qYi1uYXZiYXIgLm5hdmJhci1jb2xsYXBzZS5jb2xsYXBzaW5nIHsKICAgIGRpc3BsYXk6IGJsb2NrICFpbXBvcnRhbnQ7CiAgICB0cmFuc2l0aW9uOiBoZWlnaHQgMC4yNXMgZWFzZSAhaW1wb3J0YW50Owp9CgouamItbmF2YmFyIC5uYXZiYXItY29sbGFwc2Uuc2hvdyB7CiAgICBkaXNwbGF5OiBibG9jayAhaW1wb3J0YW50Owp9CgouamItbmF2YmFyIC5uYXZiYXItbmF2IHsKICAgIGRpc3BsYXk6IGZsZXggIWltcG9ydGFudDsKICAgIGZsZXgtZGlyZWN0aW9uOiBjb2x1bW4gIWltcG9ydGFudDsKICAgIHdpZHRoOiAxMDAlICFpbXBvcnRhbnQ7CiAgICBnYXA6IDNweCAhaW1wb3J0YW50OwogICAgbWFyZ2luLWJvdHRvbTogMTBweCAhaW1wb3J0YW50OwogICAgcGFkZGluZzogMCAhaW1wb3J0YW50Owp9CgouamItbmF2YmFyIC5uYXYtbGluayB7CiAgICBkaXNwbGF5OiBibG9jayAhaW1wb3J0YW50OwogICAgd2lkdGg6IDEwMCUgIWltcG9ydGFudDsKICAgIHBhZGRpbmc6IDhweCAxMnB4ICFpbXBvcnRhbnQ7CiAgICBmb250LXNpemU6IDAuOTJyZW0gIWltcG9ydGFudDsKICAgIGZvbnQtd2VpZ2h0OiA3MDAgIWltcG9ydGFudDsKICAgIGJvcmRlci1yYWRpdXM6IDEwcHggIWltcG9ydGFudDsKICAgIGNvbG9yOiAjMGExZjQ1ICFpbXBvcnRhbnQ7CiAgICB0ZXh0LWFsaWduOiBsZWZ0ICFpbXBvcnRhbnQ7Cn0KCi5qYi1uYXZiYXIgLm5hdi1saW5rOmhvdmVyLAouamItbmF2YmFyIC5uYXYtbGluay5hY3RpdmUgewogICAgYmFja2dyb3VuZDogI2VlZjJmZiAhaW1wb3J0YW50OwogICAgY29sb3I6ICMwNDAwOGMgIWltcG9ydGFudDsKfQoKLmpiLW5hdmJhciAuamJ4LWFjdGlvbnMgewogICAgZGlzcGxheTogZmxleCAhaW1wb3J0YW50OwogICAgZmxleC1kaXJlY3Rpb246IGNvbHVtbiAhaW1wb3J0YW50OwogICAgd2lkdGg6IDEwMCUgIWltcG9ydGFudDsKICAgIGdhcDogOHB4ICFpbXBvcnRhbnQ7CiAgICBtYXJnaW4tdG9wOiA2cHggIWltcG9ydGFudDsKICAgIGJvcmRlci10b3A6IDFweCBzb2xpZCByZ2JhKDQsIDAsIDE0MCwgMC4wOCkgIWltcG9ydGFudDsKICAgIHBhZGRpbmctdG9wOiAxMHB4ICFpbXBvcnRhbnQ7Cn0KCi5qYi1uYXZiYXIgLmpieC1tZW51LWxpbmtzIHsKICAgIGRpc3BsYXk6IGZsZXggIWltcG9ydGFudDsKICAgIGZsZXgtZGlyZWN0aW9uOiBjb2x1bW4gIWltcG9ydGFudDsKICAgIHdpZHRoOiAxMDAlICFpbXBvcnRhbnQ7CiAgICBnYXA6IDhweCAhaW1wb3J0YW50Owp9CgouamItbmF2YmFyIC5qYngtbWVudS1saW5rIHsKICAgIGRpc3BsYXk6IGZsZXggIWltcG9ydGFudDsKICAgIGFsaWduLWl0ZW1zOiBjZW50ZXIgIWltcG9ydGFudDsKICAgIHdpZHRoOiAxMDAlICFpbXBvcnRhbnQ7CiAgICBwYWRkaW5nOiA5cHggMTJweCAhaW1wb3J0YW50OwogICAgYm9yZGVyLXJhZGl1czogMTBweCAhaW1wb3J0YW50OwogICAgdGV4dC1kZWNvcmF0aW9uOiBub25lICFpbXBvcnRhbnQ7CiAgICBmb250LXdlaWdodDogNzAwICFpbXBvcnRhbnQ7CiAgICBmb250LXNpemU6IDAuODhyZW0gIWltcG9ydGFudDsKfQ==";

    private static final String INJECT_JS =
        "(function() {" +
        "   function applyStyles() {" +
        "       var style = document.getElementById('jobbeku-native-app-styles');" +
        "       if (!style) {" +
        "           style = document.createElement('style');" +
        "           style.id = 'jobbeku-native-app-styles';" +
        "           style.innerHTML = atob('" + CSS_BASE64 + "');" +
        "           (document.head || document.documentElement).appendChild(style);" +
        "       }" +
        "   }" +
        "   applyStyles();" +
        "   if (document.readyState === 'loading') {" +
        "       document.addEventListener('DOMContentLoaded', applyStyles);" +
        "   }" +
        "   if (!window.__jobbekuObs) {" +
        "       window.__jobbekuObs = new MutationObserver(applyStyles);" +
        "       window.__jobbekuObs.observe(document.documentElement, { childList: true, subtree: true });" +
        "   }" +
        "})();";

    private void injectStyles(WebView webView) {
        if (webView != null) {
            webView.post(() -> webView.evaluateJavascript(INJECT_JS, null));
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Configure Status Bar so it NEVER overlaps with webview/header
        Window window = getWindow();
        window.setStatusBarColor(Color.WHITE);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
        if (insetsController != null) {
            insetsController.setAppearanceLightStatusBars(true);
        }

        // Apply native insets on root content view
        View rootView = findViewById(android.R.id.content);
        if (rootView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(rootView, (view, windowInsets) -> {
                Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.statusBars());
                view.setPadding(0, insets.top, 0, 0);
                return windowInsets;
            });
        }

        // Enhanced hardware back button handling for web navigation
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                WebView webView = getBridge() != null ? getBridge().getWebView() : null;
                if (webView != null && webView.canGoBack()) {
                    webView.goBack();
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });

        // Setup custom BridgeWebViewClient to inject styles seamlessly
        if (getBridge() != null && getBridge().getWebView() != null) {
            WebView webView = getBridge().getWebView();
            getBridge().setWebViewClient(new BridgeWebViewClient(getBridge()) {
                @Override
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    super.onPageStarted(view, url, favicon);
                    injectStyles(view);
                }

                @Override
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    injectStyles(view);
                }

                @Override
                public void onPageCommitVisible(WebView view, String url) {
                    super.onPageCommitVisible(view, url);
                    injectStyles(view);
                }
            });
            injectStyles(webView);
        }
    }
}
