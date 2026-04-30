package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgtb;
import com.tapjoy.TJAdUnitConstants;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
abstract class zzgtc<V> extends zzgvk implements com.google.common.util.concurrent.lL {
    private static final zza zzbi;
    static final Object zze = new Object();
    static final zzguq zzf = new zzguq(zzgtb.class);
    static final boolean zzg;
    volatile zzgtb.zzd listenersField;
    volatile Object valueField;
    volatile zze waitersField;

    /* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
    abstract class zza {
        public /* synthetic */ zza(byte[] bArr) {
        }

        public abstract void zza(zze zzeVar, Thread thread);

        public abstract void zzb(zze zzeVar, zze zzeVar2);

        public abstract boolean zzc(zzgtc zzgtcVar, zze zzeVar, zze zzeVar2);

        public abstract boolean zzd(zzgtc zzgtcVar, zzgtb.zzd zzdVar, zzgtb.zzd zzdVar2);

        public abstract zze zze(zzgtc zzgtcVar, zze zzeVar);

        public abstract zzgtb.zzd zzf(zzgtc zzgtcVar, zzgtb.zzd zzdVar);

        public abstract boolean zzg(zzgtc zzgtcVar, Object obj, Object obj2);
    }

    /* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
    final class zzb extends zza {
        private static final AtomicReferenceFieldUpdater<zze, Thread> zza = AtomicReferenceFieldUpdater.newUpdater(zze.class, Thread.class, "thread");
        private static final AtomicReferenceFieldUpdater<zze, zze> zzb = AtomicReferenceFieldUpdater.newUpdater(zze.class, zze.class, "next");
        private static final AtomicReferenceFieldUpdater<? super zzgtc<?>, zze> zzc = AtomicReferenceFieldUpdater.newUpdater(zzgtc.class, zze.class, "waitersField");
        private static final AtomicReferenceFieldUpdater<? super zzgtc<?>, zzgtb.zzd> zzd = AtomicReferenceFieldUpdater.newUpdater(zzgtc.class, zzgtb.zzd.class, "listenersField");
        private static final AtomicReferenceFieldUpdater<? super zzgtc<?>, Object> zze = AtomicReferenceFieldUpdater.newUpdater(zzgtc.class, Object.class, "valueField");

        private zzb() {
            throw null;
        }

        public /* synthetic */ zzb(byte[] bArr) {
            super(null);
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final void zza(zze zzeVar, Thread thread) {
            zza.lazySet(zzeVar, thread);
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final void zzb(zze zzeVar, zze zzeVar2) {
            zzb.lazySet(zzeVar, zzeVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final boolean zzc(zzgtc zzgtcVar, zze zzeVar, zze zzeVar2) {
            return androidx.concurrent.futures.IL1Iii.IL1Iii(zzc, zzgtcVar, zzeVar, zzeVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final boolean zzd(zzgtc zzgtcVar, zzgtb.zzd zzdVar, zzgtb.zzd zzdVar2) {
            return androidx.concurrent.futures.IL1Iii.IL1Iii(zzd, zzgtcVar, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final zze zze(zzgtc zzgtcVar, zze zzeVar) {
            return zzc.getAndSet(zzgtcVar, zzeVar);
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final zzgtb.zzd zzf(zzgtc zzgtcVar, zzgtb.zzd zzdVar) {
            return zzd.getAndSet(zzgtcVar, zzdVar);
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final boolean zzg(zzgtc zzgtcVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.IL1Iii.IL1Iii(zze, zzgtcVar, obj, obj2);
        }
    }

    /* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
    final class zzc extends zza {
        private zzc() {
            throw null;
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final void zza(zze zzeVar, Thread thread) {
            zzeVar.thread = thread;
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final void zzb(zze zzeVar, zze zzeVar2) {
            zzeVar.next = zzeVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final boolean zzc(zzgtc zzgtcVar, zze zzeVar, zze zzeVar2) {
            synchronized (zzgtcVar) {
                try {
                    if (zzgtcVar.waitersField != zzeVar) {
                        return false;
                    }
                    zzgtcVar.waitersField = zzeVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final boolean zzd(zzgtc zzgtcVar, zzgtb.zzd zzdVar, zzgtb.zzd zzdVar2) {
            synchronized (zzgtcVar) {
                try {
                    if (zzgtcVar.listenersField != zzdVar) {
                        return false;
                    }
                    zzgtcVar.listenersField = zzdVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final zze zze(zzgtc zzgtcVar, zze zzeVar) {
            zze zzeVar2;
            synchronized (zzgtcVar) {
                try {
                    zzeVar2 = zzgtcVar.waitersField;
                    if (zzeVar2 != zzeVar) {
                        zzgtcVar.waitersField = zzeVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final zzgtb.zzd zzf(zzgtc zzgtcVar, zzgtb.zzd zzdVar) {
            zzgtb.zzd zzdVar2;
            synchronized (zzgtcVar) {
                try {
                    zzdVar2 = zzgtcVar.listenersField;
                    if (zzdVar2 != zzdVar) {
                        zzgtcVar.listenersField = zzdVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final boolean zzg(zzgtc zzgtcVar, Object obj, Object obj2) {
            synchronized (zzgtcVar) {
                try {
                    if (zzgtcVar.valueField != obj) {
                        return false;
                    }
                    zzgtcVar.valueField = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ zzc(byte[] bArr) {
            super(null);
        }
    }

    /* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
    final class zzd extends zza {
        static final Unsafe zza;
        static final long zzb;
        static final long zzc;
        static final long zzd;
        static final long zze;
        static final long zzf;
        public static final /* synthetic */ int zzg = 0;

        private zzd() {
            throw null;
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e) {
                    throw new RuntimeException("Could not initialize intrinsics", e.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(zzgtd.zza);
            }
            try {
                zzc = unsafe.objectFieldOffset(zzgtc.class.getDeclaredField("waitersField"));
                zzb = unsafe.objectFieldOffset(zzgtc.class.getDeclaredField("listenersField"));
                zzd = unsafe.objectFieldOffset(zzgtc.class.getDeclaredField("valueField"));
                zze = unsafe.objectFieldOffset(zze.class.getDeclaredField("thread"));
                zzf = unsafe.objectFieldOffset(zze.class.getDeclaredField("next"));
                zza = unsafe;
            } catch (NoSuchFieldException e2) {
                throw new RuntimeException(e2);
            }
        }

        public /* synthetic */ zzd(byte[] bArr) {
            super(null);
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final void zza(zze zzeVar, Thread thread) {
            zza.putObject(zzeVar, zze, thread);
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final void zzb(zze zzeVar, zze zzeVar2) {
            zza.putObject(zzeVar, zzf, zzeVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final boolean zzc(zzgtc zzgtcVar, zze zzeVar, zze zzeVar2) {
            return i1.IL1Iii(zza, zzgtcVar, zzc, zzeVar, zzeVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final boolean zzd(zzgtc zzgtcVar, zzgtb.zzd zzdVar, zzgtb.zzd zzdVar2) {
            return i1.IL1Iii(zza, zzgtcVar, zzb, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final zze zze(zzgtc zzgtcVar, zze zzeVar) {
            zze zzeVar2;
            do {
                zzeVar2 = zzgtcVar.waitersField;
                if (zzeVar == zzeVar2) {
                    break;
                }
            } while (!zzc(zzgtcVar, zzeVar2, zzeVar));
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final zzgtb.zzd zzf(zzgtc zzgtcVar, zzgtb.zzd zzdVar) {
            zzgtb.zzd zzdVar2;
            do {
                zzdVar2 = zzgtcVar.listenersField;
                if (zzdVar == zzdVar2) {
                    break;
                }
            } while (!zzd(zzgtcVar, zzdVar2, zzdVar));
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzgtc.zza
        public final boolean zzg(zzgtc zzgtcVar, Object obj, Object obj2) {
            return i1.IL1Iii(zza, zzgtcVar, zzd, obj, obj2);
        }
    }

    /* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
    final class zze {
        static final zze zza = new zze(false);
        volatile zze next;
        volatile Thread thread;

        public zze(boolean z) {
        }

        public zze() {
            zzgtc.zzv(this, Thread.currentThread());
        }
    }

    private final void zza(zze zzeVar) {
        zzeVar.thread = null;
        while (true) {
            zze zzeVar2 = this.waitersField;
            if (zzeVar2 != zze.zza) {
                zze zzeVar3 = null;
                while (zzeVar2 != null) {
                    zze zzeVar4 = zzeVar2.next;
                    if (zzeVar2.thread != null) {
                        zzeVar3 = zzeVar2;
                    } else if (zzeVar3 != null) {
                        zzeVar3.next = zzeVar4;
                        if (zzeVar3.thread == null) {
                            break;
                        }
                    } else if (!zzbi.zzc(this, zzeVar2, zzeVar4)) {
                        break;
                    }
                    zzeVar2 = zzeVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract /* synthetic */ void addListener(Runnable runnable, Executor executor);

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        zza zzcVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", TJAdUnitConstants.String.FALSE));
        } catch (SecurityException unused) {
            z = false;
        }
        zzg = z;
        String property = System.getProperty("java.runtime.name", "");
        byte[] bArr = null;
        if (property == null || property.contains("Android")) {
            try {
                zzcVar = new zzd(bArr);
            } catch (Error | Exception e) {
                try {
                    zzcVar = new zzb(bArr);
                    th = null;
                    th2 = e;
                } catch (Error | Exception e2) {
                    th = e2;
                    th2 = e;
                    zzcVar = new zzc(bArr);
                }
            }
        } else {
            try {
                zzcVar = new zzb(bArr);
            } catch (NoClassDefFoundError unused2) {
                zzcVar = new zzc(bArr);
            }
        }
        th = null;
        th2 = null;
        zzbi = zzcVar;
        if (th != null) {
            zzguq zzguqVar = zzf;
            Logger loggerZza = zzguqVar.zza();
            Level level = Level.SEVERE;
            loggerZza.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            zzguqVar.zza().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public static boolean zzr(zzgtc zzgtcVar, Object obj, Object obj2) {
        return zzbi.zzg(zzgtcVar, obj, obj2);
    }

    public static /* synthetic */ void zzv(zze zzeVar, Thread thread) {
        zzbi.zza(zzeVar, thread);
    }

    public final boolean zzp(zzgtb.zzd zzdVar, zzgtb.zzd zzdVar2) {
        return zzbi.zzd(this, zzdVar, zzdVar2);
    }

    public final zzgtb.zzd zzq(zzgtb.zzd zzdVar) {
        return zzbi.zzf(this, zzdVar);
    }

    public final void zzs() {
        for (zze zzeVarZze = zzbi.zze(this, zze.zza); zzeVarZze != null; zzeVarZze = zzeVarZze.next) {
            Thread thread = zzeVarZze.thread;
            if (thread != null) {
                zzeVarZze.thread = null;
                LockSupport.unpark(thread);
            }
        }
    }

    public final Object zzt(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.valueField;
        if ((obj != null) && zzgtb.zzh(obj)) {
            return zzgtb.zzg(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            zze zzeVar = this.waitersField;
            if (zzeVar != zze.zza) {
                zze zzeVar2 = new zze();
                do {
                    zza zzaVar = zzbi;
                    zzaVar.zzb(zzeVar2, zzeVar);
                    if (zzaVar.zzc(this, zzeVar, zzeVar2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                zza(zzeVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.valueField;
                            if ((obj2 != null) && zzgtb.zzh(obj2)) {
                                return zzgtb.zzg(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        zza(zzeVar2);
                    } else {
                        zzeVar = this.waitersField;
                    }
                } while (zzeVar != zze.zza);
            }
            Object obj3 = this.valueField;
            Objects.requireNonNull(obj3);
            return zzgtb.zzg(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.valueField;
            if ((obj4 != null) && zzgtb.zzh(obj4)) {
                return zzgtb.zzg(obj4);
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
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 8 + String.valueOf(lowerCase2).length());
        sb.append("Waited ");
        sb.append(j);
        sb.append(" ");
        sb.append(lowerCase2);
        String string3 = sb.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                StringBuilder sb2 = new StringBuilder(strConcat.length() + String.valueOf(jConvert).length() + 1 + String.valueOf(lowerCase).length());
                sb2.append(strConcat);
                sb2.append(jConvert);
                sb2.append(" ");
                sb2.append(lowerCase);
                String string4 = sb2.toString();
                if (z) {
                    string4 = string4.concat(",");
                }
                strConcat = string4.concat(" ");
            }
            if (z) {
                StringBuilder sb3 = new StringBuilder(strConcat.length() + String.valueOf(nanos2).length() + 13);
                sb3.append(strConcat);
                sb3.append(nanos2);
                sb3.append(" nanoseconds ");
                strConcat = sb3.toString();
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        StringBuilder sb4 = new StringBuilder(string3.length() + 5 + String.valueOf(string).length());
        sb4.append(string3);
        sb4.append(" for ");
        sb4.append(string);
        throw new TimeoutException(sb4.toString());
    }

    public final Object zzu() throws ExecutionException, InterruptedException {
        boolean z;
        Object obj;
        boolean z2;
        if (!Thread.interrupted()) {
            Object obj2 = this.valueField;
            if (obj2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & zzgtb.zzh(obj2)) {
                return zzgtb.zzg(obj2);
            }
            zze zzeVar = this.waitersField;
            if (zzeVar != zze.zza) {
                zze zzeVar2 = new zze();
                do {
                    zza zzaVar = zzbi;
                    zzaVar.zzb(zzeVar2, zzeVar);
                    if (zzaVar.zzc(this, zzeVar, zzeVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.valueField;
                                if (obj != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                zza(zzeVar2);
                                throw new InterruptedException();
                            }
                        } while (!(z2 & zzgtb.zzh(obj)));
                        return zzgtb.zzg(obj);
                    }
                    zzeVar = this.waitersField;
                } while (zzeVar != zze.zza);
            }
            Object obj3 = this.valueField;
            Objects.requireNonNull(obj3);
            return zzgtb.zzg(obj3);
        }
        throw new InterruptedException();
    }
}
