package com.inmobi.media;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Y8 implements ef {
    public final /* synthetic */ C2114a9 a;

    public Y8(C2114a9 c2114a9) {
        this.a = c2114a9;
    }

    @Override // com.inmobi.media.ef
    public final void a(View view, boolean z) {
        C2123b1 c2123b1;
        Intrinsics.checkNotNullParameter(view, "view");
        C2114a9 c2114a9 = this.a;
        if (z) {
            c2114a9.p();
        } else {
            D8 d8H = c2114a9.h();
            if (d8H != null && (c2123b1 = d8H.l) != null) {
                c2123b1.a();
            }
        }
        this.a.a(view, z);
    }
}
