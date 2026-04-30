package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class RtspRequest {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final RtspHeaders f26075I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Uri f26076IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f26077ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f5817IL;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Method {
    }

    public RtspRequest(Uri uri, int i, RtspHeaders rtspHeaders, String str) {
        this.f26076IL1Iii = uri;
        this.f26077ILil = i;
        this.f26075I1I = rtspHeaders;
        this.f5817IL = str;
    }
}
