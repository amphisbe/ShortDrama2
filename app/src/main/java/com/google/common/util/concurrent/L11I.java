package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableCollection;
import com.google.common.util.concurrent.lLi1LL;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: com.google.common.util.concurrent.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class L11I extends lLi1LL {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public ILil f7171I1L11L;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.L丨1丨1丨I$IL1Iii */
    public final class IL1Iii extends ILil {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final Callable f7172IIiI;

        public IL1Iii(Callable callable, Executor executor) {
            super(executor);
            this.f7172IIiI = (Callable) p016IiL.LlLI1.m416llL1ii(callable);
        }

        @Override // com.google.common.util.concurrent.iIlLiL
        public Object Ilil() {
            return this.f7172IIiI.call();
        }

        @Override // com.google.common.util.concurrent.L11I.ILil
        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void mo6412L11I(Object obj) {
            L11I.this.set(obj);
        }

        @Override // com.google.common.util.concurrent.iIlLiL
        /* JADX INFO: renamed from: l丨Li1LL */
        public String mo6406lLi1LL() {
            return this.f7172IIiI.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.L丨1丨1丨I$ILil */
    public abstract class ILil extends iIlLiL {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Executor f7174L11;

        /* JADX INFO: renamed from: L丨1丨1丨I */
        public abstract void mo6412L11I(Object obj);

        public ILil(Executor executor) {
            this.f7174L11 = (Executor) p016IiL.LlLI1.m416llL1ii(executor);
        }

        @Override // com.google.common.util.concurrent.iIlLiL
        public final void IL1Iii(Throwable th) {
            L11I.this.f7171I1L11L = null;
            if (th instanceof ExecutionException) {
                L11I.this.setException(((ExecutionException) th).getCause());
            } else if (th instanceof CancellationException) {
                L11I.this.cancel(false);
            } else {
                L11I.this.setException(th);
            }
        }

        @Override // com.google.common.util.concurrent.iIlLiL
        public final void ILil(Object obj) {
            L11I.this.f7171I1L11L = null;
            mo6412L11I(obj);
        }

        @Override // com.google.common.util.concurrent.iIlLiL
        /* JADX INFO: renamed from: I丨L */
        public final boolean mo6405IL() {
            return L11I.this.isDone();
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final void m6413IiL() {
            try {
                this.f7174L11.execute(this);
            } catch (RejectedExecutionException e) {
                L11I.this.setException(e);
            }
        }
    }

    public L11I(ImmutableCollection immutableCollection, boolean z, Executor executor, Callable callable) {
        super(immutableCollection, z, false);
        this.f7171I1L11L = new IL1Iii(callable, executor);
        LL1IL();
    }

    @Override // com.google.common.util.concurrent.lLi1LL
    public void llliI(int i, Object obj) {
    }

    @Override // com.google.common.util.concurrent.lLi1LL
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void mo6411LlLLL() {
        ILil iLil = this.f7171I1L11L;
        if (iLil != null) {
            iLil.m6413IiL();
        }
    }

    @Override // com.google.common.util.concurrent.IL1Iii
    public void interruptTask() {
        ILil iLil = this.f7171I1L11L;
        if (iLil != null) {
            iLil.I1I();
        }
    }

    @Override // com.google.common.util.concurrent.lLi1LL
    public void llI(lLi1LL.IL1Iii iL1Iii) {
        super.llI(iL1Iii);
        if (iL1Iii == lLi1LL.IL1Iii.OUTPUT_FUTURE_DONE) {
            this.f7171I1L11L = null;
        }
    }
}
