package com.google.firebase.installations.remote;

import com.google.firebase.installations.remote.TokenResult;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ILil extends TokenResult {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final TokenResult.ResponseCode f27172I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f27173IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f27174ILil;

    /* JADX INFO: renamed from: com.google.firebase.installations.remote.ILil$ILil, reason: collision with other inner class name */
    public static final class C0463ILil extends TokenResult.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public TokenResult.ResponseCode f27175I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f27176IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Long f27177ILil;

        @Override // com.google.firebase.installations.remote.TokenResult.IL1Iii
        public TokenResult.IL1Iii I1I(String str) {
            this.f27176IL1Iii = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.IL1Iii
        public TokenResult IL1Iii() {
            String str = "";
            if (this.f27177ILil == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new ILil(this.f27176IL1Iii, this.f27177ILil.longValue(), this.f27175I1I);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.remote.TokenResult.IL1Iii
        public TokenResult.IL1Iii ILil(TokenResult.ResponseCode responseCode) {
            this.f27175I1I = responseCode;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.IL1Iii
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public TokenResult.IL1Iii mo6745IL(long j) {
            this.f27177ILil = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        TokenResult.ResponseCode responseCode;
        if (obj == this) {
            return true;
        }
        if (obj instanceof TokenResult) {
            TokenResult tokenResult = (TokenResult) obj;
            String str = this.f27173IL1Iii;
            if (str != null ? str.equals(tokenResult.I1I()) : tokenResult.I1I() == null) {
                if (this.f27174ILil == tokenResult.mo6744IL() && ((responseCode = this.f27172I1I) != null ? responseCode.equals(tokenResult.ILil()) : tokenResult.ILil() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public ILil(String str, long j, TokenResult.ResponseCode responseCode) {
        this.f27173IL1Iii = str;
        this.f27174ILil = j;
        this.f27172I1I = responseCode;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public String I1I() {
        return this.f27173IL1Iii;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public TokenResult.ResponseCode ILil() {
        return this.f27172I1I;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long mo6744IL() {
        return this.f27174ILil;
    }

    public int hashCode() {
        String str = this.f27173IL1Iii;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f27174ILil;
        int i = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        TokenResult.ResponseCode responseCode = this.f27172I1I;
        return i ^ (responseCode != null ? responseCode.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f27173IL1Iii + ", tokenExpirationTimestamp=" + this.f27174ILil + ", responseCode=" + this.f27172I1I + "}";
    }
}
