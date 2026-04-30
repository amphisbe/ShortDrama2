package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class I11li1 extends CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f26825I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f26826IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f26827ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean f7334IL;

    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I.AbstractC0432IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f26828I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f26829IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f26830ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public byte f26831Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f7335IL;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I.AbstractC0432IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I.AbstractC0432IL1Iii I1I(int i) {
            this.f26828I1I = i;
            this.f26831Ilil = (byte) (this.f26831Ilil | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I.AbstractC0432IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I IL1Iii() {
            String str;
            if (this.f26831Ilil == 7 && (str = this.f26829IL1Iii) != null) {
                return new I11li1(str, this.f26830ILil, this.f26828I1I, this.f7335IL);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26829IL1Iii == null) {
                sb.append(" processName");
            }
            if ((this.f26831Ilil & 1) == 0) {
                sb.append(" pid");
            }
            if ((this.f26831Ilil & 2) == 0) {
                sb.append(" importance");
            }
            if ((this.f26831Ilil & 4) == 0) {
                sb.append(" defaultProcess");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I.AbstractC0432IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I.AbstractC0432IL1Iii ILil(boolean z) {
            this.f7335IL = z;
            this.f26831Ilil = (byte) (this.f26831Ilil | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I.AbstractC0432IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I.AbstractC0432IL1Iii Ilil(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f26829IL1Iii = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I.AbstractC0432IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I.AbstractC0432IL1Iii mo6631IL(int i) {
            this.f26830ILil = i;
            this.f26831Ilil = (byte) (this.f26831Ilil | 1);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I) {
            CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I i1i = (CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I) obj;
            if (this.f26826IL1Iii.equals(i1i.mo6630IL()) && this.f26827ILil == i1i.I1I() && this.f26825I1I == i1i.ILil() && this.f7334IL == i1i.Ilil()) {
                return true;
            }
        }
        return false;
    }

    public I11li1(String str, int i, int i2, boolean z) {
        this.f26826IL1Iii = str;
        this.f26827ILil = i;
        this.f26825I1I = i2;
        this.f7334IL = z;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I
    public int I1I() {
        return this.f26827ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I
    public int ILil() {
        return this.f26825I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I
    public boolean Ilil() {
        return this.f7334IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I
    /* JADX INFO: renamed from: I丨L */
    public String mo6630IL() {
        return this.f26826IL1Iii;
    }

    public int hashCode() {
        return ((((((this.f26826IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f26827ILil) * 1000003) ^ this.f26825I1I) * 1000003) ^ (this.f7334IL ? 1231 : 1237);
    }

    public String toString() {
        return "ProcessDetails{processName=" + this.f26826IL1Iii + ", pid=" + this.f26827ILil + ", importance=" + this.f26825I1I + ", defaultProcess=" + this.f7334IL + "}";
    }
}
