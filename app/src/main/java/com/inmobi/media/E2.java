package com.inmobi.media;

import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class E2 extends FutureTask implements Comparable {
    public volatile Ta a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E2(Runnable runnable, Ta priority) {
        super(runnable, null);
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.a = priority;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        E2 other = (E2) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(this.a.a, other.a.a);
    }
}
