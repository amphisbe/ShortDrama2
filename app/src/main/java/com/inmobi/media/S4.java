package com.inmobi.media;

import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class S4 {
    public static final P4 k = new P4();
    public final byte a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final InterfaceC2513z5 f;
    public C2210g5 g;
    public X4 h;
    public final LinkedHashMap i = new LinkedHashMap();
    public final Q4 j = new Q4(this);

    public final void a(View view) {
        C2210g5 c2210g5;
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("HtmlAdTracker", "stopTrackingForImpression");
        }
        if (Intrinsics.areEqual(this.b, "video") || Intrinsics.areEqual(this.b, "audio") || (c2210g5 = this.g) == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(view, "view");
        c2210g5.a.remove(view);
        c2210g5.b.remove(view);
        c2210g5.c.a(view);
        if (c2210g5.a.isEmpty()) {
            InterfaceC2513z5 interfaceC2513z52 = this.f;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).a("HtmlAdTracker", "Impression tracker is free, removing it");
            }
            C2210g5 c2210g52 = this.g;
            if (c2210g52 != null) {
                c2210g52.a.clear();
                c2210g52.b.clear();
                c2210g52.c.a();
                c2210g52.e.removeMessages(0);
                c2210g52.c.b();
            }
            this.g = null;
        }
    }

    public final void b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("HtmlAdTracker", "stopTrackingForVisibility");
        }
        X4 x4 = this.h;
        if (x4 != null) {
            x4.a(view);
            if (x4.a.isEmpty()) {
                InterfaceC2513z5 interfaceC2513z52 = this.f;
                if (interfaceC2513z52 != null) {
                    ((A5) interfaceC2513z52).a("HtmlAdTracker", "Visibility tracker is free, removing it");
                }
                X4 x42 = this.h;
                if (x42 != null) {
                    x42.b();
                }
                this.h = null;
            }
        }
        this.i.remove(view);
    }

    public S4(byte b, String str, int i, int i2, int i3, InterfaceC2513z5 interfaceC2513z5) {
        this.a = b;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = interfaceC2513z5;
    }

    public final void a(View view, View token, ef listener, AdConfig.ViewabilityConfig config, boolean z) {
        int companionVisibilityMinPercentageViewed;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("HtmlAdTracker", "startTrackingForVisibility");
        }
        X4 x4 = this.h;
        if (x4 == null) {
            if (z) {
                x4 = new D2(config, this.f);
            } else {
                x4 = new X4(config, (byte) 1, this.f);
            }
            this.h = x4;
        }
        R4 r4 = new R4(this);
        InterfaceC2513z5 interfaceC2513z52 = x4.e;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).c("VisibilityTracker", "setVisibilityTrackerListener logger");
        }
        x4.j = r4;
        this.i.put(view, listener);
        if (z) {
            companionVisibilityMinPercentageViewed = config.getCompanionVisibilityMinPercentageViewed();
        } else {
            companionVisibilityMinPercentageViewed = this.e;
        }
        x4.a(view, token, companionVisibilityMinPercentageViewed);
    }
}
