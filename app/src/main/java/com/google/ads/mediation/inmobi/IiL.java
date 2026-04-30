package com.google.ads.mediation.inmobi;

import com.google.android.gms.ads.AdError;

/* JADX INFO: renamed from: com.google.ads.mediation.inmobi.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class IiL {
    public static AdError IL1Iii(int i, String str) {
        return new AdError(i, str, "com.google.ads.mediation.inmobi");
    }

    public static AdError ILil(int i, String str) {
        return new AdError(i, str, "com.inmobi.sdk");
    }
}
