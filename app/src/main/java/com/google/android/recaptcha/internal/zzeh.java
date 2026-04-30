package com.google.android.recaptcha.internal;

import java.lang.reflect.Method;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzeh extends zzee {

    @NotNull
    private final zzeg zza;

    @NotNull
    private final String zzb;

    public zzeh(@NotNull zzeg zzegVar, @NotNull String str, @Nullable Object obj) {
        super(obj);
        this.zza = zzegVar;
        this.zzb = str;
    }

    @Override // com.google.android.recaptcha.internal.zzee
    public final boolean zza(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
        List listEmptyList;
        if (Intrinsics.areEqual(method.getName(), this.zzb)) {
            zzeg zzegVar = this.zza;
            if (objArr == null || (listEmptyList = ArraysKt.asList(objArr)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            zzegVar.zzb(listEmptyList);
            return true;
        }
        return false;
    }
}
