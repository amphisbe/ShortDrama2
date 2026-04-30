package com.google.android.gms.internal.measurement;

import android.content.Context;
import p016IiL.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzgv extends zzhu {
    private final Context zza;
    private final lL zzb;

    public final boolean equals(Object obj) {
        lL lLVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzhu) {
            zzhu zzhuVar = (zzhu) obj;
            if (this.zza.equals(zzhuVar.zza()) && ((lLVar = this.zzb) != null ? lLVar.equals(zzhuVar.zzb()) : zzhuVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        lL lLVar = this.zzb;
        return iHashCode ^ (lLVar == null ? 0 : lLVar.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + String.valueOf(this.zza) + ", hermeticFileOverrides=" + String.valueOf(this.zzb) + "}";
    }

    @Override // com.google.android.gms.internal.measurement.zzhu
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzhu
    public final lL zzb() {
        return this.zzb;
    }

    public zzgv(Context context, lL lLVar) {
        if (context != null) {
            this.zza = context;
            this.zzb = lLVar;
            return;
        }
        throw new NullPointerException("Null context");
    }
}
