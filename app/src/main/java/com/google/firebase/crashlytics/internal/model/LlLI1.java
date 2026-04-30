package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class LlLI1 extends CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f26967I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f26968IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f26969ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f7427IL;

    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.AbstractC0436IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f26970I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public long f26971IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public long f26972ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public byte f26973Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String f7428IL;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.AbstractC0436IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.AbstractC0436IL1Iii I1I(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f26970I1I = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.AbstractC0436IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii IL1Iii() {
            String str;
            if (this.f26973Ilil == 3 && (str = this.f26970I1I) != null) {
                return new LlLI1(this.f26971IL1Iii, this.f26972ILil, str, this.f7428IL);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f26973Ilil & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((this.f26973Ilil & 2) == 0) {
                sb.append(" size");
            }
            if (this.f26970I1I == null) {
                sb.append(" name");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.AbstractC0436IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.AbstractC0436IL1Iii ILil(long j) {
            this.f26971IL1Iii = j;
            this.f26973Ilil = (byte) (this.f26973Ilil | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.AbstractC0436IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.AbstractC0436IL1Iii Ilil(String str) {
            this.f7428IL = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.AbstractC0436IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.AbstractC0436IL1Iii mo6644IL(long j) {
            this.f26972ILil = j;
            this.f26973Ilil = (byte) (this.f26973Ilil | 2);
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii) {
            CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii abstractC0435IL1Iii = (CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii) obj;
            if (this.f26968IL1Iii == abstractC0435IL1Iii.ILil() && this.f26969ILil == abstractC0435IL1Iii.mo6642IL() && this.f26967I1I.equals(abstractC0435IL1Iii.I1I()) && ((str = this.f7427IL) != null ? str.equals(abstractC0435IL1Iii.Ilil()) : abstractC0435IL1Iii.Ilil() == null)) {
                return true;
            }
        }
        return false;
    }

    public LlLI1(long j, long j2, String str, String str2) {
        this.f26968IL1Iii = j;
        this.f26969ILil = j2;
        this.f26967I1I = str;
        this.f7427IL = str2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii
    public String I1I() {
        return this.f26967I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii
    public long ILil() {
        return this.f26968IL1Iii;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii
    public String Ilil() {
        return this.f7427IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public long mo6642IL() {
        return this.f26969ILil;
    }

    public int hashCode() {
        long j = this.f26968IL1Iii;
        long j2 = this.f26969ILil;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f26967I1I.hashCode()) * 1000003;
        String str = this.f7427IL;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f26968IL1Iii + ", size=" + this.f26969ILil + ", name=" + this.f26967I1I + ", uuid=" + this.f7427IL + "}";
    }
}
