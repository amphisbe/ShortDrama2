package io.adjoe.protection;

import android.util.Base64;
import java.util.Locale;

/* JADX INFO: renamed from: io.adjoe.protection.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class L111 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f30490I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f30491IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f30492ILil;

    public final String IL1Iii() {
        return Base64.encodeToString(iIi1.IL1Iii(String.format(Locale.ENGLISH, "%s%s%d", this.f30491IL1Iii, this.f30492ILil, Long.valueOf(this.f30490I1I))), 10);
    }

    public final long ILil() {
        return this.f30490I1I;
    }

    public L111(String str, String str2, long j) {
        this.f30491IL1Iii = str;
        this.f30492ILil = str2;
        this.f30490I1I = j;
    }
}
