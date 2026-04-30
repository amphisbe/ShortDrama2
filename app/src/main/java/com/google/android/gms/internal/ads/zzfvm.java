package com.google.android.gms.internal.ads;

import java.util.Map;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzfvm {

    @NotNull
    private final zzfvi zza;

    @PublishedApi
    public final /* synthetic */ zzfvk zza() {
        zzhwo zzhwoVarZzbu = this.zza.zzbu();
        Intrinsics.checkNotNullExpressionValue(zzhwoVarZzbu, "build(...)");
        return (zzfvk) zzhwoVarZzbu;
    }

    @JvmName(name = "getQueryIdToAdQualityDataMapMap")
    public final /* synthetic */ zzhzs zzb() {
        Map mapZzb = this.zza.zzb();
        Intrinsics.checkNotNullExpressionValue(mapZzb, "getQueryIdToAdQualityDataMapMap(...)");
        return new zzhzs(mapZzb);
    }

    @JvmName(name = "putQueryIdToAdQualityDataMap")
    public final void zzc(@NotNull zzhzs zzhzsVar, @NotNull String key, @NotNull zzfvg value) {
        Intrinsics.checkNotNullParameter(zzhzsVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.zza.zzc(key, value);
    }

    @JvmName(name = "removeQueryIdToAdQualityDataMap")
    public final /* synthetic */ void zzd(zzhzs zzhzsVar, String key) {
        Intrinsics.checkNotNullParameter(zzhzsVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        this.zza.zza(key);
    }
}
