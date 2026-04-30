package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class l extends CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f27068IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27069ILil;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.丨l丨$ILil */
    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f27070IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f27071ILil;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil.IL1Iii I1I(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f27071ILil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil IL1Iii() {
            String str;
            String str2 = this.f27070IL1Iii;
            if (str2 != null && (str = this.f27071ILil) != null) {
                return new l(str2, str);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27070IL1Iii == null) {
                sb.append(" rolloutId");
            }
            if (this.f27071ILil == null) {
                sb.append(" variantId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil.IL1Iii ILil(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f27070IL1Iii = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil) {
            CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil iLil = (CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil) obj;
            if (this.f27068IL1Iii.equals(iLil.ILil()) && this.f27069ILil.equals(iLil.I1I())) {
                return true;
            }
        }
        return false;
    }

    public l(String str, String str2) {
        this.f27068IL1Iii = str;
        this.f27069ILil = str2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil
    public String I1I() {
        return this.f27069ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil
    public String ILil() {
        return this.f27068IL1Iii;
    }

    public int hashCode() {
        return ((this.f27068IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f27069ILil.hashCode();
    }

    public String toString() {
        return "RolloutVariant{rolloutId=" + this.f27068IL1Iii + ", variantId=" + this.f27069ILil + "}";
    }
}
