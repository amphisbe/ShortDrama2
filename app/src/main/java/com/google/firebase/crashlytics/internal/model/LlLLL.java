package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class LlLLL extends CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f26992I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f26993IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f26994ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean f7455IL;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.L丨lLLL$ILil */
    public static final class ILil extends CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f26995I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f26996IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f26997ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public byte f26998Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f7456IL;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii
        public CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii I1I(boolean z) {
            this.f7456IL = z;
            this.f26998Ilil = (byte) (this.f26998Ilil | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii
        public CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL IL1Iii() {
            String str;
            String str2;
            if (this.f26998Ilil == 3 && (str = this.f26997ILil) != null && (str2 = this.f26995I1I) != null) {
                return new LlLLL(this.f26996IL1Iii, str, str2, this.f7456IL);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f26998Ilil & 1) == 0) {
                sb.append(" platform");
            }
            if (this.f26997ILil == null) {
                sb.append(" version");
            }
            if (this.f26995I1I == null) {
                sb.append(" buildVersion");
            }
            if ((this.f26998Ilil & 2) == 0) {
                sb.append(" jailbroken");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii
        public CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii ILil(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f26995I1I = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii
        public CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii Ilil(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f26997ILil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii mo6662IL(int i) {
            this.f26996IL1Iii = i;
            this.f26998Ilil = (byte) (this.f26998Ilil | 1);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL) {
            CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL abstractC0446lLi1LL = (CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL) obj;
            if (this.f26993IL1Iii == abstractC0446lLi1LL.I1I() && this.f26994ILil.equals(abstractC0446lLi1LL.mo6661IL()) && this.f26992I1I.equals(abstractC0446lLi1LL.ILil()) && this.f7455IL == abstractC0446lLi1LL.Ilil()) {
                return true;
            }
        }
        return false;
    }

    public LlLLL(int i, String str, String str2, boolean z) {
        this.f26993IL1Iii = i;
        this.f26994ILil = str;
        this.f26992I1I = str2;
        this.f7455IL = z;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL
    public int I1I() {
        return this.f26993IL1Iii;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL
    public String ILil() {
        return this.f26992I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL
    public boolean Ilil() {
        return this.f7455IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL
    /* JADX INFO: renamed from: I丨L */
    public String mo6661IL() {
        return this.f26994ILil;
    }

    public int hashCode() {
        return ((((((this.f26993IL1Iii ^ 1000003) * 1000003) ^ this.f26994ILil.hashCode()) * 1000003) ^ this.f26992I1I.hashCode()) * 1000003) ^ (this.f7455IL ? 1231 : 1237);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f26993IL1Iii + ", version=" + this.f26994ILil + ", buildVersion=" + this.f26992I1I + ", jailbroken=" + this.f7455IL + "}";
    }
}
