package com.google.common.util.concurrent;

import com.google.android.gms.internal.ads.i1;
import com.tapjoy.TJAdUnitConstants;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class IL1Iii extends lILIlI.IL1Iii implements lL {
    private static final ILil ATOMIC_HELPER;
    static final boolean GENERATE_CANCELLATION_CAUSES;
    private static final Object NULL;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    static final I11li1 log;
    private volatile lLi1LL listeners;
    private volatile Object value;
    private volatile lIiI waiters;

    public static final class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final I1I f26710I1I;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final I1I f7155IL;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final boolean f26711IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Throwable f26712ILil;

        static {
            if (IL1Iii.GENERATE_CANCELLATION_CAUSES) {
                f7155IL = null;
                f26710I1I = null;
            } else {
                f7155IL = new I1I(false, null);
                f26710I1I = new I1I(true, null);
            }
        }

        public I1I(boolean z, Throwable th) {
            this.f26711IL1Iii = z;
            this.f26712ILil = th;
        }
    }

    public static abstract class ILL extends IL1Iii implements InterfaceC2053il {
        @Override // com.google.common.util.concurrent.IL1Iii, java.util.concurrent.Future
        public Object get() {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.IL1Iii, java.util.concurrent.Future
        public final Object get(long j, TimeUnit timeUnit) {
            return super.get(j, timeUnit);
        }

        @Override // com.google.common.util.concurrent.IL1Iii, com.google.common.util.concurrent.lL
        public void addListener(Runnable runnable, Executor executor) {
            super.addListener(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.IL1Iii, java.util.concurrent.Future
        public boolean cancel(boolean z) {
            return super.cancel(z);
        }

        @Override // com.google.common.util.concurrent.IL1Iii, java.util.concurrent.Future
        public boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.IL1Iii, java.util.concurrent.Future
        public boolean isDone() {
            return super.isDone();
        }
    }

    public static abstract class ILil {
        public ILil() {
        }

        public abstract boolean I1I(IL1Iii iL1Iii, lIiI liii, lIiI liii2);

        public abstract boolean IL1Iii(IL1Iii iL1Iii, lLi1LL lli1ll, lLi1LL lli1ll2);

        public abstract boolean ILil(IL1Iii iL1Iii, Object obj, Object obj2);

        public abstract lIiI Ilil(IL1Iii iL1Iii, lIiI liii);

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public abstract lLi1LL mo6401IL(IL1Iii iL1Iii, lLi1LL lli1ll);

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public abstract void mo6402iILLL1(lIiI liii, Thread thread);

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public abstract void mo6403lLi1LL(lIiI liii, lIiI liii2);
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.IL1Iii$I丨L, reason: invalid class name */
    public static final class IL {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final IL f26713ILil = new IL(new C0424IL1Iii("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Throwable f26714IL1Iii;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.IL1Iii$I丨L$IL1Iii, reason: collision with other inner class name */
        public class C0424IL1Iii extends Throwable {
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }

            public C0424IL1Iii(String str) {
                super(str);
            }
        }

        public IL(Throwable th) {
            this.f26714IL1Iii = (Throwable) p016IiL.LlLI1.m416llL1ii(th);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.IL1Iii$I丨iL, reason: invalid class name */
    public static final class IiL implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final IL1Iii f7156ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final lL f7157;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7156ill.value != this) {
                return;
            }
            if (IL1Iii.ATOMIC_HELPER.ILil(this.f7156ill, this, IL1Iii.m6395il(this.f7157))) {
                IL1Iii.m6394iILLL1(this.f7156ill, false);
            }
        }

        public IiL(IL1Iii iL1Iii, lL lLVar) {
            this.f7156ill = iL1Iii;
            this.f7157 = lLVar;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.IL1Iii$Ll丨1, reason: invalid class name */
    public static final class Ll1 extends ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final long f26715I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final Unsafe f26716IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final long f26717ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final long f26718Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final long f7158IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static final long f7159lLi1LL;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.IL1Iii$Ll丨1$IL1Iii, reason: collision with other inner class name */
        public class C0425IL1Iii implements PrivilegedExceptionAction {
            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws IllegalAccessException {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        public Ll1() {
            super();
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (SecurityException unused) {
                    unsafe = (Unsafe) AccessController.doPrivileged(new C0425IL1Iii());
                }
                try {
                    f26715I1I = unsafe.objectFieldOffset(IL1Iii.class.getDeclaredField("waiters"));
                    f26717ILil = unsafe.objectFieldOffset(IL1Iii.class.getDeclaredField("listeners"));
                    f7158IL = unsafe.objectFieldOffset(IL1Iii.class.getDeclaredField("value"));
                    f26718Ilil = unsafe.objectFieldOffset(lIiI.class.getDeclaredField("IL1Iii"));
                    f7159lLi1LL = unsafe.objectFieldOffset(lIiI.class.getDeclaredField("ILil"));
                    f26716IL1Iii = unsafe;
                } catch (NoSuchFieldException e) {
                    throw new RuntimeException(e);
                }
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        public boolean I1I(IL1Iii iL1Iii, lIiI liii, lIiI liii2) {
            return i1.IL1Iii(f26716IL1Iii, iL1Iii, f26715I1I, liii, liii2);
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        public boolean IL1Iii(IL1Iii iL1Iii, lLi1LL lli1ll, lLi1LL lli1ll2) {
            return i1.IL1Iii(f26716IL1Iii, iL1Iii, f26717ILil, lli1ll, lli1ll2);
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        public boolean ILil(IL1Iii iL1Iii, Object obj, Object obj2) {
            return i1.IL1Iii(f26716IL1Iii, iL1Iii, f7158IL, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        /* JADX INFO: renamed from: iI丨LLL1 */
        public void mo6402iILLL1(lIiI liii, Thread thread) {
            f26716IL1Iii.putObject(liii, f26718Ilil, thread);
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        /* JADX INFO: renamed from: l丨Li1LL */
        public void mo6403lLi1LL(lIiI liii, lIiI liii2) {
            f26716IL1Iii.putObject(liii, f7159lLi1LL, liii2);
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        public lIiI Ilil(IL1Iii iL1Iii, lIiI liii) {
            lIiI liii2;
            do {
                liii2 = iL1Iii.waiters;
                if (liii == liii2) {
                    break;
                }
            } while (!I1I(iL1Iii, liii2, liii));
            return liii2;
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        /* JADX INFO: renamed from: I丨L */
        public lLi1LL mo6401IL(IL1Iii iL1Iii, lLi1LL lli1ll) {
            lLi1LL lli1ll2;
            do {
                lli1ll2 = iL1Iii.listeners;
                if (lli1ll == lli1ll2) {
                    break;
                }
            } while (!IL1Iii(iL1Iii, lli1ll2, lli1ll));
            return lli1ll2;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.IL1Iii$L丨1丨1丨I, reason: invalid class name */
    public static final class L11I extends ILil {
        public L11I() {
            super();
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        public boolean I1I(IL1Iii iL1Iii, lIiI liii, lIiI liii2) {
            synchronized (iL1Iii) {
                try {
                    if (iL1Iii.waiters != liii) {
                        return false;
                    }
                    iL1Iii.waiters = liii2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        public boolean IL1Iii(IL1Iii iL1Iii, lLi1LL lli1ll, lLi1LL lli1ll2) {
            synchronized (iL1Iii) {
                try {
                    if (iL1Iii.listeners != lli1ll) {
                        return false;
                    }
                    iL1Iii.listeners = lli1ll2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        public boolean ILil(IL1Iii iL1Iii, Object obj, Object obj2) {
            synchronized (iL1Iii) {
                try {
                    if (iL1Iii.value != obj) {
                        return false;
                    }
                    iL1Iii.value = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        public lIiI Ilil(IL1Iii iL1Iii, lIiI liii) {
            lIiI liii2;
            synchronized (iL1Iii) {
                try {
                    liii2 = iL1Iii.waiters;
                    if (liii2 != liii) {
                        iL1Iii.waiters = liii;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return liii2;
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        /* JADX INFO: renamed from: I丨L */
        public lLi1LL mo6401IL(IL1Iii iL1Iii, lLi1LL lli1ll) {
            lLi1LL lli1ll2;
            synchronized (iL1Iii) {
                try {
                    lli1ll2 = iL1Iii.listeners;
                    if (lli1ll2 != lli1ll) {
                        iL1Iii.listeners = lli1ll;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lli1ll2;
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        /* JADX INFO: renamed from: iI丨LLL1 */
        public void mo6402iILLL1(lIiI liii, Thread thread) {
            liii.f26724IL1Iii = thread;
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        /* JADX INFO: renamed from: l丨Li1LL */
        public void mo6403lLi1LL(lIiI liii, lIiI liii2) {
            liii.f26725ILil = liii2;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.IL1Iii$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 extends ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater f26719I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater f26720IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater f26721ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater f26722Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f7160IL;

        public iILLL1(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f26720IL1Iii = atomicReferenceFieldUpdater;
            this.f26721ILil = atomicReferenceFieldUpdater2;
            this.f26719I1I = atomicReferenceFieldUpdater3;
            this.f7160IL = atomicReferenceFieldUpdater4;
            this.f26722Ilil = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        public boolean I1I(IL1Iii iL1Iii, lIiI liii, lIiI liii2) {
            return androidx.concurrent.futures.IL1Iii.IL1Iii(this.f26719I1I, iL1Iii, liii, liii2);
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        public boolean IL1Iii(IL1Iii iL1Iii, lLi1LL lli1ll, lLi1LL lli1ll2) {
            return androidx.concurrent.futures.IL1Iii.IL1Iii(this.f7160IL, iL1Iii, lli1ll, lli1ll2);
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        public boolean ILil(IL1Iii iL1Iii, Object obj, Object obj2) {
            return androidx.concurrent.futures.IL1Iii.IL1Iii(this.f26722Ilil, iL1Iii, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        public lIiI Ilil(IL1Iii iL1Iii, lIiI liii) {
            return (lIiI) this.f26719I1I.getAndSet(iL1Iii, liii);
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        /* JADX INFO: renamed from: I丨L */
        public lLi1LL mo6401IL(IL1Iii iL1Iii, lLi1LL lli1ll) {
            return (lLi1LL) this.f7160IL.getAndSet(iL1Iii, lli1ll);
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        /* JADX INFO: renamed from: iI丨LLL1 */
        public void mo6402iILLL1(lIiI liii, Thread thread) {
            this.f26720IL1Iii.lazySet(liii, thread);
        }

        @Override // com.google.common.util.concurrent.IL1Iii.ILil
        /* JADX INFO: renamed from: l丨Li1LL */
        public void mo6403lLi1LL(lIiI liii, lIiI liii2) {
            this.f26721ILil.lazySet(liii, liii2);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.IL1Iii$lIi丨I, reason: invalid class name */
    public static final class lIiI {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final lIiI f26723I1I = new lIiI(false);

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public volatile Thread f26724IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public volatile lIiI f26725ILil;

        public lIiI(boolean z) {
        }

        public lIiI() {
            IL1Iii.ATOMIC_HELPER.mo6402iILLL1(this, Thread.currentThread());
        }

        public void ILil() {
            Thread thread = this.f26724IL1Iii;
            if (thread != null) {
                this.f26724IL1Iii = null;
                LockSupport.unpark(thread);
            }
        }

        public void IL1Iii(lIiI liii) {
            IL1Iii.ATOMIC_HELPER.mo6403lLi1LL(this, liii);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.IL1Iii$丨il, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC2053il extends lL {
    }

    private static Object ILL(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m6394iILLL1(IL1Iii iL1Iii, boolean z) {
        lLi1LL lli1ll = null;
        while (true) {
            iL1Iii.m6397Ll1();
            if (z) {
                iL1Iii.interruptTask();
                z = false;
            }
            iL1Iii.afterDone();
            lLi1LL lli1llM6400lLi1LL = iL1Iii.m6400lLi1LL(lli1ll);
            while (lli1llM6400lLi1LL != null) {
                lli1ll = lli1llM6400lLi1LL.f26726I1I;
                Runnable runnable = lli1llM6400lLi1LL.f26727IL1Iii;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof IiL) {
                    IiL iiL = (IiL) runnable2;
                    iL1Iii = iiL.f7156ill;
                    if (iL1Iii.value == iiL) {
                        if (ATOMIC_HELPER.ILil(iL1Iii, iiL, m6395il(iiL.f7157))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = lli1llM6400lLi1LL.f26728ILil;
                    Objects.requireNonNull(executor);
                    m6393IiL(runnable2, executor);
                }
                lli1llM6400lLi1LL = lli1ll;
            }
            return;
        }
    }

    public void afterDone() {
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if ((obj != null) && (!(obj instanceof IiL))) {
            return m6398L11I(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            lIiI liii = this.waiters;
            if (liii != lIiI.f26723I1I) {
                lIiI liii2 = new lIiI();
                do {
                    liii2.IL1Iii(liii);
                    if (ATOMIC_HELPER.I1I(this, liii, liii2)) {
                        do {
                            LlLLL.IL1Iii(this, nanos);
                            if (Thread.interrupted()) {
                                m6399lIiI(liii2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.value;
                            if ((obj2 != null) && (!(obj2 instanceof IiL))) {
                                return m6398L11I(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m6399lIiI(liii2);
                    } else {
                        liii = this.waiters;
                    }
                } while (liii != lIiI.f26723I1I);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return m6398L11I(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.value;
            if ((obj4 != null) && (!(obj4 instanceof IiL))) {
                return m6398L11I(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    public void interruptTask() {
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m6399lIiI(lIiI liii) {
        liii.f26724IL1Iii = null;
        while (true) {
            lIiI liii2 = this.waiters;
            if (liii2 == lIiI.f26723I1I) {
                return;
            }
            lIiI liii3 = null;
            while (liii2 != null) {
                lIiI liii4 = liii2.f26725ILil;
                if (liii2.f26724IL1Iii != null) {
                    liii3 = liii2;
                } else if (liii3 != null) {
                    liii3.f26725ILil = liii4;
                    if (liii3.f26724IL1Iii == null) {
                        break;
                    }
                } else if (!ATOMIC_HELPER.I1I(this, liii2, liii4)) {
                    break;
                }
                liii2 = liii4;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.common.util.concurrent.IL1Iii$IL1Iii] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    static {
        boolean z;
        Throwable th;
        ILil iilll1;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", TJAdUnitConstants.String.FALSE));
        } catch (SecurityException unused) {
            z = false;
        }
        GENERATE_CANCELLATION_CAUSES = z;
        log = new I11li1(IL1Iii.class);
        ?? r3 = 0;
        r3 = 0;
        try {
            iilll1 = new Ll1();
            th = null;
        } catch (Error | Exception e) {
            th = e;
            try {
                iilll1 = new iILLL1(AtomicReferenceFieldUpdater.newUpdater(lIiI.class, Thread.class, "IL1Iii"), AtomicReferenceFieldUpdater.newUpdater(lIiI.class, lIiI.class, "ILil"), AtomicReferenceFieldUpdater.newUpdater(IL1Iii.class, lIiI.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(IL1Iii.class, lLi1LL.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(IL1Iii.class, Object.class, "value"));
            } catch (Error | Exception e2) {
                L11I l11i = new L11I();
                r3 = e2;
                iilll1 = l11i;
            }
        }
        ATOMIC_HELPER = iilll1;
        if (r3 != 0) {
            I11li1 i11li1 = log;
            Logger loggerIL1Iii = i11li1.IL1Iii();
            Level level = Level.SEVERE;
            loggerIL1Iii.log(level, "UnsafeAtomicHelper is broken!", th);
            i11li1.IL1Iii().log(level, "SafeAtomicHelper is broken!", r3);
        }
        NULL = new Object();
    }

    public static CancellationException Ilil(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Object m6395il(lL lLVar) {
        Throwable thIL1Iii;
        if (lLVar instanceof InterfaceC2053il) {
            Object i1i = ((IL1Iii) lLVar).value;
            if (i1i instanceof I1I) {
                I1I i1i2 = (I1I) i1i;
                if (i1i2.f26711IL1Iii) {
                    i1i = i1i2.f26712ILil != null ? new I1I(false, i1i2.f26712ILil) : I1I.f7155IL;
                }
            }
            Objects.requireNonNull(i1i);
            return i1i;
        }
        if ((lLVar instanceof lILIlI.IL1Iii) && (thIL1Iii = lILIlI.ILil.IL1Iii((lILIlI.IL1Iii) lLVar)) != null) {
            return new IL(thIL1Iii);
        }
        boolean zIsCancelled = lLVar.isCancelled();
        if ((!GENERATE_CANCELLATION_CAUSES) && zIsCancelled) {
            I1I i1i3 = I1I.f7155IL;
            Objects.requireNonNull(i1i3);
            return i1i3;
        }
        try {
            Object objILL = ILL(lLVar);
            if (!zIsCancelled) {
                return objILL == null ? NULL : objILL;
            }
            return new I1I(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + lLVar));
        } catch (Error | Exception e) {
            return new IL(e);
        } catch (CancellationException e2) {
            if (zIsCancelled) {
                return new I1I(false, e2);
            }
            return new IL(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + lLVar, e2));
        } catch (ExecutionException e3) {
            if (!zIsCancelled) {
                return new IL(e3.getCause());
            }
            return new I1I(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + lLVar, e3));
        }
    }

    public final void I1I(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append(AbstractJsonLexerKt.NULL);
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    public final void IL1Iii(StringBuilder sb) {
        try {
            Object objILL = ILL(this);
            sb.append("SUCCESS, result=[");
            I1I(sb, objILL);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m6396IL(StringBuilder sb, Object obj) {
        try {
            if (obj == this) {
                sb.append("this future");
            } else {
                sb.append(obj);
            }
        } catch (Exception e) {
            e = e;
            sb.append("Exception thrown from implementation: ");
            sb.append(e.getClass());
        } catch (StackOverflowError e2) {
            e = e2;
            sb.append("Exception thrown from implementation: ");
            sb.append(e.getClass());
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m6397Ll1() {
        for (lIiI liiiIlil = ATOMIC_HELPER.Ilil(this, lIiI.f26723I1I); liiiIlil != null; liiiIlil = liiiIlil.f26725ILil) {
            liiiIlil.ILil();
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Object m6398L11I(Object obj) throws ExecutionException {
        if (obj instanceof I1I) {
            throw Ilil("Task was cancelled.", ((I1I) obj).f26712ILil);
        }
        if (obj instanceof IL) {
            throw new ExecutionException(((IL) obj).f26714IL1Iii);
        }
        return obj == NULL ? C1.ILil() : obj;
    }

    @Override // com.google.common.util.concurrent.lL
    public void addListener(Runnable runnable, Executor executor) {
        lLi1LL lli1ll;
        p016IiL.LlLI1.m415lIlii(runnable, "Runnable was null.");
        p016IiL.LlLI1.m415lIlii(executor, "Executor was null.");
        if (!isDone() && (lli1ll = this.listeners) != lLi1LL.f7161IL) {
            lLi1LL lli1ll2 = new lLi1LL(runnable, executor);
            do {
                lli1ll2.f26726I1I = lli1ll;
                if (ATOMIC_HELPER.IL1Iii(this, lli1ll, lli1ll2)) {
                    return;
                } else {
                    lli1ll = this.listeners;
                }
            } while (lli1ll != lLi1LL.f7161IL);
        }
        m6393IiL(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        I1I i1i;
        Object obj = this.value;
        if (!(obj == null) && !(obj instanceof IiL)) {
            return false;
        }
        if (GENERATE_CANCELLATION_CAUSES) {
            i1i = new I1I(z, new CancellationException("Future.cancel() was called."));
        } else {
            i1i = z ? I1I.f26710I1I : I1I.f7155IL;
            Objects.requireNonNull(i1i);
        }
        IL1Iii iL1Iii = this;
        boolean z2 = false;
        while (true) {
            if (ATOMIC_HELPER.ILil(iL1Iii, obj, i1i)) {
                m6394iILLL1(iL1Iii, z);
                if (!(obj instanceof IiL)) {
                    break;
                }
                lL lLVar = ((IiL) obj).f7157;
                if (!(lLVar instanceof InterfaceC2053il)) {
                    lLVar.cancel(z);
                    break;
                }
                iL1Iii = (IL1Iii) lLVar;
                obj = iL1Iii.value;
                if (!(obj == null) && !(obj instanceof IiL)) {
                    break;
                }
                z2 = true;
            } else {
                obj = iL1Iii.value;
                if (!(obj instanceof IiL)) {
                    return z2;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof I1I;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r0 instanceof IiL)) & (this.value != null);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final lLi1LL m6400lLi1LL(lLi1LL lli1ll) {
        lLi1LL lli1ll2 = lli1ll;
        lLi1LL lli1llMo6401IL = ATOMIC_HELPER.mo6401IL(this, lLi1LL.f7161IL);
        while (lli1llMo6401IL != null) {
            lLi1LL lli1ll3 = lli1llMo6401IL.f26726I1I;
            lli1llMo6401IL.f26726I1I = lli1ll2;
            lli1ll2 = lli1llMo6401IL;
            lli1llMo6401IL = lli1ll3;
        }
        return lli1ll2;
    }

    public final void maybePropagateCancellationTo(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(wasInterrupted());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String pendingToString() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean set(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        if (!ATOMIC_HELPER.ILil(this, null, obj)) {
            return false;
        }
        m6394iILLL1(this, false);
        return true;
    }

    public boolean setException(Throwable th) {
        if (!ATOMIC_HELPER.ILil(this, null, new IL((Throwable) p016IiL.LlLI1.m416llL1ii(th)))) {
            return false;
        }
        m6394iILLL1(this, false);
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            IL1Iii(sb);
        } else {
            ILil(sb);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // lILIlI.IL1Iii
    public final Throwable tryInternalFastPathGetFailure() {
        if (!(this instanceof InterfaceC2053il)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof IL) {
            return ((IL) obj).f26714IL1Iii;
        }
        return null;
    }

    public final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof I1I) && ((I1I) obj).f26711IL1Iii;
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.IL1Iii$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final lLi1LL f7161IL = new lLi1LL();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public lLi1LL f26726I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Runnable f26727IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Executor f26728ILil;

        public lLi1LL(Runnable runnable, Executor executor) {
            this.f26727IL1Iii = runnable;
            this.f26728ILil = executor;
        }

        public lLi1LL() {
            this.f26727IL1Iii = null;
            this.f26728ILil = null;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m6393IiL(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            log.IL1Iii().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public final void ILil(StringBuilder sb) {
        String strIL1Iii;
        int length = sb.length();
        sb.append("PENDING");
        Object obj = this.value;
        if (obj instanceof IiL) {
            sb.append(", setFuture=[");
            m6396IL(sb, ((IiL) obj).f7157);
            sb.append("]");
        } else {
            try {
                strIL1Iii = p016IiL.I11li1.IL1Iii(pendingToString());
            } catch (Exception | StackOverflowError e) {
                strIL1Iii = "Exception thrown from implementation: " + e.getClass();
            }
            if (strIL1Iii != null) {
                sb.append(", info=[");
                sb.append(strIL1Iii);
                sb.append("]");
            }
        }
        if (isDone()) {
            sb.delete(length, sb.length());
            IL1Iii(sb);
        }
    }

    public boolean setFuture(lL lLVar) {
        IL il2;
        p016IiL.LlLI1.m416llL1ii(lLVar);
        Object obj = this.value;
        if (obj == null) {
            if (lLVar.isDone()) {
                if (!ATOMIC_HELPER.ILil(this, null, m6395il(lLVar))) {
                    return false;
                }
                m6394iILLL1(this, false);
                return true;
            }
            IiL iiL = new IiL(this, lLVar);
            if (ATOMIC_HELPER.ILil(this, null, iiL)) {
                try {
                    lLVar.addListener(iiL, EnumC2056il.INSTANCE);
                } catch (Throwable th) {
                    try {
                        il2 = new IL(th);
                    } catch (Error | Exception unused) {
                        il2 = IL.f26713ILil;
                    }
                    ATOMIC_HELPER.ILil(this, iiL, il2);
                }
                return true;
            }
            obj = this.value;
        }
        if (obj instanceof I1I) {
            lLVar.cancel(((I1I) obj).f26711IL1Iii);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) & (!(obj2 instanceof IiL))) {
                return m6398L11I(obj2);
            }
            lIiI liii = this.waiters;
            if (liii != lIiI.f26723I1I) {
                lIiI liii2 = new lIiI();
                do {
                    liii2.IL1Iii(liii);
                    if (ATOMIC_HELPER.I1I(this, liii, liii2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                m6399lIiI(liii2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof IiL))));
                        return m6398L11I(obj);
                    }
                    liii = this.waiters;
                } while (liii != lIiI.f26723I1I);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return m6398L11I(obj3);
        }
        throw new InterruptedException();
    }
}
