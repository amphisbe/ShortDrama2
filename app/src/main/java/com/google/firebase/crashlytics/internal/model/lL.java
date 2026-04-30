package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class lL extends CrashlyticsReport.lLi1LL.IL.I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f27060I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Double f27061IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f27062ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final long f27063Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f7476IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long f7477lLi1LL;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.丨lL$ILil */
    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f27064I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Double f27065IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f27066ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public long f27067Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f7478IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public byte f7479iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public long f7480lLi1LL;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii I1I(int i) {
            this.f27066ILil = i;
            this.f7479iILLL1 = (byte) (this.f7479iILLL1 | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.I1I IL1Iii() {
            if (this.f7479iILLL1 == 31) {
                return new lL(this.f27065IL1Iii, this.f27066ILil, this.f27064I1I, this.f7478IL, this.f27067Ilil, this.f7480lLi1LL);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f7479iILLL1 & 1) == 0) {
                sb.append(" batteryVelocity");
            }
            if ((this.f7479iILLL1 & 2) == 0) {
                sb.append(" proximityOn");
            }
            if ((this.f7479iILLL1 & 4) == 0) {
                sb.append(" orientation");
            }
            if ((this.f7479iILLL1 & 8) == 0) {
                sb.append(" ramUsed");
            }
            if ((this.f7479iILLL1 & 16) == 0) {
                sb.append(" diskUsed");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii ILil(Double d) {
            this.f27065IL1Iii = d;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii Ilil(int i) {
            this.f7478IL = i;
            this.f7479iILLL1 = (byte) (this.f7479iILLL1 | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii mo6622IL(long j) {
            this.f7480lLi1LL = j;
            this.f7479iILLL1 = (byte) (this.f7479iILLL1 | 16);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii
        /* JADX INFO: renamed from: iI丨LLL1 */
        public CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii mo6623iILLL1(long j) {
            this.f27067Ilil = j;
            this.f7479iILLL1 = (byte) (this.f7479iILLL1 | 8);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL */
        public CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii mo6624lLi1LL(boolean z) {
            this.f27064I1I = z;
            this.f7479iILLL1 = (byte) (this.f7479iILLL1 | 2);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.I1I) {
            CrashlyticsReport.lLi1LL.IL.I1I i1i = (CrashlyticsReport.lLi1LL.IL.I1I) obj;
            Double d = this.f27061IL1Iii;
            if (d != null ? d.equals(i1i.ILil()) : i1i.ILil() == null) {
                if (this.f27062ILil == i1i.I1I() && this.f27060I1I == i1i.mo6620iILLL1() && this.f7476IL == i1i.Ilil() && this.f27063Ilil == i1i.mo6621lLi1LL() && this.f7477lLi1LL == i1i.mo6619IL()) {
                    return true;
                }
            }
        }
        return false;
    }

    public lL(Double d, int i, boolean z, int i2, long j, long j2) {
        this.f27061IL1Iii = d;
        this.f27062ILil = i;
        this.f27060I1I = z;
        this.f7476IL = i2;
        this.f27063Ilil = j;
        this.f7477lLi1LL = j2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I
    public int I1I() {
        return this.f27062ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I
    public Double ILil() {
        return this.f27061IL1Iii;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I
    public int Ilil() {
        return this.f7476IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I
    /* JADX INFO: renamed from: I丨L */
    public long mo6619IL() {
        return this.f7477lLi1LL;
    }

    public int hashCode() {
        Double d = this.f27061IL1Iii;
        int iHashCode = ((((((((d == null ? 0 : d.hashCode()) ^ 1000003) * 1000003) ^ this.f27062ILil) * 1000003) ^ (this.f27060I1I ? 1231 : 1237)) * 1000003) ^ this.f7476IL) * 1000003;
        long j = this.f27063Ilil;
        long j2 = this.f7477lLi1LL;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I
    /* JADX INFO: renamed from: iI丨LLL1 */
    public boolean mo6620iILLL1() {
        return this.f27060I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.I1I
    /* JADX INFO: renamed from: l丨Li1LL */
    public long mo6621lLi1LL() {
        return this.f27063Ilil;
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f27061IL1Iii + ", batteryVelocity=" + this.f27062ILil + ", proximityOn=" + this.f27060I1I + ", orientation=" + this.f7476IL + ", ramUsed=" + this.f27063Ilil + ", diskUsed=" + this.f7477lLi1LL + "}";
    }
}
