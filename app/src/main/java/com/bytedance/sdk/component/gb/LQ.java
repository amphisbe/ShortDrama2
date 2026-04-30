package com.bytedance.sdk.component.gb;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.gb.Is;
import java.util.LinkedHashSet;
import java.util.Set;
import org.greenrobot.osgi.framework.BundlePermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LQ {
    boolean Czi;
    pn LQ;
    boolean Ofk;
    Is.gb YM;
    boolean cHk;
    WebView gb;
    Ofk gq;
    Db id;
    Context jK;
    boolean kf;
    gb pFY;
    boolean pn;
    String ax = "IESJSBridge";
    String Is = BundlePermission.HOST;
    final Set<String> Rct = new LinkedHashSet();
    final Set<String> Db = new LinkedHashSet();

    public LQ(WebView webView) {
        this.gb = webView;
    }

    public LQ gb(gb gbVar) {
        this.pFY = gbVar;
        return this;
    }

    public LQ pFY(boolean z) {
        this.Czi = z;
        return this;
    }

    private void ax() {
        if ((this.gb == null && !this.pn && this.pFY == null) || ((TextUtils.isEmpty(this.ax) && this.gb != null) || this.gq == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
    }

    public LQ gb(String str) {
        this.ax = str;
        return this;
    }

    public ZMn pFY() {
        ax();
        return new ZMn(this);
    }

    public LQ gb(Rct rct) {
        this.gq = Ofk.gb(rct);
        return this;
    }

    public LQ gb(boolean z) {
        this.cHk = z;
        return this;
    }

    public LQ gb() {
        this.kf = true;
        return this;
    }

    public LQ() {
    }
}
