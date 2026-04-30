package com.google.android.datatransport.runtime.backends;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class BackendResponse {

    public enum Status {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    public abstract Status I1I();

    public abstract long ILil();

    public static BackendResponse IL1Iii() {
        return new IL1Iii(Status.FATAL_ERROR, -1L);
    }

    public static BackendResponse Ilil(long j) {
        return new IL1Iii(Status.OK, j);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static BackendResponse m4521IL() {
        return new IL1Iii(Status.INVALID_PAYLOAD, -1L);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static BackendResponse m4522lLi1LL() {
        return new IL1Iii(Status.TRANSIENT_ERROR, -1L);
    }
}
