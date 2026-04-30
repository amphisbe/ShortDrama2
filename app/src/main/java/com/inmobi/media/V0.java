package com.inmobi.media;

import androidx.annotation.VisibleForTesting;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class V0 {
    public final String a;
    public String b;
    public Boolean c;

    @Nullable
    public final String a() {
        return this.b;
    }

    public final void a(@Nullable String str) {
        this.b = str;
    }

    public final String b() {
        return this.a;
    }

    @Nullable
    public final Boolean c() {
        return this.c;
    }

    public V0() {
        String simpleName = V0.class.getSimpleName();
        this.a = simpleName;
        Intrinsics.checkNotNull(simpleName);
    }

    @VisibleForTesting(otherwise = 4)
    public final void a(boolean z) {
        Intrinsics.checkNotNull(this.a);
        this.c = Boolean.valueOf(z);
    }
}
