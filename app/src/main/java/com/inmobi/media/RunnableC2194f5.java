package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.f5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class RunnableC2194f5 implements Runnable {
    public final String a;
    public final ArrayList b;
    public final WeakReference c;

    public RunnableC2194f5(C2210g5 impressionTracker) {
        Intrinsics.checkNotNullParameter(impressionTracker, "impressionTracker");
        this.a = RunnableC2194f5.class.getSimpleName();
        this.b = new ArrayList();
        this.c = new WeakReference(impressionTracker);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intrinsics.checkNotNull(this.a);
        C2210g5 c2210g5 = (C2210g5) this.c.get();
        if (c2210g5 != null) {
            for (Map.Entry entry : c2210g5.b.entrySet()) {
                View view = (View) entry.getKey();
                C2178e5 c2178e5 = (C2178e5) entry.getValue();
                Intrinsics.checkNotNull(this.a);
                Objects.toString(c2178e5);
                if (SystemClock.uptimeMillis() - c2178e5.d >= c2178e5.c) {
                    Intrinsics.checkNotNull(this.a);
                    c2210g5.h.a(view, c2178e5.a);
                    this.b.add(view);
                }
            }
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                c2210g5.a((View) it.next());
            }
            this.b.clear();
            if (c2210g5.b.isEmpty() || c2210g5.e.hasMessages(0)) {
                return;
            }
            c2210g5.e.postDelayed(c2210g5.f, c2210g5.g);
        }
    }
}
