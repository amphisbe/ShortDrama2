package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract /* synthetic */ class IIiI {
    public static String IL1Iii(zzfty zzftyVar, File file, String str) {
        return ILil(file, str, zzfuc.zza);
    }

    public static String ILil(File file, String str, zzfuc zzfucVar) {
        return new File(file, str).getPath();
    }
}
