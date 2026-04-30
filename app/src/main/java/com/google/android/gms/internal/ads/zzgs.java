package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzgs extends zzgq {
    public final int zzc;

    public zzgs(int i, @Nullable String str, @Nullable IOException iOException, Map map, zzgf zzgfVar, byte[] bArr) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 15);
        sb.append("Response code: ");
        sb.append(i);
        super(sb.toString(), iOException, zzgfVar, 2004, 1);
        this.zzc = i;
    }
}
