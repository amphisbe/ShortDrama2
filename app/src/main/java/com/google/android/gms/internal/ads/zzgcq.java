package com.google.android.gms.internal.ads;

import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzgcq extends zzgdh {
    @Override // com.google.android.gms.internal.ads.zzgdh
    public final void zza(Method method, zzauc zzaucVar) throws IllegalAccessException, InvocationTargetException {
        synchronized (zzaucVar) {
            zzaucVar.zza(ExifInterface.LONGITUDE_EAST);
            zzaucVar.zzB(0L);
            zzaucVar.zzV("D");
        }
        Object[] objArr = (Object[]) method.invoke("", null);
        objArr.getClass();
        synchronized (zzaucVar) {
            zzaucVar.zza((String) objArr[0]);
            zzaucVar.zzB(((Long) objArr[1]).longValue());
            zzaucVar.zzV((String) objArr[2]);
        }
    }

    public zzgcq(zzauc zzaucVar, zzgcd zzgcdVar, zzgjd zzgjdVar) {
        super("dFQH+5qiD2PRdi0XHMSOoNm+a3fekCOGUzmH+eYRmk9bJvOb468Cs8O4aRQ5LdYP", "cV7R50f2/HQumOgCDB4L1ZcSwVOfPPdtbjhx11w36hE=", zzaucVar, zzgcdVar, zzgjdVar.zza(114));
    }
}
