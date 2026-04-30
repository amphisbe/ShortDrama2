package com.google.common.util.concurrent;

import com.google.common.util.concurrent.IL1Iii;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class ILL extends llL1ii {

    public static abstract class IL1Iii extends ILL implements IL1Iii.InterfaceC2053il {
        @Override // com.google.common.util.concurrent.IL1Iii, java.util.concurrent.Future
        public final Object get() {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.IL1Iii, java.util.concurrent.Future
        public final Object get(long j, TimeUnit timeUnit) {
            return super.get(j, timeUnit);
        }

        @Override // com.google.common.util.concurrent.IL1Iii, com.google.common.util.concurrent.lL
        public final void addListener(Runnable runnable, Executor executor) {
            super.addListener(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.IL1Iii, java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            return super.cancel(z);
        }

        @Override // com.google.common.util.concurrent.IL1Iii, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.IL1Iii, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }
    }
}
