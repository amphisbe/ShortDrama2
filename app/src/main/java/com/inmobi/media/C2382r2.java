package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.C2382r2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2382r2 {
    public final InterfaceC2414t2 a;
    public final InterfaceC2513z5 b;

    public final void a(final C2287l2 click) {
        Intrinsics.checkNotNullParameter(click, "click");
        click.i.set(false);
        final Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new Runnable() { // from class: i丨l.LL11丨1l
            @Override // java.lang.Runnable
            public final void run() {
                C2382r2.a(click, this, handler);
            }
        });
    }

    public C2382r2(InterfaceC2414t2 mEventHandler, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(mEventHandler, "mEventHandler");
        this.a = mEventHandler;
        this.b = interfaceC2513z5;
    }

    public static final void a(C2287l2 click, C2382r2 this$0, Handler handler) {
        Intrinsics.checkNotNullParameter(click, "$click");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(handler, "$handler");
        N9 n9 = new N9(click.b, this$0.b);
        n9.x = false;
        n9.t = false;
        n9.u = false;
        HashMap mapA = C2478x2.a(C2478x2.a, click);
        if (!mapA.isEmpty()) {
            n9.i.putAll(mapA);
        }
        new vf(n9, new C2367q2(click, this$0, handler)).a();
    }
}
