package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
abstract class zzgth extends zzgtz implements Runnable {
    public static final /* synthetic */ int zzc = 0;
    com.google.common.util.concurrent.lL zza;
    Object zzb;

    public abstract void zze(Object obj);

    public abstract Object zzf(Object obj, Object obj2) throws Exception;

    @Override // java.lang.Runnable
    public final void run() {
        com.google.common.util.concurrent.lL lLVar = this.zza;
        Object obj = this.zzb;
        if ((isCancelled() | (lLVar == null)) || (obj == null)) {
            return;
        }
        this.zza = null;
        if (lLVar.isCancelled()) {
            zzk(lLVar);
            return;
        }
        try {
            try {
                Object objZzf = zzf(obj, zzgui.zzs(lLVar));
                this.zzb = null;
                zze(objZzf);
            } catch (Throwable th) {
                try {
                    zzgva.zza(th);
                    zzb(th);
                } finally {
                    this.zzb = null;
                }
            }
        } catch (Error e) {
            zzb(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            zzb(e2.getCause());
        } catch (Exception e3) {
            zzb(e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgtb
    public final void zzc() {
        zzm(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgtb
    public final String zzd() {
        String string;
        com.google.common.util.concurrent.lL lLVar = this.zza;
        Object obj = this.zzb;
        String strZzd = super.zzd();
        if (lLVar != null) {
            String string2 = lLVar.toString();
            StringBuilder sb = new StringBuilder(string2.length() + 16);
            sb.append("inputFuture=[");
            sb.append(string2);
            sb.append("], ");
            string = sb.toString();
        } else {
            string = "";
        }
        if (obj == null) {
            if (strZzd != null) {
                return string.concat(strZzd);
            }
            return null;
        }
        int length = string.length();
        String string3 = obj.toString();
        StringBuilder sb2 = new StringBuilder(length + 10 + string3.length() + 1);
        sb2.append(string);
        sb2.append("function=[");
        sb2.append(string3);
        sb2.append("]");
        return sb2.toString();
    }

    public zzgth(com.google.common.util.concurrent.lL lLVar, Object obj) {
        lLVar.getClass();
        this.zza = lLVar;
        this.zzb = obj;
    }
}
