package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class lLi1LL extends CrashlyticsReport.I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f27048IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27049ILil;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.l丨Li1LL$ILil */
    public static final class ILil extends CrashlyticsReport.I1I.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f27050IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f27051ILil;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.I1I.IL1Iii
        public CrashlyticsReport.I1I.IL1Iii I1I(String str) {
            if (str == null) {
                throw new NullPointerException("Null value");
            }
            this.f27051ILil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.I1I.IL1Iii
        public CrashlyticsReport.I1I IL1Iii() {
            String str;
            String str2 = this.f27050IL1Iii;
            if (str2 != null && (str = this.f27051ILil) != null) {
                return new lLi1LL(str2, str);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27050IL1Iii == null) {
                sb.append(" key");
            }
            if (this.f27051ILil == null) {
                sb.append(" value");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.I1I.IL1Iii
        public CrashlyticsReport.I1I.IL1Iii ILil(String str) {
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            this.f27050IL1Iii = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.I1I) {
            CrashlyticsReport.I1I i1i = (CrashlyticsReport.I1I) obj;
            if (this.f27048IL1Iii.equals(i1i.ILil()) && this.f27049ILil.equals(i1i.I1I())) {
                return true;
            }
        }
        return false;
    }

    public lLi1LL(String str, String str2) {
        this.f27048IL1Iii = str;
        this.f27049ILil = str2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.I1I
    public String I1I() {
        return this.f27049ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.I1I
    public String ILil() {
        return this.f27048IL1Iii;
    }

    public int hashCode() {
        return ((this.f27048IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f27049ILil.hashCode();
    }

    public String toString() {
        return "CustomAttribute{key=" + this.f27048IL1Iii + ", value=" + this.f27049ILil + "}";
    }
}
