package com.google.firebase;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.firebase.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class lIiI {
    public abstract long I1I();

    public abstract long ILil();

    /* JADX INFO: renamed from: I丨L */
    public abstract long mo6429IL();

    public static lIiI IL1Iii(long j, long j2, long j3) {
        return new IL1Iii(j, j2, j3);
    }

    public static lIiI Ilil() {
        return IL1Iii(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }
}
