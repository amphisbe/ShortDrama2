package p143l1IIi1;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p048LIl.ILL;
import p143l1IIi1.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f30911I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final boolean f30912IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Executor f30913ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public llL1ii.IL1Iii f30914Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ReferenceQueue f16764IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public volatile boolean f16765lLi1LL;

    /* JADX INFO: renamed from: l1IIi1丨.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class ThreadFactoryC1084IL1Iii implements ThreadFactory {

        /* JADX INFO: renamed from: l1IIi1丨.IL1Iii$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class RunnableC1085IL1Iii implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Runnable f16766ill;

            public RunnableC1085IL1Iii(Runnable runnable) {
                this.f16766ill = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f16766ill.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC1085IL1Iii(runnable), "glide-active-resources");
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IL1Iii.this.ILil();
        }
    }

    public IL1Iii(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC1084IL1Iii()));
    }

    public void I1I(I1I i1i) {
        lL lLVar;
        synchronized (this) {
            this.f30911I1I.remove(i1i.f30916IL1Iii);
            if (i1i.f30917ILil && (lLVar = i1i.f30915I1I) != null) {
                this.f30914Ilil.IL1Iii(i1i.f30916IL1Iii, new llL1ii(lLVar, true, false, i1i.f30916IL1Iii, this.f30914Ilil));
            }
        }
    }

    public synchronized void IL1Iii(p266.ILil iLil, llL1ii lll1ii) {
        I1I i1i = (I1I) this.f30911I1I.put(iLil, new I1I(iLil, lll1ii, this.f16764IL, this.f30912IL1Iii));
        if (i1i != null) {
            i1i.IL1Iii();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized llL1ii Ilil(p266.ILil iLil) {
        I1I i1i = (I1I) this.f30911I1I.get(iLil);
        if (i1i == null) {
            return null;
        }
        llL1ii lll1ii = (llL1ii) i1i.get();
        if (lll1ii == null) {
            I1I(i1i);
        }
        return lll1ii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized void m12782IL(p266.ILil iLil) {
        I1I i1i = (I1I) this.f30911I1I.remove(iLil);
        if (i1i != null) {
            i1i.IL1Iii();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m12783lLi1LL(llL1ii.IL1Iii iL1Iii) {
        synchronized (iL1Iii) {
            synchronized (this) {
                this.f30914Ilil = iL1Iii;
            }
        }
    }

    public static final class I1I extends WeakReference {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public lL f30915I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final p266.ILil f30916IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final boolean f30917ILil;

        public void IL1Iii() {
            this.f30915I1I = null;
            clear();
        }

        public I1I(p266.ILil iLil, llL1ii lll1ii, ReferenceQueue referenceQueue, boolean z) {
            lL lLVar;
            super(lll1ii, referenceQueue);
            this.f30916IL1Iii = (p266.ILil) ILL.m2054IL(iLil);
            if (lll1ii.m12837IL() && z) {
                lLVar = (lL) ILL.m2054IL(lll1ii.I1I());
            } else {
                lLVar = null;
            }
            this.f30915I1I = lLVar;
            this.f30917ILil = lll1ii.m12837IL();
        }
    }

    public void ILil() {
        while (!this.f16765lLi1LL) {
            try {
                I1I((I1I) this.f16764IL.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public IL1Iii(boolean z, Executor executor) {
        this.f30911I1I = new HashMap();
        this.f16764IL = new ReferenceQueue();
        this.f30912IL1Iii = z;
        this.f30913ILil = executor;
        executor.execute(new ILil());
    }
}
