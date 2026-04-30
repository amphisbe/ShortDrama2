package com.inmobi.media;

import android.content.Context;
import com.safedk.android.internal.partials.InMobiNetworkBridge;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class vf {
    public final N9 a;
    public final C2367q2 b;
    public uf c;

    public vf(N9 mNetworkRequest, C2367q2 mWebViewClient) {
        Intrinsics.checkNotNullParameter(mNetworkRequest, "mNetworkRequest");
        Intrinsics.checkNotNullParameter(mWebViewClient, "mWebViewClient");
        this.a = mNetworkRequest;
        this.b = mWebViewClient;
    }

    public final void a() {
        try {
            Context contextD = Uc.d();
            if (contextD != null) {
                uf ufVar = new uf(contextD);
                ufVar.setWebViewClient(this.b);
                ufVar.getSettings().setJavaScriptEnabled(true);
                ufVar.getSettings().setCacheMode(2);
                this.c = ufVar;
            }
            uf ufVar2 = this.c;
            if (ufVar2 != null) {
                String strD = this.a.d();
                N9 n9 = this.a;
                boolean z = T9.a;
                T9.a(n9.i);
                InMobiNetworkBridge.webviewLoadUrl(ufVar2, strD, n9.i);
            }
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("vf", "TAG");
        }
    }
}
