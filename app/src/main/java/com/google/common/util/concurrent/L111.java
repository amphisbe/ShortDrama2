package com.google.common.util.concurrent;

import com.google.common.util.concurrent.ILL;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: renamed from: com.google.common.util.concurrent.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class L111 extends ILL.IL1Iii implements RunnableFuture {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public volatile iIlLiL f7164ill;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.L11丨丨丨1$IL1Iii */
    public final class IL1Iii extends iIlLiL {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Callable f7165L11;

        public IL1Iii(Callable callable) {
            this.f7165L11 = (Callable) p016IiL.LlLI1.m416llL1ii(callable);
        }

        @Override // com.google.common.util.concurrent.iIlLiL
        public void IL1Iii(Throwable th) {
            L111.this.setException(th);
        }

        @Override // com.google.common.util.concurrent.iIlLiL
        public void ILil(Object obj) {
            L111.this.set(obj);
        }

        @Override // com.google.common.util.concurrent.iIlLiL
        public Object Ilil() {
            return this.f7165L11.call();
        }

        @Override // com.google.common.util.concurrent.iIlLiL
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final boolean mo6405IL() {
            return L111.this.isDone();
        }

        @Override // com.google.common.util.concurrent.iIlLiL
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public String mo6406lLi1LL() {
            return this.f7165L11.toString();
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static L111 m6404ILl(Runnable runnable, Object obj) {
        return new L111(Executors.callable(runnable, obj));
    }

    public static L111 Lil(Callable callable) {
        return new L111(callable);
    }

    @Override // com.google.common.util.concurrent.IL1Iii
    public String pendingToString() {
        iIlLiL iillil = this.f7164ill;
        if (iillil == null) {
            return super.pendingToString();
        }
        return "task=[" + iillil + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        iIlLiL iillil = this.f7164ill;
        if (iillil != null) {
            iillil.run();
        }
        this.f7164ill = null;
    }

    public L111(Callable callable) {
        this.f7164ill = new IL1Iii(callable);
    }

    @Override // com.google.common.util.concurrent.IL1Iii
    public void afterDone() {
        iIlLiL iillil;
        super.afterDone();
        if (wasInterrupted() && (iillil = this.f7164ill) != null) {
            iillil.I1I();
        }
        this.f7164ill = null;
    }
}
