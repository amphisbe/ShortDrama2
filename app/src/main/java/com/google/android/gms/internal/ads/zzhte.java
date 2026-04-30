package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhte {
    public static final zzhte zza = new zzhte("", "", false);
    private final String zzb;
    private final String zzc;
    private final boolean zzd;

    public final String zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zzc;
    }

    public final boolean zzc() {
        return this.zzd;
    }

    static {
        new zzhte(IOUtils.LINE_SEPARATOR_UNIX, "  ", true);
    }

    private zzhte(String str, String str2, boolean z) {
        Objects.requireNonNull(str, "newline == null");
        Objects.requireNonNull(str2, "indent == null");
        if (str.matches("[\r\n]*")) {
            if (str2.matches("[ \t]*")) {
                this.zzb = str;
                this.zzc = str2;
                this.zzd = z;
                return;
            }
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
    }
}
