package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC2021liIi;
import com.google.common.util.concurrent.IL1Iii;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.common.util.concurrent.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class iILLL1 extends IL1Iii.ILL {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final ILil f7182L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final I11li1 f7183LlIl = new I11li1(iILLL1.class);

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public volatile Set f7184ill = null;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public volatile int f7185;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.iI丨LLL1$I1I */
    public static final class I1I extends ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater f26731IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final AtomicIntegerFieldUpdater f26732ILil;

        public I1I(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
            super();
            this.f26731IL1Iii = atomicReferenceFieldUpdater;
            this.f26732ILil = atomicIntegerFieldUpdater;
        }

        @Override // com.google.common.util.concurrent.iILLL1.ILil
        public void IL1Iii(iILLL1 iilll1, Set set, Set set2) {
            androidx.concurrent.futures.IL1Iii.IL1Iii(this.f26731IL1Iii, iilll1, set, set2);
        }

        @Override // com.google.common.util.concurrent.iILLL1.ILil
        public int ILil(iILLL1 iilll1) {
            return this.f26732ILil.decrementAndGet(iilll1);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.iI丨LLL1$ILil */
    public static abstract class ILil {
        public ILil() {
        }

        public abstract void IL1Iii(iILLL1 iilll1, Set set, Set set2);

        public abstract int ILil(iILLL1 iilll1);
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.iI丨LLL1$I丨L, reason: invalid class name */
    public static final class IL extends ILil {
        public IL() {
            super();
        }

        @Override // com.google.common.util.concurrent.iILLL1.ILil
        public void IL1Iii(iILLL1 iilll1, Set set, Set set2) {
            synchronized (iilll1) {
                try {
                    if (iilll1.f7184ill == set) {
                        iilll1.f7184ill = set2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.iILLL1.ILil
        public int ILil(iILLL1 iilll1) {
            int iLlLI1;
            synchronized (iilll1) {
                iLlLI1 = iILLL1.LlLI1(iilll1);
            }
            return iLlLI1;
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m6416lIlii() {
        this.f7184ill = null;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public abstract void mo6417llL1ii(Set set);

    static {
        ILil il2;
        Throwable th = null;
        byte b = 0;
        try {
            il2 = new I1I(AtomicReferenceFieldUpdater.newUpdater(iILLL1.class, Set.class, "il丨l丨"), AtomicIntegerFieldUpdater.newUpdater(iILLL1.class, "丨丨丨丨"));
        } catch (Throwable th2) {
            il2 = new IL();
            th = th2;
        }
        f7182L11 = il2;
        if (th != null) {
            f7183LlIl.IL1Iii().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }

    public static /* synthetic */ int LlLI1(iILLL1 iilll1) {
        int i = iilll1.f7185 - 1;
        iilll1.f7185 = i;
        return i;
    }

    public final int iIi1() {
        return f7182L11.ILil(this);
    }

    public final Set iIlLiL() {
        Set set = this.f7184ill;
        if (set != null) {
            return set;
        }
        Set setM6229lLi1LL = AbstractC2021liIi.m6229lLi1LL();
        mo6417llL1ii(setM6229lLi1LL);
        f7182L11.IL1Iii(this, null, setM6229lLi1LL);
        Set set2 = this.f7184ill;
        Objects.requireNonNull(set2);
        return set2;
    }

    public iILLL1(int i) {
        this.f7185 = i;
    }
}
