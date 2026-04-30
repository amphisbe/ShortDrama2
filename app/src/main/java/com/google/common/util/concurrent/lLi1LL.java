package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.liIlil;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.common.util.concurrent.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class lLi1LL extends iILLL1 {

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final I11li1 f7187iI1iI = new I11li1(lLi1LL.class);

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ImmutableCollection f7188IIiI;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final boolean f26733LLL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final boolean f7189lliiI1;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.l丨Li1LL$IL1Iii */
    public enum IL1Iii {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    /* JADX INFO: renamed from: L丨lLLL */
    public abstract void mo6411LlLLL();

    public abstract void llliI(int i, Object obj);

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m6423LLlI1(int i, lL lLVar) {
        try {
            if (lLVar.isCancelled()) {
                this.f7188IIiI = null;
                cancel(false);
            } else {
                m6421l(i, lLVar);
            }
            m64241(null);
        } catch (Throwable th) {
            m64241(null);
            throw th;
        }
    }

    public static boolean I11L(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static void m6418L111(Throwable th) {
        f7187iI1iI.IL1Iii().log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
    }

    public final void LL1IL() {
        Objects.requireNonNull(this.f7188IIiI);
        if (this.f7188IIiI.isEmpty()) {
            mo6411LlLLL();
            return;
        }
        if (!this.f7189lliiI1) {
            final ImmutableCollection immutableCollection = this.f26733LLL ? this.f7188IIiI : null;
            Runnable runnable = new Runnable() { // from class: com.google.common.util.concurrent.I丨L
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7162ill.m64241(immutableCollection);
                }
            };
            liIlil it = this.f7188IIiI.iterator();
            while (it.hasNext()) {
                lL lLVar = (lL) it.next();
                if (lLVar.isDone()) {
                    m64241(immutableCollection);
                } else {
                    lLVar.addListener(runnable, l.IL1Iii());
                }
            }
            return;
        }
        liIlil it2 = this.f7188IIiI.iterator();
        final int i = 0;
        while (it2.hasNext()) {
            final lL lLVar2 = (lL) it2.next();
            int i2 = i + 1;
            if (lLVar2.isDone()) {
                m6423LLlI1(i, lLVar2);
            } else {
                lLVar2.addListener(new Runnable() { // from class: com.google.common.util.concurrent.I1I
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f7153ill.m6423LLlI1(i, lLVar2);
                    }
                }, l.IL1Iii());
            }
            i = i2;
        }
    }

    @Override // com.google.common.util.concurrent.IL1Iii
    public final String pendingToString() {
        ImmutableCollection immutableCollection = this.f7188IIiI;
        if (immutableCollection == null) {
            return super.pendingToString();
        }
        return "futures=" + immutableCollection;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m6422(ImmutableCollection immutableCollection) {
        if (immutableCollection != null) {
            liIlil it = immutableCollection.iterator();
            int i = 0;
            while (it.hasNext()) {
                Future future = (Future) it.next();
                if (!future.isCancelled()) {
                    m6421l(i, future);
                }
                i++;
            }
        }
        m6416lIlii();
        mo6411LlLLL();
        llI(IL1Iii.ALL_INPUT_FUTURES_PROCESSED);
    }

    public lLi1LL(ImmutableCollection immutableCollection, boolean z, boolean z2) {
        super(immutableCollection.size());
        this.f7188IIiI = (ImmutableCollection) p016IiL.LlLI1.m416llL1ii(immutableCollection);
        this.f7189lliiI1 = z;
        this.f26733LLL = z2;
    }

    @Override // com.google.common.util.concurrent.IL1Iii
    public final void afterDone() {
        boolean z;
        super.afterDone();
        ImmutableCollection immutableCollection = this.f7188IIiI;
        llI(IL1Iii.OUTPUT_FUTURE_DONE);
        boolean zIsCancelled = isCancelled();
        if (immutableCollection != null) {
            z = true;
        } else {
            z = false;
        }
        if (zIsCancelled & z) {
            boolean zWasInterrupted = wasInterrupted();
            liIlil it = immutableCollection.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zWasInterrupted);
            }
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m6420lIII(Throwable th) {
        p016IiL.LlLI1.m416llL1ii(th);
        if (this.f7189lliiI1 && !setException(th) && I11L(iIlLiL(), th)) {
            m6418L111(th);
        } else if (th instanceof Error) {
            m6418L111(th);
        }
    }

    public void llI(IL1Iii iL1Iii) {
        p016IiL.LlLI1.m416llL1ii(iL1Iii);
        this.f7188IIiI = null;
    }

    @Override // com.google.common.util.concurrent.iILLL1
    /* JADX INFO: renamed from: ll丨L1ii */
    public final void mo6417llL1ii(Set set) {
        p016IiL.LlLI1.m416llL1ii(set);
        if (!isCancelled()) {
            Throwable thTryInternalFastPathGetFailure = tryInternalFastPathGetFailure();
            Objects.requireNonNull(thTryInternalFastPathGetFailure);
            I11L(set, thTryInternalFastPathGetFailure);
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m6421l(int i, Future future) {
        try {
            llliI(i, AbstractC2057LLlI1.IL1Iii(future));
        } catch (ExecutionException e) {
            m6420lIII(e.getCause());
        } catch (Throwable th) {
            m6420lIII(th);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m64241(ImmutableCollection immutableCollection) {
        boolean z;
        int iIIi1 = iIi1();
        if (iIIi1 >= 0) {
            z = true;
        } else {
            z = false;
        }
        p016IiL.LlLI1.I11L(z, "Less than 0 remaining futures");
        if (iIIi1 == 0) {
            m6422(immutableCollection);
        }
    }
}
