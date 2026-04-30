package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.C2249ic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ic, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2249ic {
    public GestureDetectorOnGestureListenerC2185ec a;
    public final long b;

    public final void a() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: i丨l.丨IL丨lLl
            @Override // java.lang.Runnable
            public final void run() {
                C2249ic.a(this.f16478ill);
            }
        }, this.b);
    }

    public C2249ic(GestureDetectorOnGestureListenerC2185ec view, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = j;
    }

    public static final void a(C2249ic this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this$0.a;
        if (gestureDetectorOnGestureListenerC2185ec != null) {
            gestureDetectorOnGestureListenerC2185ec.g();
        }
        this$0.a = null;
    }
}
