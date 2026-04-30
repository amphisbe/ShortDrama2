package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzgvc implements Runnable {
    zzgve zza;

    public zzgvc(zzgve zzgveVar) {
        this.zza = zzgveVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.common.util.concurrent.lL lLVarZzf;
        zzgve zzgveVar = this.zza;
        if (zzgveVar == null || (lLVarZzf = zzgveVar.zzf()) == null) {
            return;
        }
        this.zza = null;
        if (lLVarZzf.isDone()) {
            zzgveVar.zzk(lLVarZzf);
            return;
        }
        try {
            ScheduledFuture scheduledFutureZzx = zzgveVar.zzx();
            zzgveVar.zzy(null);
            String string = "Timed out";
            if (scheduledFutureZzx != null) {
                try {
                    long jAbs = Math.abs(scheduledFutureZzx.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        StringBuilder sb = new StringBuilder(String.valueOf(jAbs).length() + 55);
                        sb.append("Timed out");
                        sb.append(" (timeout delayed by ");
                        sb.append(jAbs);
                        sb.append(" ms after scheduled time)");
                        string = sb.toString();
                    }
                } catch (Throwable th) {
                    zzgveVar.zzb(new zzgvd(string, null));
                    throw th;
                }
            }
            String string2 = lLVarZzf.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 2 + string2.length());
            sb2.append(string);
            sb2.append(": ");
            sb2.append(string2);
            zzgveVar.zzb(new zzgvd(sb2.toString(), null));
        } finally {
            lLVarZzf.cancel(true);
        }
    }
}
