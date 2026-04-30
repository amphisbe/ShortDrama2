package com.inmobi.media;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.a5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2110a5 implements Ba {
    public final /* synthetic */ C2127b5 a;

    public C2110a5(C2127b5 c2127b5) {
        this.a = c2127b5;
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
