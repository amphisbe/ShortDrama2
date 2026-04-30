package com.google.android.recaptcha.internal;

import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzeg {

    @NotNull
    private final zzhb zza;

    public zzeg() {
        this(1);
    }

    public zzeg(int i) {
        this.zza = zzhb.zza(i);
    }

    @NotNull
    public final List zza() {
        return CollectionsKt.toList(this.zza);
    }

    public final boolean zzb(@NotNull List list) {
        this.zza.add(list);
        return true;
    }

    @NotNull
    public final List zwk() {
        return zza();
    }
}
