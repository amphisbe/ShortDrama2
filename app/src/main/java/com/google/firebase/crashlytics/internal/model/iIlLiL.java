package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class iIlLiL extends CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f27005I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f27006IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27007ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f27008Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f7458IL;

    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f27009I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public long f27010IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f27011ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f27012Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long f7459IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public byte f7460lLi1LL;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii I1I(int i) {
            this.f27012Ilil = i;
            this.f7460lLi1LL = (byte) (this.f7460lLi1LL | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil IL1Iii() {
            String str;
            if (this.f7460lLi1LL == 7 && (str = this.f27011ILil) != null) {
                return new iIlLiL(this.f27010IL1Iii, str, this.f27009I1I, this.f7459IL, this.f27012Ilil);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f7460lLi1LL & 1) == 0) {
                sb.append(" pc");
            }
            if (this.f27011ILil == null) {
                sb.append(" symbol");
            }
            if ((this.f7460lLi1LL & 2) == 0) {
                sb.append(" offset");
            }
            if ((this.f7460lLi1LL & 4) == 0) {
                sb.append(" importance");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii ILil(String str) {
            this.f27009I1I = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii Ilil(long j) {
            this.f27010IL1Iii = j;
            this.f7460lLi1LL = (byte) (this.f7460lLi1LL | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii mo6654IL(long j) {
            this.f7459IL = j;
            this.f7460lLi1LL = (byte) (this.f7460lLi1LL | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii mo6655lLi1LL(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.f27011ILil = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil) {
            CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil abstractC0442ILil = (CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil) obj;
            if (this.f27006IL1Iii == abstractC0442ILil.Ilil() && this.f27007ILil.equals(abstractC0442ILil.mo6653lLi1LL()) && ((str = this.f27005I1I) != null ? str.equals(abstractC0442ILil.ILil()) : abstractC0442ILil.ILil() == null) && this.f7458IL == abstractC0442ILil.mo6652IL() && this.f27008Ilil == abstractC0442ILil.I1I()) {
                return true;
            }
        }
        return false;
    }

    public iIlLiL(long j, String str, String str2, long j2, int i) {
        this.f27006IL1Iii = j;
        this.f27007ILil = str;
        this.f27005I1I = str2;
        this.f7458IL = j2;
        this.f27008Ilil = i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil
    public int I1I() {
        return this.f27008Ilil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil
    public String ILil() {
        return this.f27005I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil
    public long Ilil() {
        return this.f27006IL1Iii;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil
    /* JADX INFO: renamed from: I丨L */
    public long mo6652IL() {
        return this.f7458IL;
    }

    public int hashCode() {
        long j = this.f27006IL1Iii;
        int iHashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f27007ILil.hashCode()) * 1000003;
        String str = this.f27005I1I;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j2 = this.f7458IL;
        return ((iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f27008Ilil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil
    /* JADX INFO: renamed from: l丨Li1LL */
    public String mo6653lLi1LL() {
        return this.f27007ILil;
    }

    public String toString() {
        return "Frame{pc=" + this.f27006IL1Iii + ", symbol=" + this.f27007ILil + ", file=" + this.f27005I1I + ", offset=" + this.f7458IL + ", importance=" + this.f27008Ilil + "}";
    }
}
