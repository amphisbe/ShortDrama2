package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
abstract class zzgtk extends zzgto {
    private static final zzguq zza = new zzguq(zzgtk.class);
    private zzgpa zzb;
    private final boolean zzc;
    private final boolean zzd;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzD, reason: merged with bridge method [inline-methods] */
    public final void zzy(int i, com.google.common.util.concurrent.lL lLVar) {
        try {
            if (lLVar.isCancelled()) {
                this.zzb = null;
                cancel(false);
            } else {
                zzG(i, lLVar);
            }
            zzz(null);
        } catch (Throwable th) {
            zzz(null);
            throw th;
        }
    }

    private static void zzF(Throwable th) {
        zza.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", true != (th instanceof Error) ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th);
    }

    public void zzA(int i) {
        this.zzb = null;
    }

    public abstract void zzw(int i, Object obj);

    public abstract void zzx();

    private static boolean zzI(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgtb
    public final void zzc() {
        zzgpa zzgpaVar = this.zzb;
        zzA(1);
        if ((zzgpaVar != null) && isCancelled()) {
            boolean zZzj = zzj();
            zzgrs it = zzgpaVar.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zZzj);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgtb
    public final String zzd() {
        zzgpa zzgpaVar = this.zzb;
        return zzgpaVar != null ? "futures=".concat(zzgpaVar.toString()) : super.zzd();
    }

    public final void zze() {
        Objects.requireNonNull(this.zzb);
        if (this.zzb.isEmpty()) {
            zzx();
            return;
        }
        if (this.zzc) {
            zzgrs it = this.zzb.iterator();
            final int i = 0;
            while (it.hasNext()) {
                final com.google.common.util.concurrent.lL lLVar = (com.google.common.util.concurrent.lL) it.next();
                int i2 = i + 1;
                if (lLVar.isDone()) {
                    zzy(i, lLVar);
                } else {
                    lLVar.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgtj
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.zza.zzy(i, lLVar);
                        }
                    }, zzgtx.INSTANCE);
                }
                i = i2;
            }
            return;
        }
        zzgpa zzgpaVar = this.zzb;
        final zzgpa zzgpaVar2 = true != this.zzd ? null : zzgpaVar;
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzgti
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzz(zzgpaVar2);
            }
        };
        zzgrs it2 = zzgpaVar.iterator();
        while (it2.hasNext()) {
            com.google.common.util.concurrent.lL lLVar2 = (com.google.common.util.concurrent.lL) it2.next();
            if (lLVar2.isDone()) {
                zzz(zzgpaVar2);
            } else {
                lLVar2.addListener(runnable, zzgtx.INSTANCE);
            }
        }
    }

    public zzgtk(zzgpa zzgpaVar, boolean z, boolean z2) {
        super(zzgpaVar.size());
        this.zzb = zzgpaVar;
        this.zzc = z;
        this.zzd = z2;
    }

    private final void zzE(Throwable th) {
        th.getClass();
        if (this.zzc && !zzb(th) && zzI(zzB(), th)) {
            zzF(th);
        } else if (th instanceof Error) {
            zzF(th);
        }
    }

    private final void zzG(int i, Future future) {
        try {
            zzw(i, zzgvj.zza(future));
        } catch (ExecutionException e) {
            zzE(e.getCause());
        } catch (Throwable th) {
            zzE(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzH, reason: merged with bridge method [inline-methods] */
    public final void zzz(zzgpa zzgpaVar) {
        boolean z;
        int iZzC = zzC();
        int i = 0;
        if (iZzC >= 0) {
            z = true;
        } else {
            z = false;
        }
        zzgmd.zzi(z, "Less than 0 remaining futures");
        if (iZzC == 0) {
            if (zzgpaVar != null) {
                zzgrs it = zzgpaVar.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        zzG(i, future);
                    }
                    i++;
                }
            }
            this.seenExceptionsField = null;
            zzx();
            zzA(2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgto
    public final void zzf(Set set) {
        set.getClass();
        if (!isCancelled()) {
            Throwable thZzl = zzl();
            Objects.requireNonNull(thZzl);
            zzI(set, thZzl);
        }
    }
}
