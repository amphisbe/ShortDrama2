package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import java.io.UnsupportedEncodingException;
import java.util.List;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzagn {
    public static long zza(String str) {
        zzagq zzagqVarZzb = zzb(str);
        return zzagqVarZzb.zza().longValue() - zzagqVarZzb.zzb().longValue();
    }

    @NonNull
    private static zzagq zzb(String str) {
        Preconditions.checkNotEmpty(str);
        List<String> listZza = zzx.zza(FilenameUtils.EXTENSION_SEPARATOR).zza((CharSequence) str);
        if (listZza.size() >= 2) {
            try {
                return zzagq.zza(new String(Base64Utils.decodeUrlSafeNoPadding(listZza.get(1)), "UTF-8"));
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException("Unable to decode token", e);
            }
        }
        throw new RuntimeException("Invalid idToken " + str);
    }
}
