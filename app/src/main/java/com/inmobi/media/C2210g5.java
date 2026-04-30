package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.g5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2210g5 {
    public final WeakHashMap a;
    public final WeakHashMap b;
    public final lf c;
    public final String d;
    public final Handler e;
    public final RunnableC2194f5 f;
    public final long g;
    public final InterfaceC2161d5 h;

    public final void a(View view, Object token, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(token, "token");
        C2178e5 c2178e5 = (C2178e5) this.a.get(view);
        if (Intrinsics.areEqual(c2178e5 != null ? c2178e5.a : null, token)) {
            return;
        }
        a(view);
        this.a.put(view, new C2178e5(token, i, i2));
        this.c.a(view, token, i);
    }

    public C2210g5(AdConfig.ViewabilityConfig viewabilityConfig, lf visibilityTracker, InterfaceC2161d5 listener) {
        Intrinsics.checkNotNullParameter(viewabilityConfig, "viewabilityConfig");
        Intrinsics.checkNotNullParameter(visibilityTracker, "visibilityTracker");
        Intrinsics.checkNotNullParameter(listener, "listener");
        WeakHashMap weakHashMap = new WeakHashMap();
        WeakHashMap weakHashMap2 = new WeakHashMap();
        Handler handler = new Handler(Looper.getMainLooper());
        this.a = weakHashMap;
        this.b = weakHashMap2;
        this.c = visibilityTracker;
        this.d = C2210g5.class.getSimpleName();
        this.g = viewabilityConfig.getImpressionPollIntervalMillis();
        C2144c5 c2144c5 = new C2144c5(this);
        InterfaceC2513z5 interfaceC2513z5 = visibilityTracker.e;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("VisibilityTracker", "setVisibilityTrackerListener logger");
        }
        visibilityTracker.j = c2144c5;
        this.e = handler;
        this.f = new RunnableC2194f5(this);
        this.h = listener;
    }

    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a.remove(view);
        this.b.remove(view);
        this.c.a(view);
    }
}
