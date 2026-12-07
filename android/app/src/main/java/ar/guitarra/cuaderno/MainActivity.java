package ar.guitarra.cuaderno;

import android.content.Intent;
import android.os.Bundle;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    private String sharedText = null;

    /** Puente mínimo: la página pide el texto compartido con AndroidShare.take(). */
    private class ShareBridge {
        @JavascriptInterface
        public String take() {
            String t = sharedText;
            sharedText = null;
            return t == null ? "" : t;
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Para practicar sin que se apague la pantalla.
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        WebView wv = getBridge().getWebView();
        wv.addJavascriptInterface(new ShareBridge(), "AndroidShare");
        readIntent(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        readIntent(intent);
        final WebView wv = getBridge().getWebView();
        wv.post(() -> wv.evaluateJavascript("window.__onShare && window.__onShare()", null));
    }

    private void readIntent(Intent i) {
        if (i != null && Intent.ACTION_SEND.equals(i.getAction())) {
            String t = i.getStringExtra(Intent.EXTRA_TEXT);
            if (t != null && !t.isEmpty()) sharedText = t;
        }
    }
}
