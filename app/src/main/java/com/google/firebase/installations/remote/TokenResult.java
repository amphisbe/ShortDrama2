package com.google.firebase.installations.remote;

import com.google.firebase.installations.remote.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class TokenResult {

    public static abstract class IL1Iii {
        public abstract IL1Iii I1I(String str);

        public abstract TokenResult IL1Iii();

        public abstract IL1Iii ILil(ResponseCode responseCode);

        /* JADX INFO: renamed from: I丨L */
        public abstract IL1Iii mo6745IL(long j);
    }

    public enum ResponseCode {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    public abstract String I1I();

    public abstract ResponseCode ILil();

    /* JADX INFO: renamed from: I丨L */
    public abstract long mo6744IL();

    public static IL1Iii IL1Iii() {
        return new ILil.C0463ILil().mo6745IL(0L);
    }
}
