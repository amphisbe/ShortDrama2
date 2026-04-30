package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class zzard extends zzies implements Closeable, AutoCloseable {
    @Override // com.google.android.gms.internal.ads.zzies, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    static {
        zziez.zzb(zzard.class);
    }

    @Override // com.google.android.gms.internal.ads.zzies
    public final String toString() {
        String string = this.zzc.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 7);
        sb.append("model(");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }

    public zzard(zziet zzietVar, zzarc zzarcVar) throws IOException {
        zzd(zzietVar, zzietVar.zzb(), zzarcVar);
    }
}
