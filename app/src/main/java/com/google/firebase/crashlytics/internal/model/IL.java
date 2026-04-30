package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL extends CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f26949I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f26950IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f26951ILil;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.I丨L$ILil */
    public static final class ILil extends CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii.AbstractC0430IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f26952I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f26953IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f26954ILil;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii.AbstractC0430IL1Iii
        public CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii.AbstractC0430IL1Iii I1I(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildId");
            }
            this.f26952I1I = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii.AbstractC0430IL1Iii
        public CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii IL1Iii() {
            String str;
            String str2;
            String str3 = this.f26953IL1Iii;
            if (str3 != null && (str = this.f26954ILil) != null && (str2 = this.f26952I1I) != null) {
                return new IL(str3, str, str2);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26953IL1Iii == null) {
                sb.append(" arch");
            }
            if (this.f26954ILil == null) {
                sb.append(" libraryName");
            }
            if (this.f26952I1I == null) {
                sb.append(" buildId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii.AbstractC0430IL1Iii
        public CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii.AbstractC0430IL1Iii ILil(String str) {
            if (str == null) {
                throw new NullPointerException("Null arch");
            }
            this.f26953IL1Iii = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii.AbstractC0430IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii.AbstractC0430IL1Iii mo6561IL(String str) {
            if (str == null) {
                throw new NullPointerException("Null libraryName");
            }
            this.f26954ILil = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii) {
            CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii abstractC0429IL1Iii = (CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii) obj;
            if (this.f26950IL1Iii.equals(abstractC0429IL1Iii.ILil()) && this.f26951ILil.equals(abstractC0429IL1Iii.mo6560IL()) && this.f26949I1I.equals(abstractC0429IL1Iii.I1I())) {
                return true;
            }
        }
        return false;
    }

    public IL(String str, String str2, String str3) {
        this.f26950IL1Iii = str;
        this.f26951ILil = str2;
        this.f26949I1I = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii
    public String I1I() {
        return this.f26949I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii
    public String ILil() {
        return this.f26950IL1Iii;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public String mo6560IL() {
        return this.f26951ILil;
    }

    public int hashCode() {
        return ((((this.f26950IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f26951ILil.hashCode()) * 1000003) ^ this.f26949I1I.hashCode();
    }

    public String toString() {
        return "BuildIdMappingForArch{arch=" + this.f26950IL1Iii + ", libraryName=" + this.f26951ILil + ", buildId=" + this.f26949I1I + "}";
    }
}
