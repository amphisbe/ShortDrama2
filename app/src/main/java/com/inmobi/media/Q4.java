package com.inmobi.media;

import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Q4 implements InterfaceC2161d5 {
    public final /* synthetic */ S4 a;

    public Q4(S4 s4) {
        this.a = s4;
    }

    @Override // com.inmobi.media.InterfaceC2161d5
    public final void a(View view, Object obj) {
        if (view instanceof GestureDetectorOnGestureListenerC2185ec) {
            InterfaceC2513z5 interfaceC2513z5 = this.a.f;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("HtmlAdTracker", "fireImpression");
            }
            ((GestureDetectorOnGestureListenerC2185ec) view).m();
        }
    }
}
