package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class zzgc extends IOException {
    public final int zza;

    public zzgc(int i) {
        this.zza = i;
    }

    public zzgc(@Nullable String str, int i) {
        super(str);
        this.zza = i;
    }

    public zzgc(@Nullable String str, @Nullable Throwable th, int i) {
        super(str, th);
        this.zza = i;
    }

    public zzgc(@Nullable Throwable th, int i) {
        super(th);
        this.zza = i;
    }
}
