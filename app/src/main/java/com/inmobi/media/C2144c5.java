package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.c5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2144c5 implements hf {
    public final /* synthetic */ C2210g5 a;

    public C2144c5(C2210g5 c2210g5) {
        this.a = c2210g5;
    }

    @Override // com.inmobi.media.hf
    public final void a(ArrayList visibleViews, ArrayList invisibleViews) {
        Intrinsics.checkNotNullParameter(visibleViews, "visibleViews");
        Intrinsics.checkNotNullParameter(invisibleViews, "invisibleViews");
        Intrinsics.checkNotNullExpressionValue(this.a.d, "access$getTAG$p(...)");
        Objects.toString(visibleViews);
        Objects.toString(invisibleViews);
        Iterator it = visibleViews.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            C2178e5 c2178e5 = (C2178e5) this.a.a.get(view);
            if (c2178e5 == null) {
                this.a.a(view);
            } else {
                C2178e5 c2178e52 = (C2178e5) this.a.b.get(view);
                if (!Intrinsics.areEqual(c2178e5.a, c2178e52 != null ? c2178e52.a : null)) {
                    c2178e5.d = SystemClock.uptimeMillis();
                    this.a.b.put(view, c2178e5);
                }
            }
        }
        Iterator it2 = invisibleViews.iterator();
        while (it2.hasNext()) {
            this.a.b.remove((View) it2.next());
        }
        C2210g5 c2210g5 = this.a;
        if (c2210g5.e.hasMessages(0)) {
            return;
        }
        c2210g5.e.postDelayed(c2210g5.f, c2210g5.g);
    }
}
