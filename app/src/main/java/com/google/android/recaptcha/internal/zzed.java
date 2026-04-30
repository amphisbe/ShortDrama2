package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzed {

    @NotNull
    private final WebView zza;

    @NotNull
    private final CoroutineScope zzb;

    public zzed(@NotNull WebView webView, @NotNull CoroutineScope coroutineScope) {
        this.zza = webView;
        this.zzb = coroutineScope;
    }

    public final void zzb(@NotNull String str, @NotNull String... strArr) {
        BuildersKt__Builders_commonKt.launch$default(this.zzb, null, null, new zzec((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null), 3, null);
    }
}
