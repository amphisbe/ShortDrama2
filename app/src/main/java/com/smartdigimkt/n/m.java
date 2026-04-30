package com.smartdigimkt.n;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class m extends com.smartdigimkt.u4.b {
    public static final String g = "WindVaneWebViewClient";
    public static final int h = 0;
    public static final int i = 1;
    public static final String j = "mmusdk_cache";
    public static final String k = "1";
    public static boolean l = true;
    protected String d;
    private int e;
    private com.smartdigimkt.u4.c f;

    public m() {
        this.d = null;
        this.e = 0;
    }

    public static String a(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line + IOUtils.LINE_SEPARATOR_UNIX);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return sb.toString();
    }

    public void b(com.smartdigimkt.u4.c cVar) {
        this.f = cVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.d = str;
        com.smartdigimkt.u4.c cVar = this.f;
        if (cVar != null) {
            cVar.onPageStarted(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse webResourceResponseA = a(str);
        if (webResourceResponseA != null) {
            return webResourceResponseA;
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public m(int i2) {
        this.d = null;
        this.e = i2;
    }

    private WebResourceResponse a(String str) {
        Bitmap bitmapC;
        try {
            if (TextUtils.isEmpty(str) || !com.smartdigimkt.v4.d.e(str) || (bitmapC = com.smartdigimkt.f0.b.a(com.smartdigimkt.u.a.f().d()).c(str)) == null || bitmapC.isRecycled()) {
                return null;
            }
            return new WebResourceResponse(com.smartdigimkt.v4.d.b(str), com.smartdigimkt.b0.a.R1, com.smartdigimkt.f0.a.a(bitmapC));
        } catch (Throwable unused) {
            return null;
        }
    }
}
