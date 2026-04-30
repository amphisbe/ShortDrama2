package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class zzagh extends zzagq {
    public final byte[] zza;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzagh.class == obj.getClass()) {
            zzagh zzaghVar = (zzagh) obj;
            if (this.zzf.equals(zzaghVar.zzf) && Arrays.equals(this.zza, zzaghVar.zza)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zzf.hashCode() + 527) * 31) + Arrays.hashCode(this.zza);
    }

    public zzagh(String str, byte[] bArr) {
        super(str);
        this.zza = bArr;
    }
}
