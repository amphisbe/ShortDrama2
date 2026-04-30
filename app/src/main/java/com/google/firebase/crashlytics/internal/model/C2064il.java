package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2064il extends CrashlyticsReport.lLi1LL.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f27052I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f27053IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27054ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f27055Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f7472IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f7473lLi1LL;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.丨il$ILil */
    public static final class ILil extends CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f27056I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f27057IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f27058ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public String f27059Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String f7474IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public String f7475lLi1LL;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii
        public CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii I1I(String str) {
            this.f7475lLi1LL = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii
        public CrashlyticsReport.lLi1LL.IL1Iii IL1Iii() {
            String str;
            String str2 = this.f27057IL1Iii;
            if (str2 != null && (str = this.f27058ILil) != null) {
                return new C2064il(str2, str, this.f27056I1I, null, this.f7474IL, this.f27059Ilil, this.f7475lLi1LL);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27057IL1Iii == null) {
                sb.append(" identifier");
            }
            if (this.f27058ILil == null) {
                sb.append(" version");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii
        public CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii ILil(String str) {
            this.f27059Ilil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii
        public CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii Ilil(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f27057IL1Iii = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii mo6603IL(String str) {
            this.f27056I1I = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii
        /* JADX INFO: renamed from: iI丨LLL1 */
        public CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii mo6604iILLL1(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f27058ILil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL */
        public CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii mo6605lLi1LL(String str) {
            this.f7474IL = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL1Iii) {
            CrashlyticsReport.lLi1LL.IL1Iii iL1Iii = (CrashlyticsReport.lLi1LL.IL1Iii) obj;
            if (this.f27053IL1Iii.equals(iL1Iii.Ilil()) && this.f27054ILil.equals(iL1Iii.mo6600IiL()) && ((str = this.f27052I1I) != null ? str.equals(iL1Iii.mo6599IL()) : iL1Iii.mo6599IL() == null)) {
                iL1Iii.mo6601iILLL1();
                String str2 = this.f7472IL;
                if (str2 != null ? str2.equals(iL1Iii.mo6602lLi1LL()) : iL1Iii.mo6602lLi1LL() == null) {
                    String str3 = this.f27055Ilil;
                    if (str3 != null ? str3.equals(iL1Iii.ILil()) : iL1Iii.ILil() == null) {
                        String str4 = this.f7473lLi1LL;
                        if (str4 != null ? str4.equals(iL1Iii.I1I()) : iL1Iii.I1I() == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1 */
    public CrashlyticsReport.lLi1LL.IL1Iii.ILil mo6601iILLL1() {
        return null;
    }

    public C2064il(String str, String str2, String str3, CrashlyticsReport.lLi1LL.IL1Iii.ILil iLil, String str4, String str5, String str6) {
        this.f27053IL1Iii = str;
        this.f27054ILil = str2;
        this.f27052I1I = str3;
        this.f7472IL = str4;
        this.f27055Ilil = str5;
        this.f7473lLi1LL = str6;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii
    public String I1I() {
        return this.f7473lLi1LL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii
    public String ILil() {
        return this.f27055Ilil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii
    public String Ilil() {
        return this.f27053IL1Iii;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public String mo6599IL() {
        return this.f27052I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii
    /* JADX INFO: renamed from: I丨iL */
    public String mo6600IiL() {
        return this.f27054ILil;
    }

    public int hashCode() {
        int iHashCode = (((this.f27053IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f27054ILil.hashCode()) * 1000003;
        String str = this.f27052I1I;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        String str2 = this.f7472IL;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f27055Ilil;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f7473lLi1LL;
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public String mo6602lLi1LL() {
        return this.f7472IL;
    }

    public String toString() {
        return "Application{identifier=" + this.f27053IL1Iii + ", version=" + this.f27054ILil + ", displayVersion=" + this.f27052I1I + ", organization=" + ((Object) null) + ", installationUuid=" + this.f7472IL + ", developmentPlatform=" + this.f27055Ilil + ", developmentPlatformVersion=" + this.f7473lLi1LL + "}";
    }
}
