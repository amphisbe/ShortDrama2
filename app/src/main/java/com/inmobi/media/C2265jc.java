package com.inmobi.media;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.jc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2265jc extends WebViewRenderProcessClient {
    public final InterfaceC2513z5 a;
    public final C2329nc b;

    public final void onRenderProcessResponsive(WebView view, WebViewRenderProcess webViewRenderProcess) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("RenderViewRenderProcessClient", "onRenderProcessResponsive " + view + ' ' + webViewRenderProcess);
        }
        C2329nc c2329nc = this.b;
        if (c2329nc != null) {
            Map mapA = c2329nc.a();
            mapA.put("creativeId", c2329nc.a.f);
            int i = c2329nc.e + 1;
            c2329nc.e = i;
            mapA.put("count", Integer.valueOf(i));
            String strA = c2329nc.a("RenderProcessResponsive");
            Pd pd = Pd.a;
            Pd.b(strA, mapA, Td.a);
        }
    }

    public final void onRenderProcessUnresponsive(WebView view, WebViewRenderProcess webViewRenderProcess) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("RenderViewRenderProcessClient", "onRenderProcessUnresponsive " + view + ' ' + webViewRenderProcess);
        }
        C2329nc c2329nc = this.b;
        if (c2329nc != null) {
            Map mapA = c2329nc.a();
            mapA.put("creativeId", c2329nc.a.f);
            int i = c2329nc.d + 1;
            c2329nc.d = i;
            mapA.put("count", Integer.valueOf(i));
            String strA = c2329nc.a("RenderProcessUnResponsive");
            Pd pd = Pd.a;
            Pd.b(strA, mapA, Td.a);
        }
    }

    public C2265jc(InterfaceC2513z5 interfaceC2513z5, C2329nc c2329nc) {
        this.a = interfaceC2513z5;
        this.b = c2329nc;
    }
}
