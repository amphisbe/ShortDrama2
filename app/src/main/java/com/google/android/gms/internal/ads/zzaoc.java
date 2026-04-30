package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class zzaoc {
    public final int zza;

    @Nullable
    public final String zzb;
    public final int zzc;
    public final List zzd;
    public final byte[] zze;

    public final int zza() {
        int i = this.zzc;
        if (i != 2) {
            return i != 3 ? 0 : 512;
        }
        return 2048;
    }

    public zzaoc(int i, @Nullable String str, int i2, @Nullable List list, byte[] bArr) {
        List listUnmodifiableList;
        this.zza = i;
        this.zzb = str;
        this.zzc = i2;
        if (list == null) {
            listUnmodifiableList = Collections.EMPTY_LIST;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(list);
        }
        this.zzd = listUnmodifiableList;
        this.zze = bArr;
    }
}
