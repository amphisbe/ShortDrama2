package com.google.android.gms.cast.internal;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class zzd extends zzp {
    private final List zzb;

    public final List zza() {
        return this.zzb;
    }

    public zzd(String str, String str2, @Nullable String str3) {
        super(str, "MediaControlChannel", null);
        this.zzb = Collections.synchronizedList(new ArrayList());
    }

    public final void zzb() {
        synchronized (this.zzb) {
            try {
                Iterator it = this.zzb.iterator();
                while (it.hasNext()) {
                    ((zzau) it.next()).zzc(2002);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzc(zzau zzauVar) {
        this.zzb.add(zzauVar);
    }
}
