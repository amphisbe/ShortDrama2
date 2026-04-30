package com.inmobi.media;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class E3 implements Ba {
    public final /* synthetic */ F3 a;

    public E3(F3 f3) {
        this.a = f3;
    }

    @Override // com.inmobi.media.Ba
    public final void a(Da result) {
        Intrinsics.checkNotNullParameter(result, "result");
        WeakReference weakReference = (WeakReference) this.a.b.get(result.a.h);
        La la = weakReference != null ? (La) weakReference.get() : null;
        if (Ga.a(result)) {
            this.a.b(result, la);
        } else {
            this.a.a(result, la);
        }
    }
}
