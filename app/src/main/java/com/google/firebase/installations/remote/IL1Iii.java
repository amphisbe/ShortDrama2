package com.google.firebase.installations.remote;

import com.google.firebase.installations.remote.InstallationResponse;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class IL1Iii extends InstallationResponse {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f27164I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f27165IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27166ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final InstallationResponse.ResponseCode f27167Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final TokenResult f7538IL;

    public static final class ILil extends InstallationResponse.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f27168I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f27169IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f27170ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public InstallationResponse.ResponseCode f27171Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public TokenResult f7539IL;

        @Override // com.google.firebase.installations.remote.InstallationResponse.IL1Iii
        public InstallationResponse.IL1Iii I1I(String str) {
            this.f27170ILil = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.IL1Iii
        public InstallationResponse IL1Iii() {
            return new IL1Iii(this.f27169IL1Iii, this.f27170ILil, this.f27168I1I, this.f7539IL, this.f27171Ilil);
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.IL1Iii
        public InstallationResponse.IL1Iii ILil(TokenResult tokenResult) {
            this.f7539IL = tokenResult;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.IL1Iii
        public InstallationResponse.IL1Iii Ilil(InstallationResponse.ResponseCode responseCode) {
            this.f27171Ilil = responseCode;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.IL1Iii
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public InstallationResponse.IL1Iii mo6742IL(String str) {
            this.f27168I1I = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public InstallationResponse.IL1Iii mo6743lLi1LL(String str) {
            this.f27169IL1Iii = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InstallationResponse) {
            InstallationResponse installationResponse = (InstallationResponse) obj;
            String str = this.f27165IL1Iii;
            if (str != null ? str.equals(installationResponse.mo6741lLi1LL()) : installationResponse.mo6741lLi1LL() == null) {
                String str2 = this.f27166ILil;
                if (str2 != null ? str2.equals(installationResponse.I1I()) : installationResponse.I1I() == null) {
                    String str3 = this.f27164I1I;
                    if (str3 != null ? str3.equals(installationResponse.mo6740IL()) : installationResponse.mo6740IL() == null) {
                        TokenResult tokenResult = this.f7538IL;
                        if (tokenResult != null ? tokenResult.equals(installationResponse.ILil()) : installationResponse.ILil() == null) {
                            InstallationResponse.ResponseCode responseCode = this.f27167Ilil;
                            if (responseCode != null ? responseCode.equals(installationResponse.Ilil()) : installationResponse.Ilil() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public IL1Iii(String str, String str2, String str3, TokenResult tokenResult, InstallationResponse.ResponseCode responseCode) {
        this.f27165IL1Iii = str;
        this.f27166ILil = str2;
        this.f27164I1I = str3;
        this.f7538IL = tokenResult;
        this.f27167Ilil = responseCode;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    public String I1I() {
        return this.f27166ILil;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    public TokenResult ILil() {
        return this.f7538IL;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    public InstallationResponse.ResponseCode Ilil() {
        return this.f27167Ilil;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String mo6740IL() {
        return this.f27164I1I;
    }

    public int hashCode() {
        String str = this.f27165IL1Iii;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f27166ILil;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f27164I1I;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        TokenResult tokenResult = this.f7538IL;
        int iHashCode4 = (iHashCode3 ^ (tokenResult == null ? 0 : tokenResult.hashCode())) * 1000003;
        InstallationResponse.ResponseCode responseCode = this.f27167Ilil;
        return iHashCode4 ^ (responseCode != null ? responseCode.hashCode() : 0);
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String mo6741lLi1LL() {
        return this.f27165IL1Iii;
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f27165IL1Iii + ", fid=" + this.f27166ILil + ", refreshToken=" + this.f27164I1I + ", authToken=" + this.f7538IL + ", responseCode=" + this.f27167Ilil + "}";
    }
}
