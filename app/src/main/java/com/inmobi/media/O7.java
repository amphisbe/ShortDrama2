package com.inmobi.media;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class O7 implements ef {
    public final /* synthetic */ T7 a;

    public O7(T7 t7) {
        this.a = t7;
    }

    @Override // com.inmobi.media.ef
    public final void a(View view, boolean z) {
        C2123b1 c2123b1;
        Intrinsics.checkNotNullParameter(view, "view");
        T7 t7 = this.a;
        if (z) {
            t7.p();
            return;
        }
        D8 d8H = t7.h();
        if (d8H == null || (c2123b1 = d8H.l) == null) {
            return;
        }
        c2123b1.a();
    }
}
