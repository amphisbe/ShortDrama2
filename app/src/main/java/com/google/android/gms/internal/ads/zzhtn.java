package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class zzhtn {
    public abstract void zza(zzhun zzhunVar, Object obj) throws IOException;

    public final zzhtn zzc() {
        return !(this instanceof zzhtm) ? new zzhtm(this, null) : this;
    }
}
