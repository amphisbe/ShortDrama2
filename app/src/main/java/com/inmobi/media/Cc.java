package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Cc {
    public final String a;
    public final String b;

    public Cc(String sourceId, String renderViewId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(renderViewId, "renderViewId");
        this.a = sourceId;
        this.b = renderViewId;
    }
}
