package com.smartdigimkt.expressad.video.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.smartdigimkt.c3.i;
import com.smartdigimkt.c3.j;
import com.smartdigimkt.expressad.foundation.webview.BrowserView;
import com.smartdigimkt.f3.c;
import com.smartdigimkt.k.b;
import com.smartdigimkt.n.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class AnythinkAlertWebview extends AnythinkH5EndCardView {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private String f29286i1;

    public class a extends b {
        public a() {
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            h.a().a(webView);
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (!AnythinkAlertWebview.this.B0) {
                AnythinkAlertWebview.this.B0 = true;
            }
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void readyState(WebView webView, int i) {
            super.readyState(webView, i);
            AnythinkAlertWebview anythinkAlertWebview = AnythinkAlertWebview.this;
            if (!anythinkAlertWebview.B0) {
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                anythinkAlertWebview.A0 = z;
            }
        }
    }

    public AnythinkAlertWebview(Context context) {
        super(context);
    }

    public AnythinkAlertWebview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.smartdigimkt.expressad.video.module.AnythinkH5EndCardView
    public RelativeLayout.LayoutParams getContentLayoutParams() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        return layoutParams;
    }

    @Override // com.smartdigimkt.expressad.video.module.AnythinkH5EndCardView
    public String getURL() {
        if (TextUtils.isEmpty(this.I0)) {
            return "";
        }
        String strD = c.b().a(com.smartdigimkt.u.a.f().a(), this.I0, false).d();
        this.f29286i1 = strD;
        return !TextUtils.isEmpty(strD) ? i.a().c(this.f29286i1) : "";
    }

    @Override // com.smartdigimkt.expressad.video.module.AnythinkH5EndCardView, com.smartdigimkt.x2.h
    public void webviewshow() {
        RelativeLayout relativeLayout = this.t0;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(0);
        }
        super.webviewshow();
    }

    @Override // com.smartdigimkt.expressad.video.module.AnythinkH5EndCardView, com.smartdigimkt.x2.f
    public void preLoadData(com.smartdigimkt.y2.b bVar) {
        String url = getURL();
        if (this.j0 && this.f0 != null && !TextUtils.isEmpty(url)) {
            BrowserView.DownloadListener downloadListener = new BrowserView.DownloadListener(this.f0);
            downloadListener.setTitle(this.f0.f());
            this.v0.setDownloadListener(downloadListener);
            this.v0.setCampaignId(this.f0.j());
            setCloseVisible(8);
            this.v0.setApiManagerJSFactory(bVar);
            this.v0.setWebViewListener(new a());
            setHtmlSource(j.b().a(url));
            this.A0 = false;
            if (TextUtils.isEmpty(this.z0)) {
                this.v0.loadUrl(url);
            } else {
                this.v0.loadDataWithBaseURL(url, this.z0, "text/html", "UTF-8", null);
            }
            this.v0.setBackgroundColor(0);
            setBackgroundColor(0);
            return;
        }
        com.smartdigimkt.t2.a aVar = this.i0;
        if (aVar != null) {
            aVar.a(101, "");
        }
    }
}
