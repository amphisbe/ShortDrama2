package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class llliI extends CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f27033I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil f27034IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27035ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f7467IL;

    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f27036I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil f27037IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f27038ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public byte f27039Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long f7468IL;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii I1I(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f27036I1I = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL IL1Iii() {
            CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil iLil;
            String str;
            String str2;
            if (this.f27039Ilil == 1 && (iLil = this.f27037IL1Iii) != null && (str = this.f27038ILil) != null && (str2 = this.f27036I1I) != null) {
                return new llliI(iLil, str, str2, this.f7468IL);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27037IL1Iii == null) {
                sb.append(" rolloutVariant");
            }
            if (this.f27038ILil == null) {
                sb.append(" parameterKey");
            }
            if (this.f27036I1I == null) {
                sb.append(" parameterValue");
            }
            if ((1 & this.f27039Ilil) == 0) {
                sb.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii ILil(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f27038ILil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii Ilil(long j) {
            this.f7468IL = j;
            this.f27039Ilil = (byte) (this.f27039Ilil | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii mo6660IL(CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil iLil) {
            if (iLil == null) {
                throw new NullPointerException("Null rolloutVariant");
            }
            this.f27037IL1Iii = iLil;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL) {
            CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL abstractC0445lLi1LL = (CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL) obj;
            if (this.f27034IL1Iii.equals(abstractC0445lLi1LL.mo6659IL()) && this.f27035ILil.equals(abstractC0445lLi1LL.ILil()) && this.f27033I1I.equals(abstractC0445lLi1LL.I1I()) && this.f7467IL == abstractC0445lLi1LL.Ilil()) {
                return true;
            }
        }
        return false;
    }

    public llliI(CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil iLil, String str, String str2, long j) {
        this.f27034IL1Iii = iLil;
        this.f27035ILil = str;
        this.f27033I1I = str2;
        this.f7467IL = j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL
    public String I1I() {
        return this.f27033I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL
    public String ILil() {
        return this.f27035ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL
    public long Ilil() {
        return this.f7467IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL
    /* JADX INFO: renamed from: I丨L */
    public CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil mo6659IL() {
        return this.f27034IL1Iii;
    }

    public int hashCode() {
        int iHashCode = (((((this.f27034IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f27035ILil.hashCode()) * 1000003) ^ this.f27033I1I.hashCode()) * 1000003;
        long j = this.f7467IL;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutVariant=" + this.f27034IL1Iii + ", parameterKey=" + this.f27035ILil + ", parameterValue=" + this.f27033I1I + ", templateVersion=" + this.f7467IL + "}";
    }
}
