package com.google.firebase.installations.remote;

import com.google.firebase.installations.remote.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class InstallationResponse {

    public static abstract class IL1Iii {
        public abstract IL1Iii I1I(String str);

        public abstract InstallationResponse IL1Iii();

        public abstract IL1Iii ILil(TokenResult tokenResult);

        public abstract IL1Iii Ilil(ResponseCode responseCode);

        /* JADX INFO: renamed from: I丨L */
        public abstract IL1Iii mo6742IL(String str);

        /* JADX INFO: renamed from: l丨Li1LL */
        public abstract IL1Iii mo6743lLi1LL(String str);
    }

    public enum ResponseCode {
        OK,
        BAD_CONFIG
    }

    public abstract String I1I();

    public abstract TokenResult ILil();

    public abstract ResponseCode Ilil();

    /* JADX INFO: renamed from: I丨L */
    public abstract String mo6740IL();

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract String mo6741lLi1LL();

    public static IL1Iii IL1Iii() {
        return new IL1Iii.ILil();
    }
}
