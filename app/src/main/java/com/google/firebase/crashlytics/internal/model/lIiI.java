package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class lIiI extends CrashlyticsReport.lLi1LL.IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii f27017I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f27018IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27019ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final CrashlyticsReport.lLi1LL.IL.AbstractC0444IL f27020Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL.I1I f7461IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL.iILLL1 f7462lLi1LL;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.lIi丨I$ILil */
    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii f27021I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public long f27022IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f27023ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public CrashlyticsReport.lLi1LL.IL.AbstractC0444IL f27024Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public CrashlyticsReport.lLi1LL.IL.I1I f7463IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public byte f7464iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public CrashlyticsReport.lLi1LL.IL.iILLL1 f7465lLi1LL;

        public ILil() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.ILil
        public CrashlyticsReport.lLi1LL.IL.ILil I1I(CrashlyticsReport.lLi1LL.IL.I1I i1i) {
            if (i1i == null) {
                throw new NullPointerException("Null device");
            }
            this.f7463IL = i1i;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.ILil
        public CrashlyticsReport.lLi1LL.IL IL1Iii() {
            String str;
            CrashlyticsReport.lLi1LL.IL.IL1Iii iL1Iii;
            CrashlyticsReport.lLi1LL.IL.I1I i1i;
            if (this.f7464iILLL1 == 1 && (str = this.f27023ILil) != null && (iL1Iii = this.f27021I1I) != null && (i1i = this.f7463IL) != null) {
                return new lIiI(this.f27022IL1Iii, str, iL1Iii, i1i, this.f27024Ilil, this.f7465lLi1LL);
            }
            StringBuilder sb = new StringBuilder();
            if ((1 & this.f7464iILLL1) == 0) {
                sb.append(" timestamp");
            }
            if (this.f27023ILil == null) {
                sb.append(" type");
            }
            if (this.f27021I1I == null) {
                sb.append(" app");
            }
            if (this.f7463IL == null) {
                sb.append(" device");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.ILil
        public CrashlyticsReport.lLi1LL.IL.ILil ILil(CrashlyticsReport.lLi1LL.IL.IL1Iii iL1Iii) {
            if (iL1Iii == null) {
                throw new NullPointerException("Null app");
            }
            this.f27021I1I = iL1Iii;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.ILil
        public CrashlyticsReport.lLi1LL.IL.ILil Ilil(CrashlyticsReport.lLi1LL.IL.iILLL1 iilll1) {
            this.f7465lLi1LL = iilll1;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.ILil
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.IL.ILil mo6656IL(CrashlyticsReport.lLi1LL.IL.AbstractC0444IL abstractC0444IL) {
            this.f27024Ilil = abstractC0444IL;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.ILil
        /* JADX INFO: renamed from: iI丨LLL1 */
        public CrashlyticsReport.lLi1LL.IL.ILil mo6657iILLL1(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f27023ILil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.ILil
        /* JADX INFO: renamed from: l丨Li1LL */
        public CrashlyticsReport.lLi1LL.IL.ILil mo6658lLi1LL(long j) {
            this.f27022IL1Iii = j;
            this.f7464iILLL1 = (byte) (this.f7464iILLL1 | 1);
            return this;
        }

        public ILil(CrashlyticsReport.lLi1LL.IL il2) {
            this.f27022IL1Iii = il2.mo6618lLi1LL();
            this.f27023ILil = il2.mo6617iILLL1();
            this.f27021I1I = il2.ILil();
            this.f7463IL = il2.I1I();
            this.f27024Ilil = il2.mo6615IL();
            this.f7465lLi1LL = il2.Ilil();
            this.f7464iILLL1 = (byte) 1;
        }
    }

    public boolean equals(Object obj) {
        CrashlyticsReport.lLi1LL.IL.AbstractC0444IL abstractC0444IL;
        CrashlyticsReport.lLi1LL.IL.iILLL1 iilll1;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL) {
            CrashlyticsReport.lLi1LL.IL il2 = (CrashlyticsReport.lLi1LL.IL) obj;
            if (this.f27018IL1Iii == il2.mo6618lLi1LL() && this.f27019ILil.equals(il2.mo6617iILLL1()) && this.f27017I1I.equals(il2.ILil()) && this.f7461IL.equals(il2.I1I()) && ((abstractC0444IL = this.f27020Ilil) != null ? abstractC0444IL.equals(il2.mo6615IL()) : il2.mo6615IL() == null) && ((iilll1 = this.f7462lLi1LL) != null ? iilll1.equals(il2.Ilil()) : il2.Ilil() == null)) {
                return true;
            }
        }
        return false;
    }

    public lIiI(long j, String str, CrashlyticsReport.lLi1LL.IL.IL1Iii iL1Iii, CrashlyticsReport.lLi1LL.IL.I1I i1i, CrashlyticsReport.lLi1LL.IL.AbstractC0444IL abstractC0444IL, CrashlyticsReport.lLi1LL.IL.iILLL1 iilll1) {
        this.f27018IL1Iii = j;
        this.f27019ILil = str;
        this.f27017I1I = iL1Iii;
        this.f7461IL = i1i;
        this.f27020Ilil = abstractC0444IL;
        this.f7462lLi1LL = iilll1;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL
    public CrashlyticsReport.lLi1LL.IL.I1I I1I() {
        return this.f7461IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL
    public CrashlyticsReport.lLi1LL.IL.IL1Iii ILil() {
        return this.f27017I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL
    public CrashlyticsReport.lLi1LL.IL.iILLL1 Ilil() {
        return this.f7462lLi1LL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL
    /* JADX INFO: renamed from: I丨L */
    public CrashlyticsReport.lLi1LL.IL.AbstractC0444IL mo6615IL() {
        return this.f27020Ilil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL
    /* JADX INFO: renamed from: I丨iL */
    public CrashlyticsReport.lLi1LL.IL.ILil mo6616IiL() {
        return new ILil(this);
    }

    public int hashCode() {
        long j = this.f27018IL1Iii;
        int iHashCode = (((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f27019ILil.hashCode()) * 1000003) ^ this.f27017I1I.hashCode()) * 1000003) ^ this.f7461IL.hashCode()) * 1000003;
        CrashlyticsReport.lLi1LL.IL.AbstractC0444IL abstractC0444IL = this.f27020Ilil;
        int iHashCode2 = (iHashCode ^ (abstractC0444IL == null ? 0 : abstractC0444IL.hashCode())) * 1000003;
        CrashlyticsReport.lLi1LL.IL.iILLL1 iilll1 = this.f7462lLi1LL;
        return iHashCode2 ^ (iilll1 != null ? iilll1.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public String mo6617iILLL1() {
        return this.f27019ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL
    /* JADX INFO: renamed from: l丨Li1LL */
    public long mo6618lLi1LL() {
        return this.f27018IL1Iii;
    }

    public String toString() {
        return "Event{timestamp=" + this.f27018IL1Iii + ", type=" + this.f27019ILil + ", app=" + this.f27017I1I + ", device=" + this.f7461IL + ", log=" + this.f27020Ilil + ", rollouts=" + this.f7462lLi1LL + "}";
    }
}
