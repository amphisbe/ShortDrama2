package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzbdk extends PushbackInputStream implements AutoCloseable {
    final /* synthetic */ zzbdn zza;

    @Override // java.io.PushbackInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.zza.zzc.zzb();
        super.close();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbdk(zzbdn zzbdnVar, InputStream inputStream, int i) {
        super(inputStream, 1);
        Objects.requireNonNull(zzbdnVar);
        this.zza = zzbdnVar;
    }
}
