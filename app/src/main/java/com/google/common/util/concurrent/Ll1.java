package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC2015iLl;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.common.util.concurrent.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class Ll1 extends AbstractC2015iLl implements Future {
    public abstract Future IL1Iii();

    @Override // java.util.concurrent.Future
    public Object get() {
        return IL1Iii().get();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return IL1Iii().get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return IL1Iii().cancel(z);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return IL1Iii().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return IL1Iii().isDone();
    }
}
