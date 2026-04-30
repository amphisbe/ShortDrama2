package com.google.android.gms.internal.ads;

import android.os.AsyncTask;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class zzfre extends AsyncTask {
    private zzfrf zza;
    protected final zzfqw zzd;

    public final void zzb(zzfrf zzfrfVar) {
        this.zza = zzfrfVar;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        zzfrf zzfrfVar = this.zza;
        if (zzfrfVar != null) {
            zzfrfVar.zzb(this);
        }
    }

    public zzfre(zzfqw zzfqwVar) {
        this.zzd = zzfqwVar;
    }
}
