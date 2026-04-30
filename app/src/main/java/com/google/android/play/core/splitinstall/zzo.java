package com.google.android.play.core.splitinstall;

import LI1.ILL;
import LI1.Ll1;
import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public enum zzo implements ILL {
    INSTANCE;

    private static final AtomicReference zzb = new AtomicReference(null);

    @Override // LI1.ILL
    @Nullable
    public final Ll1 zza() {
        return (Ll1) zzb.get();
    }

    public final void zzb(Ll1 ll1) {
        zzb.set(ll1);
    }
}
