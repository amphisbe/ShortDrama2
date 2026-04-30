package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class lIlii extends CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f27027I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f27028IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27029ILil;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.lI丨lii$ILil */
    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL.AbstractC0439IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public long f27030I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f27031IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f27032ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public byte f7466IL;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL.AbstractC0439IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL.AbstractC0439IL1Iii I1I(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.f27032ILil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL.AbstractC0439IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL IL1Iii() {
            String str;
            String str2;
            if (this.f7466IL == 1 && (str = this.f27031IL1Iii) != null && (str2 = this.f27032ILil) != null) {
                return new lIlii(str, str2, this.f27030I1I);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27031IL1Iii == null) {
                sb.append(" name");
            }
            if (this.f27032ILil == null) {
                sb.append(" code");
            }
            if ((1 & this.f7466IL) == 0) {
                sb.append(" address");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL.AbstractC0439IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL.AbstractC0439IL1Iii ILil(long j) {
            this.f27030I1I = j;
            this.f7466IL = (byte) (this.f7466IL | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL.AbstractC0439IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL.AbstractC0439IL1Iii mo6649IL(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f27031IL1Iii = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL) {
            CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL abstractC0438IL = (CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL) obj;
            if (this.f27028IL1Iii.equals(abstractC0438IL.mo6648IL()) && this.f27029ILil.equals(abstractC0438IL.I1I()) && this.f27027I1I == abstractC0438IL.ILil()) {
                return true;
            }
        }
        return false;
    }

    public lIlii(String str, String str2, long j) {
        this.f27028IL1Iii = str;
        this.f27029ILil = str2;
        this.f27027I1I = j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL
    public String I1I() {
        return this.f27029ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL
    public long ILil() {
        return this.f27027I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL
    /* JADX INFO: renamed from: I丨L */
    public String mo6648IL() {
        return this.f27028IL1Iii;
    }

    public int hashCode() {
        int iHashCode = (((this.f27028IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f27029ILil.hashCode()) * 1000003;
        long j = this.f27027I1I;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.f27028IL1Iii + ", code=" + this.f27029ILil + ", address=" + this.f27027I1I + "}";
    }
}
